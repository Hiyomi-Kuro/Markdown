package com.android.markdown.browser;

import android.net.Uri;
import android.view.View;
import android.webkit.WebView;
import android.widget.Toast;

import java.util.ArrayList;

final class BrowserStoreController {
    private final BrowserScreen host;

    BrowserStoreController(BrowserScreen host) {
        this.host = host;
    }

    boolean restoreSessionIfAvailable() {
        BrowserStore.BrowserSession session = BrowserStore.loadSession(host);
        if (session.tabs.isEmpty()) return false;

        host.restoringSession = true;
        try {
            for (BrowserStore.BrowserSessionTab savedTab : session.tabs) {
                String url = host.normalizeUrlForLoad(savedTab.url, false);
                if (url == null) continue;
                BrowserActivity.Tab tab = host.createTab(
                        url,
                        false,
                        savedTab.createdAt,
                        host.firstNonEmpty(savedTab.source, savedTab.isPopup ? "popup" : "normal"),
                        savedTab.isPopup
                );
                if (tab == null) continue;
                tab.title = host.firstNonEmpty(savedTab.title, url);
                tab.lastActiveAt = savedTab.lastActiveAt > 0L ? savedTab.lastActiveAt : tab.createdAt;
                tab.restoredInitialLoad = true;
            }

            if (host.tabs.isEmpty()) return false;
            int restoredActiveIndex = session.activeTabIndex;
            if (restoredActiveIndex < 0 || restoredActiveIndex >= host.tabs.size()) restoredActiveIndex = 0;
            host.switchToTab(restoredActiveIndex);
            for (BrowserActivity.Tab tab : host.tabs) {
                if (tab.webView != null) tab.webView.loadUrl(tab.url);
            }
            return true;
        } catch (RuntimeException e) {
            for (int i = host.tabs.size() - 1; i >= 0; i--) {
                host.destroyTabWebView(host.tabs.get(i));
            }
            host.tabs.clear();
            host.activeTabIndex = -1;
            host.webView = null;
            return false;
        } finally {
            host.restoringSession = false;
        }
    }

    void persistSession() {
        if (host.restoringSession || host.suppressSessionPersist) return;
        if (host.keepSessionClearedForBlankTab) {
            if (isSingleBlankTabState()) {
                clearSessionQuietly();
                return;
            }
            host.keepSessionClearedForBlankTab = false;
        }
        if (!BrowserStore.isRestoreTabsEnabled(host) || !BrowserStore.isHistoryRecordingEnabled(host)) {
            clearSessionQuietly();
            return;
        }
        try {
            BrowserStore.saveSession(host, collectSession());
        } catch (java.io.IOException | RuntimeException ignored) {
            // Session persistence is best-effort and must not interrupt browsing.
        }
    }

    BrowserStore.BrowserSession collectSession() {
        ArrayList<BrowserStore.BrowserSessionTab> sessionTabs = new ArrayList<>();
        int savedActiveIndex = -1;
        boolean hasBlankTab = false;
        for (int i = 0; i < host.tabs.size(); i++) {
            BrowserActivity.Tab tab = host.tabs.get(i);
            if (!isSessionSaveableTab(tab)) continue;
            String url = host.firstNonEmpty(tab.url, BrowserActivity.DEFAULT_URL);
            if (BrowserActivity.DEFAULT_URL.equalsIgnoreCase(url.trim())) {
                if (hasBlankTab) continue;
                hasBlankTab = true;
                url = BrowserActivity.DEFAULT_URL;
            }
            if (i == host.activeTabIndex) savedActiveIndex = sessionTabs.size();
            sessionTabs.add(new BrowserStore.BrowserSessionTab(
                    url,
                    host.firstNonEmpty(tab.title, tab.url, BrowserActivity.DEFAULT_URL),
                    tab.createdAt,
                    tab.lastActiveAt,
                    host.firstNonEmpty(tab.source, tab.isPopup ? "popup" : "normal"),
                    tab.isPopup
            ));
        }
        if (sessionTabs.isEmpty()) return BrowserStore.BrowserSession.empty();
        if (savedActiveIndex < 0 || savedActiveIndex >= sessionTabs.size()) savedActiveIndex = 0;
        return new BrowserStore.BrowserSession(System.currentTimeMillis(), savedActiveIndex, sessionTabs);
    }

