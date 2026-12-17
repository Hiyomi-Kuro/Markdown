package z3;

import android.os.Build;
import android.os.ext.SdkExtensions;
import java.util.Locale;
import kotlin.time.DurationKt;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f24274a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f24275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f24276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f24277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f24278e;

    /* JADX INFO: renamed from: z3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class C0415a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0415a f24279a = new C0415a();

        private C0415a() {
        }

        public final int a(int i10) {
            return SdkExtensions.getExtensionVersion(i10);
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        f24275b = i10 >= 30 ? C0415a.f24279a.a(30) : 0;
        f24276c = i10 >= 30 ? C0415a.f24279a.a(31) : 0;
        f24277d = i10 >= 30 ? C0415a.f24279a.a(33) : 0;
        f24278e = i10 >= 30 ? C0415a.f24279a.a(DurationKt.NANOS_IN_MILLIS) : 0;
    }

    private a() {
    }

    public static final boolean a(String str, String str2) {
        t.e(str, "codename");
        t.e(str2, "buildCodename");
        if (t.a("REL", str2)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        String upperCase = str2.toUpperCase(locale);
        t.d(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        String upperCase2 = str.toUpperCase(locale);
        t.d(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        return upperCase.compareTo(upperCase2) >= 0;
    }

    public static final boolean b() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            return true;
        }
        if (i10 < 30) {
            return false;
        }
        String str = Build.VERSION.CODENAME;
        t.d(str, "CODENAME");
        return a("S", str);
    }

    public static final boolean c() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33) {
            return true;
        }
        if (i10 < 32) {
            return false;
        }
        String str = Build.VERSION.CODENAME;
        t.d(str, "CODENAME");
        return a("Tiramisu", str);
    }

    public static final boolean d() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 35) {
            return true;
        }
        if (i10 < 34) {
            return false;
        }
        String str = Build.VERSION.CODENAME;
        t.d(str, "CODENAME");
        return a("VanillaIceCream", str);
    }
}
