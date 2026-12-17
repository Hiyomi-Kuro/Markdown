package z;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class f0 implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i1 f24103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f3.e f24104b;

    public f0(i1 i1Var, f3.e eVar) {
        this.f24103a = i1Var;
        this.f24104b = eVar;
    }

    @Override // z.p0
    public float a() {
        f3.e eVar = this.f24104b;
        return eVar.A0(this.f24103a.c(eVar));
    }

    @Override // z.p0
    public float b(f3.v vVar) {
        f3.e eVar = this.f24104b;
        return eVar.A0(this.f24103a.a(eVar, vVar));
    }

    @Override // z.p0
    public float c() {
        f3.e eVar = this.f24104b;
        return eVar.A0(this.f24103a.b(eVar));
    }

    @Override // z.p0
    public float d(f3.v vVar) {
        f3.e eVar = this.f24104b;
        return eVar.A0(this.f24103a.d(eVar, vVar));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return m9.t.a(this.f24103a, f0Var.f24103a) && m9.t.a(this.f24104b, f0Var.f24104b);
    }

    public int hashCode() {
        return (this.f24103a.hashCode() * 31) + this.f24104b.hashCode();
    }

    public String toString() {
        return "InsetsPaddingValues(insets=" + this.f24103a + ", density=" + this.f24104b + ')';
    }
}
