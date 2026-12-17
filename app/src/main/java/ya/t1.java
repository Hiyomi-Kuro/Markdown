package ya;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import yb.g2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t1 {
    public static final i a(i iVar, Collection collection, boolean z10, boolean z11, boolean z12) {
        l lVarF;
        m9.t.e(iVar, "<this>");
        m9.t.e(collection, "superQualifiers");
        Collection collection2 = collection;
        ArrayList arrayList = new ArrayList();
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            l lVarB = b((i) it.next());
            if (lVarB != null) {
                arrayList.add(lVarB);
            }
        }
        l lVarF2 = f(z8.u.N0(arrayList), b(iVar), z10);
        if (lVarF2 == null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = collection2.iterator();
            while (it2.hasNext()) {
                l lVarF3 = ((i) it2.next()).f();
                if (lVarF3 != null) {
                    arrayList2.add(lVarF3);
                }
            }
            lVarF = f(z8.u.N0(arrayList2), iVar.f(), z10);
        } else {
            lVarF = lVarF2;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = collection2.iterator();
        while (it3.hasNext()) {
            j jVarE = ((i) it3.next()).e();
            if (jVarE != null) {
                arrayList3.add(jVarE);
            }
        }
        j jVar = (j) e(z8.u.N0(arrayList3), j.MUTABLE, j.READ_ONLY, iVar.e(), z10);
        if (lVarF == null || z12 || (z11 && lVarF == l.NULLABLE)) {
            lVarF = null;
        }
        boolean z13 = false;
        boolean z14 = lVarF != null && lVarF2 == null;
        if (lVarF == l.NOT_NULL) {
            if (d(iVar, z14)) {
                z13 = true;
            } else if (!collection2.isEmpty()) {
                Iterator it4 = collection2.iterator();
                while (it4.hasNext()) {
                    if (d((i) it4.next(), z14)) {
                        z13 = true;
                        break;
                    }
                }
            }
        }
        return new i(lVarF, jVar, z13, z14);
    }

    private static final l b(i iVar) {
        if (iVar.g()) {
            return null;
        }
        return iVar.f();
    }

    public static final boolean c(g2 g2Var, cc.i iVar) {
        m9.t.e(g2Var, "<this>");
        m9.t.e(iVar, "type");
        gb.c cVar = qa.j0.f16940v;
        m9.t.d(cVar, "ENHANCED_NULLABILITY_ANNOTATION");
        return g2Var.Q0(iVar, cVar);
    }

    private static final boolean d(i iVar, boolean z10) {
        return iVar.g() == z10 && iVar.d();
    }

    private static final Object e(Set set, Object obj, Object obj2, Object obj3, boolean z10) {
        Set setN0;
        Object obj4;
        if (!z10) {
            if (obj3 != null && (setN0 = z8.u.N0(z8.x0.k(set, obj3))) != null) {
                set = setN0;
            }
            return z8.u.y0(set);
        }
        if (set.contains(obj)) {
            obj4 = obj;
        } else {
            obj4 = set.contains(obj2) ? obj2 : null;
        }
        if (m9.t.a(obj4, obj) && m9.t.a(obj3, obj2)) {
            return null;
        }
        return obj3 == null ? obj4 : obj3;
    }

    private static final l f(Set set, l lVar, boolean z10) {
        l lVar2 = l.FORCE_FLEXIBILITY;
        return lVar == lVar2 ? lVar2 : (l) e(set, l.NOT_NULL, l.NULLABLE, lVar, z10);
    }
}
