package z9;

import ca.e0;
import ca.g1;
import ca.t;
import fa.g0;
import fa.t0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.uuid.Uuid;
import yb.a2;
import yb.c1;
import yb.m2;
import yb.q1;
import yb.r0;
import yb.u0;
import yb.u1;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g0 f24486a;

    static {
        fa.p pVar = new fa.p(ac.l.f983a.i(), o.f24426s);
        ca.f fVar = ca.f.INTERFACE;
        gb.f fVarF = o.f24430w.f();
        g1 g1Var = g1.f7161a;
        xb.n nVar = xb.f.f23198e;
        g0 g0Var = new g0(pVar, fVar, false, false, fVarF, g1Var, nVar);
        g0Var.S0(e0.ABSTRACT);
        g0Var.U0(t.f7189e);
        g0Var.T0(u.e(t0.X0(g0Var, da.h.f9348e.b(), false, m2.IN_VARIANCE, gb.f.l("T"), 0, nVar)));
        g0Var.Q0();
        f24486a = g0Var;
    }

    public static final c1 a(r0 r0Var) {
        m9.t.e(r0Var, "suspendFunType");
        h.s(r0Var);
        i iVarN = dc.d.n(r0Var);
        da.h annotations = r0Var.getAnnotations();
        r0 r0VarK = h.k(r0Var);
        List listE = h.e(r0Var);
        List listM = h.m(r0Var);
        ArrayList arrayList = new ArrayList(u.w(listM, 10));
        Iterator it = listM.iterator();
        while (it.hasNext()) {
            arrayList.add(((a2) it.next()).getType());
        }
        q1 q1VarK = q1.f23977q.k();
        u1 u1VarO = f24486a.o();
        m9.t.d(u1VarO, "getTypeConstructor(...)");
        List listV0 = u.v0(arrayList, u0.k(q1VarK, u1VarO, u.e(dc.d.d(h.l(r0Var))), false, null, 16, null));
        c1 c1VarJ = dc.d.n(r0Var).J();
        m9.t.d(c1VarJ, "getNullableAnyType(...)");
        return h.b(iVarN, annotations, r0VarK, listE, listV0, null, c1VarJ, (Uuid.SIZE_BITS & Uuid.SIZE_BITS) != 0 ? false : false).a1(r0Var.U0());
    }
}
