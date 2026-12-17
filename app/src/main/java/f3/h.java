package f3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class h implements e {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final float f9989p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final float f9990q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final g3.a f9991r;

    public h(float f10, float f11, g3.a aVar) {
        this.f9989p = f10;
        this.f9990q = f11;
        this.f9991r = aVar;
    }

    @Override // f3.e
    public /* synthetic */ float A0(int i10) {
        return d.c(this, i10);
    }

    @Override // f3.e
    public /* synthetic */ float C0(float f10) {
        return d.b(this, f10);
    }

    @Override // f3.n
    public float L0() {
        return this.f9990q;
    }

    @Override // f3.e
    public /* synthetic */ float R0(float f10) {
        return d.f(this, f10);
    }

    @Override // f3.n
    public long Z(float f10) {
        return y.e(this.f9991r.a(f10));
    }

    @Override // f3.e
    public /* synthetic */ long a0(long j10) {
        return d.d(this, j10);
    }

    @Override // f3.e
    public /* synthetic */ int b1(float f10) {
        return d.a(this, f10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Float.compare(this.f9989p, hVar.f9989p) == 0 && Float.compare(this.f9990q, hVar.f9990q) == 0 && m9.t.a(this.f9991r, hVar.f9991r);
    }

    @Override // f3.e
    public float getDensity() {
        return this.f9989p;
    }

    public int hashCode() {
        return (((Float.floatToIntBits(this.f9989p) * 31) + Float.floatToIntBits(this.f9990q)) * 31) + this.f9991r.hashCode();
    }

    @Override // f3.n
    public float j0(long j10) {
        if (z.g(x.g(j10), z.f10027b.b())) {
            return i.m(this.f9991r.b(x.h(j10)));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    @Override // f3.e
    public /* synthetic */ long k1(long j10) {
        return d.g(this, j10);
    }

    @Override // f3.e
    public /* synthetic */ float o1(long j10) {
        return d.e(this, j10);
    }

    public String toString() {
        return "DensityWithConverter(density=" + this.f9989p + ", fontScale=" + this.f9990q + ", converter=" + this.f9991r + ')';
    }

    @Override // f3.e
    public /* synthetic */ long v0(float f10) {
        return d.h(this, f10);
    }
}
