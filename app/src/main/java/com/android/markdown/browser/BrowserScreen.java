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

import static com.android.markdown.browser.BrowserActivity.*;

/**
 * The browser workspace implementation, hosted either by {@link BrowserActivity}
 * (standalone) or embedded inside another activity such as the Obsidian
 * {@code MainActivity}. It is a {@link android.content.ContextWrapper} over the
 * hosting activity so the original view-building code keeps working unchanged.
 */
public class BrowserScreen extends android.content.ContextWrapper implements MarkdownWorkspaceBridge.Host {
    private static BrowserScreen liveInstance;
    private final Activity hostActivity;
    private FrameLayout embeddedParent;
    private boolean lifecycleRegistered;
    /** When set (embedded mode), the "open Obsidian" action runs this instead of starting an activity. */
    public Runnable openObsidianOverride;

    public BrowserScreen(Activity hostActivity) {
        super(hostActivity);
        this.hostActivity = hostActivity;
    }

    Activity hostActivity() {
        return hostActivity;
    }

    boolean isEmbedded() {
        return embeddedParent != null;
    }

    public void hideEmbedded() {
        if (rootView != null) {
            rootView.setVisibility(View.GONE);
        }
        activityResumed = false;
        persistSession();
    }

    public void showEmbedded() {
        if (rootView != null) {
            rootView.setVisibility(View.VISIBLE);
        }
        activityResumed = true;
    }

    void startActivityForResult(Intent intent, int requestCode) {
        hostActivity.startActivityForResult(intent, requestCode);
    }

    void setResult(int resultCode) {
        hostActivity.setResult(resultCode);
    }

    void finish() {
        if (isEmbedded()) {
            hideEmbedded();
        } else {
            hostActivity.finish();
        }
    }

    boolean isFinishing() {
        return hostActivity.isFinishing();
    }

    Intent getIntent() {
        return hostActivity.getIntent();
    }

    void runOnUiThread(Runnable action) {
        hostActivity.runOnUiThread(action);
    }

    void requestPermissions(String[] permissions, int requestCode) {
        hostActivity.requestPermissions(permissions, requestCode);
    }

    boolean shouldShowRequestPermissionRationale(String permission) {
        return hostActivity.shouldShowRequestPermissionRationale(permission);
    }

    android.view.Window getWindow() {
        return hostActivity.getWindow();
    }

    android.app.Application getApplication() {
        return hostActivity.getApplication();
    }

    View findViewById(int id) {
        return rootView != null ? rootView.findViewById(id) : null;
    }

    static final int RESULT_OK = Activity.RESULT_OK;
    static final int RESULT_CANCELED = Activity.RESULT_CANCELED;
    public static final String EXTRA_URL = "url";
    public static final String EXTRA_BROWSER_URL = "browser_url";
    public static final String EXTRA_RESTORE_SESSION = "browser_restore_session";

