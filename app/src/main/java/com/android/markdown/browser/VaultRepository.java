package com.android.markdown.browser;

import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.UriPermission;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.DocumentsContract;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.Normalizer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/** SAF-only repository for the single user-selected workspace vault. */
final class VaultRepository {
    static final int DIRECTORY_PAGE_SIZE = 500;
    static final int DIRECTORY_TOTAL_WARNING = 5_000;
    static final int SEARCH_SCAN_LIMIT = 20_000;
    static final int SEARCH_RESULT_LIMIT = 200;
    static final int MARKDOWN_SOFT_LIMIT = 1 * 1024 * 1024;
    static final int MARKDOWN_HARD_LIMIT = 5 * 1024 * 1024;
    static final int WRITE_HARD_LIMIT = 5 * 1024 * 1024;
    static final long DOWNLOAD_HARD_LIMIT = 1024L * 1024L * 1024L;
    static final int PATH_MAX_UTF8_BYTES = 4_096;
    static final int NAME_MAX_CODE_POINTS = 200;
    static final int MAX_DEPTH = 64;
    static final int BRIDGE_JSON_HARD_LIMIT = 6 * 1024 * 1024;

    static final String PREFS_NAME = "browser_workspace_preferences";
    static final String KEY_TREE_URI = "vault_tree_uri";
    static final String KEY_DISPLAY_NAME = "vault_display_name";

    private static final String[] DOCUMENT_PROJECTION = new String[]{
            DocumentsContract.Document.COLUMN_DOCUMENT_ID,
            DocumentsContract.Document.COLUMN_DISPLAY_NAME,
            DocumentsContract.Document.COLUMN_MIME_TYPE,
            DocumentsContract.Document.COLUMN_LAST_MODIFIED,
            DocumentsContract.Document.COLUMN_SIZE,
            DocumentsContract.Document.COLUMN_FLAGS
    };

    static final class WorkspaceException extends Exception {
        final String code;
        final JSONObject details;

        WorkspaceException(String code) {
            this(code, null, null);
        }

        WorkspaceException(String code, Throwable cause) {
            this(code, null, cause);
        }

        WorkspaceException(String code, JSONObject details) {
            this(code, details, null);
        }

        WorkspaceException(String code, JSONObject details, Throwable cause) {
            super(code, cause);
            this.code = code;
            this.details = details;
        }
    }

    private static final class Access {
        final Uri treeUri;
        final String rootDocumentId;
        final boolean writable;

        Access(Uri treeUri, String rootDocumentId, boolean writable) {
            this.treeUri = treeUri;
            this.rootDocumentId = rootDocumentId;
            this.writable = writable;
        }
    }

    private static final class Doc {
        final String id;
        final String name;
        final String mime;
        final long modified;
        final long size;
        final int flags;

        Doc(String id, String name, String mime, long modified, long size, int flags) {
            this.id = id;
            this.name = name == null ? "" : name;
            this.mime = mime == null ? "" : mime;
            this.modified = Math.max(0L, modified);
            this.size = Math.max(0L, size);
            this.flags = flags;
        }

        boolean isDirectory() {
            return DocumentsContract.Document.MIME_TYPE_DIR.equals(mime);
        }
    }

    /** A vault file resolved to the exact SAF document URI that backs it. */
    static final class UploadDocument {
        final Uri uri;
        final String displayName;

        UploadDocument(Uri uri, String displayName) {
            this.uri = uri;
            this.displayName = displayName;
        }
    }

    private static final class Node {
        final String documentId;
        final String relativePath;
        final int depth;

        Node(String documentId, String relativePath, int depth) {
            this.documentId = documentId;
            this.relativePath = relativePath;
            this.depth = depth;
        }
    }

    private static final class SearchMatch {
        final Doc doc;
        final String path;
        final String normalizedName;
        final int score;

        SearchMatch(Doc doc, String path, String normalizedName, int score) {
            this.doc = doc;
            this.path = path;
            this.normalizedName = normalizedName;
            this.score = score;
        }
    }

    private final Context context;
    private final ContentResolver resolver;
    private final SharedPreferences preferences;

