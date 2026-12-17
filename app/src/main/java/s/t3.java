package s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class t3 implements s3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f17859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private __NativeAlias_t_a0f149 f17860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private __NativeAlias_t_a0f149 f17861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private __NativeAlias_t_a0f149 f17862d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k0 f17863a;

        a(k0 k0Var) {
            this.f17863a = k0Var;
        }

        @Override // s.v
        public k0 get(int i10) {
            return this.f17863a;
        }
    }

    public t3(v vVar) {
        this.f17859a = vVar;
    }

    @Override // s.m3
    public /* synthetic */ boolean a() {
        return r3.a(this);
    }

    @Override // s.m3
    public long b(__NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2, __NativeAlias_t_a0f149 tVar3) {
        int iB = tVar.b();
        long jMax = 0;
        for (int i10 = 0; i10 < iB; i10++) {
            jMax = Math.max(jMax, this.f17859a.get(i10).c(tVar.a(i10), tVar2.a(i10), tVar3.a(i10)));
        }
        return jMax;
    }

    @Override // s.m3
    public __NativeAlias_t_a0f149 c(long j10, __NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2, __NativeAlias_t_a0f149 tVar3) {
        if (this.f17861c == null) {
            this.f17861c = u.g(tVar3);
        }
        __NativeAlias_t_a0f149 tVar4 = this.f17861c;
        if (tVar4 == null) {
            m9.t.r("velocityVector");
            tVar4 = null;
        }
        int iB = tVar4.b();
        for (int i10 = 0; i10 < iB; i10++) {
            __NativeAlias_t_a0f149 tVar5 = this.f17861c;
            if (tVar5 == null) {
                m9.t.r("velocityVector");
                tVar5 = null;
            }
            tVar5.e(i10, this.f17859a.get(i10).b(j10, tVar.a(i10), tVar2.a(i10), tVar3.a(i10)));
        }
        __NativeAlias_t_a0f149 tVar6 = this.f17861c;
        if (tVar6 != null) {
            return tVar6;
        }
        m9.t.r("velocityVector");
        return null;
    }

    @Override // s.m3
    public __NativeAlias_t_a0f149 d(long j10, __NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2, __NativeAlias_t_a0f149 tVar3) {
        if (this.f17860b == null) {
            this.f17860b = u.g(tVar);
        }
        __NativeAlias_t_a0f149 tVar4 = this.f17860b;
        if (tVar4 == null) {
            m9.t.r("valueVector");
            tVar4 = null;
        }
        int iB = tVar4.b();
        for (int i10 = 0; i10 < iB; i10++) {
            __NativeAlias_t_a0f149 tVar5 = this.f17860b;
            if (tVar5 == null) {
                m9.t.r("valueVector");
                tVar5 = null;
            }
            tVar5.e(i10, this.f17859a.get(i10).e(j10, tVar.a(i10), tVar2.a(i10), tVar3.a(i10)));
        }
        __NativeAlias_t_a0f149 tVar6 = this.f17860b;
        if (tVar6 != null) {
            return tVar6;
        }
        m9.t.r("valueVector");
        return null;
    }

    @Override // s.m3
    public __NativeAlias_t_a0f149 g(__NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2, __NativeAlias_t_a0f149 tVar3) {
        if (this.f17862d == null) {
            this.f17862d = u.g(tVar3);
        }
        __NativeAlias_t_a0f149 tVar4 = this.f17862d;
        if (tVar4 == null) {
            m9.t.r("endVelocityVector");
            tVar4 = null;
        }
        int iB = tVar4.b();
        for (int i10 = 0; i10 < iB; i10++) {
            __NativeAlias_t_a0f149 tVar5 = this.f17862d;
            if (tVar5 == null) {
                m9.t.r("endVelocityVector");
                tVar5 = null;
            }
            tVar5.e(i10, this.f17859a.get(i10).d(tVar.a(i10), tVar2.a(i10), tVar3.a(i10)));
        }
        __NativeAlias_t_a0f149 tVar6 = this.f17862d;
        if (tVar6 != null) {
            return tVar6;
        }
        m9.t.r("endVelocityVector");
        return null;
    }

    public t3(k0 k0Var) {
        this(new a(k0Var));
    }
}
