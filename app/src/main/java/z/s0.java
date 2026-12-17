package z;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class s0 implements i1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p0 f24220b;

    public s0(p0 p0Var) {
        this.f24220b = p0Var;
    }

    @Override // z.i1
    public int a(f3.e eVar, f3.v vVar) {
        return eVar.b1(this.f24220b.b(vVar));
    }

    @Override // z.i1
    public int b(f3.e eVar) {
        return eVar.b1(this.f24220b.c());
    }

    @Override // z.i1
    public int c(f3.e eVar) {
        return eVar.b1(this.f24220b.a());
    }

    @Override // z.i1
    public int d(f3.e eVar, f3.v vVar) {
        return eVar.b1(this.f24220b.d(vVar));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s0) {
            return m9.t.a(((s0) obj).f24220b, this.f24220b);
        }
        return false;
    }

    public int hashCode() {
        return this.f24220b.hashCode();
    }

    public String toString() {
        f3.v vVar = f3.v.Ltr;
        return "PaddingValues(" + ((Object) f3.i.q(this.f24220b.b(vVar))) + ", " + ((Object) f3.i.q(this.f24220b.c())) + ", " + ((Object) f3.i.q(this.f24220b.d(vVar))) + ", " + ((Object) f3.i.q(this.f24220b.a())) + ')';
    }
}