    VaultRepository(Context context) {
        this.context = context.getApplicationContext();
        resolver = this.context.getContentResolver();
        preferences = this.context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    JSONObject getWorkspaceState() throws WorkspaceException {
        JSONObject state = new JSONObject();
        String stored = preferences.getString(KEY_TREE_URI, null);
        if (stored == null || stored.trim().isEmpty()) {
            put(state, "selected", false);
            put(state, "writable", false);
            return state;
        }
        try {
            Access access = requireAccess(false);
            queryDocument(access, access.rootDocumentId);
            put(state, "selected", true);
            put(state, "writable", access.writable);
            put(state, "displayName", preferences.getString(KEY_DISPLAY_NAME, "Vault"));
            return state;
        } catch (WorkspaceException e) {
            if ("PERMISSION_REVOKED".equals(e.code) || "NOT_FOUND".equals(e.code)) {
                clearStoredVault();
                put(state, "selected", false);
                put(state, "writable", false);
                put(state, "noticeCode", "PERMISSION_REVOKED");
                return state;
            }
            throw e;
        }
    }

    JSONObject persistSelectedTree(Uri treeUri, int returnedFlags) throws WorkspaceException {
        if (treeUri == null) {
            throw new WorkspaceException("CANCELED");
        }
        int requested = returnedFlags & (android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION
                | android.content.Intent.FLAG_GRANT_WRITE_URI_PERMISSION);
        if ((requested & android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION) == 0) {
            throw new WorkspaceException("PERMISSION_REVOKED");
        }
        try {
            resolver.takePersistableUriPermission(treeUri, requested);
            String rootId = DocumentsContract.getTreeDocumentId(treeUri);
            Access access = new Access(treeUri, rootId,
                    (requested & android.content.Intent.FLAG_GRANT_WRITE_URI_PERMISSION) != 0);
            Doc root = queryDocument(access, rootId);
            String displayName = root.name.trim().isEmpty() ? "Vault" : root.name;
            preferences.edit()
                    .putString(KEY_TREE_URI, treeUri.toString())
                    .putString(KEY_DISPLAY_NAME, displayName)
                    .apply();
            return getWorkspaceState();
        } catch (SecurityException e) {
            throw new WorkspaceException("PERMISSION_REVOKED", e);
        } catch (IllegalArgumentException e) {
            throw new WorkspaceException("UNSUPPORTED_PROVIDER", e);
        }
    }

    JSONObject disconnectVault() {
        String stored = preferences.getString(KEY_TREE_URI, null);
        if (stored != null) {
            try {
                Uri uri = Uri.parse(stored);
                int flags = 0;
                for (UriPermission permission : resolver.getPersistedUriPermissions()) {
                    if (uri.equals(permission.getUri())) {
                        if (permission.isReadPermission()) {
                            flags |= android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION;
                        }
                        if (permission.isWritePermission()) {
                            flags |= android.content.Intent.FLAG_GRANT_WRITE_URI_PERMISSION;
                        }
                    }
                }
                if (flags != 0) {
                    resolver.releasePersistableUriPermission(uri, flags);
                }
            } catch (RuntimeException ignored) {
                // Preference removal must remain possible if a provider disappeared.
            }
        }
        clearStoredVault();
        JSONObject result = new JSONObject();
        put(result, "selected", false);
        put(result, "writable", false);
        return result;
    }

    JSONObject listDirectory(String relativePath, int offset) throws WorkspaceException {
        Access access = requireAccess(false);
        String safePath = validateRelativePath(relativePath, true);
        Doc directory = resolve(access, safePath);
        if (!directory.isDirectory()) {
            throw new WorkspaceException("NOT_DIRECTORY");
        }
        int safeOffset = Math.max(0, offset);
        List<Doc> children = queryChildren(access, directory.id, safeOffset, DIRECTORY_PAGE_SIZE + 1);
        boolean truncated = children.size() > DIRECTORY_PAGE_SIZE;
        if (truncated) {
            children = new ArrayList<>(children.subList(0, DIRECTORY_PAGE_SIZE));
        }
        Collections.sort(children, (left, right) -> {
            if (left.isDirectory() != right.isDirectory()) {
                return left.isDirectory() ? -1 : 1;
            }
            return left.name.compareToIgnoreCase(right.name);
        });
        JSONArray items = new JSONArray();
        for (Doc child : children) {
            if (isObsidianName(child.name) || isGitName(child.name)) {
                continue;
            }
            items.put(toMetadata(child, joinPath(safePath, child.name), access.writable));
        }
        JSONObject result = new JSONObject();
        put(result, "relativePath", safePath);
        put(result, "items", items);
        put(result, "truncated", truncated);
        if (truncated) {
            put(result, "nextOffset", safeOffset + DIRECTORY_PAGE_SIZE);
        }
        return result;
    }

    JSONObject refreshEntry(String relativePath) throws WorkspaceException {
        Access access = requireAccess(false);
        String safePath = validateRelativePath(relativePath, true);
        Doc doc = resolve(access, safePath);
        JSONObject result = toMetadata(doc, safePath, access.writable);
        if (!doc.isDirectory() && isMarkdownName(doc.name)) {
            put(result, "version", versionFor(safePath, doc.size, doc.modified));
        }
        return result;
    }

    JSONObject readMarkdown(String relativePath) throws WorkspaceException {
        Access access = requireAccess(false);
        String safePath = validateRelativePath(relativePath, false);
        requireMarkdownPath(safePath);
        Doc doc = resolve(access, safePath);
        if (doc.isDirectory()) {
            throw new WorkspaceException("NOT_MARKDOWN");
        }
        if (doc.size > MARKDOWN_HARD_LIMIT) {
            throw new WorkspaceException("FILE_TOO_LARGE");
        }
        Uri uri = documentUri(access, doc.id);
        byte[] bytes;
        try (InputStream input = resolver.openInputStream(uri)) {
            if (input == null) {
                throw new WorkspaceException("IO_ERROR");
            }
            bytes = readAtMost(input, MARKDOWN_HARD_LIMIT + 1);
        } catch (SecurityException e) {
            throw new WorkspaceException("PERMISSION_REVOKED", e);
        } catch (IOException e) {
            throw new WorkspaceException("IO_ERROR", e);
        }
        if (bytes.length > MARKDOWN_HARD_LIMIT) {
            throw new WorkspaceException("FILE_TOO_LARGE");
        }
        int start = bytes.length >= 3 && (bytes[0] & 0xff) == 0xef
                && (bytes[1] & 0xff) == 0xbb && (bytes[2] & 0xff) == 0xbf ? 3 : 0;
        String content;
        try {
            CharBuffer decoded = StandardCharsets.UTF_8.newDecoder()
                    .onMalformedInput(CodingErrorAction.REPORT)
                    .onUnmappableCharacter(CodingErrorAction.REPORT)
                    .decode(ByteBuffer.wrap(bytes, start, bytes.length - start));
            content = decoded.toString();
        } catch (CharacterCodingException e) {
            throw new WorkspaceException("IO_ERROR", e);
        }
        JSONObject result = new JSONObject();
        put(result, "relativePath", safePath);
        put(result, "name", doc.name);
        put(result, "content", content);
        put(result, "size", bytes.length);
        put(result, "modified", doc.modified);
        put(result, "version", versionFor(safePath, doc.size, doc.modified));
        put(result, "largeFile", bytes.length > MARKDOWN_SOFT_LIMIT);
        return result;
    }

    /**
     * Resolves a file for a WebView upload without imposing the Workspace editor's Markdown
     * extension restriction. The returned URI remains within the persisted vault tree grant.
     */
    UploadDocument resolveUploadDocument(String relativePath) throws WorkspaceException {
        Access access = requireAccess(false);
        String safePath = validateRelativePath(relativePath, false);
        Doc doc = resolve(access, safePath);
        if (doc.isDirectory()) {
            throw new WorkspaceException("NOT_FILE");
        }
        return new UploadDocument(documentUri(access, doc.id), doc.name);
    }

    /** Streams a user-requested download into the selected vault's root directory. */
    String saveDownloadedFileAtRoot(String requestedName, String mimeType, InputStream input)
            throws WorkspaceException {
        if (input == null) throw new WorkspaceException("IO_ERROR");
        Access access = requireAccess(true);
        Doc root = resolve(access, "");
        if (!isWritableDirectory(access, root)) {
            throw new WorkspaceException("READ_ONLY");
        }
        String baseName = validateDownloadName(requestedName);
        String fileName = uniqueDownloadName(access, root.id, baseName);
        String safeMimeType = mimeType == null || mimeType.trim().isEmpty()
                ? "application/octet-stream" : mimeType.trim();
        Uri created = null;
        long written = 0L;
        try {
            created = DocumentsContract.createDocument(resolver, documentUri(access, root.id), safeMimeType, fileName);
            if (created == null) throw new WorkspaceException("UNSUPPORTED_PROVIDER");
            try (OutputStream output = resolver.openOutputStream(created, "w")) {
                if (output == null) throw new IOException("No output stream");
                byte[] buffer = new byte[32 * 1024];
                int count;
                while ((count = input.read(buffer)) >= 0) {
                    if (count == 0) continue;
                    written += count;
                    if (written > DOWNLOAD_HARD_LIMIT) throw new WorkspaceException("FILE_TOO_LARGE");
                    output.write(buffer, 0, count);
                }
                output.flush();
            }
            Doc saved = queryDocument(access, DocumentsContract.getDocumentId(created));
            return saved.name;
        } catch (WorkspaceException e) {
            deletePartialDownload(created);
            throw e;
        } catch (SecurityException e) {
            deletePartialDownload(created);
            throw new WorkspaceException("READ_ONLY", e);
        } catch (IOException | RuntimeException e) {
            deletePartialDownload(created);
            throw new WorkspaceException("IO_ERROR", e);
        }
    }

    JSONObject createMarkdown(String parentPath, String fileName, String initialContent)
            throws WorkspaceException {
        Access access = requireAccess(true);
        String safeParent = validateRelativePath(parentPath, true);
        String safeName = validateMarkdownName(fileName, true, null);
        byte[] content = utf8Bytes(initialContent == null ? "" : initialContent);
        if (content.length > WRITE_HARD_LIMIT) {
            throw new WorkspaceException("FILE_TOO_LARGE");
        }
        Doc parent = resolve(access, safeParent);
        if (!parent.isDirectory()) {
            throw new WorkspaceException("NOT_DIRECTORY");
        }
        ensureNoDuplicate(access, parent.id, safeName, null);
        Uri parentUri = documentUri(access, parent.id);
        Uri created;
        try {
            try {
                created = DocumentsContract.createDocument(resolver, parentUri, "text/markdown", safeName);
            } catch (java.io.FileNotFoundException | IllegalArgumentException unsupportedMarkdownMime) {
                created = DocumentsContract.createDocument(resolver, parentUri, "text/plain", safeName);
            }
            if (created == null) {
                created = DocumentsContract.createDocument(resolver, parentUri, "text/plain", safeName);
            }
            if (created == null) {
                throw new WorkspaceException("UNSUPPORTED_PROVIDER");
            }
            try (OutputStream output = resolver.openOutputStream(created, "rwt")) {
                if (output == null) {
                    throw new IOException("No output stream");
                }
                output.write(content);
                output.flush();
            }
        } catch (WorkspaceException e) {
            throw e;
        } catch (SecurityException e) {
            throw new WorkspaceException("READ_ONLY", e);
        } catch (IOException e) {
            throw new WorkspaceException("IO_ERROR", e);
        } catch (RuntimeException e) {
            throw new WorkspaceException("UNSUPPORTED_PROVIDER", e);
        }
        String path = joinPath(safeParent, safeName);
        Doc doc = resolve(access, path);
        JSONObject result = toMetadata(doc, path, access.writable);
        put(result, "version", versionFor(path, doc.size, doc.modified));
        return result;
    }

    JSONObject writeMarkdown(String relativePath, String content, String expectedVersion)
            throws WorkspaceException {
        Access access = requireAccess(true);
        String safePath = validateRelativePath(relativePath, false);
        requireMarkdownPath(safePath);
        byte[] bytes = utf8Bytes(content == null ? "" : content);
        if (bytes.length > WRITE_HARD_LIMIT) {
            throw new WorkspaceException("FILE_TOO_LARGE");
        }
        Doc doc = resolve(access, safePath);
        if (doc.isDirectory()) {
            throw new WorkspaceException("NOT_MARKDOWN");
        }
        String currentVersion = versionFor(safePath, doc.size, doc.modified);
        boolean force = expectedVersion != null && expectedVersion.startsWith("force:");
        String suppliedVersion = force ? expectedVersion.substring("force:".length()) : expectedVersion;
        if (suppliedVersion == null || !currentVersion.equals(suppliedVersion)) {
            JSONObject details = new JSONObject();
            put(details, "currentVersion", currentVersion);
            throw new WorkspaceException("CONFLICT", details);
        }
        Uri uri = documentUri(access, doc.id);
        try (OutputStream output = resolver.openOutputStream(uri, "rwt")) {
            if (output == null) {
                throw new IOException("No output stream");
            }
            output.write(bytes);
            output.flush();
        } catch (SecurityException e) {
            throw new WorkspaceException("READ_ONLY", e);
        } catch (IOException e) {
            throw new WorkspaceException("IO_ERROR", e);
        }
        Doc updated = resolve(access, safePath);
        JSONObject result = toMetadata(updated, safePath, access.writable);
        put(result, "version", versionFor(safePath, updated.size, updated.modified));
        return result;
    }

    JSONObject createDirectory(String parentPath, String directoryName) throws WorkspaceException {
        Access access = requireAccess(true);
        String safeParent = validateRelativePath(parentPath, true);
        String safeName = validateName(directoryName);
        Doc parent = resolve(access, safeParent);
        if (!parent.isDirectory()) {
            throw new WorkspaceException("NOT_DIRECTORY");
        }
        ensureNoDuplicate(access, parent.id, safeName, null);
        try {
            Uri created = DocumentsContract.createDocument(resolver, documentUri(access, parent.id),
                    DocumentsContract.Document.MIME_TYPE_DIR, safeName);
            if (created == null) {
                throw new WorkspaceException("UNSUPPORTED_PROVIDER");
            }
        } catch (WorkspaceException e) {
            throw e;
        } catch (SecurityException e) {
            throw new WorkspaceException("READ_ONLY", e);
        } catch (IOException e) {
            throw new WorkspaceException("IO_ERROR", e);
        } catch (RuntimeException e) {
            throw new WorkspaceException("UNSUPPORTED_PROVIDER", e);
        }
        String path = joinPath(safeParent, safeName);
        return toMetadata(resolve(access, path), path, access.writable);
    }

    JSONObject renameEntry(String relativePath, String requestedName) throws WorkspaceException {
        Access access = requireAccess(true);
        String safePath = validateRelativePath(relativePath, false);
        Doc doc = resolve(access, safePath);
        if (!doc.isDirectory() && !isMarkdownName(doc.name)) {
            throw new WorkspaceException("NOT_MARKDOWN");
        }
        String newName = doc.isDirectory()
                ? validateName(requestedName)
                : validateMarkdownName(requestedName, false, extensionOf(doc.name));
        String parentPath = parentPath(safePath);
        Doc parent = resolve(access, parentPath);
        ensureNoDuplicate(access, parent.id, newName, doc.id);
        Uri renamed;
        try {
            renamed = DocumentsContract.renameDocument(resolver, documentUri(access, doc.id), newName);
            if (renamed == null) {
                throw new WorkspaceException("UNSUPPORTED_PROVIDER");
            }
        } catch (WorkspaceException e) {
            throw e;
        } catch (SecurityException e) {
            throw new WorkspaceException("READ_ONLY", e);
        } catch (IOException e) {
            throw new WorkspaceException("IO_ERROR", e);
        } catch (RuntimeException e) {
            throw new WorkspaceException("UNSUPPORTED_PROVIDER", e);
        }
        String newPath = joinPath(parentPath, newName);
        return toMetadata(resolve(access, newPath), newPath, access.writable);
    }

    JSONObject validateDirectoryPath(String targetDirectoryRelativePath) throws WorkspaceException {
        Access access = requireAccess(true);
        if (targetDirectoryRelativePath == null || targetDirectoryRelativePath.trim().isEmpty()) {
            throw new WorkspaceException("INVALID_PATH");
        }
        String safePath = normalizeMoveTargetPath(targetDirectoryRelativePath);
        Doc directory;
        try {
            directory = resolve(access, safePath);
        } catch (WorkspaceException e) {
            if ("NOT_FOUND".equals(e.code)) {
                throw new WorkspaceException("FOLDER_NOT_FOUND");
            }
            throw e;
        }
        if (!directory.isDirectory()) {
            throw new WorkspaceException("NOT_DIRECTORY");
        }
        if (!isWritableDirectory(access, directory)) {
            throw new WorkspaceException("DIRECTORY_READ_ONLY");
        }
        JSONObject result = new JSONObject();
        put(result, "relativePath", safePath);
        put(result, "displayPath", safePath.isEmpty() ? "/" : "/" + safePath);
        put(result, "writable", true);
        return result;
    }

    JSONObject listDirectories() throws WorkspaceException {
        Access access = requireAccess(false);
        JSONArray directories = new JSONArray();
        JSONObject root = new JSONObject();
        put(root, "relativePath", "");
        put(root, "name", "/");
        directories.put(root);
        ArrayDeque<Node> queue = new ArrayDeque<>();
        queue.add(new Node(access.rootDocumentId, "", 0));
        int scanned = 0;
        while (!queue.isEmpty() && directories.length() < DIRECTORY_TOTAL_WARNING) {
            if (Thread.currentThread().isInterrupted()) {
                throw new WorkspaceException("CANCELED");
            }
            Node node = queue.removeFirst();
            if (node.depth >= MAX_DEPTH) {
                continue;
            }
            for (Doc child : queryChildren(access, node.documentId, 0, DIRECTORY_TOTAL_WARNING + 1)) {
                if (++scanned > SEARCH_SCAN_LIMIT) {
                    JSONObject result = new JSONObject();
                    put(result, "items", directories);
                    put(result, "truncated", true);
                    return result;
                }
                if (!child.isDirectory() || isObsidianName(child.name) || isGitName(child.name)) {
                    continue;
                }
                String path = joinPath(node.relativePath, child.name);
                JSONObject item = new JSONObject();
                put(item, "relativePath", path);
                put(item, "name", child.name);
                directories.put(item);
                queue.addLast(new Node(child.id, path, node.depth + 1));
            }
        }
        JSONObject result = new JSONObject();
        put(result, "items", directories);
        put(result, "truncated", !queue.isEmpty());
        return result;
    }

    JSONObject moveEntry(String sourceRelativePath, String targetDirectoryRelativePath,
                         String expectedVersion) throws WorkspaceException {
        Access access = requireAccess(true);
        String sourcePath = validateRelativePath(sourceRelativePath, false);
        String targetPath = normalizeMoveTargetPath(targetDirectoryRelativePath);
        Doc source = resolve(access, sourcePath);
        if (!source.isDirectory() && !isMarkdownName(source.name)) {
            throw new WorkspaceException("NOT_MARKDOWN");
        }
        Doc sourceParent = resolve(access, parentPath(sourcePath));
        Doc target = resolve(access, targetPath);
        if (!target.isDirectory()) {
            throw new WorkspaceException("NOT_DIRECTORY");
        }
        if (!isWritableDirectory(access, target)) {
            throw new WorkspaceException("DIRECTORY_READ_ONLY");
        }
        if (source.isDirectory()
                && (targetPath.equals(sourcePath) || targetPath.startsWith(sourcePath + "/"))) {
            throw new WorkspaceException("INVALID_MOVE");
        }
        if (targetPath.equals(parentPath(sourcePath))) {
            throw new WorkspaceException("SAME_DIRECTORY");
        }
        if (!source.isDirectory()) {
            String currentVersion = versionFor(sourcePath, source.size, source.modified);
            if (expectedVersion != null && !expectedVersion.trim().isEmpty()
                    && !currentVersion.equals(expectedVersion)) {
                JSONObject details = new JSONObject();
                put(details, "currentVersion", currentVersion);
                throw new WorkspaceException("CONFLICT", details);
            }
        }
        ensureNoDuplicate(access, target.id, source.name, null);
        String newPath = joinPath(targetPath, source.name);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            try {
                Uri moved = DocumentsContract.moveDocument(resolver, documentUri(access, source.id),
                        documentUri(access, sourceParent.id), documentUri(access, target.id));
                if (moved != null) {
                    Doc movedDoc = resolve(access, newPath);
                    JSONObject result = toMetadata(movedDoc, newPath, access.writable);
                    put(result, "moved", true);
                    put(result, "fallback", false);
                    put(result, "oldRelativePath", sourcePath);
                    put(result, "newRelativePath", newPath);
                    if (!movedDoc.isDirectory()) {
                        put(result, "version", versionFor(newPath, movedDoc.size, movedDoc.modified));
                    }
                    return result;
                }
            } catch (SecurityException e) {
                throw new WorkspaceException("READ_ONLY", e);
            } catch (IOException | RuntimeException ignored) {
                // A provider may advertise move incompletely. Markdown files use the safe fallback below.
            }
        }
        if (source.isDirectory()) {
            throw new WorkspaceException("UNSUPPORTED_PROVIDER");
        }
        return copyThenDeleteForMove(access, source, sourcePath, target, targetPath);
    }

