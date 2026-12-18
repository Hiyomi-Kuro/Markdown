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

        ScrollView scrollView = new ScrollView(host);
        scrollView.setFillViewport(true);
        LinearLayout content = new LinearLayout(host);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(0, host.dp(4), 0, host.dp(8));
        scrollView.addView(content, new ScrollView.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        final AlertDialog dialog = new AlertDialog.Builder(host).create();

        for (int i = 0; i < host.tabs.size(); i++) {
            BrowserActivity.Tab tab = host.tabs.get(i);
            final int tabId = tab.id;
            boolean active = i == host.activeTabIndex;
            LinearLayout row = new LinearLayout(host);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.setMinimumHeight(host.dp(56));
            row.setPadding(host.dp(12), host.dp(6), host.dp(6), host.dp(6));
            host.markPanelListRow(row, active);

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
            subtitleView.setTag(BrowserActivity.TAG_MUTED_TEXT);
            subtitleView.setSingleLine(true);
            subtitleView.setEllipsize(TextUtils.TruncateAt.END);
            labels.addView(subtitleView, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

            row.addView(labels, new LinearLayout.LayoutParams(
                    0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

            Button closeButton = host.createToolbarIconButton(
                    host.uiText("关闭标签页", "Close tab"), BrowserActivity.ICON_CLOSE);
            closeButton.setOnClickListener(v -> {
                dialog.dismiss();
                int index = host.findTabIndexById(tabId);
                if (index >= 0) closeTabAt(index);
            });
            row.addView(closeButton, new LinearLayout.LayoutParams(
                    host.dp(48), host.dp(48)));

            row.setOnClickListener(v -> {
                dialog.dismiss();
                int index = host.findTabIndexById(tabId);
                if (index >= 0) switchToTab(index);
            });
            LinearLayout.LayoutParams rowParams = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            rowParams.topMargin = host.dp(4);
            content.addView(row, rowParams);
        }

        Button newTabButton = host.createPrimaryPanelButton(
                host.uiText("新建标签页", "New tab"));
        newTabButton.setOnClickListener(v -> {
            if (host.tabs.size() >= BrowserActivity.MAX_TABS) {
                Toast.makeText(host, host.uiText("已达到标签页上限。", "Tab limit reached."),
                        Toast.LENGTH_SHORT).show();
                return;
            }
            dialog.dismiss();
            host.openNewTab();
        });
        LinearLayout.LayoutParams newTabParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        newTabParams.topMargin = host.dp(12);
        content.addView(newTabButton, newTabParams);

        Button closeOtherTabsButton = host.createPanelButton(
                host.uiText("关闭其他标签页", "Close other tabs"));
        closeOtherTabsButton.setOnClickListener(v -> {
            if (host.tabs.size() <= 1) {
                Toast.makeText(host, host.uiText("只有一个标签页。", "Only one tab is open."),
                        Toast.LENGTH_SHORT).show();
                return;
            }
            dialog.dismiss();
            closeOtherTabs();
        });
        LinearLayout.LayoutParams otherParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        otherParams.topMargin = host.dp(8);
        content.addView(closeOtherTabsButton, otherParams);

        Button closeAllTabsButton = host.createDangerPanelButton(
                host.uiText("关闭全部标签页", "Close all tabs"));
        closeAllTabsButton.setOnClickListener(v -> {
            if (host.tabs.size() <= 1 && host.isSingleBlankTabState()) {
                Toast.makeText(host, host.uiText("只有一个标签页。", "Only one tab is open."),
                        Toast.LENGTH_SHORT).show();
                return;
            }
            dialog.dismiss();
            confirmCloseAllTabs();
        });
        LinearLayout.LayoutParams allParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        allParams.topMargin = host.dp(8);
        content.addView(closeAllTabsButton, allParams);

        LinearLayout panel = host.createPanelRoot(
                host.uiText("标签页", "Tabs") + " (" + host.tabs.size() + ")",
                scrollView, dialog::dismiss);
        dialog.setView(panel);
        host.showBrowserDialog(dialog);
    }

    String buildTabTitle(BrowserActivity.Tab tab, boolean active) {
        String title;
        if (tab != null && (tab.errorUrl != null || tab.currentPageHadError || tab.mainFrameHttpErrorUrl != null)) {
            title = host.uiText("加载失败", "Load failed");
        } else {
            String url = host.firstNonEmpty(tab == null ? null : tab.url, BrowserActivity.DEFAULT_URL);
            title = host.firstNonEmpty(tab == null ? null : tab.title);
            if (BrowserActivity.DEFAULT_URL.equalsIgnoreCase(url)) title = host.uiText("空白页", "Blank page");
            else if (title == null && tab != null && tab.loading) title = host.uiText("加载中", "Loading");
            else if (title == null) title = host.uiText("新标签页", "New tab");
        }
        StringBuilder label = new StringBuilder();
        if (active) label.append(host.uiText("当前：", "Current: "));
        label.append(sanitizeTabTitle(title));
        if (tab != null && tab.isPopup) label.append(host.uiText(" (弹出窗口)", " (Popup)"));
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
        host.showThemed(new AlertDialog.Builder(host)
                .setTitle("Close all tabs?")
                .setMessage("Close all tabs only closes open browser tabs. It does not clear browsing history or bookmarks.")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Close tabs", (dialog, which) -> closeAllTabs())
                );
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
        int count = Math.max(1, host.tabs.size());
        if (host.tabsButton != null) {
            host.tabsButton.setText(host.uiText("管理标签页 (", "Manage tabs (") + count + ")");
        }
        if (host.tabsToolbarButton != null) {
            host.tabsToolbarButton.setContentDescription(
                    host.uiText("标签页", "Tabs") + " (" + count + ")");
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
