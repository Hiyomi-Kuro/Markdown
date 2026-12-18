package com.android.markdown.browser;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.webkit.WebView;

/**
 * Standalone browser entry point. The browser workspace itself lives in
 * {@link BrowserScreen}; this activity only forwards the Android lifecycle.
 *
 * <p>The constants below are the public surface other components (plugins,
 * notification controller, quick-settings tile, ...) reference as
 * {@code BrowserActivity.XXX}. Their values are owned by {@link BrowserScreen}.
 */
public class BrowserActivity extends Activity {
    BrowserScreen screen;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        screen = new BrowserScreen(this);
        screen.install(savedInstanceState);
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (screen != null) screen.handleNewIntent(intent);
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        if (screen != null) screen.saveState(outState);
    }

    @Override
    public boolean dispatchKeyEvent(KeyEvent event) {
        return (screen != null && screen.handleKeyEvent(event)) || super.dispatchKeyEvent(event);
    }

    @Override
    public void onBackPressed() {
        if (screen == null || !screen.handleBackPressed()) {
            super.onBackPressed();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (screen != null) screen.pauseBrowser();
    }

    @Override
    protected void onStop() {
        super.onStop();
        if (screen != null) screen.stopBrowser();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (screen != null) screen.resumeBrowser();
    }

    @Override
    protected void onDestroy() {
        if (screen != null) {
            screen.destroyBrowser();
            screen = null;
        }
        super.onDestroy();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (screen != null) screen.handleActivityResult(requestCode, resultCode, data);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (screen != null) screen.handleRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    // Public constant surface (values live in BrowserScreen).
    public static final String EXTRA_URL = BrowserScreen.EXTRA_URL;
    static final String DEFAULT_URL = BrowserScreen.DEFAULT_URL;
    static final long HISTORY_DEBOUNCE_MS = BrowserScreen.HISTORY_DEBOUNCE_MS;
    static final int MAX_TABS = BrowserScreen.MAX_TABS;
    static final int REQUEST_SELECT_VAULT = BrowserScreen.REQUEST_SELECT_VAULT;
    static final String TAG_MUTED_TEXT = BrowserScreen.TAG_MUTED_TEXT;
    static final String UI_PREFS_NAME = BrowserScreen.UI_PREFS_NAME;
    static final String KEY_THEME_MODE = BrowserScreen.KEY_THEME_MODE;
    static final String KEY_UI_LANGUAGE = BrowserScreen.KEY_UI_LANGUAGE;
    static final String UI_LANGUAGE_ZH_CN = BrowserScreen.UI_LANGUAGE_ZH_CN;
    static final String UI_LANGUAGE_EN = BrowserScreen.UI_LANGUAGE_EN;
    static final String UA_MODE_MOBILE = BrowserScreen.UA_MODE_MOBILE;
    static final String UA_MODE_DESKTOP = BrowserScreen.UA_MODE_DESKTOP;
    static final String THEME_APP = BrowserScreen.THEME_APP;
    static final String THEME_SYSTEM = BrowserScreen.THEME_SYSTEM;
    static final String THEME_LIGHT = BrowserScreen.THEME_LIGHT;
    static final String THEME_DARK = BrowserScreen.THEME_DARK;
    static final String WORKSPACE_ASSET_BASE = BrowserScreen.WORKSPACE_ASSET_BASE;
    static final int ICON_RELOAD = BrowserScreen.ICON_RELOAD;
    static final int ICON_COPY = BrowserScreen.ICON_COPY;
    static final int ICON_SHARE = BrowserScreen.ICON_SHARE;
    static final int ICON_LINK = BrowserScreen.ICON_LINK;
    static final int ICON_BOOKMARK = BrowserScreen.ICON_BOOKMARK;
    static final int ICON_PAGE = BrowserScreen.ICON_PAGE;
    static final int ICON_INFO = BrowserScreen.ICON_INFO;
    static final int ICON_EXTERNAL = BrowserScreen.ICON_EXTERNAL;
    static final int ICON_TABS = BrowserScreen.ICON_TABS;
    static final int ICON_ADD = BrowserScreen.ICON_ADD;
    static final int ICON_CLOSE = BrowserScreen.ICON_CLOSE;
    static final int ICON_SELECT = BrowserScreen.ICON_SELECT;
    static final int ICON_TEXT = BrowserScreen.ICON_TEXT;
    static final int ICON_HOME = BrowserScreen.ICON_HOME;

    /** One browser tab; the browser workspace in {@link BrowserScreen} owns the instances. */
    static final class Tab {
        final int id;
        WebView webView;
        String title;
        String url;
        boolean loading;
        int progress;
        boolean currentPageHadError;
        String errorUrl;
        String errorDescription;
        String mainFrameHttpErrorUrl;
        String mainFrameHttpErrorDescription;
        String lastCommittedUrl;
        String pendingHistoryUrl;
        String source;
        boolean isPopup;
        boolean restoredInitialLoad;
        String appliedUserAgentMode;
        boolean rendererGone;
        long navigationGeneration;
        long mainFrameNavigationId;
        long httpErrorNavigationId = -1L;
        long committedNavigationId = -1L;
        long successfulNavigationId = -1L;
        long titleNavigationId = -1L;
        boolean userStopped;
        Runnable deferredError;
        final long createdAt;
        long lastActiveAt;

        Tab(int id, long now, String url) {
            this.id = id;
            this.createdAt = now;
            this.lastActiveAt = now;
            this.url = url;
            this.title = url;
            this.source = "normal";
        }
    }
}
