package s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class z implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f17945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f17946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f17947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f17948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f17949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f17950f;

    public z(float f10, float f11, float f12, float f13) {
        this.f17945a = f10;
        this.f17946b = f11;
        this.f17947c = f12;
        this.f17948d = f13;
        if (!((Float.isNaN(f10) || Float.isNaN(f11) || Float.isNaN(f12) || Float.isNaN(f13)) ? false : true)) {
            g1.a("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: " + f10 + ", " + f11 + ", " + f12 + ", " + f13 + '.');
        }
        long jB = r1.x0.b(0.0f, f11, f13, 1.0f, new float[5], 0);
        this.f17949e = Float.intBitsToFloat((int) (jB >> 32));
        this.f17950f = Float.intBitsToFloat((int) (jB & 4294967295L));
    }

    private final void b(float f10) {
        throw new IllegalArgumentException("The cubic curve with parameters (" + this.f17945a + ", " + this.f17946b + ", " + this.f17947c + ", " + this.f17948d + ") has no solution at " + f10);
    }

    @Override // s.f0
    public float a(float f10) {
        if (f10 > 0.0f && f10 < 1.0f) {
            float fMax = Math.max(f10, 1.1920929E-7f);
            float fE = r1.x0.e(0.0f - fMax, this.f17945a - fMax, this.f17947c - fMax, 1.0f - fMax);
            if (Float.isNaN(fE)) {
                b(f10);
            }
            f10 = r1.x0.c(this.f17946b, this.f17948d, fE);
            float f11 = this.f17949e;
            float f12 = this.f17950f;
            if (f10 < f11) {
                f10 = f11;
            }
            if (f10 > f12) {
                return f12;
            }
        }
        return f10;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.f17945a == zVar.f17945a && this.f17946b == zVar.f17946b && this.f17947c == zVar.f17947c && this.f17948d == zVar.f17948d;
    }

    public int hashCode() {
        return (((((Float.floatToIntBits(this.f17945a) * 31) + Float.floatToIntBits(this.f17946b)) * 31) + Float.floatToIntBits(this.f17947c)) * 31) + Float.floatToIntBits(this.f17948d);
    }

    public String toString() {
        return "CubicBezierEasing(a=" + this.f17945a + ", b=" + this.f17946b + ", c=" + this.f17947c + ", d=" + this.f17948d + ')';
    }
}
