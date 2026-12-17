package q1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f16617i = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final i f16618j = j.c(0.0f, 0.0f, 0.0f, 0.0f, q1.a.f16600a.a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f16619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f16620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f16621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f16622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f16623e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f16624f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f16625g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f16626h;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ i(float f10, float f11, float f12, float f13, long j10, long j11, long j12, long j13, m9.k kVar) {
        this(f10, f11, f12, f13, j10, j11, j12, j13);
    }

    public final float a() {
        return this.f16622d;
    }

    public final long b() {
        return this.f16626h;
    }

    public final long c() {
        return this.f16625g;
    }

    public final float d() {
        return this.f16622d - this.f16620b;
    }

    public final float e() {
        return this.f16619a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Float.compare(this.f16619a, iVar.f16619a) == 0 && Float.compare(this.f16620b, iVar.f16620b) == 0 && Float.compare(this.f16621c, iVar.f16621c) == 0 && Float.compare(this.f16622d, iVar.f16622d) == 0 && q1.a.c(this.f16623e, iVar.f16623e) && q1.a.c(this.f16624f, iVar.f16624f) && q1.a.c(this.f16625g, iVar.f16625g) && q1.a.c(this.f16626h, iVar.f16626h);
    }

    public final float f() {
        return this.f16621c;
    }

    public final float g() {
        return this.f16620b;
    }

    public final long h() {
        return this.f16623e;
    }

    public int hashCode() {
        return (((((((((((((Float.floatToIntBits(this.f16619a) * 31) + Float.floatToIntBits(this.f16620b)) * 31) + Float.floatToIntBits(this.f16621c)) * 31) + Float.floatToIntBits(this.f16622d)) * 31) + q1.a.d(this.f16623e)) * 31) + q1.a.d(this.f16624f)) * 31) + q1.a.d(this.f16625g)) * 31) + q1.a.d(this.f16626h);
    }

    public final long i() {
        return this.f16624f;
    }

    public final float j() {
        return this.f16621c - this.f16619a;
    }

    public String toString() {
        long j10 = this.f16623e;
        long j11 = this.f16624f;
        long j12 = this.f16625g;
        long j13 = this.f16626h;
        String str = b.a(this.f16619a, 1) + ", " + b.a(this.f16620b, 1) + ", " + b.a(this.f16621c, 1) + ", " + b.a(this.f16622d, 1);
        if (!q1.a.c(j10, j11) || !q1.a.c(j11, j12) || !q1.a.c(j12, j13)) {
            return "RoundRect(rect=" + str + ", topLeft=" + ((Object) q1.a.e(j10)) + ", topRight=" + ((Object) q1.a.e(j11)) + ", bottomRight=" + ((Object) q1.a.e(j12)) + ", bottomLeft=" + ((Object) q1.a.e(j13)) + ')';
        }
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        if (Float.intBitsToFloat(i10) == Float.intBitsToFloat(i11)) {
            return "RoundRect(rect=" + str + ", radius=" + b.a(Float.intBitsToFloat(i10), 1) + ')';
        }
        return "RoundRect(rect=" + str + ", x=" + b.a(Float.intBitsToFloat(i10), 1) + ", y=" + b.a(Float.intBitsToFloat(i11), 1) + ')';
    }

    private i(float f10, float f11, float f12, float f13, long j10, long j11, long j12, long j13) {
        this.f16619a = f10;
        this.f16620b = f11;
        this.f16621c = f12;
        this.f16622d = f13;
        this.f16623e = j10;
        this.f16624f = j11;
        this.f16625g = j12;
        this.f16626h = j13;
    }
}
