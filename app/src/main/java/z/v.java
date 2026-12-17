package z;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class v implements i2.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l9.l f24226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private i1 f24227c;

    public v(l9.l lVar) {
        this.f24226b = lVar;
    }

    @Override // k1.n
    public /* synthetic */ boolean a(l9.l lVar) {
        return k1.o.a(this, lVar);
    }

    @Override // k1.n
    public /* synthetic */ Object b(Object obj, l9.p pVar) {
        return k1.o.b(this, obj, pVar);
    }

    @Override // i2.d
    public void d(i2.l lVar) {
        i1 i1Var = (i1) lVar.X0(n1.d());
        if (m9.t.a(i1Var, this.f24227c)) {
            return;
        }
        this.f24227c = i1Var;
        this.f24226b.m(i1Var);
    }

    @Override // k1.n
    public /* synthetic */ k1.n e(k1.n nVar) {
        return k1.m.a(this, nVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v) && ((v) obj).f24226b == this.f24226b;
    }

    public int hashCode() {
        return this.f24226b.hashCode();
    }
}
