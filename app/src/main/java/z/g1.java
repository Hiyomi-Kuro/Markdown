package z;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class g1 implements i1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i1 f24110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i1 f24111c;

    public g1(i1 i1Var, i1 i1Var2) {
        this.f24110b = i1Var;
        this.f24111c = i1Var2;
    }

    @Override // z.i1
    public int a(f3.e eVar, f3.v vVar) {
        return Math.max(this.f24110b.a(eVar, vVar), this.f24111c.a(eVar, vVar));
    }

    @Override // z.i1
    public int b(f3.e eVar) {
        return Math.max(this.f24110b.b(eVar), this.f24111c.b(eVar));
    }

    @Override // z.i1
    public int c(f3.e eVar) {
        return Math.max(this.f24110b.c(eVar), this.f24111c.c(eVar));
    }

    @Override // z.i1
    public int d(f3.e eVar, f3.v vVar) {
        return Math.max(this.f24110b.d(eVar, vVar), this.f24111c.d(eVar, vVar));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) obj;
        return m9.t.a(g1Var.f24110b, this.f24110b) && m9.t.a(g1Var.f24111c, this.f24111c);
    }

    public int hashCode() {
        return this.f24110b.hashCode() + (this.f24111c.hashCode() * 31);
    }

    public String toString() {
        return new StringBuilder().append('(').append(this.f24110b).append(" ∪ ").append(this.f24111c).append(')').toString();
    }
}
