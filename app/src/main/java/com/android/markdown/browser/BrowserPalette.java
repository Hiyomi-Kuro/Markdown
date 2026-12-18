package com.android.markdown.browser;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;

import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/**
 * Unified design tokens for the native browser chrome.
 *
 * <p>The palette mirrors the tokens the Obsidian workspace actually uses on this
 * device (measured at runtime through {@link #HOST_PROBE_JS}): background
 * layers, text tiers, borders, accent and danger colours. All browser UI is
 * painted from one instance so no controller keeps its own colour literals.
 */
final class BrowserPalette {
    static final String KEY_THEME_SNAPSHOT = "host_theme_snapshot";

    private static volatile BrowserPalette lastHostTheme;
    private static boolean cachePrimed;

    final boolean dark;
    final int background;
    final int surface;
    final int surfaceRaised;
    final int textPrimary;
    final int textSecondary;
    final int textFaint;
    final int border;
    final int borderHover;
    final int borderFocus;
    final int accent;
    final int accentPressed;
    final int accentText;
    final int danger;
    final int inputBackground;
    final int hover;
    final int selected;
    final int disabled;

    BrowserPalette(
            boolean dark,
            int background,
            int surface,
            int surfaceRaised,
            int textPrimary,
            int textSecondary,
            int textFaint,
            int border,
            int borderHover,
            int borderFocus,
            int accent,
            int accentPressed,
            int accentText,
            int danger,
            int inputBackground,
            int hover,
            int selected,
            int disabled
    ) {
        this.dark = dark;
        this.background = background;
        this.surface = surface;
        this.surfaceRaised = surfaceRaised;
        this.textPrimary = textPrimary;
        this.textSecondary = textSecondary;
        this.textFaint = textFaint;
        this.border = border;
        this.borderHover = borderHover;
        this.borderFocus = borderFocus;
        this.accent = accent;
        this.accentPressed = accentPressed;
        this.accentText = accentText;
        this.danger = danger;
        this.inputBackground = inputBackground;
        this.hover = hover;
        this.selected = selected;
        this.disabled = disabled;
    }

    // ---------------------------------------------------------------------
    // Defaults (Obsidian's own light/dark tokens, as measured on the host)
    // ---------------------------------------------------------------------

    static BrowserPalette defaults(boolean dark) {
        if (dark) {
            return new BrowserPalette(
                    true,
                    0xFF000000,
                    0xFF000000,
                    0xFF1E1E1E,
                    0xFFDADADA,
                    0xFFB3B3B3,
                    0xFF666666,
                    0xFF363636,
                    0xFF3F3F3F,
                    0xFF555555,
                    0xFF8A5CF5,
                    0xFFA68AF9,
                    0xFFFFFFFF,
                    0xFFFB464C,
                    0xFF363636,
                    0xFF262626,
                    0xFF1F1A2E,
                    0xFF4A4A4A
            );
        }
        return new BrowserPalette(
                false,
                0xFFFFFFFF,
                0xFFFFFFFF,
                0xFFF6F6F6,
                0xFF222222,
                0xFF5C5C5C,
                0xFFABABAB,
                0xFFE0E0E0,
                0xFFD4D4D4,
                0xFFBDBDBD,
                0xFF9873F7,
                0xFFA68AF9,
                0xFFFFFFFF,
                0xFFE93147,
                0xFFF6F6F6,
                0xFFEDEDED,
                0xFFF1ECFE,
                0xFFC7C7C7
        );
    }

    // ---------------------------------------------------------------------
    // Resolution: explicit mode > host theme > cached snapshot > system
    // ---------------------------------------------------------------------

    static BrowserPalette resolve(Context context, String mode, boolean systemDark) {
        prime(context);
        BrowserPalette host = lastHostTheme;
        if (BrowserScreen.THEME_LIGHT.equals(mode)) {
            return withHostAccent(defaults(false), host);
        }
        if (BrowserScreen.THEME_DARK.equals(mode)) {
            return withHostAccent(defaults(true), host);
        }
        if (BrowserScreen.THEME_SYSTEM.equals(mode)) {
            return withHostAccent(defaults(systemDark), host);
        }
        if (host != null) {
            return host;
        }
        return defaults(systemDark);
    }

    private static BrowserPalette withHostAccent(BrowserPalette base, BrowserPalette host) {
        if (host == null) {
            return base;
        }
        return new BrowserPalette(
                base.dark,
                base.background,
                base.surface,
                base.surfaceRaised,
                base.textPrimary,
                base.textSecondary,
                base.textFaint,
                base.border,
                base.borderHover,
                base.borderFocus,
                host.accent,
                host.accentPressed,
                host.accentText,
                base.danger,
                base.inputBackground,
                base.hover,
                blend(host.accent, 0x1A, base.surfaceRaised),
                base.disabled
        );
    }

    static BrowserPalette lastHostTheme() {
        return lastHostTheme;
    }

    static void setLastHostTheme(BrowserPalette palette) {
        if (palette != null) {
            lastHostTheme = palette;
            cachePrimed = true;
        }
    }

