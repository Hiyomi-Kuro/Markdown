package androidx.compose.ui.graphics;

import m9.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f2426a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f2427b = D(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f2428c = D(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f2429d = D(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f2430e = D(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f2431f = D(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f2432g = D(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f2433h = D(6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f2434i = D(7);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f2435j = D(8);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f2436k = D(9);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f2437l = D(10);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f2438m = D(11);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f2439n = D(12);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f2440o = D(13);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f2441p = D(14);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f2442q = D(15);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f2443r = D(16);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f2444s = D(17);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f2445t = D(18);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f2446u = D(19);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f2447v = D(20);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f2448w = D(21);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f2449x = D(22);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f2450y = D(23);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f2451z = D(24);
    private static final int A = D(25);
    private static final int B = D(26);
    private static final int C = D(27);
    private static final int D = D(28);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final int A() {
            return c.D(7);
        }

        public final int B() {
            return c.D(3);
        }

        public final int C() {
            return c.D(11);
        }

        public final int a() {
            return c.D(0);
        }

        public final int b() {
            return c.D(27);
        }

        public final int c() {
            return c.D(19);
        }

        public final int d() {
            return c.D(18);
        }

        public final int e() {
            return c.D(16);
        }

        public final int f() {
            return c.D(22);
        }

        public final int g() {
            return c.D(2);
        }

        public final int h() {
            return c.D(10);
        }

        public final int i() {
            return c.D(6);
        }

        public final int j() {
            return c.D(8);
        }

        public final int k() {
            return c.D(4);
        }

        public final int l() {
            return c.D(23);
        }

        public final int m() {
            return c.D(20);
        }

        public final int n() {
            return c.D(25);
        }

        public final int o() {
            return c.D(17);
        }

        public final int p() {
            return c.D(28);
        }

        public final int q() {
            return c.D(13);
        }

        public final int r() {
            return c.D(24);
        }

        public final int s() {
            return c.D(15);
        }

        public final int t() {
            return c.D(12);
        }

        public final int u() {
            return c.D(26);
        }

        public final int v() {
            return c.D(14);
        }

        public final int w() {
            return c.D(21);
        }

        public final int x() {
            return c.D(1);
        }

        public final int y() {
            return c.D(9);
        }

        public final int z() {
            return c.D(5);
        }

        private a() {
        }
    }

    public static int D(int i10) {
        return i10;
    }

    public static final boolean E(int i10, int i11) {
        return i10 == i11;
    }

    public static int F(int i10) {
        return i10;
    }

    public static String G(int i10) {
        if (E(i10, f2427b)) {
            return "Clear";
        }
        if (E(i10, f2428c)) {
            return "Src";
        }
        if (E(i10, f2429d)) {
            return "Dst";
        }
        if (E(i10, f2430e)) {
            return "SrcOver";
        }
        if (E(i10, f2431f)) {
            return "DstOver";
        }
        if (E(i10, f2432g)) {
            return "SrcIn";
        }
        if (E(i10, f2433h)) {
            return "DstIn";
        }
        if (E(i10, f2434i)) {
            return "SrcOut";
        }
        if (E(i10, f2435j)) {
            return "DstOut";
        }
        if (E(i10, f2436k)) {
            return "SrcAtop";
        }
        if (E(i10, f2437l)) {
            return "DstAtop";
        }
        if (E(i10, f2438m)) {
            return "Xor";
        }
        if (E(i10, f2439n)) {
            return "Plus";
        }
        if (E(i10, f2440o)) {
            return "Modulate";
        }
        if (E(i10, f2441p)) {
            return "Screen";
        }
        if (E(i10, f2442q)) {
            return "Overlay";
        }
        if (E(i10, f2443r)) {
            return "Darken";
        }
        if (E(i10, f2444s)) {
            return "Lighten";
        }
        if (E(i10, f2445t)) {
            return "ColorDodge";
        }
        if (E(i10, f2446u)) {
            return "ColorBurn";
        }
        if (E(i10, f2447v)) {
            return "HardLight";
        }
        if (E(i10, f2448w)) {
            return "Softlight";
        }
        if (E(i10, f2449x)) {
            return "Difference";
        }
        if (E(i10, f2450y)) {
            return "Exclusion";
        }
        if (E(i10, f2451z)) {
            return "Multiply";
        }
        if (E(i10, A)) {
            return "Hue";
        }
        if (E(i10, B)) {
            return "Saturation";
        }
        if (E(i10, C)) {
            return "Color";
        }
        return E(i10, D) ? "Luminosity" : "Unknown";
    }
    public static final int A() {
        return f2426a.A();
    }

    public static final int B() {
        return f2426a.B();
    }

    public static final int C() {
        return f2426a.C();
    }

    public static final int a() {
        return f2426a.a();
    }

    public static final int b() {
        return f2426a.b();
    }

    public static final int c() {
        return f2426a.c();
    }

    public static final int d() {
        return f2426a.d();
    }

    public static final int e() {
        return f2426a.e();
    }

    public static final int f() {
        return f2426a.f();
    }

    public static final int g() {
        return f2426a.g();
    }

    public static final int h() {
        return f2426a.h();
    }

    public static final int i() {
        return f2426a.i();
    }

    public static final int j() {
        return f2426a.j();
    }

    public static final int k() {
        return f2426a.k();
    }

    public static final int l() {
        return f2426a.l();
    }

    public static final int m() {
        return f2426a.m();
    }

    public static final int n() {
        return f2426a.n();
    }

    public static final int o() {
        return f2426a.o();
    }

    public static final int p() {
        return f2426a.p();
    }

    public static final int q() {
        return f2426a.q();
    }

    public static final int r() {
        return f2426a.r();
    }

    public static final int s() {
        return f2426a.s();
    }

    public static final int t() {
        return f2426a.t();
    }

    public static final int u() {
        return f2426a.u();
    }

    public static final int v() {
        return f2426a.v();
    }

    public static final int w() {
        return f2426a.w();
    }

    public static final int x() {
        return f2426a.x();
    }

    public static final int y() {
        return f2426a.y();
    }

    public static final int z() {
        return f2426a.z();
    }

}
