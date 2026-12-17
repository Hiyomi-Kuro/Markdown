package k1;

import f3.v;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f13109b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f13110c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements e.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f13111a;

        public a(float f10) {
            this.f13111a = f10;
        }

        @Override // k1.e.b
        public int a(int i10, int i11, v vVar) {
            return Math.round(((i11 - i10) / 2.0f) * (1 + this.f13111a));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Float.compare(this.f13111a, ((a) obj).f13111a) == 0;
        }

        public int hashCode() {
            return Float.floatToIntBits(this.f13111a);
        }

        public String toString() {
            return "Horizontal(bias=" + this.f13111a + ')';
        }
    }

    public f(float f10, float f11) {
        this.f13109b = f10;
        this.f13110c = f11;
    }

    @Override // k1.e
    public long a(long j10, long j11, v vVar) {
        long jC = f3.t.c((((long) (((int) (j11 >> 32)) - ((int) (j10 >> 32)))) << 32) | (((long) (((int) (j11 & 4294967295L)) - ((int) (j10 & 4294967295L)))) & 4294967295L));
        float f10 = 1;
        return f3.p.d((((long) Math.round((((int) (jC >> 32)) / 2.0f) * (this.f13109b + f10))) << 32) | (((long) Math.round((((int) (jC & 4294967295L)) / 2.0f) * (f10 + this.f13110c))) & 4294967295L));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Float.compare(this.f13109b, fVar.f13109b) == 0 && Float.compare(this.f13110c, fVar.f13110c) == 0;
    }

    public int hashCode() {
        return (Float.floatToIntBits(this.f13109b) * 31) + Float.floatToIntBits(this.f13110c);
    }

    public String toString() {
        return "BiasAbsoluteAlignment(horizontalBias=" + this.f13109b + ", verticalBias=" + this.f13110c + ')';
    }
}