    static void prime(Context context) {
        if (cachePrimed) {
            return;
        }
        cachePrimed = true;
        BrowserPalette cached = loadSnapshot(context);
        if (cached != null) {
            lastHostTheme = cached;
        }
    }

    static BrowserPalette loadSnapshot(Context context) {
        try {
            SharedPreferences preferences = context.getSharedPreferences(
                    BrowserScreen.UI_PREFS_NAME, Context.MODE_PRIVATE);
            String json = preferences.getString(KEY_THEME_SNAPSHOT, null);
            if (json == null || json.length() > 8 * 1024) {
                return null;
            }
            return fromJson(new JSONObject(json));
        } catch (JSONException | RuntimeException ignored) {
            return null;
        }
    }

    static void remember(Context context, BrowserPalette palette) {
        if (context == null || palette == null) {
            return;
        }
        try {
            context.getSharedPreferences(BrowserScreen.UI_PREFS_NAME, Context.MODE_PRIVATE)
                    .edit()
                    .putString(KEY_THEME_SNAPSHOT, palette.toJson().toString())
                    .apply();
        } catch (RuntimeException ignored) {
            // A failed snapshot only costs the first-frame fallback.
        }
    }

    // ---------------------------------------------------------------------
    // Host probe (runs only in the trusted local Obsidian WebView)
    // ---------------------------------------------------------------------

    static final String HOST_PROBE_JS = """
            (function () {
              try {
                var body = document.body;
                if (!body) return '';
                var cs = getComputedStyle(body);
                var probe = document.createElement('div');
                probe.style.position = 'absolute';
                probe.style.visibility = 'hidden';
                body.appendChild(probe);
                function colorOf(name) {
                  if (!cs.getPropertyValue(name)) return null;
                  probe.style.color = '';
                  probe.style.color = 'var(' + name + ')';
                  return getComputedStyle(probe).color || null;
                }
                var out = {
                  dark: body.classList.contains('theme-dark'),
                  background: colorOf('--background-primary'),
                  surface: colorOf('--file-header-background') || colorOf('--background-primary'),
                  surfaceRaised: colorOf('--modal-background') || colorOf('--background-secondary'),
                  inputBackground: colorOf('--background-modifier-form-field'),
                  textPrimary: colorOf('--text-normal'),
                  textSecondary: colorOf('--text-muted'),
                  textFaint: colorOf('--text-faint'),
                  border: colorOf('--background-modifier-border'),
                  borderHover: colorOf('--background-modifier-border-hover'),
                  borderFocus: colorOf('--background-modifier-border-focus'),
                  accent: colorOf('--interactive-accent'),
                  accentPressed: colorOf('--interactive-accent-hover'),
                  accentText: colorOf('--text-on-accent'),
                  danger: colorOf('--text-error'),
                  hover: colorOf('--background-modifier-hover'),
                  selected: colorOf('--background-modifier-active-hover')
                };
                probe.remove();
                return JSON.stringify(out);
              } catch (error) {
                return '';
              }
            })()
            """;

    /** Accepts the raw evaluateJavascript result (a JSON-encoded string) or plain JSON. */
    static BrowserPalette fromHostResult(String result) {
        if (result == null) {
            return null;
        }
        String json = result.trim();
        if (json.isEmpty() || "null".equals(json)) {
            return null;
        }
        try {
            Object decoded = new JSONTokener(json).nextValue();
            if (decoded instanceof String) {
                decoded = new JSONTokener((String) decoded).nextValue();
            }
            if (!(decoded instanceof JSONObject)) {
                return null;
            }
            JSONObject object = (JSONObject) decoded;
            if (!isUsableColor(object.optString("background", null))
                    || !isUsableColor(object.optString("textPrimary", null))) {
                // The workspace page was still loading; keep the previous theme.
                return null;
            }
            return fromJson(object);
        } catch (JSONException | RuntimeException ignored) {
            return null;
        }
    }

    // ---------------------------------------------------------------------
    // JSON
    // ---------------------------------------------------------------------

    static BrowserPalette fromJson(JSONObject json) {
        if (json == null) {
            return null;
        }
        boolean dark = json.optBoolean("dark", false);
        BrowserPalette base = defaults(dark);
        int background = color(json, "background", base.background);
        int surface = color(json, "surface", base.surface);
        int surfaceRaised = color(json, "surfaceRaised", base.surfaceRaised);
        int textPrimary = color(json, "textPrimary", base.textPrimary);
        int textSecondary = color(json, "textSecondary", base.textSecondary);
        int textFaint = color(json, "textFaint", base.textFaint);
        int border = color(json, "border", base.border);
        int accent = color(json, "accent", base.accent);
        int inputBackground = color(json, "inputBackground", base.inputBackground);
        int hoverOverlay = color(json, "hover", 0);
        int hover = hoverOverlay != 0
                ? composite(hoverOverlay, surface)
                : blend(dark ? 0xFFFFFFFF : 0xFF000000, dark ? 0x26 : 0x11, surface);
        int selectedOverlay = color(json, "selected", 0);
        int selected = selectedOverlay != 0
                ? composite(selectedOverlay, surfaceRaised)
                : blend(accent, 0x1A, surfaceRaised);
        return new BrowserPalette(
                dark,
                background,
                surface,
                surfaceRaised,
                textPrimary,
                textSecondary,
                textFaint,
                border,
                color(json, "borderHover", base.borderHover),
                color(json, "borderFocus", base.borderFocus),
                accent,
                color(json, "accentPressed", base.accentPressed),
                color(json, "accentText", base.accentText),
                color(json, "danger", base.danger),
                inputBackground,
                hover,
                selected,
                blend(textFaint, 0x99, surfaceRaised)
        );
    }

