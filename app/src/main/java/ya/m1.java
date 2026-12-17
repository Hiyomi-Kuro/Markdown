package ya;

import c.j0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import yb.i2;
import yb.l2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f23817a;

    public m1(h hVar) {
        m9.t.e(hVar, "typeEnhancement");
        this.f23817a = hVar;
    }

    private final boolean f(yb.r0 r0Var) {
        return i2.c(r0Var, l1.f23812p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean g(l2 l2Var) {
        ca.h hVarD = l2Var.T0().d();
        if (hVarD == null) {
            return Boolean.FALSE;
        }
        gb.f name = hVarD.getName();
        ba.c cVar = ba.c.f6289a;
        return Boolean.valueOf(m9.t.a(name, cVar.h().f()) && m9.t.a(ob.e.k(hVarD), cVar.h()));
    }

    private final yb.r0 h(ca.b bVar, da.a aVar, boolean z10, ta.k kVar, qa.c cVar, r1 r1Var, boolean z11, l9.l lVar) {
        o1 o1Var = new o1(aVar, z10, kVar, cVar, false, 16, null);
        yb.r0 r0Var = (yb.r0) lVar.m(bVar);
        Collection collectionF = bVar.f();
        m9.t.d(collectionF, "getOverriddenDescriptors(...)");
        Collection<ca.b> collection = collectionF;
        ArrayList arrayList = new ArrayList(z8.u.w(collection, 10));
        for (ca.b bVar2 : collection) {
            m9.t.b(bVar2);
            arrayList.add((yb.r0) lVar.m(bVar2));
        }
        return i(o1Var, r0Var, arrayList, r1Var, z11);
    }

    private final yb.r0 i(o1 o1Var, yb.r0 r0Var, List list, r1 r1Var, boolean z10) {
        return this.f23817a.a(r0Var, o1Var.g(r0Var, list, r1Var, z10), o1Var.D());
    }

    static /* synthetic */ yb.r0 j(m1 m1Var, ca.b bVar, da.a aVar, boolean z10, ta.k kVar, qa.c cVar, r1 r1Var, boolean z11, l9.l lVar, int i10, Object obj) {
        return m1Var.h(bVar, aVar, z10, kVar, cVar, r1Var, (i10 & 32) != 0 ? false : z11, lVar);
    }

    static /* synthetic */ yb.r0 k(m1 m1Var, o1 o1Var, yb.r0 r0Var, List list, r1 r1Var, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            r1Var = null;
        }
        return m1Var.i(o1Var, r0Var, list, r1Var, (i10 & 8) != 0 ? false : z10);
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d0  */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0220, code lost:
    
        if (r3 == null) goto L133;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final ca.b l(ca.b bVar, ta.k kVar) {
        ca.b bVar2;
        yb.r0 r0VarT;
        g1 g1Var;
        boolean z10;
        boolean z11;
        boolean z12;
        yb.r0 type;
        List listB;
        String strA;
        fa.k0 k0Var;
        fa.l0 l0VarX0;
        if (!(bVar instanceof sa.a)) {
            return bVar;
        }
        if (bVar.k() != ca.b.a.FAKE_OVERRIDE || bVar.a().f().size() != 1) {
            ta.k kVarK = ta.c.k(kVar, u(bVar, kVar));
            if (!(bVar instanceof sa.f) || (l0VarX0 = (k0Var = (fa.k0) bVar).d()) == null || l0VarX0.Y()) {
                bVar2 = bVar;
            } else {
                fa.l0 l0VarX1 = k0Var.d();
                m9.t.b(l0VarX1);
                bVar2 = l0VarX1;
            }
            yb.r0 type2 = null;
            if (bVar.n0() != null) {
                ca.z zVar = bVar2 instanceof ca.z ? (ca.z) bVar2 : null;
                r0VarT = t(bVar, zVar != null ? (ca.s1) zVar.T(sa.e.V) : null, kVarK, null, false, h1.f23788p);
            } else {
                r0VarT = null;
            }
            sa.e eVar = bVar instanceof sa.e ? (sa.e) bVar : null;
            int i10 = 0;
            if (eVar != null) {
                za.f0 f0Var = za.f0.f24538a;
                ca.m mVarB = eVar.b();
                m9.t.c(mVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                String strA2 = za.b0.a(f0Var, (ca.e) mVarB, za.c0.c(eVar, false, false, 3, null));
                if (strA2 != null) {
                    g1 g1VarD = (g1) f1.K0().get(strA2);
                    if (g1VarD == null) {
                        g1VarD = null;
                    } else {
                        if (g1VarD.a() != null && ((strA = g1VarD.a()) == null || !lc.p.O(strA, "2.", false, 2, null))) {
                            throw new IllegalStateException("Check failed.");
                        }
                        if (g1VarD.a() != null) {
                            g1VarD = g1VarD.d();
                        }
                    }
                    g1Var = g1VarD;
                } else {
                    g1Var = null;
                }
            } else {
                g1Var = null;
            }
            if (g1Var != null) {
                g1Var.b().size();
                ((sa.e) bVar).l().size();
            }
            boolean z13 = (qa.v0.c(kVar.a().i()) || kVarK.a().q().b()) && qa.v0.b(bVar);
            List<ca.s1> listL = bVar2.l();
            m9.t.d(listL, "getValueParameters(...)");
            ArrayList arrayList = new ArrayList(z8.u.w(listL, 10));
            for (ca.s1 s1Var : listL) {
                arrayList.add(t(bVar, s1Var, kVarK, (g1Var == null || (listB = g1Var.b()) == null) ? null : (r1) z8.u.e0(listB, s1Var.getIndex()), z13, new i1(s1Var)));
            }
            ca.y0 y0Var = bVar instanceof ca.y0 ? (ca.y0) bVar : null;
            yb.r0 r0VarJ = j(this, bVar, bVar2, true, kVarK, (y0Var == null || !ua.d.a(y0Var)) ? qa.c.METHOD_RETURN_TYPE : qa.c.FIELD, g1Var != null ? g1Var.c() : null, false, j1.f23802p, 32, null);
            yb.r0 r0VarG = bVar.g();
            m9.t.b(r0VarG);
            if (f(r0VarG)) {
                z10 = true;
            } else {
                ca.b1 b1VarN0 = bVar.n0();
                if ((b1VarN0 == null || (type = b1VarN0.getType()) == null) ? false : f(type)) {
                    z10 = true;
                } else {
                    List listL2 = bVar.l();
                    m9.t.d(listL2, "getValueParameters(...)");
                    if (!j0.a(listL2) || !listL2.isEmpty()) {
                        Iterator it = listL2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z12 = false;
                                break;
                            }
                            yb.r0 type3 = ((ca.s1) it.next()).getType();
                            m9.t.d(type3, "getType(...)");
                            if (f(type3)) {
                                z12 = true;
                                break;
                            }
                        }
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
            }
            y8.v vVarA = z10 ? y8.c0.a(nb.d.a(), new qa.n(bVar)) : null;
            if (r0VarT == null && r0VarJ == null && !arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z11 = false;
                        break;
                    }
                    if (((yb.r0) it2.next()) != null) {
                        z11 = true;
                        break;
                    }
                }
                if (!z11) {
                }
            }
            sa.a aVar = (sa.a) bVar;
            if (r0VarT == null) {
                ca.b1 b1VarN1 = bVar.n0();
                if (b1VarN1 != null) {
                    type2 = b1VarN1.getType();
                }
            } else {
                type2 = r0VarT;
            }
            ArrayList arrayList2 = new ArrayList(z8.u.w(arrayList, 10));
            for (Object obj : arrayList) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    z8.u.v();
                }
                yb.r0 type4 = (yb.r0) obj;
                if (type4 == null) {
                    type4 = ((ca.s1) bVar.l().get(i10)).getType();
                    m9.t.d(type4, "getType(...)");
                }
                arrayList2.add(type4);
                i10 = i11;
            }
            if (r0VarJ == null) {
                r0VarJ = bVar.g();
                m9.t.b(r0VarJ);
            }
            sa.a aVarO0 = aVar.o0(type2, arrayList2, r0VarJ, vVarA);
            m9.t.c(aVarO0, "null cannot be cast to non-null type D of org.jetbrains.kotlin.load.java.typeEnhancement.SignatureEnhancement.enhanceSignature");
            return aVarO0;
        }
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final yb.r0 m(ca.b bVar) {
        m9.t.e(bVar, "it");
        ca.b1 b1VarN0 = bVar.n0();
        m9.t.b(b1VarN0);
        yb.r0 type = b1VarN0.getType();
        m9.t.d(type, "getType(...)");
        return type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final yb.r0 n(ca.s1 s1Var, ca.b bVar) {
        m9.t.e(bVar, "it");
        yb.r0 type = ((ca.s1) bVar.l().get(s1Var.getIndex())).getType();
        m9.t.d(type, "getType(...)");
        return type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final yb.r0 o(ca.b bVar) {
        m9.t.e(bVar, "it");
        yb.r0 r0VarG = bVar.g();
        m9.t.b(r0VarG);
        return r0VarG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean s(l2 l2Var) {
        m9.t.e(l2Var, "it");
        return l2Var instanceof yb.b1;
    }

    private final yb.r0 t(ca.b bVar, ca.s1 s1Var, ta.k kVar, r1 r1Var, boolean z10, l9.l lVar) {
        ta.k kVarK;
        return h(bVar, s1Var, false, (s1Var == null || (kVarK = ta.c.k(kVar, s1Var.getAnnotations())) == null) ? kVar : kVarK, qa.c.VALUE_PARAMETER, r1Var, z10, lVar);
    }

    private final da.h u(ca.b bVar, ta.k kVar) {
        ca.h hVarA = ca.s.a(bVar);
        if (hVarA == null) {
            return bVar.getAnnotations();
        }
        ua.n nVar = hVarA instanceof ua.n ? (ua.n) hVarA : null;
        List listZ0 = nVar != null ? nVar.Z0() : null;
        if (listZ0 == null || listZ0.isEmpty()) {
            return bVar.getAnnotations();
        }
        ArrayList arrayList = new ArrayList(z8.u.w(listZ0, 10));
        Iterator it = listZ0.iterator();
        while (it.hasNext()) {
            arrayList.add(new ua.j(kVar, (xa.a) it.next(), true));
        }
        return da.h.f9348e.a(z8.u.s0(bVar.getAnnotations(), arrayList));
    }

    public final Collection p(ta.k kVar, Collection collection) {
        m9.t.e(kVar, "c");
        m9.t.e(collection, "platformSignatures");
        Collection collection2 = collection;
        ArrayList arrayList = new ArrayList(z8.u.w(collection2, 10));
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            arrayList.add(l((ca.b) it.next(), kVar));
        }
        return arrayList;
    }

    public final yb.r0 q(yb.r0 r0Var, ta.k kVar) {
        m9.t.e(r0Var, "type");
        m9.t.e(kVar, "context");
        yb.r0 r0VarK = k(this, new o1(null, false, kVar, qa.c.TYPE_USE, true), r0Var, z8.u.l(), null, false, 12, null);
        return r0VarK == null ? r0Var : r0VarK;
    }

    public final List r(ca.l1 l1Var, List list, ta.k kVar) {
        yb.r0 r0Var;
        yb.r0 r0VarK;
        m9.t.e(l1Var, "typeParameter");
        m9.t.e(list, "bounds");
        m9.t.e(kVar, "context");
        ArrayList arrayList = new ArrayList(z8.u.w(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            yb.r0 r0Var2 = (yb.r0) it.next();
            if (dc.d.e(r0Var2, k1.f23805p)) {
                r0Var = r0Var2;
            } else {
                r0Var = r0Var2;
                r0VarK = k(this, new o1(l1Var, false, kVar, qa.c.TYPE_PARAMETER_BOUNDS, false, 16, null), r0Var, z8.u.l(), null, false, 12, null);
                if (r0VarK == null) {
                }
                arrayList.add(r0VarK);
            }
            r0VarK = r0Var;
            arrayList.add(r0VarK);
        }
        return arrayList;
    }
}
