package com.android.markdown.browser;

import android.annotation.SuppressLint;
import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.DownloadManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.role.RoleManager;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PixelFormat;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Message;
import android.provider.Settings;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.text.TextUtils;
import android.text.InputType;
import android.util.Base64;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.SslErrorHandler;
import android.webkit.URLUtil;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import org.json.JSONException;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

final class WebClipController {
    private final BrowserScreen activity;
    private static final long PRIVATE_CLIP_POC_TTL_MS = 10 * 60 * 1000L;
    private static final int PRIVATE_CLIP_POC_MAX_CLIPS = 20;
    private static final int PRIVATE_CLIP_POC_MAX_BYTES = 10 * 1024;
    private static final int PRIVATE_CLIP_BRIDGE_MAX_BYTES = 12 * 1024;
    private static final String PRIVATE_CLIP_POC_DIR = "browser_clips";
    private static final String PRIVATE_CLIP_POC_METHOD = "private-cache-token-poc";
    private static final String READABLE_TEXT_CLIP_METHOD = "readability-text-clip";
    private static final int DEFAULT_READABLE_TEXT_CLIP_BYTES = 5 * 1024;
    private static final int MAX_READABLE_TEXT_CLIP_BYTES = 10 * 1024;
    private static final int MIN_READABLE_TEXT_CLIP_CODE_POINTS = 80;
    private static final int READABLE_TEXT_CLIP_PREVIEW_CODE_POINTS = 260;
    private static final int HTML_MARKDOWN_PREVIEW_CODE_POINTS = 131_072;
    private static final int HTML_MARKDOWN_SOURCE_URL_MAX_BYTES = 4_096;
    private static final int HTML_MARKDOWN_SOURCE_TITLE_MAX_BYTES = 512;
    private static final int HTML_MARKDOWN_NOTE_NAME_MAX_CODE_POINTS = 200;
    private static final int HTML_MARKDOWN_SCHEMA_MAX_BYTES = 4_456_448;
    private static final String HTML_MARKDOWN_CLIP_KIND = "html-markdown-clip";
    private static final int MAX_NOTE_URI_LENGTH = 8000;
    private static final int MAX_NOTE_BASENAME_LENGTH = 100;
    private static final int MAX_SELECTED_TEXT_CODE_POINTS = 3000;
    private static final int MAX_READABILITY_EXCERPT_CODE_POINTS = 2000;
    private static final int MIN_READABILITY_EXCERPT_CODE_POINTS = 20;
    private static final String READABILITY_ASSET_PATH = "public/lib/readability.js";
    private String readabilityJavascript;
    private HtmlToMarkdownWorker htmlToMarkdownWorker;
    private AlertDialog htmlMarkdownProgressDialog;
    private TextView htmlMarkdownProgressMessage;
    private boolean htmlMarkdownTaskActive;
    private int htmlMarkdownTaskGeneration;

    WebClipController(BrowserScreen activity) {
        this.activity = activity;
    }

    void initialize() {
        htmlToMarkdownWorker = new HtmlToMarkdownWorker(activity);
    }

    void destroy() {
        cancelHtmlMarkdownTask(false);
        if (htmlToMarkdownWorker != null) {
            htmlToMarkdownWorker.destroy();
            htmlToMarkdownWorker = null;
        }
    }

    private static final class SelectedTextResult {
        final String text;
        final boolean blocked;
        final String reason;
        final boolean error;

        SelectedTextResult(String text, boolean blocked, String reason, boolean error) {
            this.text = text;
            this.blocked = blocked;
            this.reason = reason;
            this.error = error;
        }
    }

    private static final class PageExcerptResult {
        final boolean ok;
        final String reason;
        final String title;
        final String excerpt;
        final String textContent;
        final int length;
        final String siteName;
        final String byline;

        PageExcerptResult(boolean ok, String reason, String title, String excerpt,
                          String textContent, int length, String siteName, String byline) {
            this.ok = ok;
            this.reason = reason;
            this.title = title;
            this.excerpt = excerpt;
            this.textContent = textContent;
            this.length = length;
            this.siteName = siteName;
            this.byline = byline;
        }
    }

    private static final class ReadableTextClipPayload {
        final String markdown;
        final String clipText;
        final int savedCodePoints;
        final boolean truncated;

        ReadableTextClipPayload(String markdown, String clipText, int savedCodePoints, boolean truncated) {
            this.markdown = markdown;
            this.clipText = clipText;
            this.savedCodePoints = savedCodePoints;
            this.truncated = truncated;
        }
    }

    void saveCurrentLinkAsMarkdownNote() {
        BrowserActivity.Tab tab = activity.getActiveTab();
        if (tab == null || tab.webView == null) {
            Toast.makeText(activity, "No web page to save.", Toast.LENGTH_SHORT).show();
            return;
        }
        if (tab.currentPageHadError || tab.errorUrl != null || tab.mainFrameHttpErrorUrl != null
                || activity.isActiveErrorPageVisible(tab)) {
            Toast.makeText(activity, "This page cannot be saved as a note.", Toast.LENGTH_SHORT).show();
            return;
        }

        String url = activity.normalizeBlankUrl(activity.getCurrentUrl());
        if (activity.isBlankUrl(url)) {
            Toast.makeText(activity, "No web page to save.", Toast.LENGTH_SHORT).show();
            return;
        }
        Uri pageUri = activity.parseUri(url);
        if (!activity.isSafeExternalUri(pageUri)) {
            Toast.makeText(activity, "Only http and https pages can be saved.", Toast.LENGTH_SHORT).show();
            return;
        }

        String host = activity.firstNonEmpty(pageUri.getHost(), "Web page");
        String pageTitle = activity.firstNonEmpty(activity.getCurrentPageTitle(), host, "Web page");
        Date savedAt = new Date();
        String noteName = buildLinkNoteName(pageTitle, host, savedAt);
        String markdownContent = buildLinkNoteMarkdown(pageTitle, host, url, savedAt);

        new AlertDialog.Builder(activity)
                .setTitle("Save link as note?")
                .setMessage("Only the page title, URL, and time will be saved as a Markdown note.\n\nPage content will not be saved.")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Save", (dialog, which) -> openObsidianNewNote(noteName, markdownContent))
                .show();
    }

    void savePageExcerptAsMarkdownNote() {
        BrowserActivity.Tab tab = activity.getActiveTab();
        if (tab == null || tab.webView == null) {
            Toast.makeText(activity, "No web page to save.", Toast.LENGTH_SHORT).show();
            return;
        }
        if (tab.currentPageHadError || tab.errorUrl != null || tab.mainFrameHttpErrorUrl != null
                || activity.isActiveErrorPageVisible(tab)) {
            Toast.makeText(activity, "This page cannot be saved as a note.", Toast.LENGTH_SHORT).show();
            return;
        }
        if (tab.loading || activity.isLoading) {
            Toast.makeText(activity, "Wait for the page to finish loading.", Toast.LENGTH_SHORT).show();
            return;
        }

        String url = activity.normalizeBlankUrl(activity.getCurrentUrl());
        if (activity.isBlankUrl(url)) {
            Toast.makeText(activity, "No web page to save.", Toast.LENGTH_SHORT).show();
            return;
        }
        Uri pageUri = activity.parseUri(url);
        if (!activity.isSafeExternalUri(pageUri)) {
            Toast.makeText(activity, "Only http and https pages can be saved.", Toast.LENGTH_SHORT).show();
            return;
        }

        String script;
        try {
            script = buildReadabilityExcerptJavascript();
        } catch (IOException e) {
            Toast.makeText(activity, "Could not extract a page excerpt.", Toast.LENGTH_SHORT).show();
            return;
        }
        tab.webView.evaluateJavascript(script, result ->
                handlePageExcerptJavascriptResult(tab, url, pageUri, result));
    }

    void saveReadableTextClipAsMarkdownNote() {
        BrowserActivity.Tab tab = activity.getActiveTab();
        if (tab == null || tab.webView == null) {
            Toast.makeText(activity, "No web page to save.", Toast.LENGTH_SHORT).show();
            return;
        }
        if (tab.currentPageHadError || tab.errorUrl != null || tab.mainFrameHttpErrorUrl != null
                || activity.isActiveErrorPageVisible(tab)) {
            Toast.makeText(activity, "This page cannot be saved as a text clip.", Toast.LENGTH_SHORT).show();
            return;
        }
        if (tab.loading || activity.isLoading) {
            Toast.makeText(activity, "Wait for the page to finish loading.", Toast.LENGTH_SHORT).show();
            return;
        }

        String url = activity.normalizeBlankUrl(activity.getCurrentUrl());
        if (activity.isBlankUrl(url)) {
            Toast.makeText(activity, "This page cannot be saved as a text clip.", Toast.LENGTH_SHORT).show();
            return;
        }
        Uri pageUri = activity.parseUri(url);
        if (!activity.isSafeExternalUri(pageUri)) {
            Toast.makeText(activity, "Only http and https pages can be saved.", Toast.LENGTH_SHORT).show();
            return;
        }

        String script;
        try {
            script = buildReadabilityExcerptJavascript();
        } catch (IOException e) {
            Toast.makeText(activity, "Could not extract readable text.", Toast.LENGTH_SHORT).show();
            return;
        }
        tab.webView.evaluateJavascript(script, result ->
                handleReadableTextClipJavascriptResult(tab, url, pageUri, result));
    }

