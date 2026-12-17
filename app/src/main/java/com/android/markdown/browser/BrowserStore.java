package com.android.markdown.browser;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public final class BrowserStore {
    private static final Object LOCK = new Object();
    private static final int SCHEMA_VERSION = 1;
    private static final String BROWSER_DIR = "browser";
    private static final String BOOKMARKS_FILE = "bookmarks.json";
    private static final String HISTORY_FILE = "history.json";
    private static final String SESSION_FILE = "session.json";
    private static final String PREFS_NAME = "browser_preferences";
    private static final String KEY_RECORD_HISTORY_ENABLED = "browser_record_history_enabled";
    private static final String KEY_RESTORE_TABS_ENABLED = "browser_restore_tabs_enabled";
    private static final int MAX_HOME_ITEMS = 20;
    private static final int MAX_HISTORY_ITEMS = 200;
    private static final int MAX_SESSION_TABS = 5;
    private static final int MAX_SESSION_FILE_BYTES = 128 * 1024;
    private static final int MAX_SESSION_TITLE_LENGTH = 512;
    private static final int MAX_SESSION_URL_LENGTH = 4096;
    private static final String BOOKMARKS_EXPORT_TYPE = "com.android.markdown.browser.bookmarks";
    private static final int MAX_IMPORT_BYTES = 1024 * 1024;
    private static final int MAX_IMPORT_ITEMS = 1000;
    private static final int MAX_IMPORT_TITLE_LENGTH = 512;
    private static final int MAX_IMPORT_URL_LENGTH = 4096;
    private static final int MAX_HTML_SCAN_TAGS = 10000;
    private static final int MAX_HTML_A_CANDIDATES = 2000;
    private static final int MAX_HTML_TAG_LENGTH = 8192;
    private static final int MAX_HTML_TITLE_RAW_LENGTH = 4096;
    private static final int MAX_HTML_ATTRIBUTE_RAW_LENGTH = 4096;
    private static final int HTML_META_SCAN_BYTES = 8192;

    private BrowserStore() {
    }

    public static BookmarkResult addOrUpdateBookmark(Context context, String title, String url)
            throws IOException {
        if (context == null) {
            throw new IllegalArgumentException("Context is required.");
        }

        NormalizedUrl normalizedUrl = normalizeUrl(url);
        String resolvedTitle = resolveTitle(title, normalizedUrl);

        synchronized (LOCK) {
            try {
                File file = getBookmarksFile(context);
                JSONObject root = readRoot(file);
                JSONArray items = root.optJSONArray("items");
                if (items == null) {
                    items = new JSONArray();
                    root.put("items", items);
                }
                root.put("schemaVersion", SCHEMA_VERSION);

                long now = System.currentTimeMillis();
                for (int i = 0; i < items.length(); i++) {
                    JSONObject item = items.optJSONObject(i);
                    if (item == null) {
                        continue;
                    }
                    if (normalizedUrl.value.equals(item.optString("normalizedUrl", null))) {
                        item.put("title", resolvedTitle);
                        item.put("url", normalizedUrl.displayUrl);
                        item.put("updatedAt", now);
                        item.put("lastVisitedAt", now);
                        item.put("visitCount", Math.max(1, item.optInt("visitCount", 1) + 1));
                        writeRoot(file, root);
                        return new BookmarkResult(true, normalizedUrl.value);
                    }
                }

                JSONObject item = new JSONObject();
                item.put("id", UUID.randomUUID().toString());
                item.put("title", resolvedTitle);
                item.put("url", normalizedUrl.displayUrl);
                item.put("normalizedUrl", normalizedUrl.value);
                item.put("createdAt", now);
                item.put("updatedAt", now);
                item.put("lastVisitedAt", now);
                item.put("visitCount", 1);
                items.put(item);
                writeRoot(file, root);
                return new BookmarkResult(false, normalizedUrl.value);
            } catch (JSONException e) {
                throw new IOException("Could not update bookmark data.", e);
            }
        }
    }

    public static HistoryResult addOrUpdateHistory(Context context, String title, String url)
            throws IOException {
        if (context == null) {
            throw new IllegalArgumentException("Context is required.");
        }

        NormalizedUrl normalizedUrl = normalizeUrl(url);
        String resolvedTitle = resolveTitle(title, normalizedUrl);

        synchronized (LOCK) {
            try {
                File file = getHistoryFile(context);
                JSONObject root = readRoot(file, "history");
                JSONArray items = root.optJSONArray("items");
                if (items == null) {
                    items = new JSONArray();
                    root.put("items", items);
                }
                root.put("schemaVersion", SCHEMA_VERSION);

                long now = System.currentTimeMillis();
                for (int i = 0; i < items.length(); i++) {
                    JSONObject item = items.optJSONObject(i);
                    if (item == null) {
                        continue;
                    }
                    if (normalizedUrl.value.equals(item.optString("normalizedUrl", null))) {
                        item.put("title", resolvedTitle);
                        item.put("url", normalizedUrl.displayUrl);
                        item.put("lastVisitedAt", now);
                        item.put("visitCount", Math.max(1, item.optInt("visitCount", 0) + 1));
                        root.put("items", trimHistoryItems(items));
                        writeRoot(file, root);
                        return new HistoryResult(true, normalizedUrl.value);
                    }
                }

                JSONObject item = new JSONObject();
                item.put("id", UUID.randomUUID().toString());
                item.put("title", resolvedTitle);
                item.put("url", normalizedUrl.displayUrl);
                item.put("normalizedUrl", normalizedUrl.value);
                item.put("firstVisitedAt", now);
                item.put("lastVisitedAt", now);
                item.put("visitCount", 1);
                items.put(item);
                root.put("items", trimHistoryItems(items));
                writeRoot(file, root);
                return new HistoryResult(false, normalizedUrl.value);
            } catch (JSONException e) {
                throw new IOException("Could not update history data.", e);
            }
        }
    }

    public static void clearBookmarks(Context context) throws IOException {
        if (context == null) {
            throw new IllegalArgumentException("Context is required.");
        }

        synchronized (LOCK) {
            File file = getBookmarksFile(context);
            readRoot(file, "bookmarks");
            writeRoot(file, emptyRoot());
        }
    }

    public static boolean deleteBookmarkById(Context context, String id) throws IOException {
        if (context == null) {
            throw new IllegalArgumentException("Context is required.");
        }
        String targetId = trimToNull(id);
        if (targetId == null) {
            return false;
        }

        synchronized (LOCK) {
            try {
                File file = getBookmarksFile(context);
                JSONObject root = readRoot(file, "bookmarks");
                JSONArray items = root.optJSONArray("items");
                if (items == null) {
                    return false;
                }

                JSONArray updatedItems = new JSONArray();
                boolean deleted = false;
                for (int i = 0; i < items.length(); i++) {
                    JSONObject item = items.optJSONObject(i);
                    if (item == null) {
                        continue;
                    }
                    if (targetId.equals(item.optString("id", ""))) {
                        deleted = true;
                        continue;
                    }
                    updatedItems.put(item);
                }
                if (!deleted) {
                    return false;
                }

                root.put("items", updatedItems);
                root.put("schemaVersion", SCHEMA_VERSION);
                writeRoot(file, root);
                return true;
            } catch (JSONException e) {
                throw new IOException("Could not delete bookmark.", e);
            }
        }
    }

    public static BookmarkUpdateResult updateBookmark(
            Context context,
            String id,
            String title,
            String url
    ) throws IOException {
        if (context == null) {
            throw new IllegalArgumentException("Context is required.");
        }
        String targetId = trimToNull(id);
        if (targetId == null) {
            return BookmarkUpdateResult.notFound();
        }
        String candidateUrl = url == null ? "" : url.trim();
        if (candidateUrl.length() > MAX_IMPORT_URL_LENGTH) {
            return BookmarkUpdateResult.invalidUrl();
        }

        NormalizedUrl normalizedUrl;
        try {
            normalizedUrl = normalizeUrl(candidateUrl);
        } catch (IllegalArgumentException e) {
            return BookmarkUpdateResult.invalidUrl();
        } catch (RuntimeException e) {
            return BookmarkUpdateResult.invalidUrl();
        }
        String resolvedTitle = limitLength(resolveTitle(title, normalizedUrl), MAX_IMPORT_TITLE_LENGTH);

        synchronized (LOCK) {
            try {
                File file = getBookmarksFile(context);
                JSONObject root = readRoot(file, "bookmarks");
                JSONArray items = root.optJSONArray("items");
                if (items == null) {
                    return BookmarkUpdateResult.notFound();
                }

                JSONObject targetItem = null;
                for (int i = 0; i < items.length(); i++) {
                    JSONObject item = items.optJSONObject(i);
                    if (item == null) {
                        continue;
                    }
                    if (targetId.equals(item.optString("id", ""))) {
                        targetItem = item;
                        continue;
                    }
                    if (normalizedUrl.value.equals(getExistingNormalizedUrl(item))) {
                        return BookmarkUpdateResult.duplicateUrl();
                    }
                }
                if (targetItem == null) {
                    return BookmarkUpdateResult.notFound();
                }

                targetItem.put("title", resolvedTitle);
                targetItem.put("url", normalizedUrl.displayUrl);
                targetItem.put("normalizedUrl", normalizedUrl.value);
                targetItem.put("updatedAt", System.currentTimeMillis());
                root.put("schemaVersion", SCHEMA_VERSION);
                writeRoot(file, root);
                return BookmarkUpdateResult.updated();
            } catch (JSONException e) {
                throw new IOException("Could not update bookmark.", e);
            }
        }
    }

    public static void clearHistory(Context context) throws IOException {
        if (context == null) {
            throw new IllegalArgumentException("Context is required.");
        }

        synchronized (LOCK) {
            File file = getHistoryFile(context);
            readRoot(file, "history");
            writeRoot(file, emptyRoot());
            getPreferences(context)
                    .edit()
                    .putBoolean(KEY_RESTORE_TABS_ENABLED, false)
                    .commit();
            deleteFileQuietly(getSessionFile(context));
        }
    }

    public static HistoryClearResult clearHistoryByRange(
            Context context,
            long startInclusive,
            long endExclusive
    ) throws IOException {
        if (context == null) {
            throw new IllegalArgumentException("Context is required.");
        }
        if (startInclusive >= endExclusive) {
            return new HistoryClearResult(0, 0, 0);
        }

        synchronized (LOCK) {
            try {
                File file = getHistoryFile(context);
                JSONObject root = readRoot(file, "history");
                JSONArray items = root.optJSONArray("items");
                if (items == null || items.length() == 0) {
                    return new HistoryClearResult(0, 0, 0);
                }

                JSONArray updatedItems = new JSONArray();
                int beforeCount = 0;
                int deletedCount = 0;
                for (int i = 0; i < items.length(); i++) {
                    JSONObject item = items.optJSONObject(i);
                    if (item == null) {
                        continue;
                    }
                    beforeCount++;
                    long lastVisitedAt = item.optLong("lastVisitedAt", 0L);
                    if (lastVisitedAt >= startInclusive && lastVisitedAt < endExclusive) {
                        deletedCount++;
                        continue;
                    }
                    updatedItems.put(item);
                }

                if (deletedCount == 0) {
                    return new HistoryClearResult(0, beforeCount, beforeCount);
                }

                JSONArray trimmedItems = trimHistoryItems(updatedItems);
                root.put("items", trimmedItems);
                root.put("schemaVersion", SCHEMA_VERSION);
                writeRoot(file, root);
                return new HistoryClearResult(deletedCount, beforeCount, trimmedItems.length());
            } catch (JSONException e) {
                throw new IOException("Could not clear history range.", e);
            }
        }
    }

    public static boolean deleteHistoryById(Context context, String id) throws IOException {
        if (context == null) {
            throw new IllegalArgumentException("Context is required.");
        }
        String targetId = trimToNull(id);
        if (targetId == null) {
            return false;
        }

        synchronized (LOCK) {
            try {
                File file = getHistoryFile(context);
                JSONObject root = readRoot(file, "history");
                JSONArray items = root.optJSONArray("items");
                if (items == null) {
                    return false;
                }

                JSONArray updatedItems = new JSONArray();
                boolean deleted = false;
                for (int i = 0; i < items.length(); i++) {
                    JSONObject item = items.optJSONObject(i);
                    if (item == null) {
                        continue;
                    }
                    if (targetId.equals(item.optString("id", ""))) {
                        deleted = true;
                        continue;
                    }
                    updatedItems.put(item);
                }
                if (!deleted) {
                    return false;
                }

                root.put("items", updatedItems);
                root.put("schemaVersion", SCHEMA_VERSION);
                writeRoot(file, root);
                return true;
            } catch (JSONException e) {
                throw new IOException("Could not delete history item.", e);
            }
        }
    }

    public static boolean isHistoryRecordingEnabled(Context context) {
        if (context == null) {
            return true;
        }
        return getPreferences(context).getBoolean(KEY_RECORD_HISTORY_ENABLED, true);
    }

    public static boolean setHistoryRecordingEnabled(Context context, boolean enabled) {
        if (context == null) {
            return false;
        }
        boolean saved = getPreferences(context)
                .edit()
                .putBoolean(KEY_RECORD_HISTORY_ENABLED, enabled)
                .commit();
        if (saved && !enabled) {
            try {
                clearSession(context);
            } catch (IOException ignored) {
                // Session cleanup is best-effort when disabling history.
            }
        }
        return saved;
    }

    public static boolean isRestoreTabsEnabled(Context context) {
        if (context == null) {
            return false;
        }
        return getPreferences(context).getBoolean(KEY_RESTORE_TABS_ENABLED, false);
    }

    public static boolean setRestoreTabsEnabled(Context context, boolean enabled) {
        if (context == null) {
            return false;
        }
        if (enabled && !isHistoryRecordingEnabled(context)) {
            return false;
        }
        boolean saved = getPreferences(context)
                .edit()
                .putBoolean(KEY_RESTORE_TABS_ENABLED, enabled)
                .commit();
        if (saved && !enabled) {
            try {
                clearSession(context);
            } catch (IOException ignored) {
                // Session cleanup is best-effort when restore is disabled.
            }
        }
        return saved;
    }

    public static void clearSession(Context context) throws IOException {
        if (context == null) {
            throw new IllegalArgumentException("Context is required.");
        }
        synchronized (LOCK) {
            File file = getSessionFile(context);
            if (file.isFile() && !file.delete()) {
                throw new IOException("Could not clear browser session.");
            }
        }
    }

    public static void saveSession(Context context, BrowserSession session) throws IOException {
        if (context == null) {
            throw new IllegalArgumentException("Context is required.");
        }
        if (!isRestoreTabsEnabled(context) || !isHistoryRecordingEnabled(context)) {
            clearSession(context);
            return;
        }

        BrowserSession sanitized = sanitizeSession(session);
        if (sanitized.tabs.isEmpty()) {
            clearSession(context);
            return;
        }

        synchronized (LOCK) {
            try {
                writeRoot(getSessionFile(context), sessionToJson(sanitized));
            } catch (JSONException e) {
                throw new IOException("Could not serialize browser session.", e);
            }
        }
    }

    public static BrowserSession loadSession(Context context) {
        if (context == null || !isRestoreTabsEnabled(context) || !isHistoryRecordingEnabled(context)) {
            return BrowserSession.empty();
        }
        synchronized (LOCK) {
            File file = getSessionFile(context);
            if (!file.isFile()) {
                return BrowserSession.empty();
            }
            if (file.length() > MAX_SESSION_FILE_BYTES) {
                backupCorruptFile(file, "session");
                deleteFileQuietly(file);
                return BrowserSession.empty();
            }
            try {
                JSONObject root = new JSONObject(readText(file));
                if (root.optInt("schemaVersion", -1) != SCHEMA_VERSION) {
                    backupCorruptFile(file, "session");
                    deleteFileQuietly(file);
                    return BrowserSession.empty();
                }
                return sanitizeSession(jsonToSession(root));
            } catch (JSONException e) {
                backupCorruptFile(file, "session");
                deleteFileQuietly(file);
                return BrowserSession.empty();
            } catch (IOException e) {
                return BrowserSession.empty();
            } catch (RuntimeException e) {
                backupCorruptFile(file, "session");
                deleteFileQuietly(file);
                return BrowserSession.empty();
            }
        }
    }

    public static boolean hasRestorableSession(Context context) {
        return getRestorableSessionTabCount(context) > 0;
    }

    public static int getRestorableSessionTabCount(Context context) {
        BrowserSession session = loadSession(context);
        int count = 0;
        for (BrowserSessionTab tab : session.tabs) {
            if (isRestorableSessionTab(tab)) {
                count++;
            }
        }
        return count;
    }

    public static long getSessionSavedAt(Context context) {
        BrowserSession session = loadSession(context);
        return getRestorableSessionTabCount(session) > 0 ? session.savedAt : 0L;
    }

    public static List<BrowserItem> getBookmarks(Context context) {
        if (context == null) {
            return Collections.emptyList();
        }

        synchronized (LOCK) {
            try {
                JSONObject root = readRoot(getBookmarksFile(context), "bookmarks");
                return readItems(root.optJSONArray("items"), true);
            } catch (IOException e) {
                return Collections.emptyList();
            } catch (RuntimeException e) {
                return Collections.emptyList();
            }
        }
    }

    public static List<BrowserItem> getHistory(Context context) {
        if (context == null) {
            return Collections.emptyList();
        }

        synchronized (LOCK) {
            try {
                JSONObject root = readRoot(getHistoryFile(context), "history");
                return readItems(root.optJSONArray("items"), false);
            } catch (IOException e) {
                return Collections.emptyList();
            } catch (RuntimeException e) {
                return Collections.emptyList();
            }
        }
    }

    public static String buildBookmarksExportJson(Context context) throws IOException {
        if (context == null) {
            throw new IllegalArgumentException("Context is required.");
        }

        synchronized (LOCK) {
            try {
                JSONObject source = readRoot(getBookmarksFile(context), "bookmarks");
                JSONArray sourceItems = source.optJSONArray("items");
                JSONArray exportedItems = new JSONArray();
                if (sourceItems != null) {
                    for (int i = 0; i < sourceItems.length(); i++) {
                        JSONObject item = sourceItems.optJSONObject(i);
                        JSONObject exportedItem = buildExportBookmarkItem(item);
                        if (exportedItem != null) {
                            exportedItems.put(exportedItem);
                        }
                    }
                }

                JSONObject root = new JSONObject();
                root.put("type", BOOKMARKS_EXPORT_TYPE);
                root.put("version", SCHEMA_VERSION);
                root.put("exportedAt", System.currentTimeMillis());
                root.put("items", exportedItems);
                return root.toString(2) + "\n";
            } catch (JSONException e) {
                throw new IOException("Could not serialize bookmark export.", e);
            }
        }
    }

    public static String buildBookmarksExportHtml(Context context) throws IOException {
        if (context == null) {
            throw new IllegalArgumentException("Context is required.");
        }

        synchronized (LOCK) {
            try {
                JSONObject source = readRoot(getBookmarksFile(context), "bookmarks");
                JSONArray sourceItems = source.optJSONArray("items");
                StringBuilder builder = new StringBuilder();
                builder.append("<!DOCTYPE NETSCAPE-Bookmark-file-1>\n");
                builder.append("<META HTTP-EQUIV=\"Content-Type\" CONTENT=\"text/html; charset=UTF-8\">\n");
                builder.append("<TITLE>Bookmarks</TITLE>\n");
                builder.append("<H1>Bookmarks</H1>\n");
                builder.append("<DL><p>\n");
                if (sourceItems != null) {
                    for (int i = 0; i < sourceItems.length(); i++) {
                        JSONObject item = sourceItems.optJSONObject(i);
                        HtmlBookmark bookmark = buildExportHtmlBookmark(item);
                        if (bookmark == null) {
                            continue;
                        }
                        builder.append("  <DT><A HREF=\"")
                                .append(escapeHtml(bookmark.url))
                                .append("\">")
                                .append(escapeHtml(bookmark.title))
                                .append("</A>\n");
                    }
                }
                builder.append("</DL><p>\n");
                return builder.toString();
            } catch (JSONException e) {
                throw new IOException("Could not serialize bookmark HTML export.", e);
            }
        }
    }

    public static ImportResult previewBookmarksImport(Context context, InputStream inputStream)
            throws IOException {
        if (context == null) {
            throw new IllegalArgumentException("Context is required.");
        }
        if (inputStream == null) {
            throw new IOException("Could not read bookmark import file.");
        }

        ImportParseResult parseResult = parseBookmarksImport(inputStream);
        return buildImportPreview(context, parseResult);
    }

    public static ImportResult previewBookmarksHtmlImport(Context context, InputStream inputStream)
            throws IOException {
        if (context == null) {
            throw new IllegalArgumentException("Context is required.");
        }
        if (inputStream == null) {
            throw new IOException("Could not read bookmark HTML import file.");
        }

        ImportParseResult parseResult = parseBookmarksHtmlImport(inputStream);
        return buildImportPreview(context, parseResult);
    }

    private static ImportResult buildImportPreview(Context context, ImportParseResult parseResult)
            throws IOException {
        synchronized (LOCK) {
            Set<String> existing = readExistingBookmarkUrls(context);
            int toAdd = 0;
            int toUpdate = 0;
            for (ImportBookmark item : parseResult.items) {
                if (existing.contains(item.normalizedUrl)) {
                    toUpdate++;
                } else {
                    toAdd++;
                }
            }
            return new ImportResult(
                    toAdd,
                    toUpdate,
                    parseResult.skipped,
                    parseResult.items.size(),
                    parseResult.totalRead,
                    parseResult.items
            );
        }
    }

    public static ImportResult applyBookmarksImport(Context context, ImportResult preview)
            throws IOException {
        if (context == null) {
            throw new IllegalArgumentException("Context is required.");
        }
        if (preview == null || preview.items == null || preview.items.isEmpty()) {
            throw new IOException("No bookmarks to import.");
        }

        synchronized (LOCK) {
            try {
                File file = getBookmarksFile(context);
                JSONObject root = readRoot(file, "bookmarks");
                JSONArray items = root.optJSONArray("items");
                if (items == null) {
                    items = new JSONArray();
                    root.put("items", items);
                }
                root.put("schemaVersion", SCHEMA_VERSION);

                Map<String, JSONObject> existing = readExistingBookmarkMap(items);
                long now = System.currentTimeMillis();
                int added = 0;
                int updated = 0;
                for (ImportBookmark importItem : preview.items) {
                    JSONObject item = existing.get(importItem.normalizedUrl);
                    if (item == null) {
                        item = new JSONObject();
                        item.put("id", UUID.randomUUID().toString());
                        item.put("title", importItem.title);
                        item.put("url", importItem.url);
                        item.put("normalizedUrl", importItem.normalizedUrl);
                        item.put("createdAt", now);
                        item.put("updatedAt", now);
                        item.put("lastVisitedAt", 0);
                        item.put("visitCount", 0);
                        items.put(item);
                        existing.put(importItem.normalizedUrl, item);
                        added++;
                    } else {
                        item.put("title", importItem.title);
                        item.put("url", importItem.url);
                        item.put("normalizedUrl", importItem.normalizedUrl);
                        item.put("updatedAt", now);
                        updated++;
                    }
                }

                writeRoot(file, root);
                return new ImportResult(
                        added,
                        updated,
                        preview.skipped,
                        preview.totalValid,
                        preview.totalRead,
                        preview.items
                );
            } catch (JSONException e) {
                throw new IOException("Could not import bookmarks.", e);
            }
        }
    }

    public static File getBookmarksFile(Context context) {
        return getBrowserFile(context, BOOKMARKS_FILE);
    }

    public static File getHistoryFile(Context context) {
        return getBrowserFile(context, HISTORY_FILE);
    }

    public static File getSessionFile(Context context) {
        return getBrowserFile(context, SESSION_FILE);
    }

    static String normalizeHistoryUrl(String url) {
        return normalizeUrl(url).value;
    }

    private static File getBrowserFile(Context context, String fileName) {
        File baseDir = context.getNoBackupFilesDir();
        if (baseDir == null) {
            baseDir = context.getFilesDir();
        }
        if (baseDir == null && context.getApplicationInfo() != null) {
            baseDir = new File(context.getApplicationInfo().dataDir, "files");
        }
        if (baseDir == null) {
            throw new IllegalStateException("App private files directory is unavailable.");
        }
        return new File(new File(baseDir, BROWSER_DIR), fileName);
    }

    private static SharedPreferences getPreferences(Context context) {
        Context appContext = context.getApplicationContext();
        return (appContext == null ? context : appContext)
                .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    private static BrowserSession sanitizeSession(BrowserSession session) {
        if (session == null || session.tabs == null || session.tabs.isEmpty()) {
            return BrowserSession.empty();
        }
        ArrayList<BrowserSessionTab> sanitizedTabs = new ArrayList<>();
        boolean hasBlankTab = false;
        int count = Math.min(MAX_SESSION_TABS, session.tabs.size());
        for (int i = 0; i < count; i++) {
            BrowserSessionTab tab = session.tabs.get(i);
            if (tab == null) {
                continue;
            }
            String url = sanitizeSessionUrl(tab.url);
            if (url == null) {
                continue;
            }
            if ("about:blank".equalsIgnoreCase(url)) {
                if (hasBlankTab) {
                    continue;
                }
                hasBlankTab = true;
                url = "about:blank";
            }
            sanitizedTabs.add(new BrowserSessionTab(
                    url,
                    limitLength(tab.title, MAX_SESSION_TITLE_LENGTH),
                    tab.createdAt,
                    tab.lastActiveAt,
                    firstNonEmpty(tab.source, "normal"),
                    tab.isPopup
            ));
        }
        if (sanitizedTabs.isEmpty()) {
            return BrowserSession.empty();
        }
        int activeIndex = session.activeTabIndex;
        if (activeIndex < 0 || activeIndex >= sanitizedTabs.size()) {
            activeIndex = 0;
        }
        return new BrowserSession(System.currentTimeMillis(), activeIndex, sanitizedTabs);
    }

    private static String sanitizeSessionUrl(String url) {
        String value = url == null ? "" : url.trim();
        if (value.isEmpty() || value.length() > MAX_SESSION_URL_LENGTH) {
            return null;
        }
        if ("about:blank".equalsIgnoreCase(value)) {
            return "about:blank";
        }
        try {
            URI uri = new URI(value);
            String scheme = uri.getScheme();
            if ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
                return value;
            }
        } catch (URISyntaxException ignored) {
        }
        return null;
    }

    private static int getRestorableSessionTabCount(BrowserSession session) {
        int count = 0;
        if (session == null || session.tabs == null) {
            return 0;
        }
        for (BrowserSessionTab tab : session.tabs) {
            if (isRestorableSessionTab(tab)) {
                count++;
            }
        }
        return count;
    }

    private static boolean isRestorableSessionTab(BrowserSessionTab tab) {
        if (tab == null) {
            return false;
        }
        String url = sanitizeSessionUrl(tab.url);
        return url != null && !"about:blank".equalsIgnoreCase(url);
    }

    private static JSONObject sessionToJson(BrowserSession session) throws JSONException {
        JSONObject root = new JSONObject();
        root.put("schemaVersion", SCHEMA_VERSION);
        root.put("savedAt", session.savedAt);
        root.put("activeTabIndex", session.activeTabIndex);
        JSONArray tabsArray = new JSONArray();
        for (BrowserSessionTab tab : session.tabs) {
            JSONObject item = new JSONObject();
            item.put("url", tab.url);
            item.put("title", firstNonEmpty(tab.title, tab.url));
            item.put("createdAt", tab.createdAt);
            item.put("lastActiveAt", tab.lastActiveAt);
            item.put("source", firstNonEmpty(tab.source, "normal"));
            item.put("isPopup", tab.isPopup);
            tabsArray.put(item);
        }
        root.put("tabs", tabsArray);
        return root;
    }

    private static BrowserSession jsonToSession(JSONObject root) {
        if (root == null) {
            return BrowserSession.empty();
        }
        JSONArray tabsArray = root.optJSONArray("tabs");
        if (tabsArray == null || tabsArray.length() <= 0) {
            return BrowserSession.empty();
        }
        ArrayList<BrowserSessionTab> tabs = new ArrayList<>();
        int count = Math.min(MAX_SESSION_TABS, tabsArray.length());
        for (int i = 0; i < count; i++) {
            JSONObject item = tabsArray.optJSONObject(i);
            if (item == null) {
                continue;
            }
            tabs.add(new BrowserSessionTab(
                    item.optString("url", null),
                    item.optString("title", null),
                    item.optLong("createdAt", 0L),
                    item.optLong("lastActiveAt", 0L),
                    item.optString("source", "normal"),
                    item.optBoolean("isPopup", false)
            ));
        }
        return new BrowserSession(
                root.optLong("savedAt", 0L),
                root.optInt("activeTabIndex", 0),
                tabs
        );
    }

    private static String limitLength(String value, int maxLength) {
        String resolved = value == null ? "" : value.trim();
        if (resolved.length() <= maxLength) {
            return resolved;
        }
        return resolved.substring(0, maxLength);
    }

    static String normalizeBookmarkUrl(String url) {
        return normalizeUrl(url).value;
    }

    private static ImportParseResult parseBookmarksImport(InputStream inputStream) throws IOException {
        String text = readLimitedImportText(inputStream);
        JSONObject root;
        try {
            root = new JSONObject(text);
        } catch (JSONException e) {
            throw new IOException("Could not read bookmark import file.", e);
        }

        if (!BOOKMARKS_EXPORT_TYPE.equals(root.optString("type", ""))) {
            throw new IOException("Unsupported bookmark import file.");
        }
        if (root.optInt("version", -1) != SCHEMA_VERSION) {
            throw new IOException("Unsupported bookmark import version.");
        }

        JSONArray items = root.optJSONArray("items");
        if (items == null) {
            throw new IOException("Bookmark import items are invalid.");
        }
        if (items.length() > MAX_IMPORT_ITEMS) {
            throw new IOException("Bookmark import has too many items.");
        }

        ArrayList<ImportBookmark> result = new ArrayList<>();
        HashSet<String> seen = new HashSet<>();
        int skipped = 0;
        for (int i = 0; i < items.length(); i++) {
            JSONObject item = items.optJSONObject(i);
            if (item == null) {
                skipped++;
                continue;
            }

            ImportBookmark bookmark = parseImportBookmark(item);
            if (bookmark == null || !seen.add(bookmark.normalizedUrl)) {
                skipped++;
                continue;
            }
            result.add(bookmark);
        }
        return new ImportParseResult(result, skipped, items.length());
    }

    private static ImportParseResult parseBookmarksHtmlImport(InputStream inputStream) throws IOException {
        String text = readLimitedHtmlImportText(inputStream);
        ArrayList<ImportBookmark> result = new ArrayList<>();
        HashSet<String> seen = new HashSet<>();
        int skipped = 0;
        int scannedTags = 0;
        int aCandidates = 0;
        int index = 0;

        while (index < text.length()) {
            int tagStart = text.indexOf('<', index);
            if (tagStart < 0) {
                break;
            }

            if (startsWithIgnoreCase(text, tagStart, "<!--")) {
                int commentEnd = text.indexOf("-->", tagStart + 4);
                index = commentEnd < 0 ? text.length() : commentEnd + 3;
                continue;
            }

            int tagEnd = findTagEnd(text, tagStart);
            if (tagEnd < 0) {
                skipped++;
                index = tagStart + 1;
                continue;
            }

            scannedTags++;
            if (scannedTags > MAX_HTML_SCAN_TAGS) {
                throw new IOException("Bookmark HTML import has too many tags.");
            }

            String tag = text.substring(tagStart + 1, tagEnd);
            String tagName = readTagName(tag);
            if (tagName == null) {
                index = tagEnd + 1;
                continue;
            }

            if ("script".equals(tagName) || "style".equals(tagName)) {
                int closeStart = indexOfClosingTag(text, tagEnd + 1, tagName);
                if (closeStart < 0) {
                    index = tagEnd + 1;
                    continue;
                }
                int closeEnd = findTagEnd(text, closeStart);
                index = closeEnd < 0 ? closeStart + 1 : closeEnd + 1;
                continue;
            }

            if (!"a".equals(tagName)) {
                index = tagEnd + 1;
                continue;
            }

            aCandidates++;
            if (aCandidates > MAX_HTML_A_CANDIDATES) {
                throw new IOException("Bookmark HTML import has too many links.");
            }

            String href = readHrefAttribute(tag);
            int closeStart = indexOfClosingTag(text, tagEnd + 1, "a");
            if (closeStart < 0) {
                skipped++;
                index = tagEnd + 1;
                continue;
            }

            ImportBookmark bookmark = buildHtmlImportBookmark(href, text, tagEnd + 1, closeStart);
            if (bookmark == null || !seen.add(bookmark.normalizedUrl)) {
                skipped++;
            } else {
                result.add(bookmark);
                if (result.size() > MAX_IMPORT_ITEMS) {
                    throw new IOException("Bookmark HTML import has too many items.");
                }
            }
            index = closeStart + 1;
        }

        return new ImportParseResult(result, skipped, aCandidates);
    }

    private static ImportBookmark buildHtmlImportBookmark(
            String rawHref,
            String text,
            int titleStart,
            int titleEnd
    ) {
        if (rawHref == null) {
            return null;
        }
        if (rawHref.length() > MAX_IMPORT_URL_LENGTH || rawHref.length() > MAX_HTML_ATTRIBUTE_RAW_LENGTH) {
            return null;
        }

        String href = decodeHtmlEntities(rawHref).trim();
        if (href.isEmpty() || href.length() > MAX_IMPORT_URL_LENGTH) {
            return null;
        }

        NormalizedUrl normalizedUrl;
        try {
            normalizedUrl = normalizeUrl(href);
        } catch (IllegalArgumentException e) {
            return null;
        } catch (RuntimeException e) {
            return null;
        }

        int safeTitleEnd = Math.min(titleEnd, titleStart + MAX_HTML_TITLE_RAW_LENGTH);
        String titleText = stripHtmlTags(text.substring(titleStart, safeTitleEnd));
        String title = decodeHtmlEntities(titleText).trim();
        if (title.length() > MAX_IMPORT_TITLE_LENGTH) {
            title = title.substring(0, MAX_IMPORT_TITLE_LENGTH).trim();
        }
        title = resolveTitle(title, normalizedUrl);
        return new ImportBookmark(title, normalizedUrl.displayUrl, normalizedUrl.value);
    }

    private static int findTagEnd(String text, int tagStart) {
        int max = Math.min(text.length(), tagStart + MAX_HTML_TAG_LENGTH + 1);
        char quote = 0;
        for (int i = tagStart + 1; i < max; i++) {
            char ch = text.charAt(i);
            if (quote != 0) {
                if (ch == quote) {
                    quote = 0;
                }
                continue;
            }
            if (ch == '"' || ch == '\'') {
                quote = ch;
            } else if (ch == '>') {
                return i;
            }
        }
        return -1;
    }

    private static String readTagName(String tag) {
        if (tag == null) {
            return null;
        }
        int index = 0;
        int length = tag.length();
        while (index < length && Character.isWhitespace(tag.charAt(index))) {
            index++;
        }
        if (index < length && tag.charAt(index) == '/') {
            return null;
        }
        int start = index;
        while (index < length) {
            char ch = tag.charAt(index);
            if (!Character.isLetterOrDigit(ch)) {
                break;
            }
            index++;
        }
        if (index <= start) {
            return null;
        }
        return tag.substring(start, index).toLowerCase(Locale.US);
    }

    private static String readHrefAttribute(String tag) {
        if (tag == null) {
            return null;
        }
        int index = skipTagName(tag);
        int length = tag.length();
        while (index < length) {
            while (index < length && Character.isWhitespace(tag.charAt(index))) {
                index++;
            }
            if (index >= length || tag.charAt(index) == '/') {
                break;
            }

            int nameStart = index;
            while (index < length) {
                char ch = tag.charAt(index);
                if (Character.isWhitespace(ch) || ch == '=' || ch == '/') {
                    break;
                }
                index++;
            }
            if (index <= nameStart) {
                index++;
                continue;
            }
            String name = tag.substring(nameStart, index);
            while (index < length && Character.isWhitespace(tag.charAt(index))) {
                index++;
            }
            if (index >= length || tag.charAt(index) != '=') {
                continue;
            }
            index++;
            while (index < length && Character.isWhitespace(tag.charAt(index))) {
                index++;
            }
            if (index >= length) {
                break;
            }

            String value;
            char quote = tag.charAt(index);
            if (quote == '"' || quote == '\'') {
                index++;
                int valueStart = index;
                while (index < length && tag.charAt(index) != quote) {
                    index++;
                }
                value = tag.substring(valueStart, Math.min(index, length));
                if (index < length) {
                    index++;
                }
            } else {
                int valueStart = index;
                while (index < length && !Character.isWhitespace(tag.charAt(index))) {
                    index++;
                }
                value = tag.substring(valueStart, index);
            }

            if ("href".equalsIgnoreCase(name)) {
                return value.length() > MAX_HTML_ATTRIBUTE_RAW_LENGTH ? null : value;
            }
        }
        return null;
    }

    private static int skipTagName(String tag) {
        int index = 0;
        int length = tag == null ? 0 : tag.length();
        while (index < length && Character.isWhitespace(tag.charAt(index))) {
            index++;
        }
        while (index < length && Character.isLetterOrDigit(tag.charAt(index))) {
            index++;
        }
        return index;
    }

    private static int indexOfClosingTag(String text, int fromIndex, String tagName) {
        int index = Math.max(0, fromIndex);
        while (index < text.length()) {
            int tagStart = text.indexOf('<', index);
            if (tagStart < 0) {
                return -1;
            }
            if (startsWithIgnoreCase(text, tagStart, "</" + tagName)) {
                int nameEnd = tagStart + tagName.length() + 2;
                if (nameEnd >= text.length()) {
                    return tagStart;
                }
                char next = text.charAt(nameEnd);
                if (Character.isWhitespace(next) || next == '>') {
                    return tagStart;
                }
            }
            int tagEnd = findTagEnd(text, tagStart);
            index = tagEnd < 0 ? tagStart + 1 : tagEnd + 1;
        }
        return -1;
    }

    private static String stripHtmlTags(String value) {
        if (value == null || value.isEmpty()) {
            return "";
        }
        StringBuilder builder = new StringBuilder(value.length());
        int index = 0;
        while (index < value.length()) {
            int tagStart = value.indexOf('<', index);
            if (tagStart < 0) {
                builder.append(value.substring(index));
                break;
            }
            builder.append(value.substring(index, tagStart));
            int tagEnd = findTagEnd(value, tagStart);
            if (tagEnd < 0) {
                break;
            }
            index = tagEnd + 1;
        }
        return builder.toString();
    }

    private static String decodeHtmlEntities(String value) {
        if (value == null || value.indexOf('&') < 0) {
            return value == null ? "" : value;
        }
        StringBuilder builder = new StringBuilder(value.length());
        int index = 0;
        while (index < value.length()) {
            char ch = value.charAt(index);
            if (ch != '&') {
                builder.append(ch);
                index++;
                continue;
            }

            int semi = value.indexOf(';', index + 1);
            if (semi < 0 || semi - index > 12) {
                builder.append(ch);
                index++;
                continue;
            }

            String entity = value.substring(index + 1, semi);
            String decoded = decodeHtmlEntity(entity);
            if (decoded == null) {
                builder.append(value, index, semi + 1);
            } else {
                builder.append(decoded);
            }
            index = semi + 1;
        }
        return builder.toString();
    }

    private static String decodeHtmlEntity(String entity) {
        if (entity == null || entity.isEmpty()) {
            return null;
        }
        String lower = entity.toLowerCase(Locale.US);
        if ("amp".equals(lower)) {
            return "&";
        }
        if ("lt".equals(lower)) {
            return "<";
        }
        if ("gt".equals(lower)) {
            return ">";
        }
        if ("quot".equals(lower)) {
            return "\"";
        }
        if ("apos".equals(lower) || "#39".equals(lower)) {
            return "'";
        }
        if (entity.charAt(0) == '#') {
            int radix = 10;
            int start = 1;
            if (entity.length() > 2 && (entity.charAt(1) == 'x' || entity.charAt(1) == 'X')) {
                radix = 16;
                start = 2;
            }
            try {
                int codePoint = Integer.parseInt(entity.substring(start), radix);
                if (!Character.isValidCodePoint(codePoint)) {
                    return null;
                }
                return new String(Character.toChars(codePoint));
            } catch (RuntimeException e) {
                return null;
            }
        }
        return null;
    }

    private static boolean startsWithIgnoreCase(String text, int offset, String prefix) {
        if (text == null || prefix == null || offset < 0 || offset + prefix.length() > text.length()) {
            return false;
        }
        return text.regionMatches(true, offset, prefix, 0, prefix.length());
    }

    private static ImportBookmark parseImportBookmark(JSONObject item) {
        String url = item.optString("url", "");
        if (url == null || url.trim().isEmpty() || url.length() > MAX_IMPORT_URL_LENGTH) {
            return null;
        }

        NormalizedUrl normalizedUrl;
        try {
            normalizedUrl = normalizeUrl(url);
        } catch (IllegalArgumentException e) {
            return null;
        } catch (RuntimeException e) {
            return null;
        }

        String title = item.optString("title", "");
        title = truncateImportTitle(title);
        title = resolveTitle(title, normalizedUrl);
        return new ImportBookmark(title, normalizedUrl.displayUrl, normalizedUrl.value);
    }

    private static String truncateImportTitle(String title) {
        String value = title == null ? "" : title.trim();
        if (value.length() <= MAX_IMPORT_TITLE_LENGTH) {
            return value;
        }
        return value.substring(0, MAX_IMPORT_TITLE_LENGTH).trim();
    }

    private static String readLimitedImportText(InputStream inputStream) throws IOException {
        return new String(readLimitedImportBytes(inputStream), StandardCharsets.UTF_8);
    }

    private static String readLimitedHtmlImportText(InputStream inputStream) throws IOException {
        byte[] bytes = readLimitedImportBytes(inputStream);
        if (bytes.length >= 3
                && (bytes[0] & 0xFF) == 0xEF
                && (bytes[1] & 0xFF) == 0xBB
                && (bytes[2] & 0xFF) == 0xBF) {
            return new String(bytes, 3, bytes.length - 3, StandardCharsets.UTF_8);
        }
        if (bytes.length >= 2
                && (bytes[0] & 0xFF) == 0xFF
                && (bytes[1] & 0xFF) == 0xFE) {
            return new String(bytes, 2, bytes.length - 2, StandardCharsets.UTF_16LE);
        }
        if (bytes.length >= 2
                && (bytes[0] & 0xFF) == 0xFE
                && (bytes[1] & 0xFF) == 0xFF) {
            return new String(bytes, 2, bytes.length - 2, StandardCharsets.UTF_16BE);
        }

        Charset charset = detectHtmlCharset(bytes);
        return new String(bytes, charset);
    }

    private static byte[] readLimitedImportBytes(InputStream inputStream) throws IOException {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        byte[] buffer = new byte[8192];
        int total = 0;
        int read;
        while ((read = inputStream.read(buffer)) != -1) {
            total += read;
            if (total > MAX_IMPORT_BYTES) {
                throw new IOException("Bookmark import file is too large.");
            }
            outputStream.write(buffer, 0, read);
        }
        return outputStream.toByteArray();
    }

    private static Charset detectHtmlCharset(byte[] bytes) {
        String charsetName = findMetaCharset(bytes);
        if (charsetName == null || charsetName.trim().isEmpty()) {
            return StandardCharsets.UTF_8;
        }
        try {
            return Charset.forName(charsetName.trim());
        } catch (RuntimeException e) {
            return StandardCharsets.UTF_8;
        }
    }

    private static String findMetaCharset(byte[] bytes) {
        if (bytes == null || bytes.length == 0) {
            return null;
        }
        int length = Math.min(bytes.length, HTML_META_SCAN_BYTES);
        String head = new String(bytes, 0, length, StandardCharsets.ISO_8859_1);
        String lower = head.toLowerCase(Locale.US);
        int index = lower.indexOf("charset");
        while (index >= 0) {
            int cursor = index + "charset".length();
            while (cursor < lower.length() && Character.isWhitespace(lower.charAt(cursor))) {
                cursor++;
            }
            if (cursor >= lower.length() || lower.charAt(cursor) != '=') {
                index = lower.indexOf("charset", index + 1);
                continue;
            }
            cursor++;
            while (cursor < lower.length() && Character.isWhitespace(lower.charAt(cursor))) {
                cursor++;
            }
            if (cursor >= head.length()) {
                return null;
            }
            char quote = head.charAt(cursor);
            if (quote == '"' || quote == '\'') {
                cursor++;
            } else {
                quote = 0;
            }
            int start = cursor;
            while (cursor < head.length()) {
                char ch = head.charAt(cursor);
                if ((quote != 0 && ch == quote)
                        || (quote == 0 && (Character.isWhitespace(ch) || ch == ';' || ch == '>' || ch == '"'
                        || ch == '\''))) {
                    break;
                }
                cursor++;
            }
            if (cursor > start) {
                return head.substring(start, cursor);
            }
            index = lower.indexOf("charset", index + 1);
        }
        return null;
    }

    private static Set<String> readExistingBookmarkUrls(Context context) throws IOException {
        JSONObject root = readRoot(getBookmarksFile(context), "bookmarks");
        JSONArray items = root.optJSONArray("items");
        HashSet<String> existing = new HashSet<>();
        if (items == null) {
            return existing;
        }
        for (int i = 0; i < items.length(); i++) {
            JSONObject item = items.optJSONObject(i);
            String normalizedUrl = getExistingNormalizedUrl(item);
            if (normalizedUrl != null) {
                existing.add(normalizedUrl);
            }
        }
        return existing;
    }

    private static Map<String, JSONObject> readExistingBookmarkMap(JSONArray items) {
        HashMap<String, JSONObject> existing = new HashMap<>();
        if (items == null) {
            return existing;
        }
        for (int i = 0; i < items.length(); i++) {
            JSONObject item = items.optJSONObject(i);
            String normalizedUrl = getExistingNormalizedUrl(item);
            if (normalizedUrl != null && !existing.containsKey(normalizedUrl)) {
                existing.put(normalizedUrl, item);
            }
        }
        return existing;
    }

    private static String getExistingNormalizedUrl(JSONObject item) {
        if (item == null) {
            return null;
        }
        String normalizedUrl = item.optString("normalizedUrl", "");
        if (normalizedUrl != null && !normalizedUrl.trim().isEmpty()) {
            return normalizedUrl.trim();
        }
        try {
            return normalizeUrl(item.optString("url", "")).value;
        } catch (RuntimeException e) {
            return null;
        }
    }

    private static JSONObject buildExportBookmarkItem(JSONObject item) throws JSONException {
        if (item == null) {
            return null;
        }

        NormalizedUrl normalizedUrl;
        try {
            normalizedUrl = normalizeUrl(firstNonEmpty(
                    item.optString("url", ""),
                    item.optString("normalizedUrl", "")
            ));
        } catch (IllegalArgumentException e) {
            return null;
        } catch (RuntimeException e) {
            return null;
        }

        JSONObject exportedItem = new JSONObject();
        exportedItem.put("title", resolveTitle(item.optString("title", ""), normalizedUrl));
        exportedItem.put("url", normalizedUrl.displayUrl);
        exportedItem.put("normalizedUrl", normalizedUrl.value);
        return exportedItem;
    }

    private static HtmlBookmark buildExportHtmlBookmark(JSONObject item) throws JSONException {
        if (item == null) {
            return null;
        }

        NormalizedUrl normalizedUrl;
        try {
            normalizedUrl = normalizeUrl(firstNonEmpty(
                    item.optString("url", ""),
                    item.optString("normalizedUrl", "")
            ));
        } catch (IllegalArgumentException e) {
            return null;
        } catch (RuntimeException e) {
            return null;
        }

        String title = resolveTitle(item.optString("title", ""), normalizedUrl);
        return new HtmlBookmark(title, normalizedUrl.displayUrl);
    }

    private static String escapeHtml(String value) {
        if (value == null || value.isEmpty()) {
            return "";
        }

        StringBuilder builder = new StringBuilder(value.length());
        for (int i = 0; i < value.length(); i++) {
            char ch = value.charAt(i);
            switch (ch) {
                case '&':
                    builder.append("&amp;");
                    break;
                case '<':
                    builder.append("&lt;");
                    break;
                case '>':
                    builder.append("&gt;");
                    break;
                case '"':
                    builder.append("&quot;");
                    break;
                case '\'':
                    builder.append("&#39;");
                    break;
                default:
                    builder.append(ch);
                    break;
            }
        }
        return builder.toString();
    }

    private static List<BrowserItem> readItems(JSONArray items, boolean bookmarks) {
        ArrayList<BrowserItem> result = new ArrayList<>();
        if (items == null) {
            return result;
        }

        for (int i = 0; i < items.length(); i++) {
            JSONObject item = items.optJSONObject(i);
            if (item == null) {
                continue;
            }

            String url = item.optString("url", "");
            if (url == null || url.trim().isEmpty()) {
                url = item.optString("normalizedUrl", "");
            }
            if (url == null || url.trim().isEmpty()) {
                continue;
            }

            long timestamp = bookmarks
                    ? firstPositive(item.optLong("updatedAt", 0), item.optLong("createdAt", 0))
                    : item.optLong("lastVisitedAt", 0);
            result.add(new BrowserItem(
                    item.optString("id", ""),
                    item.optString("title", ""),
                    url,
                    item.optString("normalizedUrl", ""),
                    timestamp,
                    item.optInt("visitCount", 0)
            ));
        }

        Collections.sort(result, new Comparator<BrowserItem>() {
            @Override
            public int compare(BrowserItem first, BrowserItem second) {
                long firstTimestamp = first == null ? 0 : first.timestamp;
                long secondTimestamp = second == null ? 0 : second.timestamp;
                return Long.compare(secondTimestamp, firstTimestamp);
            }
        });

        if (result.size() <= MAX_HOME_ITEMS) {
            return result;
        }
        return new ArrayList<>(result.subList(0, MAX_HOME_ITEMS));
    }

    private static long firstPositive(long first, long second) {
        return first > 0 ? first : second;
    }

    private static String firstNonEmpty(String... values) {
        if (values == null) {
            return null;
        }
        for (String value : values) {
            if (value != null && !value.trim().isEmpty()) {
                return value.trim();
            }
        }
        return null;
    }

    private static String trimToNull(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }

    private static JSONObject readRoot(File file) throws IOException {
        return readRoot(file, "bookmarks");
    }

    private static JSONObject readRoot(File file, String corruptPrefix) throws IOException {
        if (file == null || !file.isFile()) {
            return emptyRoot();
        }
        try {
            String text = readText(file);
            JSONObject root = new JSONObject(text);
            if (root.optInt("schemaVersion", SCHEMA_VERSION) != SCHEMA_VERSION) {
                root.put("schemaVersion", SCHEMA_VERSION);
            }
            if (root.optJSONArray("items") == null) {
                root.put("items", new JSONArray());
            }
            return root;
        } catch (JSONException e) {
            backupCorruptFile(file, corruptPrefix);
            return emptyRoot();
        }
    }

    private static JSONObject emptyRoot() {
        JSONObject root = new JSONObject();
        try {
            root.put("schemaVersion", SCHEMA_VERSION);
            root.put("items", new JSONArray());
        } catch (JSONException e) {
            throw new IllegalStateException(e);
        }
        return root;
    }

    private static void writeRoot(File file, JSONObject root) throws IOException {
        File parent = file.getParentFile();
        if (parent == null) {
            throw new IOException("Bookmark directory is unavailable.");
        }
        if (!parent.isDirectory() && !parent.mkdirs()) {
            throw new IOException("Could not create bookmark directory.");
        }

        File tempFile = new File(parent, file.getName() + ".tmp");
        if (tempFile.exists() && !tempFile.delete()) {
            throw new IOException("Could not clear temporary browser data file.");
        }

        byte[] bytes;
        try {
            bytes = (root.toString(2) + "\n").getBytes(StandardCharsets.UTF_8);
        } catch (JSONException e) {
            throw new IOException("Could not serialize browser data.", e);
        }

        FileOutputStream outputStream = null;
        try {
            outputStream = new FileOutputStream(tempFile);
            outputStream.write(bytes);
            outputStream.getFD().sync();
        } finally {
            if (outputStream != null) {
                outputStream.close();
            }
        }

        if (!tempFile.renameTo(file)) {
            if (file.exists() && !file.delete()) {
                tempFile.delete();
                throw new IOException("Could not replace browser data file.");
            }
            if (!tempFile.renameTo(file)) {
                tempFile.delete();
                throw new IOException("Could not save browser data file.");
            }
        }
    }

    private static void backupCorruptFile(File file, String corruptPrefix) {
        File parent = file.getParentFile();
        if (parent == null || !file.isFile()) {
            return;
        }
        File backup = new File(parent, corruptPrefix + ".corrupt." + System.currentTimeMillis() + ".json");
        if (!file.renameTo(backup)) {
            copyCorruptFile(file, backup);
        }
    }

    private static void copyCorruptFile(File source, File target) {
        FileInputStream inputStream = null;
        FileOutputStream outputStream = null;
        try {
            inputStream = new FileInputStream(source);
            outputStream = new FileOutputStream(target);
            byte[] buffer = new byte[8192];
            int read;
            while ((read = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, read);
            }
        } catch (IOException ignored) {
            // Corrupt backups are best-effort only; a failed backup must not block bookmarks.
        } finally {
            closeQuietly(inputStream);
            closeQuietly(outputStream);
        }
    }

    private static void deleteFileQuietly(File file) {
        if (file != null && file.isFile()) {
            file.delete();
        }
    }

    private static JSONArray trimHistoryItems(JSONArray items) {
        ArrayList<JSONObject> historyItems = new ArrayList<>();
        if (items != null) {
            for (int i = 0; i < items.length(); i++) {
                JSONObject item = items.optJSONObject(i);
                if (item != null) {
                    historyItems.add(item);
                }
            }
        }

        Collections.sort(historyItems, new Comparator<JSONObject>() {
            @Override
            public int compare(JSONObject first, JSONObject second) {
                long firstVisited = first == null ? 0 : first.optLong("lastVisitedAt", 0);
                long secondVisited = second == null ? 0 : second.optLong("lastVisitedAt", 0);
                return Long.compare(secondVisited, firstVisited);
            }
        });

        JSONArray trimmed = new JSONArray();
        int count = Math.min(MAX_HISTORY_ITEMS, historyItems.size());
        for (int i = 0; i < count; i++) {
            trimmed.put(historyItems.get(i));
        }
        return trimmed;
    }

    private static String readText(File file) throws IOException {
        FileInputStream inputStream = new FileInputStream(file);
        try {
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            byte[] buffer = new byte[8192];
            int read;
            while ((read = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, read);
            }
            return new String(outputStream.toByteArray(), StandardCharsets.UTF_8);
        } finally {
            inputStream.close();
        }
    }

    private static void closeQuietly(java.io.Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException ignored) {
        }
    }

    private static NormalizedUrl normalizeUrl(String url) {
        String value = url == null ? "" : url.trim();
        if (value.isEmpty() || "about:blank".equalsIgnoreCase(value)) {
            throw new IllegalArgumentException("This page cannot be bookmarked.");
        }

        URI uri;
        try {
            uri = new URI(value);
        } catch (URISyntaxException e) {
            throw new IllegalArgumentException("Invalid bookmark URL.");
        }

        String scheme = uri.getScheme();
        if (!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme)) {
            throw new IllegalArgumentException("Only http and https pages can be bookmarked.");
        }

        String host = uri.getHost();
        if (host == null || host.trim().isEmpty()) {
            throw new IllegalArgumentException("Bookmark URL host is missing.");
        }

        String normalizedScheme = scheme.toLowerCase(Locale.US);
        String normalizedHost = host.toLowerCase(Locale.US);
        int port = uri.getPort();
        if (("http".equals(normalizedScheme) && port == 80)
                || ("https".equals(normalizedScheme) && port == 443)) {
            port = -1;
        }

        String path = uri.getRawPath();
        if (path == null || path.isEmpty()) {
            path = "/";
        }

        StringBuilder builder = new StringBuilder();
        builder.append(normalizedScheme).append("://");
        String userInfo = uri.getRawUserInfo();
        if (userInfo != null && !userInfo.isEmpty()) {
            builder.append(userInfo).append('@');
        }
        if (normalizedHost.indexOf(':') >= 0
                && !normalizedHost.startsWith("[")
                && !normalizedHost.endsWith("]")) {
            builder.append('[').append(normalizedHost).append(']');
        } else {
            builder.append(normalizedHost);
        }
        if (port >= 0) {
            builder.append(':').append(port);
        }
        builder.append(path);
        String query = uri.getRawQuery();
        if (query != null) {
            builder.append('?').append(query);
        }

        String normalized = builder.toString();
        return new NormalizedUrl(normalized, normalized);
    }

    private static String resolveTitle(String title, NormalizedUrl normalizedUrl) {
        String value = title == null ? "" : title.trim();
        if (!value.isEmpty()) {
            return value;
        }

        try {
            URI uri = new URI(normalizedUrl.value);
            String host = uri.getHost();
            if (host != null && !host.trim().isEmpty()) {
                return host;
            }
        } catch (URISyntaxException ignored) {
        }
        return normalizedUrl.value;
    }

    public static final class BrowserSession {
        public final long savedAt;
        public final int activeTabIndex;
        public final List<BrowserSessionTab> tabs;

        public BrowserSession(long savedAt, int activeTabIndex, List<BrowserSessionTab> tabs) {
            this.savedAt = savedAt;
            this.activeTabIndex = activeTabIndex;
            this.tabs = tabs == null ? Collections.emptyList() : new ArrayList<>(tabs);
        }

        public static BrowserSession empty() {
            return new BrowserSession(0L, 0, Collections.emptyList());
        }
    }

    public static final class BrowserSessionTab {
        public final String url;
        public final String title;
        public final long createdAt;
        public final long lastActiveAt;
        public final String source;
        public final boolean isPopup;

        public BrowserSessionTab(
                String url,
                String title,
                long createdAt,
                long lastActiveAt,
                String source,
                boolean isPopup
        ) {
            this.url = url;
            this.title = title;
            this.createdAt = createdAt;
            this.lastActiveAt = lastActiveAt;
            this.source = source;
            this.isPopup = isPopup;
        }
    }

    public static final class BookmarkResult {
        public final boolean updated;
        public final String normalizedUrl;

        private BookmarkResult(boolean updated, String normalizedUrl) {
            this.updated = updated;
            this.normalizedUrl = normalizedUrl;
        }
    }

    public static final class HistoryResult {
        public final boolean updated;
        public final String normalizedUrl;

        private HistoryResult(boolean updated, String normalizedUrl) {
            this.updated = updated;
            this.normalizedUrl = normalizedUrl;
        }
    }

    public static final class HistoryClearResult {
        public final int deletedCount;
        public final int beforeCount;
        public final int afterCount;
        public final boolean changed;

        private HistoryClearResult(int deletedCount, int beforeCount, int afterCount) {
            this.deletedCount = deletedCount;
            this.beforeCount = beforeCount;
            this.afterCount = afterCount;
            this.changed = deletedCount > 0;
        }
    }

    public static final class BookmarkUpdateResult {
        public static final int STATUS_UPDATED = 0;
        public static final int STATUS_NOT_FOUND = 1;
        public static final int STATUS_INVALID_URL = 2;
        public static final int STATUS_DUPLICATE_URL = 3;

        public final int status;

        private BookmarkUpdateResult(int status) {
            this.status = status;
        }

        public boolean isUpdated() {
            return status == STATUS_UPDATED;
        }

        private static BookmarkUpdateResult updated() {
            return new BookmarkUpdateResult(STATUS_UPDATED);
        }

        private static BookmarkUpdateResult notFound() {
            return new BookmarkUpdateResult(STATUS_NOT_FOUND);
        }

        private static BookmarkUpdateResult invalidUrl() {
            return new BookmarkUpdateResult(STATUS_INVALID_URL);
        }

        private static BookmarkUpdateResult duplicateUrl() {
            return new BookmarkUpdateResult(STATUS_DUPLICATE_URL);
        }
    }

    public static final class BrowserItem {
        public final String id;
        public final String title;
        public final String url;
        public final String normalizedUrl;
        public final long timestamp;
        public final int visitCount;

        private BrowserItem(
                String id,
                String title,
                String url,
                String normalizedUrl,
                long timestamp,
                int visitCount
        ) {
            this.id = id == null ? "" : id;
            this.title = title == null ? "" : title;
            this.url = url == null ? "" : url;
            this.normalizedUrl = normalizedUrl == null ? "" : normalizedUrl;
            this.timestamp = timestamp;
            this.visitCount = visitCount;
        }
    }

    public static final class ImportResult {
        public final int toAdd;
        public final int toUpdate;
        public final int skipped;
        public final int totalValid;
        public final int totalRead;
        private final List<ImportBookmark> items;

        private ImportResult(
                int toAdd,
                int toUpdate,
                int skipped,
                int totalValid,
                int totalRead,
                List<ImportBookmark> items
        ) {
            this.toAdd = toAdd;
            this.toUpdate = toUpdate;
            this.skipped = skipped;
            this.totalValid = totalValid;
            this.totalRead = totalRead;
            this.items = items == null ? Collections.emptyList() : new ArrayList<>(items);
        }
    }

    private static final class ImportParseResult {
        final List<ImportBookmark> items;
        final int skipped;
        final int totalRead;

        ImportParseResult(List<ImportBookmark> items, int skipped, int totalRead) {
            this.items = items == null ? Collections.emptyList() : items;
            this.skipped = skipped;
            this.totalRead = totalRead;
        }
    }

    private static final class ImportBookmark {
        final String title;
        final String url;
        final String normalizedUrl;

        ImportBookmark(String title, String url, String normalizedUrl) {
            this.title = title == null ? "" : title;
            this.url = url == null ? "" : url;
            this.normalizedUrl = normalizedUrl == null ? "" : normalizedUrl;
        }
    }

    private static final class HtmlBookmark {
        final String title;
        final String url;

        HtmlBookmark(String title, String url) {
            this.title = title == null ? "" : title;
            this.url = url == null ? "" : url;
        }
    }

    private static final class NormalizedUrl {
        final String value;
        final String displayUrl;

        NormalizedUrl(String value, String displayUrl) {
            this.value = value;
            this.displayUrl = displayUrl;
        }
    }
}
