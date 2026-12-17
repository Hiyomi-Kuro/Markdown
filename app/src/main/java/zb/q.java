package zb;

import yb.l2;
import yb.r0;
import yb.t1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class q implements p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f24662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f24663d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final kb.o f24664e;

    public q(g gVar, f fVar) {
        m9.t.e(gVar, "kotlinTypeRefiner");
        m9.t.e(fVar, "kotlinTypePreparator");
        this.f24662c = gVar;
        this.f24663d = fVar;
        kb.o oVarM = kb.o.m(d());
        m9.t.d(oVarM, "createWithTypeRefiner(...)");
        this.f24664e = oVarM;
    }

    @Override // zb.p
    public kb.o a() {
        return this.f24664e;
    }

    @Override // zb.e
    public boolean b(r0 r0Var, r0 r0Var2) {
        m9.t.e(r0Var, "a");
        m9.t.e(r0Var2, "b");
        return e(zb.a.b(false, false, null, f(), d(), 6, null), r0Var.W0(), r0Var2.W0());
    }

    @Override // zb.e
    public boolean c(r0 r0Var, r0 r0Var2) {
        m9.t.e(r0Var, "subtype");
        m9.t.e(r0Var2, "supertype");
        return g(zb.a.b(true, false, null, f(), d(), 6, null), r0Var.W0(), r0Var2.W0());
    }

    @Override // zb.p
    public g d() {
        return this.f24662c;
    }

    public final boolean e(t1 t1Var, l2 l2Var, l2 l2Var2) {
        m9.t.e(t1Var, "<this>");
        m9.t.e(l2Var, "a");
        m9.t.e(l2Var2, "b");
        return yb.g.f23903a.m(t1Var, l2Var, l2Var2);
    }

    public f f() {
        return this.f24663d;
    }

    public final boolean g(t1 t1Var, l2 l2Var, l2 l2Var2) {
        m9.t.e(t1Var, "<this>");
        m9.t.e(l2Var, "subType");
        m9.t.e(l2Var2, "superType");
        return yb.g.w(yb.g.f23903a, t1Var, l2Var, l2Var2, false, 8, null);
    }

    public /* synthetic */ q(g gVar, f fVar, int i10, m9.k kVar) {
        this(gVar, (i10 & 2) != 0 ? f.a.f24640a : fVar);
    }
}