    private JSONObject copyThenDeleteForMove(Access access, Doc source, String sourcePath,
                                              Doc target, String targetPath)
            throws WorkspaceException {
        if (source.size > MARKDOWN_HARD_LIMIT) {
            throw new WorkspaceException("FILE_TOO_LARGE");
        }
        Uri created = null;
        long copied = 0L;
        try {
            created = DocumentsContract.createDocument(resolver, documentUri(access, target.id),
                    "text/markdown", source.name);
            if (created == null) {
                created = DocumentsContract.createDocument(resolver, documentUri(access, target.id),
                        "text/plain", source.name);
            }
            if (created == null) {
                throw new WorkspaceException("UNSUPPORTED_PROVIDER");
            }
            try (InputStream input = resolver.openInputStream(documentUri(access, source.id));
                 OutputStream output = resolver.openOutputStream(created, "rwt")) {
                if (input == null || output == null) {
                    throw new IOException("Provider stream unavailable");
                }
                byte[] buffer = new byte[16 * 1024];
                int count;
                while ((count = input.read(buffer)) >= 0) {
                    if (Thread.currentThread().isInterrupted()) {
                        throw new WorkspaceException("CANCELED");
                    }
                    copied += count;
                    if (copied > MARKDOWN_HARD_LIMIT) {
                        throw new WorkspaceException("FILE_TOO_LARGE");
                    }
                    output.write(buffer, 0, count);
                }
                output.flush();
            }
            String newPath = joinPath(targetPath, source.name);
            Doc copiedDoc = resolve(access, newPath);
            if (copiedDoc.size != copied) {
                throw new IOException("Copied size verification failed");
            }
            boolean sourceDeleted;
            try {
                sourceDeleted = DocumentsContract.deleteDocument(resolver, documentUri(access, source.id));
            } catch (IOException | RuntimeException sourceDeleteFailure) {
                sourceDeleted = false;
            }
            if (!sourceDeleted) {
                JSONObject result = toMetadata(copiedDoc, newPath, access.writable);
                put(result, "moved", false);
                put(result, "copied", true);
                put(result, "sourceRetained", true);
                put(result, "fallback", true);
                put(result, "oldRelativePath", sourcePath);
                put(result, "newRelativePath", newPath);
                put(result, "warning", "SOURCE_DELETE_FAILED");
                return result;
            }
            JSONObject result = toMetadata(copiedDoc, newPath, access.writable);
            put(result, "moved", true);
            put(result, "fallback", true);
            put(result, "oldRelativePath", sourcePath);
            put(result, "newRelativePath", newPath);
            put(result, "version", versionFor(newPath, copiedDoc.size, copiedDoc.modified));
            return result;
        } catch (WorkspaceException e) {
            cleanupIncompleteMove(created);
            throw e;
        } catch (SecurityException e) {
            cleanupIncompleteMove(created);
            throw new WorkspaceException("READ_ONLY", e);
        } catch (IOException | RuntimeException e) {
            cleanupIncompleteMove(created);
            throw new WorkspaceException("IO_ERROR", e);
        }
    }

