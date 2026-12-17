package com.android.markdown.browser;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

/**
 * Activity-scoped, local-only WebView used exclusively for HTML-to-Markdown conversion.
 * It never captures pages, writes clip files, opens Obsidian, or joins the visible layout.
 */
final class HtmlToMarkdownWorker {
    static final int HTML_SOFT_LIMIT_BYTES = 2 * 1024 * 1024;
    static final int MAX_HTML_BYTES = 8 * 1024 * 1024;
    static final int MARKDOWN_SOFT_LIMIT_BYTES = 2 * 1024 * 1024;
    static final int MAX_MARKDOWN_BYTES = 4 * 1024 * 1024;
    static final long READY_TIMEOUT_MS = 5_000L;
    static final long NORMAL_CONVERSION_TIMEOUT_MS = 10_000L;
    static final long LARGE_CONVERSION_TIMEOUT_MS = 20_000L;

    private static final String ASSET_PATH = "html_to_markdown/html-to-markdown.js";
    private static final String EMPTY_DOCUMENT =
            "<!doctype html><html><head><meta charset=\"utf-8\"></head><body></body></html>";

    interface Callback {
        void onSuccess(Result result);

        void onError(String errorCode);
    }

    static final class Result {
        final String markdown;
        final String title;
        final JSONArray warnings;
        final int htmlBytes;
        final int markdownBytes;
        final double elapsedMs;

        Result(String markdown, String title, JSONArray warnings, int htmlBytes,
               int markdownBytes, double elapsedMs) {
            this.markdown = markdown;
            this.title = title;
            this.warnings = warnings;
            this.htmlBytes = htmlBytes;
            this.markdownBytes = markdownBytes;
            this.elapsedMs = elapsedMs;
        }

        int warningCount() {
            int total = 0;
            for (int i = 0; i < warnings.length(); i++) {
                JSONObject warning = warnings.optJSONObject(i);
                total += warning == null ? 1 : Math.max(1, warning.optInt("count", 1));
            }
            return total;
        }
    }

    private static final class Request {
        final String id;
        String html;
        final String baseUrl;
        final String title;
        final int htmlBytes;
        final Callback callback;
        boolean dispatched;

        Request(String id, String html, String baseUrl, String title, int htmlBytes,
                Callback callback) {
            this.id = id;
            this.html = html;
            this.baseUrl = baseUrl;
            this.title = title;
            this.htmlBytes = htmlBytes;
            this.callback = callback;
        }

        void clearInput() {
            html = null;
        }
    }

    private final Context activity;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private WebView workerWebView;
    private String converterSource;
    private Request request;
    private boolean ready;
    private boolean destroyed;
    private int initializationAttempts;
    private Runnable readyTimeout;
    private Runnable conversionTimeout;

    HtmlToMarkdownWorker(Context activity) {
        this.activity = activity;
        initialize();
    }

    boolean isBusy() {
        return request != null;
    }

    @SuppressLint("SetJavaScriptEnabled")
    private void initialize() {
        if (destroyed) {
            return;
        }
        ready = false;
        initializationAttempts++;
        try {
            if (converterSource == null) {
                converterSource = readAsset();
            }
            workerWebView = new WebView(activity);
            WebSettings settings = workerWebView.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setBlockNetworkLoads(true);
            settings.setAllowFileAccess(false);
            settings.setAllowContentAccess(false);
            settings.setDomStorageEnabled(false);
            settings.setDatabaseEnabled(false);
            settings.setGeolocationEnabled(false);
            settings.setSaveFormData(false);
            settings.setJavaScriptCanOpenWindowsAutomatically(false);
            settings.setSupportMultipleWindows(false);
            settings.setLoadsImagesAutomatically(false);
            settings.setBlockNetworkImage(true);
            settings.setMediaPlaybackRequiresUserGesture(true);
            workerWebView.setWebViewClient(new LocalOnlyClient());
            workerWebView.loadData(EMPTY_DOCUMENT, "text/html", "UTF-8");
            scheduleReadyTimeout();
        } catch (IOException | RuntimeException error) {
            failInitialization("WORKER_INIT_FAILED");
        }
    }

