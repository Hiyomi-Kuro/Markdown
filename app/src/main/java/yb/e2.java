package yb;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e2 {
    public static final c1 a(r0 r0Var) {
        m9.t.e(r0Var, "<this>");
        l2 l2VarW0 = r0Var.W0();
        c1 c1Var = l2VarW0 instanceof c1 ? (c1) l2VarW0 : null;
        if (c1Var != null) {
            return c1Var;
        }
        throw new IllegalStateException(("This is should be simple type: " + r0Var).toString());
    }

    public static final r0 b(r0 r0Var, List list, da.h hVar) {
        m9.t.e(r0Var, "<this>");
        m9.t.e(list, "newArguments");
        m9.t.e(hVar, "newAnnotations");
        return e(r0Var, list, hVar, null, 4, null);
    }

    public static final r0 c(r0 r0Var, List list, da.h hVar, List list2) {
        m9.t.e(r0Var, "<this>");
        m9.t.e(list, "newArguments");
        m9.t.e(hVar, "newAnnotations");
        m9.t.e(list2, "newArgumentsForUpperBound");
        if ((list.isEmpty() || list == r0Var.R0()) && hVar == r0Var.getAnnotations()) {
            return r0Var;
        }
        q1 q1VarS0 = r0Var.S0();
        if ((hVar instanceof da.p) && ((da.p) hVar).isEmpty()) {
            hVar = da.h.f9348e.b();
        }
        q1 q1VarA = r1.a(q1VarS0, hVar);
        l2 l2VarW0 = r0Var.W0();
        if (l2VarW0 instanceof i0) {
            i0 i0Var = (i0) l2VarW0;
            return u0.e(d(i0Var.b1(), list, q1VarA), d(i0Var.c1(), list2, q1VarA));
        }
        if (l2VarW0 instanceof c1) {
            return d((c1) l2VarW0, list, q1VarA);
        }
        throw new y8.t();
    }

    public static final c1 d(c1 c1Var, List list, q1 q1Var) {
        m9.t.e(c1Var, "<this>");
        m9.t.e(list, "newArguments");
        m9.t.e(q1Var, "newAttributes");
        if (list.isEmpty() && q1Var == c1Var.S0()) {
            return c1Var;
        }
        if (list.isEmpty()) {
            return c1Var.b1(q1Var);
        }
        return c1Var instanceof ac.i ? ((ac.i) c1Var).f1(list) : u0.k(q1Var, c1Var.T0(), list, c1Var.U0(), null, 16, null);
    }

    public static /* synthetic */ r0 e(r0 r0Var, List list, da.h hVar, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = r0Var.R0();
        }
        if ((i10 & 2) != 0) {
            hVar = r0Var.getAnnotations();
        }
        if ((i10 & 4) != 0) {
            list2 = list;
        }
        return c(r0Var, list, hVar, list2);
    }

    public static /* synthetic */ c1 f(c1 c1Var, List list, q1 q1Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = c1Var.R0();
        }
        if ((i10 & 2) != 0) {
            q1Var = c1Var.S0();
        }
        return d(c1Var, list, q1Var);
    }
}
