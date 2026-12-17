package org.apache.cordova.engine;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import java.util.Arrays;
import xd.g;
import xd.q;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class c extends WebChromeClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f15205a = 104857600;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final SystemWebViewEngine f15206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f15207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g f15208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Context f15209e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements g.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ JsResult f15210a;

        a(JsResult jsResult) {
            this.f15210a = jsResult;
        }

        @Override // xd.g.j
        public void a(boolean z10, String str) {
            if (z10) {
                this.f15210a.confirm();
            } else {
                this.f15210a.cancel();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements g.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ JsResult f15212a;

        b(JsResult jsResult) {
            this.f15212a = jsResult;
        }

        @Override // xd.g.j
        public void a(boolean z10, String str) {
            if (z10) {
                this.f15212a.confirm();
            } else {
                this.f15212a.cancel();
            }
        }
    }

    /* JADX INFO: renamed from: org.apache.cordova.engine.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class C0293c implements g.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ JsPromptResult f15214a;

        C0293c(JsPromptResult jsPromptResult) {
            this.f15214a = jsPromptResult;
        }

        @Override // xd.g.j
        public void a(boolean z10, String str) {
            if (z10) {
                this.f15214a.confirm(str);
            } else {
                this.f15214a.cancel();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class d extends org.apache.cordova.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ValueCallback f15216c;

        d(ValueCallback valueCallback) {
            this.f15216c = valueCallback;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x005e  */
        @Override // org.apache.cordova.b
        public void onActivityResult(int i10, int i11, Intent intent) {
            Uri[] result;
            if (i11 != -1 || intent == null) {
                result = null;
            } else if (intent.getClipData() != null) {
                int itemCount = intent.getClipData().getItemCount();
                result = new Uri[itemCount];
                for (int i12 = 0; i12 < itemCount; i12++) {
                    result[i12] = intent.getClipData().getItemAt(i12).getUri();
                    q.a("SystemWebChromeClient", "Receive file chooser URL: " + result[i12]);
                }
            } else if (intent.getData() != null) {
                result = WebChromeClient.FileChooserParams.parseResult(i11, intent);
                q.a("SystemWebChromeClient", "Receive file chooser URL: " + result);
            } else {
                result = null;
            }
            this.f15216c.onReceiveValue(result);
        }
    }

    public c(SystemWebViewEngine systemWebViewEngine) {
        this.f15206b = systemWebViewEngine;
        Context context = systemWebViewEngine.f15188a.getContext();
        this.f15209e = context;
        this.f15208d = new g(context);
    }

    public void a() {
        this.f15208d.a();
    }

    @Override // android.webkit.WebChromeClient
    public View getVideoLoadingProgressView() {
        if (this.f15207c == null) {
            LinearLayout linearLayout = new LinearLayout(this.f15206b.getView().getContext());
            linearLayout.setOrientation(1);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            linearLayout.setLayoutParams(layoutParams);
            View progressBar = new ProgressBar(this.f15206b.getView().getContext());
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = 17;
            progressBar.setLayoutParams(layoutParams2);
            linearLayout.addView(progressBar);
            this.f15207c = linearLayout;
        }
        return this.f15207c;
    }

    @Override // android.webkit.WebChromeClient
    public void onExceededDatabaseQuota(String str, String str2, long j10, long j11, long j12, WebStorage.QuotaUpdater quotaUpdater) {
        q.b("SystemWebChromeClient", "onExceededDatabaseQuota estimatedSize: %d  currentQuota: %d  totalUsedQuota: %d", Long.valueOf(j11), Long.valueOf(j10), Long.valueOf(j12));
        quotaUpdater.updateQuota(this.f15205a);
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        super.onGeolocationPermissionsShowPrompt(str, callback);
        callback.invoke(str, true, false);
        org.apache.cordova.b bVarF = this.f15206b.f15195h.f("Geolocation");
        if (bVarF == null || bVarF.hasPermisssion()) {
            return;
        }
        bVarF.requestPermissions(0);
    }

    @Override // android.webkit.WebChromeClient
    public void onHideCustomView() {
        this.f15206b.getCordovaWebView().hideCustomView();
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        this.f15208d.b(str2, new a(jsResult));
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        this.f15208d.c(str2, new b(jsResult));
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        String strF = this.f15206b.f15191d.f(str, str2, str3);
        if (strF != null) {
            jsPromptResult.confirm(strF);
            return true;
        }
        this.f15208d.d(str2, str3, new C0293c(jsPromptResult));
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequest(PermissionRequest permissionRequest) {
        q.a("SystemWebChromeClient", "onPermissionRequest: " + Arrays.toString(permissionRequest.getResources()));
        permissionRequest.grant(permissionRequest.getResources());
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        this.f15206b.getCordovaWebView().showCustomView(view, customViewCallback);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        Boolean bool = Boolean.FALSE;
        if (fileChooserParams.getMode() == 1) {
            bool = Boolean.TRUE;
        }
        Intent intentCreateIntent = fileChooserParams.createIntent();
        intentCreateIntent.putExtra("android.intent.extra.ALLOW_MULTIPLE", bool);
        String[] acceptTypes = fileChooserParams.getAcceptTypes();
        if (acceptTypes.length > 1) {
            intentCreateIntent.setType("*/*");
            intentCreateIntent.putExtra("android.intent.extra.MIME_TYPES", acceptTypes);
        }
        try {
            this.f15206b.f15194g.startActivityForResult(new d(valueCallback), intentCreateIntent, 5173);
        } catch (ActivityNotFoundException e10) {
            q.g("No activity found to handle file chooser intent.", e10);
            valueCallback.onReceiveValue(null);
        }
        return true;
    }
}
