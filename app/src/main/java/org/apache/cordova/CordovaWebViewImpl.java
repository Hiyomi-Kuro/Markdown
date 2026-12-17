package org.apache.cordova;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.widget.FrameLayout;
import com.android.markdown.browser.BrowserActivity;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.cordova.engine.SystemWebViewEngine;
import org.json.JSONException;
import org.json.JSONObject;
import xd.h;
import xd.l;
import xd.m;
import xd.o;
import xd.q;
import xd.r;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class CordovaWebViewImpl implements m {
    public static final String TAG = "CordovaWebViewImpl";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f15095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final org.apache.cordova.d f15096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h f15097c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private org.apache.cordova.c f15099e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private l f15100f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CoreAndroid f15101g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private NativeToJsMessageQueue f15102h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f15104j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    String f15105k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View f15106l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private WebChromeClient.CustomViewCallback f15107m;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f15098d = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private EngineClient f15103i = new EngineClient();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Set f15108n = new HashSet();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    protected class EngineClient implements org.apache.cordova.d.a {

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class a implements Runnable {

            /* JADX INFO: renamed from: org.apache.cordova.CordovaWebViewImpl$EngineClient$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            class RunnableC0292a implements Runnable {
                RunnableC0292a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    CordovaWebViewImpl.this.f15095a.u("spinner", "stop");
                }
            }

            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    Thread.sleep(2000L);
                    if (CordovaWebViewImpl.this.f15097c.getActivity() != null) {
                        CordovaWebViewImpl.this.f15097c.getActivity().runOnUiThread(new RunnableC0292a());
                    } else {
                        q.a(CordovaWebViewImpl.TAG, "Cordova activity does not exist.");
                    }
                } catch (InterruptedException unused) {
                }
            }
        }

        protected EngineClient() {
        }

        @Override // org.apache.cordova.d.a
        public void clearLoadTimeoutTimer() {
            CordovaWebViewImpl.c(CordovaWebViewImpl.this);
        }

        @Override // org.apache.cordova.d.a
        public Boolean onDispatchKeyEvent(KeyEvent keyEvent) {
            String str;
            int keyCode = keyEvent.getKeyCode();
            boolean z10 = keyCode == 4;
            if (keyEvent.getAction() == 0) {
                if (z10 && CordovaWebViewImpl.this.f15106l != null) {
                    return Boolean.TRUE;
                }
                if (CordovaWebViewImpl.this.f15108n.contains(Integer.valueOf(keyCode))) {
                    return Boolean.TRUE;
                }
                if (z10) {
                    return Boolean.valueOf(CordovaWebViewImpl.this.f15096b.canGoBack());
                }
            } else if (keyEvent.getAction() == 1) {
                if (z10 && CordovaWebViewImpl.this.f15106l != null) {
                    CordovaWebViewImpl.this.hideCustomView();
                    return Boolean.TRUE;
                }
                if (CordovaWebViewImpl.this.f15108n.contains(Integer.valueOf(keyCode))) {
                    if (keyCode == 4) {
                        str = "backbutton";
                    } else if (keyCode == 82) {
                        str = "menubutton";
                    } else if (keyCode == 84) {
                        str = "searchbutton";
                    } else if (keyCode != 24) {
                        str = keyCode != 25 ? null : "volumedownbutton";
                    } else {
                        str = "volumeupbutton";
                    }
                    if (str != null) {
                        CordovaWebViewImpl.this.h(str);
                        return Boolean.TRUE;
                    }
                } else if (z10) {
                    return Boolean.valueOf(CordovaWebViewImpl.this.f15096b.goBack());
                }
            }
            return null;
        }

        @Override // org.apache.cordova.d.a
        public boolean onNavigationAttempt(String str) {
            if (CordovaWebViewImpl.this.f15095a.l(str)) {
                return true;
            }
            if (CordovaWebViewImpl.this.f15095a.y(str)) {
                return false;
            }
            if (CordovaWebViewImpl.this.f15095a.A(str).booleanValue()) {
                CordovaWebViewImpl.this.showWebPage(str, true, false, null);
                return true;
            }
            q.f(CordovaWebViewImpl.TAG, "Blocked (possibly sub-frame) navigation to non-allowed URL: " + str);
            return true;
        }

        @Override // org.apache.cordova.d.a
        public void onPageFinishedLoading(String str) {
            q.a(CordovaWebViewImpl.TAG, "onPageFinished(" + str + ")");
            clearLoadTimeoutTimer();
            CordovaWebViewImpl.this.f15095a.u("onPageFinished", str);
            if (CordovaWebViewImpl.this.f15096b.getView().getVisibility() != 0) {
                new Thread(new a()).start();
            }
            if (str.equals("about:blank")) {
                CordovaWebViewImpl.this.f15095a.u("exit", null);
            }
        }

        @Override // org.apache.cordova.d.a
        public void onPageStarted(String str) {
            q.a(CordovaWebViewImpl.TAG, "onPageDidNavigate(" + str + ")");
            CordovaWebViewImpl.this.f15108n.clear();
            CordovaWebViewImpl.this.f15095a.p();
            CordovaWebViewImpl.this.f15095a.u("onPageStarted", str);
        }

        @Override // org.apache.cordova.d.a
        public void onReceivedError(int i10, String str, String str2) {
            clearLoadTimeoutTimer();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errorCode", i10);
                jSONObject.put("description", str);
                jSONObject.put(BrowserActivity.EXTRA_URL, str2);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            CordovaWebViewImpl.this.f15095a.u("onReceivedError", jSONObject);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ String f15112p;

        a(String str) {
            this.f15112p = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            CordovaWebViewImpl.this.stopLoading();
            q.c(CordovaWebViewImpl.TAG, "CordovaWebView: TIMEOUT ERROR!");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errorCode", -6);
                jSONObject.put("description", "The connection to the server was unsuccessful.");
                jSONObject.put(BrowserActivity.EXTRA_URL, this.f15112p);
            } catch (JSONException unused) {
            }
            CordovaWebViewImpl.this.f15095a.u("onReceivedError", jSONObject);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ int f15114p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f15115q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Runnable f15116r;

        b(int i10, int i11, Runnable runnable) {
            this.f15114p = i10;
            this.f15115q = i11;
            this.f15116r = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                synchronized (this) {
                    try {
                        wait(this.f15114p);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
            if (CordovaWebViewImpl.this.f15098d == this.f15115q && CordovaWebViewImpl.this.f15097c.getActivity() != null) {
                CordovaWebViewImpl.this.f15097c.getActivity().runOnUiThread(this.f15116r);
            } else if (CordovaWebViewImpl.this.f15097c.getActivity() == null) {
                q.a(CordovaWebViewImpl.TAG, "Cordova activity does not exist.");
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class c implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ int f15118p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Runnable f15119q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ String f15120r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ boolean f15121s;

        c(int i10, Runnable runnable, String str, boolean z10) {
            this.f15118p = i10;
            this.f15119q = runnable;
            this.f15120r = str;
            this.f15121s = z10;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f15118p > 0) {
                CordovaWebViewImpl.this.f15097c.getThreadPool().execute(this.f15119q);
            }
            CordovaWebViewImpl.this.f15096b.loadUrl(this.f15120r, this.f15121s);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class d extends FrameLayout {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final org.apache.cordova.d f15123p;

        public d(Context context, org.apache.cordova.d dVar) {
            super(context);
            this.f15123p = dVar;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            boolean zDispatchKeyEvent = this.f15123p.getView().dispatchKeyEvent(keyEvent);
            return !zDispatchKeyEvent ? super.dispatchKeyEvent(keyEvent) : zDispatchKeyEvent;
        }
    }

    public CordovaWebViewImpl(org.apache.cordova.d dVar) {
        this.f15096b = dVar;
    }

    static /* synthetic */ int c(CordovaWebViewImpl cordovaWebViewImpl) {
        int i10 = cordovaWebViewImpl.f15098d;
        cordovaWebViewImpl.f15098d = i10 + 1;
        return i10;
    }

    public static org.apache.cordova.d createEngine(Context context, l lVar) {
        try {
            return (org.apache.cordova.d) Class.forName(lVar.c("webview", SystemWebViewEngine.class.getCanonicalName())).getConstructor(Context.class, l.class).newInstance(context, lVar);
        } catch (Exception e10) {
            throw new RuntimeException("Failed to create webview. ", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(String str) {
        if (this.f15101g == null) {
            this.f15101g = (CoreAndroid) this.f15095a.f(CoreAndroid.PLUGIN_NAME);
        }
        CoreAndroid coreAndroid = this.f15101g;
        if (coreAndroid == null) {
            q.f(TAG, "Unable to fire event without existing plugin");
        } else {
            coreAndroid.fireJavascriptEvent(str);
        }
    }

    @Override // xd.m
    public boolean backHistory() {
        return this.f15096b.goBack();
    }

    public boolean canGoBack() {
        return this.f15096b.canGoBack();
    }

    @Override // xd.m
    public void clearCache() {
        this.f15096b.clearCache();
    }

    @Override // xd.m
    public void clearHistory() {
        this.f15096b.clearHistory();
    }

    @Override // xd.m
    public Context getContext() {
        return this.f15096b.getView().getContext();
    }

    public o getCookieManager() {
        return this.f15096b.getCookieManager();
    }

    public org.apache.cordova.d getEngine() {
        return this.f15096b;
    }

    @Override // xd.m
    public e getPluginManager() {
        return this.f15095a;
    }

    @Override // xd.m
    public l getPreferences() {
        return this.f15100f;
    }

    public org.apache.cordova.c getResourceApi() {
        return this.f15099e;
    }

    public String getUrl() {
        return this.f15096b.getUrl();
    }

    public View getView() {
        return this.f15096b.getView();
    }

    @Override // xd.m
    public void handleDestroy() {
        if (isInitialized()) {
            this.f15098d++;
            this.f15095a.j();
            loadUrl("about:blank");
            this.f15096b.destroy();
            hideCustomView();
        }
    }

    @Override // xd.m
    public void handlePause(boolean z10) {
        if (isInitialized()) {
            this.f15104j = true;
            this.f15095a.m(z10);
            h("pause");
            if (z10) {
                return;
            }
            this.f15096b.setPaused(true);
        }
    }

    @Override // xd.m
    public void handleResume(boolean z10) {
        if (isInitialized()) {
            this.f15096b.setPaused(false);
            this.f15095a.q(z10);
            if (this.f15104j) {
                h("resume");
            }
        }
    }

    @Override // xd.m
    public void handleStart() {
        if (isInitialized()) {
            this.f15095a.s();
        }
    }

    @Override // xd.m
    public void handleStop() {
        if (isInitialized()) {
            this.f15095a.t();
        }
    }

    @Override // xd.m
    @Deprecated
    public void hideCustomView() {
        if (this.f15106l == null) {
            return;
        }
        q.a(TAG, "Hiding Custom View");
        this.f15106l.setVisibility(8);
        ((ViewGroup) this.f15096b.getView().getParent()).removeView(this.f15106l);
        this.f15106l = null;
        this.f15107m.onCustomViewHidden();
        this.f15096b.getView().setVisibility(0);
        this.f15096b.getView().requestFocus();
    }

    public void init(h hVar) {
        init(hVar, new ArrayList(), new l());
    }

    @Override // xd.m
    public boolean isButtonPlumbedToJs(int i10) {
        return this.f15108n.contains(Integer.valueOf(i10));
    }

    @Deprecated
    public boolean isCustomViewShowing() {
        return this.f15106l != null;
    }

    public boolean isInitialized() {
        return this.f15097c != null;
    }

    public void loadUrl(String str) {
        loadUrlIntoView(str, true);
    }

    public void loadUrlIntoView(String str, boolean z10) {
        q.a(TAG, ">>> loadUrl(" + str + ")");
        if (str.equals("about:blank") || str.startsWith("javascript:")) {
            this.f15096b.loadUrl(str, false);
            return;
        }
        boolean z11 = z10 || this.f15105k == null;
        if (z11) {
            if (this.f15105k != null) {
                this.f15101g = null;
                this.f15095a.h();
            }
            this.f15105k = str;
        }
        int i10 = this.f15098d;
        int iB = this.f15100f.b("LoadUrlTimeoutValue", 20000);
        b bVar = new b(iB, i10, new a(str));
        if (this.f15097c.getActivity() != null) {
            this.f15097c.getActivity().runOnUiThread(new c(iB, bVar, str, z11));
        } else {
            q.a(TAG, "Cordova activity does not exist.");
        }
    }

    @Override // xd.m
    public void onNewIntent(Intent intent) {
        e eVar = this.f15095a;
        if (eVar != null) {
            eVar.k(intent);
        }
    }

    public Object postMessage(String str, Object obj) {
        return this.f15095a.u(str, obj);
    }

    @Deprecated
    public void sendJavascript(String str) {
        this.f15102h.b(str);
    }

    @Override // xd.m
    public void sendPluginResult(f fVar, String str) {
        this.f15102h.c(fVar, str);
    }

    @Override // xd.m
    public void setButtonPlumbedToJs(int i10, boolean z10) {
        if (i10 != 4 && i10 != 82 && i10 != 24 && i10 != 25) {
            throw new IllegalArgumentException("Unsupported keycode: " + i10);
        }
        if (z10) {
            this.f15108n.add(Integer.valueOf(i10));
        } else {
            this.f15108n.remove(Integer.valueOf(i10));
        }
    }

    @Override // xd.m
    @Deprecated
    public void showCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        q.a(TAG, "showing Custom View");
        if (this.f15106l != null) {
            customViewCallback.onCustomViewHidden();
            return;
        }
        d dVar = new d(getContext(), this.f15096b);
        dVar.addView(view);
        this.f15106l = dVar;
        this.f15107m = customViewCallback;
        ViewGroup viewGroup = (ViewGroup) this.f15096b.getView().getParent();
        viewGroup.addView(dVar, new FrameLayout.LayoutParams(-1, -1, 17));
        this.f15096b.getView().setVisibility(8);
        viewGroup.setVisibility(0);
        viewGroup.bringToFront();
    }

    @Override // xd.m
    public void showWebPage(String str, boolean z10, boolean z11, Map<String, Object> map) {
        Intent uri;
        q.b(TAG, "showWebPage(%s, %b, %b, HashMap)", str, Boolean.valueOf(z10), Boolean.valueOf(z11));
        if (z11) {
            this.f15096b.clearHistory();
        }
        if (!z10) {
            if (this.f15095a.y(str)) {
                loadUrlIntoView(str, true);
                return;
            }
            q.f(TAG, "showWebPage: Refusing to load URL into webview since it is not in the <allow-navigation> allow list. URL=" + str);
            return;
        }
        if (!this.f15095a.A(str).booleanValue()) {
            q.f(TAG, "showWebPage: Refusing to send intent for URL since it is not in the <allow-intent> allow list. URL=" + str);
            return;
        }
        Intent intent = null;
        try {
            try {
                if (str.startsWith("intent://")) {
                    uri = Intent.parseUri(str, 1);
                } else {
                    Intent intent2 = new Intent("android.intent.action.VIEW");
                    try {
                        intent2.addCategory("android.intent.category.BROWSABLE");
                        Uri uri2 = Uri.parse(str);
                        if ("file".equals(uri2.getScheme())) {
                            intent2.setDataAndType(uri2, this.f15099e.d(uri2));
                        } else {
                            intent2.setData(uri2);
                        }
                        uri = intent2;
                    } catch (ActivityNotFoundException e10) {
                        intent = intent2;
                        if (str.startsWith("intent://") && intent != null && intent.getStringExtra("browser_fallback_url") != null) {
                            showWebPage(intent.getStringExtra("browser_fallback_url"), z10, z11, map);
                            return;
                        }
                        q.d(TAG, "Error loading url " + str, e10);
                        return;
                    }
                }
                if (this.f15097c.getActivity() != null) {
                    this.f15097c.getActivity().startActivity(uri);
                } else {
                    q.a(TAG, "Cordova activity does not exist.");
                }
            } catch (ActivityNotFoundException e11) {
            }
        } catch (URISyntaxException e12) {
            q.d(TAG, "Error parsing url " + str, e12);
        }
    }

    public void stopLoading() {
        this.f15098d++;
    }

    @Deprecated
    public void clearCache(boolean z10) {
        this.f15096b.clearCache();
    }

    public void init(h hVar, List<r> list, l lVar) {
        if (this.f15097c != null) {
            throw new IllegalStateException();
        }
        this.f15097c = hVar;
        this.f15100f = lVar;
        this.f15095a = new e(this, this.f15097c, list);
        this.f15099e = new org.apache.cordova.c(this.f15096b.getView().getContext(), this.f15095a);
        NativeToJsMessageQueue nativeToJsMessageQueue = new NativeToJsMessageQueue();
        this.f15102h = nativeToJsMessageQueue;
        nativeToJsMessageQueue.a(new NativeToJsMessageQueue.NoOpBridgeMode());
        this.f15102h.a(new NativeToJsMessageQueue.LoadUrlBridgeMode(this.f15096b, hVar));
        if (lVar.a("DisallowOverscroll", false)) {
            this.f15096b.getView().setOverScrollMode(2);
        }
        this.f15096b.init(this, hVar, this.f15103i, this.f15099e, this.f15095a, this.f15102h);
        this.f15095a.b(CoreAndroid.PLUGIN_NAME, "org.apache.cordova.CoreAndroid");
        this.f15095a.h();
    }
}
