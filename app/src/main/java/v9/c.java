package v9;

import java.util.Iterator;
import java.util.List;
import m9.p0;
import m9.t;
import t9.o;
import t9.p;
import w9.f0;
import w9.i3;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static final t9.c a(t9.d dVar) {
        Object obj;
        t9.c cVarB;
        t.e(dVar, "<this>");
        if (dVar instanceof t9.c) {
            return (t9.c) dVar;
        }
        if (!(dVar instanceof p)) {
            throw new i3("Cannot calculate JVM erasure for type: " + dVar);
        }
        List upperBounds = ((p) dVar).getUpperBounds();
        Iterator it = upperBounds.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            t9.d dVarF = ((o) next).f();
            f0 f0Var = dVarF instanceof f0 ? (f0) dVarF : null;
            if (f0Var != null && f0Var.R() != la.b.INTERFACE && f0Var.R() != la.b.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        o oVar = (o) obj;
        if (oVar == null) {
            oVar = (o) u.d0(upperBounds);
        }
        return (oVar == null || (cVarB = b(oVar)) == null) ? p0.b(Object.class) : cVarB;
    }

    public static final t9.c b(o oVar) {
        t9.c cVarA;
        t.e(oVar, "<this>");
        t9.d dVarF = oVar.f();
        if (dVarF != null && (cVarA = a(dVarF)) != null) {
            return cVarA;
        }
        throw new i3("Cannot calculate JVM erasure for type: " + oVar);
    }
}
