package z;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class a implements i1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i1 f24059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i1 f24060c;

    public a(i1 i1Var, i1 i1Var2) {
        this.f24059b = i1Var;
        this.f24060c = i1Var2;
    }

    @Override // z.i1
    public int a(f3.e eVar, f3.v vVar) {
        return this.f24059b.a(eVar, vVar) + this.f24060c.a(eVar, vVar);
    }

    @Override // z.i1
    public int b(f3.e eVar) {
        return this.f24059b.b(eVar) + this.f24060c.b(eVar);
    }

    @Override // z.i1
    public int c(f3.e eVar) {
        return this.f24059b.c(eVar) + this.f24060c.c(eVar);
    }

    @Override // z.i1
    public int d(f3.e eVar, f3.v vVar) {
        return this.f24059b.d(eVar, vVar) + this.f24060c.d(eVar, vVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!getClass().isInstance(obj)) {
            return false;
        }
        var aVar = getClass().cast(obj);
        return m9.t.a(aVar.f24059b, this.f24059b) && m9.t.a(aVar.f24060c, this.f24060c);
    }

    public int hashCode() {
        return this.f24059b.hashCode() + (this.f24060c.hashCode() * 31);
    }

    public String toString() {
        return new StringBuilder().append('(').append(this.f24059b).append(" + " ).append(this.f24060c).append(')').toString();
    }
}
