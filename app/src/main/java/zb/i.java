package zb;

import ca.l1;
import java.util.List;
import yb.a2;
import yb.c1;
import yb.l2;
import yb.q1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends c1 implements cc.d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final cc.b f24643q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final n f24644r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final l2 f24645s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final q1 f24646t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f24647u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f24648v;

    public i(cc.b bVar, n nVar, l2 l2Var, q1 q1Var, boolean z10, boolean z11) {
        m9.t.e(bVar, "captureStatus");
        m9.t.e(nVar, "constructor");
        m9.t.e(q1Var, "attributes");
        this.f24643q = bVar;
        this.f24644r = nVar;
        this.f24645s = l2Var;
        this.f24646t = q1Var;
        this.f24647u = z10;
        this.f24648v = z11;
    }

    @Override // yb.r0
    public List R0() {
        return z8.u.l();
    }

    @Override // yb.r0
    public q1 S0() {
        return this.f24646t;
    }

    @Override // yb.r0
    public boolean U0() {
        return this.f24647u;
    }

    @Override // yb.l2
    /* JADX INFO: renamed from: b1 */
    public c1 Z0(q1 q1Var) {
        m9.t.e(q1Var, "newAttributes");
        return new i(this.f24643q, T0(), this.f24645s, q1Var, U0(), this.f24648v);
    }

    public yb.c1 b1(yb.q1 q1Var) {
        return Z0(q1Var);
    }

    public final cc.b c1() {
        return this.f24643q;
    }

    @Override // yb.r0
    /* JADX INFO: renamed from: d1, reason: merged with bridge method [inline-methods] */
    public n T0() {
        return this.f24644r;
    }

    public final l2 e1() {
        return this.f24645s;
    }

    public final boolean f1() {
        return this.f24648v;
    }

    @Override // yb.c1
    /* JADX INFO: renamed from: g1, reason: merged with bridge method [inline-methods] */
    public i X0(boolean z10) {
        return new i(this.f24643q, T0(), this.f24645s, S0(), z10, false, 32, null);
    }

    public yb.c1 a1(boolean z10) {
        return X0(z10);
    }


    /* JADX INFO: renamed from: h1, reason: merged with bridge method [inline-methods] */
    public i d1(g gVar) {
        m9.t.e(gVar, "kotlinTypeRefiner");
        cc.b bVar = this.f24643q;
        n nVarB = T0().b(gVar);
        l2 l2Var = this.f24645s;
        return new i(bVar, nVarB, l2Var != null ? gVar.a(l2Var).W0() : null, S0(), U0(), false, 32, null);
    }

    @Override
    public yb.r0 V0(zb.g gVar) {
        return d1(gVar);
    }

    @Override
    public yb.l2 Y0(zb.g gVar) {
        return d1(gVar);
    }

    @Override // yb.r0
    public rb.k u() {
        return ac.l.a(ac.h.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    public /* synthetic */ i(cc.b bVar, n nVar, l2 l2Var, q1 q1Var, boolean z10, boolean z11, int i10, m9.k kVar) {
        this(bVar, nVar, l2Var, (i10 & 8) != 0 ? q1.f23977q.k() : q1Var, (i10 & 16) != 0 ? false : z10, (i10 & 32) != 0 ? false : z11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(cc.b bVar, l2 l2Var, a2 a2Var, l1 l1Var) {
        this(bVar, new n(a2Var, null, null, l1Var, 6, null), l2Var, null, false, false, 56, null);
        m9.t.e(bVar, "captureStatus");
        m9.t.e(a2Var, "projection");
        m9.t.e(l1Var, "typeParameter");
    }
}
