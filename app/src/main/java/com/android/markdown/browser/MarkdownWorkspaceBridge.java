package com.android.markdown.browser;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;

import org.json.JSONException;
import org.json.JSONObject;

import java.security.SecureRandom;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.regex.Pattern;

/** Minimal, explicit bridge exposed only to the local Markdown Workspace WebView. */
final class MarkdownWorkspaceBridge {
    interface Host {
        void launchVaultPicker(String requestId);
        void openWorkspaceExternalLink(String url);
        void openGitSyncApp();
        void completeWorkspaceLeave(String callbackToken);
    }

    private interface RepositoryCall {
        JSONObject run() throws Exception;
    }

    interface UploadDocumentCallback {
        void onResolved(VaultRepository.UploadDocument document);
        void onError(String code);
    }

    private static final Pattern REQUEST_ID_PATTERN = Pattern.compile("[A-Za-z0-9_-]{1,128}");
    private static final long DELETE_CONFIRMATION_TTL_MS = 60_000L;

    private static final class Confirmation {
        final String relativePath;
        final long expiresAt;

        Confirmation(String relativePath, long expiresAt) {
            this.relativePath = relativePath;
            this.expiresAt = expiresAt;
        }
    }

    private final WebView webView;
    private final VaultRepository repository;
    private final Host host;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final ExecutorService readExecutor = Executors.newFixedThreadPool(2);
    private final ExecutorService writeExecutor = Executors.newSingleThreadExecutor();
    private final Object lock = new Object();
    private final Set<String> inFlight = new HashSet<>();
    private final Map<String, FutureTask<Void>> tasks = new HashMap<>();
    private final Map<String, Confirmation> deleteConfirmations = new HashMap<>();
    private final SecureRandom secureRandom = new SecureRandom();
    private String pendingVaultRequestId;
    private String activeSearchRequestId;
    private boolean destroyed;

    MarkdownWorkspaceBridge(WebView webView, VaultRepository repository, Host host) {
        this.webView = webView;
        this.repository = repository;
        this.host = host;
    }

    @JavascriptInterface
    public void getWorkspaceState(String requestId) {
        submitRead(requestId, repository::getWorkspaceState);
    }

    @JavascriptInterface
    public void selectVault(String requestId) {
        if (!beginRequest(requestId)) {
            return;
        }
        synchronized (lock) {
            if (pendingVaultRequestId != null) {
                finishError(requestId, "BUSY", null);
                return;
            }
            pendingVaultRequestId = requestId;
        }
        mainHandler.post(() -> {
            if (!isAlive()) {
                finishWithoutCallback(requestId);
                return;
            }
            host.launchVaultPicker(requestId);
        });
    }

    void handleVaultPickerResult(String requestId, int resultCode, Intent data) {
        synchronized (lock) {
            if (requestId == null || !requestId.equals(pendingVaultRequestId)) {
                return;
            }
            pendingVaultRequestId = null;
        }
        if (resultCode != Activity.RESULT_OK || data == null || data.getData() == null) {
            finishError(requestId, "CANCELED", null);
            return;
        }
        Uri treeUri = data.getData();
        int flags = data.getFlags();
        submitExisting(requestId, true, () -> repository.persistSelectedTree(treeUri, flags));
    }

    @JavascriptInterface
    public void disconnectVault(String requestId) {
        submitWrite(requestId, repository::disconnectVault);
    }

    @JavascriptInterface
    public void listDirectory(String requestId, String relativePath, int offset) {
        submitRead(requestId, () -> repository.listDirectory(relativePath, offset));
    }

    @JavascriptInterface
    public void listDirectories(String requestId) {
        submitRead(requestId, repository::listDirectories);
    }

    @JavascriptInterface
    public void cancelDirectoryListing(String requestId, String listingRequestId) {
        if (!beginRequest(requestId)) {
            return;
        }
        if (listingRequestId == null || !REQUEST_ID_PATTERN.matcher(listingRequestId).matches()) {
            finishError(requestId, "INVALID_PATH", null);
            return;
        }
        cancelRequest(listingRequestId, true);
        JSONObject result = new JSONObject();
        put(result, "canceled", true);
        finishSuccess(requestId, result);
    }

    @JavascriptInterface
    public void validateDirectoryPath(String requestId, String targetDirectoryRelativePath) {
        submitRead(requestId, () -> repository.validateDirectoryPath(targetDirectoryRelativePath));
    }

    @JavascriptInterface
    public void readMarkdown(String requestId, String relativePath) {
        submitRead(requestId, () -> repository.readMarkdown(relativePath));
    }

