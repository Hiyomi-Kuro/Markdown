package f3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class f implements e {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final float f9987p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final float f9988q;

    public f(float f10, float f11) {
        this.f9987p = f10;
        this.f9988q = f11;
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
        return this.f9988q;
    }

    @Override // f3.e
    public /* synthetic */ float R0(float f10) {
        return d.f(this, f10);
    }

    @Override // f3.n
    public /* synthetic */ long Z(float f10) {
        return m.b(this, f10);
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
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Float.compare(this.f9987p, fVar.f9987p) == 0 && Float.compare(this.f9988q, fVar.f9988q) == 0;
    }

    @Override // f3.e
    public float getDensity() {
        return this.f9987p;
    }

    public int hashCode() {
        return (Float.floatToIntBits(this.f9987p) * 31) + Float.floatToIntBits(this.f9988q);
    }

    @Override // f3.n
    public /* synthetic */ float j0(long j10) {
        return m.a(this, j10);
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
        return "DensityImpl(density=" + this.f9987p + ", fontScale=" + this.f9988q + ')';
    }

    @Override // f3.e
    public /* synthetic */ long v0(float f10) {
        return d.h(this, f10);
    }
}
