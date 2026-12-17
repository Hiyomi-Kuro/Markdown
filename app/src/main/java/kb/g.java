package kb;

import ca.d0;
import ca.g1;
import ca.l1;
import ca.n0;
import java.util.Collection;
import yb.u1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f13394a = new g();

    private g() {
    }

    public static /* synthetic */ boolean f(g gVar, ca.a aVar, ca.a aVar2, boolean z10, boolean z11, boolean z12, zb.g gVar2, int i10, Object obj) {
        return gVar.e(aVar, aVar2, z10, (i10 & 8) != 0 ? true : z11, (i10 & 16) != 0 ? false : z12, gVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(ca.m mVar, ca.m mVar2) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(boolean z10, ca.a aVar, ca.a aVar2, u1 u1Var, u1 u1Var2) {
        m9.t.e(u1Var, "c1");
        m9.t.e(u1Var2, "c2");
        if (m9.t.a(u1Var, u1Var2)) {
            return true;
        }
        ca.h hVarD = u1Var.d();
        ca.h hVarD2 = u1Var2.d();
        if ((hVarD instanceof l1) && (hVarD2 instanceof l1)) {
            return f13394a.n((l1) hVarD, (l1) hVarD2, z10, new f(aVar, aVar2));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(ca.a aVar, ca.a aVar2, ca.m mVar, ca.m mVar2) {
        return m9.t.a(mVar, aVar) && m9.t.a(mVar2, aVar2);
    }

    private final boolean j(ca.e eVar, ca.e eVar2) {
        return m9.t.a(eVar.o(), eVar2.o());
    }

    public static /* synthetic */ boolean l(g gVar, ca.m mVar, ca.m mVar2, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z11 = true;
        }
        return gVar.k(mVar, mVar2, z10, z11);
    }

    public static /* synthetic */ boolean o(g gVar, l1 l1Var, l1 l1Var2, boolean z10, l9.p pVar, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            pVar = c.f13387p;
        }
        return gVar.n(l1Var, l1Var2, z10, pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(ca.m mVar, ca.m mVar2) {
        return false;
    }

    private final boolean q(ca.m mVar, ca.m mVar2, l9.p pVar, boolean z10) {
        ca.m mVarB = mVar.b();
        ca.m mVarB2 = mVar2.b();
        return ((mVarB instanceof ca.b) || (mVarB2 instanceof ca.b)) ? ((Boolean) pVar.u(mVarB, mVarB2)).booleanValue() : l(this, mVarB, mVarB2, z10, false, 8, null);
    }

    private final g1 r(ca.a aVar) {
        while (aVar instanceof ca.b) {
            ca.b bVar = (ca.b) aVar;
            if (bVar.k() != ca.b.a.FAKE_OVERRIDE) {
                break;
            }
            Collection collectionF = bVar.f();
            m9.t.d(collectionF, "getOverriddenDescriptors(...)");
            aVar = (ca.b) z8.u.y0(collectionF);
            if (aVar == null) {
                return null;
            }
        }
        return aVar.n();
    }

    public final boolean e(ca.a aVar, ca.a aVar2, boolean z10, boolean z11, boolean z12, zb.g gVar) {
        m9.t.e(aVar, "a");
        m9.t.e(aVar2, "b");
        m9.t.e(gVar, "kotlinTypeRefiner");
        if (m9.t.a(aVar, aVar2)) {
            return true;
        }
        if (!m9.t.a(aVar.getName(), aVar2.getName())) {
            return false;
        }
        if (z11 && (aVar instanceof d0) && (aVar2 instanceof d0) && ((d0) aVar).O() != ((d0) aVar2).O()) {
            return false;
        }
        if ((m9.t.a(aVar.b(), aVar2.b()) && (!z10 || !m9.t.a(r(aVar), r(aVar2)))) || i.E(aVar) || i.E(aVar2) || !q(aVar, aVar2, d.f13388p, z10)) {
            return false;
        }
        o oVarI = o.i(gVar, new e(z10, aVar, aVar2));
        m9.t.d(oVarI, "create(...)");
        o.i.a aVarC = oVarI.E(aVar, aVar2, null, !z12).c();
        o.i.a aVar3 = o.i.a.OVERRIDABLE;
        return aVarC == aVar3 && oVarI.E(aVar2, aVar, null, z12 ^ true).c() == aVar3;
    }

    public final boolean k(ca.m mVar, ca.m mVar2, boolean z10, boolean z11) {
        if ((mVar instanceof ca.e) && (mVar2 instanceof ca.e)) {
            return j((ca.e) mVar, (ca.e) mVar2);
        }
        if ((mVar instanceof l1) && (mVar2 instanceof l1)) {
            return o(this, (l1) mVar, (l1) mVar2, z10, null, 8, null);
        }
        if ((mVar instanceof ca.a) && (mVar2 instanceof ca.a)) {
            return f(this, (ca.a) mVar, (ca.a) mVar2, z10, z11, false, zb.g.a.f24641a, 16, null);
        }
        return ((mVar instanceof n0) && (mVar2 instanceof n0)) ? m9.t.a(((n0) mVar).e(), ((n0) mVar2).e()) : m9.t.a(mVar, mVar2);
    }

    public final boolean m(l1 l1Var, l1 l1Var2, boolean z10) {
        m9.t.e(l1Var, "a");
        m9.t.e(l1Var2, "b");
        return o(this, l1Var, l1Var2, z10, null, 8, null);
    }

    public final boolean n(l1 l1Var, l1 l1Var2, boolean z10, l9.p pVar) {
        m9.t.e(l1Var, "a");
        m9.t.e(l1Var2, "b");
        m9.t.e(pVar, "equivalentCallables");
        if (m9.t.a(l1Var, l1Var2)) {
            return true;
        }
        return !m9.t.a(l1Var.b(), l1Var2.b()) && q(l1Var, l1Var2, pVar, z10) && l1Var.getIndex() == l1Var2.getIndex();
    }
}
