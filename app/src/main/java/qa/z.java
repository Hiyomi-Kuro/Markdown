package qa;

import ca.s1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class z implements kb.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17042a = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private final boolean b(ca.z zVar) {
            if (zVar.l().size() != 1) {
                return false;
            }
            ca.m mVarB = zVar.b();
            ca.e eVar = mVarB instanceof ca.e ? (ca.e) mVarB : null;
            if (eVar == null) {
                return false;
            }
            List listL = zVar.l();
            m9.t.d(listL, "getValueParameters(...)");
            ca.h hVarD = ((s1) z8.u.x0(listL)).getType().T0().d();
            ca.e eVar2 = hVarD instanceof ca.e ? (ca.e) hVarD : null;
            return eVar2 != null && z9.i.s0(eVar) && m9.t.a(ob.e.o(eVar), ob.e.o(eVar2));
        }

        private final za.s c(ca.z zVar, s1 s1Var) {
            if (za.c0.e(zVar) || b(zVar)) {
                yb.r0 type = s1Var.getType();
                m9.t.d(type, "getType(...)");
                return za.c0.g(dc.d.B(type));
            }
            yb.r0 type2 = s1Var.getType();
            m9.t.d(type2, "getType(...)");
            return za.c0.g(type2);
        }

        public final boolean a(ca.a aVar, ca.a aVar2) {
            m9.t.e(aVar, "superDescriptor");
            m9.t.e(aVar2, "subDescriptor");
            if ((aVar2 instanceof sa.e) && (aVar instanceof ca.z)) {
                sa.e eVar = (sa.e) aVar2;
                eVar.l().size();
                ca.z zVar = (ca.z) aVar;
                zVar.l().size();
                List listL = eVar.a().l();
                m9.t.d(listL, "getValueParameters(...)");
                List listL2 = zVar.a().l();
                m9.t.d(listL2, "getValueParameters(...)");
                for (y8.v vVar : (java.lang.Iterable<y8.v>) z8.u.R0(listL, listL2)) {
                    s1 s1Var = (s1) vVar.a();
                    s1 s1Var2 = (s1) vVar.b();
                    m9.t.b(s1Var);
                    boolean z10 = c((ca.z) aVar2, s1Var) instanceof za.s.d;
                    m9.t.b(s1Var2);
                    if (z10 != (c(zVar, s1Var2) instanceof za.s.d)) {
                        return true;
                    }
                }
            }
            return false;
        }

        private a() {
        }
    }

    private final boolean c(ca.a aVar, ca.a aVar2, ca.e eVar) {
        if ((aVar instanceof ca.b) && (aVar2 instanceof ca.z) && !z9.i.h0(aVar2)) {
            i iVar = i.f16907o;
            ca.z zVar = (ca.z) aVar2;
            gb.f name = zVar.getName();
            m9.t.d(name, "getName(...)");
            if (!iVar.n(name)) {
                u0.a aVar3 = u0.f16995a;
                gb.f name2 = zVar.getName();
                m9.t.d(name2, "getName(...)");
                if (!aVar3.k(name2)) {
                    return false;
                }
            }
            ca.b bVarJ = t0.j((ca.b) aVar);
            boolean z10 = aVar instanceof ca.z;
            ca.z zVar2 = z10 ? (ca.z) aVar : null;
            if (!(zVar2 != null && zVar.C0() == zVar2.C0()) && (bVarJ == null || !zVar.C0())) {
                return true;
            }
            if ((eVar instanceof sa.c) && zVar.g0() == null && bVarJ != null && !t0.l(eVar, bVarJ)) {
                if ((bVarJ instanceof ca.z) && z10 && i.l((ca.z) bVarJ) != null) {
                    String strC = za.c0.c(zVar, false, false, 2, null);
                    ca.z zVarA = ((ca.z) aVar).a();
                    m9.t.d(zVarA, "getOriginal(...)");
                    if (m9.t.a(strC, za.c0.c(zVarA, false, false, 2, null))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // kb.j
    public kb.j.a a() {
        return kb.j.a.CONFLICTS_ONLY;
    }

    @Override // kb.j
    public kb.j.b b(ca.a aVar, ca.a aVar2, ca.e eVar) {
        m9.t.e(aVar, "superDescriptor");
        m9.t.e(aVar2, "subDescriptor");
        if (c(aVar, aVar2, eVar)) {
            return kb.j.b.INCOMPATIBLE;
        }
        return f17042a.a(aVar, aVar2) ? kb.j.b.INCOMPATIBLE : kb.j.b.UNKNOWN;
    }
}
