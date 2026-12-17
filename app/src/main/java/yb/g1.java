package yb;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g1 {
    public static final a a(r0 r0Var) {
        m9.t.e(r0Var, "<this>");
        l2 l2VarW0 = r0Var.W0();
        if (l2VarW0 instanceof a) {
            return (a) l2VarW0;
        }
        return null;
    }

    public static final c1 b(r0 r0Var) {
        m9.t.e(r0Var, "<this>");
        a aVarA = a(r0Var);
        if (aVarA != null) {
            return aVarA.f1();
        }
        return null;
    }

    public static final boolean c(r0 r0Var) {
        m9.t.e(r0Var, "<this>");
        return r0Var.W0() instanceof y;
    }

    private static final q0 d(q0 q0Var) {
        r0 r0Var;
        Collection collectionC = q0Var.c();
        ArrayList arrayList = new ArrayList(z8.u.w(collectionC, 10));
        Iterator it = collectionC.iterator();
        boolean z10 = false;
        while (true) {
            r0Var = null;
            if (!it.hasNext()) {
                break;
            }
            r0 r0VarF = (r0) it.next();
            if (i2.l(r0VarF)) {
                r0VarF = f(r0VarF.W0(), false, 1, null);
                z10 = true;
            }
            arrayList.add(r0VarF);
        }
        if (!z10) {
            return null;
        }
        r0 r0VarN = q0Var.n();
        if (r0VarN != null) {
            if (i2.l(r0VarN)) {
                r0VarN = f(r0VarN.W0(), false, 1, null);
            }
            r0Var = r0VarN;
        }
        return new q0(arrayList).t(r0Var);
    }

    public static final l2 e(l2 l2Var, boolean z10) {
        m9.t.e(l2Var, "<this>");
        y yVarC = y.a.c(y.f24033s, l2Var, z10, false, 4, null);
        if (yVarC != null) {
            return yVarC;
        }
        c1 c1VarG = g(l2Var);
        return c1VarG != null ? c1VarG : l2Var.X0(false);
    }

    public static /* synthetic */ l2 f(l2 l2Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return e(l2Var, z10);
    }

    private static final c1 g(r0 r0Var) {
        q0 q0VarD;
        u1 u1VarT0 = r0Var.T0();
        q0 q0Var = u1VarT0 instanceof q0 ? (q0) u1VarT0 : null;
        if (q0Var == null || (q0VarD = d(q0Var)) == null) {
            return null;
        }
        return q0VarD.l();
    }

    public static final c1 h(c1 c1Var, boolean z10) {
        m9.t.e(c1Var, "<this>");
        y yVarC = y.a.c(y.f24033s, c1Var, z10, false, 4, null);
        if (yVarC != null) {
            return yVarC;
        }
        c1 c1VarG = g(c1Var);
        return c1VarG == null ? c1Var.a1(false) : c1VarG;
    }

    public static /* synthetic */ c1 i(c1 c1Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return h(c1Var, z10);
    }

    public static final c1 j(c1 c1Var, c1 c1Var2) {
        m9.t.e(c1Var, "<this>");
        m9.t.e(c1Var2, "abbreviatedType");
        return v0.a(c1Var) ? c1Var : new a(c1Var, c1Var2);
    }

    public static final zb.i k(zb.i iVar) {
        m9.t.e(iVar, "<this>");
        return new zb.i(iVar.c1(), iVar.T0(), iVar.e1(), iVar.S0(), iVar.U0(), true);
    }
}
