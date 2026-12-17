package yb;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class d1 extends c1 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final u1 f23877q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List f23878r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f23879s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final rb.k f23880t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final l9.l f23881u;

    public d1(u1 u1Var, List list, boolean z10, rb.k kVar, l9.l lVar) {
        m9.t.e(u1Var, "constructor");
        m9.t.e(list, "arguments");
        m9.t.e(kVar, "memberScope");
        m9.t.e(lVar, "refinedTypeFactory");
        this.f23877q = u1Var;
        this.f23878r = list;
        this.f23879s = z10;
        this.f23880t = kVar;
        this.f23881u = lVar;
        if (!(u() instanceof ac.g) || (u() instanceof ac.m)) {
            return;
        }
        throw new IllegalStateException("SimpleTypeImpl should not be created for error type: " + u() + '\n' + T0());
    }

    @Override // yb.r0
    public List R0() {
        return this.f23878r;
    }

    @Override // yb.r0
    public q1 S0() {
        return q1.f23977q.k();
    }

    @Override // yb.r0
    public u1 T0() {
        return this.f23877q;
    }

    @Override // yb.r0
    public boolean U0() {
        return this.f23879s;
    }

    @Override // yb.l2
    /* JADX INFO: renamed from: a1 */
    public c1 X0(boolean z10) {
        if (z10 == U0()) {
            return this;
        }
        return z10 ? new a1(this) : new y0(this);
    }

    public yb.c1 a1(boolean z10) {
        return X0(z10);
    }

    @Override // yb.l2
    /* JADX INFO: renamed from: b1 */
    public c1 Z0(q1 q1Var) {
        m9.t.e(q1Var, "newAttributes");
        return q1Var.isEmpty() ? this : new e1(this, q1Var);
    }

    public yb.c1 b1(yb.q1 q1Var) {
        return Z0(q1Var);
    }


    /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
    public c1 d1(zb.g gVar) {
        m9.t.e(gVar, "kotlinTypeRefiner");
        c1 c1Var = (c1) this.f23881u.m(gVar);
        return c1Var == null ? this : c1Var;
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
        return this.f23880t;
    }
}
