package yb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class d0 extends d2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f23874e = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d2 f23875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d2 f23876d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final d2 a(d2 d2Var, d2 d2Var2) {
            m9.t.e(d2Var, "first");
            m9.t.e(d2Var2, "second");
            if (d2Var.f()) {
                return d2Var2;
            }
            return d2Var2.f() ? d2Var : new d0(d2Var, d2Var2, null);
        }

        private a() {
        }
    }

    public /* synthetic */ d0(d2 d2Var, d2 d2Var2, m9.k kVar) {
        this(d2Var, d2Var2);
    }

    public static final d2 i(d2 d2Var, d2 d2Var2) {
        return f23874e.a(d2Var, d2Var2);
    }

    @Override // yb.d2
    public boolean a() {
        return this.f23875c.a() || this.f23876d.a();
    }

    @Override // yb.d2
    public boolean b() {
        return this.f23875c.b() || this.f23876d.b();
    }

    @Override // yb.d2
    public da.h d(da.h hVar) {
        m9.t.e(hVar, "annotations");
        return this.f23876d.d(this.f23875c.d(hVar));
    }

    @Override // yb.d2
    public a2 e(r0 r0Var) {
        m9.t.e(r0Var, "key");
        a2 a2VarE = this.f23875c.e(r0Var);
        return a2VarE == null ? this.f23876d.e(r0Var) : a2VarE;
    }

    @Override // yb.d2
    public boolean f() {
        return false;
    }

    @Override // yb.d2
    public r0 g(r0 r0Var, m2 m2Var) {
        m9.t.e(r0Var, "topLevelType");
        m9.t.e(m2Var, "position");
        return this.f23876d.g(this.f23875c.g(r0Var, m2Var), m2Var);
    }

    private d0(d2 d2Var, d2 d2Var2) {
        this.f23875c = d2Var;
        this.f23876d = d2Var2;
    }
}
