package zb;

import c.j0;
import ca.l1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import yb.a2;
import yb.c1;
import yb.f2;
import yb.l2;
import yb.m2;
import yb.r0;
import yb.u0;
import yb.v1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o {
    private static final List a(l2 l2Var, cc.b bVar) {
        if (l2Var.R0().size() != l2Var.T0().a().size()) {
            return null;
        }
        List listR0 = l2Var.R0();
        if (!j0.a(listR0) || !listR0.isEmpty()) {
            Iterator it = listR0.iterator();
            while (it.hasNext()) {
                if (((a2) it.next()).a() != m2.INVARIANT) {
                    List listA = l2Var.T0().a();
                    m9.t.d(listA, "getParameters(...)");
                    List<y8.v> listR1 = z8.u.R0(listR0, listA);
                    ArrayList arrayList = new ArrayList(z8.u.w(listR1, 10));
                    for (y8.v vVar : listR1) {
                        a2 a2VarD = (a2) vVar.a();
                        l1 l1Var = (l1) vVar.b();
                        if (a2VarD.a() != m2.INVARIANT) {
                            l2 l2VarW0 = (a2VarD.c() || a2VarD.a() != m2.IN_VARIANCE) ? null : a2VarD.getType().W0();
                            m9.t.b(l1Var);
                            a2VarD = dc.d.d(new i(bVar, l2VarW0, a2VarD, l1Var));
                        }
                        arrayList.add(a2VarD);
                    }
                    f2 f2VarC = v1.f24021c.b(l2Var.T0(), arrayList).c();
                    int size = listR0.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        a2 a2Var = (a2) listR0.get(i10);
                        a2 a2Var2 = (a2) arrayList.get(i10);
                        if (a2Var.a() != m2.INVARIANT) {
                            List upperBounds = ((l1) l2Var.T0().a().get(i10)).getUpperBounds();
                            m9.t.d(upperBounds, "getUpperBounds(...)");
                            ArrayList arrayList2 = new ArrayList();
                            Iterator it2 = upperBounds.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(f.a.f24640a.a(f2VarC.o((r0) it2.next(), m2.INVARIANT).W0()));
                            }
                            if (!a2Var.c() && a2Var.a() == m2.OUT_VARIANCE) {
                                arrayList2.add(f.a.f24640a.a(a2Var.getType().W0()));
                            }
                            r0 type = a2Var2.getType();
                            m9.t.c(type, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedType");
                            ((i) type).T0().p(arrayList2);
                        }
                    }
                    return arrayList;
                }
            }
        }
        return null;
    }

    public static final c1 b(c1 c1Var, cc.b bVar) {
        m9.t.e(c1Var, "type");
        m9.t.e(bVar, "status");
        List listA = a(c1Var, bVar);
        if (listA != null) {
            return c(c1Var, listA);
        }
        return null;
    }

    private static final c1 c(l2 l2Var, List list) {
        return u0.k(l2Var.S0(), l2Var.T0(), list, l2Var.U0(), null, 16, null);
    }
}