    boolean convert(String html, String baseUrl, String title, Callback callback) {
        if (destroyed || callback == null) {
            return false;
        }
        if (request != null) {
            callback.onError("WORKER_BUSY");
            return false;
        }
        int htmlBytes = utf8Length(html);
        if (html == null || htmlBytes <= 0 || htmlBytes > MAX_HTML_BYTES) {
            callback.onError("HTML_LIMIT_EXCEEDED");
            return false;
        }
        request = new Request(UUID.randomUUID().toString(), html,
                baseUrl == null ? "" : baseUrl, title == null ? "" : title,
                htmlBytes, callback);
        if (ready) {
            dispatchRequest();
        } else if (workerWebView == null) {
            initialize();
        }
        return true;
    }

    void cancel() {
        clearRequestWithoutCallback();
        recreateAfterAbort();
    }

    void destroy() {
        destroyed = true;
        clearRequestWithoutCallback();
        cancelReadyTimeout();
        converterSource = null;
        destroyWebView();
    }

    private void scheduleReadyTimeout() {
        cancelReadyTimeout();
        readyTimeout = () -> failInitialization("WORKER_READY_TIMEOUT");
        handler.postDelayed(readyTimeout, READY_TIMEOUT_MS);
    }

    private void cancelReadyTimeout() {
        if (readyTimeout != null) {
            handler.removeCallbacks(readyTimeout);
            readyTimeout = null;
        }
    }

    private void initializeConverter() {
        WebView view = workerWebView;
        if (destroyed || view == null || converterSource == null) {
            failInitialization("WORKER_INIT_FAILED");
            return;
        }
        view.evaluateJavascript(converterSource, ignored -> {
            WebView current = workerWebView;
            if (destroyed || current == null || current != view) {
                return;
            }
            current.evaluateJavascript(
                    "typeof globalThis.MarkdownHtmlConverter === 'object'"
                            + " && typeof globalThis.MarkdownHtmlConverter.convertHtml === 'function'",
                    value -> {
                        if (destroyed || workerWebView != view) {
                            return;
                        }
                        if (!"true".equals(value)) {
                            failInitialization("WORKER_CONVERTER_UNAVAILABLE");
                            return;
                        }
                        cancelReadyTimeout();
                        ready = true;
                        view.clearHistory();
                        if (request != null && !request.dispatched) {
                            dispatchRequest();
                        }
                    });
        });
    }

    private void dispatchRequest() {
        Request current = request;
        WebView view = workerWebView;
        if (current == null || current.dispatched || !ready || view == null || current.html == null) {
            return;
        }
        current.dispatched = true;
        try {
            JSONObject options = new JSONObject();
            options.put("headingStyle", "atx");
            options.put("bulletMarker", "-");
            options.put("codeFence", "```");
            options.put("keepImages", true);
            options.put("gfmTables", true);
            options.put("taskLists", true);
            options.put("removeNavigationNoise", false);
            options.put("maxHtmlBytes", MAX_HTML_BYTES);
            options.put("maxMarkdownBytes", MAX_MARKDOWN_BYTES);

            JSONObject payload = new JSONObject();
            payload.put("html", current.html);
            payload.put("baseUrl", current.baseUrl);
            payload.put("title", current.title);
            payload.put("options", options);
            current.clearInput();

            String quotedId = JSONObject.quote(current.id);
            String script = "(function(){'use strict';var requestId=" + quotedId
                    + ";try{var result=globalThis.MarkdownHtmlConverter.convertHtml("
                    + payload.toString()
                    + ");return JSON.stringify({requestId:requestId,result:result});}"
                    + "catch(ignored){return JSON.stringify({requestId:requestId,error:'CONVERSION_FAILED'});}})();";
            conversionTimeout = () -> {
                if (request != null && current.id.equals(request.id)) {
                    finishError(current, "CONVERSION_TIMEOUT");
                    recreateAfterAbort();
                }
            };
            handler.postDelayed(conversionTimeout, timeoutForHtml(current.htmlBytes));
            view.evaluateJavascript(script, value -> handleJavascriptResult(current, value));
            payload = null;
            script = null;
        } catch (JSONException | RuntimeException error) {
            current.clearInput();
            finishError(current, "CONVERSION_REQUEST_FAILED");
        } catch (OutOfMemoryError error) {
            current.clearInput();
            finishError(current, "OUT_OF_MEMORY");
            recreateAfterAbort();
        }
    }

