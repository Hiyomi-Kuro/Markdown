package qa;

import ca.f1;
import ca.x0;
import ca.y0;
import yb.c1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t0 {
    public static final boolean d(ca.b bVar) {
        m9.t.e(bVar, "<this>");
        return g(bVar) != null;
    }

    public static final String e(ca.b bVar) {
        ca.b bVarW;
        gb.f fVarJ;
        m9.t.e(bVar, "callableMemberDescriptor");
        ca.b bVarF = f(bVar);
        if (bVarF != null && (bVarW = ob.e.w(bVarF)) != null) {
            if (bVarW instanceof y0) {
                return m.f16971a.b(bVarW);
            }
            if ((bVarW instanceof f1) && (fVarJ = f.f16897o.j((f1) bVarW)) != null) {
                return fVarJ.f();
            }
        }
        return null;
    }

    private static final ca.b f(ca.b bVar) {
        if (z9.i.h0(bVar)) {
            return g(bVar);
        }
        return null;
    }

    public static final ca.b g(ca.b bVar) {
        m9.t.e(bVar, "<this>");
        if (!u0.f16995a.g().contains(bVar.getName()) && !j.f16913a.d().contains(ob.e.w(bVar).getName())) {
            return null;
        }
        if ((bVar instanceof y0) || (bVar instanceof x0)) {
            return ob.e.i(bVar, false, q0.f16986p, 1, null);
        }
        if (bVar instanceof f1) {
            return ob.e.i(bVar, false, r0.f16990p, 1, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(ca.b bVar) {
        m9.t.e(bVar, "it");
        return m.f16971a.d(ob.e.w(bVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(ca.b bVar) {
        m9.t.e(bVar, "it");
        return f.f16897o.k((f1) bVar);
    }

    public static final ca.b j(ca.b bVar) {
        m9.t.e(bVar, "<this>");
        ca.b bVarG = g(bVar);
        if (bVarG != null) {
            return bVarG;
        }
        i iVar = i.f16907o;
        gb.f name = bVar.getName();
        m9.t.d(name, "getName(...)");
        if (iVar.n(name)) {
            return ob.e.i(bVar, false, s0.f16991p, 1, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(ca.b bVar) {
        m9.t.e(bVar, "it");
        return z9.i.h0(bVar) && i.o(bVar) != null;
    }

    public static final boolean l(ca.e eVar, ca.a aVar) {
        m9.t.e(eVar, "<this>");
        m9.t.e(aVar, "specialCallableDescriptor");
        ca.m mVarB = aVar.b();
        m9.t.c(mVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        c1 c1VarW = ((ca.e) mVarB).w();
        m9.t.d(c1VarW, "getDefaultType(...)");
        for (ca.e eVarS = kb.i.s(eVar); eVarS != null; eVarS = kb.i.s(eVarS)) {
            if (!(eVarS instanceof sa.c) && zb.w.b(eVarS.w(), c1VarW) != null) {
                return !z9.i.h0(eVarS);
            }
        }
        return false;
    }

    public static final boolean m(ca.b bVar) {
        m9.t.e(bVar, "<this>");
        return ob.e.w(bVar).b() instanceof sa.c;
    }

    public static final boolean n(ca.b bVar) {
        m9.t.e(bVar, "<this>");
        return m(bVar) || z9.i.h0(bVar);
    }
}
