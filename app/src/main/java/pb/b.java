package pb;

import c.j0;
import ca.h;
import ca.l1;
import ca.m;
import ca.s1;
import java.util.Iterator;
import java.util.List;
import kb.i;
import kb.k;
import m9.t;
import yb.r0;
import z9.o;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    private static final boolean a(ca.e eVar) {
        return t.a(ob.e.o(eVar), o.f24431x);
    }

    private static final boolean b(r0 r0Var, boolean z10) {
        h hVarD = r0Var.T0().d();
        l1 l1Var = hVarD instanceof l1 ? (l1) hVarD : null;
        if (l1Var == null) {
            return false;
        }
        return (z10 || !k.d(l1Var)) && e(dc.d.o(l1Var));
    }

    public static final boolean c(m mVar) {
        t.e(mVar, "<this>");
        return k.g(mVar) && !a((ca.e) mVar);
    }

    public static final boolean d(r0 r0Var) {
        t.e(r0Var, "<this>");
        h hVarD = r0Var.T0().d();
        return hVarD != null && ((k.b(hVarD) && c(hVarD)) || k.i(r0Var));
    }

    private static final boolean e(r0 r0Var) {
        return d(r0Var) || b(r0Var, true);
    }

    public static final boolean f(ca.b bVar) {
        t.e(bVar, "descriptor");
        ca.d dVar = bVar instanceof ca.d ? (ca.d) bVar : null;
        if (dVar == null || ca.t.g(dVar.h())) {
            return false;
        }
        ca.e eVarH = dVar.H();
        t.d(eVarH, "getConstructedClass(...)");
        if (k.g(eVarH) || i.G(dVar.H())) {
            return false;
        }
        List listL = dVar.l();
        t.d(listL, "getValueParameters(...)");
        if (j0.a(listL) && listL.isEmpty()) {
            return false;
        }
        Iterator it = listL.iterator();
        while (it.hasNext()) {
            r0 type = ((s1) it.next()).getType();
            t.d(type, "getType(...)");
            if (e(type)) {
                return true;
            }
        }
        return false;
    }
}
