package xd;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f23301a = 6;

    public static void a(String str, String str2) {
        if (3 >= f23301a) {
            Log.d(str, str2);
        }
    }

    public static void b(String str, String str2, Object... objArr) {
        if (3 >= f23301a) {
            Log.d(str, String.format(str2, objArr));
        }
    }

    public static void c(String str, String str2) {
        if (6 >= f23301a) {
            Log.e(str, str2);
        }
    }

    public static void d(String str, String str2, Throwable th) {
        if (6 >= f23301a) {
            Log.e(str, str2, th);
        }
    }

    public static void e(String str, String str2) {
        if (4 >= f23301a) {
            Log.i(str, str2);
        }
    }

    public static void f(String str, String str2) {
        if (5 >= f23301a) {
            Log.w(str, str2);
        }
    }

    public static void g(String str, Throwable th) {
        if (5 >= f23301a) {
            Log.w(str, th);
        }
    }
}
