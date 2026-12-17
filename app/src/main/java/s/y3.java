package s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class y3 implements s3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ t3 f17942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f17943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f17944c;

    private y3(float f10, float f11, v vVar) {
        this.f17942a = new t3(vVar);
        this.f17943b = f10;
        this.f17944c = f11;
    }

    @Override // s.m3
    public boolean a() {
        return this.f17942a.a();
    }

    @Override // s.m3
    public long b(__NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2, __NativeAlias_t_a0f149 tVar3) {
        return this.f17942a.b(tVar, tVar2, tVar3);
    }

    @Override // s.m3
    public __NativeAlias_t_a0f149 c(long j10, __NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2, __NativeAlias_t_a0f149 tVar3) {
        return this.f17942a.c(j10, tVar, tVar2, tVar3);
    }

    @Override // s.m3
    public __NativeAlias_t_a0f149 d(long j10, __NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2, __NativeAlias_t_a0f149 tVar3) {
        return this.f17942a.d(j10, tVar, tVar2, tVar3);
    }

    @Override // s.m3
    public __NativeAlias_t_a0f149 g(__NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2, __NativeAlias_t_a0f149 tVar3) {
        return this.f17942a.g(tVar, tVar2, tVar3);
    }

    public y3(float f10, float f11, __NativeAlias_t_a0f149 tVar) {
        this(f10, f11, n3.f(tVar, f10, f11));
    }
}