    private void handleJavascriptResult(Request completed, String rawValue) {
        if (destroyed || request == null || !completed.id.equals(request.id)) {
            return;
        }
        cancelConversionTimeout();
        try {
            Object outer = new JSONTokener(rawValue == null ? "null" : rawValue).nextValue();
            if (!(outer instanceof String)) {
                finishError(completed, "CONVERSION_RESULT_INVALID");
                return;
            }
            JSONObject wrapper = new JSONObject((String) outer);
            if (!completed.id.equals(wrapper.optString("requestId", ""))) {
                finishError(completed, "CONVERSION_REQUEST_MISMATCH");
                return;
            }
            if (wrapper.has("error")) {
                finishError(completed, "CONVERSION_FAILED");
                return;
            }
            JSONObject resultJson = wrapper.optJSONObject("result");
            if (resultJson != null && !resultJson.isNull("error")) {
                JSONObject converterError = resultJson.optJSONObject("error");
                String converterCode = converterError == null ? "" : converterError.optString("code", "");
                if ("MARKDOWN_LIMIT_EXCEEDED".equals(converterCode)) {
                    finishError(completed, "MARKDOWN_LIMIT_EXCEEDED");
                } else {
                    finishError(completed, "CONVERSION_FAILED");
                }
                return;
            }
            Object markdownValue = resultJson == null ? null : resultJson.opt("markdown");
            if (markdownValue instanceof String && ((String) markdownValue).trim().isEmpty()) {
                finishError(completed, "EMPTY_MARKDOWN");
                return;
            }
            if (markdownValue instanceof String && utf8Length((String) markdownValue) > MAX_MARKDOWN_BYTES) {
                finishError(completed, "MARKDOWN_LIMIT_EXCEEDED");
                return;
            }
            Result result = validateResult(resultJson, completed.htmlBytes);
            if (result == null) {
                finishError(completed, "CONVERSION_RESULT_INVALID");
                return;
            }
            request = null;
            completed.callback.onSuccess(result);
        } catch (JSONException | RuntimeException error) {
            finishError(completed, "CONVERSION_RESULT_INVALID");
        } catch (OutOfMemoryError error) {
            finishError(completed, "OUT_OF_MEMORY");
            recreateAfterAbort();
        }
    }

    private Result validateResult(JSONObject result, int expectedHtmlBytes) throws JSONException {
        if (result == null || !result.isNull("error")) {
            return null;
        }
        Object markdownValue = result.opt("markdown");
        Object titleValue = result.opt("title");
        if (!(markdownValue instanceof String) || !(titleValue instanceof String)) {
            return null;
        }
        String markdown = (String) markdownValue;
        int markdownBytes = utf8Length(markdown);
        if (markdown.trim().isEmpty() || markdownBytes <= 0 || markdownBytes > MAX_MARKDOWN_BYTES) {
            return null;
        }
        JSONArray warnings = result.optJSONArray("warnings");
        if (warnings == null || warnings.length() > 100) {
            return null;
        }
        for (int i = 0; i < warnings.length(); i++) {
            JSONObject warning = warnings.optJSONObject(i);
            if (warning == null || !warning.optString("code", "").matches("[A-Z0-9_]{1,64}")
                    || warning.optInt("count", 0) < 1 || warning.optInt("count", 0) > 100_000) {
                return null;
            }
        }
        JSONObject stats = result.optJSONObject("stats");
        if (stats == null) {
            return null;
        }
        int htmlBytes = stats.optInt("htmlBytes", -1);
        int reportedMarkdownBytes = stats.optInt("markdownBytes", -1);
        double elapsedMs = stats.optDouble("elapsedMs", -1d);
        if (htmlBytes != expectedHtmlBytes || reportedMarkdownBytes != markdownBytes
                || elapsedMs < 0d || elapsedMs > timeoutForHtml(expectedHtmlBytes)) {
            return null;
        }
        return new Result(markdown, (String) titleValue, warnings,
                htmlBytes, markdownBytes, elapsedMs);
    }

