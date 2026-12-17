package com.getcapacitor.cordova;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.getcapacitor.cordova.MockCordovaWebViewImpl;
import java.util.List;
import java.util.Map;
import org.apache.cordova.NativeToJsMessageQueue;
import org.apache.cordova.c;
import org.apache.cordova.d;
import org.apache.cordova.e;
import org.apache.cordova.f;
import xd.h;
import xd.l;
import xd.m;
import xd.o;
import xd.r;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class MockCordovaWebViewImpl implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f7595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f7596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private l f7597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f7598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private NativeToJsMessageQueue f7599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private h f7600f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f7601g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private WebView f7602h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f7603i;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class CapacitorEvalBridgeMode extends NativeToJsMessageQueue.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WebView f7604a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final h f7605b;

        public CapacitorEvalBridgeMode(WebView webView, h hVar) {
            this.f7604a = webView;
            this.f7605b = hVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(NativeToJsMessageQueue nativeToJsMessageQueue) {
            String strJ = nativeToJsMessageQueue.j();
            if (strJ != null) {
                this.f7604a.evaluateJavascript(strJ, null);
            }
        }

        @Override // org.apache.cordova.NativeToJsMessageQueue.a
        public void onNativeToJsMessageAvailable(final NativeToJsMessageQueue nativeToJsMessageQueue) {
            this.f7605b.getActivity().runOnUiThread(new Runnable() { // from class: f7.c
                @Override // java.lang.Runnable
                public final void run() {
                    CapacitorEvalBridgeMode.this.b(nativeToJsMessageQueue);
                }
            });
        }
    }

    public MockCordovaWebViewImpl(Context context) {
        this.f7595a = context;
    }

    public static /* synthetic */ void b(String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(String str, ValueCallback valueCallback) {
        this.f7602h.evaluateJavascript(str, valueCallback);
    }

    @Override // xd.m
    public boolean backHistory() {
        return false;
    }

    public boolean canGoBack() {
        return false;
    }

    @Override // xd.m
    public void clearCache() {
    }

    @Override // xd.m
    public void clearHistory() {
    }

    public void eval(final String str, final ValueCallback<String> valueCallback) {
        new Handler(this.f7595a.getMainLooper()).post(new Runnable() { // from class: f7.b
            @Override // java.lang.Runnable
            public final void run() {
                MockCordovaWebViewImpl.this.c(str, valueCallback);
            }
        });
    }

    @Override // xd.m
    public Context getContext() {
        return this.f7602h.getContext();
    }

    public o getCookieManager() {
        return this.f7601g;
    }

    public d getEngine() {
        return null;
    }

    @Override // xd.m
    public e getPluginManager() {
        return this.f7596b;
    }

    @Override // xd.m
    public l getPreferences() {
        return this.f7597c;
    }

    public c getResourceApi() {
        return this.f7598d;
    }

    public String getUrl() {
        return this.f7602h.getUrl();
    }

    public View getView() {
        return this.f7602h;
    }

    @Override // xd.m
    public void handleDestroy() {
        if (isInitialized()) {
            this.f7596b.j();
        }
    }

    @Override // xd.m
    public void handlePause(boolean z10) {
        if (isInitialized()) {
            this.f7603i = true;
            this.f7596b.m(z10);
            triggerDocumentEvent("pause");
            if (z10) {
                return;
            }
            setPaused(true);
        }
    }

    @Override // xd.m
    public void handleResume(boolean z10) {
        if (isInitialized()) {
            setPaused(false);
            this.f7596b.q(z10);
            if (this.f7603i) {
                triggerDocumentEvent("resume");
            }
        }
    }

    @Override // xd.m
    public void handleStart() {
        if (isInitialized()) {
            this.f7596b.s();
        }
    }

    @Override // xd.m
    public void handleStop() {
        if (isInitialized()) {
            this.f7596b.t();
        }
    }

    @Override // xd.m
    @Deprecated
    public void hideCustomView() {
    }

    public void init(h hVar, List<r> list, l lVar) {
        this.f7600f = hVar;
        this.f7597c = lVar;
        this.f7596b = new e(this, this.f7600f, list);
        this.f7598d = new c(this.f7595a, this.f7596b);
        this.f7596b.h();
    }

    @Override // xd.m
    public boolean isButtonPlumbedToJs(int i10) {
        return false;
    }

    @Deprecated
    public boolean isCustomViewShowing() {
        return false;
    }

    public boolean isInitialized() {
        return this.f7600f != null;
    }

    public void loadUrl(String str) {
        loadUrlIntoView(str, true);
    }

    public void loadUrlIntoView(String str, boolean z10) {
        if (str.equals("about:blank") || str.startsWith("javascript:")) {
            this.f7602h.loadUrl(str);
        }
    }

    @Override // xd.m
    public void onNewIntent(Intent intent) {
        e eVar = this.f7596b;
        if (eVar != null) {
            eVar.k(intent);
        }
    }

    public Object postMessage(String str, Object obj) {
        return this.f7596b.u(str, obj);
    }

    @Deprecated
    public void sendJavascript(String str) {
        this.f7599e.b(str);
    }

    @Override // xd.m
    public void sendPluginResult(f fVar, String str) {
        this.f7599e.c(fVar, str);
    }

    @Override // xd.m
    public void setButtonPlumbedToJs(int i10, boolean z10) {
    }

    public void setPaused(boolean z10) {
        if (z10) {
            this.f7602h.onPause();
            this.f7602h.pauseTimers();
        } else {
            this.f7602h.onResume();
            this.f7602h.resumeTimers();
        }
    }

    @Override // xd.m
    @Deprecated
    public void showCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
    }

    @Override // xd.m
    public void showWebPage(String str, boolean z10, boolean z11, Map<String, Object> map) {
    }

    public void stopLoading() {
    }

    public void triggerDocumentEvent(String str) {
        eval("window.Capacitor.triggerEvent('" + str + "', 'document');", new ValueCallback() { // from class: f7.a
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                MockCordovaWebViewImpl.b((String) obj);
            }
        });
    }

    @Deprecated
    public void clearCache(boolean z10) {
    }

    public void init(h hVar, List<r> list, l lVar, WebView webView) {
        this.f7600f = hVar;
        this.f7602h = webView;
        this.f7597c = lVar;
        this.f7596b = new e(this, this.f7600f, list);
        this.f7598d = new c(this.f7595a, this.f7596b);
        NativeToJsMessageQueue nativeToJsMessageQueue = new NativeToJsMessageQueue();
        this.f7599e = nativeToJsMessageQueue;
        nativeToJsMessageQueue.a(new CapacitorEvalBridgeMode(webView, this.f7600f));
        this.f7599e.l(0);
        this.f7601g = new a(webView);
        this.f7596b.h();
    }
}