    private void cleanupIncompleteMove(Uri created) {
        if (created == null) {
            return;
        }
        try {
            DocumentsContract.deleteDocument(resolver, created);
        } catch (Exception ignored) {
            // The source is always retained unless the verified copy completed first.
        }
    }

    JSONObject deleteEntry(String relativePath) throws WorkspaceException {
        Access access = requireAccess(true);
        String safePath = validateRelativePath(relativePath, false);
        Doc doc = resolve(access, safePath);
        if (!doc.isDirectory() && !isMarkdownName(doc.name)) {
            throw new WorkspaceException("NOT_MARKDOWN");
        }
        if (doc.isDirectory() && !queryChildren(access, doc.id, 0, 1).isEmpty()) {
            JSONObject details = new JSONObject();
            put(details, "reason", "NON_EMPTY_DIRECTORY");
            throw new WorkspaceException("UNSUPPORTED_PROVIDER", details);
        }
        try {
            if (!DocumentsContract.deleteDocument(resolver, documentUri(access, doc.id))) {
                throw new WorkspaceException("UNSUPPORTED_PROVIDER");
            }
        } catch (WorkspaceException e) {
            throw e;
        } catch (SecurityException e) {
            throw new WorkspaceException("READ_ONLY", e);
        } catch (IOException e) {
            throw new WorkspaceException("IO_ERROR", e);
        } catch (RuntimeException e) {
            throw new WorkspaceException("UNSUPPORTED_PROVIDER", e);
        }
        JSONObject result = new JSONObject();
        put(result, "deleted", true);
        put(result, "parentPath", parentPath(safePath));
        return result;
    }

