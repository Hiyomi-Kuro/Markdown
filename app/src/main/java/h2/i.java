package h2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f11505b;

    public i(float f10) {
        this.f11505b = f10;
    }

    @Override // h2.f
    public long a(long j10, long j11) {
        float f10 = this.f11505b;
        return m0.a((((long) Float.floatToRawIntBits(f10)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(f10))));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && Float.compare(this.f11505b, ((i) obj).f11505b) == 0;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f11505b);
    }

    public String toString() {
        return "FixedScale(value=" + this.f11505b + ')';
    }
}
