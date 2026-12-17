package z;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class k0 implements i1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i1 f24130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f24131c;

    public /* synthetic */ k0(i1 i1Var, int i10, m9.k kVar) {
        this(i1Var, i10);
    }

    @Override // z.i1
    public int a(f3.e eVar, f3.v vVar) {
        if (o1.j(this.f24131c, vVar == f3.v.Ltr ? o1.f24191a.a() : o1.f24191a.b())) {
            return this.f24130b.a(eVar, vVar);
        }
        return 0;
    }

    @Override // z.i1
    public int b(f3.e eVar) {
        if (o1.j(this.f24131c, o1.f24191a.g())) {
            return this.f24130b.b(eVar);
        }
        return 0;
    }

    @Override // z.i1
    public int c(f3.e eVar) {
        if (o1.j(this.f24131c, o1.f24191a.e())) {
            return this.f24130b.c(eVar);
        }
        return 0;
    }

    @Override // z.i1
    public int d(f3.e eVar, f3.v vVar) {
        if (o1.j(this.f24131c, vVar == f3.v.Ltr ? o1.f24191a.c() : o1.f24191a.d())) {
            return this.f24130b.d(eVar, vVar);
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return m9.t.a(this.f24130b, k0Var.f24130b) && o1.i(this.f24131c, k0Var.f24131c);
    }

    public int hashCode() {
        return (this.f24130b.hashCode() * 31) + o1.k(this.f24131c);
    }

    public String toString() {
        return new StringBuilder().append('(').append(this.f24130b).append(" only ").append((Object) o1.m(this.f24131c)).append(')').toString();
    }

    private k0(i1 i1Var, int i10) {
        this.f24130b = i1Var;
        this.f24131c = i10;
    }
}
