package yb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends a0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final c1 f23867q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final c1 f23868r;

    public a(c1 c1Var, c1 c1Var2) {
        m9.t.e(c1Var, "delegate");
        m9.t.e(c1Var2, "abbreviation");
        this.f23867q = c1Var;
        this.f23868r = c1Var2;
    }

    public final c1 Z() {
        return c1();
    }

    @Override // yb.l2
    /* JADX INFO: renamed from: b1 */
    public c1 Z0(q1 q1Var) {
        m9.t.e(q1Var, "newAttributes");
        return new a(c1().b1(q1Var), this.f23868r);
    }

    public yb.c1 b1(yb.q1 q1Var) {
        return Z0(q1Var);
    }

    @Override // yb.a0
    protected c1 c1() {
        return this.f23867q;
    }

    public final c1 f1() {
        return this.f23868r;
    }

    @Override // yb.c1
    /* JADX INFO: renamed from: g1, reason: merged with bridge method [inline-methods] */
    public a X0(boolean z10) {
        return new a(c1().a1(z10), this.f23868r.a1(z10));
    }

    public yb.c1 a1(boolean z10) {
        return X0(z10);
    }

    @Override // yb.a0
    /* JADX INFO: renamed from: h1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public a d1(zb.g gVar) {
        m9.t.e(gVar, "kotlinTypeRefiner");
        r0 r0VarA = gVar.a(c1());
        m9.t.c(r0VarA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        r0 r0VarA2 = gVar.a(this.f23868r);
        m9.t.c(r0VarA2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new a((c1) r0VarA, (c1) r0VarA2);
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
    /* JADX INFO: renamed from: i1, reason: merged with bridge method [inline-methods] */
    public a e1(c1 c1Var) {
        m9.t.e(c1Var, "delegate");
        return new a(c1Var, this.f23868r);
    }
}
