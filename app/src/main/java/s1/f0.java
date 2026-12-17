package s1;

import java.util.Arrays;
import r1.p1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f0 extends s1.c {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f18035t = new a(null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final n f18036u = new n() { // from class: s1.u
        @Override // s1.n
        public final double a(double d10) {
            return f0.p(d10);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j0 f18037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f18038f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f18039g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final h0 f18040h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float[] f18041i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float[] f18042j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float[] f18043k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final n f18044l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final l9.l f18045m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final n f18046n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final n f18047o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final l9.l f18048p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final n f18049q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f18050r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f18051s;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double A(h0 h0Var, double d10) {
            return d.o(d10, h0Var.a(), h0Var.b(), h0Var.c(), h0Var.d(), h0Var.g());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double B(h0 h0Var, double d10) {
            return d.p(d10, h0Var.a(), h0Var.b(), h0Var.c(), h0Var.d(), h0Var.e(), h0Var.f(), h0Var.g());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean C(float[] fArr, j0 j0Var, n nVar, n nVar2, float f10, float f11, int i10) {
            if (i10 == 0) {
                return true;
            }
            k kVar = k.f18063a;
            if (!d.g(fArr, kVar.H()) || !d.f(j0Var, o.f18100a.e()) || f10 != 0.0f || f11 != 1.0f) {
                return false;
            }
            f0 f0VarG = kVar.G();
            for (double d10 = 0.0d; d10 <= 1.0d; d10 += 0.00392156862745098d) {
                if (!p(d10, nVar, f0VarG.B()) || !p(d10, nVar2, f0VarG.x())) {
                    return false;
                }
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean D(float[] fArr, float f10, float f11) {
            float fO = o(fArr);
            k kVar = k.f18063a;
            if (fO / o(kVar.C()) <= 0.9f || !r(fArr, kVar.H())) {
                return f10 < 0.0f && f11 > 1.0f;
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float[] E(float[] fArr) {
            float[] fArr2 = new float[6];
            if (fArr.length != 9) {
                z8.n.l(fArr, fArr2, 0, 0, 6, 6, null);
                return fArr2;
            }
            float f10 = fArr[0];
            float f11 = fArr[1];
            float f12 = f10 + f11 + fArr[2];
            fArr2[0] = f10 / f12;
            fArr2[1] = f11 / f12;
            float f13 = fArr[3];
            float f14 = fArr[4];
            float f15 = f13 + f14 + fArr[5];
            fArr2[2] = f13 / f15;
            fArr2[3] = f14 / f15;
            float f16 = fArr[6];
            float f17 = fArr[7];
            float f18 = f16 + f17 + fArr[8];
            fArr2[4] = f16 / f18;
            fArr2[5] = f17 / f18;
            return fArr2;
        }

        private final float o(float[] fArr) {
            if (fArr.length < 6) {
                return 0.0f;
            }
            float f10 = fArr[0];
            float f11 = fArr[1];
            float f12 = fArr[2];
            float f13 = fArr[3];
            float f14 = fArr[4];
            float f15 = fArr[5];
            float f16 = ((((((f10 * f13) + (f11 * f14)) + (f12 * f15)) - (f13 * f14)) - (f11 * f12)) - (f10 * f15)) * 0.5f;
            return f16 < 0.0f ? -f16 : f16;
        }

        private final boolean p(double d10, n nVar, n nVar2) {
            return Math.abs(nVar.a(d10) - nVar2.a(d10)) <= 0.001d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float[] q(float[] fArr, j0 j0Var) {
            float f10 = fArr[0];
            float f11 = fArr[1];
            float f12 = fArr[2];
            float f13 = fArr[3];
            float f14 = fArr[4];
            float f15 = fArr[5];
            float fA = j0Var.a();
            float fB = j0Var.b();
            float f16 = 1;
            float f17 = (f16 - f10) / f11;
            float f18 = (f16 - f12) / f13;
            float f19 = (f16 - f14) / f15;
            float f20 = (f16 - fA) / fB;
            float f21 = f10 / f11;
            float f22 = (f12 / f13) - f21;
            float f23 = (fA / fB) - f21;
            float f24 = f18 - f17;
            float f25 = (f14 / f15) - f21;
            float f26 = (((f20 - f17) * f22) - (f23 * f24)) / (((f19 - f17) * f22) - (f24 * f25));
            float f27 = (f23 - (f25 * f26)) / f22;
            float f28 = (1.0f - f27) - f26;
            float f29 = f28 / f11;
            float f30 = f27 / f13;
            float f31 = f26 / f15;
            return new float[]{f29 * f10, f28, f29 * ((1.0f - f10) - f11), f30 * f12, f27, f30 * ((1.0f - f12) - f13), f31 * f14, f26, f31 * ((1.0f - f14) - f15)};
        }

        private final boolean r(float[] fArr, float[] fArr2) {
            float f10 = fArr[0];
            float f11 = fArr2[0];
            float f12 = fArr[1];
            float f13 = fArr2[1];
            float f14 = fArr[2];
            float f15 = fArr2[2];
            float f16 = fArr[3];
            float f17 = fArr2[3];
            float f18 = fArr[4];
            float f19 = fArr2[4];
            float f20 = fArr[5];
            float f21 = fArr2[5];
            float[] fArr3 = {f10 - f11, f12 - f13, f14 - f15, f16 - f17, f18 - f19, f20 - f21};
            float f22 = fArr3[0];
            float f23 = fArr3[1];
            if (((f13 - f21) * f22) - ((f11 - f19) * f23) >= 0.0f && ((f11 - f15) * f23) - ((f13 - f17) * f22) >= 0.0f) {
                float f24 = fArr3[2];
                float f25 = fArr3[3];
                if (((f17 - f13) * f24) - ((f15 - f11) * f25) >= 0.0f && ((f15 - f19) * f25) - ((f17 - f21) * f24) >= 0.0f) {
                    float f26 = fArr3[4];
                    float f27 = fArr3[5];
                    if (((f21 - f17) * f26) - ((f19 - f15) * f27) >= 0.0f && ((f19 - f11) * f27) - ((f21 - f13) * f26) >= 0.0f) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final n s(final h0 h0Var) {
            if (h0Var.h()) {
                return new n() { // from class: s1.x
                    @Override // s1.n
                    public final double a(double d10) {
                        return f0.a.t(h0Var, d10);
                    }
                };
            }
            if (h0Var.i()) {
                return new n() { // from class: s1.y
                    @Override // s1.n
                    public final double a(double d10) {
                        return f0.a.u(h0Var, d10);
                    }
                };
            }
            return (h0Var.e() == 0.0d && h0Var.f() == 0.0d) ? new n() { // from class: s1.z
                @Override // s1.n
                public final double a(double d10) {
                    return f0.a.v(h0Var, d10);
                }
            } : new n() { // from class: s1.a0
                @Override // s1.n
                public final double a(double d10) {
                    return f0.a.w(h0Var, d10);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double t(h0 h0Var, double d10) {
            return k.f18063a.J(h0Var, d10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double u(h0 h0Var, double d10) {
            return k.f18063a.L(h0Var, d10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double v(h0 h0Var, double d10) {
            return d.q(d10, h0Var.a(), h0Var.b(), h0Var.c(), h0Var.d(), h0Var.g());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double w(h0 h0Var, double d10) {
            return d.r(d10, h0Var.a(), h0Var.b(), h0Var.c(), h0Var.d(), h0Var.e(), h0Var.f(), h0Var.g());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final n x(final h0 h0Var) {
            if (h0Var.h()) {
                return new n() { // from class: s1.b0
                    @Override // s1.n
                    public final double a(double d10) {
                        return f0.a.y(h0Var, d10);
                    }
                };
            }
            if (h0Var.i()) {
                return new n() { // from class: s1.c0
                    @Override // s1.n
                    public final double a(double d10) {
                        return f0.a.z(h0Var, d10);
                    }
                };
            }
            return (h0Var.e() == 0.0d && h0Var.f() == 0.0d) ? new n() { // from class: s1.d0
                @Override // s1.n
                public final double a(double d10) {
                    return f0.a.A(h0Var, d10);
                }
            } : new n() { // from class: s1.e0
                @Override // s1.n
                public final double a(double d10) {
                    return f0.a.B(h0Var, d10);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double y(h0 h0Var, double d10) {
            return k.f18063a.K(h0Var, d10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final double z(h0 h0Var, double d10) {
            return k.f18063a.M(h0Var, d10);
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class b extends m9.v implements l9.l {
        b() {
            super(1);
        }

        public final Double a(double d10) {
            return Double.valueOf(f0.this.x().a(s9.g.j(d10, f0.this.f18038f, f0.this.f18039g)));
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            return a(((Number) obj).doubleValue());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class c extends m9.v implements l9.l {
        c() {
            super(1);
        }

        public final Double a(double d10) {
            return Double.valueOf(s9.g.j(f0.this.B().a(d10), f0.this.f18038f, f0.this.f18039g));
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            return a(((Number) obj).doubleValue());
        }
    }

    public f0(String str, float[] fArr, j0 j0Var, float[] fArr2, n nVar, n nVar2, float f10, float f11, h0 h0Var, int i10) {
        super(str, s1.b.f18022a.b(), i10, null);
        this.f18037e = j0Var;
        this.f18038f = f10;
        this.f18039g = f11;
        this.f18040h = h0Var;
        this.f18044l = nVar;
        this.f18045m = new c();
        this.f18046n = new n() { // from class: s1.s
            @Override // s1.n
            public final double a(double d10) {
                return f0.G(f0.this, d10);
            }
        };
        this.f18047o = nVar2;
        this.f18048p = new b();
        this.f18049q = new n() { // from class: s1.t
            @Override // s1.n
            public final double a(double d10) {
                return f0.u(f0.this, d10);
            }
        };
        if (fArr.length != 6 && fArr.length != 9) {
            throw new IllegalArgumentException("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
        }
        if (f10 >= f11) {
            throw new IllegalArgumentException("Invalid range: min=" + f10 + ", max=" + f11 + "; min must be strictly < max");
        }
        a aVar = f18035t;
        float[] fArrE = aVar.E(fArr);
        this.f18041i = fArrE;
        if (fArr2 == null) {
            this.f18042j = aVar.q(fArrE, j0Var);
        } else {
            if (fArr2.length != 9) {
                throw new IllegalArgumentException("Transform must have 9 entries! Has " + fArr2.length);
            }
            this.f18042j = fArr2;
        }
        this.f18043k = d.k(this.f18042j);
        this.f18050r = aVar.D(fArrE, f10, f11);
        this.f18051s = aVar.C(fArrE, j0Var, nVar, nVar2, f10, f11, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double G(f0 f0Var, double d10) {
        return s9.g.j(f0Var.f18044l.a(d10), f0Var.f18038f, f0Var.f18039g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double p(double d10) {
        return d10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double q(double d10, double d11) {
        if (d11 < 0.0d) {
            d11 = 0.0d;
        }
        return Math.pow(d11, 1.0d / d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double r(double d10, double d11) {
        if (d11 < 0.0d) {
            d11 = 0.0d;
        }
        return Math.pow(d11, d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double u(f0 f0Var, double d10) {
        return f0Var.f18047o.a(s9.g.j(d10, f0Var.f18038f, f0Var.f18039g));
    }

    public final n A() {
        return this.f18046n;
    }

    public final n B() {
        return this.f18044l;
    }

    public final float[] C() {
        return this.f18041i;
    }

    public final h0 D() {
        return this.f18040h;
    }

    public final float[] E() {
        return this.f18042j;
    }

    public final j0 F() {
        return this.f18037e;
    }

    @Override // s1.c
    public float c(int i10) {
        return this.f18039g;
    }

    @Override // s1.c
    public float d(int i10) {
        return this.f18038f;
    }

    @Override // s1.c
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f0.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        if (Float.compare(f0Var.f18038f, this.f18038f) != 0 || Float.compare(f0Var.f18039g, this.f18039g) != 0 || !m9.t.a(this.f18037e, f0Var.f18037e) || !Arrays.equals(this.f18041i, f0Var.f18041i)) {
            return false;
        }
        h0 h0Var = this.f18040h;
        if (h0Var != null) {
            return m9.t.a(h0Var, f0Var.f18040h);
        }
        if (f0Var.f18040h == null) {
            return true;
        }
        if (m9.t.a(this.f18044l, f0Var.f18044l)) {
            return m9.t.a(this.f18047o, f0Var.f18047o);
        }
        return false;
    }

    @Override // s1.c
    public boolean g() {
        return this.f18051s;
    }

    @Override // s1.c
    public long h(float f10, float f11, float f12) {
        float fA = (float) this.f18049q.a(f10);
        float fA2 = (float) this.f18049q.a(f11);
        float fA3 = (float) this.f18049q.a(f12);
        float[] fArr = this.f18042j;
        if (fArr.length < 9) {
            return 0L;
        }
        return (((long) Float.floatToRawIntBits(((fArr[0] * fA) + (fArr[3] * fA2)) + (fArr[6] * fA3))) << 32) | (((long) Float.floatToRawIntBits((fArr[1] * fA) + (fArr[4] * fA2) + (fArr[7] * fA3))) & 4294967295L);
    }

    @Override // s1.c
    public int hashCode() {
        int iHashCode = ((((super.hashCode() * 31) + this.f18037e.hashCode()) * 31) + Arrays.hashCode(this.f18041i)) * 31;
        float f10 = this.f18038f;
        int iFloatToIntBits = (iHashCode + (f10 == 0.0f ? 0 : Float.floatToIntBits(f10))) * 31;
        float f11 = this.f18039g;
        int iFloatToIntBits2 = (iFloatToIntBits + (f11 == 0.0f ? 0 : Float.floatToIntBits(f11))) * 31;
        h0 h0Var = this.f18040h;
        int iHashCode2 = iFloatToIntBits2 + (h0Var != null ? h0Var.hashCode() : 0);
        return this.f18040h == null ? (((iHashCode2 * 31) + this.f18044l.hashCode()) * 31) + this.f18047o.hashCode() : iHashCode2;
    }

    @Override // s1.c
    public float i(float f10, float f11, float f12) {
        float fA = (float) this.f18049q.a(f10);
        float fA2 = (float) this.f18049q.a(f11);
        float fA3 = (float) this.f18049q.a(f12);
        float[] fArr = this.f18042j;
        return (fArr[2] * fA) + (fArr[5] * fA2) + (fArr[8] * fA3);
    }

    @Override // s1.c
    public long j(float f10, float f11, float f12, float f13, s1.c cVar) {
        float[] fArr = this.f18043k;
        return p1.a((float) this.f18046n.a((fArr[0] * f10) + (fArr[3] * f11) + (fArr[6] * f12)), (float) this.f18046n.a((fArr[1] * f10) + (fArr[4] * f11) + (fArr[7] * f12)), (float) this.f18046n.a((fArr[2] * f10) + (fArr[5] * f11) + (fArr[8] * f12)), f13, cVar);
    }

    public final l9.l v() {
        return this.f18048p;
    }

    public final n w() {
        return this.f18049q;
    }

    public final n x() {
        return this.f18047o;
    }

    public final float[] y() {
        return this.f18043k;
    }

    public final l9.l z() {
        return this.f18045m;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public f0(String str, float[] fArr, j0 j0Var, h0 h0Var, int i10) {
        this(str, fArr, j0Var, null, f18035t.x(h0Var), f18035t.s(h0Var),
                0.0f, 1.0f, h0Var, i10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private static n __r808FirstCurve(final double value) {
        if (value == 1.0d) {
            return f18036u;
        }
        return new n() {
            @Override
            public double a(double input) {
                return f0.q(value, input);
            }
        };
    }

    private static n __r808SecondCurve(final double value) {
        if (value == 1.0d) {
            return f18036u;
        }
        return new n() {
            @Override
            public double a(double input) {
                return f0.r(value, input);
            }
        };
    }

    public f0(String str, float[] fArr, j0 j0Var, final double d10, float f10, float f11, int i10) {
        this(str, fArr, j0Var, null, __r808FirstCurve(d10), __r808SecondCurve(d10),
                f10, f11, new h0(d10, 1.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 96, null), i10);
    }

    public f0(f0 f0Var, float[] fArr, j0 j0Var) {
        this(f0Var.f(), f0Var.f18041i, j0Var, fArr, f0Var.f18044l, f0Var.f18047o, f0Var.f18038f, f0Var.f18039g, f0Var.f18040h, -1);
    }
}