    static final String DEFAULT_URL = "about:blank";
    private static final String SEARCH_URL_PREFIX = "https://www.bing.com/search?q=";
    private static final String KEY_CURRENT_URL = "browser_current_url";
    private static final String KEY_FAILED_URL = "browser_failed_url";
    private static final String KEY_ERROR_DESCRIPTION = "browser_error_description";
    private static final int REQUEST_FILE_CHOOSER = 1001;
    private static final int REQUEST_EXPORT_BOOKMARKS = 2001;
    private static final int REQUEST_IMPORT_BOOKMARKS = 2002;
    private static final int REQUEST_EXPORT_BOOKMARKS_HTML = 2003;
    private static final int REQUEST_IMPORT_BOOKMARKS_HTML = 2004;
    static final int REQUEST_SELECT_VAULT = 2006;
    private static final int REQUEST_BROWSER_ROLE = 2007;
    private static final long CHALLENGE_ERROR_DELAY_MS = 30_000L;
    private static final long HTTP_ERROR_DELAY_MS = 1_000L;
    private static final String BOOKMARKS_EXPORT_FILE_NAME = "markdown-browser-bookmarks.json";
    private static final String BOOKMARKS_HTML_EXPORT_FILE_NAME = "markdown-browser-bookmarks.html";
    static final String TAG_MUTED_TEXT = "browser_muted_text";
    private static final String TAG_TOOLBAR_ICON = "browser_toolbar_icon";
    private static final String TAG_PRIMARY_BUTTON = "browser_primary_button";
    private static final String TAG_SHELL_BUTTON = "browser_shell_button";
    private static final String TAG_COMPACT_BUTTON = "browser_compact_button";
    private static final String TAG_BROWSER_INPUT = "browser_input";
    private static final String TAG_COMPACT_INPUT = "browser_compact_input";
    private static final String TAG_ACTION_ROW = "browser_action_row";
    private static final String TAG_SECTION_TITLE = "browser_section_title";
    private static final String TAG_PANEL_ROOT = "browser_panel_root";
    private static final String TAG_LIST_ROW = "browser_list_row";
    private static final String TAG_SELECTED_LIST_ROW = "browser_selected_list_row";
    private static final String TAG_EMPTY_STATE = "browser_empty_state";
    private static final String TAG_DANGER_BUTTON = "browser_danger_button";
    // Obsidian mobile tokens measured on the host: input height 44dp, touch size
    // 44dp (we keep the accessibility minimum of 48dp), icon 24dp with a 2px
    // Lucide stroke, modal radius 30px (adapted to 24dp for native panels).
    private static final int UI_PAGE_PADDING_DP = 12;
    private static final int UI_CONTROL_GAP_DP = 8;
    private static final int UI_CONTROL_HEIGHT_DP = 44;
    private static final int UI_COMPACT_CONTROL_HEIGHT_DP = 36;
    private static final int UI_ICON_TOUCH_SIZE_DP = 48;
    private static final int UI_ICON_SIZE_DP = 22;
    private static final int UI_INPUT_RADIUS_DP = 10;
    private static final int UI_ADDRESS_RADIUS_DP = 22;
    private static final int UI_COMPACT_RADIUS_DP = 18;
    private static final int UI_BUTTON_RADIUS_DP = 22;
    private static final int UI_ICON_RADIUS_DP = 22;
    private static final int UI_LIST_RADIUS_DP = 12;
    private static final int UI_PANEL_RADIUS_DP = 24;
    private static final int UI_PANEL_PADDING_DP = 16;
    private static final long ONE_HOUR_MS = 60L * 60L * 1000L;
    private static final long ONE_DAY_MS = 24L * ONE_HOUR_MS;
    static final long HISTORY_DEBOUNCE_MS = 1500;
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
    static final int MAX_TABS = 5;
    private static final int MAX_ADDRESS_INPUT_LENGTH = 4096;
    private static final int MAX_EXTERNAL_URL_BYTES = 32_768;
    private static final int MAX_NOTE_URI_LENGTH = 8000;
    private static final int MAX_NOTE_BASENAME_LENGTH = 100;
    private static final int MAX_SELECTED_TEXT_CODE_POINTS = 3000;
    private static final int MAX_READABILITY_EXCERPT_CODE_POINTS = 2000;
    private static final int MIN_READABILITY_EXCERPT_CODE_POINTS = 20;
    private static final String READABILITY_ASSET_PATH = "public/lib/readability.js";
    static final String UI_PREFS_NAME = "browser_ui_preferences";
    static final String KEY_THEME_MODE = "theme_mode";
    static final String KEY_UI_LANGUAGE = "ui_language";
    static final String UI_LANGUAGE_ZH_CN = "zh-CN";
    static final String UI_LANGUAGE_EN = "en";
    private static final String KEY_WEB_USER_AGENT_MODE = "web_user_agent_mode";
    static final String UA_MODE_MOBILE = "mobile";
    static final String UA_MODE_DESKTOP = "desktop";
    private static final String DESKTOP_USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) "
            + "AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36";
    static final String THEME_APP = "app";
    static final String THEME_SYSTEM = "system";
    static final String THEME_LIGHT = "light";
    static final String THEME_DARK = "dark";
    private static final String WORKSPACE_ADDRESS_LABEL = "Markdown workspace";
    private static final String WORKSPACE_ADDRESS_LABEL_ZH_CN = "Markdown 工作区";
    static final String WORKSPACE_ASSET_BASE = "file:///android_asset/markdown_workspace/";

    private LinearLayout rootView;
    private LinearLayout toolbarView;
    private TextView titleView;
    EditText addressView;
    private Button backButton;
    private Button forwardButton;
    Button refreshStopButton;
    Button saveMarkdownButton;
    Button findButton;
    Button tabsToolbarButton;
    TextView tabsButton;
    ProgressBar progressBar;
    private View toolbarDivider;
    private LinearLayout findBar;
    private EditText findInputView;
    private TextView findCountView;
    private Button findPrevButton;
    private Button findNextButton;
    FrameLayout browserFrame;
    LinearLayout errorView;
    private TextView errorMessageView;
    WebView webView;
    WebView workspaceWebView;
    VaultRepository vaultRepository;
    MarkdownWorkspaceBridge workspaceBridge;
    boolean workspaceMode;
    boolean activityResumed;
    String pendingVaultPickerRequestId;
    String pendingWorkspaceLeaveToken;
    Runnable pendingWorkspaceLeaveAction;
    private ValueCallback<Uri[]> pendingFileChooserCallback;
    int pendingFileChooserTabId = -1;
    boolean isLoading;
    private String lastKnownUrl = DEFAULT_URL;
    String lastRecordedHistoryUrl;
    long lastRecordedHistoryAt;
    final List<Tab> tabs = new ArrayList<>();
    int activeTabIndex = -1;
    private int nextTabId = 1;
    boolean restoringSession;
    boolean suppressSessionPersist;
    boolean keepSessionClearedForBlankTab;
    private boolean suppressFindTextChanges;
    private String activeFindQuery;
    int findTabId = -1;
    private int activeFindMatchOrdinal = -1;
    private int activeFindMatchCount;
    Boolean appliedDarkTheme;
    AlertDialog settingsDialog;
    ScrollView settingsContentView;
    LinearLayout settingsPanelRoot;
    AlertDialog browserActionsDialog;
    LinearLayout browserActionsPanelRoot;
    LinearLayout bookmarksList;
    LinearLayout historyList;
    Switch recordHistorySwitch;
    Switch restoreTabsSwitch;
    Button resumeTabsButton;
    TextView resumeTabsStatusView;
    RadioGroup themeModeGroup;
    RadioButton appThemeButton;
    RadioButton systemThemeButton;
    RadioButton lightThemeButton;
    RadioButton darkThemeButton;
    boolean updatingThemeSelection;
    RadioGroup userAgentModeGroup;
    RadioButton mobileUserAgentButton;
    RadioButton desktopUserAgentButton;
    boolean updatingUserAgentSelection;
    TextView defaultBrowserStatusView;
    Button setDefaultBrowserButton;
    private String lastExternalIntentUrl;
    private long lastExternalIntentAt;

    private static final int ICON_OBSIDIAN = 1;
    private static final int ICON_SAVE_MARKDOWN = 2;
    private static final int ICON_BROWSER_ACTIONS = 3;
    private static final int ICON_SETTINGS = 4;
    private static final int ICON_BACK = 5;
    private static final int ICON_FORWARD = 6;
    static final int ICON_RELOAD = 7;
    private static final int ICON_STOP = 8;
    private static final int ICON_FIND = 9;
    static final int ICON_COPY = 10;
    static final int ICON_SHARE = 11;
    static final int ICON_LINK = 12;
    static final int ICON_BOOKMARK = 13;
    static final int ICON_PAGE = 14;
    static final int ICON_INFO = 15;
    static final int ICON_EXTERNAL = 16;
    static final int ICON_TABS = 17;
    static final int ICON_ADD = 18;
    static final int ICON_CLOSE = 19;
    static final int ICON_SELECT = 20;
    static final int ICON_TEXT = 21;
    static final int ICON_HOME = 22;
    private static final int ICON_MORE = 23;

    private static final class BrowserIconDrawable extends Drawable {
        private final int kind;
        private final int size;
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Path path = new Path();
        private int color;
        private int requestedAlpha = 255;
        private int stateAlpha = 255;

        BrowserIconDrawable(int kind, int color, int size) {
            this.kind = kind;
            this.color = color;
            this.size = size;
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        }

        void setColor(int color) {
            this.color = color;
            invalidateSelf();
        }

        @Override
        public void draw(Canvas canvas) {
            android.graphics.Rect bounds = getBounds();
            float scale = Math.min(bounds.width(), bounds.height()) / 24f;
            float left = bounds.centerX() - 12f * scale;
            float top = bounds.centerY() - 12f * scale;
            canvas.save();
            canvas.translate(left, top);
            canvas.scale(scale, scale);
            paint.setColor(color);
            paint.setAlpha(requestedAlpha * stateAlpha / 255);
            paint.setStrokeWidth(2f);
            paint.setStyle(Paint.Style.STROKE);
            path.reset();
            drawIcon(canvas);
            canvas.restore();
        }

        private void drawIcon(Canvas canvas) {
            switch (kind) {
                case ICON_OBSIDIAN:
                    path.moveTo(12, 2); path.lineTo(18.5f, 7); path.lineTo(17, 17.5f);
                    path.lineTo(11, 22); path.lineTo(5, 16); path.lineTo(6.5f, 6.5f); path.close();
                    canvas.drawPath(path, paint);
                    canvas.drawLine(6.5f, 6.5f, 14, 9, paint);
                    canvas.drawLine(14, 9, 11, 22, paint);
                    canvas.drawLine(14, 9, 18.5f, 7, paint);
                    break;
                case ICON_SAVE_MARKDOWN:
                case ICON_PAGE:
                    path.moveTo(6, 2.5f); path.lineTo(14, 2.5f); path.lineTo(19, 7.5f);
                    path.lineTo(19, 21.5f); path.lineTo(6, 21.5f); path.close();
                    canvas.drawPath(path, paint);
                    canvas.drawLine(14, 2.5f, 14, 7.5f, paint);
                    canvas.drawLine(14, 7.5f, 19, 7.5f, paint);
                    if (kind == ICON_SAVE_MARKDOWN) {
                        canvas.drawLine(12, 10, 12, 17, paint);
                        canvas.drawLine(9.5f, 14.5f, 12, 17, paint);
                        canvas.drawLine(14.5f, 14.5f, 12, 17, paint);
                    } else {
                        canvas.drawLine(9, 12, 16, 12, paint);
                        canvas.drawLine(9, 16, 16, 16, paint);
                    }
                    break;
                case ICON_BROWSER_ACTIONS:
                    for (int row = 0; row < 2; row++) {
                        for (int col = 0; col < 2; col++) {
                            canvas.drawRoundRect(new RectF(4 + col * 9, 4 + row * 9,
                                    10 + col * 9, 10 + row * 9), 1, 1, paint);
                        }
                    }
                    break;
                case ICON_SETTINGS:
                    canvas.drawCircle(12, 12, 3.5f, paint);
                    canvas.drawCircle(12, 12, 7.5f, paint);
                    for (int i = 0; i < 8; i++) {
                        double a = Math.PI * i / 4d;
                        canvas.drawLine(12 + (float) Math.cos(a) * 7.5f, 12 + (float) Math.sin(a) * 7.5f,
                                12 + (float) Math.cos(a) * 10f, 12 + (float) Math.sin(a) * 10f, paint);
                    }
                    break;
                case ICON_BACK:
                case ICON_FORWARD:
                    canvas.drawLine(4, 12, 20, 12, paint);
                    canvas.drawLine(kind == ICON_BACK ? 4 : 20, 12,
                            kind == ICON_BACK ? 11 : 13, 5, paint);
                    canvas.drawLine(kind == ICON_BACK ? 4 : 20, 12,
                            kind == ICON_BACK ? 11 : 13, 19, paint);
                    break;
                case ICON_RELOAD:
                    canvas.drawArc(new RectF(4, 4, 20, 20), -55, 285, false, paint);
                    path.moveTo(18, 3.5f); path.lineTo(20.5f, 8); path.lineTo(15.5f, 7.5f);
                    canvas.drawPath(path, paint);
                    break;
                case ICON_STOP:
                    paint.setStyle(Paint.Style.FILL);
                    canvas.drawRoundRect(new RectF(6, 6, 18, 18), 1.5f, 1.5f, paint);
                    break;
                case ICON_FIND:
                    canvas.drawCircle(10.5f, 10.5f, 6.5f, paint);
                    canvas.drawLine(15.5f, 15.5f, 21, 21, paint);
                    break;
                case ICON_COPY:
                    canvas.drawRoundRect(new RectF(5, 7, 16, 19), 1.5f, 1.5f, paint);
                    canvas.drawRoundRect(new RectF(8, 4, 19, 16), 1.5f, 1.5f, paint);
                    break;
                case ICON_SHARE:
                    canvas.drawLine(8, 8, 16, 5, paint); canvas.drawLine(8, 15, 16, 19, paint);
                    canvas.drawCircle(6, 11.5f, 2.5f, paint); canvas.drawCircle(18, 4.5f, 2.5f, paint);
                    canvas.drawCircle(18, 19.5f, 2.5f, paint);
                    break;
                case ICON_LINK:
                    canvas.drawArc(new RectF(3, 8, 14, 17), 45, 270, false, paint);
                    canvas.drawArc(new RectF(10, 7, 21, 16), 225, 270, false, paint);
                    canvas.drawLine(9, 14, 15, 10, paint);
                    break;
                case ICON_BOOKMARK:
                    path.moveTo(7, 3); path.lineTo(17, 3); path.lineTo(17, 21);
                    path.lineTo(12, 17.5f); path.lineTo(7, 21); path.close(); canvas.drawPath(path, paint);
                    break;
                case ICON_INFO:
                    canvas.drawCircle(12, 12, 9, paint); canvas.drawLine(12, 10.5f, 12, 17, paint);
                    paint.setStyle(Paint.Style.FILL); canvas.drawCircle(12, 7, 1.1f, paint);
                    break;
                case ICON_EXTERNAL:
                    path.moveTo(11, 5); path.lineTo(5, 5); path.lineTo(5, 19); path.lineTo(19, 19);
                    path.lineTo(19, 13); canvas.drawPath(path, paint);
                    canvas.drawLine(11, 13, 20, 4, paint); canvas.drawLine(14, 4, 20, 4, paint);
                    canvas.drawLine(20, 4, 20, 10, paint);
                    break;
                case ICON_TABS:
                    canvas.drawRoundRect(new RectF(4, 7, 15, 19), 1.5f, 1.5f, paint);
                    canvas.drawRoundRect(new RectF(9, 4, 20, 16), 1.5f, 1.5f, paint);
                    break;
                case ICON_ADD:
                    canvas.drawRoundRect(new RectF(4, 4, 20, 20), 2, 2, paint);
                    canvas.drawLine(12, 8, 12, 16, paint); canvas.drawLine(8, 12, 16, 12, paint);
                    break;
                case ICON_CLOSE:
                    canvas.drawLine(5, 5, 19, 19, paint); canvas.drawLine(19, 5, 5, 19, paint);
                    break;
                case ICON_SELECT:
                    canvas.drawLine(4, 9, 4, 4, paint); canvas.drawLine(4, 4, 9, 4, paint);
                    canvas.drawLine(15, 4, 20, 4, paint); canvas.drawLine(20, 4, 20, 9, paint);
                    canvas.drawLine(20, 15, 20, 20, paint); canvas.drawLine(20, 20, 15, 20, paint);
                    canvas.drawLine(9, 20, 4, 20, paint); canvas.drawLine(4, 20, 4, 15, paint);
                    break;
                case ICON_TEXT:
                    canvas.drawLine(5, 5, 19, 5, paint); canvas.drawLine(12, 5, 12, 19, paint);
                    canvas.drawLine(8, 19, 16, 19, paint);
                    break;
                case ICON_HOME:
                    path.moveTo(3.5f, 11.5f); path.lineTo(12, 4); path.lineTo(20.5f, 11.5f);
                    path.moveTo(6, 10); path.lineTo(6, 20); path.lineTo(18, 20); path.lineTo(18, 10);
                    path.moveTo(10, 20); path.lineTo(10, 14); path.lineTo(14, 14); path.lineTo(14, 20);
                    canvas.drawPath(path, paint);
                    break;
                case ICON_MORE:
                    paint.setStyle(Paint.Style.FILL);
                    canvas.drawCircle(5, 12, 1.6f, paint);
                    canvas.drawCircle(12, 12, 1.6f, paint);
                    canvas.drawCircle(19, 12, 1.6f, paint);
                    paint.setStyle(Paint.Style.STROKE);
                    break;
                default:
                    canvas.drawCircle(12, 12, 8, paint);
            }
        }

        @Override public void setAlpha(int alpha) { requestedAlpha = alpha; invalidateSelf(); }
        @Override public void setColorFilter(ColorFilter colorFilter) { paint.setColorFilter(colorFilter); }
        @Override public int getOpacity() { return PixelFormat.TRANSLUCENT; }
        @Override public int getIntrinsicWidth() { return size; }
        @Override public int getIntrinsicHeight() { return size; }
        @Override public boolean isStateful() { return true; }

        @Override
        protected boolean onStateChange(int[] state) {
            boolean enabled = false;
            boolean pressed = false;
            for (int value : state) {
                if (value == android.R.attr.state_enabled) enabled = true;
                if (value == android.R.attr.state_pressed) pressed = true;
            }
            int nextAlpha = enabled ? (pressed ? 180 : 255) : 96;
            if (nextAlpha == stateAlpha) return false;
            stateAlpha = nextAlpha;
            invalidateSelf();
            return true;
        }
    }

    private static final class AddressInputResult {
        final String url;
        final boolean unsupported;
        final boolean tooLong;

        private AddressInputResult(String url, boolean unsupported, boolean tooLong) {
            this.url = url;
            this.unsupported = unsupported;
            this.tooLong = tooLong;
        }

        static AddressInputResult url(String url) {
            return new AddressInputResult(url, false, false);
        }

        static AddressInputResult unsupported() {
            return new AddressInputResult(null, true, false);
        }

        static AddressInputResult tooLong() {
            return new AddressInputResult(null, false, true);
        }

        static AddressInputResult empty() {
            return new AddressInputResult(null, false, false);
        }
    }

    /** Embed the browser UI in a container that already belongs to the host activity. */
    public void installEmbedded(Bundle savedInstanceState, FrameLayout parent) {
        this.embeddedParent = parent;
        registerLifecycle();
        install(savedInstanceState);
    }

    private final android.app.Application.ActivityLifecycleCallbacks lifecycleCallbacks =
            new android.app.Application.ActivityLifecycleCallbacks() {
                @Override
                public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
                }

                @Override
                public void onActivityStarted(Activity activity) {
                }

                @Override
                public void onActivityResumed(Activity activity) {
                    if (activity == hostActivity && embeddedParent != null) resumeBrowser();
                }

                @Override
                public void onActivityPaused(Activity activity) {
                    if (activity == hostActivity && embeddedParent != null) pauseBrowser();
                }

                @Override
                public void onActivityStopped(Activity activity) {
                    if (activity == hostActivity && embeddedParent != null) stopBrowser();
                }

                @Override
                public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                }

                @Override
                public void onActivityDestroyed(Activity activity) {
                    if (activity == hostActivity && embeddedParent != null) destroyBrowser();
                }
            };

    private void registerLifecycle() {
        if (!lifecycleRegistered) {
            hostActivity.getApplication().registerActivityLifecycleCallbacks(lifecycleCallbacks);
            lifecycleRegistered = true;
        }
    }

    private void unregisterLifecycle() {
        if (lifecycleRegistered) {
            hostActivity.getApplication().unregisterActivityLifecycleCallbacks(lifecycleCallbacks);
            lifecycleRegistered = false;
        }
    }

    void install(Bundle savedInstanceState) {
        liveInstance = this;
        boolean dark = shouldUseDarkTheme();
        appliedDarkTheme = dark;

        rootView = new LinearLayout(this);
        rootView.setOrientation(LinearLayout.VERTICAL);
        rootView.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
        ));
        if (embeddedParent == null) {
            // In embedded mode the host activity owns the window insets and
            // pads the container instead (the sibling WebView would otherwise
            // consume the insets before they reach this view).
            applyTopWindowInsets(rootView);
        }

        buildToolbar(rootView);

        browserFrame = new FrameLayout(this);
        browserFrame.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
        ));

        buildErrorView(browserFrame);
        createMarkdownWorkspace();
        rootView.addView(browserFrame);
        if (embeddedParent != null) {
            embeddedParent.addView(rootView);
        } else {
            hostActivity.setContentView(rootView);
        }
        applyBrowserTheme();
        webClipController.initialize();

        if (embeddedParent != null) {
            // Embedded mode: the host activity's launch intent belongs to the
            // host, not to the browser. Restore the browser session if there is
            // one, otherwise start from the browser home (the Markdown
            // workspace), matching the old BrowserHomeActivity behaviour.
            if (!restoreSessionIfAvailable()) {
                Tab initialTab = createTab(DEFAULT_URL, false);
                switchToTab(tabs.indexOf(initialTab));
                loadUrl(DEFAULT_URL, false);
                showMarkdownWorkspace();
            }
            return;
        }

        Intent initialIntent = getIntent();
        rememberExternalIntent(initialIntent);
        boolean hasExplicitInitialUrl = hasExplicitInitialUrl(initialIntent);
        boolean restoreSessionRequested = isRestoreSessionRequested(initialIntent);
        boolean openWorkspaceOnLaunch = !hasExplicitInitialUrl && !restoreSessionRequested;
        String initialUrl = resolveInitialUrl(initialIntent);
        if (savedInstanceState != null) {
            String savedUrl = savedInstanceState.getString(KEY_CURRENT_URL);
            initialUrl = firstNonEmpty(savedUrl, initialUrl);
        } else if (!hasExplicitInitialUrl) {
            if (restoreSessionIfAvailable()) {
                if (openWorkspaceOnLaunch) {
                    showMarkdownWorkspace();
                }
                return;
            }
            if (restoreSessionRequested) {
                Toast.makeText(this, "No saved tabs.", Toast.LENGTH_SHORT).show();
            }
        }
        Tab initialTab = createTab(firstNonEmpty(initialUrl, DEFAULT_URL), false);
        switchToTab(tabs.indexOf(initialTab));
        loadUrl(firstNonEmpty(initialUrl, DEFAULT_URL), false);
        if (savedInstanceState != null) {
            String failedUrl = savedInstanceState.getString(KEY_FAILED_URL);
            if (failedUrl != null) {
                showErrorPage(initialTab, failedUrl, savedInstanceState.getString(KEY_ERROR_DESCRIPTION));
            }
        }
        if (openWorkspaceOnLaunch) {
            showMarkdownWorkspace();
        }
    }

    void handleNewIntent(Intent intent) {
        hostActivity.setIntent(intent);
        if (isExternalWebIntent(intent)) {
            openExternalWebIntent(intent);
        } else if (getActiveTab() != null && hasExplicitInitialUrl(intent)) {
            showBrowserMode();
            loadUrl(resolveInitialUrl(intent), false);
        }
    }

    void saveState(Bundle outState) {
        outState.putString(KEY_CURRENT_URL, getCurrentUrl());
        Tab tab = getActiveTab();
        if (tab != null && tab.errorUrl != null) {
            outState.putString(KEY_FAILED_URL, tab.errorUrl);
            outState.putString(KEY_ERROR_DESCRIPTION, tab.errorDescription);
        }
    }

    boolean handleKeyEvent(KeyEvent event) {
        if (event != null
                && event.getKeyCode() == KeyEvent.KEYCODE_BACK
                && event.getAction() == KeyEvent.ACTION_UP
                && isFindBarVisible()) {
            hideFindBar(true);
            return true;
        }
        return false;
    }

    public boolean handleBackPressed() {
        if (addressView != null && addressView.hasFocus()) {
            addressView.clearFocus();
            hideKeyboard(addressView);
            return true;
        }
        if (workspaceMode) {
            handleWorkspaceBack();
            return true;
        }
        if (isFindBarVisible()) {
            hideFindBar(true);
            return true;
        }
        Tab tab = getActiveTab();
        if (tab != null && tab.webView != null && tab.webView.canGoBack()) {
            tab.webView.goBack();
            return true;
        }
        if (tabs.size() > 1) {
            closeTabAt(activeTabIndex);
            return true;
        }
        return false;
    }

    public void pauseBrowser() {
        activityResumed = false;
        persistSession();
        WebView view = webView;
        if (view != null) {
            view.onPause();
        }
        if (workspaceWebView != null) {
            workspaceWebView.onPause();
        }
    }

    public void stopBrowser() {
        persistSession();
    }

    public void resumeBrowser() {
        activityResumed = true;
        boolean dark = shouldUseDarkTheme();
        if (appliedDarkTheme == null || appliedDarkTheme.booleanValue() != dark) {
            appliedDarkTheme = dark;
        }
        applyBrowserTheme();
        WebView view = webView;
        if (view != null) {
            view.onResume();
        }
        if (workspaceWebView != null) {
            workspaceWebView.onResume();
        }
        if (settingsDialog != null && settingsDialog.isShowing()) {
            updateRecordHistorySwitch();
            updateRestoreTabsSwitch();
            refreshBrowserLists();
            refreshDefaultBrowserStatus();
            applySettingsTheme();
        }
        if (browserActionsDialog != null && browserActionsDialog.isShowing()) {
            applyBrowserActionsTheme();
        }
    }

    public void destroyBrowser() {
        unregisterLifecycle();
        if (liveInstance == this) liveInstance = null;
        activityResumed = false;
        persistSession();
        webClipController.destroy();
        downloadController.destroy();

        completeFileChooser(null);
        hideFindBar(true);
        for (int i = tabs.size() - 1; i >= 0; i--) {
            destroyTabWebView(tabs.get(i));
        }
        tabs.clear();
        webView = null;
        pendingVaultPickerRequestId = null;
        if (workspaceWebView != null) {
            if (workspaceBridge != null) {
                workspaceWebView.removeJavascriptInterface("AndroidVault");
                workspaceBridge.destroy();
                workspaceBridge = null;
            }
            ViewGroup workspaceParent = (ViewGroup) workspaceWebView.getParent();
            if (workspaceParent != null) {
                workspaceParent.removeView(workspaceWebView);
            }
            workspaceWebView.stopLoading();
            workspaceWebView.clearHistory();
            workspaceWebView.destroy();
            workspaceWebView = null;
        }
        vaultRepository = null;
        if (settingsDialog != null) {
            settingsDialog.dismiss();
            settingsDialog = null;
        }
        if (browserActionsDialog != null) {
            browserActionsDialog.dismiss();
            browserActionsDialog = null;
        }
    }

    public void handleActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == REQUEST_BROWSER_ROLE) {
            refreshDefaultBrowserStatus();
            return;
        }
        if (requestCode == REQUEST_SELECT_VAULT) {
            String requestId = pendingVaultPickerRequestId;
            pendingVaultPickerRequestId = null;
            if (workspaceBridge != null) {
                workspaceBridge.handleVaultPickerResult(requestId, resultCode, data);
            }
            return;
        }
        if (requestCode == REQUEST_IMPORT_BOOKMARKS) {
            if (resultCode == RESULT_OK && data != null && data.getData() != null) {
                previewBookmarksImport(data.getData());
            }
            return;
        }
        if (requestCode == REQUEST_IMPORT_BOOKMARKS_HTML) {
            if (resultCode == RESULT_OK && data != null && data.getData() != null) {
                previewBookmarksHtmlImport(data.getData());
            }
            return;
        }
        if (requestCode == REQUEST_EXPORT_BOOKMARKS_HTML) {
            if (resultCode == RESULT_OK && data != null && data.getData() != null) {
                exportBookmarksHtmlToUri(data.getData());
            }
            return;
        }
        if (requestCode == REQUEST_EXPORT_BOOKMARKS) {
            if (resultCode == RESULT_OK && data != null && data.getData() != null) {
                exportBookmarksToUri(data.getData());
            }
            return;
        }
        if (requestCode != REQUEST_FILE_CHOOSER) {
            return;
        }

        Uri[] results = null;
        try {
            results = WebChromeClient.FileChooserParams.parseResult(resultCode, data);
            if (results == null && resultCode == RESULT_OK) {
                results = parseFileChooserResult(data);
            }
        } catch (RuntimeException e) {
            results = null;
        }
        completeFileChooser(results);
    }

    public void handleRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        if (browserNotificationController.onRequestPermissionsResult(requestCode, grantResults)) {
            return;
        }
    }

    private void buildToolbar(LinearLayout parent) {
        toolbarView = new LinearLayout(this);
        toolbarView.setOrientation(LinearLayout.VERTICAL);
        toolbarView.setPadding(
                dp(UI_PAGE_PADDING_DP), dp(6), dp(UI_PAGE_PADDING_DP), 0);
        toolbarView.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));

        LinearLayout addressRow = new LinearLayout(this);
        addressRow.setOrientation(LinearLayout.HORIZONTAL);
        addressRow.setGravity(Gravity.CENTER_VERTICAL);

        Button openObsidianButton = createToolbarIconButton(
                uiText("返回笔记", "Back to notes"), ICON_OBSIDIAN);
        openObsidianButton.setOnClickListener(v -> openObsidianAndEnsureBrowserNotification());
        addressRow.addView(openObsidianButton, new LinearLayout.LayoutParams(
                dp(UI_ICON_TOUCH_SIZE_DP), dp(UI_ICON_TOUCH_SIZE_DP)));

        addressView = new EditText(this);
        addressView.setSingleLine(true);
        addressView.setContentDescription(uiText("地址", "Address"));
        addressView.setHint(uiText("搜索或输入地址", "Search or enter address"));
        addressView.setSelectAllOnFocus(true);
        addressView.setImeOptions(EditorInfo.IME_ACTION_GO);
        addressView.setInputType(android.text.InputType.TYPE_CLASS_TEXT
                | android.text.InputType.TYPE_TEXT_VARIATION_URI);
        addressView.setTag(TAG_BROWSER_INPUT);
        addressView.setTextSize(15);
        addressView.setText(DEFAULT_URL);
        addressView.setOnEditorActionListener((view, actionId, event) -> {
            boolean keyboardGo = actionId == EditorInfo.IME_ACTION_SEARCH
                    || actionId == EditorInfo.IME_ACTION_GO
                    || actionId == EditorInfo.IME_ACTION_DONE;
            boolean enterKey = event != null
                    && event.getAction() == KeyEvent.ACTION_DOWN
                    && event.getKeyCode() == KeyEvent.KEYCODE_ENTER;
            if (keyboardGo || enterKey) {
                loadFromAddressBar();
                return true;
            }
            return false;
        });
        LinearLayout.LayoutParams addressParams = new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        addressParams.leftMargin = dp(4);
        addressParams.rightMargin = dp(UI_CONTROL_GAP_DP);
        addressRow.addView(addressView, addressParams);
        addressView.setOnFocusChangeListener((view, hasFocus) -> {
            if (hasFocus) {
                addressView.selectAll();
            }
            applyBrowserTheme();
        });

        Button goButton = new Button(this);
        goButton.setText(uiText("前往", "Go"));
        goButton.setContentDescription(uiText("前往", "Go"));
        goButton.setTag(TAG_PRIMARY_BUTTON);
        goButton.setTextSize(14);
        goButton.setMinWidth(dp(56));
        goButton.setOnClickListener(v -> loadFromAddressBar());
        addressRow.addView(goButton, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        toolbarView.addView(addressRow, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));

        HorizontalScrollView toolbarScroll = new HorizontalScrollView(this);
        toolbarScroll.setHorizontalScrollBarEnabled(false);
        toolbarScroll.setFillViewport(true);
        toolbarScroll.setOverScrollMode(View.OVER_SCROLL_NEVER);

        LinearLayout iconRow = new LinearLayout(this);
        iconRow.setOrientation(LinearLayout.HORIZONTAL);
        iconRow.setGravity(Gravity.CENTER_VERTICAL | Gravity.CENTER_HORIZONTAL);

        backButton = createToolbarIconButton(uiText("网页后退", "Back in page"), ICON_BACK);
        backButton.setOnClickListener(v -> {
            if (workspaceMode) {
                handleWorkspaceBack();
                return;
            }
            Tab tab = getActiveTab();
            if (tab != null && tab.webView != null && tab.webView.canGoBack()) {
                tab.webView.goBack();
            }
        });
        addToolbarIcon(iconRow, backButton, false);

        forwardButton = createToolbarIconButton(uiText("网页前进", "Forward in page"), ICON_FORWARD);
        forwardButton.setOnClickListener(v -> {
            if (workspaceMode) {
                return;
            }
            Tab tab = getActiveTab();
            if (tab != null && tab.webView != null && tab.webView.canGoForward()) {
                tab.webView.goForward();
            }
        });
        addToolbarIcon(iconRow, forwardButton, false);

        refreshStopButton = createToolbarIconButton(uiText("重新加载", "Reload"), ICON_RELOAD);
        refreshStopButton.setOnClickListener(v -> reloadOrStopCurrentPage());
        addToolbarIcon(iconRow, refreshStopButton, false);

        findButton = createToolbarIconButton(uiText("在页面中查找", "Find in page"), ICON_FIND);
        findButton.setOnClickListener(v -> {
            if (!workspaceMode) {
                showFindBar();
            }
        });
        addToolbarIcon(iconRow, findButton, false);

        saveMarkdownButton = createToolbarIconButton(
                uiText("将页面保存为 Markdown", "Save page as Markdown"), ICON_SAVE_MARKDOWN);
        saveMarkdownButton.setOnClickListener(v -> {
            if (workspaceMode) {
                Toast.makeText(this, "Open a web page first.", Toast.LENGTH_SHORT).show();
            } else {
                showSavePageAsMarkdownConfirmation();
            }
        });
        addToolbarIcon(iconRow, saveMarkdownButton, false);

        tabsToolbarButton = createToolbarIconButton(uiText("标签页", "Tabs"), ICON_TABS);
        tabsToolbarButton.setOnClickListener(v -> showTabsDialog());
        addToolbarIcon(iconRow, tabsToolbarButton, false);

        Button browserActionsButton = createToolbarIconButton(
                uiText("更多操作", "More actions"), ICON_MORE);
        browserActionsButton.setOnClickListener(v -> showBrowserActions());
        addToolbarIcon(iconRow, browserActionsButton, false);

        Button settingsButton = createToolbarIconButton(uiText("设置", "Settings"), ICON_SETTINGS);
        settingsButton.setOnClickListener(v -> showSettingsCenter());
        addToolbarIcon(iconRow, settingsButton, false);

        toolbarScroll.addView(iconRow, new HorizontalScrollView.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));
        LinearLayout.LayoutParams scrollParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        scrollParams.topMargin = dp(2);
        toolbarView.addView(toolbarScroll, scrollParams);

        progressBar = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
        progressBar.setMax(100);
        progressBar.setProgress(0);
        progressBar.setVisibility(View.INVISIBLE);
        toolbarView.addView(progressBar, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(2)));

        toolbarDivider = new View(this);
        toolbarView.addView(toolbarDivider, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(1)));

        parent.addView(toolbarView);
        updateNavigationState();
        updateTabsButton();
    }

    Button createToolbarIconButton(String description, int iconKind) {
        Button button = new Button(this);
        button.setText("");
        button.setContentDescription(description);
        button.setGravity(Gravity.CENTER);
        button.setTag(TAG_TOOLBAR_ICON);
        button.setMinWidth(0);
        button.setMinimumWidth(0);
        button.setMinHeight(dp(UI_ICON_TOUCH_SIZE_DP));
        button.setMinimumHeight(dp(UI_ICON_TOUCH_SIZE_DP));
        updateButtonIcon(button, iconKind);
        return button;
    }

    private void addToolbarIcon(LinearLayout row, Button button, boolean addStartMargin) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                dp(UI_ICON_TOUCH_SIZE_DP), dp(UI_ICON_TOUCH_SIZE_DP));
        if (addStartMargin) {
            params.leftMargin = dp(2);
        }
        row.addView(button, params);
    }

    void updateButtonIcon(Button button, int iconKind) {
        if (button == null) {
            return;
        }
        BrowserPalette palette = resolvedTheme();
        BrowserIconDrawable icon = new BrowserIconDrawable(
                iconKind,
                TAG_TOOLBAR_ICON.equals(button.getTag()) ? palette.textSecondary : palette.textPrimary,
                dp(UI_ICON_SIZE_DP));
        button.setCompoundDrawablesWithIntrinsicBounds(null, icon, null, null);
    }

    private void reloadOrStopCurrentPage() {
        if (workspaceMode) {
            if (workspaceBridge != null) {
                workspaceBridge.refreshWorkspace();
            }
            return;
        }
        Tab tab = getActiveTab();
        if (tab == null || tab.webView == null) {
            return;
        }
        if (tab.loading) {
            tab.userStopped = true;
            cancelDeferredError(tab, tab.webView);
            tab.webView.stopLoading();
            setLoading(false);
        } else if (tab.webView.getUrl() != null) {
            cancelDeferredError(tab, tab.webView);
            tab.webView.reload();
        } else {
            loadFromAddressBar();
        }
    }

    private void buildFindBar(LinearLayout toolbar) {
        findBar = new LinearLayout(this);
        findBar.setOrientation(LinearLayout.HORIZONTAL);
        findBar.setGravity(Gravity.CENTER_VERTICAL);
        findBar.setPadding(dp(8), dp(6), dp(8), dp(6));
        findBar.setVisibility(View.GONE);

        findInputView = new EditText(this);
        findInputView.setSingleLine(true);
        findInputView.setHint(uiText("在页面中查找", "Find in page"));
        findInputView.setImeOptions(EditorInfo.IME_ACTION_SEARCH);
        findInputView.setInputType(android.text.InputType.TYPE_CLASS_TEXT
                | android.text.InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS);
        findInputView.setTag(TAG_COMPACT_INPUT);
        findInputView.setTextSize(13);
        findInputView.setOnFocusChangeListener((view, hasFocus) -> applyBrowserTheme());
        findInputView.setOnEditorActionListener((view, actionId, event) -> {
            boolean keyboardSearch = actionId == EditorInfo.IME_ACTION_SEARCH
                    || actionId == EditorInfo.IME_ACTION_DONE;
            boolean enterKey = event != null
                    && event.getAction() == KeyEvent.ACTION_UP
                    && event.getKeyCode() == KeyEvent.KEYCODE_ENTER;
            if (keyboardSearch || enterKey) {
                findNextInPage(true);
                return true;
            }
            return false;
        });
        findInputView.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                if (suppressFindTextChanges) {
                    return;
                }
                runFindInPage(s == null ? null : s.toString());
            }
        });
        LinearLayout.LayoutParams findInputParams = new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        findInputParams.rightMargin = dp(6);
        findBar.addView(findInputView, findInputParams);

        findPrevButton = new Button(this);
        findPrevButton.setText(uiText("上一个", "Prev"));
        findPrevButton.setTag(TAG_COMPACT_BUTTON);
        findPrevButton.setTextSize(13);
        findPrevButton.setOnClickListener(v -> findNextInPage(false));
        findBar.addView(findPrevButton, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));

        findNextButton = new Button(this);
        findNextButton.setText(uiText("下一个", "Next"));
        findNextButton.setTag(TAG_COMPACT_BUTTON);
        findNextButton.setTextSize(13);
        findNextButton.setOnClickListener(v -> findNextInPage(true));
        findBar.addView(findNextButton, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));

        findCountView = new TextView(this);
        findCountView.setGravity(Gravity.CENTER);
        findCountView.setText("");
        findBar.addView(findCountView, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));
        findCountView.setMinWidth(dp(56));

        Button clearButton = new Button(this);
        clearButton.setText(uiText("清除", "Clear"));
        clearButton.setTag(TAG_COMPACT_BUTTON);
        clearButton.setTextSize(13);
        clearButton.setOnClickListener(v -> clearFindInputAndMatches());
        findBar.addView(clearButton, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));

        Button closeButton = new Button(this);
        closeButton.setText(uiText("关闭", "Close"));
        closeButton.setTag(TAG_COMPACT_BUTTON);
        closeButton.setTextSize(13);
        closeButton.setOnClickListener(v -> hideFindBar(true));
        findBar.addView(closeButton, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));

        toolbar.addView(findBar, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));
        updateFindNavigationButtons(false);
    }

    private void showFindBar() {
        if (workspaceMode) {
            return;
        }
        Tab tab = getActiveTab();
        if (tab == null || tab.webView == null || isActiveErrorPageVisible(tab)) {
            clearActiveFindMatches();
            Toast.makeText(this, uiText("没有可搜索的页面。", "No page to search."), Toast.LENGTH_SHORT).show();
            return;
        }
        if (findBar == null && toolbarView != null) {
            buildFindBar(toolbarView);
            applyBrowserTheme();
        }
        findTabId = tab.id;
        if (findBar != null) {
            findBar.setVisibility(View.VISIBLE);
        }
        if (findInputView != null) {
            findInputView.requestFocus();
            findInputView.selectAll();
            findInputView.post(() -> {
                InputMethodManager inputMethodManager =
                        (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
                if (inputMethodManager != null) {
                    inputMethodManager.showSoftInput(findInputView, InputMethodManager.SHOW_IMPLICIT);
                }
            });
            String query = findInputView.getText() == null ? "" : findInputView.getText().toString();
            if (query.isEmpty()) {
                activeFindQuery = "";
                updateFindCount(0, 0);
                updateFindNavigationButtons(false);
            } else {
                runFindInPage(query);
            }
        }
    }

    private void runFindInPage(String query) {
        activeFindQuery = query == null ? "" : query;
        Tab tab = getActiveTab();
        WebView activeView = getActiveFindWebView(tab);
        if (activeView == null) {
            updateFindCount(0, 0);
            updateFindNavigationButtons(false);
            return;
        }
        findTabId = tab.id;
        if (activeFindQuery.isEmpty()) {
            clearFindMatches(activeView);
            updateFindCount(0, 0);
            updateFindNavigationButtons(false);
            return;
        }
        if (findCountView != null) {
            findCountView.setText("...");
        }
        activeFindMatchOrdinal = -1;
        activeFindMatchCount = 0;
        updateFindNavigationButtons(false);
        activeView.findAllAsync(activeFindQuery);
    }

    private void findNextInPage(boolean forward) {
        if (activeFindQuery == null || activeFindQuery.isEmpty()) {
            return;
        }
        WebView activeView = getActiveFindWebView(getActiveTab());
        if (activeView != null) {
            activeView.findNext(forward);
            if (activeFindMatchCount > 0) {
                activeFindMatchOrdinal = forward
                        ? (activeFindMatchOrdinal + 1 + activeFindMatchCount) % activeFindMatchCount
                        : (activeFindMatchOrdinal - 1 + activeFindMatchCount) % activeFindMatchCount;
                updateFindCount(activeFindMatchOrdinal, activeFindMatchCount);
            }
        }
    }

    private void clearFindInputAndMatches() {
        suppressFindTextChanges = true;
        try {
            if (findInputView != null) {
                findInputView.setText("");
            }
        } finally {
            suppressFindTextChanges = false;
        }
        activeFindQuery = "";
        activeFindMatchOrdinal = -1;
        activeFindMatchCount = 0;
        clearActiveFindMatches();
        updateFindCount(0, 0);
        updateFindNavigationButtons(false);
    }

    void hideFindBar(boolean clearMatches) {
        if (clearMatches) {
            clearActiveFindMatches();
        }
        if (findBar != null) {
            findBar.setVisibility(View.GONE);
        }
        suppressFindTextChanges = true;
        try {
            if (findInputView != null) {
                findInputView.setText("");
            }
        } finally {
            suppressFindTextChanges = false;
        }
        activeFindQuery = null;
        findTabId = -1;
        activeFindMatchOrdinal = -1;
        activeFindMatchCount = 0;
        if (findCountView != null) {
            findCountView.setText("");
        }
        updateFindNavigationButtons(false);
        hideFindKeyboard();
    }

    private boolean isFindBarVisible() {
        return findBar != null && findBar.getVisibility() == View.VISIBLE;
    }

    private WebView getActiveFindWebView(Tab tab) {
        if (tab == null || tab.webView == null || tab.id != findTabId || !isActiveTab(tab)) {
            return null;
        }
        if (isActiveErrorPageVisible(tab)) {
            return null;
        }
        return tab.webView;
    }

    private void clearActiveFindMatches() {
        Tab tab = getActiveTab();
        clearFindMatches(tab == null ? null : tab.webView);
    }

    void clearFindMatches(WebView view) {
        if (view == null) {
            return;
        }
        try {
            view.clearMatches();
        } catch (RuntimeException e) {
            // Keep browsing usable if WebView is already tearing down.
        }
    }

    private void updateFindResult(Tab tab, int activeMatchOrdinal, int numberOfMatches, boolean isDoneCounting) {
        if (!isDoneCounting || tab == null || !isActiveTab(tab) || tab.id != findTabId || !isFindBarVisible()) {
            return;
        }
        if (activeFindQuery == null || activeFindQuery.isEmpty()) {
            activeFindMatchOrdinal = -1;
            activeFindMatchCount = 0;
            updateFindCount(0, 0);
            updateFindNavigationButtons(false);
            return;
        }
        activeFindMatchOrdinal = numberOfMatches > 0 ? activeMatchOrdinal : -1;
        activeFindMatchCount = Math.max(0, numberOfMatches);
        updateFindCount(activeMatchOrdinal, numberOfMatches);
        updateFindNavigationButtons(numberOfMatches > 0);
    }

    private void updateFindCount(int activeMatchOrdinal, int numberOfMatches) {
        if (findCountView == null) {
            return;
        }
        if (numberOfMatches <= 0) {
            findCountView.setText("0/0");
            return;
        }
        int displayOrdinal = activeMatchOrdinal < 0 ? 1 : activeMatchOrdinal + 1;
        if (displayOrdinal > numberOfMatches) {
            displayOrdinal = numberOfMatches;
        }
        findCountView.setText(displayOrdinal + "/" + numberOfMatches);
    }

    private void updateFindNavigationButtons(boolean enabled) {
        if (findPrevButton != null) {
            findPrevButton.setEnabled(enabled);
        }
        if (findNextButton != null) {
            findNextButton.setEnabled(enabled);
        }
    }

    boolean isActiveErrorPageVisible(Tab tab) {
        return tab != null && isActiveTab(tab)
                && (tab.currentPageHadError || tab.errorUrl != null
                || (errorView != null && errorView.getVisibility() == View.VISIBLE));
    }

    private void hideFindKeyboard() {
        if (findInputView == null) {
            return;
        }
        InputMethodManager inputMethodManager =
                (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(findInputView.getWindowToken(), 0);
        }
    }

    Tab createTab(String url, boolean enforceLimit) {
        return createTab(url, enforceLimit, System.currentTimeMillis(), "normal", false);
    }

    Tab createTab(String url, boolean enforceLimit, long createdAt, String source, boolean isPopup) {
        if (enforceLimit && tabs.size() >= MAX_TABS) {
            Toast.makeText(this, "Tab limit reached.", Toast.LENGTH_SHORT).show();
            return null;
        }
        String initialUrl = firstNonEmpty(url, DEFAULT_URL);
        long now = createdAt > 0L ? createdAt : System.currentTimeMillis();
        Tab tab = new Tab(nextTabId++, now, initialUrl);
        tab.source = firstNonEmpty(source, "normal");
        tab.isPopup = isPopup;
        tab.webView = createWebViewForTab(tab);
        tabs.add(tab);
        updateTabsButton();
        return tab;
    }

    private WebView createWebViewForTab(Tab tab) {
        WebView view = new WebView(this);
        view.setLayoutParams(new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
        ));
        view.setVisibility(View.GONE);
        configureWebView(view, tab);
        browserFrame.addView(view, 0);
        return view;
    }

    private void createMarkdownWorkspace() {
        workspaceController.createMarkdownWorkspace();
    }

    private String readWorkspaceAsset(String path) throws IOException {
        return workspaceController.readWorkspaceAsset(path);
    }

    void showMarkdownWorkspace() {
        workspaceController.showMarkdownWorkspace();
    }

    void showBrowserMode() {
        workspaceController.showBrowserMode();
    }

    void requestWorkspaceLeave(Runnable onAllowed) {
        workspaceController.requestWorkspaceLeave(onAllowed);
    }

    @Override
    public void completeWorkspaceLeave(String callbackToken) {
        workspaceController.completeWorkspaceLeave(callbackToken);
    }

    void handleWorkspaceBack() {
        workspaceController.handleWorkspaceBack();
    }

    @Override
    public void launchVaultPicker(String requestId) {
        workspaceController.launchVaultPicker(requestId);
    }

    @Override
    public void openWorkspaceExternalLink(String url) {
        workspaceController.openWorkspaceExternalLink(url);
    }

    @Override
    public void openGitSyncApp() {
        workspaceController.openGitSyncApp();
    }

    void openNewTab() {
        Tab tab = createTab(DEFAULT_URL, true);
        if (tab == null) {
            return;
        }
        switchToTab(tabs.indexOf(tab));
        loadUrl(DEFAULT_URL, false);
        persistSession();
    }

    private final WorkspaceController workspaceController = new WorkspaceController(this);
    private final TabController tabController = new TabController(this);
    private final BrowserStoreController browserStoreController = new BrowserStoreController(this);
    private final WebClipController webClipController = new WebClipController(this);
    private final BrowserNotificationController browserNotificationController =
            new BrowserNotificationController(this);
    private final DownloadController downloadController = new DownloadController(this);
    private final BrowserActionsController browserActionsController = new BrowserActionsController(this);
    private final SettingsController settingsController = new SettingsController(this);

    void showTabsDialog() {
        tabController.showTabsDialog();
    }

    private String buildTabTitle(Tab tab, boolean active) {
        return tabController.buildTabTitle(tab, active);
    }

    private String buildTabSubtitle(Tab tab) {
        return tabController.buildTabSubtitle(tab);
    }

    private String buildTabHost(String url) {
        return tabController.buildTabHost(url);
    }

    private String sanitizeTabTitle(String title) {
        return tabController.sanitizeTabTitle(title);
    }

    void closeTabAt(int index) {
        tabController.closeTabAt(index);
    }

    private void confirmCloseAllTabs() {
        tabController.confirmCloseAllTabs();
    }

    private void closeAllTabs() {
        tabController.closeAllTabs();
    }

    private void closeOtherTabs() {
        tabController.closeOtherTabs();
    }

    void destroyTabWebView(Tab tab) {
        tabController.destroyTabWebView(tab);
    }

    void switchToTab(int index) {
        tabController.switchToTab(index);
    }

    Tab getActiveTab() {
        return tabController.getActiveTab();
    }

    boolean isActiveTab(Tab tab) {
        return tabController.isActiveTab(tab);
    }

    private void updateTabsButton() {
        tabController.updateTabsButton();
    }

    void updateActiveTabUi() {
        tabController.updateActiveTabUi();
    }

    void renderErrorForActiveTab() {
        Tab tab = getActiveTab();
        boolean show = tab != null && tab.errorUrl != null;
        if (errorMessageView != null && show) {
            errorMessageView.setText(uiText(
                    "此站点可能不支持嵌入式浏览器，或拒绝了当前请求。",
                    "This site may not support embedded browsers or may have rejected the request.")
                    + "\n\n"
                    + firstNonEmpty(
                    tab.errorDescription,
                    uiText("未知加载错误", "Unknown loading error")));
        }
        if (errorView != null) {
            errorView.setVisibility(show ? View.VISIBLE : View.GONE);
            if (show) {
                errorView.bringToFront();
            }
        }
    }

    private void buildErrorView(FrameLayout parent) {
        errorView = new LinearLayout(this);
        errorView.setOrientation(LinearLayout.VERTICAL);
        errorView.setGravity(Gravity.CENTER);
        errorView.setPadding(dp(24), dp(24), dp(24), dp(24));
        BrowserPalette palette = resolvedTheme();
        errorView.setBackgroundColor(palette.background);
        errorView.setVisibility(View.GONE);

        LinearLayout errorPanel = new LinearLayout(this);
        errorPanel.setOrientation(LinearLayout.VERTICAL);
        errorPanel.setGravity(Gravity.CENTER_HORIZONTAL);
        errorPanel.setPadding(
                dp(UI_PANEL_PADDING_DP), dp(UI_PANEL_PADDING_DP),
                dp(UI_PANEL_PADDING_DP), dp(UI_PANEL_PADDING_DP));
        errorPanel.setBackground(createRoundedBackground(
                palette.surface, palette.border, UI_PANEL_RADIUS_DP, 1));

        TextView title = new TextView(this);
        title.setText(uiText("页面加载失败", "Page failed to load"));
        title.setTextColor(palette.textPrimary);
        title.setTextSize(18);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        title.setGravity(Gravity.CENTER);
        errorPanel.addView(title, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));

        errorMessageView = new TextView(this);
        errorMessageView.setTextColor(palette.textSecondary);
        errorMessageView.setTextSize(14);
        errorMessageView.setTag(TAG_MUTED_TEXT);
        errorMessageView.setGravity(Gravity.CENTER);
        errorMessageView.setPadding(0, dp(12), 0, dp(12));
        errorPanel.addView(errorMessageView, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));

        Button retryButton = new Button(this);
        retryButton.setText(uiText("重试", "Retry"));
        retryButton.setTag(TAG_PRIMARY_BUTTON);
        retryButton.setOnClickListener(v -> retryFailedUrl());
        LinearLayout.LayoutParams retryParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        retryParams.topMargin = dp(6);
        errorPanel.addView(retryButton, retryParams);

        Button externalButton = new Button(this);
        externalButton.setText(uiText("在系统浏览器中打开", "Open in system browser"));
        externalButton.setTag(TAG_SHELL_BUTTON);
        externalButton.setOnClickListener(v -> openFailedUrlInSystemBrowser());
        LinearLayout.LayoutParams externalParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        externalParams.topMargin = dp(8);
        errorPanel.addView(externalButton, externalParams);

        Button backButton = new Button(this);
        backButton.setText(uiText("返回", "Back"));
        backButton.setTag(TAG_SHELL_BUTTON);
        backButton.setOnClickListener(v -> backFromFailedPage());
        LinearLayout.LayoutParams backParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        backParams.topMargin = dp(8);
        errorPanel.addView(backButton, backParams);

        int errorPanelWidth = Math.max(1, Math.min(
                dp(480), getResources().getDisplayMetrics().widthPixels - dp(48)));
        errorView.addView(errorPanel, new LinearLayout.LayoutParams(
                errorPanelWidth, ViewGroup.LayoutParams.WRAP_CONTENT));

        parent.addView(errorView, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
        ));
    }

    @SuppressLint("SetJavaScriptEnabled")
    private void configureWebView(WebView view, Tab tab) {
        WebSettings settings = view.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setSupportMultipleWindows(true);
        applyUserAgentSettings(view, getUserAgentMode());
        tab.appliedUserAgentMode = getUserAgentMode();

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            settings.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            settings.setSafeBrowsingEnabled(true);
        }
        CookieManager cookieManager = CookieManager.getInstance();
        cookieManager.setAcceptCookie(true);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            cookieManager.setAcceptThirdPartyCookies(view, true);
        }

        view.setFindListener((activeMatchOrdinal, numberOfMatches, isDoneCounting) ->
                updateFindResult(tab, activeMatchOrdinal, numberOfMatches, isDoneCounting));

        view.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                cancelDeferredError(tab, view);
                tab.navigationGeneration++;
                tab.mainFrameNavigationId++;
                tab.committedNavigationId = -1L;
                tab.successfulNavigationId = -1L;
                tab.titleNavigationId = -1L;
                tab.userStopped = false;
                boolean preserveHttpError = isSameUrl(url, tab.mainFrameHttpErrorUrl);
                tab.loading = true;
                tab.progress = 0;
                tab.url = firstNonEmpty(url, tab.url, DEFAULT_URL);
                tab.pendingHistoryUrl = url;
                if (preserveHttpError) {
                    tab.currentPageHadError = true;
                    tab.errorUrl = firstNonEmpty(tab.mainFrameHttpErrorUrl, tab.errorUrl);
                    tab.errorDescription = firstNonEmpty(tab.mainFrameHttpErrorDescription, tab.errorDescription);
                } else {
                    clearErrorState(tab);
                }
                if (isActiveTab(tab)) {
                    hideFindBar(true);
                    setLoading(true);
                    if (!preserveHttpError) {
                        hideErrorPage();
                    }
                    updateAddress(url);
                    updateNavigationState();
                }
            }

            @Override
            public void onPageCommitVisible(WebView view, String url) {
                super.onPageCommitVisible(view, url);
                tab.committedNavigationId = tab.mainFrameNavigationId;
                if (isSuccessfulNavigationCallback(tab, view, url)) {
                    markNavigationSuccessful(tab, view, url);
                }
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                tab.loading = false;
                tab.progress = 100;
                tab.url = firstNonEmpty(url, view == null ? null : view.getUrl(), tab.url, DEFAULT_URL);
                tab.lastCommittedUrl = tab.url;
                if (isSuccessfulNavigationCallback(tab, view, url)) {
                    markNavigationSuccessful(tab, view, url);
                }
                if (isActiveTab(tab)) {
                    setLoading(false);
                    updateAddress(tab.url);
                    updateNavigationState();
                    recordHistoryIfSuccessful(tab, view, url);
                }
                persistSession();
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                return shouldBlockNavigation(tab, request == null ? null : request.getUrl());
            }

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                return shouldBlockNavigation(tab, parseUri(url));
            }

            @Override
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                super.onReceivedError(view, request, error);
                if (request == null || !request.isForMainFrame() || tab.userStopped) {
                    return;
                }
                if (isActiveTab(tab)) {
                    hideFindBar(true);
                }
                String failedUrl = request == null || request.getUrl() == null
                        ? firstNonEmpty(tab.url, getCurrentUrl())
                        : request.getUrl().toString();
                String description = error == null || error.getDescription() == null
                        ? "Unknown loading error"
                        : error.getDescription().toString();
                if (isCanceledWebViewError(description)
                        || !isSameUrl(failedUrl, firstNonEmpty(view == null ? null : view.getUrl(), tab.url))) {
                    return;
                }
                showErrorPage(tab, failedUrl, description);
            }

            @Override
            public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
                super.onReceivedError(view, errorCode, description, failingUrl);
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    return;
                }
                if (tab.userStopped || isCanceledWebViewError(description)) {
                    return;
                }
                if (isActiveTab(tab)) {
                    hideFindBar(true);
                }
                showErrorPage(tab, failingUrl, description);
            }

            @Override
            public void onReceivedHttpError(WebView view, WebResourceRequest request, WebResourceResponse errorResponse) {
                super.onReceivedHttpError(view, request, errorResponse);
                if (request == null || !request.isForMainFrame()) {
                    return;
                }
                int statusCode = errorResponse == null ? 0 : errorResponse.getStatusCode();
                if (statusCode < 400) {
                    return;
                }
                if (isActiveTab(tab)) {
                    hideFindBar(true);
                }
                String failedUrl = request == null || request.getUrl() == null
                        ? firstNonEmpty(tab.url, getCurrentUrl())
                        : request.getUrl().toString();
                String reason = errorResponse == null ? null : errorResponse.getReasonPhrase();
                Tab targetTab = findTabByWebView(view);
                if (targetTab == null) {
                    targetTab = tab;
                }
                deferMainFrameHttpError(
                        view,
                        targetTab,
                        failedUrl,
                        statusCode == 403
                                ? "The site returned HTTP 403. It may require a supported full browser, a completed security check, or different network conditions."
                                : "HTTP " + statusCode + ": " + firstNonEmpty(reason, "The site rejected the request."),
                        statusCode == 403 || isLikelyChallenge(targetTab, failedUrl)
                                ? CHALLENGE_ERROR_DELAY_MS : HTTP_ERROR_DELAY_MS
                );
            }

            @Override
            public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
                if (handler != null) {
                    handler.cancel();
                }
                if (isActiveTab(tab)) {
                    hideFindBar(true);
                }
                String failedUrl = error == null ? firstNonEmpty(tab.url, getCurrentUrl()) : error.getUrl();
                showErrorPage(tab, failedUrl, describeSslError(error));
            }

            @Override
            public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
                tab.rendererGone = true;
                if (view != null && view.getParent() instanceof ViewGroup) {
                    ((ViewGroup) view.getParent()).removeView(view);
                }
                if (webView == view) webView = null;
                tab.webView = null;
                if (isActiveTab(tab)) {
                    showErrorPage(tab, tab.url,
                            uiText("WebView renderer 已退出，请重新打开此标签页。",
                                    "The WebView renderer exited. Reopen this tab."));
                }
                return true;
            }
        });

        view.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onReceivedTitle(WebView view, String title) {
                super.onReceivedTitle(view, title);
                tab.title = firstNonEmpty(title, tab.title, tab.url, DEFAULT_URL);
                tab.titleNavigationId = tab.mainFrameNavigationId;
                if (isSuccessfulNavigationCallback(tab, view, view == null ? null : view.getUrl())) {
                    markNavigationSuccessful(tab, view, view == null ? null : view.getUrl());
                }
                if (isActiveTab(tab)) {
                    updateTitle(tab.title);
                }
                persistSession();
            }

            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                super.onProgressChanged(view, newProgress);
                tab.progress = newProgress;
                tab.loading = newProgress > 0 && newProgress < 100;
                if (isActiveTab(tab)) {
                    if (progressBar != null) {
                        progressBar.setProgress(newProgress);
                    }
                    setLoading(tab.loading);
                }
            }

            @Override
            public boolean onShowFileChooser(
                    WebView webView,
                    ValueCallback<Uri[]> filePathCallback,
                    FileChooserParams fileChooserParams
            ) {
                if (!isActiveTab(tab)) {
                    if (filePathCallback != null) {
                        filePathCallback.onReceiveValue(null);
                    }
                    return true;
                }
                completeFileChooser(null);
                pendingFileChooserCallback = filePathCallback;
                pendingFileChooserTabId = tab.id;

                Intent intent = createFileChooserIntent(fileChooserParams);
                try {
                    startActivityForResult(intent, REQUEST_FILE_CHOOSER);
                } catch (ActivityNotFoundException e) {
                    completeFileChooser(null);
                    Toast.makeText(BrowserScreen.this, "No file picker is available.", Toast.LENGTH_SHORT).show();
                } catch (RuntimeException e) {
                    completeFileChooser(null);
                    Toast.makeText(BrowserScreen.this, "File picker failed to open.", Toast.LENGTH_SHORT).show();
                }
                return true;
            }

            @Override
            public boolean onCreateWindow(
                    WebView view,
                    boolean isDialog,
                    boolean isUserGesture,
                    Message resultMsg
            ) {
                return createForegroundPopupTab(isUserGesture, resultMsg);
            }

            @Override
            public void onCloseWindow(WebView window) {
                closeWindowTab(window);
            }
        });

        view.setDownloadListener((url, userAgent, contentDisposition, mimeType, contentLength) -> {
            handleDownloadRequest(url, userAgent, contentDisposition, mimeType, contentLength);
        });
    }

    private String getUserAgentMode() {
        String mode = getSharedPreferences(UI_PREFS_NAME, MODE_PRIVATE)
                .getString(KEY_WEB_USER_AGENT_MODE, UA_MODE_MOBILE);
        return UA_MODE_DESKTOP.equals(mode) ? UA_MODE_DESKTOP : UA_MODE_MOBILE;
    }

    private void applyUserAgentSettings(WebView view, String mode) {
        if (view == null) return;
        WebSettings settings = view.getSettings();
        if (UA_MODE_DESKTOP.equals(mode)) {
            settings.setUserAgentString(DESKTOP_USER_AGENT);
            settings.setUseWideViewPort(true);
            settings.setLoadWithOverviewMode(true);
        } else {
            settings.setUserAgentString(null);
            settings.setUseWideViewPort(false);
            settings.setLoadWithOverviewMode(false);
        }
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
    }

    void ensureUserAgentApplied(Tab tab, boolean reload) {
        if (tab == null || tab.webView == null) return;
        String mode = getUserAgentMode();
        if (mode.equals(tab.appliedUserAgentMode)) return;
        applyUserAgentSettings(tab.webView, mode);
        tab.appliedUserAgentMode = mode;
        if (reload && !isBlankUrl(firstNonEmpty(tab.url, tab.webView.getUrl(), DEFAULT_URL))) {
            tab.webView.reload();
        }
    }

    private boolean createForegroundPopupTab(boolean isUserGesture, Message resultMsg) {
        if (!isUserGesture) {
            return false;
        }
        if (tabs.size() >= MAX_TABS) {
            Toast.makeText(this, "Tab limit reached.", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (resultMsg == null || !(resultMsg.obj instanceof WebView.WebViewTransport)) {
            return false;
        }

        Tab newTab = createTab(DEFAULT_URL, false, System.currentTimeMillis(), "popup", true);
        if (newTab == null || newTab.webView == null) {
            destroyTabWebView(newTab);
            return false;
        }

        int newIndex = tabs.indexOf(newTab);
        try {
            switchToTab(newIndex);
            WebView.WebViewTransport transport = (WebView.WebViewTransport) resultMsg.obj;
            transport.setWebView(newTab.webView);
            resultMsg.sendToTarget();
            return true;
        } catch (RuntimeException e) {
            closeTab(newTab);
            return false;
        }
    }

    private void closeWindowTab(WebView window) {
        int index = findTabIndexByWebView(window);
        if (index >= 0) {
            closeTabAt(index);
        }
    }

    private int findTabIndexByWebView(WebView window) {
        if (window == null) {
            return -1;
        }
        for (int i = 0; i < tabs.size(); i++) {
            if (tabs.get(i).webView == window) {
                return i;
            }
        }
        return -1;
    }

    int findTabIndexById(int tabId) {
        for (int i = 0; i < tabs.size(); i++) {
            if (tabs.get(i).id == tabId) {
                return i;
            }
        }
        return -1;
    }

    private void closeTab(Tab tab) {
        int index = tabs.indexOf(tab);
        if (index >= 0) {
            closeTabAt(index);
        } else {
            destroyTabWebView(tab);
        }
    }

    private Intent createFileChooserIntent(WebChromeClient.FileChooserParams fileChooserParams) {
        Intent intent = null;
        if (fileChooserParams != null) {
            try {
                intent = fileChooserParams.createIntent();
            } catch (RuntimeException e) {
                intent = null;
            }
        }
        if (intent == null) {
            intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            intent.addCategory(Intent.CATEGORY_OPENABLE);
        }

        applyFileChooserOptions(intent, fileChooserParams);
        return intent;
    }

    private void applyFileChooserOptions(
            Intent intent,
            WebChromeClient.FileChooserParams fileChooserParams
    ) {
        if (intent == null) {
            return;
        }
        if (intent.getAction() == null) {
            intent.setAction(Intent.ACTION_OPEN_DOCUMENT);
        }
        intent.addCategory(Intent.CATEGORY_OPENABLE);

        String[] mimeTypes = getAcceptedMimeTypes(fileChooserParams);
        if (mimeTypes.length == 0) {
            intent.setType("*/*");
        } else if (mimeTypes.length == 1) {
            intent.setType(mimeTypes[0]);
        } else {
            intent.setType("*/*");
            intent.putExtra(Intent.EXTRA_MIME_TYPES, mimeTypes);
        }

        boolean allowMultiple = fileChooserParams != null
                && fileChooserParams.getMode() == WebChromeClient.FileChooserParams.MODE_OPEN_MULTIPLE;
        intent.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, allowMultiple);
    }

    private String[] getAcceptedMimeTypes(WebChromeClient.FileChooserParams fileChooserParams) {
        if (fileChooserParams == null) {
            return new String[0];
        }
        String[] acceptTypes = fileChooserParams.getAcceptTypes();
        if (acceptTypes == null || acceptTypes.length == 0) {
            return new String[0];
        }

        java.util.ArrayList<String> mimeTypes = new java.util.ArrayList<>();
        for (String acceptType : acceptTypes) {
            if (acceptType == null) {
                continue;
            }
            String[] parts = acceptType.split(",");
            for (String part : parts) {
                String value = part == null ? "" : part.trim();
                if (isSupportedMimeType(value) && !mimeTypes.contains(value)) {
                    mimeTypes.add(value);
                }
            }
        }
        return mimeTypes.toArray(new String[0]);
    }

    private boolean isSupportedMimeType(String value) {
        if (value == null || value.isEmpty()) {
            return false;
        }
        int slash = value.indexOf('/');
        return slash > 0 && slash < value.length() - 1;
    }

    private Uri[] parseFileChooserResult(Intent data) {
        if (data == null) {
            return null;
        }
        ClipData clipData = data.getClipData();
        if (clipData != null && clipData.getItemCount() > 0) {
            java.util.ArrayList<Uri> uris = new java.util.ArrayList<>();
            for (int i = 0; i < clipData.getItemCount(); i++) {
                ClipData.Item item = clipData.getItemAt(i);
                Uri uri = item == null ? null : item.getUri();
                if (uri != null) {
                    uris.add(uri);
                }
            }
            if (!uris.isEmpty()) {
                return uris.toArray(new Uri[0]);
            }
        }

        Uri uri = data.getData();
        return uri == null ? null : new Uri[]{uri};
    }

    void completeFileChooser(Uri[] results) {
        ValueCallback<Uri[]> callback = pendingFileChooserCallback;
        pendingFileChooserCallback = null;
        pendingFileChooserTabId = -1;
        if (callback != null) {
            callback.onReceiveValue(results);
        }
    }

    private void loadFromAddressBar() {
        submitAddressOrSearch();
    }

    private void submitAddressOrSearch() {
        if (addressView == null) {
            return;
        }
        try {
            CharSequence text = addressView.getText();
            String addressText = text == null ? "" : text.toString();
            if (workspaceMode && (WORKSPACE_ADDRESS_LABEL.contentEquals(addressText)
                    || WORKSPACE_ADDRESS_LABEL_ZH_CN.contentEquals(addressText))) {
                Toast.makeText(this, uiText("请输入地址或搜索内容。", "Enter an address or search term."),
                        Toast.LENGTH_SHORT).show();
                return;
            }
            AddressInputResult result = normalizeAddressInput(text == null ? null : text.toString());
            if (result.url != null) {
                if (workspaceMode) {
                    requestWorkspaceLeave(() -> {
                        showBrowserMode();
                        loadUrl(result.url, false);
                    });
                } else {
                    loadUrl(result.url, false);
                }
            } else if (result.tooLong) {
                hideFindBar(true);
                Toast.makeText(this, "Address or search is too long.", Toast.LENGTH_SHORT).show();
            } else if (result.unsupported) {
                hideFindBar(true);
                showUnsupportedMessage(null);
            } else {
                Toast.makeText(this, "Enter an address or search term.", Toast.LENGTH_SHORT).show();
            }
        } catch (RuntimeException e) {
            Toast.makeText(this, "Could not open that address or search.", Toast.LENGTH_SHORT).show();
        }
    }

    public void loadUrl(String url, boolean showErrors) {
        Tab tab = getActiveTab();
        if (tab == null || tab.webView == null) {
            return;
        }
        String normalizedUrl = normalizeUrlForLoad(url, showErrors);
        if (normalizedUrl != null) {
            hideErrorPage();
            updateAddress(normalizedUrl);
            tab.restoredInitialLoad = false;
            try {
                tab.webView.loadUrl(normalizedUrl);
            } catch (RuntimeException e) {
                if (showErrors) {
                    Toast.makeText(this, "Could not open that address.", Toast.LENGTH_SHORT).show();
                }
            }
        }
    }

    private String resolveInitialUrl(Intent intent) {
        String url = null;
        if (intent != null) {
            url = firstNonEmpty(
                    intent.getStringExtra(EXTRA_URL),
                    intent.getStringExtra(EXTRA_BROWSER_URL),
                    intent.getStringExtra(Intent.EXTRA_TEXT)
            );
            if (url == null && isExternalWebIntent(intent)) {
                url = intent.getData().toString();
            }
        }
        String normalizedUrl = normalizeUrlForLoad(url, true);
        return normalizedUrl == null ? DEFAULT_URL : normalizedUrl;
    }

    private boolean hasExplicitInitialUrl(Intent intent) {
        if (intent == null) {
            return false;
        }
        return firstNonEmpty(
                intent.getStringExtra(EXTRA_URL),
                intent.getStringExtra(EXTRA_BROWSER_URL),
                intent.getStringExtra(Intent.EXTRA_TEXT)
        ) != null || isExternalWebIntent(intent);
    }

    private boolean isRestoreSessionRequested(Intent intent) {
        return intent != null && intent.getBooleanExtra(EXTRA_RESTORE_SESSION, false);
    }

    private boolean isExternalWebIntent(Intent intent) {
        return externalWebUrl(intent) != null;
    }

    private String externalWebUrl(Intent intent) {
        if (intent == null || !Intent.ACTION_VIEW.equals(intent.getAction()) || intent.getData() == null) {
            return null;
        }
        String url;
        try {
            url = intent.getData().toString();
        } catch (RuntimeException error) {
            return null;
        }
        if (url == null || utf8Length(url) > MAX_EXTERNAL_URL_BYTES || !isValidHttpUrl(url)) {
            return null;
        }
        return url;
    }

    private void rememberExternalIntent(Intent intent) {
        String url = externalWebUrl(intent);
        if (url != null) {
            lastExternalIntentUrl = url;
            lastExternalIntentAt = System.currentTimeMillis();
        }
    }

    private void openExternalWebIntent(Intent intent) {
        String url = externalWebUrl(intent);
        if (url == null) return;
        long now = System.currentTimeMillis();
        if (url.equals(lastExternalIntentUrl) && now - lastExternalIntentAt < 1_500L) {
            return;
        }
        lastExternalIntentUrl = url;
        lastExternalIntentAt = now;
        Runnable open = () -> {
            showBrowserMode();
            Tab tab = createTab(url, true);
            if (tab == null) return;
            switchToTab(tabs.indexOf(tab));
            loadUrl(url, true);
            persistSession();
        };
        if (workspaceMode) requestWorkspaceLeave(open);
        else open.run();
    }

    private boolean restoreSessionIfAvailable() {
        return browserStoreController.restoreSessionIfAvailable();
    }

    void persistSession() {
        browserStoreController.persistSession();
    }

    private BrowserStore.BrowserSession collectSession() {
        return browserStoreController.collectSession();
    }

    boolean isSingleBlankTabState() {
        return browserStoreController.isSingleBlankTabState();
    }

    private boolean isSessionSaveableTab(Tab tab) {
        return browserStoreController.isSessionSaveableTab(tab);
    }

    void clearSessionQuietly() {
        browserStoreController.clearSessionQuietly();
    }

    private boolean shouldBlockNavigation(Tab tab, Uri uri) {
        if (isSupportedUri(uri)) {
            return false;
        }
        if (isActiveTab(tab)) {
            hideFindBar(true);
            showUnsupportedMessage(uri == null ? null : uri.toString());
        }
        return true;
    }

    private boolean isSupportedUri(Uri uri) {
        if (uri == null) {
            return false;
        }
        String scheme = uri.getScheme();
        if ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
            return true;
        }
        return DEFAULT_URL.equalsIgnoreCase(uri.toString());
    }

    String normalizeUrlForLoad(String url, boolean showErrors) {
        String trimmed = url == null ? "" : url.trim();
        if (trimmed.isEmpty()) {
            return DEFAULT_URL;
        }
        if (DEFAULT_URL.equalsIgnoreCase(trimmed)) {
            return DEFAULT_URL;
        }
        if (startsWithHttpScheme(trimmed)) {
            if (isValidHttpUrl(trimmed)) {
                return trimmed;
            }
            if (showErrors) {
                hideFindBar(true);
                showUnsupportedMessage(null);
            }
            return null;
        }

        String scheme = explicitScheme(trimmed);
        if (scheme != null) {
            if (showErrors) {
                hideFindBar(true);
                showUnsupportedMessage(trimmed);
            }
            return null;
        }

        if (!looksLikeWebAddress(trimmed)) {
            if (showErrors) {
                hideFindBar(true);
                Toast.makeText(this, "Search is not supported in this browser shell.", Toast.LENGTH_SHORT).show();
            }
            return null;
        }
        return "https://" + trimmed;
    }

    private AddressInputResult normalizeAddressInput(String input) {
        String cleaned = cleanAddressInput(input);
        if (cleaned.length() > MAX_ADDRESS_INPUT_LENGTH) {
            return AddressInputResult.tooLong();
        }
        if (cleaned.isEmpty()) {
            return AddressInputResult.empty();
        }
        if (DEFAULT_URL.equalsIgnoreCase(cleaned)) {
            return AddressInputResult.url(DEFAULT_URL);
        }
        if (startsWithHttpScheme(cleaned)) {
            if (containsWhitespace(cleaned) || !isValidHttpUrl(cleaned)) {
                return AddressInputResult.unsupported();
            }
            return AddressInputResult.url(cleaned);
        }
        if (explicitScheme(cleaned) != null) {
            return AddressInputResult.unsupported();
        }
        if (looksLikeWebAddress(cleaned)) {
            return AddressInputResult.url("https://" + cleaned);
        }
        return AddressInputResult.url(buildSearchUrl(cleaned));
    }

    private String cleanAddressInput(String input) {
        String value = input == null ? "" : input.trim();
        if (value.isEmpty()) {
            return "";
        }
        StringBuilder builder = new StringBuilder(value.length());
        boolean lastWasWhitespace = false;
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (Character.isWhitespace(c)) {
                if (!lastWasWhitespace && builder.length() > 0) {
                    builder.append(' ');
                    lastWasWhitespace = true;
                }
            } else if (!Character.isISOControl(c)) {
                builder.append(c);
                lastWasWhitespace = false;
            }
        }
        int length = builder.length();
        if (length > 0 && builder.charAt(length - 1) == ' ') {
            builder.deleteCharAt(length - 1);
        }
        return builder.toString();
    }

    private String buildSearchUrl(String query) {
        try {
            return SEARCH_URL_PREFIX + URLEncoder.encode(query, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError("UTF-8 is always available", e);
        }
    }

    boolean startsWithHttpScheme(String value) {
        return value.regionMatches(true, 0, "http://", 0, "http://".length())
                || value.regionMatches(true, 0, "https://", 0, "https://".length());
    }

    private boolean isValidHttpUrl(String value) {
        if (value == null || value.isEmpty() || containsWhitespace(value)) {
            return false;
        }
        try {
            Uri uri = Uri.parse(value);
            String scheme = uri == null ? null : uri.getScheme();
            String host = uri == null ? null : uri.getHost();
            return ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme))
                    && host != null
                    && !host.trim().isEmpty();
        } catch (RuntimeException e) {
            return false;
        }
    }

    private String explicitScheme(String value) {
        int colon = value.indexOf(':');
        if (colon <= 0) {
            return null;
        }
        int slash = value.indexOf('/');
        if (slash >= 0 && slash < colon) {
            return null;
        }

        String prefix = value.substring(0, colon);
        if (!isValidSchemePrefix(prefix)) {
            return null;
        }
        if (value.length() > colon + 2 && value.charAt(colon + 1) == '/' && value.charAt(colon + 2) == '/') {
            return prefix.toLowerCase();
        }
        if (prefix.indexOf('.') >= 0) {
            return null;
        }

        String suffix = value.substring(colon + 1);
        if (isLikelyHostPort(prefix, suffix)) {
            return null;
        }
        return prefix.toLowerCase();
    }

    private boolean isValidSchemePrefix(String value) {
        if (value.isEmpty() || !isAsciiLetter(value.charAt(0))) {
            return false;
        }
        for (int i = 1; i < value.length(); i++) {
            char c = value.charAt(i);
            if (!isAsciiLetter(c) && !Character.isDigit(c) && c != '+' && c != '-' && c != '.') {
                return false;
            }
        }
        return true;
    }

    private boolean looksLikeWebAddress(String value) {
        if (value.indexOf("://") >= 0 || containsWhitespace(value) || value.startsWith("/")) {
            return false;
        }

        String host = value;
        int end = firstIndexOfAny(host, '/', '?', '#');
        if (end >= 0) {
            host = host.substring(0, end);
        }
        if (host.isEmpty()) {
            return false;
        }

        int at = host.lastIndexOf('@');
        if (at >= 0) {
            host = host.substring(at + 1);
        }

        int colon = host.lastIndexOf(':');
        if (colon > 0 && colon < host.length() - 1 && isAllDigits(host.substring(colon + 1))) {
            host = host.substring(0, colon);
        }

        return "localhost".equalsIgnoreCase(host)
                || host.indexOf('.') >= 0
                || isIpv4Address(host);
    }

    private boolean isLikelyHostPort(String host, String port) {
        return !host.isEmpty()
                && isAllDigits(port)
                && ("localhost".equalsIgnoreCase(host) || host.indexOf('.') >= 0 || isIpv4Address(host));
    }

    private boolean isIpv4Address(String value) {
        if (value.indexOf('.') < 0) {
            return false;
        }
        String[] parts = value.split("\\.");
        if (parts.length != 4) {
            return false;
        }
        for (String part : parts) {
            if (part.isEmpty() || !isAllDigits(part)) {
                return false;
            }
            int number;
            try {
                number = Integer.parseInt(part);
            } catch (NumberFormatException e) {
                return false;
            }
            if (number < 0 || number > 255) {
                return false;
            }
        }
        return true;
    }

    private boolean containsWhitespace(String value) {
        for (int i = 0; i < value.length(); i++) {
            if (Character.isWhitespace(value.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    private int firstIndexOfAny(String value, char first, char second, char third) {
        int result = -1;
        for (char c : new char[]{first, second, third}) {
            int index = value.indexOf(c);
            if (index >= 0 && (result < 0 || index < result)) {
                result = index;
            }
        }
        return result;
    }

    private boolean isAsciiLetter(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z');
    }

    private boolean isAllDigits(String value) {
        if (value.isEmpty()) {
            return false;
        }
        for (int i = 0; i < value.length(); i++) {
            if (!Character.isDigit(value.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    void copyCurrentUrl() {
        String url = getActionableCurrentUrl();
        if (url == null) {
            return;
        }
        copyText("Browser URL", url, "Link copied.");
    }

    void shareCurrentUrl() {
        String url = getActionableCurrentUrl();
        if (url == null) {
            return;
        }
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, url);
        try {
            startActivity(Intent.createChooser(intent, "Share link"));
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "No app can share this link.", Toast.LENGTH_SHORT).show();
        }
    }

    void openCurrentUrlExternally() {
        String url = getActionableCurrentUrl();
        if (url == null) {
            return;
        }
        openUrlInSystemBrowser(url);
    }

    private void openUrlInSystemBrowser(String url) {
        Uri uri = parseUri(url);
        if (!isSafeExternalUri(uri)) {
            showUnsupportedExternalMessage(url);
            return;
        }
        Intent probe = new Intent(Intent.ACTION_VIEW, uri);
        List<ResolveInfo> handlers = getPackageManager().queryIntentActivities(
                probe, PackageManager.MATCH_DEFAULT_ONLY);
        ArrayList<Intent> external = new ArrayList<>();
        for (ResolveInfo handler : handlers) {
            String packageName = handler == null || handler.activityInfo == null
                    ? null : handler.activityInfo.packageName;
            if (packageName == null || getPackageName().equals(packageName)) {
                continue;
            }
            Intent candidate = new Intent(Intent.ACTION_VIEW, uri);
            candidate.setPackage(packageName);
            external.add(candidate);
        }
        if (external.isEmpty()) {
            Toast.makeText(this, "No other browser is available for this link.", Toast.LENGTH_LONG).show();
            return;
        }
        Intent target = external.remove(0);
        Intent chooser = Intent.createChooser(target, "Open in system browser");
        if (!external.isEmpty()) {
            chooser.putExtra(Intent.EXTRA_INITIAL_INTENTS, external.toArray(new Intent[0]));
        }
        try {
            startActivity(chooser);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "No other browser can open this link.", Toast.LENGTH_SHORT).show();
        }
    }

    private void handleDownloadRequest(
            String url,
            String userAgent,
            String contentDisposition,
            String mimeType,
            long contentLength
    ) {
        downloadController.handleDownloadRequest(url, userAgent, contentDisposition, mimeType, contentLength);
    }

    void copyCurrentTitle() {
        String text = getCurrentTitleOrUrlText();
        if (text == null) {
            return;
        }
        copyText("Browser title", text, "Title copied.");
    }

    void copyCurrentTitleAndUrl() {
        String text = getCurrentTitleAndUrlText();
        if (text == null) {
            return;
        }
        copyText("Browser title and URL", text, "Title and link copied.");
    }

    void shareCurrentTitleAndUrl() {
        String text = getCurrentTitleAndUrlText();
        if (text == null) {
            return;
        }
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, text);
        String title = getCurrentPageTitle();
        if (title != null) {
            intent.putExtra(Intent.EXTRA_SUBJECT, title);
        }
        try {
            startActivity(Intent.createChooser(intent, "Share page"));
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "No app can share this page.", Toast.LENGTH_SHORT).show();
        }
    }

    void saveCurrentLinkAsMarkdownNote() {
        webClipController.saveCurrentLinkAsMarkdownNote();
    }

    void savePageExcerptAsMarkdownNote() {
        webClipController.savePageExcerptAsMarkdownNote();
    }

    void saveReadableTextClipAsMarkdownNote() {
        webClipController.saveReadableTextClipAsMarkdownNote();
    }

    void saveSelectedTextAsMarkdownNote() {
        webClipController.saveSelectedTextAsMarkdownNote();
    }

    private void showSavePageAsMarkdownConfirmation() {
        webClipController.showSavePageAsMarkdownConfirmation();
    }

    private void cancelHtmlMarkdownTask(boolean showMessage) {
        webClipController.cancelHtmlMarkdownTask(showMessage);
    }

    private void showPrivateClipPocDialog() {
        webClipController.showPrivateClipPocDialog();
    }
    private int utf8Length(String value) {
        return webClipController.utf8Length(value);
    }

    void addCurrentBookmark() {
        browserStoreController.addCurrentBookmark();
    }

    private void recordHistoryIfSuccessful(Tab tab, WebView view, String finishedUrl) {
        browserStoreController.recordHistoryIfSuccessful(tab, view, finishedUrl);
    }

    private void reloadCurrentPage() {
        Tab tab = getActiveTab();
        if (tab == null || tab.webView == null) {
            return;
        }
        String url = getActionableCurrentUrl();
        if (url == null) {
            return;
        }
        hideErrorPage();
        tab.webView.reload();
    }

    private void openBlankPage() {
        Tab tab = getActiveTab();
        if (tab == null || tab.webView == null) {
            return;
        }
        hideErrorPage();
        setLoading(false);
        updateTitle(DEFAULT_URL);
        updateAddress(DEFAULT_URL);
        tab.webView.loadUrl(DEFAULT_URL);
    }

    void showPageInfo() {
        String value = normalizeBlankUrl(getCurrentUrl());
        Uri uri = parseUri(value);
        String scheme = uri == null ? "" : firstNonEmpty(uri.getScheme(), "");
        String host = uri == null ? "" : firstNonEmpty(uri.getHost(), "");
        if (isBlankUrl(value)) {
            scheme = "about";
            host = "";
        }

        showThemed(new AlertDialog.Builder(this)
                .setTitle("Page info")
                .setMessage("URL: " + value + "\nScheme: " + displayValue(scheme) + "\nHost: " + displayValue(host))
                .setPositiveButton("OK", null)
                );
    }

    void copyText(String label, String text, String successMessage) {
        ClipboardManager clipboardManager = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
        if (clipboardManager == null) {
            Toast.makeText(this, "Clipboard is not available.", Toast.LENGTH_SHORT).show();
            return;
        }
        clipboardManager.setPrimaryClip(ClipData.newPlainText(label, text));
        Toast.makeText(this, successMessage, Toast.LENGTH_SHORT).show();
    }

    private void retryFailedUrl() {
        Tab tab = getActiveTab();
        String url = firstNonEmpty(tab == null ? null : tab.errorUrl, getCurrentUrl());
        if (url != null && tab != null && tab.webView != null && !tab.loading) {
            hideErrorPage();
            tab.userStopped = false;
            tab.webView.reload();
        }
    }

    private void openFailedUrlInSystemBrowser() {
        Tab tab = getActiveTab();
        String url = firstNonEmpty(tab == null ? null : tab.errorUrl, getCurrentUrl());
        openUrlInSystemBrowser(url);
    }

    private void backFromFailedPage() {
        Tab tab = getActiveTab();
        hideErrorPage();
        if (tab != null && tab.webView != null && tab.webView.canGoBack()) {
            tab.webView.goBack();
        } else {
            showMarkdownWorkspace();
        }
    }

    private boolean isCanceledWebViewError(String description) {
        String value = description == null ? "" : description.toLowerCase(Locale.ROOT);
        return value.contains("err_aborted") || value.contains("cancelled") || value.contains("canceled");
    }

    private boolean isLikelyChallenge(Tab tab, String url) {
        String probe = (firstNonEmpty(url, "") + "\n" + firstNonEmpty(tab == null ? null : tab.title, ""))
                .toLowerCase(Locale.ROOT);
        return probe.contains("/cdn-cgi/challenge-platform/")
                || probe.contains("challenges.cloudflare.com")
                || probe.contains("just a moment")
                || probe.contains("security check")
                || probe.contains("verify you are human")
                || probe.contains("verification");
    }

    private void deferMainFrameHttpError(
            WebView view, Tab tab, String failedUrl, String description, long delayMs) {
        if (tab == null || view == null) {
            return;
        }
        cancelDeferredError(tab, view);
        tab.mainFrameHttpErrorUrl = firstNonEmpty(failedUrl, tab.url, getCurrentUrl());
        tab.mainFrameHttpErrorDescription = firstNonEmpty(description, "The site rejected the request.");
        final long generation = tab.navigationGeneration;
        final long navigationId = tab.mainFrameNavigationId;
        tab.httpErrorNavigationId = navigationId;
        tab.deferredError = () -> {
            tab.deferredError = null;
            if (tab.webView != view || tab.navigationGeneration != generation
                    || tab.mainFrameNavigationId != navigationId
                    || tab.httpErrorNavigationId != navigationId
                    || tab.successfulNavigationId == navigationId || tab.userStopped) {
                return;
            }
            String current = firstNonEmpty(view.getUrl(), tab.url);
            if (!isSameUrl(current, tab.mainFrameHttpErrorUrl)) {
                return;
            }
            if (view.getProgress() >= 100 && isBenignCommittedTitle(tab, navigationId)) {
                markNavigationSuccessful(tab, view, current);
                return;
            }
            showErrorPage(tab, tab.mainFrameHttpErrorUrl, tab.mainFrameHttpErrorDescription);
        };
        view.postDelayed(tab.deferredError, Math.max(0L, delayMs));
    }

    void cancelDeferredError(Tab tab, WebView view) {
        if (tab == null) return;
        if (view != null && tab.deferredError != null) {
            view.removeCallbacks(tab.deferredError);
        }
        tab.deferredError = null;
        tab.mainFrameHttpErrorUrl = null;
        tab.mainFrameHttpErrorDescription = null;
        tab.httpErrorNavigationId = -1L;
    }

    private boolean isSuccessfulNavigationCallback(Tab tab, WebView view, String url) {
        if (tab == null || view == null || tab.userStopped) return false;
        String current = firstNonEmpty(url, view.getUrl(), tab.url);
        if (!isSameUrl(current, firstNonEmpty(view.getUrl(), tab.url))) return false;
        if (tab.mainFrameHttpErrorUrl == null || tab.httpErrorNavigationId != tab.mainFrameNavigationId) {
            return true;
        }
        return tab.committedNavigationId == tab.mainFrameNavigationId
                && isBenignCommittedTitle(tab, tab.mainFrameNavigationId);
    }

    private boolean isBenignCommittedTitle(Tab tab, long navigationId) {
        if (tab == null || tab.titleNavigationId != navigationId) return false;
        String title = firstNonEmpty(tab.title, "").trim().toLowerCase(Locale.ROOT);
        if (title.isEmpty() || isLikelyChallenge(tab, tab.url)) return false;
        return !title.contains("403") && !title.contains("forbidden")
                && !title.contains("access denied") && !title.contains("error");
    }

    private void markNavigationSuccessful(Tab tab, WebView view, String url) {
        if (tab == null || tab.mainFrameNavigationId <= 0) return;
        tab.successfulNavigationId = tab.mainFrameNavigationId;
        tab.lastCommittedUrl = firstNonEmpty(url, view == null ? null : view.getUrl(), tab.url);
        cancelDeferredError(tab, view);
        if (tab.errorUrl == null) tab.currentPageHadError = false;
    }

    private void showErrorPage(String failedUrl, String description) {
        showErrorPage(getActiveTab(), failedUrl, description);
    }

    private void showErrorPage(Tab tab, String failedUrl, String description) {
        if (tab == null) {
            return;
        }
        tab.currentPageHadError = true;
        tab.loading = false;
        tab.errorUrl = firstNonEmpty(failedUrl, tab.url, getCurrentUrl());
        tab.errorDescription = firstNonEmpty(description, "Unknown loading error");
        tab.url = firstNonEmpty(tab.errorUrl, tab.url, DEFAULT_URL);
        if (isActiveTab(tab)) {
            hideFindBar(true);
            setLoading(false);
            updateAddress(tab.errorUrl);
            renderErrorForActiveTab();
        }
        persistSession();
    }

    private void hideErrorPage() {
        Tab tab = getActiveTab();
        if (tab != null) {
            cancelDeferredError(tab, tab.webView);
            clearErrorState(tab);
        }
        if (errorView != null) {
            errorView.setVisibility(View.GONE);
        }
    }

    private void clearErrorState(Tab tab) {
        if (tab == null) {
            return;
        }
        tab.errorUrl = null;
        tab.errorDescription = null;
        tab.currentPageHadError = false;
        tab.mainFrameHttpErrorUrl = null;
        tab.mainFrameHttpErrorDescription = null;
        tab.httpErrorNavigationId = -1L;
    }

    boolean isMainFrameHttpError(Tab tab, String url) {
        return tab != null && isSameUrl(url, tab.mainFrameHttpErrorUrl);
    }

    private boolean isSameUrl(String first, String second) {
        if (first == null || second == null) {
            return false;
        }
        return first.trim().equals(second.trim());
    }

    private Tab findTabByWebView(WebView view) {
        int index = findTabIndexByWebView(view);
        return index < 0 ? null : tabs.get(index);
    }

    private String describeSslError(SslError error) {
        if (error == null) {
            return "SSL error";
        }
        switch (error.getPrimaryError()) {
            case SslError.SSL_EXPIRED:
                return "SSL certificate expired";
            case SslError.SSL_IDMISMATCH:
                return "SSL certificate host mismatch";
            case SslError.SSL_NOTYETVALID:
                return "SSL certificate is not yet valid";
            case SslError.SSL_UNTRUSTED:
                return "SSL certificate is not trusted";
            case SslError.SSL_DATE_INVALID:
                return "SSL certificate date is invalid";
            case SslError.SSL_INVALID:
                return "SSL certificate is invalid";
            default:
                return "SSL error";
        }
    }

    String getCurrentUrl() {
        Tab tab = getActiveTab();
        String webUrl = tab == null || tab.webView == null ? null : tab.webView.getUrl();
        String addressUrl = addressView == null ? null : addressView.getText().toString();
        String url = firstNonEmpty(webUrl, tab == null ? null : tab.url, addressUrl, lastKnownUrl, DEFAULT_URL);
        return url == null ? DEFAULT_URL : url;
    }

    private String getActionableCurrentUrl() {
        String url = normalizeBlankUrl(getCurrentUrl());
        if (isBlankUrl(url)) {
            Toast.makeText(this, "No page URL is available.", Toast.LENGTH_SHORT).show();
            return null;
        }
        return url;
    }

    private String getCurrentTitleOrUrlText() {
        String url = getActionableCurrentUrl();
        if (url == null) {
            return null;
        }
        String title = getCurrentPageTitle();
        return title == null ? url : title;
    }

    private String getCurrentTitleAndUrlText() {
        String url = getActionableCurrentUrl();
        if (url == null) {
            return null;
        }
        String title = getCurrentPageTitle();
        return title == null ? url : title + "\n" + url;
    }

    String getCurrentPageTitle() {
        Tab tab = getActiveTab();
        String title = tab == null || tab.webView == null ? null : tab.webView.getTitle();
        title = firstNonEmpty(title, tab == null ? null : tab.title,
                titleView == null ? null : titleView.getText().toString());
        if (title == null) {
            return null;
        }
        String value = title.trim();
        if (value.isEmpty() || DEFAULT_URL.equalsIgnoreCase(value)) {
            return null;
        }
        return value;
    }

    boolean isBlankUrl(String url) {
        return url == null || url.trim().isEmpty() || DEFAULT_URL.equalsIgnoreCase(url.trim());
    }

    String normalizeBlankUrl(String url) {
        String value = url == null ? "" : url.trim();
        return value.isEmpty() ? DEFAULT_URL : value;
    }

    boolean isSafeExternalUri(Uri uri) {
        if (uri == null) {
            return false;
        }
        String scheme = uri.getScheme();
        return "http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme);
    }

    Uri parseUri(String url) {
        if (url == null) {
            return null;
        }
        String trimmed = url.trim();
        if (trimmed.isEmpty()) {
            return null;
        }
        return Uri.parse(trimmed);
    }

    void updateTitle(String title) {
        Tab tab = getActiveTab();
        if (titleView == null) {
            if (tab != null) {
                tab.title = title;
            }
            return;
        }
        String value = title == null ? "" : title.trim();
        String resolvedTitle = value.isEmpty() ? DEFAULT_URL : value;
        if (tab != null) {
            tab.title = resolvedTitle;
        }
        titleView.setText(resolvedTitle);
    }

    private void updateAddressFromWebView() {
        Tab tab = getActiveTab();
        if (tab != null && tab.webView != null) {
            updateAddress(tab.webView.getUrl());
        }
    }

    void updateAddress(String url) {
        if (addressView == null || url == null) {
            return;
        }
        lastKnownUrl = url;
        Tab tab = getActiveTab();
        if (tab != null) {
            tab.url = url;
        }
        if (workspaceMode) {
            return;
        }
        addressView.setText(url);
        if (addressView.hasFocus()) {
            addressView.selectAll();
        } else {
            addressView.setSelection(0);
        }
    }

    void updateNavigationState() {
        if (workspaceMode) {
            if (backButton != null) {
                backButton.setEnabled(true);
            }
            if (forwardButton != null) {
                forwardButton.setEnabled(false);
            }
            return;
        }
        Tab tab = getActiveTab();
        WebView activeWebView = tab == null ? null : tab.webView;
        if (backButton != null) {
            backButton.setEnabled(activeWebView != null && activeWebView.canGoBack());
        }
        if (forwardButton != null) {
            forwardButton.setEnabled(activeWebView != null && activeWebView.canGoForward());
        }
    }

    void setLoading(boolean loading) {
        isLoading = loading;
        Tab tab = getActiveTab();
        if (tab != null) {
            tab.loading = loading;
        }
        if (workspaceMode) {
            if (refreshStopButton != null) {
                refreshStopButton.setContentDescription("Refresh vault");
                updateButtonIcon(refreshStopButton, ICON_RELOAD);
            }
            if (progressBar != null) {
                progressBar.setVisibility(View.INVISIBLE);
            }
            return;
        }
        if (refreshStopButton != null) {
            refreshStopButton.setContentDescription(uiText(
                    loading ? "停止加载" : "重新加载", loading ? "Stop" : "Reload"));
            updateButtonIcon(refreshStopButton, loading ? ICON_STOP : ICON_RELOAD);
        }
        if (progressBar != null) {
            progressBar.setVisibility(loading ? View.VISIBLE : View.INVISIBLE);
            if (!loading) {
                progressBar.setProgress(0);
            }
        }
    }

    private void showSettingsCenter() {
        hideKeyboard(addressView);
        settingsController.show();
    }

    private void showBrowserActions() {
        hideKeyboard(addressView);
        browserActionsController.show();
    }

    private void hideKeyboard(View view) {
        if (view == null) {
            return;
        }
        InputMethodManager inputMethodManager =
                (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    LinearLayout createPanelRoot(String titleText, ScrollView scrollView, Runnable closeAction) {
        LinearLayout panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setPadding(dp(UI_PANEL_PADDING_DP), dp(12), dp(UI_PANEL_PADDING_DP), dp(16));
        panel.setTag(TAG_PANEL_ROOT);

        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.HORIZONTAL);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.setPadding(0, 0, 0, dp(8));

        TextView title = new TextView(this);
        title.setText(titleText);
        title.setTextSize(20);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        header.addView(title, new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        Button close = createToolbarIconButton(uiText("关闭", "Close"), ICON_CLOSE);
        close.setContentDescription(uiText("关闭", "Close") + " " + titleText);
        close.setOnClickListener(v -> closeAction.run());
        header.addView(close, new LinearLayout.LayoutParams(
                dp(UI_ICON_TOUCH_SIZE_DP), dp(UI_ICON_TOUCH_SIZE_DP)));
        panel.addView(header, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT));
        int availableHeight = getResources().getDisplayMetrics().heightPixels - dp(160);
        int scrollHeight = Math.max(dp(160), Math.min(dp(560), availableHeight));
        panel.addView(scrollView, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, scrollHeight));
        return panel;
    }

    TextView addBrowserActionRow(
            LinearLayout root, String label, int iconKind, Runnable action) {
        TextView row = new TextView(this);
        row.setText(label);
        row.setTextSize(15);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setTag(TAG_ACTION_ROW);
        row.setClickable(true);
        row.setFocusable(true);
        row.setMinHeight(dp(UI_CONTROL_HEIGHT_DP));
        row.setContentDescription(label);
        BrowserPalette palette = resolvedTheme();
        BrowserIconDrawable icon = new BrowserIconDrawable(iconKind, palette.textPrimary, dp(22));
        row.setCompoundDrawablesWithIntrinsicBounds(icon, null, null, null);
        row.setCompoundDrawablePadding(dp(14));
        row.setOnClickListener(v -> {
            dismissBrowserActions();
            action.run();
        });
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        params.topMargin = dp(4);
        root.addView(row, params);
        return row;
    }

    void syncUserAgentSelection() {
        if (userAgentModeGroup == null) return;
        updatingUserAgentSelection = true;
        userAgentModeGroup.check(UA_MODE_DESKTOP.equals(getUserAgentMode())
                ? desktopUserAgentButton.getId() : mobileUserAgentButton.getId());
        updatingUserAgentSelection = false;
    }

    void requestUserAgentModeChange(String selectedMode) {
        if (selectedMode.equals(getUserAgentMode())) return;
        if (workspaceMode) {
            persistUserAgentMode(selectedMode);
            Toast.makeText(this, isChineseUi()
                    ? "设置已保存，将在打开网页时生效。"
                    : "Saved. The setting will apply when web pages are opened.", Toast.LENGTH_SHORT).show();
            return;
        }
        showThemed(new AlertDialog.Builder(this)
                .setTitle(isChineseUi() ? "更改用户代理？" : "Change user agent?")
                .setMessage("Changing the user agent reloads open web pages and may discard unsaved form input.")
                .setNegativeButton("Cancel", (dialog, which) -> syncUserAgentSelection())
                .setPositiveButton("Apply and reload", (dialog, which) -> {
                    persistUserAgentMode(selectedMode);
                    ensureUserAgentApplied(getActiveTab(), true);
                })
                .setOnCancelListener(dialog -> syncUserAgentSelection())
                );
    }

    private void persistUserAgentMode(String mode) {
        getSharedPreferences(UI_PREFS_NAME, MODE_PRIVATE).edit()
                .putString(KEY_WEB_USER_AGENT_MODE,
                        UA_MODE_DESKTOP.equals(mode) ? UA_MODE_DESKTOP : UA_MODE_MOBILE)
                .apply();
    }

    void refreshDefaultBrowserStatus() {
        if (defaultBrowserStatusView == null || setDefaultBrowserButton == null) return;
        boolean available = true;
        boolean held = false;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            RoleManager roleManager = getSystemService(RoleManager.class);
            available = roleManager != null && roleManager.isRoleAvailable(RoleManager.ROLE_BROWSER);
            held = available && roleManager.isRoleHeld(RoleManager.ROLE_BROWSER);
        } else {
            try {
                ResolveInfo resolved = getPackageManager().resolveActivity(
                        new Intent(Intent.ACTION_VIEW, Uri.parse("http://example.invalid/")),
                        PackageManager.MATCH_DEFAULT_ONLY);
                held = resolved != null && resolved.activityInfo != null
                        && getPackageName().equals(resolved.activityInfo.packageName);
            } catch (RuntimeException ignored) {
                available = false;
            }
        }
        String status = !available ? (isChineseUi() ? "角色不可用" : "Role unavailable")
                : held ? (isChineseUi() ? "默认浏览器" : "Default browser")
                : (isChineseUi() ? "非默认浏览器" : "Not default");
        defaultBrowserStatusView.setText((isChineseUi() ? "状态：" : "Status: ") + status);
        setDefaultBrowserButton.setEnabled(available && !held);
    }

    void requestDefaultBrowserRole() {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                RoleManager roleManager = getSystemService(RoleManager.class);
                if (roleManager == null || !roleManager.isRoleAvailable(RoleManager.ROLE_BROWSER)
                        || roleManager.isRoleHeld(RoleManager.ROLE_BROWSER)) {
                    refreshDefaultBrowserStatus();
                    return;
                }
                startActivityForResult(roleManager.createRequestRoleIntent(RoleManager.ROLE_BROWSER),
                        REQUEST_BROWSER_ROLE);
            } else {
                startActivity(new Intent(Settings.ACTION_MANAGE_DEFAULT_APPS_SETTINGS));
            }
        } catch (RuntimeException error) {
            Toast.makeText(this, isChineseUi()
                    ? "此系统不提供安全的默认浏览器设置入口。"
                    : "A safe default-browser settings path is unavailable on this system.",
                    Toast.LENGTH_LONG).show();
            refreshDefaultBrowserStatus();
        }
    }

    void syncThemeSelection() {
        if (themeModeGroup == null) {
            return;
        }
        updatingThemeSelection = true;
        String mode = getThemeMode();
        if (THEME_LIGHT.equals(mode)) {
            themeModeGroup.check(lightThemeButton.getId());
        } else if (THEME_DARK.equals(mode)) {
            themeModeGroup.check(darkThemeButton.getId());
        } else if (THEME_SYSTEM.equals(mode)) {
            themeModeGroup.check(systemThemeButton.getId());
        } else {
            themeModeGroup.check(appThemeButton.getId());
        }
        updatingThemeSelection = false;
    }

    TextView createSectionTitle(String text, int topMargin) {
        TextView title = new TextView(this);
        title.setText(text);
        title.setTextSize(14);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        title.setTag(TAG_SECTION_TITLE);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        params.topMargin = topMargin;
        title.setLayoutParams(params);
        return title;
    }

    void applySettingsTheme() {
        if (settingsPanelRoot == null) {
            return;
        }
        BrowserPalette palette = resolvedTheme();
        applyPaletteToNativeChrome(settingsPanelRoot, palette);
        applyBrowserDialogTheme(settingsDialog);
    }

    void applyBrowserActionsTheme() {
        if (browserActionsPanelRoot == null) {
            return;
        }
        BrowserPalette palette = resolvedTheme();
        applyPaletteToNativeChrome(browserActionsPanelRoot, palette);
        applyBrowserDialogTheme(browserActionsDialog);
    }

    Button createPanelButton(String text) {
        Button button = createButton(text);
        button.setTag(TAG_SHELL_BUTTON);
        return button;
    }

    Button createPrimaryPanelButton(String text) {
        Button button = createButton(text);
        button.setTag(TAG_PRIMARY_BUTTON);
        return button;
    }

    Button createDangerPanelButton(String text) {
        Button button = createButton(text);
        button.setTag(TAG_DANGER_BUTTON);
        return button;
    }

    Button createCompactPanelButton(String text) {
        Button button = createButton(text);
        button.setTag(TAG_COMPACT_BUTTON);
        return button;
    }

    RadioButton createPanelRadioButton(String label) {
        RadioButton button = new RadioButton(this);
        button.setId(View.generateViewId());
        button.setText(label);
        button.setTextSize(15);
        button.setMinHeight(dp(UI_CONTROL_HEIGHT_DP));
        return button;
    }

    Switch createPanelSwitch() {
        Switch control = new Switch(this);
        control.setTextSize(15);
        control.setAllCaps(false);
        control.setMinHeight(dp(UI_CONTROL_HEIGHT_DP));
        return control;
    }

    void markPanelListRow(View row, boolean selected) {
        if (row != null) {
            row.setTag(selected ? TAG_SELECTED_LIST_ROW : TAG_LIST_ROW);
        }
    }

    void showBrowserDialog(AlertDialog dialog) {
        if (dialog == null) {
            return;
        }
        dialog.show();
        applyBrowserDialogTheme(dialog);
    }

    /** Shows a platform dialog with the browser's current theme applied. */
    void showThemed(AlertDialog.Builder builder) {
        if (builder == null) {
            return;
        }
        showBrowserDialog(builder.create());
    }

    void applyBrowserDialogTheme(AlertDialog dialog) {
        if (dialog == null || !dialog.isShowing() || dialog.getWindow() == null) {
            return;
        }
        BrowserPalette palette = resolvedTheme();
        dialog.getWindow().setBackgroundDrawable(createRoundedBackground(
                palette.surfaceRaised, palette.border, UI_PANEL_RADIUS_DP, 0));
        dialog.getWindow().setDimAmount(palette.dark ? 0.35f : 0.15f);
        applyPaletteToNativeChrome(dialog.getWindow().getDecorView(), palette);
    }

    private Button createButton(String text) {
        Button button = new Button(this);
        button.setText(text);
        button.setAllCaps(false);
        button.setGravity(Gravity.CENTER);
        button.setMinHeight(dp(48));
        return button;
    }

    private LinearLayout.LayoutParams buttonParams(int topMargin) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        params.topMargin = topMargin;
        return params;
    }

    private void closeSettingsAndLoad(String url) {
        dismissSettings();
        loadUrl(url, true);
    }

    void dismissSettings() {
        if (settingsDialog != null) {
            settingsDialog.dismiss();
        }
    }

    void dismissBrowserActions() {
        if (browserActionsDialog != null) {
            browserActionsDialog.dismiss();
        }
    }

    private void openObsidianAndEnsureBrowserNotification() {
        browserNotificationController.openObsidianAndEnsureBrowserNotification();
    }

    private void showBrowserNotificationShortcut() {
        browserNotificationController.showBrowserNotificationShortcut();
    }

    private void showNotificationPermissionDeniedMessage() {
        browserNotificationController.showNotificationPermissionDeniedMessage();
    }

    private void openObsidian() {
        browserNotificationController.openObsidian();
    }

    void confirmClearHistory() {
        showThemed(new AlertDialog.Builder(this)
                .setTitle("Clear history?")
                .setMessage("Recent history will be cleared.")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Clear", (dialog, which) -> clearHistory())
                );
    }

    void showClearRecentHistoryOptions() {
        showThemed(new AlertDialog.Builder(this)
                .setTitle("Clear recent history")
                .setItems(new CharSequence[]{
                        "Last hour",
                        "Last 24 hours",
                        "Last 7 days",
                        "All history"
                }, (dialog, which) -> {
                    if (which == 0) {
                        confirmClearHistoryRange(ONE_HOUR_MS);
                    } else if (which == 1) {
                        confirmClearHistoryRange(ONE_DAY_MS);
                    } else if (which == 2) {
                        confirmClearHistoryRange(7L * ONE_DAY_MS);
                    } else if (which == 3) {
                        confirmClearAllHistoryFromRecentEntry();
                    }
                })
                );
    }

    private void confirmClearHistoryRange(long durationMs) {
        showThemed(new AlertDialog.Builder(this)
                .setTitle("Clear history?")
                .setMessage("Browsing history from this range will be cleared. Bookmarks and saved tabs will not be cleared.")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Clear", (dialog, which) -> clearHistoryRange(durationMs))
                );
    }

    private void confirmClearAllHistoryFromRecentEntry() {
        showThemed(new AlertDialog.Builder(this)
                .setTitle("Clear all history?")
                .setMessage("All browsing history will be cleared. Saved tabs will be cleared and Restore tabs will be turned off. Bookmarks will not be cleared.")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Clear", (dialog, which) -> clearHistory())
                );
    }

    void confirmClearBookmarks() {
        showThemed(new AlertDialog.Builder(this)
                .setTitle("Clear bookmarks?")
                .setMessage("All saved bookmarks will be cleared.")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Clear", (dialog, which) -> clearBookmarks())
                );
    }

    void confirmExportBookmarks() {
        List<BrowserStore.BrowserItem> bookmarks = BrowserStore.getBookmarks(this);
        if (bookmarks == null || bookmarks.isEmpty()) {
            Toast.makeText(this, "No bookmarks to export.", Toast.LENGTH_SHORT).show();
            return;
        }

        showThemed(new AlertDialog.Builder(this)
                .setTitle("Export bookmarks?")
                .setMessage("The export file may contain private links.\n\nOnly bookmarks will be exported. Browsing history will not be exported.")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Export", (dialog, which) -> startBookmarkExportDocument())
                );
    }

    void confirmExportBookmarksHtml() {
        List<BrowserStore.BrowserItem> bookmarks = BrowserStore.getBookmarks(this);
        if (bookmarks == null || bookmarks.isEmpty()) {
            Toast.makeText(this, "No bookmarks to export.", Toast.LENGTH_SHORT).show();
            return;
        }

        showThemed(new AlertDialog.Builder(this)
                .setTitle("Export bookmarks HTML?")
                .setMessage("The export file may contain private links.\n\nOnly bookmarks will be exported. Browsing history will not be exported.\n\nFavicons and icons will not be exported.")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Export", (dialog, which) -> startBookmarkHtmlExportDocument())
                );
    }

    private void startBookmarkExportDocument() {
        Intent intent = new Intent(Intent.ACTION_CREATE_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("application/json");
        intent.putExtra(Intent.EXTRA_TITLE, BOOKMARKS_EXPORT_FILE_NAME);
        try {
            startActivityForResult(intent, REQUEST_EXPORT_BOOKMARKS);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "No document creator is available.", Toast.LENGTH_SHORT).show();
        } catch (RuntimeException e) {
            Toast.makeText(this, "No document creator is available.", Toast.LENGTH_SHORT).show();
        }
    }

    private void startBookmarkHtmlExportDocument() {
        Intent intent = new Intent(Intent.ACTION_CREATE_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("text/html");
        intent.putExtra(Intent.EXTRA_TITLE, BOOKMARKS_HTML_EXPORT_FILE_NAME);
        try {
            startActivityForResult(intent, REQUEST_EXPORT_BOOKMARKS_HTML);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "No document creator is available.", Toast.LENGTH_SHORT).show();
        } catch (RuntimeException e) {
            Toast.makeText(this, "No document creator is available.", Toast.LENGTH_SHORT).show();
        }
    }

    private void exportBookmarksToUri(Uri uri) {
        OutputStream outputStream = null;
        try {
            String json = BrowserStore.buildBookmarksExportJson(this);
            outputStream = getContentResolver().openOutputStream(uri);
            if (outputStream == null) {
                throw new IOException("Output stream is unavailable.");
            }
            outputStream.write(json.getBytes(StandardCharsets.UTF_8));
            outputStream.flush();
            Toast.makeText(this, "Bookmarks exported.", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            Toast.makeText(this, "Could not export bookmarks.", Toast.LENGTH_LONG).show();
        } catch (RuntimeException e) {
            Toast.makeText(this, "Could not export bookmarks.", Toast.LENGTH_LONG).show();
        } finally {
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (IOException ignored) {
                }
            }
        }
    }

    private void exportBookmarksHtmlToUri(Uri uri) {
        OutputStream outputStream = null;
        try {
            String html = BrowserStore.buildBookmarksExportHtml(this);
            outputStream = getContentResolver().openOutputStream(uri);
            if (outputStream == null) {
                throw new IOException("Output stream is unavailable.");
            }
            outputStream.write(html.getBytes(StandardCharsets.UTF_8));
            outputStream.flush();
            Toast.makeText(this, "Bookmarks HTML exported.", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            Toast.makeText(this, "Could not export bookmarks HTML.", Toast.LENGTH_LONG).show();
        } catch (RuntimeException e) {
            Toast.makeText(this, "Could not export bookmarks HTML.", Toast.LENGTH_LONG).show();
        } finally {
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (IOException ignored) {
                }
            }
        }
    }

    void startBookmarkImportDocument() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("application/json");
        try {
            startActivityForResult(intent, REQUEST_IMPORT_BOOKMARKS);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "No file picker is available.", Toast.LENGTH_SHORT).show();
        } catch (RuntimeException e) {
            Toast.makeText(this, "No file picker is available.", Toast.LENGTH_SHORT).show();
        }
    }

    void startBookmarkHtmlImportDocument() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("text/html");
        try {
            startActivityForResult(intent, REQUEST_IMPORT_BOOKMARKS_HTML);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, "No file picker is available.", Toast.LENGTH_SHORT).show();
        } catch (RuntimeException e) {
            Toast.makeText(this, "No file picker is available.", Toast.LENGTH_SHORT).show();
        }
    }

    private void previewBookmarksImport(Uri uri) {
        InputStream inputStream = null;
        try {
            inputStream = getContentResolver().openInputStream(uri);
            if (inputStream == null) {
                throw new IOException("Input stream is unavailable.");
            }
            BrowserStore.ImportResult result = BrowserStore.previewBookmarksImport(this, inputStream);
            if (result.totalValid <= 0) {
                Toast.makeText(this, "No bookmarks to import.", Toast.LENGTH_SHORT).show();
                return;
            }
            confirmBookmarksImport(result);
        } catch (IOException e) {
            Toast.makeText(this, importErrorMessage(e), Toast.LENGTH_LONG).show();
        } catch (RuntimeException e) {
            Toast.makeText(this, "Could not import bookmarks.", Toast.LENGTH_LONG).show();
        } finally {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException ignored) {
                }
            }
        }
    }

    private void previewBookmarksHtmlImport(Uri uri) {
        InputStream inputStream = null;
        try {
            inputStream = getContentResolver().openInputStream(uri);
            if (inputStream == null) {
                throw new IOException("Input stream is unavailable.");
            }
            BrowserStore.ImportResult result = BrowserStore.previewBookmarksHtmlImport(this, inputStream);
            if (result.totalValid <= 0) {
                Toast.makeText(this, "No bookmarks to import.", Toast.LENGTH_SHORT).show();
                return;
            }
            confirmBookmarksImport(result);
        } catch (IOException e) {
            Toast.makeText(this, importErrorMessage(e), Toast.LENGTH_LONG).show();
        } catch (RuntimeException e) {
            Toast.makeText(this, "Could not import bookmarks HTML.", Toast.LENGTH_LONG).show();
        } finally {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException ignored) {
                }
            }
        }
    }

    private void confirmBookmarksImport(BrowserStore.ImportResult result) {
        String message = "Will add " + result.toAdd
                + "\nWill update " + result.toUpdate
                + "\nWill skip " + result.skipped
                + "\n\nOnly bookmarks will be imported."
                + "\nBrowsing history will not be imported."
                + "\nImported URLs will not be opened automatically.";
        showThemed(new AlertDialog.Builder(this)
                .setTitle("Import bookmarks?")
                .setMessage(message)
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Import", (dialog, which) -> applyBookmarksImport(result))
                );
    }

    private void applyBookmarksImport(BrowserStore.ImportResult preview) {
        try {
            BrowserStore.ImportResult result = BrowserStore.applyBookmarksImport(this, preview);
            refreshBrowserLists();
            Toast.makeText(
                    this,
                    "Imported " + result.toAdd
                            + " bookmarks. Updated " + result.toUpdate
                            + ". Skipped " + result.skipped + ".",
                    Toast.LENGTH_LONG
            ).show();
        } catch (IOException e) {
            Toast.makeText(this, importErrorMessage(e), Toast.LENGTH_LONG).show();
        } catch (RuntimeException e) {
            Toast.makeText(this, "Could not import bookmarks.", Toast.LENGTH_LONG).show();
        }
    }

    private String importErrorMessage(IOException e) {
        String message = e == null ? null : e.getMessage();
        if (message == null || message.trim().isEmpty()) {
            return "Could not import bookmarks.";
        }
        return message;
    }

    private void clearHistory() {
        try {
            BrowserStore.clearHistory(this);
            updateRestoreTabsSwitch();
            updateResumeTabsEntry();
            refreshBrowserLists();
            Toast.makeText(this, "History cleared.", Toast.LENGTH_SHORT).show();
        } catch (java.io.IOException e) {
            Toast.makeText(this, "Could not clear history.", Toast.LENGTH_LONG).show();
        } catch (RuntimeException e) {
            Toast.makeText(this, "Could not clear history.", Toast.LENGTH_LONG).show();
        }
    }

    private void clearHistoryRange(long durationMs) {
        long now = System.currentTimeMillis();
        long start = now - durationMs;
        long end = now + 1L;
        try {
            BrowserStore.HistoryClearResult result = BrowserStore.clearHistoryByRange(this, start, end);
            updateResumeTabsEntry();
            refreshBrowserLists();
            Toast.makeText(this, buildHistoryRangeClearedMessage(result.deletedCount), Toast.LENGTH_SHORT).show();
        } catch (java.io.IOException e) {
            Toast.makeText(this, "Could not clear history.", Toast.LENGTH_LONG).show();
        } catch (RuntimeException e) {
            Toast.makeText(this, "Could not clear history.", Toast.LENGTH_LONG).show();
        }
    }

    private String buildHistoryRangeClearedMessage(int deletedCount) {
        if (deletedCount <= 0) {
            return "No history items matched.";
        }
        if (deletedCount == 1) {
            return "Deleted 1 history item.";
        }
        return "Deleted " + deletedCount + " history items.";
    }

    private void clearBookmarks() {
        try {
            BrowserStore.clearBookmarks(this);
            updateResumeTabsEntry();
            refreshBrowserLists();
            Toast.makeText(this, "Bookmarks cleared.", Toast.LENGTH_SHORT).show();
        } catch (java.io.IOException e) {
            Toast.makeText(this, "Could not clear bookmarks.", Toast.LENGTH_LONG).show();
        } catch (RuntimeException e) {
            Toast.makeText(this, "Could not clear bookmarks.", Toast.LENGTH_LONG).show();
        }
    }

    void updateRecordHistorySwitch() {
        if (recordHistorySwitch == null) {
            return;
        }
        setRecordHistorySwitchChecked(BrowserStore.isHistoryRecordingEnabled(this));
    }

    void setRecordHistorySwitchChecked(boolean checked) {
        if (recordHistorySwitch == null) {
            return;
        }
        recordHistorySwitch.setOnCheckedChangeListener(null);
        recordHistorySwitch.setChecked(checked);
        updateRecordHistorySwitchText(checked);
        recordHistorySwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            boolean previous = !isChecked;
            if (!BrowserStore.setHistoryRecordingEnabled(this, isChecked)) {
                Toast.makeText(this, "Could not save history setting.", Toast.LENGTH_LONG).show();
                setRecordHistorySwitchChecked(previous);
                return;
            }
            if (!isChecked) {
                BrowserStore.setRestoreTabsEnabled(this, false);
            }
            updateRecordHistorySwitchText(isChecked);
            updateRestoreTabsSwitch();
            updateResumeTabsEntry();
        });
    }

    void updateRecordHistorySwitchText(boolean enabled) {
        if (recordHistorySwitch != null) {
            recordHistorySwitch.setText(enabled ? uiText("记录历史：开", "Record history: On") : uiText("记录历史：关", "Record history: Off"));
        }
    }

    void updateRestoreTabsSwitch() {
        if (restoreTabsSwitch == null) {
            return;
        }
        boolean enabled = BrowserStore.isRestoreTabsEnabled(this)
                && BrowserStore.isHistoryRecordingEnabled(this);
        setRestoreTabsSwitchChecked(enabled);
    }

    void setRestoreTabsSwitchChecked(boolean checked) {
        if (restoreTabsSwitch == null) {
            return;
        }
        restoreTabsSwitch.setOnCheckedChangeListener(null);
        restoreTabsSwitch.setChecked(checked);
        updateRestoreTabsSwitchText(checked);
        restoreTabsSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            boolean previous = !isChecked;
            if (isChecked && !BrowserStore.isHistoryRecordingEnabled(this)) {
                Toast.makeText(this, "Turn on Record history before restoring tabs.", Toast.LENGTH_SHORT).show();
                setRestoreTabsSwitchChecked(false);
                return;
            }
            if (!BrowserStore.setRestoreTabsEnabled(this, isChecked)) {
                Toast.makeText(this, "Could not save restore setting.", Toast.LENGTH_LONG).show();
                setRestoreTabsSwitchChecked(previous);
                return;
            }
            updateRestoreTabsSwitchText(isChecked);
            updateResumeTabsEntry();
            if (!isChecked) {
                Toast.makeText(this, "Previous tabs cleared.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    void updateRestoreTabsSwitchText(boolean enabled) {
        if (restoreTabsSwitch != null) {
            restoreTabsSwitch.setText(enabled ? uiText("恢复标签页：开", "Restore tabs: On") : uiText("恢复标签页：关", "Restore tabs: Off"));
        }
    }

    void updateResumeTabsEntry() {
        if (resumeTabsButton == null || resumeTabsStatusView == null) {
            return;
        }
        boolean historyEnabled = BrowserStore.isHistoryRecordingEnabled(this);
        boolean restoreEnabled = BrowserStore.isRestoreTabsEnabled(this) && historyEnabled;
        if (!historyEnabled || !restoreEnabled) {
            resumeTabsButton.setVisibility(View.GONE);
            resumeTabsStatusView.setVisibility(View.GONE);
            resumeTabsStatusView.setText("");
            return;
        }

        int tabCount = BrowserStore.getRestorableSessionTabCount(this);
        boolean hasSavedTabs = tabCount > 0;
        resumeTabsButton.setVisibility(hasSavedTabs ? View.VISIBLE : View.GONE);
        resumeTabsStatusView.setVisibility(View.VISIBLE);
        if (hasSavedTabs) {
            resumeTabsStatusView.setText(buildSavedTabsStatus(tabCount));
        } else {
            resumeTabsStatusView.setText("Restore tabs On \u00B7 No saved tabs");
        }
    }

    private String buildSavedTabsStatus(int tabCount) {
        String status = tabCount == 1 ? "1 saved tab" : tabCount + " saved tabs";
        long savedAt = BrowserStore.getSessionSavedAt(this);
        if (savedAt <= 0L) {
            return status;
        }
        String formattedSavedAt = formatSavedAt(savedAt);
        if (formattedSavedAt == null || formattedSavedAt.isEmpty()) {
            return status;
        }
        return status + " \u00B7 Last saved: " + formattedSavedAt;
    }

    private String formatSavedAt(long savedAt) {
        try {
            return new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date(savedAt));
        } catch (RuntimeException e) {
            return "";
        }
    }

    void resumePreviousTabs() {
        if (!BrowserStore.hasRestorableSession(this)) {
            updateResumeTabsEntry();
            Toast.makeText(this, "No saved tabs.", Toast.LENGTH_SHORT).show();
            return;
        }
        if (settingsDialog != null) {
            settingsDialog.dismiss();
        }
        suppressSessionPersist = true;
        try {
            hideFindBar(true);
            for (int i = tabs.size() - 1; i >= 0; i--) {
                destroyTabWebView(tabs.get(i));
            }
            tabs.clear();
            activeTabIndex = -1;
            webView = null;
            if (!restoreSessionIfAvailable()) {
                Tab blankTab = createTab(DEFAULT_URL, false);
                switchToTab(tabs.indexOf(blankTab));
                loadUrl(DEFAULT_URL, false);
                Toast.makeText(this, "No saved tabs.", Toast.LENGTH_SHORT).show();
            }
        } finally {
            suppressSessionPersist = false;
        }
    }

    LinearLayout addListSection(LinearLayout root, String title, int topMargin) {
        TextView titleView = createSectionTitle(title, topMargin);
        root.addView(titleView, titleView.getLayoutParams());

        LinearLayout list = new LinearLayout(this);
        list.setOrientation(LinearLayout.VERTICAL);
        LinearLayout.LayoutParams listParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        listParams.topMargin = dp(8);
        root.addView(list, listParams);
        return list;
    }

    void refreshBrowserLists() {
        if (bookmarksList != null) {
            populateList(bookmarksList, BrowserStore.getBookmarks(this), "No bookmarks yet", true);
        }
        if (historyList != null) {
            populateList(historyList, BrowserStore.getHistory(this), "No history yet", false);
        }
    }

    private void populateList(
            LinearLayout list,
            List<BrowserStore.BrowserItem> items,
            String emptyText,
            boolean bookmarks
    ) {
        list.removeAllViews();
        if (items == null || items.isEmpty()) {
            TextView emptyView = new TextView(this);
            emptyView.setText(uiText(
                    bookmarks ? "暂无书签" : "暂无历史记录",
                    emptyText));
            emptyView.setTextSize(14);
            emptyView.setTag(TAG_EMPTY_STATE);
            emptyView.setGravity(Gravity.CENTER_VERTICAL);
            emptyView.setMinHeight(dp(UI_CONTROL_HEIGHT_DP));
            list.addView(emptyView, new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            ));
            return;
        }

        for (BrowserStore.BrowserItem item : items) {
            if (item == null || item.url == null || item.url.trim().isEmpty()) {
                continue;
            }
            list.addView(createItemView(item, bookmarks), itemParams());
        }
    }

    private LinearLayout createItemView(BrowserStore.BrowserItem item, boolean bookmark) {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.VERTICAL);
        row.setPadding(dp(12), dp(9), dp(12), dp(9));
        row.setMinimumHeight(dp(58));
        row.setClickable(true);
        row.setFocusable(true);
        markPanelListRow(row, false);
        row.setOnClickListener(v -> closeSettingsAndLoad(item.url));
        row.setOnLongClickListener(v -> {
            if (bookmark) {
                showBookmarkItemMenu(item);
            } else {
                showHistoryItemMenu(item);
            }
            return true;
        });

        TextView titleView = new TextView(this);
        titleView.setText(resolveDisplayTitle(item));
        titleView.setTextSize(15);
        titleView.setTypeface(Typeface.DEFAULT_BOLD);
        row.addView(titleView, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));

        TextView urlView = new TextView(this);
        urlView.setText(item.url);
        urlView.setTextSize(12);
        urlView.setTag(TAG_MUTED_TEXT);
        urlView.setSingleLine(true);
        urlView.setEllipsize(TextUtils.TruncateAt.END);
        LinearLayout.LayoutParams urlParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        urlParams.topMargin = dp(2);
        row.addView(urlView, urlParams);
        return row;
    }

    private void showBookmarkItemMenu(BrowserStore.BrowserItem item) {
        showThemed(new AlertDialog.Builder(this)
                .setTitle(resolveDisplayTitle(item))
                .setItems(new CharSequence[]{"Open", "Edit bookmark", "Delete bookmark"}, (dialog, which) -> {
                    if (which == 0) {
                        closeSettingsAndLoad(item.url);
                    } else if (which == 1) {
                        showEditBookmarkDialog(item);
                    } else if (which == 2) {
                        confirmDeleteBookmark(item);
                    }
                })
                );
    }

    private void showHistoryItemMenu(BrowserStore.BrowserItem item) {
        showThemed(new AlertDialog.Builder(this)
                .setTitle(resolveDisplayTitle(item))
                .setItems(new CharSequence[]{"Open", "Delete history item"}, (dialog, which) -> {
                    if (which == 0) {
                        closeSettingsAndLoad(item.url);
                    } else if (which == 1) {
                        confirmDeleteHistoryItem(item);
                    }
                })
                );
    }

    private void confirmDeleteBookmark(BrowserStore.BrowserItem item) {
        showThemed(new AlertDialog.Builder(this)
                .setTitle("Delete bookmark?")
                .setMessage(buildItemSummary(item))
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Delete", (dialog, which) -> deleteBookmark(item))
                );
    }

    private void deleteBookmark(BrowserStore.BrowserItem item) {
        try {
            if (!BrowserStore.deleteBookmarkById(this, item == null ? null : item.id)) {
                Toast.makeText(this, "Could not delete bookmark.", Toast.LENGTH_LONG).show();
                return;
            }
            refreshBrowserLists();
            Toast.makeText(this, "Bookmark deleted.", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            Toast.makeText(this, "Could not delete bookmark.", Toast.LENGTH_LONG).show();
        } catch (RuntimeException e) {
            Toast.makeText(this, "Could not delete bookmark.", Toast.LENGTH_LONG).show();
        }
    }

    private void showEditBookmarkDialog(BrowserStore.BrowserItem item) {
        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        int padding = dp(20);
        content.setPadding(padding, dp(8), padding, 0);

        EditText titleInput = new EditText(this);
        titleInput.setSingleLine(true);
        titleInput.setHint("Title");
        titleInput.setText(resolveDisplayTitle(item));
        titleInput.setSelectAllOnFocus(true);
        content.addView(titleInput, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        ));

        EditText urlInput = new EditText(this);
        urlInput.setSingleLine(true);
        urlInput.setHint("URL");
        urlInput.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_URI);
        urlInput.setText(item == null ? "" : item.url);
        urlInput.setSelectAllOnFocus(true);
        LinearLayout.LayoutParams urlParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        urlParams.topMargin = dp(8);
        content.addView(urlInput, urlParams);

        showThemed(new AlertDialog.Builder(this)
                .setTitle("Edit bookmark")
                .setView(content)
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Save", (dialog, which) -> updateBookmark(
                        item,
                        titleInput.getText().toString(),
                        urlInput.getText().toString()
                ))
                );
    }

    private void updateBookmark(BrowserStore.BrowserItem item, String title, String url) {
        try {
            BrowserStore.BookmarkUpdateResult result = BrowserStore.updateBookmark(
                    this,
                    item == null ? null : item.id,
                    title,
                    url
            );
            if (result.isUpdated()) {
                refreshBrowserLists();
                Toast.makeText(this, "Bookmark updated.", Toast.LENGTH_SHORT).show();
                return;
            }
            if (result.status == BrowserStore.BookmarkUpdateResult.STATUS_INVALID_URL) {
                Toast.makeText(this, "Unsupported bookmark URL.", Toast.LENGTH_LONG).show();
            } else if (result.status == BrowserStore.BookmarkUpdateResult.STATUS_DUPLICATE_URL) {
                Toast.makeText(this, "Bookmark already exists.", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "Could not update bookmark.", Toast.LENGTH_LONG).show();
            }
        } catch (IOException e) {
            Toast.makeText(this, "Could not update bookmark.", Toast.LENGTH_LONG).show();
        } catch (RuntimeException e) {
            Toast.makeText(this, "Could not update bookmark.", Toast.LENGTH_LONG).show();
        }
    }

    private void confirmDeleteHistoryItem(BrowserStore.BrowserItem item) {
        String message = buildItemSummary(item)
                + "\n\nOnly this history item will be deleted. Bookmarks and saved tabs will not be cleared.";
        showThemed(new AlertDialog.Builder(this)
                .setTitle("Delete history item?")
                .setMessage(message)
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Delete", (dialog, which) -> deleteHistoryItem(item))
                );
    }

    private void deleteHistoryItem(BrowserStore.BrowserItem item) {
        try {
            if (!BrowserStore.deleteHistoryById(this, item == null ? null : item.id)) {
                Toast.makeText(this, "Could not delete history item.", Toast.LENGTH_LONG).show();
                return;
            }
            refreshBrowserLists();
            Toast.makeText(this, "History item deleted.", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {
            Toast.makeText(this, "Could not delete history item.", Toast.LENGTH_LONG).show();
        } catch (RuntimeException e) {
            Toast.makeText(this, "Could not delete history item.", Toast.LENGTH_LONG).show();
        }
    }

    private String buildItemSummary(BrowserStore.BrowserItem item) {
        if (item == null) {
            return "";
        }
        String title = resolveDisplayTitle(item);
        String url = firstNonEmpty(item.url);
        if (url == null || url.equals(title)) {
            return title;
        }
        return title + "\n" + url;
    }

    private LinearLayout.LayoutParams itemParams() {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.topMargin = dp(4);
        return params;
    }

    private String resolveDisplayTitle(BrowserStore.BrowserItem item) {
        String title = firstNonEmpty(item.title);
        if (title != null) {
            return title;
        }

        String url = firstNonEmpty(item.url);
        if (url == null) {
            return "";
        }

        try {
            Uri uri = Uri.parse(url);
            String host = firstNonEmpty(uri == null ? null : uri.getHost());
            if (host != null) {
                return host;
            }
        } catch (RuntimeException ignored) {
        }
        return url;
    }


    String getThemeMode() {
        String mode = getSharedPreferences(UI_PREFS_NAME, MODE_PRIVATE)
                .getString(KEY_THEME_MODE, THEME_APP);
        if (THEME_LIGHT.equals(mode) || THEME_DARK.equals(mode) || THEME_SYSTEM.equals(mode)) {
            return mode;
        }
        return THEME_APP;
    }

    String getUiLanguage() {
        String language = getSharedPreferences(UI_PREFS_NAME, MODE_PRIVATE)
                .getString(KEY_UI_LANGUAGE, UI_LANGUAGE_ZH_CN);
        return UI_LANGUAGE_EN.equals(language) ? UI_LANGUAGE_EN : UI_LANGUAGE_ZH_CN;
    }

    boolean isChineseUi() {
        return UI_LANGUAGE_ZH_CN.equals(getUiLanguage());
    }

    String uiText(String zhCn, String en) {
        return isChineseUi() ? zhCn : en;
    }

    boolean shouldUseDarkTheme() {
        return resolvedTheme().dark;
    }

    boolean isSystemDark() {
        int nightMode = getResources().getConfiguration().uiMode
                & Configuration.UI_MODE_NIGHT_MASK;
        return nightMode == Configuration.UI_MODE_NIGHT_YES;
    }

    BrowserPalette resolvedTheme() {
        return BrowserPalette.resolve(this, getThemeMode(), isSystemDark());
    }

    /** Script that reads the Obsidian workspace's effective design tokens. */
    public static String hostThemeProbeScript() {
        return BrowserPalette.HOST_PROBE_JS;
    }

    /** Applies a theme probed from the trusted local Obsidian workspace page. */
    public boolean applyHostTheme(String hostResult) {
        BrowserPalette palette = BrowserPalette.fromHostResult(hostResult);
        if (palette == null) {
            return false;
        }
        BrowserPalette.setLastHostTheme(palette);
        BrowserPalette.remember(this, palette);
        appliedDarkTheme = palette.dark;
        if (THEME_APP.equals(getThemeMode())) {
            applyBrowserTheme();
            refreshOpenDialogs();
        }
        return true;
    }

    public void onHostConfigurationChanged() {
        if (THEME_APP.equals(getThemeMode()) || THEME_SYSTEM.equals(getThemeMode())) {
            appliedDarkTheme = shouldUseDarkTheme();
            applyBrowserTheme();
            refreshOpenDialogs();
        }
    }

    private void refreshOpenDialogs() {
        if (settingsDialog != null && settingsDialog.isShowing()) {
            applySettingsTheme();
        }
        if (browserActionsDialog != null && browserActionsDialog.isShowing()) {
            applyBrowserActionsTheme();
        }
    }

    void applyBrowserTheme() {
        BrowserPalette palette = resolvedTheme();
        applySystemBars(palette, palette.dark);
        if (rootView == null) {
            return;
        }
        rootView.setBackgroundColor(palette.background);
        applyPaletteToNativeChrome(rootView, palette);
        if (toolbarView != null) {
            toolbarView.setBackgroundColor(palette.surface);
        }
        if (toolbarDivider != null) {
            toolbarDivider.setBackgroundColor(palette.border);
        }
        if (browserFrame != null) {
            browserFrame.setBackgroundColor(palette.background);
        }
        if (findBar != null) {
            findBar.setBackground(createRoundedBackground(
                    palette.surfaceRaised,
                    palette.border,
                    UI_COMPACT_RADIUS_DP,
                    0
            ));
        }
        if (errorView != null) {
            errorView.setBackgroundColor(palette.background);
            if (errorView.getChildCount() > 0) {
                errorView.getChildAt(0).setBackground(createRoundedBackground(
                        palette.surfaceRaised, palette.border, UI_PANEL_RADIUS_DP, 1));
            }
        }
        if (titleView != null) {
            titleView.setTextColor(palette.textSecondary);
        }
        if (findCountView != null) {
            findCountView.setTextColor(palette.textSecondary);
        }
        if (errorMessageView != null) {
            errorMessageView.setTextColor(palette.textSecondary);
        }
        if (workspaceBridge != null) {
            workspaceBridge.sendTheme(palette);
        }
    }

    private void applyPaletteToNativeChrome(View view, BrowserPalette palette) {
        if (view instanceof WebView) {
            return;
        }
        Object tag = view.getTag();
        if (TAG_PANEL_ROOT.equals(tag)) {
            view.setBackground(createRoundedBackground(
                    palette.surfaceRaised, palette.border, UI_PANEL_RADIUS_DP, 0));
        } else if (TAG_SELECTED_LIST_ROW.equals(tag)) {
            view.setBackground(createFlatButtonBackground(
                    palette.selected, palette.hover, UI_LIST_RADIUS_DP));
        } else if (TAG_LIST_ROW.equals(tag)) {
            view.setBackground(createFlatButtonBackground(
                    android.graphics.Color.TRANSPARENT, palette.hover, UI_LIST_RADIUS_DP));
        } else if (TAG_EMPTY_STATE.equals(tag)) {
            view.setBackground(null);
        } else if (TAG_ACTION_ROW.equals(tag)) {
            view.setBackground(createFlatButtonBackground(
                    android.graphics.Color.TRANSPARENT, palette.hover, 8));
        }

        if (view instanceof RadioButton) {
            stylePanelRadioButton((RadioButton) view, palette);
        } else if (view instanceof Switch) {
            stylePanelSwitch((Switch) view, palette);
        } else if (view instanceof Button) {
            styleBrowserButton((Button) view, palette);
        } else if (view instanceof EditText) {
            EditText input = (EditText) view;
            boolean focused = input.hasFocus();
            input.setTextColor(palette.textPrimary);
            input.setHintTextColor(palette.textFaint);
            int radius = TAG_BROWSER_INPUT.equals(input.getTag())
                    ? UI_ADDRESS_RADIUS_DP
                    : TAG_COMPACT_INPUT.equals(input.getTag())
                    ? UI_COMPACT_RADIUS_DP
                    : UI_INPUT_RADIUS_DP;
            input.setBackground(createRoundedBackground(
                    palette.inputBackground,
                    focused ? palette.accent : palette.border,
                    radius,
                    focused ? 2 : 0
            ));
            input.setPadding(dp(16), dp(6), dp(16), dp(6));
            if (TAG_COMPACT_INPUT.equals(input.getTag())) {
                input.setMinHeight(dp(UI_COMPACT_CONTROL_HEIGHT_DP));
                input.setMinimumHeight(dp(UI_COMPACT_CONTROL_HEIGHT_DP));
            } else if (TAG_BROWSER_INPUT.equals(input.getTag())) {
                input.setMinHeight(dp(UI_CONTROL_HEIGHT_DP));
                input.setMinimumHeight(dp(UI_CONTROL_HEIGHT_DP));
            } else {
                input.setMinHeight(dp(48));
            }
        } else if (view instanceof TextView) {
            TextView textView = (TextView) view;
            boolean muted = TAG_MUTED_TEXT.equals(textView.getTag())
                    || TAG_SECTION_TITLE.equals(textView.getTag())
                    || TAG_EMPTY_STATE.equals(textView.getTag());
            textView.setTextColor(muted ? palette.textSecondary : palette.textPrimary);
            if (TAG_SECTION_TITLE.equals(textView.getTag())) {
                textView.setTextSize(14);
                textView.setTypeface(Typeface.DEFAULT_BOLD);
            } else if (TAG_EMPTY_STATE.equals(textView.getTag())) {
                textView.setPadding(dp(8), dp(12), dp(8), dp(12));
            } else if (TAG_ACTION_ROW.equals(textView.getTag())) {
                textView.setPadding(dp(12), dp(10), dp(12), dp(10));
                textView.setMinHeight(dp(48));
            }
        } else if (view instanceof ProgressBar && Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            ProgressBar progress = (ProgressBar) view;
            progress.setProgressTintList(ColorStateList.valueOf(palette.accent));
            progress.setProgressBackgroundTintList(ColorStateList.valueOf(palette.border));
            progress.setIndeterminateTintList(ColorStateList.valueOf(palette.accent));
        }
        if (view instanceof TextView) {
            tintBrowserIcons((TextView) view, TAG_TOOLBAR_ICON.equals(tag)
                    ? palette.textSecondary : palette.textPrimary);
        }

        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++) {
                applyPaletteToNativeChrome(group.getChildAt(i), palette);
            }
        }
    }

    private void stylePanelRadioButton(RadioButton button, BrowserPalette palette) {
        button.setTextColor(palette.textPrimary);
        button.setTextSize(15);
        button.setPadding(dp(4), dp(4), dp(4), dp(4));
        button.setMinHeight(dp(UI_CONTROL_HEIGHT_DP));
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            button.setButtonTintList(new ColorStateList(
                    new int[][]{
                            new int[]{-android.R.attr.state_enabled},
                            new int[]{android.R.attr.state_checked},
                            new int[]{}
                    },
                    new int[]{palette.disabled, palette.accent, palette.textFaint}
            ));
        }
        button.setBackground(createFlatButtonBackground(
                android.graphics.Color.TRANSPARENT, palette.hover, UI_LIST_RADIUS_DP));
    }

    private void stylePanelSwitch(Switch control, BrowserPalette palette) {
        control.setTextColor(palette.textPrimary);
        control.setTextSize(15);
        control.setPadding(dp(4), dp(4), dp(4), dp(4));
        control.setMinHeight(dp(UI_CONTROL_HEIGHT_DP));
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            control.setThumbTintList(new ColorStateList(
                    new int[][]{
                            new int[]{-android.R.attr.state_enabled},
                            new int[]{android.R.attr.state_checked},
                            new int[]{}
                    },
                    new int[]{palette.disabled, palette.accentText, palette.textSecondary}
            ));
            control.setTrackTintList(new ColorStateList(
                    new int[][]{
                            new int[]{-android.R.attr.state_enabled},
                            new int[]{android.R.attr.state_checked},
                            new int[]{}
                    },
                    new int[]{palette.border, palette.accent, palette.borderHover}
            ));
        }
        control.setBackground(createFlatButtonBackground(
                android.graphics.Color.TRANSPARENT, palette.hover, UI_LIST_RADIUS_DP));
    }

    private void styleBrowserButton(Button button, BrowserPalette palette) {
        button.setAllCaps(false);
        boolean primary = TAG_PRIMARY_BUTTON.equals(button.getTag());
        boolean danger = TAG_DANGER_BUTTON.equals(button.getTag());
        boolean toolbarIcon = TAG_TOOLBAR_ICON.equals(button.getTag());
        if (!toolbarIcon) {
            button.setTextSize(15);
        }
        button.setTextColor(new ColorStateList(
                new int[][]{
                        new int[]{-android.R.attr.state_enabled},
                        new int[]{}
                },
                new int[]{palette.disabled,
                        primary ? palette.accentText : danger ? palette.danger : palette.textPrimary}
        ));
        if (primary) {
            button.setBackground(createFlatButtonBackground(
                    palette.accent, palette.accentPressed, UI_BUTTON_RADIUS_DP));
        } else if (danger) {
            button.setBackground(createFlatButtonBackground(
                    android.graphics.Color.TRANSPARENT, palette.hover, UI_BUTTON_RADIUS_DP));
        } else if (toolbarIcon) {
            button.setBackground(createFlatButtonBackground(
                    android.graphics.Color.TRANSPARENT, palette.hover, UI_ICON_RADIUS_DP));
        } else if (TAG_COMPACT_BUTTON.equals(button.getTag())) {
            button.setBackground(createFlatButtonBackground(
                    palette.surfaceRaised, palette.hover, UI_COMPACT_RADIUS_DP));
        } else {
            button.setBackground(createFlatButtonBackground(
                    palette.surfaceRaised, palette.hover, UI_BUTTON_RADIUS_DP));
        }
        if (toolbarIcon) {
            button.setPadding(dp(12), dp(12), dp(12), dp(12));
            button.setMinHeight(dp(UI_ICON_TOUCH_SIZE_DP));
            button.setMinimumHeight(dp(UI_ICON_TOUCH_SIZE_DP));
            button.setMinWidth(dp(UI_ICON_TOUCH_SIZE_DP));
            button.setMinimumWidth(dp(UI_ICON_TOUCH_SIZE_DP));
        } else if (TAG_COMPACT_BUTTON.equals(button.getTag())) {
            button.setPadding(dp(14), dp(6), dp(14), dp(6));
            button.setMinHeight(dp(UI_COMPACT_CONTROL_HEIGHT_DP));
            button.setMinimumHeight(dp(UI_COMPACT_CONTROL_HEIGHT_DP));
        } else if (primary || danger || TAG_SHELL_BUTTON.equals(button.getTag())) {
            button.setPadding(dp(16), dp(8), dp(16), dp(8));
            button.setMinHeight(dp(UI_CONTROL_HEIGHT_DP));
            button.setMinimumHeight(dp(UI_CONTROL_HEIGHT_DP));
        } else {
            button.setPadding(dp(16), dp(8), dp(16), dp(8));
            button.setMinHeight(dp(48));
        }
    }

    private void tintBrowserIcons(TextView view, int color) {
        Drawable[] drawables = view.getCompoundDrawables();
        for (Drawable drawable : drawables) {
            if (drawable instanceof BrowserIconDrawable) {
                ((BrowserIconDrawable) drawable).setColor(color);
            }
        }
    }

    private StateListDrawable createFlatButtonBackground(
            int normalColor,
            int pressedColor,
            int radiusDp
    ) {
        StateListDrawable drawable = new StateListDrawable();
        drawable.addState(
                new int[]{android.R.attr.state_pressed},
                createRoundedBackground(pressedColor, 0, radiusDp, 0)
        );
        drawable.addState(
                new int[]{},
                createRoundedBackground(normalColor, 0, radiusDp, 0)
        );
        return drawable;
    }

    private GradientDrawable createRoundedBackground(
            int fillColor,
            int borderColor,
            int radiusDp,
            int strokeDp
    ) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(fillColor);
        drawable.setCornerRadius(dp(radiusDp));
        if (strokeDp > 0) {
            drawable.setStroke(dp(strokeDp), borderColor);
        }
        return drawable;
    }

    private void applyTopWindowInsets(View view) {
        if (view == null || Build.VERSION.SDK_INT < Build.VERSION_CODES.LOLLIPOP) {
            return;
        }
        final int baseLeft = view.getPaddingLeft();
        final int baseTop = view.getPaddingTop();
        final int baseRight = view.getPaddingRight();
        final int baseBottom = view.getPaddingBottom();
        view.setOnApplyWindowInsetsListener((target, insets) -> {
            int safeTop = insets == null ? 0 : insets.getSystemWindowInsetTop();
            int safeBottom = insets == null ? 0 : insets.getSystemWindowInsetBottom();
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P
                    && insets != null
                    && insets.getDisplayCutout() != null) {
                safeTop = Math.max(safeTop, insets.getDisplayCutout().getSafeInsetTop());
                safeBottom = Math.max(safeBottom, insets.getDisplayCutout().getSafeInsetBottom());
            }
            target.setPadding(baseLeft, baseTop + safeTop, baseRight, baseBottom + safeBottom);
            return insets;
        });
        view.post(view::requestApplyInsets);
    }

    private void applySystemBars(BrowserPalette palette, boolean dark) {
        if (palette == null || getWindow() == null) {
            return;
        }
        getWindow().setStatusBarColor(palette.background);
        getWindow().setNavigationBarColor(palette.background);
        View decorView = getWindow().getDecorView();
        if (decorView == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            WindowInsetsController controller = decorView.getWindowInsetsController();
            if (controller != null) {
                int statusAppearance = dark
                        ? 0
                        : WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS;
                controller.setSystemBarsAppearance(
                        statusAppearance,
                        WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
                );
                int navigationAppearance = dark
                        ? 0
                        : WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS;
                controller.setSystemBarsAppearance(
                        navigationAppearance,
                        WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS
                );
            }
            return;
        }

        int visibility = decorView.getSystemUiVisibility();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (dark) {
                visibility &= ~View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR;
            } else {
                visibility |= View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR;
            }
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            if (dark) {
                visibility &= ~View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR;
            } else {
                visibility |= View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR;
            }
        }
        decorView.setSystemUiVisibility(visibility);
    }

    private LinearLayout.LayoutParams fixedButtonParams() {
        return new LinearLayout.LayoutParams(dp(48), ViewGroup.LayoutParams.WRAP_CONTENT);
    }

    int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }

    private void showUnsupportedMessage(String url) {
        String value = url == null ? "this link" : url;
        Toast.makeText(this, "Unsupported link: " + value, Toast.LENGTH_SHORT).show();
    }

    private void showUnsupportedExternalMessage(String url) {
        String value = url == null ? "this link" : url;
        Toast.makeText(this, "Cannot open externally: " + value, Toast.LENGTH_SHORT).show();
    }

    String displayValue(String value) {
        return value == null || value.trim().isEmpty() ? "(none)" : value;
    }

    String firstNonEmpty(String... values) {
        if (values == null) {
            return null;
        }
        for (String value : values) {
            if (value != null && !value.trim().isEmpty()) {
                return value;
            }
        }
        return null;
    }
}
