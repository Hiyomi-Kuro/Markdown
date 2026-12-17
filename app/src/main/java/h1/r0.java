package h1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class r0 extends l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final l f11454g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f11455h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f11456i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private l9.l f11457j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private l9.l f11458k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f11459l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final l f11460m;

    public r0(l lVar, l9.l lVar2, boolean z10, boolean z11) {
        super(w.m(), q.f11436t.a(), null);
        l9.l lVarG;
        this.f11454g = lVar;
        this.f11455h = z10;
        this.f11456i = z11;
        this.f11457j = w.P(lVar2, (lVar == null || (lVarG = lVar.g()) == null) ? w.k().g() : lVarG, z10);
        this.f11459l = f1.v.a();
        this.f11460m = this;
    }

    private final l A() {
        l lVar = this.f11454g;
        return lVar == null ? w.k() : lVar;
    }

    @Override // h1.l
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public l9.l g() {
        return this.f11457j;
    }

    public final long C() {
        return this.f11459l;
    }


    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public Void D(l lVar) {
        d0.a();
        throw new y8.k();
    }

    public void m(l lVar) {
        D(lVar);
    }


    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public Void E(l lVar) {
        d0.a();
        throw new y8.k();
    }

    public void n(l lVar) {
        E(lVar);
    }

    public void F(l9.l lVar) {
        this.f11457j = lVar;
    }

    @Override // h1.l
    public void d() {
        l lVar;
        t(true);
        if (!this.f11456i || (lVar = this.f11454g) == null) {
            return;
        }
        lVar.d();
    }

    @Override // h1.l
    public q f() {
        return A().f();
    }

    @Override // h1.l
    public boolean h() {
        return A().h();
    }

    @Override // h1.l
    public long i() {
        return A().i();
    }

    @Override // h1.l
    public l9.l k() {
        return this.f11458k;
    }

    @Override // h1.l
    public void o() {
        A().o();
    }

    @Override // h1.l
    public void p(m0 m0Var) {
        A().p(m0Var);
    }

    @Override // h1.l
    public l x(l9.l lVar) {
        l9.l lVarQ = w.Q(lVar, g(), false, 4, null);
        return !this.f11455h ? w.I(A().x(null), lVarQ, true) : A().x(lVarQ);
    }
}
