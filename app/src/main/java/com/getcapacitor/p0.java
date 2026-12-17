package com.getcapacitor;

import android.net.Uri;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h f7698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WebView f7699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private org.apache.cordova.e f7700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private i6.a f7701d;

    public p0(h hVar, WebView webView, org.apache.cordova.e eVar) {
        this.f7698a = hVar;
        this.f7699b = webView;
        this.f7700c = eVar;
        if (!i6.g.a("WEB_MESSAGE_LISTENER") || hVar.p().t()) {
            webView.addJavascriptInterface(this, "androidBridge");
            return;
        }
        try {
            i6.f.a(webView, "androidBridge", hVar.m(), new i6.f.a() { // from class: com.getcapacitor.o0
                @Override // i6.f.a
                public final void a(WebView webView2, i6.c cVar, Uri uri, boolean z10, i6.a aVar) {
                    p0.this.g(webView2, cVar, uri, z10, aVar);
                }
            });
        } catch (Exception unused) {
            webView.addJavascriptInterface(this, "androidBridge");
        }
    }

    private void d(final String str, final String str2, final String str3, final String str4) {
        this.f7698a.i(new Runnable() { // from class: com.getcapacitor.n0
            @Override // java.lang.Runnable
            public final void run() {
                p0.this.f(str2, str3, str, str4);
            }
        });
    }

    private void e(String str, String str2, String str3, j0 j0Var) {
        this.f7698a.g(str2, str3, new v0(this, str2, str, str3, j0Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(String str, String str2, String str3, String str4) {
        this.f7700c.d(str, str2, str3, str4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(WebView webView, i6.c cVar, Uri uri, boolean z10, i6.a aVar) {
        if (!z10) {
            l0.n("Plugin execution is allowed in Main Frame only");
        } else {
            postMessage(cVar.a());
            this.f7701d = aVar;
        }
    }

    private void h(c1 c1Var) {
        final String str = "window.Capacitor.fromNative(" + c1Var.toString() + ")";
        final WebView webView = this.f7699b;
        webView.post(new Runnable() { // from class: com.getcapacitor.m0
            @Override // java.lang.Runnable
            public final void run() {
                webView.evaluateJavascript(str, null);
            }
        });
    }

    public void i(v0 v0Var, c1 c1Var, c1 c1Var2) {
        i6.a aVar;
        try {
            c1 c1Var3 = new c1();
            c1Var3.e("save", v0Var.p());
            c1Var3.d("callbackId", v0Var.f());
            c1Var3.d("pluginId", v0Var.m());
            c1Var3.d("methodName", v0Var.j());
            if (c1Var2 != null) {
                c1Var3.e("success", false);
                c1Var3.c("error", c1Var2);
                l0.a("Sending plugin error: " + c1Var3.toString());
            } else {
                c1Var3.e("success", true);
                if (c1Var != null) {
                    c1Var3.c("data", c1Var);
                }
            }
            if (v0Var.f().equals("-1")) {
                this.f7698a.n().a(c1Var3);
            } else if (this.f7698a.p().t() || !i6.g.a("WEB_MESSAGE_LISTENER") || (aVar = this.f7701d) == null) {
                h(c1Var3);
            } else {
                aVar.a(c1Var3.toString());
            }
        } catch (Exception e10) {
            l0.c("sendResponseMessage: error: " + e10);
        }
        if (v0Var.p()) {
            return;
        }
        v0Var.v(this.f7698a);
    }

    @JavascriptInterface
    public void postMessage(String str) {
        try {
            j0 j0Var = new j0(str);
            String string = j0Var.getString("type");
            boolean z10 = false;
            boolean z11 = string != null;
            boolean z12 = z11 && string.equals("cordova");
            if (z11 && string.equals("js.error")) {
                z10 = true;
            }
            String string2 = j0Var.getString("callbackId");
            if (z12) {
                String string3 = j0Var.getString("service");
                String string4 = j0Var.getString("action");
                String string5 = j0Var.getString("actionArgs");
                l0.m(l0.k("Plugin"), "To native (Cordova plugin): callbackId: " + string2 + ", service: " + string3 + ", action: " + string4 + ", actionArgs: " + string5);
                d(string2, string3, string4, string5);
                return;
            }
            if (z10) {
                l0.c("JavaScript Error: " + str);
                return;
            }
            String string6 = j0Var.getString("pluginId");
            String string7 = j0Var.getString("methodName");
            j0 j0VarD = j0Var.d("options", new j0());
            l0.m(l0.k("Plugin"), "To native (Capacitor plugin): callbackId: " + string2 + ", pluginId: " + string6 + ", methodName: " + string7);
            e(string2, string6, string7, j0VarD);
        } catch (Exception e10) {
            l0.e("Post message error:", e10);
        }
    }
}
