package h1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class q0 extends d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final d f11448s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f11449t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f11450u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private l9.l f11451v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private l9.l f11452w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final long f11453x;

    private static l9.l inheritedFunction(d dVar) {
        if (dVar == null) {
            return w.k().g();
        }
        l9.l function = dVar.g();
        return function == null ? w.k().g() : function;
    }

    private static l9.l inheritedVariable(d dVar) {
        if (dVar == null) {
            return w.k().k();
        }
        l9.l variable = dVar.k();
        return variable == null ? w.k().k() : variable;
    }

    public q0(d dVar, l9.l lVar, l9.l lVar2, boolean z10, boolean z11) {
        super(w.m(), q.f11436t.a(), w.P(lVar, inheritedFunction(dVar), z10), w.S(lVar2, inheritedVariable(dVar)));
        this.f11448s = dVar;
        this.f11449t = z10;
        this.f11450u = z11;
        this.f11451v = super.g();
        this.f11452w = super.k();
        this.f11453x = f1.v.a();
    }

    private final d U() {
        d dVar = this.f11448s;
        return dVar == null ? w.k() : dVar;
    }

    @Override // h1.d
    public n C() {
        return U().C();
    }

    @Override // h1.d
    public p.p0 E() {
        return U().E();
    }

    @Override // h1.d, h1.l
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public l9.l g() {
        return this.f11451v;
    }

    @Override // h1.d
    public void Q(p.p0 p0Var) {
        d0.a();
        throw new y8.k();
    }

    @Override // h1.d
    public d R(l9.l lVar, l9.l lVar2) {
        l9.l lVarQ = w.Q(lVar, g(), false, 4, null);
        l9.l lVarS = w.S(lVar2, k());
        return !this.f11449t ? new q0(U().R(null, lVarS), lVarQ, lVarS, false, true) : U().R(lVarQ, lVarS);
    }

    public final long V() {
        return this.f11453x;
    }


    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public Void W(l lVar) {
        d0.a();
        throw new y8.k();
    }

    public void m(l lVar) {
        W(lVar);
    }


    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public Void X(l lVar) {
        d0.a();
        throw new y8.k();
    }

    public void n(l lVar) {
        X(lVar);
    }

    public void Y(l9.l lVar) {
        this.f11451v = lVar;
    }

    public void Z(l9.l lVar) {
        this.f11452w = lVar;
    }

    @Override // h1.d, h1.l
    public void d() {
        d dVar;
        t(true);
        if (!this.f11450u || (dVar = this.f11448s) == null) {
            return;
        }
        dVar.d();
    }

    @Override // h1.l
    public q f() {
        return U().f();
    }

    @Override // h1.d, h1.l
    public boolean h() {
        return U().h();
    }

    @Override // h1.l
    public long i() {
        return U().i();
    }

    @Override // h1.d, h1.l
    public int j() {
        return U().j();
    }

    @Override // h1.d, h1.l
    public l9.l k() {
        return this.f11452w;
    }

    @Override // h1.d, h1.l
    public void o() {
        U().o();
    }

    @Override // h1.d, h1.l
    public void p(m0 m0Var) {
        U().p(m0Var);
    }

    @Override // h1.l
    public void u(q qVar) {
        d0.a();
        throw new y8.k();
    }

    @Override // h1.l
    public void v(long j10) {
        d0.a();
        throw new y8.k();
    }

    @Override // h1.d, h1.l
    public void w(int i10) {
        U().w(i10);
    }

    @Override // h1.d, h1.l
    public l x(l9.l lVar) {
        l9.l lVarQ = w.Q(lVar, g(), false, 4, null);
        return !this.f11449t ? w.I(U().x(null), lVarQ, true) : U().x(lVarQ);
    }
}
