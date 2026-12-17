package za;

import ca.b1;
import ca.f1;
import ca.s1;
import java.util.Iterator;
import java.util.List;
import qa.t0;
import yb.r0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c0 {
    private static final void a(StringBuilder sb2, r0 r0Var) {
        sb2.append(g(r0Var));
    }

    public static final String b(ca.z zVar, boolean z10, boolean z11) {
        String strF;
        m9.t.e(zVar, "<this>");
        StringBuilder sb2 = new StringBuilder();
        if (z11) {
            if (zVar instanceof ca.l) {
                strF = "<init>";
            } else {
                strF = zVar.getName().f();
                m9.t.d(strF, "asString(...)");
            }
            sb2.append(strF);
        }
        sb2.append("(");
        b1 b1VarN0 = zVar.n0();
        if (b1VarN0 != null) {
            r0 type = b1VarN0.getType();
            m9.t.d(type, "getType(...)");
            a(sb2, type);
        }
        Iterator it = zVar.l().iterator();
        while (it.hasNext()) {
            r0 type2 = ((s1) it.next()).getType();
            m9.t.d(type2, "getType(...)");
            a(sb2, type2);
        }
        sb2.append(")");
        if (z10) {
            if (j.c(zVar)) {
                sb2.append("V");
            } else {
                r0 r0VarG = zVar.g();
                m9.t.b(r0VarG);
                a(sb2, r0VarG);
            }
        }
        return sb2.toString();
    }

    public static /* synthetic */ String c(ca.z zVar, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        return b(zVar, z10, z11);
    }

    public static final String d(ca.a aVar) {
        m9.t.e(aVar, "<this>");
        f0 f0Var = f0.f24538a;
        if (kb.i.E(aVar)) {
            return null;
        }
        ca.m mVarB = aVar.b();
        ca.e eVar = mVarB instanceof ca.e ? (ca.e) mVarB : null;
        if (eVar == null || eVar.getName().m()) {
            return null;
        }
        ca.a aVarA = aVar.a();
        f1 f1Var = aVarA instanceof f1 ? (f1) aVarA : null;
        if (f1Var == null) {
            return null;
        }
        return b0.a(f0Var, eVar, c(f1Var, false, false, 3, null));
    }

    public static final boolean e(ca.a aVar) {
        ca.z zVarL;
        m9.t.e(aVar, "f");
        if (!(aVar instanceof ca.z)) {
            return false;
        }
        ca.z zVar = (ca.z) aVar;
        if (m9.t.a(zVar.getName().f(), "remove") && zVar.l().size() == 1 && !t0.n((ca.b) aVar)) {
            List listL = zVar.a().l();
            m9.t.d(listL, "getValueParameters(...)");
            r0 type = ((s1) z8.u.x0(listL)).getType();
            m9.t.d(type, "getType(...)");
            s sVarG = g(type);
            s.d dVar = sVarG instanceof s.d ? (s.d) sVarG : null;
            if ((dVar != null ? dVar.i() : null) != pb.e.INT || (zVarL = qa.i.l(zVar)) == null) {
                return false;
            }
            List listL2 = zVarL.a().l();
            m9.t.d(listL2, "getValueParameters(...)");
            r0 type2 = ((s1) z8.u.x0(listL2)).getType();
            m9.t.d(type2, "getType(...)");
            s sVarG2 = g(type2);
            ca.m mVarB = zVarL.b();
            m9.t.d(mVarB, "getContainingDeclaration(...)");
            if (m9.t.a(ob.e.p(mVarB), z9.o.a.f24445f0.i()) && (sVarG2 instanceof s.c) && m9.t.a(((s.c) sVarG2).i(), "java/lang/Object")) {
                return true;
            }
        }
        return false;
    }

    public static final String f(ca.e eVar) {
        m9.t.e(eVar, "<this>");
        gb.b bVarN = ba.c.f6289a.n(ob.e.o(eVar).i());
        if (bVarN == null) {
            return j.b(eVar, null, 2, null);
        }
        String strH = pb.d.h(bVarN);
        m9.t.d(strH, "internalNameByClassId(...)");
        return strH;
    }

    public static final s g(r0 r0Var) {
        m9.t.e(r0Var, "<this>");
        return (s) j.e(r0Var, u.f24628a, i0.f24572q, h0.f24566a, null, null, 32, null);
    }
}
