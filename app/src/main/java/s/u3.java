package s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class u3 implements o3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l0 f17869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private __NativeAlias_t_a0f149 f17870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private __NativeAlias_t_a0f149 f17871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private __NativeAlias_t_a0f149 f17872d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f17873e;

    public u3(l0 l0Var) {
        this.f17869a = l0Var;
        this.f17873e = l0Var.a();
    }

    @Override // s.o3
    public float a() {
        return this.f17873e;
    }

    @Override // s.o3
    public __NativeAlias_t_a0f149 b(long j10, __NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2) {
        if (this.f17871c == null) {
            this.f17871c = u.g(tVar);
        }
        __NativeAlias_t_a0f149 tVar3 = this.f17871c;
        if (tVar3 == null) {
            m9.t.r("velocityVector");
            tVar3 = null;
        }
        int iB = tVar3.b();
        for (int i10 = 0; i10 < iB; i10++) {
            __NativeAlias_t_a0f149 tVar4 = this.f17871c;
            if (tVar4 == null) {
                m9.t.r("velocityVector");
                tVar4 = null;
            }
            tVar4.e(i10, this.f17869a.b(j10, tVar.a(i10), tVar2.a(i10)));
        }
        __NativeAlias_t_a0f149 tVar5 = this.f17871c;
        if (tVar5 != null) {
            return tVar5;
        }
        m9.t.r("velocityVector");
        return null;
    }

    @Override // s.o3
    public long c(__NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2) {
        if (this.f17871c == null) {
            this.f17871c = u.g(tVar);
        }
        __NativeAlias_t_a0f149 tVar3 = this.f17871c;
        if (tVar3 == null) {
            m9.t.r("velocityVector");
            tVar3 = null;
        }
        int iB = tVar3.b();
        long jMax = 0;
        for (int i10 = 0; i10 < iB; i10++) {
            jMax = Math.max(jMax, this.f17869a.c(tVar.a(i10), tVar2.a(i10)));
        }
        return jMax;
    }

    @Override // s.o3
    public __NativeAlias_t_a0f149 d(__NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2) {
        if (this.f17872d == null) {
            this.f17872d = u.g(tVar);
        }
        __NativeAlias_t_a0f149 tVar3 = this.f17872d;
        if (tVar3 == null) {
            m9.t.r("targetVector");
            tVar3 = null;
        }
        int iB = tVar3.b();
        for (int i10 = 0; i10 < iB; i10++) {
            __NativeAlias_t_a0f149 tVar4 = this.f17872d;
            if (tVar4 == null) {
                m9.t.r("targetVector");
                tVar4 = null;
            }
            tVar4.e(i10, this.f17869a.d(tVar.a(i10), tVar2.a(i10)));
        }
        __NativeAlias_t_a0f149 tVar5 = this.f17872d;
        if (tVar5 != null) {
            return tVar5;
        }
        m9.t.r("targetVector");
        return null;
    }

    @Override // s.o3
    public __NativeAlias_t_a0f149 e(long j10, __NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2) {
        if (this.f17870b == null) {
            this.f17870b = u.g(tVar);
        }
        __NativeAlias_t_a0f149 tVar3 = this.f17870b;
        if (tVar3 == null) {
            m9.t.r("valueVector");
            tVar3 = null;
        }
        int iB = tVar3.b();
        for (int i10 = 0; i10 < iB; i10++) {
            __NativeAlias_t_a0f149 tVar4 = this.f17870b;
            if (tVar4 == null) {
                m9.t.r("valueVector");
                tVar4 = null;
            }
            tVar4.e(i10, this.f17869a.e(j10, tVar.a(i10), tVar2.a(i10)));
        }
        __NativeAlias_t_a0f149 tVar5 = this.f17870b;
        if (tVar5 != null) {
            return tVar5;
        }
        m9.t.r("valueVector");
        return null;
    }
}
