package e2;

import p.r;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f9533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f9534b;

    public a(long j10, float f10) {
        this.f9533a = j10;
        this.f9534b = f10;
    }

    public final float a() {
        return this.f9534b;
    }

    public final long b() {
        return this.f9533a;
    }

    public final void c(float f10) {
        this.f9534b = f10;
    }

    public final void d(long j10) {
        this.f9533a = j10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f9533a == aVar.f9533a && Float.compare(this.f9534b, aVar.f9534b) == 0;
    }

    public int hashCode() {
        return (r.a(this.f9533a) * 31) + Float.floatToIntBits(this.f9534b);
    }

    public String toString() {
        return "DataPointAtTime(time=" + this.f9533a + ", dataPoint=" + this.f9534b + ')';
    }
}
