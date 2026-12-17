package yb;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a0 extends c1 {
    @Override // yb.r0
    public List R0() {
        return c1().R0();
    }

    @Override // yb.r0
    public q1 S0() {
        return c1().S0();
    }

    @Override // yb.r0
    public u1 T0() {
        return c1().T0();
    }

    @Override // yb.r0
    public boolean U0() {
        return c1().U0();
    }

    protected abstract c1 c1();


    public c1 d1(zb.g gVar) {
        m9.t.e(gVar, "kotlinTypeRefiner");
        r0 r0VarA = gVar.a(c1());
        m9.t.c(r0VarA, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return e1((c1) r0VarA);
    }

    @Override
    public yb.r0 V0(zb.g gVar) {
        return d1(gVar);
    }

    @Override
    public yb.l2 Y0(zb.g gVar) {
        return d1(gVar);
    }

    public abstract a0 e1(c1 c1Var);

    @Override // yb.r0
    public rb.k u() {
        return c1().u();
    }
}
