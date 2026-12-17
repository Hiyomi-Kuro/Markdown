package t0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f19054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s0.c f19055b;

    public /* synthetic */ x1(long j10, s0.c cVar, m9.k kVar) {
        this(j10, cVar);
    }

    public final long a() {
        return this.f19054a;
    }

    public final s0.c b() {
        return this.f19055b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x1)) {
            return false;
        }
        x1 x1Var = (x1) obj;
        return r1.o1.m(this.f19054a, x1Var.f19054a) && m9.t.a(this.f19055b, x1Var.f19055b);
    }

    public int hashCode() {
        int iS = r1.o1.s(this.f19054a) * 31;
        s0.c cVar = this.f19055b;
        return iS + (cVar != null ? cVar.hashCode() : 0);
    }

    public String toString() {
        return "RippleConfiguration(color=" + ((Object) r1.o1.t(this.f19054a)) + ", rippleAlpha=" + this.f19055b + ')';
    }

    private x1(long j10, s0.c cVar) {
        this.f19054a = j10;
        this.f19055b = cVar;
    }

    public /* synthetic */ x1(long j10, s0.c cVar, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? r1.o1.f17182b.e() : j10, (i10 & 2) != 0 ? null : cVar, null);
    }
}
