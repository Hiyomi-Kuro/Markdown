package com.getcapacitor;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static c0 f7683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static l0 f7684b;

    public static void a(String str) {
        b("Capacitor", str);
    }

    public static void b(String str, String str2) {
        if (j()) {
            Log.d(str, str2);
        }
    }

    public static void c(String str) {
        d("Capacitor", str, null);
    }

    public static void d(String str, String str2, Throwable th) {
        if (j()) {
            Log.e(str, str2, th);
        }
    }

    public static void e(String str, Throwable th) {
        d("Capacitor", str, th);
    }

    private static l0 f() {
        if (f7684b == null) {
            f7684b = new l0();
        }
        return f7684b;
    }

    public static void g(String str, String str2) {
        if (j()) {
            Log.i(str, str2);
        }
    }

    public static void h(c0 c0Var) {
        f().i(c0Var);
    }

    private void i(c0 c0Var) {
        f7683a = c0Var;
    }

    public static boolean j() {
        c0 c0Var = f7683a;
        return c0Var == null || c0Var.r();
    }

    public static String k(String... strArr) {
        if (strArr == null || strArr.length <= 0) {
            return "Capacitor";
        }
        return "Capacitor/" + TextUtils.join("/", strArr);
    }

    public static void l(String str) {
        m("Capacitor", str);
    }

    public static void m(String str, String str2) {
        if (j()) {
            Log.v(str, str2);
        }
    }

    public static void n(String str) {
        o("Capacitor", str);
    }

    public static void o(String str, String str2) {
        if (j()) {
            Log.w(str, str2);
        }
    }
}
