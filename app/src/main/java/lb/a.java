package lb;

import ac.h;
import ac.l;
import java.util.List;
import m9.t;
import rb.k;
import yb.a2;
import yb.c1;
import yb.q1;
import z8.u;
import zb.g;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends c1 implements cc.d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final a2 f14145q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final b f14146r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f14147s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final q1 f14148t;

    public a(a2 a2Var, b bVar, boolean z10, q1 q1Var) {
        t.e(a2Var, "typeProjection");
        t.e(bVar, "constructor");
        t.e(q1Var, "attributes");
        this.f14145q = a2Var;
        this.f14146r = bVar;
        this.f14147s = z10;
        this.f14148t = q1Var;
    }

    @Override // yb.r0
    public List R0() {
        return u.l();
    }

    @Override // yb.r0
    public q1 S0() {
        return this.f14148t;
    }

    @Override // yb.r0
    public boolean U0() {
        return this.f14147s;
    }

    @Override // yb.l2
    /* JADX INFO: renamed from: b1 */
    public c1 Z0(q1 q1Var) {
        t.e(q1Var, "newAttributes");
        return new a(this.f14145q, T0(), U0(), q1Var);
    }

    public yb.c1 b1(yb.q1 q1Var) {
        return Z0(q1Var);
    }

    @Override // yb.r0
    /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
    public b T0() {
        return this.f14146r;
    }

    @Override // yb.c1
    /* JADX INFO: renamed from: d1, reason: merged with bridge method [inline-methods] */
    public a X0(boolean z10) {
        return z10 == U0() ? this : new a(this.f14145q, T0(), z10, S0());
    }

    public yb.c1 a1(boolean z10) {
        return X0(z10);
    }


    /* JADX INFO: renamed from: e1, reason: merged with bridge method [inline-methods] */
    public a d1(g gVar) {
        t.e(gVar, "kotlinTypeRefiner");
        a2 a2VarB = this.f14145q.b(gVar);
        t.d(a2VarB, "refine(...)");
        return new a(a2VarB, T0(), U0(), S0());
    }

    @Override
    public yb.r0 V0(zb.g gVar) {
        return d1(gVar);
    }

    @Override
    public yb.l2 Y0(zb.g gVar) {
        return d1(gVar);
    }

    @Override // yb.c1
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Captured(");
        sb2.append(this.f14145q);
        sb2.append(')');
        sb2.append(U0() ? "?" : "");
        return sb2.toString();
    }

    @Override // yb.r0
    public k u() {
        return l.a(h.CAPTURED_TYPE_SCOPE, true, new String[0]);
    }

    public /* synthetic */ a(a2 a2Var, b bVar, boolean z10, q1 q1Var, int i10, m9.k kVar) {
        this(a2Var, (i10 & 2) != 0 ? new c(a2Var) : bVar, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? q1.f23977q.k() : q1Var);
    }
}