    JSONObject searchFileNames(String query) throws WorkspaceException {
        Access access = requireAccess(false);
        String needle = normalizeSearchValue(query);
        if (needle.codePointCount(0, needle.length()) > NAME_MAX_CODE_POINTS) {
            throw new WorkspaceException("INVALID_NAME");
        }
        JSONArray matches = new JSONArray();
        if (needle.isEmpty()) {
            JSONObject empty = new JSONObject();
            put(empty, "items", matches);
            put(empty, "truncated", false);
            return empty;
        }
        int resultLimit = needle.codePointCount(0, needle.length()) == 1
                ? 50 : SEARCH_RESULT_LIMIT;
        List<SearchMatch> candidates = new ArrayList<>();
        ArrayDeque<Node> stack = new ArrayDeque<>();
        stack.push(new Node(access.rootDocumentId, "", 0));
        int scanned = 0;
        boolean truncated = false;
        while (!stack.isEmpty()) {
            if (Thread.currentThread().isInterrupted()) {
                throw new WorkspaceException("CANCELED");
            }
            Node node = stack.pop();
            if (node.depth >= MAX_DEPTH) {
                continue;
            }
            List<Doc> children = queryChildren(access, node.documentId, 0, DIRECTORY_TOTAL_WARNING + 1);
            for (Doc child : children) {
                if (++scanned > SEARCH_SCAN_LIMIT) {
                    truncated = true;
                    stack.clear();
                    break;
                }
                if (isObsidianName(child.name)) {
                    continue;
                }
                String path = joinPath(node.relativePath, child.name);
                if (child.isDirectory()) {
                    stack.push(new Node(child.id, path, node.depth + 1));
                } else if (isMarkdownName(child.name)) {
                    String normalizedName = normalizeSearchValue(child.name);
                    String normalizedPath = normalizeSearchValue(path);
                    int score = scoreSearchMatch(needle, normalizedName, normalizedPath);
                    if (score > 0) {
                        candidates.add(new SearchMatch(child, path, normalizedName, score));
                    }
                }
            }
        }
        Collections.sort(candidates, (left, right) -> {
            int scoreOrder = Integer.compare(right.score, left.score);
            if (scoreOrder != 0) return scoreOrder;
            int lengthOrder = Integer.compare(
                    left.normalizedName.codePointCount(0, left.normalizedName.length()),
                    right.normalizedName.codePointCount(0, right.normalizedName.length()));
            if (lengthOrder != 0) return lengthOrder;
            int depthOrder = Integer.compare(pathDepth(left.path), pathDepth(right.path));
            if (depthOrder != 0) return depthOrder;
            int nameOrder = left.normalizedName.compareTo(right.normalizedName);
            if (nameOrder != 0) return nameOrder;
            return left.path.compareTo(right.path);
        });
        if (candidates.size() > resultLimit) {
            truncated = true;
        }
        for (int i = 0; i < Math.min(resultLimit, candidates.size()); i++) {
            SearchMatch match = candidates.get(i);
            matches.put(toMetadata(match.doc, match.path, access.writable));
        }
        JSONObject result = new JSONObject();
        put(result, "items", matches);
        put(result, "truncated", truncated);
        put(result, "scanned", scanned);
        return result;
    }