    void saveSelectedTextAsMarkdownNote() {
        BrowserActivity.Tab tab = activity.getActiveTab();
        if (tab == null || tab.webView == null) {
            Toast.makeText(activity, "No web page to save.", Toast.LENGTH_SHORT).show();
            return;
        }
        if (tab.currentPageHadError || tab.errorUrl != null || tab.mainFrameHttpErrorUrl != null
                || activity.isActiveErrorPageVisible(tab)) {
            Toast.makeText(activity, "This page cannot be saved as a note.", Toast.LENGTH_SHORT).show();
            return;
        }

        String url = activity.normalizeBlankUrl(activity.getCurrentUrl());
        if (activity.isBlankUrl(url)) {
            Toast.makeText(activity, "No web page to save.", Toast.LENGTH_SHORT).show();
            return;
        }
        Uri pageUri = activity.parseUri(url);
        if (!activity.isSafeExternalUri(pageUri)) {
            Toast.makeText(activity, "Only http and https pages can be saved.", Toast.LENGTH_SHORT).show();
            return;
        }

        tab.webView.evaluateJavascript(buildSelectedTextJavascript(), result ->
                handleSelectedTextJavascriptResult(tab, url, pageUri, result));
    }

    private String buildSelectedTextJavascript() {
        return "(function(){"
                + "try{"
                + "var active=document.activeElement;"
                + "var text='';"
                + "if(active&&active.tagName){"
                + "var tag=String(active.tagName).toLowerCase();"
                + "if(tag==='input'||tag==='textarea'){"
                + "var type=String(active.getAttribute('type')||'').toLowerCase();"
                + "if(tag==='input'&&type==='password'){"
                + "return JSON.stringify({text:'',blocked:true,reason:'password'});"
                + "}"
                + "if(typeof active.selectionStart==='number'&&typeof active.selectionEnd==='number'){"
                + "var start=Math.min(active.selectionStart,active.selectionEnd);"
                + "var end=Math.max(active.selectionStart,active.selectionEnd);"
                + "text=String(active.value||'').substring(start,end);"
                + "}"
                + "}else if(window.getSelection){"
                + "text=String(window.getSelection().toString()||'');"
                + "}"
                + "}else if(window.getSelection){"
                + "text=String(window.getSelection().toString()||'');"
                + "}"
                + "return JSON.stringify({text:text,blocked:false,reason:''});"
                + "}catch(e){"
                + "return JSON.stringify({text:'',blocked:false,reason:'error',error:true});"
                + "}"
                + "})()";
    }

    private String buildReadabilityExcerptJavascript() throws IOException {
        String source = getReadabilityJavascript();
        StringBuilder script = new StringBuilder(source.length() + 1200);
        script.append("(function(){")
                .append("try{")
                .append("var ReadabilityConstructor=(typeof Readability==='undefined'?null:Readability);")
                .append("if(!ReadabilityConstructor){")
                .append(source)
                .append("\nReadabilityConstructor=(typeof Readability==='undefined'?null:Readability);")
                .append("}")
                .append("if(!ReadabilityConstructor){")
                .append("return JSON.stringify({ok:false,reason:'missing_readability'});")
                .append("}")
                .append("var cloned=document.cloneNode(true);")
                .append("var article=(new ReadabilityConstructor(cloned)).parse();")
                .append("if(!article){")
                .append("return JSON.stringify({ok:false,reason:'no_article'});")
                .append("}")
                .append("return JSON.stringify({")
                .append("ok:true,")
                .append("reason:'',")
                .append("title:String(article.title||''),")
                .append("excerpt:String(article.excerpt||''),")
                .append("textContent:String(article.textContent||''),")
                .append("length:Number(article.length||0),")
                .append("siteName:String(article.siteName||''),")
                .append("byline:String(article.byline||'')")
                .append("});")
                .append("}catch(e){")
                .append("return JSON.stringify({ok:false,reason:'error'});")
                .append("}")
                .append("})()");
        return script.toString();
    }

    private String getReadabilityJavascript() throws IOException {
        if (readabilityJavascript != null) {
            return readabilityJavascript;
        }
        try (InputStream input = activity.getAssets().open(READABILITY_ASSET_PATH);
             ByteArrayOutputStream output = new ByteArrayOutputStream()) {
            byte[] buffer = new byte[8192];
            int read;
            while ((read = input.read(buffer)) != -1) {
                output.write(buffer, 0, read);
            }
            readabilityJavascript = new String(output.toByteArray(), StandardCharsets.UTF_8);
            return readabilityJavascript;
        }
    }

    private void handlePageExcerptJavascriptResult(BrowserActivity.Tab tab, String url, Uri pageUri, String rawResult) {
        if (!activity.isActiveTab(tab) || tab == null || tab.webView == null) {
            Toast.makeText(activity, "No web page to save.", Toast.LENGTH_SHORT).show();
            return;
        }
        if (tab.currentPageHadError || tab.errorUrl != null || tab.mainFrameHttpErrorUrl != null
                || activity.isActiveErrorPageVisible(tab)) {
            Toast.makeText(activity, "This page cannot be saved as a note.", Toast.LENGTH_SHORT).show();
            return;
        }

        PageExcerptResult result;
        try {
            result = parsePageExcerptResult(rawResult);
        } catch (JSONException e) {
            Toast.makeText(activity, "Could not extract a page excerpt.", Toast.LENGTH_SHORT).show();
            return;
        }
        if (!result.ok) {
            if ("no_article".equals(result.reason)) {
                Toast.makeText(activity, "Could not find readable article content.", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(activity, "Could not extract a page excerpt.", Toast.LENGTH_SHORT).show();
            }
            return;
        }

        String excerpt = normalizePageExcerpt(result.excerpt);
        String textContent = normalizePageExcerpt(result.textContent);
        String method = "readability-excerpt";
        String noteText = excerpt;
        if (noteText.codePointCount(0, noteText.length()) < MIN_READABILITY_EXCERPT_CODE_POINTS) {
            method = "readability-short-text";
            noteText = textContent;
        }
        if (noteText.codePointCount(0, noteText.length()) < MIN_READABILITY_EXCERPT_CODE_POINTS) {
            Toast.makeText(activity, "Could not find readable article content.", Toast.LENGTH_SHORT).show();
            return;
        }
        noteText = limitCodePoints(noteText, MAX_READABILITY_EXCERPT_CODE_POINTS);
        int noteCodePoints = noteText.codePointCount(0, noteText.length());
        String host = activity.firstNonEmpty(pageUri == null ? null : pageUri.getHost(), result.siteName, "Web page");
        String pageTitle = activity.firstNonEmpty(result.title, activity.getCurrentPageTitle(), host, "Web page");
        final String finalNoteText = noteText;
        final String finalMethod = method;
        final String finalHost = host;
        final String finalPageTitle = pageTitle;
        final String finalUrl = url;

        new AlertDialog.Builder(activity)
                .setTitle("Save page excerpt as note?")
                .setMessage("A short readable excerpt from this page will be saved. Full page content will not be saved."
                        + "\n\nHost: " + host
                        + "\nCharacters: " + noteCodePoints
                        + "\nMethod: " + method
                        + "\n\nIf this page contains private account content, the excerpt may include it.")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Save", (dialog, which) -> {
                    if (!activity.isActiveTab(tab)) {
                        Toast.makeText(activity, "No web page to save.", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    Date savedAt = new Date();
                    String noteName = buildPageExcerptNoteName(finalPageTitle, finalHost, savedAt);
                    String markdownContent = buildPageExcerptNoteMarkdown(
                            finalPageTitle,
                            finalHost,
                            finalUrl,
                            finalNoteText,
                            finalMethod,
                            savedAt
                    );
                    openObsidianNewNote(noteName, markdownContent,
                            "Page excerpt is too long to save as a note.");
                })
                .show();
    }

    private void handleReadableTextClipJavascriptResult(BrowserActivity.Tab tab, String url, Uri pageUri, String rawResult) {
        if (!activity.isActiveTab(tab) || tab == null || tab.webView == null) {
            Toast.makeText(activity, "No web page to save.", Toast.LENGTH_SHORT).show();
            return;
        }
        if (tab.currentPageHadError || tab.errorUrl != null || tab.mainFrameHttpErrorUrl != null
                || activity.isActiveErrorPageVisible(tab)) {
            Toast.makeText(activity, "This page cannot be saved as a text clip.", Toast.LENGTH_SHORT).show();
            return;
        }

        PageExcerptResult result;
        try {
            result = parsePageExcerptResult(rawResult);
        } catch (JSONException e) {
            Toast.makeText(activity, "Could not extract readable text.", Toast.LENGTH_SHORT).show();
            return;
        }
        if (!result.ok) {
            Toast.makeText(activity, "Could not extract readable text.", Toast.LENGTH_SHORT).show();
            return;
        }

        String readableText = normalizePageExcerpt(result.textContent);
        int originalCodePoints = readableText.codePointCount(0, readableText.length());
        if (originalCodePoints < MIN_READABLE_TEXT_CLIP_CODE_POINTS) {
            Toast.makeText(activity, "Could not extract readable text.", Toast.LENGTH_SHORT).show();
            return;
        }

        String host = activity.firstNonEmpty(pageUri == null ? null : pageUri.getHost(), result.siteName, "Readable text clip");
        String pageTitle = activity.firstNonEmpty(result.title, activity.getCurrentPageTitle(), host, "Readable text clip");
        showReadableTextClipConfirmDialog(tab, url, host, pageTitle, readableText, originalCodePoints);
    }

    private PageExcerptResult parsePageExcerptResult(String rawResult) throws JSONException {
        Object decoded = new JSONTokener(rawResult == null ? "null" : rawResult).nextValue();
        if (!(decoded instanceof String)) {
            throw new JSONException("Expected page excerpt payload.");
        }
        JSONObject object = new JSONObject((String) decoded);
        return new PageExcerptResult(
                object.optBoolean("ok", false),
                object.optString("reason", ""),
                object.optString("title", ""),
                object.optString("excerpt", ""),
                object.optString("textContent", ""),
                object.optInt("length", 0),
                object.optString("siteName", ""),
                object.optString("byline", "")
        );
    }

    private void handleSelectedTextJavascriptResult(BrowserActivity.Tab tab, String url, Uri pageUri, String rawResult) {
        if (!activity.isActiveTab(tab) || tab == null || tab.webView == null) {
            Toast.makeText(activity, "No web page to save.", Toast.LENGTH_SHORT).show();
            return;
        }
        if (tab.currentPageHadError || tab.errorUrl != null || tab.mainFrameHttpErrorUrl != null
                || activity.isActiveErrorPageVisible(tab)) {
            Toast.makeText(activity, "This page cannot be saved as a note.", Toast.LENGTH_SHORT).show();
            return;
        }

        SelectedTextResult result;
        try {
            result = parseSelectedTextResult(rawResult);
        } catch (JSONException e) {
            Toast.makeText(activity, "Could not read selected text.", Toast.LENGTH_SHORT).show();
            return;
        }
        if (result.error) {
            Toast.makeText(activity, "Could not read selected text.", Toast.LENGTH_SHORT).show();
            return;
        }
        if (result.blocked) {
            if ("password".equals(result.reason)) {
                Toast.makeText(activity, "Password text cannot be saved.", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(activity, "Could not read selected text.", Toast.LENGTH_SHORT).show();
            }
            return;
        }

        String selectedText = normalizeSelectedText(result.text);
        if (selectedText.isEmpty()) {
            Toast.makeText(activity, "No text selected.", Toast.LENGTH_SHORT).show();
            return;
        }
        int selectedCodePoints = selectedText.codePointCount(0, selectedText.length());
        if (selectedCodePoints > MAX_SELECTED_TEXT_CODE_POINTS) {
            Toast.makeText(activity, "Selected text is too long to save as a note.", Toast.LENGTH_SHORT).show();
            return;
        }

        String host = activity.firstNonEmpty(pageUri == null ? null : pageUri.getHost(), "Web page");
        String pageTitle = activity.firstNonEmpty(activity.getCurrentPageTitle(), host, "Web page");
        new AlertDialog.Builder(activity)
                .setTitle("Save selected text as note?")
                .setMessage("Only selected text, the page title, URL, and time will be saved. Full page content will not be saved."
                        + "\n\nHost: " + host
                        + "\nCharacters: " + selectedCodePoints)
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Save", (dialog, which) -> {
                    Date savedAt = new Date();
                    String noteName = buildSelectedTextNoteName(pageTitle, host, savedAt);
                    String markdownContent = buildSelectedTextNoteMarkdown(pageTitle, host, url, selectedText, savedAt);
                    openObsidianNewNote(noteName, markdownContent,
                            "Selected text is too long to save as a note.");
                })
                .show();
    }

