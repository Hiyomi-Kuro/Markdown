package com.android.markdown.browser;

import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.Toast;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

final class WorkspaceController {
    private final BrowserScreen host;

    WorkspaceController(BrowserScreen host) {
        this.host = host;
    }

    @SuppressLint({"SetJavaScriptEnabled", "JavascriptInterface"})
    void createMarkdownWorkspace() {
        host.vaultRepository = new VaultRepository(host);
        host.workspaceWebView = new WebView(host);
        host.workspaceWebView.setLayoutParams(new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
        ));
        host.workspaceWebView.setVisibility(View.GONE);
        host.workspaceWebView.setContentDescription("Markdown Workspace");

        WebSettings settings = host.workspaceWebView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setBlockNetworkLoads(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setDomStorageEnabled(false);
        settings.setDatabaseEnabled(false);
        settings.setGeolocationEnabled(false);
        settings.setSaveFormData(false);
        settings.setSupportMultipleWindows(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(false);
        settings.setLoadsImagesAutomatically(false);
        settings.setMediaPlaybackRequiresUserGesture(true);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.JELLY_BEAN) {
            settings.setAllowFileAccessFromFileURLs(false);
            settings.setAllowUniversalAccessFromFileURLs(false);
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            settings.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
            CookieManager.getInstance().setAcceptThirdPartyCookies(host.workspaceWebView, false);
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            settings.setSafeBrowsingEnabled(true);
        }

        host.workspaceBridge = new MarkdownWorkspaceBridge(host.workspaceWebView, host.vaultRepository, host);
        host.workspaceWebView.addJavascriptInterface(host.workspaceBridge, "AndroidVault");
        host.workspaceWebView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                return true;
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                return true;
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                if (host.workspaceBridge != null) {
                    host.workspaceBridge.sendTheme(
                            host.shouldUseDarkTheme() ? BrowserActivity.THEME_DARK : BrowserActivity.THEME_LIGHT);
                }
            }
        });
        host.workspaceWebView.setWebChromeClient(new WebChromeClient() {
            @Override
            public boolean onCreateWindow(WebView view, boolean isDialog, boolean isUserGesture, Message resultMsg) {
                return false;
            }

            @Override
            public boolean onShowFileChooser(
                    WebView webView,
                    ValueCallback<Uri[]> filePathCallback,
                    WebChromeClient.FileChooserParams fileChooserParams
            ) {
                if (filePathCallback != null) {
                    filePathCallback.onReceiveValue(null);
                }
                return true;
            }
        });
        host.workspaceWebView.setDownloadListener((url, userAgent, contentDisposition, mimeType, contentLength) -> {
            // Downloads are not available in the local Workspace.
        });
        host.browserFrame.addView(host.workspaceWebView);

        try {
            String html = readWorkspaceAsset("markdown_workspace/index.html")
                    .replace("/*__WORKSPACE_CSS__*/", readWorkspaceAsset("markdown_workspace/workspace.css"))
                    .replace("/*__WORKSPACE_JS__*/", readWorkspaceAsset("markdown_workspace/workspace.js"));
            host.workspaceWebView.loadDataWithBaseURL(
                    BrowserActivity.WORKSPACE_ASSET_BASE, html, "text/html", "UTF-8", null);
        } catch (IOException e) {
            host.workspaceWebView.loadData(
                    "<html><body><h1>Markdown Workspace</h1><p>Workspace assets could not be loaded.</p></body></html>",
                    "text/html", "UTF-8");
        }
    }

    String readWorkspaceAsset(String path) throws IOException {
        try (InputStream input = host.getAssets().open(path);
             ByteArrayOutputStream output = new ByteArrayOutputStream()) {
            byte[] buffer = new byte[8192];
            int count;
            while ((count = input.read(buffer)) >= 0) {
                if (count > 0) {
                    output.write(buffer, 0, count);
                }
            }
            return output.toString(StandardCharsets.UTF_8.name());
        }
    }

    void showMarkdownWorkspace() {
        if (host.workspaceWebView == null) {
            return;
        }
        host.dismissBrowserActions();
        host.hideFindBar(true);
        for (BrowserActivity.Tab tab : host.tabs) {
            if (tab.webView != null) {
                tab.webView.setVisibility(View.GONE);
            }
        }
        if (host.errorView != null) {
            host.errorView.setVisibility(View.GONE);
        }
        host.workspaceMode = true;
        host.workspaceWebView.setVisibility(View.VISIBLE);
        host.workspaceWebView.bringToFront();
        if (host.addressView != null) {
            host.addressView.setText(host.uiText("Markdown 工作区", "Markdown workspace"));
            host.addressView.setSelection(0);
        }
        if (host.saveMarkdownButton != null) {
            host.saveMarkdownButton.setEnabled(false);
        }
        if (host.refreshStopButton != null) {
            host.refreshStopButton.setEnabled(true);
            host.refreshStopButton.setContentDescription("Refresh vault");
            host.updateButtonIcon(host.refreshStopButton, BrowserActivity.ICON_RELOAD);
        }
        if (host.findButton != null) {
            host.findButton.setContentDescription("Search vault file names");
        }
        if (host.progressBar != null) {
            host.progressBar.setVisibility(View.GONE);
        }
        host.updateNavigationState();
        if (host.workspaceBridge != null) {
            host.workspaceBridge.sendTheme(
                    host.shouldUseDarkTheme() ? BrowserActivity.THEME_DARK : BrowserActivity.THEME_LIGHT);
        }
    }

    void showBrowserMode() {
        if (!host.workspaceMode) {
            return;
        }
        host.workspaceMode = false;
        if (host.workspaceWebView != null) {
            host.workspaceWebView.setVisibility(View.GONE);
        }
        BrowserActivity.Tab tab = host.getActiveTab();
        if (tab != null && tab.webView != null) {
            host.ensureUserAgentApplied(tab, true);
            tab.webView.setVisibility(View.VISIBLE);
        }
        if (host.saveMarkdownButton != null) {
            host.saveMarkdownButton.setEnabled(true);
        }
        if (host.findButton != null) {
            host.findButton.setContentDescription("Find in page");
        }
        host.updateActiveTabUi();
    }

    void requestWorkspaceLeave(Runnable onAllowed) {
        if (!host.workspaceMode || host.workspaceWebView == null) {
            onAllowed.run();
            return;
        }
        if (host.pendingWorkspaceLeaveAction != null) return;
        String token = java.util.UUID.randomUUID().toString().replace("-", "");
        host.pendingWorkspaceLeaveToken = token;
        host.pendingWorkspaceLeaveAction = onAllowed;
        try {
            host.workspaceWebView.evaluateJavascript(
                    "window.MarkdownWorkspaceNative&&window.MarkdownWorkspaceNative.beforeNativeLeave('" + token + "');",
                    null);
        } catch (RuntimeException ignored) {
            host.pendingWorkspaceLeaveToken = null;
            host.pendingWorkspaceLeaveAction = null;
        }
    }

    void completeWorkspaceLeave(String callbackToken) {
        if (callbackToken == null || !callbackToken.equals(host.pendingWorkspaceLeaveToken)) return;
        Runnable action = host.pendingWorkspaceLeaveAction;
        host.pendingWorkspaceLeaveToken = null;
        host.pendingWorkspaceLeaveAction = null;
        if (action != null) action.run();
    }

    void handleWorkspaceBack() {
        if (host.workspaceWebView == null) {
            showBrowserMode();
            return;
        }
        try {
            host.workspaceWebView.evaluateJavascript(
                    "(function(){return !!(window.MarkdownWorkspaceNative&&window.MarkdownWorkspaceNative.handleBack());})()",
                    value -> {
                        if (!"true".equals(value)) {
                            requestWorkspaceLeave(this::showBrowserMode);
                        }
                    }
            );
        } catch (RuntimeException ignored) {
            // Keep current editor state when WebView is tearing down.
        }
    }

    void launchVaultPicker(String requestId) {
        if (host.pendingVaultPickerRequestId != null) {
            if (host.workspaceBridge != null) {
                host.workspaceBridge.handleVaultPickerResult(requestId, host.RESULT_CANCELED, null);
            }
            return;
        }
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT_TREE);
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION
                | Intent.FLAG_GRANT_WRITE_URI_PERMISSION
                | Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION
                | Intent.FLAG_GRANT_PREFIX_URI_PERMISSION);
        host.pendingVaultPickerRequestId = requestId;
        try {
            host.startActivityForResult(intent, BrowserActivity.REQUEST_SELECT_VAULT);
        } catch (ActivityNotFoundException | SecurityException e) {
            host.pendingVaultPickerRequestId = null;
            if (host.workspaceBridge != null) {
                host.workspaceBridge.handleVaultPickerResult(requestId, host.RESULT_CANCELED, null);
            }
        }
    }

    void openWorkspaceExternalLink(String url) {
        requestWorkspaceLeave(() -> {
            showBrowserMode();
            host.loadUrl(url, true);
        });
    }

    void openGitSyncApp() {
        final String packageName = "com.viscouspot.gitsync";
        try {
            Intent intent = host.getPackageManager().getLaunchIntentForPackage(packageName);
            if (intent == null) {
                Toast.makeText(host, "Git Sync is not installed.", Toast.LENGTH_SHORT).show();
                return;
            }
            host.startActivity(intent);
        } catch (ActivityNotFoundException | SecurityException e) {
            Toast.makeText(host, "Could not open Git Sync.", Toast.LENGTH_SHORT).show();
        } catch (RuntimeException e) {
            Toast.makeText(host, "Could not open Git Sync.", Toast.LENGTH_SHORT).show();
        }
    }
}
