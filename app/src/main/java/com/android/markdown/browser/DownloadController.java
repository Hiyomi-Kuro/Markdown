package com.android.markdown.browser;

import android.app.AlertDialog;
import android.app.DownloadManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.URLUtil;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

final class DownloadController {
    private static final String TAG = "MarkdownDownload";
    private final BrowserScreen activity;

    DownloadController(BrowserScreen activity) {
        this.activity = activity;
    }

    void handleDownloadRequest(
            String url,
            String userAgent,
            String contentDisposition,
            String mimeType,
            long contentLength
    ) {
        Uri uri = activity.parseUri(url);
        if (!activity.isSafeExternalUri(uri)) {
            showUnsupportedDownloadMessage(url);
            return;
        }

        String fileName = sanitizeDownloadFileName(URLUtil.guessFileName(url, contentDisposition, mimeType));
        StringBuilder message = new StringBuilder();
        message.append("URL: ").append(url);
        message.append("\n\nFile name: ").append(fileName);
        message.append("\nMIME type: ").append(activity.displayValue(mimeType));
        message.append("\nSize: ").append(formatContentLength(contentLength));
        message.append("\nContent-Disposition: ").append(activity.displayValue(contentDisposition));

        final AlertDialog dialog = new AlertDialog.Builder(activity)
                .setTitle("Download")
                .create();
        LinearLayout content = new LinearLayout(activity);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(activity.dp(20), activity.dp(8), activity.dp(20), activity.dp(8));

        TextView details = new TextView(activity);
        details.setText(message.toString());
        details.setTextSize(14);
        details.setTextIsSelectable(true);
        details.setTag(BrowserActivity.TAG_MUTED_TEXT);
        content.addView(details, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));

        addDownloadDialogButton(content,
                activity.uiText("使用系统下载", "Download with system"), true, v -> {
            dialog.dismiss();
            downloadWithSystem(url, userAgent, contentDisposition, mimeType);
        });
        addDownloadDialogButton(content, activity.uiText("复制链接", "Copy link"), false, v -> {
            dialog.dismiss();
            activity.copyText("Download URL", url, "Download link copied.");
        });
        addDownloadDialogButton(content, activity.uiText("在外部打开", "Open external"), false, v -> {
            dialog.dismiss();
            openDownloadUrlExternally(uri);
        });
        addDownloadDialogButton(content, activity.uiText("取消", "Cancel"), false, v -> dialog.dismiss());

        dialog.setView(content);
        activity.showBrowserDialog(dialog);
    }

    void destroy() {
    }

    private void addDownloadDialogButton(
            LinearLayout parent,
            String label,
            boolean primary,
            View.OnClickListener listener
    ) {
        Button button = primary
                ? activity.createPrimaryPanelButton(label)
                : activity.createPanelButton(label);
        button.setOnClickListener(listener);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        params.topMargin = activity.dp(8);
        parent.addView(button, params);
    }

    private void downloadWithSystem(
            String url,
            String userAgent,
            String contentDisposition,
            String mimeType
    ) {
        Uri uri = activity.parseUri(url);
        if (!activity.isSafeExternalUri(uri)) {
            showUnsupportedDownloadMessage(url);
            return;
        }

        try {
            String safeFileName = sanitizeDownloadFileName(
                    URLUtil.guessFileName(url, contentDisposition, mimeType));
            DownloadManager downloadManager =
                    (DownloadManager) activity.getSystemService(Context.DOWNLOAD_SERVICE);
            if (downloadManager == null) {
                Toast.makeText(activity, "System download manager is not available.", Toast.LENGTH_LONG).show();
                return;
            }

            DownloadManager.Request request = new DownloadManager.Request(uri);
            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, safeFileName);
            request.setTitle(safeFileName);
            request.setDescription(activity.firstNonEmpty(uri.getHost(), url));
            if (mimeType != null && !mimeType.trim().isEmpty()) {
                request.setMimeType(mimeType.trim());
            }
            if (userAgent != null && !userAgent.trim().isEmpty()) {
                request.addRequestHeader("User-Agent", userAgent.trim());
            }
            String cookie = CookieManager.getInstance().getCookie(url);
            if (cookie != null && !cookie.trim().isEmpty()) {
                request.addRequestHeader("Cookie", cookie);
            }
            request.setNotificationVisibility(
                    DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED);

            long downloadId = downloadManager.enqueue(request);
            Toast.makeText(
                    activity,
                    "System download started: " + safeFileName + " (#" + downloadId + ")",
                    Toast.LENGTH_LONG
            ).show();
        } catch (IllegalArgumentException e) {
            Toast.makeText(activity, "System download failed. Try Copy link or Open external.", Toast.LENGTH_LONG).show();
        } catch (SecurityException e) {
            Toast.makeText(activity, "System download is not permitted. Try Copy link or Open external.", Toast.LENGTH_LONG).show();
        } catch (IllegalStateException e) {
            Toast.makeText(activity, "System download manager is unavailable. Try Copy link or Open external.", Toast.LENGTH_LONG).show();
        } catch (RuntimeException e) {
            Toast.makeText(activity, "System download failed. Try Copy link or Open external.", Toast.LENGTH_LONG).show();
        }
    }

    private String sanitizeDownloadFileName(String fileName) {
        String value = activity.firstNonEmpty(fileName, "download");
        value = value == null ? "download" : value.trim();
        int slash = Math.max(value.lastIndexOf('/'), value.lastIndexOf('\\'));
        if (slash >= 0 && slash < value.length() - 1) {
            value = value.substring(slash + 1);
        } else if (slash >= 0) {
            value = "";
        }

        StringBuilder safe = new StringBuilder();
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (c <= 31 || c == 127 || c == '/' || c == '\\' || c == ':' || c == '*'
                    || c == '?' || c == '"' || c == '<' || c == '>' || c == '|') {
                safe.append('_');
            } else {
                safe.append(c);
            }
        }

        String result = safe.toString().trim();
        if (result.isEmpty() || ".".equals(result) || "..".equals(result)) {
            result = "download";
        }
        if (result.length() > 150) {
            result = result.substring(0, 150).trim();
            if (result.isEmpty() || ".".equals(result) || "..".equals(result)) {
                result = "download";
            }
        }
        return result;
    }

    private void openDownloadUrlExternally(Uri uri) {
        if (!activity.isSafeExternalUri(uri)) {
            showUnsupportedDownloadMessage(uri == null ? null : uri.toString());
            return;
        }
        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
        try {
            activity.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(activity, "No external app can open this download link.", Toast.LENGTH_SHORT).show();
        }
    }

    private void showUnsupportedDownloadMessage(String url) {
        String value = url == null ? "this download link" : url;
        Toast.makeText(activity, "Unsupported download link: " + value, Toast.LENGTH_SHORT).show();
    }

    private String formatContentLength(long contentLength) {
        if (contentLength <= 0) {
            return "Unknown size";
        }
        return contentLength + " bytes";
    }
}
