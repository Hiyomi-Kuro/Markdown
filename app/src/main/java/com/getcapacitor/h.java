package com.getcapacitor;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.getcapacitor.cordova.MockCordovaInterfaceImpl;
import com.getcapacitor.cordova.MockCordovaWebViewImpl;
import com.getcapacitor.plugin.CapacitorCookies;
import com.getcapacitor.plugin.CapacitorHttp;
import java.io.File;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class h {
    private List A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c0 f7617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.appcompat.app.c f7618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.fragment.app.i f7619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private h1 f7620d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f7621e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f7622f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f7623g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private h7.a f7624h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Set f7625i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList f7626j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final WebView f7627k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MockCordovaInterfaceImpl f7628l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private xd.m f7629m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private xd.l f7630n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private b0 f7631o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private b f7632p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p0 f7633q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final HandlerThread f7634r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Handler f7635s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final List f7636t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final List f7637u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Map f7638v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Map f7639w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Map f7640x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private v0 f7641y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Uri f7642z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private androidx.appcompat.app.c f7647e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private androidx.fragment.app.i f7648f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Bundle f7643a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c0 f7644b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List f7645c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List f7646d = new ArrayList();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final List f7649g = new ArrayList();

        public a(androidx.appcompat.app.c cVar) {
            this.f7647e = cVar;
        }

        public a a(Class cls) {
            this.f7645c.add(cls);
            return this;
        }

        public a b(List list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                a((Class) it.next());
            }
            return this;
        }

        public h c() {
            xd.d dVar = new xd.d();
            dVar.e(this.f7647e.getApplicationContext());
            xd.l lVarB = dVar.b();
            lVarB.e(this.f7647e.getIntent().getExtras());
            ArrayList arrayListA = dVar.a();
            MockCordovaInterfaceImpl mockCordovaInterfaceImpl = new MockCordovaInterfaceImpl(this.f7647e);
            Bundle bundle = this.f7643a;
            if (bundle != null) {
                mockCordovaInterfaceImpl.restoreInstanceState(bundle);
            }
            androidx.fragment.app.i iVar = this.f7648f;
            WebView webView = (WebView) (iVar != null ? iVar.U().findViewById(c7.a.f7083a) : this.f7647e.findViewById(c7.a.f7083a));
            MockCordovaWebViewImpl mockCordovaWebViewImpl = new MockCordovaWebViewImpl(this.f7647e.getApplicationContext());
            mockCordovaWebViewImpl.init(mockCordovaInterfaceImpl, arrayListA, lVarB, webView);
            org.apache.cordova.e pluginManager = mockCordovaWebViewImpl.getPluginManager();
            mockCordovaInterfaceImpl.onCordovaInit(pluginManager);
            h hVar = new h(this.f7647e, null, this.f7648f, webView, this.f7645c, this.f7646d, mockCordovaInterfaceImpl, pluginManager, lVarB, this.f7644b);
            if (webView instanceof CapacitorWebView) {
                ((CapacitorWebView) webView).setBridge(hVar);
            }
            hVar.w0(mockCordovaWebViewImpl);
            hVar.A0(this.f7649g);
            hVar.y0(null);
            Bundle bundle2 = this.f7643a;
            if (bundle2 != null) {
                hVar.r0(bundle2);
            }
            return hVar;
        }

        public a d(c0 c0Var) {
            this.f7644b = c0Var;
            return this;
        }

        public a e(Bundle bundle) {
            this.f7643a = bundle;
            return this;
        }
    }

    private void L() {
        WebSettings settings = this.f7627k.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setGeolocationEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        if (this.f7617a.s()) {
            settings.setMixedContentMode(0);
        }
        String strE = this.f7617a.e();
        if (strE != null) {
            settings.setUserAgentString(settings.getUserAgentString() + " " + strE);
        }
        String strK = this.f7617a.k();
        if (strK != null) {
            settings.setUserAgentString(strK);
        }
        String strF = this.f7617a.f();
        if (strF != null) {
            try {
                this.f7627k.setBackgroundColor(h7.g.a(strF));
            } catch (IllegalArgumentException unused) {
                l0.a("WebView background color not applied");
            }
        }
        if (this.f7617a.p()) {
            this.f7627k.requestFocusFromTouch();
        }
        WebView.setWebContentsDebuggingEnabled(this.f7617a.u());
        this.f7623g = H();
        String strS = s();
        this.f7626j.add(strS);
        String strF2 = F();
        String str = strF2 + "://" + strS;
        this.f7621e = str;
        if (this.f7623g != null) {
            try {
                this.f7626j.add(new URL(this.f7623g).getAuthority());
                String str2 = this.f7623g;
                this.f7621e = str2;
                this.f7622f = str2;
            } catch (Exception e10) {
                l0.c("Provided server url is invalid: " + e10.getMessage());
                return;
            }
        } else {
            this.f7622f = str;
            if (!strF2.equals("http") && !strF2.equals("https")) {
                this.f7622f += "/";
            }
        }
        String strN = this.f7617a.n();
        if (strN == null || strN.trim().isEmpty()) {
            return;
        }
        this.f7622f += strN;
    }

    private boolean P() {
        String string;
        String str;
        SharedPreferences sharedPreferences = q().getSharedPreferences(com.getcapacitor.plugin.WebView.WEBVIEW_PREFS_NAME, 0);
        String string2 = sharedPreferences.getString("lastBinaryVersionCode", null);
        String string3 = sharedPreferences.getString("lastBinaryVersionName", null);
        try {
            PackageInfo packageInfoA = h7.d.a(q().getPackageManager(), q().getPackageName());
            string = Integer.toString((int) s3.a.a(packageInfoA));
            try {
                str = packageInfoA.versionName;
            } catch (Exception e10) {
                l0.e("Unable to get package info", e10);
                str = "";
            }
        } catch (Exception e11) {
            l0.e("Unable to get package info", e11);
            string = "";
            str = "";
        }
        if (string.equals(string2) && str.equals(string3)) {
            return false;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString("lastBinaryVersionCode", string);
        editorEdit.putString("lastBinaryVersionName", str);
        editorEdit.putString(com.getcapacitor.plugin.WebView.CAP_SERVER_PATH, "");
        editorEdit.apply();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q(x0 x0Var, String str, v0 v0Var) {
        try {
            x0Var.g(str, v0Var);
            if (v0Var.p()) {
                s0(v0Var);
            }
        } catch (f0 e10) {
            l0.e("Unable to execute plugin method", e10);
        } catch (y0 e11) {
            l0.e("Unable to execute plugin method", e11);
        } catch (Exception e12) {
            l0.e("Serious error executing plugin", e12);
            throw new RuntimeException(e12);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R(String str, ValueCallback valueCallback) {
        this.f7627k.evaluateJavascript(str, valueCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S() {
        this.f7627k.loadUrl(this.f7622f);
    }

    private void U() {
        String string;
        h1 h1Var = new h1(this.f7618b, this, u(), this.f7626j, this.f7617a.o());
        this.f7620d = h1Var;
        h1Var.k("public");
        l0.a("Loading app at " + this.f7622f);
        this.f7627k.setWebChromeClient(new a0(this));
        this.f7627k.setWebViewClient(this.f7631o);
        if (!M() && !P() && (string = q().getSharedPreferences(com.getcapacitor.plugin.WebView.WEBVIEW_PREFS_NAME, 0).getString(com.getcapacitor.plugin.WebView.CAP_SERVER_PATH, null)) != null && !string.isEmpty() && new File(string).exists()) {
            z0(string);
        }
        if (!O()) {
            String strR = r();
            if (strR != null) {
                this.f7627k.loadUrl(strR);
                return;
            }
            l0.c("System WebView is not supported");
        }
        this.f7627k.loadUrl(this.f7622f);
    }

    private void V(Class cls) {
        l0.c("NativePlugin " + cls.getName() + " is invalid. Ensure the @CapacitorPlugin annotation exists on the plugin class and the class extends Plugin");
    }

    private void W(Class cls, Exception exc) {
        l0.e("NativePlugin " + cls.getName() + " failed to load", exc);
    }

    public static /* synthetic */ void d(String str) {
    }

    public static /* synthetic */ void e(String str) {
    }

    private String i0(Class cls) {
        String strJ0 = j0(cls);
        String simpleName = cls.getSimpleName();
        if (strJ0 == null) {
            return null;
        }
        if (strJ0.equals("")) {
            strJ0 = simpleName;
        }
        l0.a("Registering plugin instance: " + strJ0);
        return strJ0;
    }

    private String j0(Class cls) {
        d7.b bVar = (d7.b) cls.getAnnotation(d7.b.class);
        return bVar == null ? v(cls) : bVar.name();
    }

    private int k(PackageManager packageManager, String str) {
        try {
            return Integer.parseInt(h7.d.a(packageManager, str).versionName.split("\\.")[0]);
        } catch (Exception e10) {
            l0.n(String.format("Unable to get package info for '%s' with err '%s'", str, e10));
            return 0;
        }
    }

    private void k0() {
        m0(CapacitorCookies.class);
        m0(com.getcapacitor.plugin.WebView.class);
        m0(CapacitorHttp.class);
        Iterator it = this.f7636t.iterator();
        while (it.hasNext()) {
            m0((Class) it.next());
        }
        Iterator it2 = this.f7637u.iterator();
        while (it2.hasNext()) {
            n0((u0) it2.next());
        }
    }

    private i0 u() {
        try {
            return new i0(h0.i(this.f7618b, this.f7617a.r(), N()), h0.d(this.f7618b), h0.j(this.f7638v.values()), h0.e(this.f7618b), h0.f(this.f7618b), h0.g(this.f7618b), "window.WEBVIEW_SERVER_URL = '" + this.f7621e + "';");
        } catch (Exception e10) {
            l0.e("Unable to export Capacitor JS. App will not function!", e10);
            return null;
        }
    }

    private String v(Class cls) {
        q0 q0Var = (q0) cls.getAnnotation(q0.class);
        if (q0Var != null) {
            return q0Var.name();
        }
        l0.c("Plugin doesn't have the @CapacitorPlugin annotation. Please add it");
        return null;
    }

    private void v0() {
        String[] strArrC = this.f7617a.c();
        String strS = s();
        this.f7625i.add(F() + "://" + strS);
        if (H() != null) {
            this.f7625i.add(H());
        }
        if (strArrC != null) {
            for (String str : strArrC) {
                if (str.startsWith("http")) {
                    this.f7625i.add(str);
                } else {
                    this.f7625i.add("https://" + str);
                }
            }
            this.f7626j.addAll(Arrays.asList(strArrC));
        }
        this.f7624h = h7.a.c.b(strArrC);
    }

    public x0 A(String str) {
        return (x0) this.f7638v.get(str);
    }

    void A0(List list) {
        this.A = list;
    }

    v0 B() {
        v0 v0Var = this.f7641y;
        this.f7641y = null;
        return v0Var;
    }

    public boolean B0() {
        return this.f7630n.a("KeepRunning", true);
    }

    public x0 C(int i10) {
        for (Object value : this.f7638v.values()) {
            x0 x0Var = (x0) value;
            d7.b bVarE = x0Var.e();
            int i11 = 0;
            if (bVarE == null) {
                q0 q0VarC = x0Var.c();
                if (q0VarC != null) {
                    if (q0VarC.permissionRequestCode() != i10) {
                        int[] iArrRequestCodes = q0VarC.requestCodes();
                        int length = iArrRequestCodes.length;
                        while (i11 < length) {
                            if (iArrRequestCodes[i11] != i10) {
                                i11++;
                            }
                        }
                    }
                    return x0Var;
                }
                continue;
            } else {
                int[] iArrRequestCodes2 = bVarE.requestCodes();
                int length2 = iArrRequestCodes2.length;
                while (i11 < length2) {
                    if (iArrRequestCodes2[i11] == i10) {
                        return x0Var;
                    }
                    i11++;
                }
            }
        }
        return null;
    }

    public void C0(v0 v0Var, Intent intent, int i10) {
        l0.a("Starting activity for result");
        this.f7641y = v0Var;
        l().startActivityForResult(intent, i10);
    }

    d1 D() {
        return null;
    }

    public void D0(String str, String str2) {
        h("window.Capacitor.triggerEvent(\"" + str + "\", \"" + str2 + "\")", new ValueCallback() { // from class: com.getcapacitor.e
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                h.d((String) obj);
            }
        });
    }

    public v0 E(String str) {
        if (str == null) {
            return null;
        }
        return (v0) this.f7639w.get(str);
    }

    public void E0(String str, String str2, String str3) {
        h("window.Capacitor.triggerEvent(\"" + str + "\", \"" + str2 + "\", " + str3 + ")", new ValueCallback() { // from class: com.getcapacitor.g
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                h.e((String) obj);
            }
        });
    }

    public String F() {
        return this.f7617a.d();
    }

    public void F0(String str, String str2) {
        E0(str, "window", str2);
    }

    public String G() {
        return this.f7620d.f();
    }

    protected boolean G0(u0 u0Var, v0 v0Var, Map map) {
        SharedPreferences sharedPreferences = q().getSharedPreferences("PluginPermStates", 0);
        for (Object value : map.entrySet()) {
            Map.Entry entry = (Map.Entry) value;
            String str = (String) entry.getKey();
            if (!((Boolean) entry.getValue()).booleanValue()) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                if (q3.b.n(l(), str)) {
                    editorEdit.putString(str, r0.PROMPT_WITH_RATIONALE.toString());
                } else {
                    editorEdit.putString(str, r0.DENIED.toString());
                }
                editorEdit.apply();
            } else if (sharedPreferences.getString(str, null) != null) {
                SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                editorEdit2.remove(str);
                editorEdit2.apply();
            }
        }
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        if (h7.f.d(q(), strArr)) {
            return true;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Missing the following permissions in AndroidManifest.xml:\n");
        for (String str2 : h7.f.b(q(), strArr)) {
            sb2.append(str2 + "\n");
        }
        v0Var.q(sb2.toString());
        return false;
    }

    public String H() {
        return this.f7617a.m();
    }

    public WebView I() {
        return this.f7627k;
    }

    List J() {
        return this.A;
    }

    public void K(Exception exc) {
        if (exc instanceof SocketTimeoutException) {
            l0.e("Unable to load app. Ensure the server is running at " + this.f7622f + ", or modify the appUrl setting in capacitor.config.json (make sure to npx cap copy after to commit changes).", exc);
        }
    }

    public boolean M() {
        return this.f7630n.a("DisableDeploy", false);
    }

    public boolean N() {
        return (l().getApplicationInfo().flags & 2) != 0;
    }

    public boolean O() {
        PackageManager packageManager = q().getPackageManager();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
            Matcher matcher = Pattern.compile("(\\d+)").matcher(currentWebViewPackage.versionName);
            if (matcher.find()) {
                int i11 = Integer.parseInt(matcher.group(0));
                if (currentWebViewPackage.packageName.equals("com.huawei.webview")) {
                    return i11 >= this.f7617a.i();
                }
                if (i11 >= this.f7617a.j()) {
                    return true;
                }
            }
            return false;
        }
        try {
            return Integer.parseInt(h7.d.a(packageManager, i10 >= 24 ? "com.android.chrome" : "com.google.android.webview").versionName.split("\\.")[0]) >= this.f7617a.j();
        } catch (Exception e10) {
            l0.n("Unable to get package info for 'com.google.android.webview'" + e10.toString());
            try {
                return Integer.parseInt(h7.d.a(packageManager, "com.android.webview").versionName.split("\\.")[0]) >= this.f7617a.j();
            } catch (Exception e11) {
                l0.n("Unable to get package info for 'com.android.webview'" + e11.toString());
                return k(packageManager, "com.amazon.webview.chromium") >= this.f7617a.j();
            }
        }
    }

    public boolean T(Uri uri) {
        Boolean boolShouldOverrideLoad;
        Iterator it = this.f7638v.entrySet().iterator();
        while (it.hasNext()) {
            u0 u0VarB = ((x0) ((Map.Entry) it.next()).getValue()).b();
            if (u0VarB != null && (boolShouldOverrideLoad = u0VarB.shouldOverrideLoad(uri)) != null) {
                return boolShouldOverrideLoad.booleanValue();
            }
        }
        if (uri.getScheme().equals("data")) {
            return false;
        }
        Uri uri2 = Uri.parse(this.f7622f);
        if ((uri2.getHost().equals(uri.getHost()) && uri.getScheme().equals(uri2.getScheme())) || this.f7624h.a(uri.getHost())) {
            return false;
        }
        try {
            q().startActivity(new Intent("android.intent.action.VIEW", uri));
            return true;
        } catch (ActivityNotFoundException unused) {
            return true;
        }
    }

    boolean X(int i10, int i11, Intent intent) {
        x0 x0VarC = C(i10);
        if (x0VarC == null || x0VarC.b() == null) {
            l0.a("Unable to find a Capacitor plugin to handle requestCode, trying Cordova plugins " + i10);
            return this.f7628l.onActivityResult(i10, i11, intent);
        }
        if (x0VarC.b().getSavedCall() == null && this.f7641y != null) {
            x0VarC.b().saveCall(this.f7641y);
        }
        x0VarC.b().handleOnActivityResult(i10, i11, intent);
        this.f7641y = null;
        return true;
    }

    public void Y(Configuration configuration) {
        Iterator it = this.f7638v.values().iterator();
        while (it.hasNext()) {
            ((x0) it.next()).b().handleOnConfigurationChanged(configuration);
        }
    }

    public void Z() {
        Iterator it = this.f7638v.values().iterator();
        while (it.hasNext()) {
            ((x0) it.next()).b().handleOnDestroy();
        }
        this.f7634r.quitSafely();
        xd.m mVar = this.f7629m;
        if (mVar != null) {
            mVar.handleDestroy();
        }
    }

    public void a0() {
        this.f7627k.removeAllViews();
        this.f7627k.destroy();
    }

    public void b0(Intent intent) {
        Iterator it = this.f7638v.values().iterator();
        while (it.hasNext()) {
            ((x0) it.next()).b().handleOnNewIntent(intent);
        }
        xd.m mVar = this.f7629m;
        if (mVar != null) {
            mVar.onNewIntent(intent);
        }
    }

    public void c0() {
        Iterator it = this.f7638v.values().iterator();
        while (it.hasNext()) {
            ((x0) it.next()).b().handleOnPause();
        }
        if (this.f7629m != null) {
            this.f7629m.handlePause(B0() || this.f7628l.getActivityResultCallback() != null);
        }
    }

    boolean d0(int i10, String[] strArr, int[] iArr) {
        x0 x0VarC = C(i10);
        if (x0VarC != null) {
            if (x0VarC.e() != null) {
                return false;
            }
            x0VarC.b().handleRequestPermissionsResult(i10, strArr, iArr);
            return true;
        }
        l0.a("Unable to find a Capacitor plugin to handle permission requestCode, trying Cordova plugins " + i10);
        try {
            return this.f7628l.handlePermissionResult(i10, strArr, iArr);
        } catch (JSONException e10) {
            l0.a("Error on Cordova plugin permissions request " + e10.getMessage());
            return false;
        }
    }

    public void e0() {
        Iterator it = this.f7638v.values().iterator();
        while (it.hasNext()) {
            ((x0) it.next()).b().handleOnRestart();
        }
    }

    public void f(g1 g1Var) {
        this.A.add(g1Var);
    }

    public void f0() {
        Iterator it = this.f7638v.values().iterator();
        while (it.hasNext()) {
            ((x0) it.next()).b().handleOnResume();
        }
        xd.m mVar = this.f7629m;
        if (mVar != null) {
            mVar.handleResume(B0());
        }
    }

    public void g(String str, final String str2, final v0 v0Var) {
        try {
            final x0 x0VarA = A(str);
            if (x0VarA == null) {
                l0.c("unable to find plugin : " + str);
                v0Var.a("unable to find plugin : " + str);
                return;
            }
            if (l0.j()) {
                l0.l("callback: " + v0Var.f() + ", pluginId: " + x0VarA.a() + ", methodName: " + str2 + ", methodData: [redacted]");
            }
            this.f7635s.post(new c(this, x0VarA, str2, v0Var));
        } catch (Exception e10) {
            l0.d(l0.k("callPluginMethod"), "error : " + e10, null);
            v0Var.a(e10.toString());
        }
    }

    public void g0() {
        Iterator it = this.f7638v.values().iterator();
        while (it.hasNext()) {
            ((x0) it.next()).b().handleOnStart();
        }
        xd.m mVar = this.f7629m;
        if (mVar != null) {
            mVar.handleStart();
        }
    }

    public void h(final String str, final ValueCallback valueCallback) {
        new Handler(this.f7618b.getMainLooper()).post(new d(this, str, valueCallback));
    }

    public void h0() {
        Iterator it = this.f7638v.values().iterator();
        while (it.hasNext()) {
            ((x0) it.next()).b().handleOnStop();
        }
        xd.m mVar = this.f7629m;
        if (mVar != null) {
            mVar.handleStop();
        }
    }

    public void i(Runnable runnable) {
        this.f7635s.post(runnable);
    }

    public void j(Runnable runnable) {
        new Handler(this.f7618b.getMainLooper()).post(runnable);
    }

    public androidx.appcompat.app.c l() {
        return this.f7618b;
    }

    public f.c l0(g.a aVar, f.b bVar) {
        androidx.fragment.app.i iVar = this.f7619c;
        return iVar != null ? (f.c) iVar.m1(aVar, bVar) : this.f7618b.Z(aVar, bVar);
    }

    public Set m() {
        return this.f7625i;
    }

    public void m0(Class cls) {
        String strI0 = i0(cls);
        if (strI0 == null) {
            return;
        }
        try {
            this.f7638v.put(strI0, new x0(this, cls));
        } catch (e0 unused) {
            V(cls);
        } catch (y0 e10) {
            W(cls, e10);
        }
    }

    public b n() {
        return this.f7632p;
    }

    public void n0(u0 u0Var) {
        Class<?> cls = u0Var.getClass();
        String strI0 = i0(cls);
        if (strI0 == null) {
            return;
        }
        try {
            this.f7638v.put(strI0, new x0(this, u0Var));
        } catch (e0 unused) {
            V(cls);
        }
    }

    public h7.a o() {
        return this.f7624h;
    }

    public void o0(v0 v0Var) {
        p0(v0Var.f());
    }

    public c0 p() {
        return this.f7617a;
    }

    public void p0(String str) {
        this.f7639w.remove(str);
    }

    public Context q() {
        return this.f7618b;
    }

    public void q0() {
        this.f7639w = new HashMap();
    }

    public String r() {
        String strG = this.f7617a.g();
        if (strG == null || strG.trim().isEmpty()) {
            return null;
        }
        String strS = s();
        return (F() + "://" + strS) + "/" + strG;
    }

    public void r0(Bundle bundle) {
        String string = bundle.getString("capacitorLastActivityPluginId");
        String string2 = bundle.getString("capacitorLastActivityPluginMethod");
        String string3 = bundle.getString("capacitorLastPluginCallOptions");
        if (string != null) {
            if (string3 != null) {
                try {
                    this.f7641y = new v0(this.f7633q, string, "-1", string2, new j0(string3));
                } catch (JSONException e10) {
                    l0.e("Unable to restore plugin call, unable to parse persisted JSON object", e10);
                }
            }
            Bundle bundle2 = bundle.getBundle("capacitorLastPluginCallBundle");
            x0 x0VarA = A(string);
            if (bundle2 == null || x0VarA == null) {
                l0.c("Unable to restore last plugin call");
            } else {
                x0VarA.b().restoreState(bundle2);
            }
        }
    }

    public String s() {
        return this.f7617a.h();
    }

    public void s0(v0 v0Var) {
        this.f7639w.put(v0Var.f(), v0Var);
    }

    public Uri t() {
        return this.f7642z;
    }

    public void t0(Bundle bundle) {
        x0 x0VarA;
        l0.a("Saving instance state!");
        v0 v0Var = this.f7641y;
        if (v0Var == null || (x0VarA = A(v0Var.m())) == null) {
            return;
        }
        Bundle bundleSaveInstanceState = x0VarA.b().saveInstanceState();
        if (bundleSaveInstanceState != null) {
            bundle.putString("capacitorLastActivityPluginId", v0Var.m());
            bundle.putString("capacitorLastActivityPluginMethod", v0Var.j());
            bundle.putString("capacitorLastPluginCallOptions", v0Var.g().toString());
            bundle.putBundle("capacitorLastPluginCallBundle", bundleSaveInstanceState);
            return;
        }
        l0.c("Couldn't save last " + v0Var.m() + "'s Plugin " + v0Var.j() + " call");
    }

    protected void u0(v0 v0Var) {
        if (v0Var != null) {
            if (!this.f7640x.containsKey(v0Var.m())) {
                this.f7640x.put(v0Var.m(), new LinkedList());
            }
            ((LinkedList) this.f7640x.get(v0Var.m())).add(v0Var.f());
            s0(v0Var);
        }
    }

    public h1 w() {
        return this.f7620d;
    }

    protected void w0(xd.m mVar) {
        this.f7629m = mVar;
    }

    public String x() {
        return this.f7621e;
    }

    void x0(v0 v0Var) {
        this.f7641y = v0Var;
    }

    protected v0 y(String str) {
        LinkedList linkedList = (LinkedList) this.f7640x.get(str);
        return E(linkedList != null ? (String) linkedList.poll() : null);
    }

    void y0(d1 d1Var) {
    }

    protected Map z(u0 u0Var) {
        r0 r0VarF;
        HashMap map = new HashMap();
        for (d7.c cVar : u0Var.getPluginHandle().e().permissions()) {
            if (cVar.strings().length == 0 || (cVar.strings().length == 1 && cVar.strings()[0].isEmpty())) {
                String strAlias = cVar.alias();
                if (!strAlias.isEmpty() && ((r0) map.get(strAlias)) == null) {
                    map.put(strAlias, r0.GRANTED);
                }
            } else {
                for (String str : cVar.strings()) {
                    String strAlias2 = cVar.alias().isEmpty() ? str : cVar.alias();
                    if (r3.a.a(q(), str) == 0) {
                        r0VarF = r0.GRANTED;
                    } else {
                        r0 r0Var = r0.PROMPT;
                        String string = q().getSharedPreferences("PluginPermStates", 0).getString(str, null);
                        r0VarF = string != null ? r0.f(string) : r0Var;
                    }
                    r0 r0Var2 = (r0) map.get(strAlias2);
                    if (r0Var2 == null || r0Var2 == r0.GRANTED) {
                        map.put(strAlias2, r0VarF);
                    }
                }
            }
        }
        return map;
    }

    public void z0(String str) {
        this.f7620d.l(str);
        this.f7627k.post(new __NativeAlias_f_com_getcapacitor(this));
    }

    private h(androidx.appcompat.app.c cVar, e1 e1Var, androidx.fragment.app.i iVar, WebView webView, List list, List list2, MockCordovaInterfaceImpl mockCordovaInterfaceImpl, org.apache.cordova.e eVar, xd.l lVar, c0 c0Var) {
        this.f7625i = new HashSet();
        this.f7626j = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("CapacitorPlugins");
        this.f7634r = handlerThread;
        this.f7635s = null;
        this.f7638v = new HashMap();
        this.f7639w = new HashMap();
        this.f7640x = new HashMap();
        this.A = new ArrayList();
        this.f7632p = new b();
        this.f7618b = cVar;
        this.f7619c = iVar;
        this.f7627k = webView;
        this.f7631o = new b0(this);
        this.f7636t = list;
        this.f7637u = list2;
        this.f7628l = mockCordovaInterfaceImpl;
        this.f7630n = lVar;
        handlerThread.start();
        this.f7635s = new Handler(handlerThread.getLooper());
        c0Var = c0Var == null ? c0.w(l()) : c0Var;
        this.f7617a = c0Var;
        l0.h(c0Var);
        L();
        v0();
        this.f7633q = new p0(this, webView, eVar);
        this.f7642z = cVar.getIntent().getData();
        k0();
        U();
    }


    public static void a(h bridge, x0 plugin, String method, v0 callback) {
        bridge.Q(plugin, method, callback);
    }

    public static void b(h bridge) {
        bridge.S();
    }

    public static void c(h bridge, String script, android.webkit.ValueCallback callback) {
        bridge.R(script, callback);
    }
}
