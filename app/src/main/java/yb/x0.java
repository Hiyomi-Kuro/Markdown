package yb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class x0 extends n2 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final xb.n f24029q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final l9.a f24030r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final xb.i f24031s;

    public x0(xb.n nVar, l9.a aVar) {
        m9.t.e(nVar, "storageManager");
        m9.t.e(aVar, "computation");
        this.f24029q = nVar;
        this.f24030r = aVar;
        this.f24031s = nVar.f(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 b1(zb.g gVar, x0 x0Var) {
        return gVar.a((cc.i) x0Var.f24030r.b());
    }

    @Override // yb.n2
    protected r0 X0() {
        return (r0) this.f24031s.b();
    }

    @Override // yb.n2
    public boolean Y0() {
        return this.f24031s.k();
    }


    /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
    public x0 d1(zb.g gVar) {
        m9.t.e(gVar, "kotlinTypeRefiner");
        return new x0(this.f24029q, new w0(gVar, this));
    }

    @Override
    public yb.r0 V0(zb.g gVar) {
        return d1(gVar);
    }
}