    private SelectedTextResult parseSelectedTextResult(String rawResult) throws JSONException {
        Object decoded = new JSONTokener(rawResult == null ? "null" : rawResult).nextValue();
        if (!(decoded instanceof String)) {
            throw new JSONException("Expected selected text payload.");
        }
        JSONObject object = new JSONObject((String) decoded);
        return new SelectedTextResult(
                object.optString("text", ""),
                object.optBoolean("blocked", false),
                object.optString("reason", ""),
                object.optBoolean("error", false)
        );
    }

    private String normalizePageExcerpt(String value) {
        String text = value == null ? "" : value.replace("\r\n", "\n").replace('\r', '\n');
        StringBuilder builder = new StringBuilder(text.length());
        for (int offset = 0; offset < text.length(); ) {
            int codePoint = text.codePointAt(offset);
            offset += Character.charCount(codePoint);
            if (codePoint == '\n' || codePoint == '\t' || !Character.isISOControl(codePoint)) {
                builder.appendCodePoint(codePoint);
            }
        }

        String normalized = builder.toString().trim();
        while (normalized.contains("\n\n\n\n")) {
            normalized = normalized.replace("\n\n\n\n", "\n\n\n");
        }
        return normalized;
    }

    private String normalizeSelectedText(String value) {
        String text = value == null ? "" : value.replace("\r\n", "\n").replace('\r', '\n');
        StringBuilder builder = new StringBuilder(text.length());
        for (int offset = 0; offset < text.length(); ) {
            int codePoint = text.codePointAt(offset);
            offset += Character.charCount(codePoint);
            if (codePoint == '\n' || codePoint == '\t' || !Character.isISOControl(codePoint)) {
                builder.appendCodePoint(codePoint);
            }
        }

        String normalized = builder.toString().trim();
        while (normalized.contains("\n\n\n\n")) {
            normalized = normalized.replace("\n\n\n\n", "\n\n\n");
        }
        return normalized;
    }

    private void showReadableTextClipConfirmDialog(BrowserActivity.Tab tab, String url, String host, String pageTitle,
                                                   String readableText, int originalCodePoints) {
        final int[] selectedBytes = {DEFAULT_READABLE_TEXT_CLIP_BYTES};
        LinearLayout dialogView = new LinearLayout(activity);
        dialogView.setOrientation(LinearLayout.VERTICAL);
        int horizontalPadding = activity.dp(24);
        dialogView.setPadding(horizontalPadding, activity.dp(8), horizontalPadding, 0);

        TextView messageView = new TextView(activity);
        messageView.setTextSize(15);
        dialogView.addView(messageView, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));