    @JavascriptInterface
    public void createMarkdown(String requestId, String parentPath, String fileName, String initialContent) {
        submitWrite(requestId, () -> repository.createMarkdown(parentPath, fileName, initialContent));
    }

    @JavascriptInterface
    public void writeMarkdown(String requestId, String relativePath, String content, String expectedVersion) {
        submitWrite(requestId, () -> repository.writeMarkdown(relativePath, content, expectedVersion));
    }

    @JavascriptInterface
    public void createDirectory(String requestId, String parentPath, String directoryName) {
        submitWrite(requestId, () -> repository.createDirectory(parentPath, directoryName));
    }

    @JavascriptInterface
    public void renameEntry(String requestId, String relativePath, String newName) {
        submitWrite(requestId, () -> repository.renameEntry(relativePath, newName));
    }

    @JavascriptInterface
    public void moveEntry(String requestId, String sourceRelativePath,
                          String targetDirectoryRelativePath, String expectedVersion) {
        submitWrite(requestId, () -> repository.moveEntry(sourceRelativePath,
                targetDirectoryRelativePath, expectedVersion));
    }

    @JavascriptInterface
    public void deleteEntry(String requestId, String relativePath, String confirmationToken) {
        if (confirmationToken == null || confirmationToken.trim().isEmpty()) {
            if (!beginRequest(requestId)) {
                return;
            }
            String token = newConfirmationToken();
            synchronized (lock) {
                purgeExpiredConfirmationsLocked();
                deleteConfirmations.put(token,
                        new Confirmation(relativePath, System.currentTimeMillis() + DELETE_CONFIRMATION_TTL_MS));
            }
            JSONObject details = new JSONObject();
            put(details, "confirmationToken", token);
            put(details, "expiresInSeconds", 60);
            finishError(requestId, "CONFIRMATION_REQUIRED", details);
            return;
        }
        Confirmation confirmation;
        synchronized (lock) {
            purgeExpiredConfirmationsLocked();
            confirmation = deleteConfirmations.remove(confirmationToken);
        }
        if (confirmation == null || relativePath == null
                || !relativePath.equals(confirmation.relativePath)) {
            if (beginRequest(requestId)) {
                finishError(requestId, "CANCELED", null);
            }
            return;
        }
        submitWrite(requestId, () -> repository.deleteEntry(relativePath));
    }

    @JavascriptInterface
    public void searchFileNames(String requestId, String query) {
        if (!beginRequest(requestId)) {
            return;
        }
        String previous;
        synchronized (lock) {
            previous = activeSearchRequestId;
            activeSearchRequestId = requestId;
        }
        if (previous != null && !previous.equals(requestId)) {
            cancelRequest(previous, true);
        }
        submitExisting(requestId, false, () -> repository.searchFileNames(query));
    }

    @JavascriptInterface
    public void refreshEntry(String requestId, String relativePath) {
        submitRead(requestId, () -> repository.refreshEntry(relativePath));
    }

