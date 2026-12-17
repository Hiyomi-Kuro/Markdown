package k1;

import f3.v;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f13112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f13113c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements e.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f13114a;

        public a(float f10) {
            this.f13114a = f10;
        }

        @Override // k1.e.b
        public int a(int i10, int i11, v vVar) {
            return Math.round(((i11 - i10) / 2.0f) * (1 + (vVar == v.Ltr ? this.f13114a : (-1) * this.f13114a)));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Float.compare(this.f13114a, ((a) obj).f13114a) == 0;
        }

        public int hashCode() {
            return Float.floatToIntBits(this.f13114a);
        }

        public String toString() {
            return "Horizontal(bias=" + this.f13114a + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b implements e.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f13115a;

        public b(float f10) {
            this.f13115a = f10;
        }

        @Override // k1.e.c
        public int a(int i10, int i11) {
            return Math.round(((i11 - i10) / 2.0f) * (1 + this.f13115a));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Float.compare(this.f13115a, ((b) obj).f13115a) == 0;
        }

        public int hashCode() {
            return Float.floatToIntBits(this.f13115a);
        }

        public String toString() {
            return "Vertical(bias=" + this.f13115a + ')';
        }
    }

    public g(float f10, float f11) {
        this.f13112b = f10;
        this.f13113c = f11;
    }

    @Override // k1.e
    public long a(long j10, long j11, v vVar) {
        float f10 = (((int) (j11 >> 32)) - ((int) (j10 >> 32))) / 2.0f;
        float f11 = (((int) (j11 & 4294967295L)) - ((int) (j10 & 4294967295L))) / 2.0f;
        float f12 = 1;
        return f3.p.d((((long) Math.round(f10 * ((vVar == v.Ltr ? this.f13112b : (-1) * this.f13112b) + f12))) << 32) | (((long) Math.round(f11 * (f12 + this.f13113c))) & 4294967295L));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Float.compare(this.f13112b, gVar.f13112b) == 0 && Float.compare(this.f13113c, gVar.f13113c) == 0;
    }

    public int hashCode() {
        return (Float.floatToIntBits(this.f13112b) * 31) + Float.floatToIntBits(this.f13113c);
    }

    public String toString() {
        return "BiasAlignment(horizontalBias=" + this.f13112b + ", verticalBias=" + this.f13113c + ')';
    }
}
