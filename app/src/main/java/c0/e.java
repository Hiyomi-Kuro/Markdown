package c0;

import q1.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class e implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f6939a;

    public e(float f10) {
        this.f6939a = f10;
        if (f10 < 0.0f || f10 > 100.0f) {
            y.e.a("The percent should be in the range of [0, 100]");
        }
    }

    @Override // c0.b
    public float a(long j10, f3.e eVar) {
        return k.h(j10) * (this.f6939a / 100.0f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Float.compare(this.f6939a, ((e) obj).f6939a) == 0;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f6939a);
    }

    public String toString() {
        return "CornerSize(size = " + this.f6939a + "%)";
    }
}