    private static String normalizeSearchValue(String value) {
        String normalized = Normalizer.normalize(value == null ? "" : value, Normalizer.Form.NFKC)
                .toLowerCase(Locale.ROOT)
                .trim();
        return normalized.replaceAll("\\s+", " ");
    }

    private static int scoreSearchMatch(String needle, String name, String path) {
        if (name.equals(needle)) return 1000;
        if (name.startsWith(needle)) return 800;
        if (name.contains(needle)) return 600;
        if (path.contains(needle)) return 400;
        if (isCodePointSubsequence(needle, name) || isCodePointSubsequence(needle, path)) return 200;
        int common = countCommonCodePoints(needle, path);
        return common <= 0 ? 0 : common * 10;
    }

    private static boolean isCodePointSubsequence(String needle, String candidate) {
        int needleIndex = 0;
        int candidateIndex = 0;
        while (needleIndex < needle.length() && candidateIndex < candidate.length()) {
            int expected = needle.codePointAt(needleIndex);
            int actual = candidate.codePointAt(candidateIndex);
            candidateIndex += Character.charCount(actual);
            if (expected == actual) {
                needleIndex += Character.charCount(expected);
            }
        }
        return needleIndex == needle.length();
    }

    private static int countCommonCodePoints(String needle, String candidate) {
        Set<Integer> candidatePoints = new HashSet<>();
        candidate.codePoints().filter(point -> !Character.isWhitespace(point))
                .forEach(candidatePoints::add);
        Set<Integer> common = new HashSet<>();
        needle.codePoints().filter(point -> !Character.isWhitespace(point))
                .filter(candidatePoints::contains).forEach(common::add);
        return common.size();
    }

    private static int pathDepth(String path) {
        int depth = 0;
        for (int i = 0; i < path.length(); i++) {
            if (path.charAt(i) == '/') depth++;
        }
        return depth;
    }

    private Access requireAccess(boolean write) throws WorkspaceException {
        String stored = preferences.getString(KEY_TREE_URI, null);
        if (stored == null || stored.trim().isEmpty()) {
            throw new WorkspaceException("NO_VAULT");
        }
        Uri treeUri;
        try {
            treeUri = Uri.parse(stored);
        } catch (RuntimeException e) {
            clearStoredVault();
            throw new WorkspaceException("PERMISSION_REVOKED", e);
        }
        boolean read = false;
        boolean writable = false;
        for (UriPermission permission : resolver.getPersistedUriPermissions()) {
            if (treeUri.equals(permission.getUri())) {
                read = permission.isReadPermission();
                writable = permission.isWritePermission();
                break;
            }
        }
        if (!read) {
            clearStoredVault();
            throw new WorkspaceException("PERMISSION_REVOKED");
        }
        if (write && !writable) {
            throw new WorkspaceException("READ_ONLY");
        }
        try {
            return new Access(treeUri, DocumentsContract.getTreeDocumentId(treeUri), writable);
        } catch (RuntimeException e) {
            clearStoredVault();
            throw new WorkspaceException("PERMISSION_REVOKED", e);
        }
    }

    private Doc resolve(Access access, String safePath) throws WorkspaceException {
        if (safePath.isEmpty()) {
            return queryDocument(access, access.rootDocumentId);
        }
        String currentId = access.rootDocumentId;
        Doc current = null;
        for (String segment : safePath.split("/", -1)) {
            current = findChild(access, currentId, segment);
            if (current == null) {
                throw new WorkspaceException("NOT_FOUND");
            }
            currentId = current.id;
        }
        return current;
    }

    private Doc findChild(Access access, String parentDocumentId, String displayName)
            throws WorkspaceException {
        for (Doc child : queryChildren(access, parentDocumentId, 0, DIRECTORY_TOTAL_WARNING + 1)) {
            if (child.name.equals(displayName)) {
                return child;
            }
        }
        return null;
    }

    private void ensureNoDuplicate(Access access, String parentDocumentId, String name, String ignoredId)
            throws WorkspaceException {
        for (Doc child : queryChildren(access, parentDocumentId, 0, DIRECTORY_TOTAL_WARNING + 1)) {
            if ((ignoredId == null || !ignoredId.equals(child.id)) && child.name.equalsIgnoreCase(name)) {
                throw new WorkspaceException("ALREADY_EXISTS");
            }
        }
    }

    private String uniqueDownloadName(Access access, String parentDocumentId, String baseName)
            throws WorkspaceException {
        String stem = baseName;
        String extension = "";
        int dot = baseName.lastIndexOf('.');
        if (dot > 0 && dot < baseName.length() - 1) {
            stem = baseName.substring(0, dot);
            extension = baseName.substring(dot);
        }
        for (int index = 0; index < 10_000; index++) {
            String candidate = index == 0 ? baseName : stem + " (" + index + ")" + extension;
            if (candidate.codePointCount(0, candidate.length()) > NAME_MAX_CODE_POINTS) {
                throw new WorkspaceException("INVALID_NAME");
            }
            if (findChild(access, parentDocumentId, candidate) == null) {
                return candidate;
            }
        }
        throw new WorkspaceException("ALREADY_EXISTS");
    }