        RadioGroup sizeGroup = new RadioGroup(activity);
        sizeGroup.setOrientation(RadioGroup.VERTICAL);
        int[] sizes = new int[]{DEFAULT_READABLE_TEXT_CLIP_BYTES, MAX_READABLE_TEXT_CLIP_BYTES};
        String[] sizeLabels = new String[]{"5 KB text clip", "10 KB text clip"};
        for (int i = 0; i < sizeLabels.length; i++) {
            RadioButton button = new RadioButton(activity);
            button.setText(sizeLabels[i]);
            button.setId(View.generateViewId());
            button.setTag(sizes[i]);
            sizeGroup.addView(button, new RadioGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            ));
            if (i == 0) {
                button.setChecked(true);
            }
        }
        dialogView.addView(sizeGroup, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));

        Runnable updateMessage = () -> {
            ReadableTextClipPayload payload = prepareReadableTextClipPayload(
                    pageTitle, host, url, readableText, originalCodePoints, selectedBytes[0], new Date());
            messageView.setText(buildReadableTextClipDialogMessage(
                    host, originalCodePoints, payload.savedCodePoints, payload.truncated, payload.clipText));
        };
        sizeGroup.setOnCheckedChangeListener((group, checkedId) -> {
            View checked = group.findViewById(checkedId);
            Object tag = checked == null ? null : checked.getTag();
            if (tag instanceof Integer) {
                selectedBytes[0] = (Integer) tag;
                updateMessage.run();
            }
        });
        updateMessage.run();

        new AlertDialog.Builder(activity)
                .setTitle("Save readable text clip as note?")
                .setView(dialogView)
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Save", (dialog, which) -> {
                    if (!activity.isActiveTab(tab) || tab.webView == null) {
                        Toast.makeText(activity, "No web page to save.", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    if (tab.currentPageHadError || tab.errorUrl != null || tab.mainFrameHttpErrorUrl != null
                            || activity.isActiveErrorPageVisible(tab)) {
                        Toast.makeText(activity, "This page cannot be saved as a text clip.", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    Date savedAt = new Date();
                    ReadableTextClipPayload payload = prepareReadableTextClipPayload(
                            pageTitle, host, url, readableText, originalCodePoints, selectedBytes[0], savedAt);
                    createReadableTextClip(tab, url, host, pageTitle, originalCodePoints, payload, savedAt);
                })
                .show();
    }

    private String buildReadableTextClipDialogMessage(String host, int originalCodePoints,
                                                      int savedCodePoints, boolean truncated, String clipText) {
        String preview = limitCodePoints(clipText, READABLE_TEXT_CLIP_PREVIEW_CODE_POINTS);
        if (clipText != null && clipText.codePointCount(0, clipText.length())
                > READABLE_TEXT_CLIP_PREVIEW_CODE_POINTS) {
            preview += "...";
        }
        return "Experimental: saves a readable text clip, not a full page archive."
                + "\nThe browser WebView may cache page responses separately."
                + "\nThe temporary private clip file is deleted after import."
                + "\n\nHost: " + activity.firstNonEmpty(host, "Readable text clip")
                + "\nMethod: " + READABLE_TEXT_CLIP_METHOD
                + "\nSaved characters: " + savedCodePoints
                + "\nOriginal characters: " + originalCodePoints
                + "\nTruncated: " + (truncated ? "yes" : "no")
                + "\nFull page: no"
                + "\n\nIf this page contains private account content, this clip may include it."
                + "\nOnly the previewed readable text clip is saved to your vault note."
                + "\n\nPreview:\n" + preview;
    }

    private ReadableTextClipPayload prepareReadableTextClipPayload(String pageTitle, String host, String url,
                                                                   String readableText, int originalCodePoints,
                                                                   int selectedBytes, Date savedAt) {
        int byteLimit = Math.max(1, Math.min(selectedBytes, MAX_READABLE_TEXT_CLIP_BYTES));
        String clipText = limitUtf8Bytes(readableText, byteLimit);
        boolean truncated = utf8Length(clipText) < utf8Length(readableText);
        String markdown = buildReadableTextClipMarkdown(pageTitle, host, url, clipText,
                originalCodePoints, clipText.codePointCount(0, clipText.length()), truncated, savedAt);
        while (utf8Length(markdown) > PRIVATE_CLIP_BRIDGE_MAX_BYTES && !clipText.isEmpty()) {
            int codePoints = clipText.codePointCount(0, clipText.length());
            int nextCodePoints = Math.max(0, codePoints - Math.max(1, codePoints / 10));
            clipText = limitCodePoints(clipText, nextCodePoints);
            truncated = true;
            markdown = buildReadableTextClipMarkdown(pageTitle, host, url, clipText,
                    originalCodePoints, clipText.codePointCount(0, clipText.length()), true, savedAt);
        }
        return new ReadableTextClipPayload(markdown, clipText,
                clipText.codePointCount(0, clipText.length()), truncated);
    }

    private void createReadableTextClip(BrowserActivity.Tab tab, String url, String host, String pageTitle,
                                        int originalCodePoints, ReadableTextClipPayload payload, Date savedAt) {
        byte[] contentBytes = payload.markdown.getBytes(StandardCharsets.UTF_8);
        if (contentBytes.length > PRIVATE_CLIP_BRIDGE_MAX_BYTES) {
            Toast.makeText(activity, "Readable text clip is too long to save.", Toast.LENGTH_SHORT).show();
            return;
        }

        File clipFile = null;
        boolean wroteClipFile = false;
        try {
            File clipDir = new File(activity.getCacheDir(), PRIVATE_CLIP_POC_DIR);
            if (!clipDir.exists() && !clipDir.mkdirs()) {
                Toast.makeText(activity, "Could not prepare readable text clip.", Toast.LENGTH_SHORT).show();
                return;
            }
            cleanupPrivateClipPocFiles(clipDir, System.currentTimeMillis());

            String token = createPrivateClipPocToken();
            long createdAt = savedAt.getTime();
            long expiresAt = createdAt + PRIVATE_CLIP_POC_TTL_MS;
            JSONObject extraction = new JSONObject();
            extraction.put("kind", READABLE_TEXT_CLIP_METHOD);
            extraction.put("isFullPage", false);
            extraction.put("isTruncated", payload.truncated);
            extraction.put("originalLength", originalCodePoints);
            extraction.put("savedLength", payload.savedCodePoints);
            extraction.put("originalCharacters", originalCodePoints);
            extraction.put("savedCharacters", payload.savedCodePoints);
            extraction.put("contentBytes", contentBytes.length);

            JSONObject sourceState = new JSONObject();
            sourceState.put("tabId", String.valueOf(tab.id));
            sourceState.put("pageLoadId", String.valueOf(tab.id) + ":" + activity.firstNonEmpty(tab.lastCommittedUrl, url));
            sourceState.put("urlAtExtraction", url);
            sourceState.put("titleAtExtraction", activity.firstNonEmpty(pageTitle, activity.getCurrentPageTitle(), host));

            JSONArray warnings = new JSONArray()
                    .put("Experimental readable text clip.")
                    .put("This is not a full page archive.")
                    .put("The browser WebView may cache page responses separately.");
            if (payload.truncated) {
                warnings.put("Content was truncated to the selected clip size.");
            }

            JSONObject json = new JSONObject();
            json.put("schemaVersion", 2);
            json.put("clipId", token);
            json.put("token", token);
            json.put("createdAt", createdAt);
            json.put("expiresAt", expiresAt);
            json.put("sourceUrl", url);
            json.put("sourceHost", host);
            json.put("title", pageTitle);
            json.put("requestedName", buildReadableTextClipNoteName(pageTitle, host, savedAt));
            json.put("method", READABLE_TEXT_CLIP_METHOD);
            json.put("contentType", "text/markdown");
            json.put("contentLength", contentBytes.length);
            json.put("contentSha256", sha256Hex(contentBytes));
            json.put("openAfterCreate", true);
            json.put("warnings", warnings);
            json.put("extraction", extraction);
            json.put("sourceState", sourceState);
            json.put("content", payload.markdown);

            clipFile = new File(clipDir, token + ".json");
            try (FileOutputStream output = new FileOutputStream(clipFile)) {
                output.write(json.toString().getBytes(StandardCharsets.UTF_8));
            }
            wroteClipFile = true;

            Uri bridgeUri = new Uri.Builder()
                    .scheme("obsidian")
                    .authority("browser-clip")
                    .appendQueryParameter("token", token)
                    .build();
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(bridgeUri);
            intent.setPackage(activity.getPackageName());
            activity.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            deleteQuietly(clipFile);
            Toast.makeText(activity, "Could not open Obsidian.", Toast.LENGTH_SHORT).show();
        } catch (JSONException | IOException e) {
            deleteQuietly(clipFile);
            Toast.makeText(activity, "Could not prepare readable text clip.", Toast.LENGTH_SHORT).show();
        } catch (RuntimeException e) {
            if (clipFile != null && clipFile.exists()) {
                deleteQuietly(clipFile);
                Toast.makeText(activity, wroteClipFile
                        ? "Could not open Obsidian."
                        : "Could not prepare readable text clip.", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(activity, "Could not prepare readable text clip.", Toast.LENGTH_SHORT).show();
            }
        }
    }

    void showSavePageAsMarkdownConfirmation() {
        if (htmlMarkdownTaskActive || (htmlToMarkdownWorker != null && htmlToMarkdownWorker.isBusy())) {
            Toast.makeText(activity, "A conversion is already in progress.", Toast.LENGTH_SHORT).show();
            return;
        }
        BrowserActivity.Tab tab = activity.getActiveTab();
        String url = activity.normalizeBlankUrl(activity.getCurrentUrl());
        if (tab == null || tab.webView == null || !isHttpOrHttpsUrl(url)
                || tab.currentPageHadError || tab.errorUrl != null
                || tab.mainFrameHttpErrorUrl != null || activity.isActiveErrorPageVisible(tab)) {
            Toast.makeText(activity, "Open an HTTP or HTTPS page first.", Toast.LENGTH_SHORT).show();
            return;
        }

        String message = "This processes only the current top-level page and converts a privacy-cleaned clone of its serialized DOM to Markdown."
                + "\n\nCross-origin iframe content is not captured. Passwords, text inputs, hidden inputs, textarea/select values, and contenteditable text are removed. Checkbox checked state may be retained for task lists."
                + "\n\nImages are referenced but not downloaded. This is not a complete web archive, and dynamic content may be incomplete. Logged-in pages may contain private visible content."
                + "\n\nConversion is local. HTML and Markdown are not placed in a URI, notification, or clipboard. A temporary app-private cache file is created only after you choose Save and is deleted after import or failure."
                + "\n\nThe browser WebView may retain HTTP response cache separately; this feature does not clear it.";

        new AlertDialog.Builder(activity)
                .setTitle("Save page as Markdown?")
                .setMessage(message)
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Continue", (dialog, which) -> beginHtmlMarkdownCapture(tab, url))
                .show();
    }

    private void beginHtmlMarkdownCapture(BrowserActivity.Tab tab, String expectedUrl) {
        if (htmlMarkdownTaskActive || tab == null || tab.webView == null || !activity.isActiveTab(tab)) {
            Toast.makeText(activity, "A conversion is already in progress.", Toast.LENGTH_SHORT).show();
            return;
        }
        htmlMarkdownTaskActive = true;
        int generation = ++htmlMarkdownTaskGeneration;
        showHtmlMarkdownProgress("Capturing page…");
        tab.webView.evaluateJavascript(buildHtmlCaptureJavascript(), rawResult ->
                handleHtmlCaptureResult(tab, expectedUrl, generation, rawResult));
    }

    private String buildHtmlCaptureJavascript() {
        return "(function(){'use strict';try{"
                + "var original=document.documentElement;if(!original){return JSON.stringify({ok:false,error:'NO_DOCUMENT'});}"
                + "var clone=original.cloneNode(true);"
                + "function drop(node){if(node&&node.parentNode){node.parentNode.removeChild(node);}}"
                + "var removed=clone.querySelectorAll('script,style,noscript,template,iframe,object,embed,canvas,svg,meta,link,base,form,[hidden],[aria-hidden=\\\"true\\\"],[contenteditable]');"
                + "for(var i=0;i<removed.length;i++){drop(removed[i]);}"
                + "var elements=clone.querySelectorAll('*');"
                + "for(var j=0;j<elements.length;j++){var el=elements[j];if(!el||!el.parentNode){continue;}"
                + "var tag=String(el.tagName||'').toLowerCase();"
                + "if(tag==='textarea'||tag==='select'){drop(el);continue;}"
                + "if(tag==='input'){var type=String(el.getAttribute('type')||'text').toLowerCase();"
                + "if(type!=='checkbox'){drop(el);continue;}var checked=!!el.checked||el.hasAttribute('checked');"
                + "while(el.attributes.length){el.removeAttribute(el.attributes[0].name);}el.setAttribute('type','checkbox');if(checked){el.setAttribute('checked','');}continue;}"
                + "for(var k=el.attributes.length-1;k>=0;k--){var attr=el.attributes[k];var name=String(attr.name||'').toLowerCase();"
                + "if(name.indexOf('on')===0||name==='srcdoc'||name==='action'||name==='formaction'||name==='value'||name==='selected'||name==='contenteditable'||name.indexOf('data-')===0){el.removeAttribute(attr.name);continue;}"
                + "if(name==='href'||name==='src'||name==='xlink:href'){var probe=String(attr.value||'').replace(/[\\u0000-\\u0020\\u007f-\\u009f]/g,'').toLowerCase();"
                + "if(/^(javascript|data|file|content|blob|intent|about|chrome|resource|vbscript):/.test(probe)){el.removeAttribute(attr.name);}}}"
                + "}"
                + "var html='<!doctype html>\\n'+clone.outerHTML;"
                + "if(typeof TextEncoder==='function'&&(new TextEncoder()).encode(html).length>8388608){return JSON.stringify({ok:false,error:'HTML_LIMIT_EXCEEDED'});}"
                + "return JSON.stringify({ok:true,html:html,url:String(location.href||''),title:String(document.title||''),capturedAt:Date.now()});"
                + "}catch(ignored){return JSON.stringify({ok:false,error:'CAPTURE_FAILED'});}})();";
    }

    private void handleHtmlCaptureResult(BrowserActivity.Tab tab, String expectedUrl, int generation, String rawResult) {
        if (!isCurrentHtmlMarkdownTask(generation) || tab == null || tab.webView == null
                || !activity.isActiveTab(tab)) {
            failHtmlMarkdownTask("The page changed before capture completed.");
            return;
        }
        try {
            Object outer = new JSONTokener(rawResult == null ? "null" : rawResult).nextValue();
            if (!(outer instanceof String)) {
                failHtmlMarkdownTask("Could not capture this page safely.");
                return;
            }
            JSONObject capture = new JSONObject((String) outer);
            if (!capture.optBoolean("ok", false)) {
                String code = capture.optString("error", "");
                failHtmlMarkdownTask("HTML_LIMIT_EXCEEDED".equals(code)
                        ? "This page is too large to convert safely."
                        : "Could not capture this page safely.");
                return;
            }
            Object htmlValue = capture.opt("html");
            Object urlValue = capture.opt("url");
            Object titleValue = capture.opt("title");
            if (!(htmlValue instanceof String) || !(urlValue instanceof String)
                    || !(titleValue instanceof String)) {
                failHtmlMarkdownTask("Could not capture this page safely.");
                return;
            }
            String html = (String) htmlValue;
            String sourceUrl = (String) urlValue;
            String capturedTitle = (String) titleValue;
            if (!isHttpOrHttpsUrl(sourceUrl) || !isHttpOrHttpsUrl(expectedUrl)
                    || utf8Length(sourceUrl) > HTML_MARKDOWN_SOURCE_URL_MAX_BYTES) {
                html = null;
                failHtmlMarkdownTask("Open an HTTP or HTTPS page first.");
                return;
            }
            int htmlBytes = utf8Length(html);
            if (htmlBytes <= 0 || htmlBytes > HtmlToMarkdownWorker.MAX_HTML_BYTES) {
                html = null;
                failHtmlMarkdownTask("This page is too large to convert safely.");
                return;
            }
            if (htmlBytes > HtmlToMarkdownWorker.HTML_SOFT_LIMIT_BYTES) {
                dismissHtmlMarkdownProgress();
                final String largeHtml = html;
                new AlertDialog.Builder(activity)
                        .setTitle("Large page")
                        .setMessage("This is a large page (" + htmlBytes
                                + " bytes). Conversion may use more memory and take longer.")
                        .setNegativeButton("Cancel", (dialog, which) -> cancelHtmlMarkdownTask(false))
                        .setPositiveButton("Continue", (dialog, which) ->
                                startHtmlMarkdownConversion(largeHtml, sourceUrl, capturedTitle,
                                        htmlBytes, generation))
                        .setOnCancelListener(dialog -> cancelHtmlMarkdownTask(false))
                        .show();
            } else {
                startHtmlMarkdownConversion(html, sourceUrl, capturedTitle, htmlBytes, generation);
            }
        } catch (JSONException | RuntimeException error) {
            failHtmlMarkdownTask("Could not capture this page safely.");
        } catch (OutOfMemoryError error) {
            failHtmlMarkdownTask("The page could not be converted safely on this device.");
        }
    }

    private void startHtmlMarkdownConversion(String html, String sourceUrl, String capturedTitle,
                                             int htmlBytes, int generation) {
        if (!isCurrentHtmlMarkdownTask(generation) || html == null) return;
        if (htmlToMarkdownWorker == null) {
            htmlToMarkdownWorker = new HtmlToMarkdownWorker(activity);
        }
        showHtmlMarkdownProgress("Converting to Markdown…");
        boolean accepted = htmlToMarkdownWorker.convert(html, sourceUrl, capturedTitle,
                new HtmlToMarkdownWorker.Callback() {
                    @Override
                    public void onSuccess(HtmlToMarkdownWorker.Result result) {
                        if (!isCurrentHtmlMarkdownTask(generation)) return;
                        updateHtmlMarkdownProgress("Preparing preview…");
                        dismissHtmlMarkdownProgress();
                        showHtmlMarkdownPreview(result, sourceUrl, capturedTitle, generation);
                    }

                    @Override
                    public void onError(String errorCode) {
                        if (!isCurrentHtmlMarkdownTask(generation)) return;
                        if ("CONVERSION_TIMEOUT".equals(errorCode)) {
                            failHtmlMarkdownTask("Conversion timed out after "
                                    + (htmlBytes > HtmlToMarkdownWorker.HTML_SOFT_LIMIT_BYTES ? 20 : 10)
                                    + " seconds.");
                        } else if ("EMPTY_MARKDOWN".equals(errorCode)) {
                            failHtmlMarkdownTask("No readable Markdown content was produced.");
                        } else if ("MARKDOWN_LIMIT_EXCEEDED".equals(errorCode)) {
                            failHtmlMarkdownTask("The converted Markdown is larger than 4 MiB and cannot be saved safely.");
                        } else if ("WORKER_BUSY".equals(errorCode)) {
                            failHtmlMarkdownTask("A conversion is already in progress.");
                        } else if ("OUT_OF_MEMORY".equals(errorCode)) {
                            failHtmlMarkdownTask("The page could not be converted safely on this device.");
                        } else {
                            failHtmlMarkdownTask("Could not convert this page to Markdown.");
                        }
                    }
                });
        if (!accepted) {
            failHtmlMarkdownTask("Could not start the local converter.");
        }
    }

    private void showHtmlMarkdownProgress(String stage) {
        dismissHtmlMarkdownProgress();
        LinearLayout content = new LinearLayout(activity);
        content.setOrientation(LinearLayout.VERTICAL);
        int padding = activity.dp(24);
        content.setPadding(padding, activity.dp(12), padding, 0);
        ProgressBar spinner = new ProgressBar(activity);
        content.addView(spinner, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        htmlMarkdownProgressMessage = new TextView(activity);
        htmlMarkdownProgressMessage.setText(stage);
        htmlMarkdownProgressMessage.setTextSize(16);
        LinearLayout.LayoutParams messageParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        messageParams.topMargin = activity.dp(12);
        content.addView(htmlMarkdownProgressMessage, messageParams);

        htmlMarkdownProgressDialog = new AlertDialog.Builder(activity)
                .setTitle("Save page as Markdown")
                .setView(content)
                .setNegativeButton("Cancel", null)
                .setCancelable(false)
                .create();
        htmlMarkdownProgressDialog.setOnShowListener(dialog ->
                htmlMarkdownProgressDialog.getButton(AlertDialog.BUTTON_NEGATIVE)
                        .setOnClickListener(view -> cancelHtmlMarkdownTask(true)));
        htmlMarkdownProgressDialog.show();
    }

    private void updateHtmlMarkdownProgress(String stage) {
        if (htmlMarkdownProgressMessage != null) {
            htmlMarkdownProgressMessage.setText(stage);
        }
    }

    private void dismissHtmlMarkdownProgress() {
        AlertDialog dialog = htmlMarkdownProgressDialog;
        htmlMarkdownProgressDialog = null;
        htmlMarkdownProgressMessage = null;
        if (dialog != null && dialog.isShowing()) {
            dialog.dismiss();
        }
    }

    void cancelHtmlMarkdownTask(boolean showMessage) {
        boolean wasActive = htmlMarkdownTaskActive;
        htmlMarkdownTaskActive = false;
        htmlMarkdownTaskGeneration++;
        if (htmlToMarkdownWorker != null && htmlToMarkdownWorker.isBusy()) {
            htmlToMarkdownWorker.cancel();
        }
        dismissHtmlMarkdownProgress();
        if (showMessage && wasActive) {
            Toast.makeText(activity, "Conversion canceled.", Toast.LENGTH_SHORT).show();
        }
    }

    private void failHtmlMarkdownTask(String message) {
        htmlMarkdownTaskActive = false;
        htmlMarkdownTaskGeneration++;
        dismissHtmlMarkdownProgress();
        Toast.makeText(activity, message, Toast.LENGTH_LONG).show();
    }

    private boolean isCurrentHtmlMarkdownTask(int generation) {
        return htmlMarkdownTaskActive && generation == htmlMarkdownTaskGeneration;
    }

    private void showHtmlMarkdownPreview(HtmlToMarkdownWorker.Result result, String sourceUrl,
                                         String capturedTitle, int generation) {
        if (!isCurrentHtmlMarkdownTask(generation) || result == null) {
            return;
        }
        String fallbackTitle = activity.firstNonEmpty(result.title, capturedTitle,
                titleFromHttpUrl(sourceUrl), "Web clip");
        String initialTitle = sanitizeHtmlMarkdownNoteName(fallbackTitle);

        ScrollView scroll = new ScrollView(activity);
        LinearLayout content = new LinearLayout(activity);
        content.setOrientation(LinearLayout.VERTICAL);
        int padding = activity.dp(20);
        content.setPadding(padding, activity.dp(8), padding, activity.dp(16));
        scroll.addView(content, new ScrollView.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        EditText titleInput = new EditText(activity);
        titleInput.setSingleLine(true);
        titleInput.setHint("Note title");
        titleInput.setFilters(new InputFilter[]{new InputFilter.LengthFilter(400)});
        titleInput.setText(initialTitle);
        titleInput.setSelectAllOnFocus(true);
        content.addView(titleInput, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        TextView details = new TextView(activity);
        details.setText((result.markdownBytes > HtmlToMarkdownWorker.MARKDOWN_SOFT_LIMIT_BYTES
                ? "Large Markdown result: the complete content will be saved; only the preview is clipped.\n"
                : "") + "Source: " + sourceUrl
                + "\nHTML size: " + result.htmlBytes + " bytes"
                + "\nMarkdown size: " + result.markdownBytes + " bytes"
                + "\nConversion time: " + String.format(Locale.US, "%.1f ms", result.elapsedMs)
                + "\nWarnings: " + result.warningCount());
        details.setTextIsSelectable(true);
        LinearLayout.LayoutParams detailsParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        detailsParams.topMargin = activity.dp(10);
        content.addView(details, detailsParams);

        int markdownCodePoints = result.markdown.codePointCount(0, result.markdown.length());
        String preview = limitCodePoints(result.markdown, HTML_MARKDOWN_PREVIEW_CODE_POINTS);
        if (markdownCodePoints > HTML_MARKDOWN_PREVIEW_CODE_POINTS) {
            preview += "\n\nPreview truncated for display. The complete Markdown will be saved.";
        }
        TextView previewView = new TextView(activity);
        previewView.setText(preview);
        previewView.setTextIsSelectable(true);
        previewView.setTextSize(14);
        LinearLayout.LayoutParams previewParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        previewParams.topMargin = activity.dp(14);
        content.addView(previewView, previewParams);

        AlertDialog previewDialog = new AlertDialog.Builder(activity)
                .setTitle("Markdown preview")
                .setView(scroll)
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Save", null)
                .create();
        previewDialog.setOnDismissListener(dialog -> {
            if (isCurrentHtmlMarkdownTask(generation)) {
                htmlMarkdownTaskActive = false;
                htmlMarkdownTaskGeneration++;
            }
            previewView.setText("");
            titleInput.setText("");
        });
        previewDialog.setOnShowListener(dialog -> {
            previewDialog.getButton(AlertDialog.BUTTON_NEGATIVE).setOnClickListener(view ->
                    previewDialog.dismiss());
            previewDialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(view -> {
                if (!isCurrentHtmlMarkdownTask(generation)) {
                    previewDialog.dismiss();
                    return;
                }
                String noteName = sanitizeHtmlMarkdownNoteName(titleInput.getText().toString());
                if (writeAndOpenHtmlMarkdownClip(noteName, sourceUrl, capturedTitle, result.markdown)) {
                    previewDialog.dismiss();
                }
            });
        });
        previewDialog.show();
    }

    private boolean writeAndOpenHtmlMarkdownClip(String noteName, String sourceUrl,
                                                 String sourceTitle, String bodyMarkdown) {
        if (!isHttpOrHttpsUrl(sourceUrl) || utf8Length(sourceUrl) > HTML_MARKDOWN_SOURCE_URL_MAX_BYTES) {
            Toast.makeText(activity, "Could not prepare the Markdown clip.", Toast.LENGTH_SHORT).show();
            return false;
        }
        String safeName = sanitizeHtmlMarkdownNoteName(noteName);
        String safeSourceTitle = limitUtf8Bytes(removeControlCharacters(
                activity.firstNonEmpty(sourceTitle, safeName)), HTML_MARKDOWN_SOURCE_TITLE_MAX_BYTES);
        long createdAt = System.currentTimeMillis();
        long expiresAt = createdAt + PRIVATE_CLIP_POC_TTL_MS;
        String finalMarkdown = buildHtmlMarkdownFrontmatter(
                safeName, sourceUrl, formatUtcIso8601(new Date(createdAt)), bodyMarkdown);
        int markdownBytes = utf8Length(finalMarkdown);
        if (markdownBytes <= 0 || markdownBytes > HtmlToMarkdownWorker.MAX_MARKDOWN_BYTES) {
            finalMarkdown = null;
            Toast.makeText(activity, "The converted Markdown is too large to save safely.", Toast.LENGTH_SHORT).show();
            return false;
        }

        File temporaryFile = null;
        File finalFile = null;
        try {
            File clipDir = new File(activity.getCacheDir(), PRIVATE_CLIP_POC_DIR);
            if (!clipDir.exists() && !clipDir.mkdirs()) {
                Toast.makeText(activity, "Could not prepare the Markdown clip.", Toast.LENGTH_SHORT).show();
                return false;
            }
            cleanupExpiredHtmlMarkdownTokenFiles(clipDir, createdAt);
            String token = null;
            for (int attempt = 0; attempt < 5; attempt++) {
                String candidate = createPrivateClipPocToken();
                File candidateFinal = new File(clipDir, candidate + ".json");
                File candidateTemp = new File(clipDir, candidate + ".tmp");
                if (!candidateFinal.exists() && !candidateTemp.exists()) {
                    token = candidate;
                    finalFile = candidateFinal;
                    temporaryFile = candidateTemp;
                    break;
                }
            }
            if (token == null || finalFile == null || temporaryFile == null) {
                Toast.makeText(activity, "Could not prepare the Markdown clip.", Toast.LENGTH_SHORT).show();
                return false;
            }

            String canonical = "3\u0000" + HTML_MARKDOWN_CLIP_KIND + "\u0000"
                    + createdAt + "\u0000" + expiresAt + "\u0000"
                    + sourceUrl + "\u0000" + safeSourceTitle + "\u0000"
                    + safeName + "\u0000" + finalMarkdown;
            String checksum = sha256Hex(canonical.getBytes(StandardCharsets.UTF_8));
            if (!checksum.matches("[0-9a-f]{64}")) {
                Toast.makeText(activity, "Could not prepare the Markdown clip.", Toast.LENGTH_SHORT).show();
                return false;
            }

            JSONObject json = new JSONObject();
            json.put("schemaVersion", 3);
            json.put("kind", HTML_MARKDOWN_CLIP_KIND);
            json.put("createdAt", createdAt);
            json.put("expiresAt", expiresAt);
            json.put("sourceUrl", sourceUrl);
            json.put("sourceTitle", safeSourceTitle);
            json.put("noteName", safeName);
            json.put("markdown", finalMarkdown);
            json.put("checksum", checksum);
            byte[] jsonBytes = json.toString().getBytes(StandardCharsets.UTF_8);
            if (jsonBytes.length > HTML_MARKDOWN_SCHEMA_MAX_BYTES) {
                Toast.makeText(activity, "The Markdown clip is too large to save safely.", Toast.LENGTH_SHORT).show();
                return false;
            }
            try (FileOutputStream output = new FileOutputStream(temporaryFile, false)) {
                output.write(jsonBytes);
                output.flush();
                output.getFD().sync();
            }
            if (finalFile.exists() || !temporaryFile.renameTo(finalFile)) {
                deleteQuietly(temporaryFile);
                Toast.makeText(activity, "Could not prepare the Markdown clip.", Toast.LENGTH_SHORT).show();
                return false;
            }

            Uri bridgeUri = new Uri.Builder()
                    .scheme("obsidian")
                    .authority("browser-clip")
                    .appendQueryParameter("token", token)
                    .build();
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(bridgeUri);
            intent.setPackage(activity.getPackageName());
            activity.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException error) {
            deleteQuietly(temporaryFile);
            deleteQuietly(finalFile);
            Toast.makeText(activity, "Could not open Obsidian.", Toast.LENGTH_SHORT).show();
        } catch (JSONException | IOException | RuntimeException error) {
            deleteQuietly(temporaryFile);
            deleteQuietly(finalFile);
            Toast.makeText(activity, "Could not prepare the Markdown clip.", Toast.LENGTH_SHORT).show();
        }
        return false;
    }

    private void cleanupExpiredHtmlMarkdownTokenFiles(File clipDir, long now) {
        File[] files = clipDir.listFiles((dir, name) -> name != null
                && name.matches("^[A-Za-z0-9_-]{43}\\.json$"));
        if (files == null) {
            return;
        }
        for (File file : files) {
            if (now - file.lastModified() > PRIVATE_CLIP_POC_TTL_MS) {
                deleteQuietly(file);
            }
        }
    }

    private String buildHtmlMarkdownFrontmatter(String title, String sourceUrl,
                                                String createdUtc, String bodyMarkdown) {
        return "---\n"
                + "title: " + JSONObject.quote(title) + "\n"
                + "source: " + JSONObject.quote(sourceUrl) + "\n"
                + "created: " + JSONObject.quote(createdUtc) + "\n"
                + "---\n\n"
                + activity.firstNonEmpty(bodyMarkdown, "");
    }

    private String sanitizeHtmlMarkdownNoteName(String value) {
        String source = activity.firstNonEmpty(value, "Web clip");
        StringBuilder safe = new StringBuilder();
        boolean previousWhitespace = false;
        for (int offset = 0; offset < source.length()
                && safe.codePointCount(0, safe.length()) < HTML_MARKDOWN_NOTE_NAME_MAX_CODE_POINTS; ) {
            int codePoint = source.codePointAt(offset);
            offset += Character.charCount(codePoint);
            if (Character.isISOControl(codePoint) || codePoint == '/' || codePoint == '\\'
                    || codePoint == ':' || codePoint == '*' || codePoint == '?'
                    || codePoint == '"' || codePoint == '<' || codePoint == '>' || codePoint == '|') {
                continue;
            }
            if (Character.isWhitespace(codePoint)) {
                if (!previousWhitespace && safe.length() > 0) {
                    safe.append(' ');
                    previousWhitespace = true;
                }
            } else {
                safe.appendCodePoint(codePoint);
                previousWhitespace = false;
            }
        }
        String result = safe.toString().trim();
        if (result.isEmpty() || ".".equals(result) || "..".equals(result)) {
            return "Web clip";
        }
        return result;
    }

    private String removeControlCharacters(String value) {
        if (value == null) {
            return "";
        }
        StringBuilder result = new StringBuilder(value.length());
        for (int offset = 0; offset < value.length(); ) {
            int codePoint = value.codePointAt(offset);
            offset += Character.charCount(codePoint);
            if (!Character.isISOControl(codePoint)) {
                result.appendCodePoint(codePoint);
            }
        }
        return result.toString().trim();
    }

    private String titleFromHttpUrl(String url) {
        Uri uri = activity.parseUri(url);
        if (uri == null) {
            return "Web clip";
        }
        String path = uri.getLastPathSegment();
        return activity.firstNonEmpty(path, uri.getHost(), "Web clip");
    }

    private String formatUtcIso8601(Date date) {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        format.setTimeZone(TimeZone.getTimeZone("UTC"));
        return format.format(date == null ? new Date() : date);
    }

    private boolean isHttpOrHttpsUrl(String url) {
        if (url == null || url.isEmpty() || utf8Length(url) > HTML_MARKDOWN_SOURCE_URL_MAX_BYTES) {
            return false;
        }
        for (int i = 0; i < url.length(); i++) {
            char character = url.charAt(i);
            if (character <= 31 || character == 127) {
                return false;
            }
        }
        Uri uri = activity.parseUri(url);
        if (uri == null) {
            return false;
        }
        String scheme = uri.getScheme();
        return scheme != null && ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme))
                && !TextUtils.isEmpty(uri.getHost());
    }

    void showPrivateClipPocDialog() {
        final int[] selectedBytes = {1024};
        LinearLayout dialogView = new LinearLayout(activity);
        dialogView.setOrientation(LinearLayout.VERTICAL);
        int horizontalPadding = activity.dp(24);
        dialogView.setPadding(horizontalPadding, activity.dp(8), horizontalPadding, 0);

        TextView messageView = new TextView(activity);
        messageView.setText("This writes a synthetic test payload to app-private cache and opens Obsidian with a one-time token. It does not save page content."
                + "\n\nPayload size: 1 KB (1024 bytes)"
                + "\nThis is synthetic payload only, not page content.");
        messageView.setTextSize(16);
        dialogView.addView(messageView, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));

        RadioGroup sizeGroup = new RadioGroup(activity);
        sizeGroup.setOrientation(RadioGroup.VERTICAL);
        int[] sizes = new int[]{1024, 5 * 1024, PRIVATE_CLIP_POC_MAX_BYTES};
        String[] sizeLabels = new String[]{"1 KB (1024 bytes)", "5 KB (5120 bytes)", "10 KB (10240 bytes)"};
        for (int i = 0; i < sizeLabels.length; i++) {
            RadioButton button = new RadioButton(activity);
            button.setText(sizeLabels[i]);
            button.setId(View.generateViewId());
            button.setTag(sizes[i]);
            sizeGroup.addView(button, new RadioGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            ));
            if (i == 0) {
                button.setChecked(true);
            }
        }
        sizeGroup.setOnCheckedChangeListener((group, checkedId) -> {
            View checked = group.findViewById(checkedId);
            Object tag = checked == null ? null : checked.getTag();
            if (tag instanceof Integer) {
                selectedBytes[0] = (Integer) tag;
                messageView.setText("This writes a synthetic test payload to app-private cache and opens Obsidian with a one-time token. It does not save page content."
                        + "\n\nPayload size: " + ((Integer) tag / 1024) + " KB (" + tag + " bytes)"
                        + "\nThis is synthetic payload only, not page content.");
            }
        });
        dialogView.addView(sizeGroup, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));

        new AlertDialog.Builder(activity)
                .setTitle("Create private clip POC note?")
                .setView(dialogView)
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Save", (dialog, which) -> createPrivateClipPoc(selectedBytes[0]))
                .show();
    }

    private void createPrivateClipPoc(int payloadBytes) {
        if (payloadBytes <= 0 || payloadBytes > PRIVATE_CLIP_POC_MAX_BYTES) {
            Toast.makeText(activity, "Could not prepare private clip.", Toast.LENGTH_SHORT).show();
            return;
        }

        File clipFile = null;
        boolean wroteClipFile = false;
        try {
            File clipDir = new File(activity.getCacheDir(), PRIVATE_CLIP_POC_DIR);
            if (!clipDir.exists() && !clipDir.mkdirs()) {
                Toast.makeText(activity, "Could not prepare private clip.", Toast.LENGTH_SHORT).show();
                return;
            }
            cleanupPrivateClipPocFiles(clipDir, System.currentTimeMillis());

            String token = createPrivateClipPocToken();
            Date nowDate = new Date();
            long createdAt = nowDate.getTime();
            long expiresAt = createdAt + PRIVATE_CLIP_POC_TTL_MS;
            String content = buildPrivateClipPocContent(payloadBytes);
            byte[] contentBytes = content.getBytes(StandardCharsets.UTF_8);
            if (contentBytes.length != payloadBytes) {
                Toast.makeText(activity, "Could not prepare private clip.", Toast.LENGTH_SHORT).show();
                return;
            }

            JSONObject json = new JSONObject();
            json.put("schemaVersion", 1);
            json.put("clipId", token);
            json.put("token", token);
            json.put("createdAt", createdAt);
            json.put("expiresAt", expiresAt);
            json.put("sourceUrl", "about:poc");
            json.put("sourceHost", "Private clip POC");
            json.put("title", "Private Clip POC");
            json.put("requestedName", "Private Clip POC - "
                    + formatNoteTimestamp(nowDate, "yyyyMMdd-HHmmss"));
            json.put("method", PRIVATE_CLIP_POC_METHOD);
            json.put("contentType", "text/markdown");
            json.put("contentLength", contentBytes.length);
            json.put("contentSha256", sha256Hex(contentBytes));
            json.put("openAfterCreate", true);
            json.put("warnings", new JSONArray().put("Synthetic payload only. Not page content."));
            json.put("content", content);

            clipFile = new File(clipDir, token + ".json");
            try (FileOutputStream output = new FileOutputStream(clipFile)) {
                output.write(json.toString().getBytes(StandardCharsets.UTF_8));
            }
            wroteClipFile = true;

            Uri bridgeUri = new Uri.Builder()
                    .scheme("obsidian")
                    .authority("browser-clip")
                    .appendQueryParameter("token", token)
                    .build();
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(bridgeUri);
            intent.setPackage(activity.getPackageName());
            activity.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            deleteQuietly(clipFile);
            Toast.makeText(activity, "Could not open Obsidian.", Toast.LENGTH_SHORT).show();
        } catch (JSONException | IOException e) {
            deleteQuietly(clipFile);
            Toast.makeText(activity, "Could not prepare private clip.", Toast.LENGTH_SHORT).show();
        } catch (RuntimeException e) {
            if (clipFile != null && clipFile.exists()) {
                deleteQuietly(clipFile);
                Toast.makeText(activity, wroteClipFile
                        ? "Could not open Obsidian."
                        : "Could not prepare private clip.", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(activity, "Could not prepare private clip.", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private String createPrivateClipPocToken() {
        byte[] bytes = new byte[32];
        new SecureRandom().nextBytes(bytes);
        return Base64.encodeToString(bytes, Base64.URL_SAFE | Base64.NO_WRAP | Base64.NO_PADDING);
    }

    private String buildPrivateClipPocContent(int targetBytes) {
        String content = "# Private Clip POC\n\n"
                + privateClipPocSecret() + "\n\n"
                + "Method: " + PRIVATE_CLIP_POC_METHOD + "\n"
                + "Payload size: " + targetBytes + "\n\n"
                + "Synthetic payload only. Not page content.\n"
                + "English: private cache token bridge test.\n"
                + "\u4e2d\u6587\uff1a\u8fd9\u662f\u5408\u6210\u6d4b\u8bd5\u5185\u5bb9\uff0c\u4e0d\u662f\u7f51\u9875\u6b63\u6587\u3002\n"
                + "Emoji: \uD83D\uDD12 \u2705\n"
                + "Markdown: **bold** _italic_ `code` [link](about:poc) # ! < > &\n\n"
                + "Padding:\n";
        String pattern = "private-cache-token-poc synthetic padding 0123456789 ABC xyz.\n";
        StringBuilder builder = new StringBuilder(content);
        while (utf8Length(builder.toString()) + pattern.length() <= targetBytes) {
            builder.append(pattern);
        }
        while (utf8Length(builder.toString()) < targetBytes) {
            builder.append('.');
        }
        return builder.toString();
    }

    private String privateClipPocSecret() {
        int[] codePoints = new int[]{
                83, 69, 67, 82, 69, 84, 95, 80, 82, 73, 86, 65, 84, 69, 95, 67,
                76, 73, 80, 95, 57, 66, 56, 49, 95, 68, 79, 95, 78, 79, 84, 95,
                76, 79, 71
        };
        StringBuilder builder = new StringBuilder(codePoints.length);
        for (int codePoint : codePoints) {
            builder.appendCodePoint(codePoint);
        }
        return builder.toString();
    }

    private void cleanupPrivateClipPocFiles(File clipDir, long now) {
        File[] files = clipDir.listFiles((dir, name) -> name != null && name.endsWith(".json"));
        if (files == null) {
            return;
        }
        for (File file : files) {
            if (now - file.lastModified() > PRIVATE_CLIP_POC_TTL_MS) {
                deleteQuietly(file);
            }
        }

        File[] remaining = clipDir.listFiles((dir, name) -> name != null && name.endsWith(".json"));
        if (remaining == null || remaining.length <= PRIVATE_CLIP_POC_MAX_CLIPS) {
            return;
        }
        Arrays.sort(remaining, Comparator.comparingLong(File::lastModified));
        for (int i = 0; i < remaining.length - PRIVATE_CLIP_POC_MAX_CLIPS; i++) {
            deleteQuietly(remaining[i]);
        }
    }

    int utf8Length(String value) {
        return value == null ? 0 : value.getBytes(StandardCharsets.UTF_8).length;
    }

    private String sha256Hex(byte[] bytes) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(bytes);
            StringBuilder builder = new StringBuilder(hash.length * 2);
            for (byte b : hash) {
                builder.append(String.format(Locale.US, "%02x", b & 0xff));
            }
            return builder.toString();
        } catch (Exception e) {
            return "";
        }
    }

    private void deleteQuietly(File file) {
        if (file != null) {
            try {
                file.delete();
            } catch (RuntimeException ignored) {
            }
        }
    }

    private void openObsidianNewNote(String noteName, String markdownContent) {
        openObsidianNewNote(noteName, markdownContent, "This page link is too long to save as a note.");
    }

    private void openObsidianNewNote(String noteName, String markdownContent, String tooLongMessage) {
        Uri noteUri = new Uri.Builder()
                .scheme("obsidian")
                .authority("new")
                .appendQueryParameter("name", noteName)
                .appendQueryParameter("content", markdownContent)
                .build();
        if (noteUri.toString().length() > MAX_NOTE_URI_LENGTH) {
            Toast.makeText(activity, tooLongMessage, Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setData(noteUri);
        intent.setPackage(activity.getPackageName());
        try {
            activity.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(activity, "Could not open Obsidian.", Toast.LENGTH_SHORT).show();
        } catch (RuntimeException e) {
            Toast.makeText(activity, "Could not open Obsidian.", Toast.LENGTH_SHORT).show();
        }
    }

    private String buildSelectedTextNoteMarkdown(String pageTitle, String host, String url, String selectedText, Date savedAt) {
        String saved = formatNoteTimestamp(savedAt, "yyyy-MM-dd HH:mm:ss");
        return "# " + escapeMarkdownText(activity.firstNonEmpty(pageTitle, host, "Web page")) + "\n\n"
                + quoteSelectedText(selectedText) + "\n\n"
                + "Source: [" + escapeMarkdownText(activity.firstNonEmpty(host, "Web page")) + "]("
                + escapeMarkdownLinkTarget(url) + ")\n\n"
                + "Saved: " + saved + "\n\n"
                + "Method: selected-text\n";
    }

    private String buildPageExcerptNoteMarkdown(String pageTitle, String host, String url, String excerpt, String method, Date savedAt) {
        String saved = formatNoteTimestamp(savedAt, "yyyy-MM-dd HH:mm:ss");
        return "# " + escapeMarkdownText(activity.firstNonEmpty(pageTitle, host, "Web page")) + "\n\n"
                + quoteSelectedText(excerpt) + "\n\n"
                + "Source: [" + escapeMarkdownText(activity.firstNonEmpty(host, "Web page")) + "]("
                + escapeMarkdownLinkTarget(url) + ")\n\n"
                + "Saved: " + saved + "\n\n"
                + "Method: " + activity.firstNonEmpty(method, "readability-excerpt") + "\n";
    }

    private String buildReadableTextClipMarkdown(String pageTitle, String host, String url, String clipText,
                                                 int originalLength, int savedLength, boolean truncated, Date savedAt) {
        String saved = formatNoteTimestamp(savedAt, "yyyy-MM-dd HH:mm:ss");
        StringBuilder builder = new StringBuilder();
        builder.append("# ")
                .append(escapeMarkdownText(activity.firstNonEmpty(pageTitle, host, "Readable text clip")))
                .append("\n\n")
                .append(activity.firstNonEmpty(clipText, ""))
                .append("\n\n---\n\n")
                .append("Source: [")
                .append(escapeMarkdownText(activity.firstNonEmpty(host, "Readable text clip")))
                .append("](")
                .append(escapeMarkdownLinkTarget(url))
                .append(")\n")
                .append("Saved: ")
                .append(saved)
                .append("\n")
                .append("Method: ")
                .append(READABLE_TEXT_CLIP_METHOD)
                .append("\n")
                .append("Original length: ")
                .append(originalLength)
                .append("\n")
                .append("Saved length: ")
                .append(savedLength)
                .append("\n")
                .append("Truncated: ")
                .append(truncated ? "yes" : "no")
                .append("\n")
                .append("Warnings:\n")
                .append("- Experimental readable text clip.\n")
                .append("- This is not a full page archive.\n")
                .append("- The browser WebView may cache page responses separately.\n");
        if (truncated) {
            builder.append("- Content was truncated to the selected clip size.\n");
        }
        return builder.toString();
    }

    private String quoteSelectedText(String selectedText) {
        String[] lines = selectedText == null ? new String[0] : selectedText.split("\n", -1);
        StringBuilder builder = new StringBuilder(selectedText == null ? 0 : selectedText.length() + lines.length * 2);
        for (int i = 0; i < lines.length; i++) {
            if (i > 0) {
                builder.append('\n');
            }
            if (lines[i].isEmpty()) {
                builder.append('>');
            } else {
                builder.append("> ").append(lines[i]);
            }
        }
        return builder.toString();
    }

    private String buildSelectedTextNoteName(String pageTitle, String host, Date savedAt) {
        String baseName = sanitizeNoteBasename(activity.firstNonEmpty(pageTitle, host, "Selected text"));
        String timestamp = formatNoteTimestamp(savedAt, "yyyyMMdd-HHmmss");
        return baseName + " selection - " + timestamp;
    }

    private String buildPageExcerptNoteName(String pageTitle, String host, Date savedAt) {
        String baseName = sanitizeNoteBasename(activity.firstNonEmpty(pageTitle, host, "Page excerpt"));
        String timestamp = formatNoteTimestamp(savedAt, "yyyyMMdd-HHmmss");
        return baseName + " excerpt - " + timestamp;
    }

    private String buildReadableTextClipNoteName(String pageTitle, String host, Date savedAt) {
        String baseName = sanitizeNoteBasename(activity.firstNonEmpty(pageTitle, host, "Readable text clip"));
        String timestamp = formatNoteTimestamp(savedAt, "yyyyMMdd-HHmmss");
        return baseName + " text clip - " + timestamp;
    }

    private String buildLinkNoteMarkdown(String pageTitle, String host, String url, Date savedAt) {
        String saved = formatNoteTimestamp(savedAt, "yyyy-MM-dd HH:mm:ss");
        return "# " + escapeMarkdownText(activity.firstNonEmpty(pageTitle, host, "Web page")) + "\n\n"
                + "Source: [" + escapeMarkdownText(activity.firstNonEmpty(host, "Web page")) + "]("
                + escapeMarkdownLinkTarget(url) + ")\n\n"
                + "URL: " + url + "\n\n"
                + "Saved: " + saved + "\n";
    }

    private String buildLinkNoteName(String pageTitle, String host, Date savedAt) {
        String baseName = sanitizeNoteBasename(activity.firstNonEmpty(pageTitle, host, "Web page"));
        String timestamp = formatNoteTimestamp(savedAt, "yyyyMMdd-HHmmss");
        return baseName + " - " + timestamp;
    }

    private String sanitizeNoteBasename(String value) {
        String source = activity.firstNonEmpty(value, "Web page");
        StringBuilder builder = new StringBuilder(source.length());
        boolean lastWasWhitespace = false;
        boolean lastWasDash = false;
        for (int offset = 0; offset < source.length(); ) {
            int codePoint = source.codePointAt(offset);
            offset += Character.charCount(codePoint);
            if (Character.isISOControl(codePoint)) {
                continue;
            }
            if (Character.isWhitespace(codePoint)) {
                if (!lastWasWhitespace && builder.length() > 0) {
                    builder.append(' ');
                    lastWasWhitespace = true;
                    lastWasDash = false;
                }
                continue;
            }
            if (isInvalidNoteNameCodePoint(codePoint)) {
                if (!lastWasDash && builder.length() > 0) {
                    builder.append('-');
                    lastWasDash = true;
                    lastWasWhitespace = false;
                }
                continue;
            }
            builder.appendCodePoint(codePoint);
            lastWasWhitespace = false;
            lastWasDash = false;
        }

        String result = trimNoteBasename(builder.toString());
        if (result.isEmpty()) {
            result = "Web page";
        }
        return trimNoteBasename(limitCodePoints(result, MAX_NOTE_BASENAME_LENGTH));
    }

    private boolean isInvalidNoteNameCodePoint(int codePoint) {
        return codePoint == '/' || codePoint == '\\' || codePoint == ':'
                || codePoint == '*' || codePoint == '?' || codePoint == '"'
                || codePoint == '<' || codePoint == '>' || codePoint == '|';
    }

    private String trimNoteBasename(String value) {
        String result = value == null ? "" : value.trim();
        while (result.startsWith("-")) {
            result = result.substring(1).trim();
        }
        while (result.endsWith("-")) {
            result = result.substring(0, result.length() - 1).trim();
        }
        return result;
    }

    private String limitCodePoints(String value, int maxCodePoints) {
        if (value == null || maxCodePoints <= 0) {
            return "";
        }
        if (value.codePointCount(0, value.length()) <= maxCodePoints) {
            return value;
        }
        return value.substring(0, value.offsetByCodePoints(0, maxCodePoints));
    }

    private String limitUtf8Bytes(String value, int maxBytes) {
        if (value == null || maxBytes <= 0) {
            return "";
        }
        if (utf8Length(value) <= maxBytes) {
            return value;
        }
        StringBuilder builder = new StringBuilder(value.length());
        int usedBytes = 0;
        for (int offset = 0; offset < value.length(); ) {
            int codePoint = value.codePointAt(offset);
            int charCount = Character.charCount(codePoint);
            String next = new String(Character.toChars(codePoint));
            int nextBytes = utf8Length(next);
            if (usedBytes + nextBytes > maxBytes) {
                break;
            }
            builder.append(next);
            usedBytes += nextBytes;
            offset += charCount;
        }
        return builder.toString().trim();
    }

    private String formatNoteTimestamp(Date savedAt, String pattern) {
        return new SimpleDateFormat(pattern, Locale.US).format(savedAt);
    }

    private String escapeMarkdownText(String value) {
        String text = value == null ? "" : value;
        return text.replace("\\", "\\\\")
                .replace("[", "\\[")
                .replace("]", "\\]");
    }

    private String escapeMarkdownLinkTarget(String value) {
        String text = value == null ? "" : value;
        return text.replace("\r", "")
                .replace("\n", "")
                .replace("\\", "%5C")
                .replace(")", "%29");
    }

}
