package s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a0 implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o3 f17595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q2 f17596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f17597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final __NativeAlias_t_a0f149 f17598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final __NativeAlias_t_a0f149 f17599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final __NativeAlias_t_a0f149 f17600f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f17601g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f17602h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f17603i = false;

    public a0(o3 o3Var, q2 q2Var, Object obj, __NativeAlias_t_a0f149 tVar) {
        this.f17595a = o3Var;
        this.f17596b = q2Var;
        this.f17597c = obj;
        __NativeAlias_t_a0f149 tVar2 = (__NativeAlias_t_a0f149) c().a().m(obj);
        this.f17598d = tVar2;
        this.f17599e = u.e(tVar);
        this.f17601g = c().b().m(o3Var.d(tVar2, tVar));
        this.f17602h = o3Var.c(tVar2, tVar);
        __NativeAlias_t_a0f149 tVarE = u.e(o3Var.b(b(), tVar2, tVar));
        this.f17600f = tVarE;
        int iB = tVarE.b();
        for (int i10 = 0; i10 < iB; i10++) {
            __NativeAlias_t_a0f149 tVar3 = this.f17600f;
            tVar3.e(i10, s9.g.k(tVar3.a(i10), -this.f17595a.a(), this.f17595a.a()));
        }
    }

    @Override // s.g
    public boolean a() {
        return this.f17603i;
    }

    @Override // s.g
    public long b() {
        return this.f17602h;
    }

    @Override // s.g
    public q2 c() {
        return this.f17596b;
    }

    @Override // s.g
    public __NativeAlias_t_a0f149 d(long j10) {
        return !e(j10) ? this.f17595a.b(j10, this.f17598d, this.f17599e) : this.f17600f;
    }

    @Override // s.g
    public /* synthetic */ boolean e(long j10) {
        return f.a(this, j10);
    }

    @Override // s.g
    public Object f(long j10) {
        return !e(j10) ? c().b().m(this.f17595a.e(j10, this.f17598d, this.f17599e)) : g();
    }

    @Override // s.g
    public Object g() {
        return this.f17601g;
    }

    public a0(b0 b0Var, q2 q2Var, Object obj, __NativeAlias_t_a0f149 tVar) {
        this(b0Var.a(q2Var), q2Var, obj, tVar);
    }
}
