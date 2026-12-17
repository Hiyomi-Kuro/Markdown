package z9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import m9.t;
import mb.x;
import y8.c0;
import yb.a2;
import yb.c1;
import yb.r0;
import yb.r1;
import yb.u0;
import z8.p0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h {
    public static final int a(r0 r0Var) {
        t.e(r0Var, "<this>");
        da.c cVarB = r0Var.getAnnotations().b(o.a.D);
        if (cVarB == null) {
            return 0;
        }
        mb.g gVar = (mb.g) p0.j(cVarB.a(), o.f24424q);
        t.c(gVar, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.constants.IntValue");
        return ((Number) ((mb.n) gVar).b()).intValue();
    }

    public static final c1 b(i iVar, da.h hVar, r0 r0Var, List list, List list2, List list3, r0 r0Var2, boolean z10) {
        t.e(iVar, "builtIns");
        t.e(hVar, "annotations");
        t.e(list, "contextReceiverTypes");
        t.e(list2, "parameterTypes");
        t.e(r0Var2, "returnType");
        List listG = g(r0Var, list, list2, list3, r0Var2, iVar);
        ca.e eVarF = f(iVar, list2.size() + list.size() + (r0Var == null ? 0 : 1), z10);
        if (r0Var != null) {
            hVar = v(hVar, iVar);
        }
        if (!list.isEmpty()) {
            hVar = u(hVar, iVar, list.size());
        }
        return u0.h(r1.b(hVar), eVarF, listG);
    }

    public static final gb.f d(r0 r0Var) {
        String str;
        t.e(r0Var, "<this>");
        da.c cVarB = r0Var.getAnnotations().b(o.a.E);
        if (cVarB == null) {
            return null;
        }
        Object objY0 = u.y0(cVarB.a().values());
        x xVar = objY0 instanceof x ? (x) objY0 : null;
        if (xVar != null && (str = (String) xVar.b()) != null) {
            if (!gb.f.n(str)) {
                str = null;
            }
            if (str != null) {
                return gb.f.l(str);
            }
        }
        return null;
    }

    public static final List e(r0 r0Var) {
        t.e(r0Var, "<this>");
        p(r0Var);
        int iA = a(r0Var);
        if (iA == 0) {
            return u.l();
        }
        List listSubList = r0Var.R0().subList(0, iA);
        ArrayList arrayList = new ArrayList(u.w(listSubList, 10));
        Iterator it = listSubList.iterator();
        while (it.hasNext()) {
            arrayList.add(((a2) it.next()).getType());
        }
        return arrayList;
    }

    public static final ca.e f(i iVar, int i10, boolean z10) {
        t.e(iVar, "builtIns");
        ca.e eVarY = z10 ? iVar.Y(i10) : iVar.D(i10);
        t.b(eVarY);
        return eVarY;
    }

    public static final List g(r0 r0Var, List list, List list2, List list3, r0 r0Var2, i iVar) {
        gb.f fVar;
        i iVar2;
        t.e(list, "contextReceiverTypes");
        t.e(list2, "parameterTypes");
        t.e(r0Var2, "returnType");
        t.e(iVar, "builtIns");
        int i10 = 0;
        ArrayList arrayList = new ArrayList(list2.size() + list.size() + (r0Var != null ? 1 : 0) + 1);
        ArrayList arrayList2 = new ArrayList(u.w(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(dc.d.d((r0) it.next()));
        }
        arrayList.addAll(arrayList2);
        ic.a.a(arrayList, r0Var != null ? dc.d.d(r0Var) : null);
        for (Object obj : list2) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                u.v();
            }
            r0 r0VarC = (r0) obj;
            if (list3 == null || (fVar = (gb.f) list3.get(i10)) == null || fVar.m()) {
                fVar = null;
            }
            if (fVar != null) {
                gb.c cVar = o.a.E;
                gb.f fVar2 = o.f24420m;
                String strF = fVar.f();
                t.d(strF, "asString(...)");
                Map mapF = p0.f(c0.a(fVar2, new x(strF)));
                iVar2 = iVar;
                r0VarC = dc.d.C(r0VarC, da.h.f9348e.a(u.t0(r0VarC.getAnnotations(), new da.l(iVar2, cVar, mapF, false, 8, null))));
            } else {
                iVar2 = iVar;
            }
            arrayList.add(dc.d.d(r0VarC));
            i10 = i11;
            iVar = iVar2;
        }
        arrayList.add(dc.d.d(r0Var2));
        return arrayList;
    }

    public static final aa.f h(ca.m mVar) {
        t.e(mVar, "<this>");
        if ((mVar instanceof ca.e) && i.C0(mVar)) {
            return i(ob.e.p(mVar));
        }
        return null;
    }

    private static final aa.f i(gb.d dVar) {
        if (!dVar.f() || dVar.e()) {
            return null;
        }
        aa.g gVarA = aa.g.f858c.a();
        gb.c cVarD = dVar.m().d();
        String strF = dVar.j().f();
        t.d(strF, "asString(...)");
        return gVarA.b(cVarD, strF);
    }

    public static final aa.f j(r0 r0Var) {
        t.e(r0Var, "<this>");
        ca.h hVarD = r0Var.T0().d();
        if (hVarD != null) {
            return h(hVarD);
        }
        return null;
    }

    public static final r0 k(r0 r0Var) {
        t.e(r0Var, "<this>");
        p(r0Var);
        if (!t(r0Var)) {
            return null;
        }
        return ((a2) r0Var.R0().get(a(r0Var))).getType();
    }

    public static final r0 l(r0 r0Var) {
        t.e(r0Var, "<this>");
        p(r0Var);
        r0 type = ((a2) u.m0(r0Var.R0())).getType();
        t.d(type, "getType(...)");
        return type;
    }

    public static final List m(r0 r0Var) {
        t.e(r0Var, "<this>");
        p(r0Var);
        List listR0 = r0Var.R0();
        return listR0.subList(a(r0Var) + (n(r0Var) ? 1 : 0), listR0.size() - 1);
    }

    public static final boolean n(r0 r0Var) {
        t.e(r0Var, "<this>");
        return p(r0Var) && t(r0Var);
    }

    public static final boolean o(ca.m mVar) {
        t.e(mVar, "<this>");
        aa.f fVarH = h(mVar);
        return t.a(fVarH, aa.f.a.f854f) || t.a(fVarH, aa.f.d.f857f);
    }

    public static final boolean p(r0 r0Var) {
        t.e(r0Var, "<this>");
        ca.h hVarD = r0Var.T0().d();
        return hVarD != null && o(hVarD);
    }

    public static final boolean q(r0 r0Var) {
        t.e(r0Var, "<this>");
        return t.a(j(r0Var), aa.f.a.f854f);
    }

    public static final boolean r(gb.d dVar) {
        t.e(dVar, "fqName");
        return dVar.l(o.A) && t.a(i(dVar), aa.f.a.f854f);
    }

    public static final boolean s(r0 r0Var) {
        t.e(r0Var, "<this>");
        return t.a(j(r0Var), aa.f.d.f857f);
    }

    private static final boolean t(r0 r0Var) {
        return r0Var.getAnnotations().b(o.a.C) != null;
    }

    public static final da.h u(da.h hVar, i iVar, int i10) {
        t.e(hVar, "<this>");
        t.e(iVar, "builtIns");
        gb.c cVar = o.a.D;
        return hVar.i(cVar) ? hVar : da.h.f9348e.a(u.t0(hVar, new da.l(iVar, cVar, p0.f(c0.a(o.f24424q, new mb.n(i10))), false, 8, null)));
    }

    public static final da.h v(da.h hVar, i iVar) {
        t.e(hVar, "<this>");
        t.e(iVar, "builtIns");
        gb.c cVar = o.a.C;
        return hVar.i(cVar) ? hVar : da.h.f9348e.a(u.t0(hVar, new da.l(iVar, cVar, p0.i(), false, 8, null)));
    }
}
