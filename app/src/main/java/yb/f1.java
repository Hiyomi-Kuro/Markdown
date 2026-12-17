package yb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class f1 extends a0 implements j2 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final c1 f23894q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final r0 f23895r;

    public f1(c1 c1Var, r0 r0Var) {
        m9.t.e(c1Var, "delegate");
        m9.t.e(r0Var, "enhancement");
        this.f23894q = c1Var;
        this.f23895r = r0Var;
    }

    @Override // yb.j2
    public r0 M() {
        return this.f23895r;
    }

    @Override // yb.l2
    /* JADX INFO: renamed from: a1 */
    public c1 X0(boolean z10) {
        l2 l2VarD = k2.d(L0().X0(z10), M().W0().X0(z10));
        m9.t.c(l2VarD, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (c1) l2VarD;
    }

    public yb.c1 a1(boolean z10) {
        return X0(z10);
    }

    @Override // yb.l2
    /* JADX INFO: renamed from: b1 */
    public c1 Z0(q1 q1Var) {
        m9.t.e(q1Var, "newAttributes");
        l2 l2VarD = k2.d(L0().Z0(q1Var), M());
        m9.t.c(l2VarD, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (c1) l2VarD;
    }

    public yb.c1 b1(yb.q1 q1Var) {
        return Z0(q1Var);
    }

    @Override // yb.a0
    protected c1 c1() {
        return this.f23894q;
    }

    @Override // yb.j2
    /* JADX INFO: renamed from: f1, reason: merged with bridge method [inline-methods] */
    public c1 L0() {
        return c1();
    }

    @Override // yb.a0
    /* JADX INFO: renamed from: g1, reason: merged with bridge method [inline-methods] */
    public f1 d1(zb.g gVar) {
        m9.t.e(gVar, "kotlinTypeRefiner");
        r0 r0VarA = gVar.a(c1());
        m9.t.c(r0VarA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new f1((c1) r0VarA, gVar.a(M()));
    }

    @Override
    public yb.r0 V0(zb.g gVar) {
        return d1(gVar);
    }

    @Override
    public yb.l2 Y0(zb.g gVar) {
        return d1(gVar);
    }

    @Override // yb.a0
    /* JADX INFO: renamed from: h1, reason: merged with bridge method [inline-methods] */
    public f1 e1(c1 c1Var) {
        m9.t.e(c1Var, "delegate");
        return new f1(c1Var, M());
    }

    @Override // yb.c1
    public String toString() {
        return "[@EnhancedForWarnings(" + M() + ")] " + L0();
    }
}
