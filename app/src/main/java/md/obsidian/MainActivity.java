package md.obsidian;

import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.webkit.WebView;
import android.widget.FrameLayout;

import com.android.markdown.browser.BrowserActivity;
import com.android.markdown.browser.BrowserScreen;
import com.getcapacitor.j;

import gd.l;

/**
 * Single application entry point. It hosts the Obsidian workspace and, as a
 * native overlay, the browser workspace from {@link BrowserScreen}.
 */
public class MainActivity extends j {
    public static final String EXTRA_OPEN_BROWSER = "open_browser";

    private FrameLayout browserOverlay;
    private BrowserScreen browserScreen;
    private boolean hostBarsCaptured;
    private int hostStatusBarColor;
    private int hostNavigationBarColor;
    private int hostSystemUiVisibility;
    private Integer hostBarsAppearance;

    @Override // com.getcapacitor.j, androidx.fragment.app.j, c.j, q3.g, android.app.Activity
    protected void onCreate(Bundle bundle) {
        setTheme(l.f11071a);
        super.onCreate(bundle);
        browserOverlay = new FrameLayout(this);
        browserOverlay.setVisibility(View.GONE);
        browserOverlay.setOnApplyWindowInsetsListener((view, insets) -> {
            applyOverlayInsets(insets);
            return insets;
        });
        ((ViewGroup) findViewById(android.R.id.content)).addView(
                browserOverlay,
                new ViewGroup.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.MATCH_PARENT));
        handleBrowserIntent(getIntent());
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        handleBrowserIntent(intent);
    }

    private void handleBrowserIntent(Intent intent) {
        if (intent == null) {
            return;
        }
        if (intent.getBooleanExtra(EXTRA_OPEN_BROWSER, false)) {
            openBrowser(intent.getStringExtra(BrowserActivity.EXTRA_URL));
            return;
        }
        Uri data = intent.getData();
        if (Intent.ACTION_VIEW.equals(intent.getAction()) && data != null
                && ("http".equals(data.getScheme()) || "https".equals(data.getScheme()))) {
            openBrowser(data.toString());
        }
    }

    public void openBrowser() {
        openBrowser(null);
    }

    /** Shows the browser workspace overlay, optionally loading {@code url}. */
    public void openBrowser(String url) {
        if (browserOverlay == null) {
            return;
        }
        captureHostSystemBars();
        applyOverlayInsets(getWindow().getDecorView().getRootWindowInsets());
        if (browserScreen == null) {
            browserScreen = new BrowserScreen(this);
            browserScreen.openObsidianOverride = this::closeBrowser;
            browserOverlay.setVisibility(View.VISIBLE);
            browserScreen.installEmbedded(null, browserOverlay);
        } else {
            browserOverlay.setVisibility(View.VISIBLE);
            browserScreen.showEmbedded();
        }
        if (url != null && !url.trim().isEmpty()) {
            browserScreen.loadUrl(url.trim(), false);
        }
        syncBrowserTheme();
    }

    public void closeBrowser() {
        if (browserOverlay != null) {
            browserOverlay.setVisibility(View.GONE);
        }
        if (browserScreen != null) {
            browserScreen.hideEmbedded();
        }
        restoreHostSystemBars();
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        if (isBrowserOpen()) {
            if (browserScreen != null) {
                browserScreen.onHostConfigurationChanged();
            }
            syncBrowserTheme();
            if (browserOverlay != null) {
                browserOverlay.requestApplyInsets();
            }
        }
    }

    /**
     * Reads the live Obsidian design tokens from the trusted local workspace page.
     *
     * <p>The workspace can briefly report its pre-vault default colours while it
     * is still starting, so a few delayed probes follow the first one and the
     * last stable result wins.
     */
    private void syncBrowserTheme() {
        probeBrowserTheme();
        if (browserOverlay == null) {
            return;
        }
        for (long delay : new long[]{700L, 1600L, 3200L, 6400L}) {
            browserOverlay.postDelayed(() -> {
                if (isBrowserOpen()) {
                    probeBrowserTheme();
                }
            }, delay);
        }
    }

    private void probeBrowserTheme() {
        if (browserScreen == null || S == null) {
            return;
        }
        WebView webView = S.I();
        if (webView == null) {
            return;
        }
        try {
            webView.evaluateJavascript(BrowserScreen.hostThemeProbeScript(), value -> {
                boolean valid = value != null && !value.isEmpty()
                        && !"\"\"".equals(value) && !"null".equals(value);
                if (valid && browserScreen != null) {
                    browserScreen.applyHostTheme(value);
                }
            });
        } catch (RuntimeException ignored) {
            // Keep the cached theme when the workspace WebView is not ready.
        }
    }

    private void captureHostSystemBars() {
        if (hostBarsCaptured) {
            return;
        }
        Window window = getWindow();
        if (window == null) {
            return;
        }
        hostStatusBarColor = window.getStatusBarColor();
        hostNavigationBarColor = window.getNavigationBarColor();
        View decorView = window.getDecorView();
        if (decorView == null) {
            return;
        }
        hostSystemUiVisibility = decorView.getSystemUiVisibility();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            WindowInsetsController controller = decorView.getWindowInsetsController();
            if (controller != null) {
                hostBarsAppearance = controller.getSystemBarsAppearance();
            }
        }
        hostBarsCaptured = true;
    }

    private void restoreHostSystemBars() {
        if (!hostBarsCaptured) {
            return;
        }
        hostBarsCaptured = false;
        Window window = getWindow();
        if (window == null) {
            return;
        }
        window.setStatusBarColor(hostStatusBarColor);
        window.setNavigationBarColor(hostNavigationBarColor);
        View decorView = window.getDecorView();
        if (decorView == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            WindowInsetsController controller = decorView.getWindowInsetsController();
            if (controller != null && hostBarsAppearance != null) {
                controller.setSystemBarsAppearance(
                        hostBarsAppearance,
                        WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
                                | WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS);
            }
        } else {
            decorView.setSystemUiVisibility(hostSystemUiVisibility);
        }
    }

    public boolean isBrowserOpen() {
        return browserOverlay != null && browserOverlay.getVisibility() == View.VISIBLE;
    }

    private void applyOverlayInsets(WindowInsets insets) {
        if (browserOverlay == null) {
            return;
        }
        int top = insets == null ? 0 : insets.getSystemWindowInsetTop();
        int bottom = insets == null ? 0 : insets.getSystemWindowInsetBottom();
        if (insets != null && insets.getDisplayCutout() != null) {
            top = Math.max(top, insets.getDisplayCutout().getSafeInsetTop());
        }
        browserOverlay.setPadding(0, top, 0, bottom);
    }

    @Override
    public void onBackPressed() {
        if (isBrowserOpen()) {
            if (browserScreen != null && browserScreen.handleBackPressed()) {
                return;
            }
            closeBrowser();
            return;
        }
        super.onBackPressed();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (browserScreen != null) {
            browserScreen.handleActivityResult(requestCode, resultCode, data);
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (browserScreen != null) {
            browserScreen.handleRequestPermissionsResult(requestCode, permissions, grantResults);
        }
    }
}
