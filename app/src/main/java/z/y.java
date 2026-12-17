package z;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class y implements i1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i1 f24235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i1 f24236c;

    public y(i1 i1Var, i1 i1Var2) {
        this.f24235b = i1Var;
        this.f24236c = i1Var2;
    }

    @Override // z.i1
    public int a(f3.e eVar, f3.v vVar) {
        return s9.g.e(this.f24235b.a(eVar, vVar) - this.f24236c.a(eVar, vVar), 0);
    }

    @Override // z.i1
    public int b(f3.e eVar) {
        return s9.g.e(this.f24235b.b(eVar) - this.f24236c.b(eVar), 0);
    }

    @Override // z.i1
    public int c(f3.e eVar) {
        return s9.g.e(this.f24235b.c(eVar) - this.f24236c.c(eVar), 0);
    }

    @Override // z.i1
    public int d(f3.e eVar, f3.v vVar) {
        return s9.g.e(this.f24235b.d(eVar, vVar) - this.f24236c.d(eVar, vVar), 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return m9.t.a(yVar.f24235b, this.f24235b) && m9.t.a(yVar.f24236c, this.f24236c);
    }

    public int hashCode() {
        return (this.f24235b.hashCode() * 31) + this.f24236c.hashCode();
    }

    public String toString() {
        return new StringBuilder().append('(').append(this.f24235b).append(" - ").append(this.f24236c).append(')').toString();
    }
}
