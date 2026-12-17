package s;

import x0.n5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class n implements n5 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final q2 f17769p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final x0.g2 f17770q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private __NativeAlias_t_a0f149 f17771r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f17772s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f17773t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f17774u;

    public n(q2 q2Var, Object obj, __NativeAlias_t_a0f149 tVar, long j10, long j11, boolean z10) {
        __NativeAlias_t_a0f149 tVarE;
        this.f17769p = q2Var;
        this.f17770q = x0.a5.f(obj, x0.a5.n());
        this.f17771r = (tVar == null || (tVarE = u.e(tVar)) == null) ? o.g(q2Var, obj) : tVarE;
        this.f17772s = j10;
        this.f17773t = j11;
        this.f17774u = z10;
    }

    public final long e() {
        return this.f17773t;
    }

    @Override // x0.n5
    public Object getValue() {
        return this.f17770q.getValue();
    }

    public final long j() {
        return this.f17772s;
    }

    public final q2 l() {
        return this.f17769p;
    }

    public final Object m() {
        return this.f17769p.b().m(this.f17771r);
    }

    public final __NativeAlias_t_a0f149 p() {
        return this.f17771r;
    }

    public final boolean r() {
        return this.f17774u;
    }

    public final void s(long j10) {
        this.f17773t = j10;
    }

    public final void t(long j10) {
        this.f17772s = j10;
    }

    public String toString() {
        return "AnimationState(value=" + getValue() + ", velocity=" + m() + ", isRunning=" + this.f17774u + ", lastFrameTimeNanos=" + this.f17772s + ", finishedTimeNanos=" + this.f17773t + ')';
    }

    public final void u(boolean z10) {
        this.f17774u = z10;
    }

    public void v(Object obj) {
        this.f17770q.setValue(obj);
    }

    public final void w(__NativeAlias_t_a0f149 tVar) {
        this.f17771r = tVar;
    }

    public /* synthetic */ n(q2 q2Var, Object obj, __NativeAlias_t_a0f149 tVar, long j10, long j11, boolean z10, int i10, m9.k kVar) {
        this(q2Var, obj, (i10 & 4) != 0 ? null : tVar, (i10 & 8) != 0 ? Long.MIN_VALUE : j10, (i10 & 16) != 0 ? Long.MIN_VALUE : j11, (i10 & 32) != 0 ? false : z10);
    }
}
