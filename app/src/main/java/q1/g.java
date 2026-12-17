package q1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f16611e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final g f16612f = new g(0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f16613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f16614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f16615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f16616d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final g a() {
            return g.f16612f;
        }

        private a() {
        }
    }

    public g(float f10, float f11, float f12, float f13) {
        this.f16613a = f10;
        this.f16614b = f11;
        this.f16615c = f12;
        this.f16616d = f13;
    }

    public static /* synthetic */ g d(g gVar, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = gVar.f16613a;
        }
        if ((i10 & 2) != 0) {
            f11 = gVar.f16614b;
        }
        if ((i10 & 4) != 0) {
            f12 = gVar.f16615c;
        }
        if ((i10 & 8) != 0) {
            f13 = gVar.f16616d;
        }
        return gVar.c(f10, f11, f12, f13);
    }

    public final boolean b(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        return (fIntBitsToFloat >= this.f16613a) & (fIntBitsToFloat < this.f16615c) & (fIntBitsToFloat2 >= this.f16614b) & (fIntBitsToFloat2 < this.f16616d);
    }

    public final g c(float f10, float f11, float f12, float f13) {
        return new g(f10, f11, f12, f13);
    }

    public final float e() {
        return this.f16616d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Float.compare(this.f16613a, gVar.f16613a) == 0 && Float.compare(this.f16614b, gVar.f16614b) == 0 && Float.compare(this.f16615c, gVar.f16615c) == 0 && Float.compare(this.f16616d, gVar.f16616d) == 0;
    }

    public final long f() {
        float f10 = this.f16615c;
        return e.e((((long) Float.floatToRawIntBits(this.f16616d)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32));
    }

    public final long g() {
        float fI = this.f16613a + ((i() - h()) / 2.0f);
        return e.e((((long) Float.floatToRawIntBits(this.f16614b + ((e() - k()) / 2.0f))) & 4294967295L) | (Float.floatToRawIntBits(fI) << 32));
    }

    public final float h() {
        return this.f16613a;
    }

    public int hashCode() {
        return (((((Float.floatToIntBits(this.f16613a) * 31) + Float.floatToIntBits(this.f16614b)) * 31) + Float.floatToIntBits(this.f16615c)) * 31) + Float.floatToIntBits(this.f16616d);
    }

    public final float i() {
        return this.f16615c;
    }

    public final long j() {
        float fI = i() - h();
        return k.d((((long) Float.floatToRawIntBits(e() - k())) & 4294967295L) | (Float.floatToRawIntBits(fI) << 32));
    }

    public final float k() {
        return this.f16614b;
    }

    public final long l() {
        float f10 = this.f16613a;
        return e.e((((long) Float.floatToRawIntBits(this.f16614b)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32));
    }

    public final g m(float f10, float f11, float f12, float f13) {
        return new g(Math.max(this.f16613a, f10), Math.max(this.f16614b, f11), Math.min(this.f16615c, f12), Math.min(this.f16616d, f13));
    }

    public final g n(g gVar) {
        return new g(Math.max(this.f16613a, gVar.f16613a), Math.max(this.f16614b, gVar.f16614b), Math.min(this.f16615c, gVar.f16615c), Math.min(this.f16616d, gVar.f16616d));
    }

    public final boolean o() {
        return (this.f16613a >= this.f16615c) | (this.f16614b >= this.f16616d);
    }

    public final boolean p(g gVar) {
        return (this.f16613a < gVar.f16615c) & (gVar.f16613a < this.f16615c) & (this.f16614b < gVar.f16616d) & (gVar.f16614b < this.f16616d);
    }

    public final g q(float f10, float f11) {
        return new g(this.f16613a + f10, this.f16614b + f11, this.f16615c + f10, this.f16616d + f11);
    }

    public final g r(long j10) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        return new g(this.f16613a + Float.intBitsToFloat(i10), this.f16614b + Float.intBitsToFloat(i11), this.f16615c + Float.intBitsToFloat(i10), this.f16616d + Float.intBitsToFloat(i11));
    }

    public String toString() {
        return "Rect.fromLTRB(" + b.a(this.f16613a, 1) + ", " + b.a(this.f16614b, 1) + ", " + b.a(this.f16615c, 1) + ", " + b.a(this.f16616d, 1) + ')';
    }
}
