package ca;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p1 {
    public static final w0 d(yb.r0 r0Var) {
        m9.t.e(r0Var, "<this>");
        h hVarD = r0Var.T0().d();
        return e(r0Var, hVarD instanceof i ? (i) hVarD : null, 0);
    }

    private static final w0 e(yb.r0 r0Var, i iVar, int i10) {
        if (iVar == null || ac.l.m(iVar)) {
            return null;
        }
        int size = iVar.z().size() + i10;
        if (iVar.P()) {
            List listSubList = r0Var.R0().subList(i10, size);
            m mVarB = iVar.b();
            return new w0(iVar, listSubList, e(r0Var, mVarB instanceof i ? (i) mVarB : null, size));
        }
        if (size != r0Var.R0().size()) {
            kb.i.E(iVar);
        }
        return new w0(iVar, r0Var.R0().subList(i10, r0Var.R0().size()), null);
    }

    private static final c f(l1 l1Var, m mVar, int i10) {
        return new c(l1Var, mVar, i10);
    }

    public static final List g(i iVar) {
        List listL;
        Object next;
        yb.u1 u1VarO;
        m9.t.e(iVar, "<this>");
        List listZ = iVar.z();
        m9.t.d(listZ, "getDeclaredTypeParameters(...)");
        if (!iVar.P() && !(iVar.b() instanceof a)) {
            return listZ;
        }
        List listO = kc.k.O(kc.k.C(kc.k.x(kc.k.M(ob.e.u(iVar), m1.f7178p), n1.f7179p), o1.f7180p));
        Iterator it = ob.e.u(iVar).iterator();
        do {
            listL = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(next instanceof e));
        e eVar = (e) next;
        if (eVar != null && (u1VarO = eVar.o()) != null) {
            listL = u1VarO.a();
        }
        if (listL == null) {
            listL = z8.u.l();
        }
        if (listO.isEmpty() && listL.isEmpty()) {
            List listZ2 = iVar.z();
            m9.t.d(listZ2, "getDeclaredTypeParameters(...)");
            return listZ2;
        }
        List<l1> listU0 = z8.u.u0(listO, listL);
        ArrayList arrayList = new ArrayList(z8.u.w(listU0, 10));
        for (l1 l1Var : listU0) {
            m9.t.b(l1Var);
            arrayList.add(f(l1Var, iVar, listZ.size()));
        }
        return z8.u.u0(listZ, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(m mVar) {
        m9.t.e(mVar, "it");
        return mVar instanceof a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(m mVar) {
        m9.t.e(mVar, "it");
        return !(mVar instanceof l);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kc.h j(m mVar) {
        m9.t.e(mVar, "it");
        List typeParameters = ((a) mVar).getTypeParameters();
        m9.t.d(typeParameters, "getTypeParameters(...)");
        return z8.u.U(typeParameters);
    }
}