    private static String validateDownloadName(String value) throws WorkspaceException {
        String name = value == null ? "" : value.trim();
        int slash = Math.max(name.lastIndexOf('/'), name.lastIndexOf('\\'));
        if (slash >= 0) name = slash + 1 < name.length() ? name.substring(slash + 1) : "";
        StringBuilder cleaned = new StringBuilder();
        for (int i = 0; i < name.length(); i++) {
            char c = name.charAt(i);
            if (Character.isISOControl(c) || c == '/' || c == '\\' || c == ':' || c == '*'
                    || c == '?' || c == '"' || c == '<' || c == '>' || c == '|') {
                cleaned.append('_');
            } else {
                cleaned.append(c);
            }
        }
        String result = cleaned.toString().trim();
        if (result.isEmpty() || ".".equals(result) || "..".equals(result)) result = "download";
        if (result.codePointCount(0, result.length()) > NAME_MAX_CODE_POINTS) {
            throw new WorkspaceException("INVALID_NAME");
        }
        return result;
    }

    private void deletePartialDownload(Uri uri) {
        if (uri == null) return;
        try {
            DocumentsContract.deleteDocument(resolver, uri);
        } catch (IOException | RuntimeException ignored) {
            // The provider may retain an incomplete artifact if it cannot delete it.
        }
    }

    private Doc queryDocument(Access access, String documentId) throws WorkspaceException {
        Uri uri = documentUri(access, documentId);
        try (Cursor cursor = resolver.query(uri, DOCUMENT_PROJECTION, null, null, null)) {
            if (cursor == null || !cursor.moveToFirst()) {
                throw new WorkspaceException("NOT_FOUND");
            }
            return readDoc(cursor);
        } catch (WorkspaceException e) {
            throw e;
        } catch (SecurityException e) {
            throw new WorkspaceException("PERMISSION_REVOKED", e);
        } catch (RuntimeException e) {
            throw new WorkspaceException("IO_ERROR", e);
        }
    }

    private List<Doc> queryChildren(Access access, String parentDocumentId, int offset, int limit)
            throws WorkspaceException {
        Uri childrenUri;
        try {
            childrenUri = DocumentsContract.buildChildDocumentsUriUsingTree(access.treeUri, parentDocumentId);
        } catch (RuntimeException e) {
            throw new WorkspaceException("UNSUPPORTED_PROVIDER", e);
        }
        ArrayList<Doc> result = new ArrayList<>();
        int skipped = 0;
        try (Cursor cursor = resolver.query(childrenUri, DOCUMENT_PROJECTION, null, null, null)) {
            if (cursor == null) {
                throw new WorkspaceException("IO_ERROR");
            }
            while (cursor.moveToNext()) {
                if (Thread.currentThread().isInterrupted()) {
                    throw new WorkspaceException("CANCELED");
                }
                if (skipped < offset) {
                    skipped++;
                    continue;
                }
                result.add(readDoc(cursor));
                if (result.size() >= limit) {
                    break;
                }
            }
            return result;
        } catch (WorkspaceException e) {
            throw e;
        } catch (SecurityException e) {
            throw new WorkspaceException("PERMISSION_REVOKED", e);
        } catch (RuntimeException e) {
            throw new WorkspaceException("IO_ERROR", e);
        }
    }

    private Doc readDoc(Cursor cursor) {
        String id = cursor.getString(0);
        String name = cursor.getString(1);
        String mime = cursor.getString(2);
        long modified = cursor.isNull(3) ? 0L : cursor.getLong(3);
        long size = cursor.isNull(4) ? 0L : cursor.getLong(4);
        int flags = cursor.isNull(5) ? 0 : cursor.getInt(5);
        return new Doc(id, name, mime, modified, size, flags);
    }

    private Uri documentUri(Access access, String documentId) throws WorkspaceException {
        try {
            return DocumentsContract.buildDocumentUriUsingTree(access.treeUri, documentId);
        } catch (RuntimeException e) {
            throw new WorkspaceException("UNSUPPORTED_PROVIDER", e);
        }
    }

    private JSONObject toMetadata(Doc doc, String relativePath, boolean vaultWritable) {
        JSONObject metadata = new JSONObject();
        String type = doc.isDirectory() ? "directory" : isMarkdownName(doc.name) ? "markdown" : "attachment";
        boolean readable = doc.isDirectory() || "markdown".equals(type);
        boolean writable = vaultWritable && !"attachment".equals(type)
                && ((doc.flags & DocumentsContract.Document.FLAG_SUPPORTS_WRITE) != 0
                || (doc.isDirectory()
                && (doc.flags & DocumentsContract.Document.FLAG_DIR_SUPPORTS_CREATE) != 0));
        put(metadata, "name", doc.name);
        put(metadata, "relativePath", relativePath);
        put(metadata, "type", type);
        if (!doc.isDirectory()) {
            put(metadata, "size", doc.size);
        }
        put(metadata, "modified", doc.modified);
        put(metadata, "readable", readable);
        put(metadata, "writable", writable);
        if (doc.isDirectory()) {
            put(metadata, "hasChildren", true);
        }
        return metadata;
    }

    static String validateRelativePath(String value, boolean allowEmpty) throws WorkspaceException {
        String path = value == null ? "" : value.trim();
        if (path.isEmpty()) {
            if (allowEmpty) {
                return "";
            }
            throw new WorkspaceException("INVALID_PATH");
        }
        if (path.getBytes(StandardCharsets.UTF_8).length > PATH_MAX_UTF8_BYTES
                || path.startsWith("/") || path.contains("\\") || containsControl(path)
                || containsEncodedOctet(path)) {
            throw new WorkspaceException("INVALID_PATH");
        }
        String lower = path.toLowerCase(Locale.ROOT);
        if (lower.startsWith("content:") || lower.startsWith("file:")
                || lower.contains("/storage/") || lower.equals("storage")
                || lower.equals("android/data") || lower.startsWith("android/data/")
                || lower.equals("android/obb") || lower.startsWith("android/obb/")) {
            throw new WorkspaceException("INVALID_PATH");
        }
        String[] segments = path.split("/", -1);
        if (segments.length > MAX_DEPTH) {
            throw new WorkspaceException("INVALID_PATH");
        }
        for (String segment : segments) {
            if (segment.isEmpty() || ".".equals(segment) || "..".equals(segment)
                    || isObsidianName(segment) || containsControl(segment)) {
                throw new WorkspaceException("INVALID_PATH");
            }
        }
        return path;
    }

