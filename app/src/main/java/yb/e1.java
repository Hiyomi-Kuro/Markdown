package yb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class e1 extends b0 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final q1 f23889r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(c1 c1Var, q1 q1Var) {
        super(c1Var);
        m9.t.e(c1Var, "delegate");
        m9.t.e(q1Var, "attributes");
        this.f23889r = q1Var;
    }

    @Override // yb.a0, yb.r0
    public q1 S0() {
        return this.f23889r;
    }

    @Override // yb.a0
    /* JADX INFO: renamed from: f1, reason: merged with bridge method [inline-methods] */
    public e1 e1(c1 c1Var) {
        m9.t.e(c1Var, "delegate");
        return new e1(c1Var, S0());
    }
}
