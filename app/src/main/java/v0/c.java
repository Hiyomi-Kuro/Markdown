package v0;

import m9.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f20757k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f20758l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final c f20759m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f20760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f20761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f20762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f20763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f20764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f20765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float[] f20766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f20767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f20768i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f20769j;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final c a() {
            return c.f20759m;
        }

        public final c b(float[] fArr, float f10, float f11, float f12, boolean z10) {
            b bVar = b.f20750a;
            float[][] fArrI = bVar.i();
            float f13 = fArr[0];
            float[] fArr2 = fArrI[0];
            float f14 = fArr2[0] * f13;
            float f15 = fArr[1];
            float f16 = f14 + (fArr2[1] * f15);
            float f17 = fArr[2];
            float f18 = f16 + (fArr2[2] * f17);
            float[] fArr3 = fArrI[1];
            float f19 = (fArr3[0] * f13) + (fArr3[1] * f15) + (fArr3[2] * f17);
            float[] fArr4 = fArrI[2];
            float f20 = (f13 * fArr4[0]) + (f15 * fArr4[1]) + (f17 * fArr4[2]);
            float f21 = (f12 / 10.0f) + 0.8f;
            float fB = ((double) f21) >= 0.9d ? d.b(0.59f, 0.69f, (f21 - 0.9f) * 10.0f) : d.b(0.525f, 0.59f, (f21 - 0.8f) * 10.0f);
            float fExp = z10 ? 1.0f : (1.0f - (((float) Math.exp(((-f10) - 42.0f) / 92.0f)) * 0.2777778f)) * f21;
            double d10 = fExp;
            if (d10 > 1.0d) {
                fExp = 1.0f;
            } else if (d10 < 0.0d) {
                fExp = 0.0f;
            }
            float[] fArr5 = {(((100.0f / f18) * fExp) + 1.0f) - fExp, (((100.0f / f19) * fExp) + 1.0f) - fExp, (((100.0f / f20) * fExp) + 1.0f) - fExp};
            float f22 = 1.0f / ((5.0f * f10) + 1.0f);
            float f23 = f22 * f22 * f22 * f22;
            float f24 = 1.0f - f23;
            float fCbrt = (f23 * f10) + (0.1f * f24 * f24 * ((float) Math.cbrt(((double) f10) * 5.0d)));
            float fQ = ((float) bVar.q(f11)) / fArr[1];
            double d11 = fQ;
            float fSqrt = ((float) Math.sqrt(d11)) + 1.48f;
            float fPow = 0.725f / ((float) Math.pow(d11, 0.2f));
            double d12 = 0.42f;
            float[] fArr6 = {(float) Math.pow(((fArr5[0] * fCbrt) * f18) / 100.0f, d12), (float) Math.pow(((fArr5[1] * fCbrt) * f19) / 100.0f, d12), (float) Math.pow(((fArr5[2] * fCbrt) * f20) / 100.0f, d12)};
            float f25 = fArr6[0];
            float f26 = (f25 * 400.0f) / (f25 + 27.13f);
            float f27 = fArr6[1];
            float f28 = (f27 * 400.0f) / (f27 + 27.13f);
            float f29 = fArr6[2];
            float[] fArr7 = {f26, f28, (400.0f * f29) / (f29 + 27.13f)};
            return new c(fQ, ((fArr7[0] * 2.0f) + fArr7[1] + (fArr7[2] * 0.05f)) * fPow, fPow, fPow, fB, f21, fArr5, fCbrt, (float) Math.pow(fCbrt, 0.25f), fSqrt, null);
        }

        private a() {
        }
    }

    static {
        a aVar = new a(null);
        f20757k = aVar;
        f20758l = 8;
        b bVar = b.f20750a;
        f20759m = aVar.b(bVar.h(), (float) ((bVar.q(50.0d) * 63.66197723675813d) / 100.0d), 50.0f, 2.0f, false);
    }

    public /* synthetic */ c(float f10, float f11, float f12, float f13, float f14, float f15, float[] fArr, float f16, float f17, float f18, k kVar) {
        this(f10, f11, f12, f13, f14, f15, fArr, f16, f17, f18);
    }

    public final float b() {
        return this.f20761b;
    }

    public final float c() {
        return this.f20764e;
    }

    public final float d() {
        return this.f20767h;
    }

    public final float e() {
        return this.f20768i;
    }

    public final float f() {
        return this.f20760a;
    }

    public final float g() {
        return this.f20762c;
    }

    public final float h() {
        return this.f20765f;
    }

    public final float i() {
        return this.f20763d;
    }

    public final float[] j() {
        return this.f20766g;
    }

    public final float k() {
        return this.f20769j;
    }

    private c(float f10, float f11, float f12, float f13, float f14, float f15, float[] fArr, float f16, float f17, float f18) {
        this.f20760a = f10;
        this.f20761b = f11;
        this.f20762c = f12;
        this.f20763d = f13;
        this.f20764e = f14;
        this.f20765f = f15;
        this.f20766g = fArr;
        this.f20767h = f16;
        this.f20768i = f17;
        this.f20769j = f18;
    }
}