    boolean isSingleBlankTabState() {
        if (host.tabs.size() != 1) return false;
        BrowserActivity.Tab tab = host.tabs.get(0);
        String url = host.firstNonEmpty(
                tab == null ? null : tab.url,
                tab == null || tab.webView == null ? null : tab.webView.getUrl(),
                BrowserActivity.DEFAULT_URL);
        return host.isBlankUrl(url);
    }

    boolean isSessionSaveableTab(BrowserActivity.Tab tab) {
        if (tab == null || tab.currentPageHadError || tab.errorUrl != null || tab.mainFrameHttpErrorUrl != null) {
            return false;
        }
        String url = host.firstNonEmpty(
                tab.url, tab.webView == null ? null : tab.webView.getUrl(), BrowserActivity.DEFAULT_URL);
        if (url == null || url.trim().isEmpty()) return false;
        if (BrowserActivity.DEFAULT_URL.equalsIgnoreCase(url.trim())) return true;
        return host.startsWithHttpScheme(url.trim());
    }

    void clearSessionQuietly() {
        try {
            BrowserStore.clearSession(host);
        } catch (java.io.IOException | RuntimeException ignored) {
            // Session cleanup is best-effort.
        }
    }

    void addCurrentBookmark() {
        BrowserActivity.Tab tab = host.getActiveTab();
        if (tab == null || tab.errorUrl != null
                || (host.errorView != null && host.errorView.getVisibility() == View.VISIBLE)) {
            Toast.makeText(host, "This page cannot be bookmarked.", Toast.LENGTH_SHORT).show();
            return;
        }
        String url = host.normalizeBlankUrl(host.getCurrentUrl());
        Uri uri = host.parseUri(url);
        if (!host.isSafeExternalUri(uri)) {
            Toast.makeText(host, "This page cannot be bookmarked.", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            BrowserStore.BookmarkResult result = BrowserStore.addOrUpdateBookmark(
                    host, host.getCurrentPageTitle(), url);
            Toast.makeText(host, result.updated ? "Bookmark updated" : "Bookmark added", Toast.LENGTH_SHORT).show();
        } catch (IllegalArgumentException e) {
            Toast.makeText(host, host.firstNonEmpty(e.getMessage(), "This page cannot be bookmarked."),
                    Toast.LENGTH_SHORT).show();
        } catch (java.io.IOException e) {
            Toast.makeText(host, "Bookmark save failed: " + host.displayValue(e.getMessage()),
                    Toast.LENGTH_LONG).show();
        } catch (RuntimeException e) {
            Toast.makeText(host, "Bookmark save failed.", Toast.LENGTH_LONG).show();
        }
    }

    void recordHistoryIfSuccessful(BrowserActivity.Tab tab, WebView view, String finishedUrl) {
        if (!host.isActiveTab(tab) || tab.currentPageHadError || tab.errorUrl != null) return;
        if (tab.restoredInitialLoad) {
            tab.restoredInitialLoad = false;
            return;
        }
        if (!BrowserStore.isHistoryRecordingEnabled(host)) return;

        String url = host.firstNonEmpty(
                finishedUrl,
                view == null ? null : view.getUrl(),
                tab.pendingHistoryUrl,
                tab.lastCommittedUrl,
                tab.url);
        if (host.isBlankUrl(url) || host.isMainFrameHttpError(tab, url)) return;

        String normalizedUrl;
        try {
            normalizedUrl = BrowserStore.normalizeHistoryUrl(url);
        } catch (RuntimeException e) {
            return;
        }

        long now = System.currentTimeMillis();
        if (normalizedUrl.equals(host.lastRecordedHistoryUrl)
                && now - host.lastRecordedHistoryAt < BrowserActivity.HISTORY_DEBOUNCE_MS) {
            return;
        }
        try {
            BrowserStore.addOrUpdateHistory(host, host.getCurrentPageTitle(), url);
            host.lastRecordedHistoryUrl = normalizedUrl;
            host.lastRecordedHistoryAt = now;
        } catch (java.io.IOException | RuntimeException ignored) {
            // History is best-effort; failures must not break browsing.
        }
    }
}
