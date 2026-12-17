package md.obsidian;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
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
    }

    public void closeBrowser() {
        if (browserOverlay != null) {
            browserOverlay.setVisibility(View.GONE);
        }
        if (browserScreen != null) {
            browserScreen.hideEmbedded();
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
