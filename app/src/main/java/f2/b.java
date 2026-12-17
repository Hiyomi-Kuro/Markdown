package f2;

import p.r;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f9978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f9979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f9980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f9981d;

    public b(float f10, float f11, long j10, int i10) {
        this.f9978a = f10;
        this.f9979b = f11;
        this.f9980c = j10;
        this.f9981d = i10;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return bVar.f9978a == this.f9978a && bVar.f9979b == this.f9979b && bVar.f9980c == this.f9980c && bVar.f9981d == this.f9981d;
    }

    public int hashCode() {
        return (((((Float.floatToIntBits(this.f9978a) * 31) + Float.floatToIntBits(this.f9979b)) * 31) + r.a(this.f9980c)) * 31) + this.f9981d;
    }

    public String toString() {
        return "RotaryScrollEvent(verticalScrollPixels=" + this.f9978a + ",horizontalScrollPixels=" + this.f9979b + ",uptimeMillis=" + this.f9980c + ",deviceId=" + this.f9981d + ')';
    }
}
