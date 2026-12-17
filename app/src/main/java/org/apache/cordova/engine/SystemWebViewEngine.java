package org.apache.cordova.engine;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import org.apache.cordova.NativeToJsMessageQueue;
import org.apache.cordova.e;
import xd.f;
import xd.h;
import xd.l;
import xd.m;
import xd.o;
import xd.q;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class SystemWebViewEngine implements org.apache.cordova.d {
    public static final String TAG = "SystemWebViewEngine";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final SystemWebView f15188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final org.apache.cordova.engine.a f15189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected l f15190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected f f15191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected org.apache.cordova.d.a f15192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected m f15193f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected h f15194g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected e f15195h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected org.apache.cordova.c f15196i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected NativeToJsMessageQueue f15197j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private BroadcastReceiver f15198k;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements NativeToJsMessageQueue.OnlineEventsBridgeMode.c {
        a() {
        }

        @Override // org.apache.cordova.NativeToJsMessageQueue.OnlineEventsBridgeMode.c
        public void a(Runnable runnable) {
            SystemWebViewEngine.this.f15194g.getActivity().runOnUiThread(runnable);
        }

        @Override // org.apache.cordova.NativeToJsMessageQueue.OnlineEventsBridgeMode.c
        public void b(boolean z10) {
            SystemWebView systemWebView = SystemWebViewEngine.this.f15188a;
            if (systemWebView != null) {
                systemWebView.setNetworkAvailable(z10);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WebSettings f15200a;

        b(WebSettings webSettings) {
            this.f15200a = webSettings;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            this.f15200a.getUserAgentString();
        }
    }

    public SystemWebViewEngine(Context context, l lVar) {
        this(new SystemWebView(context), lVar);
    }

    private void a() {
        try {
            WebView.setWebContentsDebuggingEnabled(true);
        } catch (IllegalArgumentException e10) {
            q.a(TAG, "You have one job! To turn on Remote Web Debugging! YOU HAVE FAILED! ");
            e10.printStackTrace();
        }
    }

    private static void b(WebView webView, f fVar) {
        webView.addJavascriptInterface(new org.apache.cordova.engine.b(fVar), "_cordovaNative");
    }

    private void c() {
        this.f15188a.setInitialScale(0);
        this.f15188a.setVerticalScrollBarEnabled(false);
        WebSettings settings = this.f15188a.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NORMAL);
        q.a(TAG, "CordovaWebView is running on device made by: " + Build.MANUFACTURER);
        settings.setSaveFormData(false);
        if (this.f15190c.a("AndroidInsecureFileModeEnabled", false)) {
            q.a(TAG, "Enabled insecure file access");
            settings.setAllowFileAccess(true);
            settings.setAllowUniversalAccessFromFileURLs(true);
        }
        settings.setMediaPlaybackRequiresUserGesture(false);
        String path = this.f15188a.getContext().getApplicationContext().getDir("database", 0).getPath();
        settings.setDatabaseEnabled(true);
        if ((this.f15188a.getContext().getApplicationContext().getApplicationInfo().flags & 2) != 0) {
            a();
        }
        settings.setGeolocationDatabasePath(path);
        settings.setDomStorageEnabled(true);
        settings.setGeolocationEnabled(true);
        String userAgentString = settings.getUserAgentString();
        String strC = this.f15190c.c("OverrideUserAgent", null);
        if (strC != null) {
            settings.setUserAgentString(strC);
        } else {
            String strC2 = this.f15190c.c("AppendUserAgent", null);
            if (strC2 != null) {
                settings.setUserAgentString(userAgentString + " " + strC2);
            }
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.CONFIGURATION_CHANGED");
        if (this.f15198k == null) {
            this.f15198k = new b(settings);
            this.f15188a.getContext().registerReceiver(this.f15198k, intentFilter);
        }
    }

    @Override // org.apache.cordova.d
    public boolean canGoBack() {
        return this.f15188a.canGoBack();
    }

    @Override // org.apache.cordova.d
    public void clearCache() {
        this.f15188a.clearCache(true);
    }

    @Override // org.apache.cordova.d
    public void clearHistory() {
        this.f15188a.clearHistory();
    }

    @Override // org.apache.cordova.d
    public void destroy() {
        this.f15188a.f15185q.a();
        this.f15188a.destroy();
        if (this.f15198k != null) {
            try {
                this.f15188a.getContext().unregisterReceiver(this.f15198k);
            } catch (Exception e10) {
                q.d(TAG, "Error unregistering configuration receiver: " + e10.getMessage(), e10);
            }
        }
    }

    @Override // org.apache.cordova.d
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        this.f15188a.evaluateJavascript(str, valueCallback);
    }

    @Override // org.apache.cordova.d
    public o getCookieManager() {
        return this.f15189b;
    }

    public m getCordovaWebView() {
        return this.f15193f;
    }

    @Override // org.apache.cordova.d
    public String getUrl() {
        return this.f15188a.getUrl();
    }

    @Override // org.apache.cordova.d
    public View getView() {
        return this.f15188a;
    }

    @Override // org.apache.cordova.d
    public boolean goBack() {
        if (!this.f15188a.canGoBack()) {
            return false;
        }
        this.f15188a.goBack();
        return true;
    }

    @Override // org.apache.cordova.d
    public void init(m mVar, h hVar, org.apache.cordova.d.a aVar, org.apache.cordova.c cVar, e eVar, NativeToJsMessageQueue nativeToJsMessageQueue) {
        if (this.f15194g != null) {
            throw new IllegalStateException();
        }
        if (this.f15190c == null) {
            this.f15190c = mVar.getPreferences();
        }
        this.f15193f = mVar;
        this.f15194g = hVar;
        this.f15192e = aVar;
        this.f15196i = cVar;
        this.f15195h = eVar;
        this.f15197j = nativeToJsMessageQueue;
        this.f15188a.a(this, hVar);
        c();
        nativeToJsMessageQueue.a(new NativeToJsMessageQueue.OnlineEventsBridgeMode(new a()));
        nativeToJsMessageQueue.a(new NativeToJsMessageQueue.EvalBridgeMode(this, hVar));
        f fVar = new f(eVar, nativeToJsMessageQueue);
        this.f15191d = fVar;
        b(this.f15188a, fVar);
    }

    @Override // org.apache.cordova.d
    public void loadUrl(String str, boolean z10) {
        this.f15188a.loadUrl(str);
    }

    @Override // org.apache.cordova.d
    public void setPaused(boolean z10) {
        if (z10) {
            this.f15188a.onPause();
            this.f15188a.pauseTimers();
        } else {
            this.f15188a.onResume();
            this.f15188a.resumeTimers();
        }
    }

    public void stopLoading() {
        this.f15188a.stopLoading();
    }

    public SystemWebViewEngine(SystemWebView systemWebView) {
        this(systemWebView, (l) null);
    }

    public SystemWebViewEngine(SystemWebView systemWebView, l lVar) {
        this.f15190c = lVar;
        this.f15188a = systemWebView;
        this.f15189b = new org.apache.cordova.engine.a(systemWebView);
    }
}
