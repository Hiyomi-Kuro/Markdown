package s1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class k {
    private static final f0 A;
    private static final c B;
    private static final c[] C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f18063a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float[] f18064b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float[] f18065c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float[] f18066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final h0 f18067e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final h0 f18068f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final h0 f18069g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final h0 f18070h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final f0 f18071i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final f0 f18072j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final f0 f18073k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final f0 f18074l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final f0 f18075m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final f0 f18076n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final f0 f18077o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final f0 f18078p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final f0 f18079q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final f0 f18080r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final f0 f18081s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final f0 f18082t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final f0 f18083u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final f0 f18084v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final c f18085w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final c f18086x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final f0 f18087y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final f0 f18088z;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        f18064b = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        f18065c = fArr2;
        float[] fArr3 = {0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f};
        f18066d = fArr3;
        h0 h0Var = new h0(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, 0.0d, 0.0d, 96, null);
        f18067e = h0Var;
        h0 h0Var2 = new h0(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, 0.0d, 0.0d, 96, null);
        f18068f = h0Var2;
        h0 h0Var3 = new h0(-3.0d, 2.0d, 2.0d, 5.591816309728916d, 0.28466892d, 0.55991073d, -0.685490157d);
        f18069g = h0Var3;
        h0 h0Var4 = new h0(-2.0d, -1.555223d, 1.860454d, 0.012683313515655966d, 18.8515625d, -18.6875d, 6.277394636015326d);
        f18070h = h0Var4;
        o oVar = o.f18100a;
        f0 f0Var = new f0("sRGB IEC61966-2.1", fArr, oVar.e(), h0Var, 0);
        f18071i = f0Var;
        f0 f0Var2 = new f0("sRGB IEC61966-2.1 (Linear)", fArr, oVar.e(), 1.0d, 0.0f, 1.0f, 1);
        f18072j = f0Var2;
        f0 f0Var3 = new f0("scRGB-nl IEC 61966-2-2:2003", fArr, oVar.e(), null, new n() { // from class: s1.e
            @Override // s1.n
            public final double a(double d10) {
                return k.k(d10);
            }
        }, new n() { // from class: s1.f
            @Override // s1.n
            public final double a(double d10) {
                return k.l(d10);
            }
        }, -0.799f, 2.399f, h0Var, 2);
        f18073k = f0Var3;
        f0 f0Var4 = new f0("scRGB IEC 61966-2-2:2003", fArr, oVar.e(), 1.0d, -0.5f, 7.499f, 3);
        f18074l = f0Var4;
        f0 f0Var5 = new f0("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, oVar.e(), new h0(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d, 0.0d, 0.0d, 96, null), 4);
        f18075m = f0Var5;
        f0 f0Var6 = new f0("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, oVar.e(), new h0(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d, 0.0d, 0.0d, 96, null), 5);
        f18076n = f0Var6;
        f0 f0Var7 = new f0("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new j0(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        f18077o = f0Var7;
        f0 f0Var8 = new f0("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, oVar.e(), h0Var, 7);
        f18078p = f0Var8;
        f0 f0Var9 = new f0("NTSC (1953)", fArr2, oVar.a(), new h0(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d, 0.0d, 0.0d, 96, null), 8);
        f18079q = f0Var9;
        f0 f0Var10 = new f0("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, oVar.e(), new h0(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d, 0.0d, 0.0d, 96, null), 9);
        f18080r = f0Var10;
        f0 f0Var11 = new f0("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, oVar.e(), 2.2d, 0.0f, 1.0f, 10);
        f18081s = f0Var11;
        f0 f0Var12 = new f0("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, oVar.b(), new h0(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d, 0.0d, 0.0d, 96, null), 11);
        f18082t = f0Var12;
        f0 f0Var13 = new f0("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, oVar.d(), 1.0d, -65504.0f, 65504.0f, 12);
        f18083u = f0Var13;
        f0 f0Var14 = new f0("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, oVar.d(), 1.0d, -65504.0f, 65504.0f, 13);
        f18084v = f0Var14;
        k0 k0Var = new k0("Generic XYZ", 14);
        f18085w = k0Var;
        __NativeAlias_p_640d87 pVar = new __NativeAlias_p_640d87("Generic L*a*b*", 15);
        f18086x = pVar;
        f0 f0Var15 = new f0("None", fArr, oVar.e(), h0Var2, 16);
        f18087y = f0Var15;
        f0 f0Var16 = new f0("Hybrid Log Gamma encoding", fArr3, oVar.e(), null, new n() { // from class: s1.g
            @Override // s1.n
            public final double a(double d10) {
                return k.g(d10);
            }
        }, new n() { // from class: s1.h
            @Override // s1.n
            public final double a(double d10) {
                return k.h(d10);
            }
        }, 0.0f, 1.0f, h0Var3, 17);
        f18088z = f0Var16;
        f0 f0Var17 = new f0("Perceptual Quantizer encoding", fArr3, oVar.e(), null, new n() { // from class: s1.i
            @Override // s1.n
            public final double a(double d10) {
                return k.i(d10);
            }
        }, new n() { // from class: s1.j
            @Override // s1.n
            public final double a(double d10) {
                return k.j(d10);
            }
        }, 0.0f, 1.0f, h0Var4, 18);
        A = f0Var17;
        q qVar = new q("Oklab", 19);
        B = qVar;
        C = new c[]{f0Var, f0Var2, f0Var3, f0Var4, f0Var5, f0Var6, f0Var7, f0Var8, f0Var9, f0Var10, f0Var11, f0Var12, f0Var13, f0Var14, k0Var, pVar, f0Var15, f0Var16, f0Var17, qVar};
    }

    private k() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double g(double d10) {
        return f18063a.K(f18069g, d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double h(double d10) {
        return f18063a.J(f18069g, d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double i(double d10) {
        return f18063a.M(f18070h, d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double j(double d10) {
        return f18063a.L(f18070h, d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double k(double d10) {
        return d.a(d10, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, 2.4d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double l(double d10) {
        return d.b(d10, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d, 2.4d);
    }

    public final f0 A() {
        return f18072j;
    }

    public final f0 B() {
        return f18079q;
    }

    public final float[] C() {
        return f18065c;
    }

    public final c D() {
        return B;
    }

    public final f0 E() {
        return f18082t;
    }

    public final f0 F() {
        return f18080r;
    }

    public final f0 G() {
        return f18071i;
    }

    public final float[] H() {
        return f18064b;
    }

    public final f0 I() {
        return f18087y;
    }

    public final double J(h0 h0Var, double d10) {
        double d11 = d10 < 0.0d ? -1.0d : 1.0d;
        double d12 = d10 * d11;
        double dA = h0Var.a();
        double dB = h0Var.b();
        double dC = h0Var.c();
        double d13 = h0Var.d();
        double dE = h0Var.e();
        double d14 = dA * d12;
        return (h0Var.f() + 1.0d) * d11 * (d14 <= 1.0d ? Math.pow(d14, dB) : Math.exp((d12 - dE) * dC) + d13);
    }

    public final double K(h0 h0Var, double d10) {
        double d11 = d10 < 0.0d ? -1.0d : 1.0d;
        double dA = 1.0d / h0Var.a();
        double dB = 1.0d / h0Var.b();
        double dC = 1.0d / h0Var.c();
        double d12 = h0Var.d();
        double dE = h0Var.e();
        double dF = (d10 * d11) / (h0Var.f() + 1.0d);
        return d11 * (dF <= 1.0d ? dA * Math.pow(dF, dB) : (dC * Math.log(dF - d12)) + dE);
    }

    public final double L(h0 h0Var, double d10) {
        double d11 = d10 < 0.0d ? -1.0d : 1.0d;
        double d12 = d10 * d11;
        return d11 * Math.pow(s9.g.c(h0Var.a() + (h0Var.b() * Math.pow(d12, h0Var.c())), 0.0d) / (h0Var.d() + (h0Var.e() * Math.pow(d12, h0Var.c()))), h0Var.f());
    }

    public final double M(h0 h0Var, double d10) {
        double d11 = d10 < 0.0d ? -1.0d : 1.0d;
        double d12 = d10 * d11;
        double d13 = -h0Var.a();
        double d14 = h0Var.d();
        double dF = 1.0d / h0Var.f();
        return d11 * Math.pow(Math.max(d13 + (d14 * Math.pow(d12, dF)), 0.0d) / (h0Var.b() + ((-h0Var.e()) * Math.pow(d12, dF))), 1.0d / h0Var.c());
    }

    public final f0 m() {
        return f18083u;
    }

    public final f0 n() {
        return f18084v;
    }

    public final f0 o() {
        return f18081s;
    }

    public final f0 p() {
        return f18076n;
    }

    public final f0 q() {
        return f18088z;
    }

    public final f0 r() {
        return A;
    }

    public final f0 s() {
        return f18075m;
    }

    public final c t() {
        return f18086x;
    }

    public final c u() {
        return f18085w;
    }

    public final c[] v() {
        return C;
    }

    public final f0 w() {
        return f18077o;
    }

    public final f0 x() {
        return f18078p;
    }

    public final f0 y() {
        return f18073k;
    }

    public final f0 z() {
        return f18074l;
    }
}