    @JavascriptInterface
    public void openExternalLink(String requestId, String url) {
        if (!beginRequest(requestId)) {
            return;
        }
        Uri uri;
        try {
            uri = Uri.parse(url == null ? "" : url.trim());
        } catch (RuntimeException e) {
            finishError(requestId, "INVALID_PATH", null);
            return;
        }
        String scheme = uri.getScheme();
        if (!("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme))) {
            finishError(requestId, "INVALID_PATH", null);
            return;
        }
        mainHandler.post(() -> {
            if (!isAlive()) {
                finishWithoutCallback(requestId);
                return;
            }
            host.openWorkspaceExternalLink(uri.toString());
            JSONObject result = new JSONObject();
            put(result, "opened", true);
            finishSuccess(requestId, result);
        });
    }

    @JavascriptInterface
    public void openGitSyncApp(String requestId) {
        if (!beginRequest(requestId)) return;
        mainHandler.post(() -> {
            if (!isAlive()) {
                finishWithoutCallback(requestId);
                return;
            }
            host.openGitSyncApp();
            JSONObject result = new JSONObject();
            put(result, "opened", true);
            finishSuccess(requestId, result);
        });
    }

    @JavascriptInterface
    public void completeWorkspaceLeave(String requestId, String callbackToken) {
        if (!beginRequest(requestId)) return;
        if (callbackToken == null || !callbackToken.matches("[A-Za-z0-9_]{1,64}")) {
            finishError(requestId, "INVALID_NAME", null);
            return;
        }
        mainHandler.post(() -> {
            if (!isAlive()) { finishWithoutCallback(requestId); return; }
            host.completeWorkspaceLeave(callbackToken);
            finishSuccess(requestId, new JSONObject());
        });
    }

    void sendTheme(BrowserPalette palette) {
        if (palette == null) {
            return;
        }
        String payload = palette.toWorkspaceJson();
        evaluate("window.MarkdownWorkspaceNative&&window.MarkdownWorkspaceNative.applyTheme(JSON.parse("
                + JSONObject.quote(payload) + "));");
    }

    void refreshWorkspace() {
        evaluate("window.MarkdownWorkspaceNative&&window.MarkdownWorkspaceNative.refreshWorkspace();");
    }

    void requestBack() {
        evaluate("window.MarkdownWorkspaceNative&&window.MarkdownWorkspaceNative.handleBack();");
    }

    void requestBeforeLeave(String callbackName) {
        String safeCallback = callbackName != null && callbackName.matches("[A-Za-z0-9_]{1,64}")
                ? callbackName : "";
        evaluate("window.MarkdownWorkspaceNative&&window.MarkdownWorkspaceNative.beforeNativeLeave('"
                + safeCallback + "');");
    }

    /** Resolves the selected vault file off the UI thread for a browser attachment request. */
    void resolveUploadDocument(String relativePath, UploadDocumentCallback callback) {
        if (callback == null) return;
        synchronized (lock) {
            if (destroyed) return;
        }
        try {
            readExecutor.execute(() -> {
                VaultRepository.UploadDocument document = null;
                String error = null;
                try {
                    document = repository.resolveUploadDocument(relativePath);
                } catch (VaultRepository.WorkspaceException e) {
                    error = e.code;
                } catch (RuntimeException e) {
                    error = "IO_ERROR";
                }
                VaultRepository.UploadDocument resolved = document;
                String failure = error;
                mainHandler.post(() -> {
                    if (!isAlive()) return;
                    if (resolved != null) callback.onResolved(resolved);
                    else callback.onError(failure == null ? "UNKNOWN" : failure);
                });
            });
        } catch (RuntimeException ignored) {
            mainHandler.post(() -> callback.onError("IO_ERROR"));
        }
    }

    String issueAiDeleteConfirmation(String relativePath) {
        String token = newConfirmationToken();
        synchronized (lock) {
            purgeExpiredConfirmationsLocked();
            deleteConfirmations.put(token,
                    new Confirmation(relativePath, System.currentTimeMillis() + DELETE_CONFIRMATION_TTL_MS));
        }
        return token;
    }

    boolean consumeAiDeleteConfirmation(String relativePath, String confirmationToken) {
        if (relativePath == null || confirmationToken == null) return false;
        Confirmation confirmation;
        synchronized (lock) {
            purgeExpiredConfirmationsLocked();
            confirmation = deleteConfirmations.remove(confirmationToken);
        }
        return confirmation != null && relativePath.equals(confirmation.relativePath);
    }

    void destroy() {
        synchronized (lock) {
            destroyed = true;
            for (FutureTask<Void> task : tasks.values()) {
                task.cancel(true);
            }
            tasks.clear();
            inFlight.clear();
            deleteConfirmations.clear();
            pendingVaultRequestId = null;
            activeSearchRequestId = null;
        }
        readExecutor.shutdownNow();
        writeExecutor.shutdownNow();
    }

    private void submitRead(String requestId, RepositoryCall call) {
        submit(requestId, false, call);
    }

    private void submitWrite(String requestId, RepositoryCall call) {
        submit(requestId, true, call);
    }

    private void submit(String requestId, boolean write, RepositoryCall call) {
        if (!beginRequest(requestId)) {
            return;
        }
        submitExisting(requestId, write, call);
    }

    private void submitExisting(String requestId, boolean write, RepositoryCall call) {
        FutureTask<Void> task = new FutureTask<>(() -> {
            try {
                JSONObject result = call.run();
                if (result.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8).length
                        > VaultRepository.BRIDGE_JSON_HARD_LIMIT) {
                    throw new VaultRepository.WorkspaceException("FILE_TOO_LARGE");
                }
                finishSuccess(requestId, result);
            } catch (VaultRepository.WorkspaceException e) {
                finishError(requestId, e.code, e.details);
            } catch (Exception e) {
                finishError(requestId, "UNKNOWN", null);
            }
            return null;
        });
        synchronized (lock) {
            if (destroyed || !inFlight.contains(requestId)) {
                return;
            }
            tasks.put(requestId, task);
        }
        (write ? writeExecutor : readExecutor).execute(task);
    }

