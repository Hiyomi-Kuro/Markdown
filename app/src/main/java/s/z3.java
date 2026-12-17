package s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class z3 implements q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f17963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f17964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f0 f17965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t3 f17966d;

    public z3(int i10, int i11, f0 f0Var) {
        this.f17963a = i10;
        this.f17964b = i11;
        this.f17965c = f0Var;
        this.f17966d = new t3(new n0(f(), e(), f0Var));
    }

    @Override // s.m3
    public /* synthetic */ boolean a() {
        return r3.a(this);
    }

    @Override // s.m3
    public /* synthetic */ long b(__NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2, __NativeAlias_t_a0f149 tVar3) {
        return p3.a(this, tVar, tVar2, tVar3);
    }

    @Override // s.m3
    public __NativeAlias_t_a0f149 c(long j10, __NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2, __NativeAlias_t_a0f149 tVar3) {
        return this.f17966d.c(j10, tVar, tVar2, tVar3);
    }

    @Override // s.m3
    public __NativeAlias_t_a0f149 d(long j10, __NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2, __NativeAlias_t_a0f149 tVar3) {
        return this.f17966d.d(j10, tVar, tVar2, tVar3);
    }

    @Override // s.q3
    public int e() {
        return this.f17964b;
    }

    @Override // s.q3
    public int f() {
        return this.f17963a;
    }

    @Override // s.m3
    public /* synthetic */ __NativeAlias_t_a0f149 g(__NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2, __NativeAlias_t_a0f149 tVar3) {
        return l3.a(this, tVar, tVar2, tVar3);
    }
}
