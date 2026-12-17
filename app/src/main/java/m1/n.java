package m1;

import m9.t;
import p.r;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f14253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f14254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o f14255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m2.f f14256d;

    public n(int i10, long j10, o oVar, m2.f fVar) {
        this.f14253a = i10;
        this.f14254b = j10;
        this.f14255c = oVar;
        this.f14256d = fVar;
    }

    public final int a() {
        return this.f14253a;
    }

    public final m2.f b() {
        return this.f14256d;
    }

    public final o c() {
        return this.f14255c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f14253a == nVar.f14253a && this.f14254b == nVar.f14254b && this.f14255c == nVar.f14255c && t.a(this.f14256d, nVar.f14256d);
    }

    public int hashCode() {
        int iA = ((((this.f14253a * 31) + r.a(this.f14254b)) * 31) + this.f14255c.hashCode()) * 31;
        m2.f fVar = this.f14256d;
        return iA + (fVar == null ? 0 : fVar.hashCode());
    }

    public String toString() {
        return "ContentCaptureEvent(id=" + this.f14253a + ", timestamp=" + this.f14254b + ", type=" + this.f14255c + ", structureCompat=" + this.f14256d + ')';
    }
}
