package s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class z1 implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m3 f17954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q2 f17955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f17956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f17957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private __NativeAlias_t_a0f149 f17958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private __NativeAlias_t_a0f149 f17959f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final __NativeAlias_t_a0f149 f17960g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f17961h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private __NativeAlias_t_a0f149 f17962i;

    public z1(m3 m3Var, q2 q2Var, Object obj, Object obj2, __NativeAlias_t_a0f149 tVar) {
        __NativeAlias_t_a0f149 tVarE;
        this.f17954a = m3Var;
        this.f17955b = q2Var;
        this.f17956c = obj2;
        this.f17957d = obj;
        this.f17958e = (__NativeAlias_t_a0f149) c().a().m(obj);
        this.f17959f = (__NativeAlias_t_a0f149) c().a().m(obj2);
        this.f17960g = (tVar == null || (tVarE = u.e(tVar)) == null) ? u.g((__NativeAlias_t_a0f149) c().a().m(obj)) : tVarE;
        this.f17961h = -1L;
    }

    private final __NativeAlias_t_a0f149 h() {
        __NativeAlias_t_a0f149 tVar = this.f17962i;
        if (tVar != null) {
            return tVar;
        }
        __NativeAlias_t_a0f149 tVarG = this.f17954a.g(this.f17958e, this.f17959f, this.f17960g);
        this.f17962i = tVarG;
        return tVarG;
    }

    @Override // s.g
    public boolean a() {
        return this.f17954a.a();
    }

    @Override // s.g
    public long b() {
        if (this.f17961h < 0) {
            this.f17961h = this.f17954a.b(this.f17958e, this.f17959f, this.f17960g);
        }
        return this.f17961h;
    }

    @Override // s.g
    public q2 c() {
        return this.f17955b;
    }

    @Override // s.g
    public __NativeAlias_t_a0f149 d(long j10) {
        return !e(j10) ? this.f17954a.c(j10, this.f17958e, this.f17959f, this.f17960g) : h();
    }

    @Override // s.g
    public /* synthetic */ boolean e(long j10) {
        return f.a(this, j10);
    }

    @Override // s.g
    public Object f(long j10) {
        if (e(j10)) {
            return g();
        }
        __NativeAlias_t_a0f149 tVarD = this.f17954a.d(j10, this.f17958e, this.f17959f, this.f17960g);
        int iB = tVarD.b();
        for (int i10 = 0; i10 < iB; i10++) {
            if (Float.isNaN(tVarD.a(i10))) {
                g1.b("AnimationVector cannot contain a NaN. " + tVarD + ". Animation: " + this + ", playTimeNanos: " + j10);
            }
        }
        return c().b().m(tVarD);
    }

    @Override // s.g
    public Object g() {
        return this.f17956c;
    }

    public final Object i() {
        return this.f17957d;
    }

    public String toString() {
        return "TargetBasedAnimation: " + i() + " -> " + g() + ",initial velocity: " + this.f17960g + ", duration: " + i.b(this) + " ms,animationSpec: " + this.f17954a;
    }

    public /* synthetic */ z1(l lVar, q2 q2Var, Object obj, Object obj2, __NativeAlias_t_a0f149 tVar, int i10, m9.k kVar) {
        this(lVar, q2Var, obj, obj2, (i10 & 16) != 0 ? null : tVar);
    }

    public z1(l lVar, q2 q2Var, Object obj, Object obj2, __NativeAlias_t_a0f149 tVar) {
        this(lVar.a(q2Var), q2Var, obj, obj2, tVar);
    }
}