    private boolean beginRequest(String requestId) {
        if (requestId == null || !REQUEST_ID_PATTERN.matcher(requestId).matches()) {
            dispatchStandaloneError(requestId, "INVALID_NAME");
            return false;
        }
        synchronized (lock) {
            if (destroyed) {
                return false;
            }
            if (!inFlight.add(requestId)) {
                dispatchStandaloneError(requestId, "BUSY");
                return false;
            }
            return true;
        }
    }

    private void cancelRequest(String requestId, boolean callback) {
        FutureTask<Void> task;
        synchronized (lock) {
            task = tasks.remove(requestId);
            inFlight.remove(requestId);
            if (requestId.equals(activeSearchRequestId)) {
                activeSearchRequestId = null;
            }
        }
        if (task != null) {
            task.cancel(true);
        }
        if (callback) {
            dispatchResult(buildResult(requestId, false, null, "CANCELED", null));
        }
    }

    private void finishSuccess(String requestId, JSONObject result) {
        if (!finishRequest(requestId)) {
            return;
        }
        dispatchResult(buildResult(requestId, true, result, null, null));
    }

    private void finishError(String requestId, String code, JSONObject details) {
        if (!finishRequest(requestId)) {
            return;
        }
        dispatchResult(buildResult(requestId, false, null, code, details));
    }

    private boolean finishRequest(String requestId) {
        synchronized (lock) {
            tasks.remove(requestId);
            if (requestId != null && requestId.equals(activeSearchRequestId)) {
                activeSearchRequestId = null;
            }
            return !destroyed && inFlight.remove(requestId);
        }
    }

    private void finishWithoutCallback(String requestId) {
        synchronized (lock) {
            inFlight.remove(requestId);
            tasks.remove(requestId);
        }
    }

    private void dispatchStandaloneError(String requestId, String code) {
        if (requestId == null || requestId.length() > 128) {
            return;
        }
        dispatchResult(buildResult(requestId, false, null, code, null));
    }

    private JSONObject buildResult(
            String requestId, boolean ok, JSONObject result, String code, JSONObject details) {
        JSONObject envelope = new JSONObject();
        put(envelope, "requestId", requestId == null ? "" : requestId);
        put(envelope, "ok", ok);
        if (ok) {
            put(envelope, "result", result == null ? new JSONObject() : result);
        } else {
            JSONObject error = new JSONObject();
            put(error, "code", code == null ? "UNKNOWN" : code);
            if (details != null) {
                put(error, "details", details);
            }
            put(envelope, "error", error);
        }
        return envelope;
    }

    private void dispatchResult(JSONObject envelope) {
        String payload = envelope.toString();
        if (payload.getBytes(java.nio.charset.StandardCharsets.UTF_8).length
                > VaultRepository.BRIDGE_JSON_HARD_LIMIT) {
            return;
        }
        String script = "window.MarkdownWorkspaceNative&&window.MarkdownWorkspaceNative.onResult(JSON.parse("
                + JSONObject.quote(payload) + "));";
        evaluate(script);
    }

    private void sendEvent(String method, String value) {
        String safeMethod = method.matches("[A-Za-z0-9_]+") ? method : "";
        evaluate("window.MarkdownWorkspaceNative&&window.MarkdownWorkspaceNative."
                + safeMethod + "(" + JSONObject.quote(value) + ");");
    }

    private void evaluate(String script) {
        mainHandler.post(() -> {
            if (!isAlive()) {
                return;
            }
            try {
                webView.evaluateJavascript(script, null);
            } catch (RuntimeException ignored) {
                // Activity/WebView teardown makes callbacks best-effort.
            }
        });
    }

    private boolean isAlive() {
        synchronized (lock) {
            return !destroyed;
        }
    }

    private String newConfirmationToken() {
        byte[] random = new byte[24];
        secureRandom.nextBytes(random);
        return Base64.encodeToString(random, Base64.NO_WRAP | Base64.URL_SAFE | Base64.NO_PADDING);
    }

    private void purgeExpiredConfirmationsLocked() {
        long now = System.currentTimeMillis();
        java.util.Iterator<Map.Entry<String, Confirmation>> iterator =
                deleteConfirmations.entrySet().iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getValue().expiresAt < now) {
                iterator.remove();
            }
        }
    }

    private static void put(JSONObject object, String key, Object value) {
        try {
            object.put(key, value);
        } catch (JSONException ignored) {
        }
    }
}
