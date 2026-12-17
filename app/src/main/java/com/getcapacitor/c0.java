package com.getcapacitor;

import android.content.Context;
import android.content.res.AssetManager;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f7575b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String[] f7578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f7579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f7580g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f7581h;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f7590q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f7591r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f7574a = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f7576c = "localhost";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f7577d = "http";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f7582i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f7583j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f7584k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f7585l = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f7586m = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f7587n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f7588o = 60;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f7589p = 10;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Map f7592s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private JSONObject f7593t = new JSONObject();

    private c0() {
    }

    private void a(Context context) {
        boolean z10 = (context == null || (context.getApplicationInfo().flags & 2) == 0) ? false : true;
        this.f7574a = h7.e.b(this.f7593t, "server.html5mode", this.f7574a);
        this.f7575b = h7.e.g(this.f7593t, "server.url", null);
        this.f7576c = h7.e.g(this.f7593t, "server.hostname", this.f7576c);
        this.f7590q = h7.e.g(this.f7593t, "server.errorPath", null);
        String strG = h7.e.g(this.f7593t, "server.androidScheme", this.f7577d);
        if (x(strG)) {
            this.f7577d = strG;
        }
        this.f7578e = h7.e.a(this.f7593t, "server.allowNavigation", null);
        JSONObject jSONObject = this.f7593t;
        this.f7579f = h7.e.g(jSONObject, "android.overrideUserAgent", h7.e.g(jSONObject, "overrideUserAgent", null));
        JSONObject jSONObject2 = this.f7593t;
        this.f7580g = h7.e.g(jSONObject2, "android.appendUserAgent", h7.e.g(jSONObject2, "appendUserAgent", null));
        JSONObject jSONObject3 = this.f7593t;
        this.f7581h = h7.e.g(jSONObject3, "android.backgroundColor", h7.e.g(jSONObject3, "backgroundColor", null));
        JSONObject jSONObject4 = this.f7593t;
        this.f7582i = h7.e.b(jSONObject4, "android.allowMixedContent", h7.e.b(jSONObject4, "allowMixedContent", this.f7582i));
        this.f7588o = h7.e.e(this.f7593t, "android.minWebViewVersion", 60);
        this.f7589p = h7.e.e(this.f7593t, "android.minHuaweiWebViewVersion", 10);
        this.f7583j = h7.e.b(this.f7593t, "android.captureInput", this.f7583j);
        this.f7587n = h7.e.b(this.f7593t, "android.useLegacyBridge", this.f7587n);
        this.f7584k = h7.e.b(this.f7593t, "android.webContentsDebuggingEnabled", z10);
        JSONObject jSONObject5 = this.f7593t;
        String lowerCase = h7.e.g(jSONObject5, "android.loggingBehavior", h7.e.g(jSONObject5, "loggingBehavior", "debug")).toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (lowerCase.equals("none")) {
            this.f7585l = false;
        } else if (lowerCase.equals("production")) {
            this.f7585l = true;
        } else {
            this.f7585l = z10;
        }
        this.f7586m = h7.e.b(this.f7593t, "android.initialFocus", this.f7586m);
        this.f7592s = b(h7.e.f(this.f7593t, "plugins"));
    }

    private static Map b(JSONObject jSONObject) {
        HashMap map = new HashMap();
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    map.put(next, new w0(jSONObject.getJSONObject(next)));
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
            }
        }
        return map;
    }

    private void v(AssetManager assetManager, String str) {
        if (str == null) {
            str = "";
        } else if (str.charAt(str.length() - 1) != '/') {
            str = str + "/";
        }
        try {
            this.f7593t = new JSONObject(d0.a(assetManager, str + "capacitor.config.json"));
        } catch (IOException e10) {
            l0.e("Unable to load capacitor.config.json. Run npx cap copy first", e10);
        } catch (JSONException e11) {
            l0.e("Unable to parse capacitor.config.json. Make sure it's valid json", e11);
        }
    }

    public static c0 w(Context context) {
        c0 c0Var = new c0();
        if (context == null) {
            l0.c("Capacitor Config could not be created from file. Context must not be null.");
            return c0Var;
        }
        c0Var.v(context.getAssets(), null);
        c0Var.a(context);
        return c0Var;
    }

    private boolean x(String str) {
        if (Arrays.asList("file", "ftp", "ftps", "ws", "wss", "about", "blob", "data").contains(str)) {
            l0.n(str + " is not an allowed scheme.  Defaulting to http.");
            return false;
        }
        if (str.equals("http") || str.equals("https")) {
            return true;
        }
        l0.n("Using a non-standard scheme: " + str + " for Android. This is known to cause issues as of Android Webview 117.");
        return true;
    }

    public String[] c() {
        return this.f7578e;
    }

    public String d() {
        return this.f7577d;
    }

    public String e() {
        return this.f7580g;
    }

    public String f() {
        return this.f7581h;
    }

    public String g() {
        return this.f7590q;
    }

    public String h() {
        return this.f7576c;
    }

    public int i() {
        int i10 = this.f7589p;
        if (i10 >= 10) {
            return i10;
        }
        l0.n("Specified minimum Huawei webview version is too low, defaulting to 10");
        return 10;
    }

    public int j() {
        int i10 = this.f7588o;
        if (i10 >= 55) {
            return i10;
        }
        l0.n("Specified minimum webview version is too low, defaulting to 55");
        return 55;
    }

    public String k() {
        return this.f7579f;
    }

    public w0 l(String str) {
        w0 w0Var = (w0) this.f7592s.get(str);
        return w0Var == null ? new w0(new JSONObject()) : w0Var;
    }

    public String m() {
        return this.f7575b;
    }

    public String n() {
        return this.f7591r;
    }

    public boolean o() {
        return this.f7574a;
    }

    public boolean p() {
        return this.f7586m;
    }

    public boolean q() {
        return this.f7583j;
    }

    public boolean r() {
        return this.f7585l;
    }

    public boolean s() {
        return this.f7582i;
    }

    public boolean t() {
        return this.f7587n;
    }

    public boolean u() {
        return this.f7584k;
    }
}
