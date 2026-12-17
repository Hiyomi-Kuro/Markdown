package z;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class q0 extends b0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p0 f24211c;

    public q0(p0 p0Var) {
        super(null);
        this.f24211c = p0Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q0) {
            return m9.t.a(((q0) obj).f24211c, this.f24211c);
        }
        return false;
    }

    @Override // z.b0
    public i1 g(i1 i1Var) {
        return l1.b(l1.c(this.f24211c), i1Var);
    }

    public int hashCode() {
        return this.f24211c.hashCode();
    }
}