    private static String normalizeMoveTargetPath(String value) throws WorkspaceException {
        String path = Normalizer.normalize(value == null ? "" : value.trim(), Normalizer.Form.NFKC);
        if ("/".equals(path)) {
            return "";
        }
        if (path.startsWith("/")) {
            path = path.substring(1);
        }
        if (path.isEmpty()) {
            return "";
        }
        if (path.indexOf('~') >= 0 || path.indexOf('$') >= 0
                || path.indexOf('%') >= 0 || path.indexOf('*') >= 0 || path.indexOf('?') >= 0
                || path.indexOf('[') >= 0 || path.indexOf(']') >= 0 || path.indexOf(':') >= 0) {
            throw new WorkspaceException("INVALID_PATH");
        }
        String safePath = validateRelativePath(path, true);
        String lower = safePath.toLowerCase(Locale.ROOT);
        if (lower.startsWith("storage/") || lower.startsWith("data/data/")
                || lower.startsWith("data/user/") || lower.startsWith("data/local/")
                || lower.startsWith("mnt/") || lower.equals("sdcard") || lower.startsWith("sdcard/")) {
            throw new WorkspaceException("INVALID_PATH");
        }
        for (String segment : safePath.split("/", -1)) {
            if (segment.trim().isEmpty() || segment.codePointCount(0, segment.length()) > NAME_MAX_CODE_POINTS
                    || isGitName(segment)) {
                throw new WorkspaceException("INVALID_PATH");
            }
        }
        return safePath;
    }

    private static boolean isWritableDirectory(Access access, Doc directory) {
        return access.writable && directory.isDirectory()
                && ((directory.flags & DocumentsContract.Document.FLAG_SUPPORTS_WRITE) != 0
                || (directory.flags & DocumentsContract.Document.FLAG_DIR_SUPPORTS_CREATE) != 0);
    }

    private static String validateName(String value) throws WorkspaceException {
        String name = value == null ? "" : value.trim();
        if (name.isEmpty() || ".".equals(name) || "..".equals(name)
                || name.startsWith(".") || isObsidianName(name)
                || name.codePointCount(0, name.length()) > NAME_MAX_CODE_POINTS
                || containsControl(name) || containsInvalidNameCharacter(name)) {
            throw new WorkspaceException("INVALID_NAME");
        }
        return name;
    }

    private static String validateMarkdownName(String value, boolean appendExtension, String preservedExtension)
            throws WorkspaceException {
        String name = validateName(value);
        if (isMarkdownName(name)) {
            return name;
        }
        if (preservedExtension != null) {
            if (name.lastIndexOf('.') >= 0) {
                throw new WorkspaceException("NOT_MARKDOWN");
            }
            return validateName(name + preservedExtension);
        }
        if (appendExtension) {
            return validateName(name + ".md");
        }
        throw new WorkspaceException("NOT_MARKDOWN");
    }

    private static void requireMarkdownPath(String path) throws WorkspaceException {
        if (!isMarkdownName(path)) {
            throw new WorkspaceException("NOT_MARKDOWN");
        }
    }

    private static boolean isMarkdownName(String name) {
        String lower = name == null ? "" : name.toLowerCase(Locale.ROOT);
        return lower.endsWith(".md") || lower.endsWith(".markdown");
    }

    private static String extensionOf(String name) {
        String lower = name.toLowerCase(Locale.ROOT);
        return lower.endsWith(".markdown") ? name.substring(name.length() - 9) : name.substring(name.length() - 3);
    }

    private static boolean isObsidianName(String name) {
        return ".obsidian".equalsIgnoreCase(name == null ? "" : name.trim());
    }

    private static boolean isGitName(String name) {
        return ".git".equalsIgnoreCase(name == null ? "" : name.trim());
    }

    private static boolean isBrowserClipsName(String name) {
        return "browser_clips".equalsIgnoreCase(name == null ? "" : name.trim());
    }

    private static boolean containsInvalidNameCharacter(String value) {
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (c == '/' || c == '\\' || c == ':' || c == '*' || c == '?' || c == '"'
                    || c == '<' || c == '>' || c == '|') {
                return true;
            }
        }
        return false;
    }

    private static boolean containsControl(String value) {
        for (int i = 0; i < value.length(); i++) {
            if (Character.isISOControl(value.charAt(i))) {
                return true;
            }
        }
        return false;
    }

    private static boolean containsEncodedOctet(String value) {
        for (int i = 0; i + 2 < value.length(); i++) {
            if (value.charAt(i) == '%' && Character.digit(value.charAt(i + 1), 16) >= 0
                    && Character.digit(value.charAt(i + 2), 16) >= 0) {
                return true;
            }
        }
        return false;
    }

    private static String joinPath(String parent, String name) {
        return parent == null || parent.isEmpty() ? name : parent + "/" + name;
    }

    private static String parentPath(String path) {
        int slash = path.lastIndexOf('/');
        return slash < 0 ? "" : path.substring(0, slash);
    }

    private static byte[] utf8Bytes(String content) throws WorkspaceException {
        byte[] bytes = content.getBytes(StandardCharsets.UTF_8);
        if (bytes.length > WRITE_HARD_LIMIT) {
            throw new WorkspaceException("FILE_TOO_LARGE");
        }
        return bytes;
    }

    private static byte[] readAtMost(InputStream input, int limit) throws IOException {
        ByteArrayOutputStream output = new ByteArrayOutputStream(Math.min(limit, 64 * 1024));
        byte[] buffer = new byte[16 * 1024];
        int total = 0;
        while (total < limit) {
            int count = input.read(buffer, 0, Math.min(buffer.length, limit - total));
            if (count < 0) {
                break;
            }
            output.write(buffer, 0, count);
            total += count;
        }
        return output.toByteArray();
    }

    private static String versionFor(String relativePath, long size, long modified)
            throws WorkspaceException {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            digest.update(relativePath.getBytes(StandardCharsets.UTF_8));
            digest.update((byte) 0);
            digest.update(Long.toString(size).getBytes(StandardCharsets.UTF_8));
            digest.update((byte) 0);
            digest.update(Long.toString(modified).getBytes(StandardCharsets.UTF_8));
            StringBuilder hex = new StringBuilder(64);
            for (byte value : digest.digest()) {
                hex.append(String.format(Locale.ROOT, "%02x", value & 0xff));
            }
            return hex.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new WorkspaceException("UNKNOWN", e);
        }
    }

    private void clearStoredVault() {
        preferences.edit().remove(KEY_TREE_URI).remove(KEY_DISPLAY_NAME).apply();
    }

    private static void put(JSONObject object, String key, Object value) {
        try {
            object.put(key, value);
        } catch (JSONException ignored) {
            // Values produced by this repository are finite primitives/JSON containers.
        }
    }
}
