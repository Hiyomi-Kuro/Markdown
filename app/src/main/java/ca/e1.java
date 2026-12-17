package ca;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f7147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l9.l f7148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zb.g f7149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final xb.i f7150d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ t9.k[] f7146f = {m9.p0.g(new m9.g0(e1.class, "scopeForOwnerModule", "getScopeForOwnerModule()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0))};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f7145e = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final e1 a(e eVar, xb.n nVar, zb.g gVar, l9.l lVar) {
            m9.t.e(eVar, "classDescriptor");
            m9.t.e(nVar, "storageManager");
            m9.t.e(gVar, "kotlinTypeRefinerForOwnerModule");
            m9.t.e(lVar, "scopeFactory");
            return new e1(eVar, nVar, lVar, gVar, null);
        }

        private a() {
        }
    }

    public /* synthetic */ e1(e eVar, xb.n nVar, l9.l lVar, zb.g gVar, m9.k kVar) {
        this(eVar, nVar, lVar, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final rb.k d(e1 e1Var, zb.g gVar) {
        return (rb.k) e1Var.f7148b.m(gVar);
    }

    private final rb.k e() {
        return (rb.k) xb.m.a(this.f7150d, this, f7146f[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final rb.k f(e1 e1Var) {
        return (rb.k) e1Var.f7148b.m(e1Var.f7149c);
    }

    public final rb.k c(zb.g gVar) {
        m9.t.e(gVar, "kotlinTypeRefiner");
        if (!gVar.d(ob.e.s(this.f7147a))) {
            return e();
        }
        yb.u1 u1VarO = this.f7147a.o();
        m9.t.d(u1VarO, "getTypeConstructor(...)");
        return !gVar.e(u1VarO) ? e() : gVar.c(this.f7147a, new d1(this, gVar));
    }

    private e1(e eVar, xb.n nVar, l9.l lVar, zb.g gVar) {
        this.f7147a = eVar;
        this.f7148b = lVar;
        this.f7149c = gVar;
        this.f7150d = nVar.f(new c1(this));
    }
}
