package s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class n1 implements m3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m3 f17780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f17781b;

    public n1(m3 m3Var, long j10) {
        this.f17780a = m3Var;
        this.f17781b = j10;
    }

    @Override // s.m3
    public boolean a() {
        return this.f17780a.a();
    }

    @Override // s.m3
    public long b(__NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2, __NativeAlias_t_a0f149 tVar3) {
        return this.f17780a.b(tVar, tVar2, tVar3) + this.f17781b;
    }

    @Override // s.m3
    public __NativeAlias_t_a0f149 c(long j10, __NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2, __NativeAlias_t_a0f149 tVar3) {
        long j11 = this.f17781b;
        return j10 < j11 ? tVar3 : this.f17780a.c(j10 - j11, tVar, tVar2, tVar3);
    }

    @Override // s.m3
    public __NativeAlias_t_a0f149 d(long j10, __NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2, __NativeAlias_t_a0f149 tVar3) {
        long j11 = this.f17781b;
        return j10 < j11 ? tVar : this.f17780a.d(j10 - j11, tVar, tVar2, tVar3);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof n1)) {
            return false;
        }
        n1 n1Var = (n1) obj;
        return n1Var.f17781b == this.f17781b && m9.t.a(n1Var.f17780a, this.f17780a);
    }

    @Override // s.m3
    public /* synthetic */ __NativeAlias_t_a0f149 g(__NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2, __NativeAlias_t_a0f149 tVar3) {
        return l3.a(this, tVar, tVar2, tVar3);
    }

    public int hashCode() {
        return (this.f17780a.hashCode() * 31) + p.r.a(this.f17781b);
    }
}
