package r;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17103a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float[] f17104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float[] f17105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f17106d;

    /* JADX INFO: renamed from: r.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0317a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f17107a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f17108b;

        public C0317a(float f10, float f11) {
            this.f17107a = f10;
            this.f17108b = f11;
        }

        public final float a() {
            return this.f17107a;
        }

        public final float b() {
            return this.f17108b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0317a)) {
                return false;
            }
            C0317a c0317a = (C0317a) obj;
            return Float.compare(this.f17107a, c0317a.f17107a) == 0 && Float.compare(this.f17108b, c0317a.f17108b) == 0;
        }

        public int hashCode() {
            return (Float.floatToIntBits(this.f17107a) * 31) + Float.floatToIntBits(this.f17108b);
        }

        public String toString() {
            return "FlingResult(distanceCoefficient=" + this.f17107a + ", velocityCoefficient=" + this.f17108b + ')';
        }
    }

    static {
        float[] fArr = new float[101];
        f17104b = fArr;
        float[] fArr2 = new float[101];
        f17105c = fArr2;
        f.b(fArr, fArr2, 100);
        f17106d = 8;
    }

    private a() {
    }

    public final double a(float f10, float f11) {
        return Math.log(((double) (Math.abs(f10) * 0.35f)) / ((double) f11));
    }

    public final C0317a b(float f10) {
        float f11 = 0.0f;
        float f12 = 1.0f;
        float fK = s9.g.k(f10, 0.0f, 1.0f);
        float f13 = 100;
        int i10 = (int) (f13 * fK);
        if (i10 < 100) {
            float f14 = i10 / f13;
            int i11 = i10 + 1;
            float f15 = i11 / f13;
            float[] fArr = f17104b;
            float f16 = fArr[i10];
            float f17 = (fArr[i11] - f16) / (f15 - f14);
            float f18 = ((fK - f14) * f17) + f16;
            f11 = f17;
            f12 = f18;
        }
        return new C0317a(f12, f11);
    }
}
