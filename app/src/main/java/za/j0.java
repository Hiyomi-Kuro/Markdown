package za;

import java.util.Iterator;
import java.util.List;
import ya.t1;
import yb.g2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j0 {
    public static final Object a(t tVar, Object obj, boolean z10) {
        m9.t.e(tVar, "<this>");
        m9.t.e(obj, "possiblyPrimitiveType");
        return z10 ? tVar.e(obj) : obj;
    }

    public static final Object b(g2 g2Var, cc.i iVar, t tVar, i0 i0Var) {
        m9.t.e(g2Var, "<this>");
        m9.t.e(iVar, "type");
        m9.t.e(tVar, "typeFactory");
        m9.t.e(i0Var, "mode");
        cc.p pVarG0 = g2Var.g0(iVar);
        if (!g2Var.K(pVarG0)) {
            return null;
        }
        z9.l lVarS0 = g2Var.s0(pVarG0);
        if (lVarS0 != null) {
            return a(tVar, tVar.d(lVarS0), g2Var.v(iVar) || t1.c(g2Var, iVar));
        }
        z9.l lVarR0 = g2Var.R0(pVarG0);
        if (lVarR0 != null) {
            return tVar.b('[' + pb.e.g(lVarR0).i());
        }
        if (g2Var.E0(pVarG0)) {
            gb.d dVarM = g2Var.m(pVarG0);
            gb.b bVarN = dVarM != null ? ba.c.f6289a.n(dVarM) : null;
            if (bVarN != null) {
                if (!i0Var.a()) {
                    List listI = ba.c.f6289a.i();
                    if (listI == null || !listI.isEmpty()) {
                        Iterator it = listI.iterator();
                        while (it.hasNext()) {
                            if (m9.t.a(((ba.c.a) it.next()).d(), bVarN)) {
                                return null;
                            }
                        }
                    }
                }
                String strH = pb.d.h(bVarN);
                m9.t.d(strH, "internalNameByClassId(...)");
                return tVar.c(strH);
            }
        }
        return null;
    }
}
