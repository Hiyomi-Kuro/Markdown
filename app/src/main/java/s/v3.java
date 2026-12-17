package s;

import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class v3 implements m3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q3 f17881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final __NativeAlias_h1_a0f149 f17882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f17883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f17884d;

    public /* synthetic */ v3(q3 q3Var, __NativeAlias_h1_a0f149 h1Var, long j10, m9.k kVar) {
        this(q3Var, h1Var, j10);
    }

    private final long h(long j10) {
        long j11 = this.f17884d;
        if (j10 + j11 <= 0) {
            return 0L;
        }
        long j12 = j10 + j11;
        long j13 = this.f17883c;
        long j14 = j12 / j13;
        if (this.f17882b != __NativeAlias_h1_a0f149.Restart && j14 % ((long) 2) != 0) {
            return ((j14 + 1) * j13) - j12;
        }
        Long.signum(j14);
        return j12 - (j14 * j13);
    }

    private final __NativeAlias_t_a0f149 i(long j10, __NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2, __NativeAlias_t_a0f149 tVar3) {
        long j11 = this.f17884d;
        long j12 = j10 + j11;
        long j13 = this.f17883c;
        return j12 > j13 ? this.f17881a.c(j13 - j11, tVar, tVar3, tVar2) : tVar2;
    }

    @Override // s.m3
    public boolean a() {
        return true;
    }

    @Override // s.m3
    public long b(__NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2, __NativeAlias_t_a0f149 tVar3) {
        return LongCompanionObject.MAX_VALUE;
    }

    @Override // s.m3
    public __NativeAlias_t_a0f149 c(long j10, __NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2, __NativeAlias_t_a0f149 tVar3) {
        return this.f17881a.c(h(j10), tVar, tVar2, i(j10, tVar, tVar3, tVar2));
    }

    @Override // s.m3
    public __NativeAlias_t_a0f149 d(long j10, __NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2, __NativeAlias_t_a0f149 tVar3) {
        return this.f17881a.d(h(j10), tVar, tVar2, i(j10, tVar, tVar3, tVar2));
    }

    @Override // s.m3
    public /* synthetic */ __NativeAlias_t_a0f149 g(__NativeAlias_t_a0f149 tVar, __NativeAlias_t_a0f149 tVar2, __NativeAlias_t_a0f149 tVar3) {
        return l3.a(this, tVar, tVar2, tVar3);
    }

    private v3(q3 q3Var, __NativeAlias_h1_a0f149 h1Var, long j10) {
        this.f17881a = q3Var;
        this.f17882b = h1Var;
        this.f17883c = ((long) (q3Var.e() + q3Var.f())) * 1000000;
        this.f17884d = j10 * 1000000;
    }
}