    JSONObject toJson() {
        JSONObject json = new JSONObject();
        try {
            json.put("dark", dark);
            json.put("background", hex(background));
            json.put("surface", hex(surface));
            json.put("surfaceRaised", hex(surfaceRaised));
            json.put("inputBackground", hex(inputBackground));
            json.put("textPrimary", hex(textPrimary));
            json.put("textSecondary", hex(textSecondary));
            json.put("textFaint", hex(textFaint));
            json.put("border", hex(border));
            json.put("borderHover", hex(borderHover));
            json.put("borderFocus", hex(borderFocus));
            json.put("accent", hex(accent));
            json.put("accentPressed", hex(accentPressed));
            json.put("accentText", hex(accentText));
            json.put("danger", hex(danger));
        } catch (JSONException ignored) {
        }
        return json;
    }

    /** Theme payload consumed by the local Markdown Workspace page. */
    String toWorkspaceJson() {
        JSONObject json = new JSONObject();
        try {
            json.put("dark", dark);
            json.put("--bg", hex(background));
            json.put("--surface", hex(background));
            json.put("--surface-2", hex(surfaceRaised));
            json.put("--text", hex(textPrimary));
            json.put("--muted", hex(textSecondary));
            json.put("--border", hex(border));
            json.put("--accent", hex(accent));
            json.put("--accent-strong", hex(accentPressed));
            json.put("--danger", hex(danger));
        } catch (JSONException ignored) {
        }
        return json.toString();
    }

    private static boolean isUsableColor(String value) {
        if (value == null) {
            return false;
        }
        String text = value.trim();
        return !text.isEmpty() && !"null".equalsIgnoreCase(text);
    }

    private static int color(JSONObject json, String key, int fallback) {
        String value = json.optString(key, null);
        return parseColor(value, fallback);
    }

    // ---------------------------------------------------------------------
    // Colour helpers
    // ---------------------------------------------------------------------

    static int parseColor(String value, int fallback) {
        if (value == null) {
            return fallback;
        }
        String text = value.trim();
        if (text.isEmpty() || "transparent".equalsIgnoreCase(text)) {
            return fallback;
        }
        try {
            if (text.startsWith("#")) {
                return Color.parseColor(text.length() == 4 ? expandShortHex(text) : text);
            }
            if (text.startsWith("rgb")) {
                int open = text.indexOf('(');
                int close = text.lastIndexOf(')');
                if (open >= 0 && close > open) {
                    String[] parts = text.substring(open + 1, close).split(",");
                    if (parts.length >= 3) {
                        int r = clampChannel(Float.parseFloat(parts[0].trim()));
                        int g = clampChannel(Float.parseFloat(parts[1].trim()));
                        int b = clampChannel(Float.parseFloat(parts[2].trim()));
                        float a = parts.length > 3 ? Float.parseFloat(parts[3].trim()) : 1f;
                        return Color.argb(Math.round(a * 255f), r, g, b);
                    }
                }
            }
        } catch (RuntimeException ignored) {
        }
        return fallback;
    }

    private static String expandShortHex(String text) {
        StringBuilder expanded = new StringBuilder("#");
        for (int i = 1; i < text.length(); i++) {
            expanded.append(text.charAt(i)).append(text.charAt(i));
        }
        return expanded.toString();
    }

    private static int clampChannel(float value) {
        int channel = Math.round(value);
        return Math.max(0, Math.min(255, channel));
    }

    /** Composites {@code foreground} (with its alpha) over an opaque background. */
    static int composite(int foreground, int background) {
        int alpha = Color.alpha(foreground);
        if (alpha == 255) {
            return foreground;
        }
        if (alpha == 0) {
            return background;
        }
        float a = alpha / 255f;
        int r = Math.round(Color.red(foreground) * a + Color.red(background) * (1 - a));
        int g = Math.round(Color.green(foreground) * a + Color.green(background) * (1 - a));
        int b = Math.round(Color.blue(foreground) * a + Color.blue(background) * (1 - a));
        return Color.rgb(r, g, b);
    }

    private static int blend(int color, int alpha, int background) {
        int argb = (color & 0x00FFFFFF) | ((alpha & 0xFF) << 24);
        return composite(argb, background);
    }

    static String hex(int color) {
        return String.format("#%06X", color & 0xFFFFFF);
    }
}