    private void failInitialization(String code) {
        cancelReadyTimeout();
        ready = false;
        destroyWebView();
        if (!destroyed && initializationAttempts < 2) {
            initialize();
            return;
        }
        if (request != null) {
            finishError(request, code);
        }
    }

    private void finishError(Request failed, String code) {
        if (failed == null || request == null || !failed.id.equals(request.id)) {
            return;
        }
        cancelConversionTimeout();
        failed.clearInput();
        request = null;
        failed.callback.onError(code);
    }

    private void clearRequestWithoutCallback() {
        cancelConversionTimeout();
        if (request != null) {
            request.clearInput();
            request = null;
        }
    }

    private void cancelConversionTimeout() {
        if (conversionTimeout != null) {
            handler.removeCallbacks(conversionTimeout);
            conversionTimeout = null;
        }
    }

    private void recreateAfterAbort() {
        if (destroyed) {
            return;
        }
        cancelReadyTimeout();
        destroyWebView();
        initializationAttempts = 0;
        initialize();
    }

    private void destroyWebView() {
        WebView view = workerWebView;
        workerWebView = null;
        ready = false;
        if (view != null) {
            try {
                view.stopLoading();
                view.clearHistory();
                view.clearFormData();
                view.setWebChromeClient(null);
                view.setWebViewClient(null);
                view.destroy();
            } catch (RuntimeException ignored) {
                // The Worker has no content or file path to report; destruction is best effort.
            }
        }
    }

    private String readAsset() throws IOException {
        try (InputStream input = activity.getAssets().open(ASSET_PATH);
             ByteArrayOutputStream output = new ByteArrayOutputStream()) {
            byte[] buffer = new byte[8192];
            int read;
            while ((read = input.read(buffer)) != -1) {
                output.write(buffer, 0, read);
            }
            return new String(output.toByteArray(), StandardCharsets.UTF_8);
        }
    }

    private static int utf8Length(String value) {
        return value == null ? 0 : value.getBytes(StandardCharsets.UTF_8).length;
    }

    private static long timeoutForHtml(int htmlBytes) {
        return htmlBytes > HTML_SOFT_LIMIT_BYTES
                ? LARGE_CONVERSION_TIMEOUT_MS : NORMAL_CONVERSION_TIMEOUT_MS;
    }

    private final class LocalOnlyClient extends WebViewClient {
        @Override
        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
            return true;
        }

        @Override
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            return true;
        }

        @Override
        public WebResourceResponse shouldInterceptRequest(WebView view, WebResourceRequest request) {
            Uri uri = request == null ? null : request.getUrl();
            return blockedResponse(uri);
        }

        @Override
        public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
            return blockedResponse(url == null ? null : Uri.parse(url));
        }

        @Override
        public void onPageFinished(WebView view, String url) {
            if (!destroyed && workerWebView == view && !ready) {
                initializeConverter();
            }
        }

        private WebResourceResponse blockedResponse(Uri uri) {
            String scheme = uri == null ? "" : String.valueOf(uri.getScheme()).toLowerCase();
            if ("http".equals(scheme) || "https".equals(scheme) || "file".equals(scheme)
                    || "content".equals(scheme)) {
                return new WebResourceResponse("text/plain", "UTF-8",
                        new ByteArrayInputStream(new byte[0]));
            }
            return null;
        }
    }
}
