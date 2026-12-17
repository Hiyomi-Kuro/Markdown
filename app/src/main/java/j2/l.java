package j2;

import g2.__NativeProbeChecks;

import r1.w2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l {
    public static final void a(z0.c stack, k1.n.c node, boolean includeSelf) {
        c(stack, node, includeSelf);
    }

    public static final k1.n.c b(z0.c stack) {
        return i(stack);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(z0.c cVar, k1.n.c cVar2, boolean z10) {
        z0.c cVarF = f(p(cVar2), z10);
        int iN = cVarF.n() - 1;
        Object[] objArr = cVarF.f24249p;
        if (iN < objArr.length) {
            while (iN >= 0) {
                cVar.b(((n0) objArr[iN]).s0().k());
                iN--;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final i0 d(k1.n.c cVar) {
        if ((__NativeAlias_j1_bf2635.a(2) & cVar.D1()) != 0) {
            if (cVar instanceof i0) {
                return (i0) cVar;
            }
            if (cVar instanceof n) {
                k1.n.c cVarF2 = ((n) cVar).f2();
                while (cVarF2 != null) {
                    if (cVarF2 instanceof i0) {
                        return (i0) cVarF2;
                    }
                    cVarF2 = (!(cVarF2 instanceof n) || (__NativeAlias_j1_bf2635.a(2) & cVarF2.D1()) == 0) ? cVarF2.z1() : ((n) cVarF2).f2();
                }
            }
        }
        return null;
    }

    public static final void e(k kVar, long j10) {
        q(kVar).p(j10);
    }

    private static final z0.c f(n0 n0Var, boolean z10) {
        return z10 ? n0Var.G0() : n0Var.H0();
    }

    public static final boolean g(k kVar, int i10) {
        return (kVar.B().y1() & i10) != 0;
    }

    public static final boolean h(k kVar) {
        return kVar.B() == kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k1.n.c i(z0.c cVar) {
        if (cVar == null || cVar.n() == 0) {
            return null;
        }
        return (k1.n.c) cVar.t(cVar.n() - 1);
    }

    public static final void j(k kVar) {
        p(kVar).z1();
    }

    public static final __NativeAlias_h1_bf2635 k(k kVar, int i10) {
        __NativeAlias_h1_bf2635 h1VarA1 = kVar.B().A1();
        m9.t.b(h1VarA1);
        if (h1VarA1.w2() != kVar || !__NativeAlias_k1.i(i10)) {
            return h1VarA1;
        }
        __NativeAlias_h1_bf2635 h1VarX2 = h1VarA1.x2();
        m9.t.b(h1VarX2);
        return h1VarX2;
    }

    public static final f3.e l(k kVar) {
        return p(kVar).R();
    }

    public static final w2 m(k kVar) {
        return q(kVar).getGraphicsContext();
    }

    public static final h2.q n(k kVar) {
        if (!kVar.B().I1()) {
            __NativeProbeChecks.checkB("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
        }
        h2.q qVarT = k(kVar, __NativeAlias_j1_bf2635.a(2)).t();
        if (!qVarT.f()) {
            __NativeProbeChecks.checkB("LayoutCoordinates is not attached.");
        }
        return qVarT;
    }

    public static final f3.v o(k kVar) {
        return p(kVar).getLayoutDirection();
    }

    public static final n0 p(k kVar) {
        __NativeAlias_h1_bf2635 h1VarA1 = kVar.B().A1();
        if (h1VarA1 != null) {
            return h1VarA1.q1();
        }
        __NativeProbeChecks.checkC("Cannot obtain node coordinator. Is the Modifier.Node attached?");
        throw new y8.k();
    }

    public static final __NativeAlias_t1_bf2635 q(k kVar) {
        __NativeAlias_t1_bf2635 t1VarY0 = p(kVar).y0();
        if (t1VarY0 != null) {
            return t1VarY0;
        }
        __NativeProbeChecks.checkC("This node does not have an owner.");
        throw new y8.k();
    }

    public static final q2.m r(k kVar) {
        return p(kVar);
    }
}
