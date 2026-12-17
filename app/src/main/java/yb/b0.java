package yb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b0 extends a0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final c1 f23869q;

    public b0(c1 c1Var) {
        m9.t.e(c1Var, "delegate");
        this.f23869q = c1Var;
    }

    @Override // yb.l2
    /* JADX INFO: renamed from: a1 */
    public c1 X0(boolean z10) {
        return z10 == U0() ? this : c1().a1(z10).b1(S0());
    }

    public yb.c1 a1(boolean z10) {
        return X0(z10);
    }

    @Override // yb.l2
    /* JADX INFO: renamed from: b1 */
    public c1 Z0(q1 q1Var) {
        m9.t.e(q1Var, "newAttributes");
        return q1Var != S0() ? new e1(this, q1Var) : this;
    }

    public yb.c1 b1(yb.q1 q1Var) {
        return Z0(q1Var);
    }

    @Override // yb.a0
    protected c1 c1() {
        return this.f23869q;
    }
}
