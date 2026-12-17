package com.android.markdown.browser;

import android.app.AlertDialog;
import android.net.Uri;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

final class TabController {
    private final BrowserScreen host;

    TabController(BrowserScreen host) {
        this.host = host;
    }

    void showTabsDialog() {
        if (host.tabs.isEmpty()) return;

        AlertDialog dialog = new AlertDialog.Builder(host)
                .setTitle("Tabs (" + host.tabs.size() + ")")
                .create();
        ScrollView scrollView = new ScrollView(host);
        LinearLayout content = new LinearLayout(host);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(host.dp(12), host.dp(8), host.dp(12), host.dp(8));
        scrollView.addView(content, new ScrollView.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        for (int i = 0; i < host.tabs.size(); i++) {
            BrowserActivity.Tab tab = host.tabs.get(i);
            final int tabId = tab.id;
            boolean active = i == host.activeTabIndex;
            LinearLayout row = new LinearLayout(host);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.setPadding(0, host.dp(6), 0, host.dp(6));

            LinearLayout labels = new LinearLayout(host);
            labels.setOrientation(LinearLayout.VERTICAL);
            labels.setPadding(0, 0, host.dp(8), 0);

            TextView titleView = new TextView(host);
            titleView.setText(buildTabTitle(tab, active));
            titleView.setTextSize(15);
            titleView.setMaxLines(2);
            titleView.setEllipsize(TextUtils.TruncateAt.END);
            labels.addView(titleView, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

            TextView subtitleView = new TextView(host);
            subtitleView.setText(buildTabSubtitle(tab));
            subtitleView.setTextSize(12);
            subtitleView.setSingleLine(true);
            subtitleView.setEllipsize(TextUtils.TruncateAt.END);
            labels.addView(subtitleView, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

            row.addView(labels, new LinearLayout.LayoutParams(
                    0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

            Button closeButton = new Button(host);
            closeButton.setText("Close");
            closeButton.setOnClickListener(v -> {
                dialog.dismiss();
                int index = host.findTabIndexById(tabId);
                if (index >= 0) closeTabAt(index);
            });
            row.addView(closeButton, new LinearLayout.LayoutParams(
                    host.dp(88), ViewGroup.LayoutParams.WRAP_CONTENT));

            row.setOnClickListener(v -> {
                dialog.dismiss();
                int index = host.findTabIndexById(tabId);
                if (index >= 0) switchToTab(index);
            });
            content.addView(row, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        }

        Button newTabButton = new Button(host);
        newTabButton.setText("New tab");
        newTabButton.setOnClickListener(v -> {
            if (host.tabs.size() >= BrowserActivity.MAX_TABS) {
                Toast.makeText(host, "Tab limit reached.", Toast.LENGTH_SHORT).show();
                return;
            }
            dialog.dismiss();
            host.openNewTab();
        });
        content.addView(newTabButton, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        Button closeOtherTabsButton = new Button(host);
        closeOtherTabsButton.setText("Close other tabs");
        closeOtherTabsButton.setOnClickListener(v -> {
            if (host.tabs.size() <= 1) {
                Toast.makeText(host, "Only one tab is open.", Toast.LENGTH_SHORT).show();
                return;
            }
            dialog.dismiss();
            closeOtherTabs();
        });
        content.addView(closeOtherTabsButton, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        Button closeAllTabsButton = new Button(host);
        closeAllTabsButton.setText("Close all tabs");
        closeAllTabsButton.setOnClickListener(v -> {
            if (host.tabs.size() <= 1 && host.isSingleBlankTabState()) {
                Toast.makeText(host, "Only one tab is open.", Toast.LENGTH_SHORT).show();
                return;
            }
            dialog.dismiss();
            confirmCloseAllTabs();
        });
        content.addView(closeAllTabsButton, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        dialog.setView(scrollView);
        dialog.show();
    }

    String buildTabTitle(BrowserActivity.Tab tab, boolean active) {
        String title;
        if (tab != null && (tab.errorUrl != null || tab.currentPageHadError || tab.mainFrameHttpErrorUrl != null)) {
            title = "Load failed";
        } else {
            String url = host.firstNonEmpty(tab == null ? null : tab.url, BrowserActivity.DEFAULT_URL);
            title = host.firstNonEmpty(tab == null ? null : tab.title);
            if (BrowserActivity.DEFAULT_URL.equalsIgnoreCase(url)) title = "Blank page";
            else if (title == null && tab != null && tab.loading) title = "Loading";
            else if (title == null) title = "New tab";
        }
        StringBuilder label = new StringBuilder();
        if (active) label.append("Current: ");
        label.append(sanitizeTabTitle(title));
        if (tab != null && tab.isPopup) label.append(" (Popup)");
        return label.toString();
    }

    String buildTabSubtitle(BrowserActivity.Tab tab) {
        if (tab == null) return BrowserActivity.DEFAULT_URL;
        return buildTabHost(host.firstNonEmpty(
                tab.errorUrl, tab.mainFrameHttpErrorUrl, tab.url, BrowserActivity.DEFAULT_URL));
    }

    String buildTabHost(String url) {
        String value = host.firstNonEmpty(url, BrowserActivity.DEFAULT_URL);
        if (BrowserActivity.DEFAULT_URL.equalsIgnoreCase(value)) return BrowserActivity.DEFAULT_URL;
        Uri uri = Uri.parse(value);
        String uriHost = uri == null ? null : uri.getHost();
        if (uriHost != null && !uriHost.trim().isEmpty()) return uriHost;
        String scheme = uri == null ? null : uri.getScheme();
        return scheme != null && !scheme.trim().isEmpty() ? scheme + ":" : "Link";
    }

    String sanitizeTabTitle(String title) {
        String value = host.firstNonEmpty(title, "New tab").replace('\n', ' ').replace('\r', ' ').trim();
        return value.isEmpty() ? "New tab" : value;
    }

    void closeTabAt(int index) {
        if (index < 0 || index >= host.tabs.size()) return;
        BrowserActivity.Tab tab = host.tabs.get(index);
        boolean closingActive = index == host.activeTabIndex;
        if (closingActive || tab.id == host.findTabId) host.hideFindBar(true);
        destroyTabWebView(tab);
        host.tabs.remove(index);

        if (host.tabs.isEmpty()) {
            BrowserActivity.Tab blankTab = host.createTab(BrowserActivity.DEFAULT_URL, false);
            switchToTab(host.tabs.indexOf(blankTab));
            host.loadUrl(BrowserActivity.DEFAULT_URL, false);
            host.clearSessionQuietly();
            return;
        }
        if (closingActive) switchToTab(Math.min(index, host.tabs.size() - 1));
        else if (index < host.activeTabIndex) {
            host.activeTabIndex--;
            updateTabsButton();
        } else updateTabsButton();
        host.persistSession();
    }

    void confirmCloseAllTabs() {
        new AlertDialog.Builder(host)
                .setTitle("Close all tabs?")
                .setMessage("Close all tabs only closes open browser tabs. It does not clear browsing history or bookmarks.")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Close tabs", (dialog, which) -> closeAllTabs())
                .show();
    }

    void closeAllTabs() {
        host.hideFindBar(true);
        host.suppressSessionPersist = true;
        try {
            for (BrowserActivity.Tab tab : new ArrayList<>(host.tabs)) destroyTabWebView(tab);
            host.tabs.clear();
            host.activeTabIndex = -1;
            host.webView = null;
            BrowserActivity.Tab blankTab = host.createTab(BrowserActivity.DEFAULT_URL, false);
            switchToTab(host.tabs.indexOf(blankTab));
            host.loadUrl(BrowserActivity.DEFAULT_URL, false);
            host.keepSessionClearedForBlankTab = true;
            host.clearSessionQuietly();
        } finally {
            host.suppressSessionPersist = false;
        }
        updateTabsButton();
        Toast.makeText(host, "All tabs closed.", Toast.LENGTH_SHORT).show();
    }

    void closeOtherTabs() {
        BrowserActivity.Tab activeTab = getActiveTab();
        if (activeTab == null || host.tabs.size() <= 1) {
            Toast.makeText(host, "Only one tab is open.", Toast.LENGTH_SHORT).show();
            return;
        }
        host.hideFindBar(true);
        host.suppressSessionPersist = true;
        try {
            for (BrowserActivity.Tab tab : new ArrayList<>(host.tabs)) {
                if (tab != activeTab) destroyTabWebView(tab);
            }
            host.tabs.clear();
            host.tabs.add(activeTab);
            host.activeTabIndex = 0;
            host.webView = activeTab.webView;
            if (activeTab.webView != null) activeTab.webView.setVisibility(View.VISIBLE);
            updateActiveTabUi();
        } finally {
            host.suppressSessionPersist = false;
        }
        host.persistSession();
        Toast.makeText(host, "Other tabs closed.", Toast.LENGTH_SHORT).show();
    }

    void destroyTabWebView(BrowserActivity.Tab tab) {
        if (tab == null || tab.webView == null) return;
        if (host.pendingFileChooserTabId == tab.id) host.completeFileChooser(null);
        WebView view = tab.webView;
        host.cancelDeferredError(tab, view);
        tab.webView = null;
        host.clearFindMatches(view);
        ViewGroup parent = (ViewGroup) view.getParent();
        if (parent != null) parent.removeView(view);
        view.stopLoading();
        view.clearHistory();
        view.destroy();
    }

    void switchToTab(int index) {
        if (index < 0 || index >= host.tabs.size()) return;
        if (index != host.activeTabIndex && host.activeTabIndex >= 0 && host.activeTabIndex < host.tabs.size()) {
            host.hideFindBar(true);
        }
        if (host.activeTabIndex >= 0 && host.activeTabIndex < host.tabs.size()) {
            BrowserActivity.Tab oldTab = host.tabs.get(host.activeTabIndex);
            if (oldTab.webView != null) oldTab.webView.setVisibility(View.GONE);
        }
        host.activeTabIndex = index;
        BrowserActivity.Tab tab = host.tabs.get(host.activeTabIndex);
        host.webView = tab.webView;
        tab.lastActiveAt = System.currentTimeMillis();
        if (!host.workspaceMode) host.ensureUserAgentApplied(tab, true);
        if (tab.webView != null) tab.webView.setVisibility(host.workspaceMode ? View.GONE : View.VISIBLE);
        updateActiveTabUi();
        host.persistSession();
    }

    BrowserActivity.Tab getActiveTab() {
        if (host.activeTabIndex < 0 || host.activeTabIndex >= host.tabs.size()) return null;
        return host.tabs.get(host.activeTabIndex);
    }

    boolean isActiveTab(BrowserActivity.Tab tab) {
        return tab != null && tab == getActiveTab();
    }

    void updateTabsButton() {
        if (host.tabsButton != null) {
            host.tabsButton.setText("Manage tabs (" + Math.max(1, host.tabs.size()) + ")");
        }
    }

    void updateActiveTabUi() {
        BrowserActivity.Tab tab = getActiveTab();
        host.webView = tab == null ? null : tab.webView;
        updateTabsButton();
        if (host.workspaceMode) {
            host.updateNavigationState();
            return;
        }
        if (tab == null) {
            host.updateTitle(BrowserActivity.DEFAULT_URL);
            host.updateAddress(BrowserActivity.DEFAULT_URL);
            host.setLoading(false);
            host.updateNavigationState();
            return;
        }
        String url = host.firstNonEmpty(
                tab.url, tab.webView == null ? null : tab.webView.getUrl(), BrowserActivity.DEFAULT_URL);
        host.updateTitle(host.firstNonEmpty(tab.title, url, BrowserActivity.DEFAULT_URL));
        host.updateAddress(url);
        host.setLoading(tab.loading);
        if (host.progressBar != null) host.progressBar.setProgress(tab.progress);
        host.updateNavigationState();
        host.renderErrorForActiveTab();
    }
}
