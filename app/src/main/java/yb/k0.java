package yb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class k0 extends i0 implements j2 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final i0 f23933s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final r0 f23934t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(i0 i0Var, r0 r0Var) {
        super(i0Var.b1(), i0Var.c1());
        m9.t.e(i0Var, "origin");
        m9.t.e(r0Var, "enhancement");
        this.f23933s = i0Var;
        this.f23934t = r0Var;
    }

    @Override // yb.j2
    public r0 M() {
        return this.f23934t;
    }

    @Override // yb.l2
    public l2 X0(boolean z10) {
        return k2.d(L0().X0(z10), M().W0().X0(z10));
    }

    @Override // yb.l2
    public l2 Z0(q1 q1Var) {
        m9.t.e(q1Var, "newAttributes");
        return k2.d(L0().Z0(q1Var), M());
    }

    @Override // yb.i0
    public c1 a1() {
        return L0().a1();
    }

    @Override // yb.i0
    public String d1(jb.n nVar, jb.y yVar) {
        m9.t.e(nVar, "renderer");
        m9.t.e(yVar, "options");
        return yVar.f() ? nVar.S(M()) : L0().d1(nVar, yVar);
    }

    @Override // yb.j2
    /* JADX INFO: renamed from: e1, reason: merged with bridge method [inline-methods] */
    public i0 L0() {
        return this.f23933s;
    }


    /* JADX INFO: renamed from: f1, reason: merged with bridge method [inline-methods] */
    public k0 d1(zb.g gVar) {
        m9.t.e(gVar, "kotlinTypeRefiner");
        r0 r0VarA = gVar.a(L0());
        m9.t.c(r0VarA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.FlexibleType");
        return new k0((i0) r0VarA, gVar.a(M()));
    }

    @Override
    public yb.r0 V0(zb.g gVar) {
        return d1(gVar);
    }

    @Override
    public yb.l2 Y0(zb.g gVar) {
        return d1(gVar);
    }

    @Override // yb.i0
    public String toString() {
        return "[@EnhancedForWarnings(" + M() + ")] " + L0();
    }
}
