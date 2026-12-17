package z;

import x0.g2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class b0 implements i2.d, i2.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g2 f24067b;

    public /* synthetic */ b0(m9.k kVar) {
        this();
    }

    private final i1 i() {
        return (i1) this.f24067b.getValue();
    }

    private final void k(i1 i1Var) {
        this.f24067b.setValue(i1Var);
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
        k(g((i1) lVar.X0(n1.d())));
    }

    @Override // k1.n
    public /* synthetic */ k1.n e(k1.n nVar) {
        return k1.m.a(this, nVar);
    }

    public abstract i1 g(i1 i1Var);

    @Override // i2.k
    public i2.m getKey() {
        return n1.d();
    }

    @Override // i2.k
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public i1 getValue() {
        return i();
    }

    private b0() {
        this.f24067b = x0.a5.f(l1.a(0, 0, 0, 0), x0.a5.n());
    }
}
