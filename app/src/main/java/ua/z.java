package ua;

import c.j0;
import ca.f1;
import ca.l1;
import ca.s1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ya.m1;
import yb.a2;
import yb.h2;
import yb.i2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class z extends t0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ca.e f20408n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final xa.g f20409o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f20410p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final xb.i f20411q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final xb.i f20412r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final xb.i f20413s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final xb.i f20414t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final xb.h f20415u;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final /* synthetic */ class a extends m9.q implements l9.l {
        a(Object obj) {
            super(1, obj, z.class, "searchMethodsByNameWithoutBuiltinMagic", "searchMethodsByNameWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;", 0);
        }

        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public final Collection m(gb.f fVar) {
            m9.t.e(fVar, "p0");
            return ((z) this.f14404q).q1(fVar);
        }

        @Override
        public Object m(Object codexArg1) {
            return m((gb.f) codexArg1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final /* synthetic */ class b extends m9.q implements l9.l {
        b(Object obj) {
            super(1, obj, z.class, "searchMethodsInSupertypesWithoutBuiltinMagic", "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;", 0);
        }

        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public final Collection m(gb.f fVar) {
            m9.t.e(fVar, "p0");
            return ((z) this.f14404q).r1(fVar);
        }

        @Override
        public Object m(Object codexArg1) {
            return m((gb.f) codexArg1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(ta.k kVar, ca.e eVar, xa.g gVar, boolean z10, z zVar) {
        super(kVar, zVar);
        m9.t.e(kVar, "c");
        m9.t.e(eVar, "ownerDescriptor");
        m9.t.e(gVar, "jClass");
        this.f20408n = eVar;
        this.f20409o = gVar;
        this.f20410p = z10;
        this.f20411q = kVar.e().f(new p(this, kVar));
        this.f20412r = kVar.e().f(new q(this));
        this.f20413s = kVar.e().f(new r(kVar, this));
        this.f20414t = kVar.e().f(new s(this));
        this.f20415u = kVar.e().a(new t(this, kVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection A0(z zVar, gb.f fVar) {
        m9.t.e(fVar, "it");
        return zVar.q1(fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection B0(z zVar, gb.f fVar) {
        m9.t.e(fVar, "it");
        return zVar.r1(fVar);
    }

    private final Collection C0() {
        if (!this.f20410p) {
            return L().a().k().d().g(R());
        }
        Collection collectionC = R().o().c();
        m9.t.d(collectionC, "getSupertypes(...)");
        return collectionC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List D0(z zVar, ta.k kVar) {
        Collection collectionR = zVar.f20409o.r();
        ArrayList arrayList = new ArrayList(collectionR.size());
        Iterator it = collectionR.iterator();
        while (it.hasNext()) {
            arrayList.add(zVar.o1((xa.k) it.next()));
        }
        if (zVar.f20409o.u()) {
            ca.d dVarG0 = zVar.G0();
            String strC = za.c0.c(dVarG0, false, false, 2, null);
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                do {
                    if (!it2.hasNext()) {
                        arrayList.add(dVarG0);
                        kVar.a().h().b(zVar.f20409o, dVarG0);
                        break;
                    }
                } while (!m9.t.a(za.c0.c((ca.d) it2.next(), false, false, 2, null), strC));
            } else {
                arrayList.add(dVarG0);
                kVar.a().h().b(zVar.f20409o, dVarG0);
            }
        }
        kVar.a().w().e(zVar.R(), arrayList, kVar);
        m1 m1VarR = kVar.a().r();
        boolean zIsEmpty = arrayList.isEmpty();
        List listP = arrayList;
        if (zIsEmpty) {
            listP = z8.u.p(zVar.F0());
        }
        return z8.u.J0(m1VarR.p(kVar, listP));
    }

    private final List E0(fa.i iVar) {
        fa.i iVar2;
        y8.v vVar;
        Collection collectionP = this.f20409o.P();
        ArrayList arrayList = new ArrayList(collectionP.size());
        va.a aVarB = va.b.b(h2.COMMON, true, false, null, 6, null);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : collectionP) {
            if (m9.t.a(((xa.r) obj).getName(), qa.j0.f16921c)) {
                arrayList2.add(obj);
            } else {
                arrayList3.add(obj);
            }
        }
        y8.v vVar2 = new y8.v(arrayList2, arrayList3);
        List list = (List) vVar2.a();
        List<xa.r> list2 = (List) vVar2.b();
        list.size();
        xa.r rVar = (xa.r) z8.u.d0(list);
        if (rVar != null) {
            xa.x xVarG = rVar.g();
            if (xVarG instanceof xa.f) {
                xa.f fVar = (xa.f) xVarG;
                vVar = new y8.v(L().g().l(fVar, aVarB, true), L().g().p(fVar.o(), aVarB));
            } else {
                vVar = new y8.v(L().g().p(xVarG, aVarB), null);
            }
            yb.r0 r0Var = (yb.r0) vVar.a();
            yb.r0 r0Var2 = (yb.r0) vVar.b();
            iVar2 = iVar;
            s0(arrayList, iVar2, 0, rVar, r0Var, r0Var2);
        } else {
            iVar2 = iVar;
        }
        int i10 = 0;
        int i11 = rVar == null ? 0 : 1;
        for (xa.r rVar2 : list2) {
            s0(arrayList, iVar2, i10 + i11, rVar2, L().g().p(rVar2.g(), aVarB), null);
            i10++;
        }
        return arrayList;
    }

    private final ca.d F0() {
        boolean zS = this.f20409o.s();
        if ((this.f20409o.J() || !this.f20409o.w()) && !zS) {
            return null;
        }
        ca.e eVarR = R();
        sa.b bVarZ1 = sa.b.z1(eVarR, da.h.f9348e.b(), true, L().a().t().a(this.f20409o));
        m9.t.d(bVarZ1, "createJavaConstructor(...)");
        List listE0 = zS ? E0(bVarZ1) : Collections.EMPTY_LIST;
        bVarZ1.f1(false);
        bVarZ1.w1(listE0, Z0(eVarR));
        bVarZ1.e1(true);
        bVarZ1.m1(eVarR.w());
        L().a().h().b(this.f20409o, bVarZ1);
        return bVarZ1;
    }

    private final ca.d G0() {
        ca.e eVarR = R();
        sa.b bVarZ1 = sa.b.z1(eVarR, da.h.f9348e.b(), true, L().a().t().a(this.f20409o));
        m9.t.d(bVarZ1, "createJavaConstructor(...)");
        List listM0 = M0(bVarZ1);
        bVarZ1.f1(false);
        bVarZ1.w1(listM0, Z0(eVarR));
        bVarZ1.e1(false);
        bVarZ1.m1(eVarR.w());
        return bVarZ1;
    }

    private final f1 H0(f1 f1Var, ca.a aVar, Collection collection) {
        Collection<f1> collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return f1Var;
        }
        for (f1 f1Var2 : collection2) {
            if (!m9.t.a(f1Var, f1Var2) && f1Var2.g0() == null && Q0(f1Var2, aVar)) {
                ca.z zVarBuild = f1Var.y().p().build();
                m9.t.b(zVarBuild);
                return (f1) zVarBuild;
            }
        }
        return f1Var;
    }

    private final f1 I0(ca.z zVar, l9.l lVar) {
        Object next;
        gb.f name = zVar.getName();
        m9.t.d(name, "getName(...)");
        Iterator it = ((Iterable) lVar.m(name)).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!e1((f1) next, zVar));
        f1 f1Var = (f1) next;
        if (f1Var == null) {
            return null;
        }
        ca.z.a aVarY = f1Var.y();
        List listL = zVar.l();
        m9.t.d(listL, "getValueParameters(...)");
        ArrayList arrayList = new ArrayList(z8.u.w(listL, 10));
        Iterator it2 = listL.iterator();
        while (it2.hasNext()) {
            arrayList.add(((s1) it2.next()).getType());
        }
        List listL2 = f1Var.l();
        m9.t.d(listL2, "getValueParameters(...)");
        aVarY.d(sa.h.a(arrayList, listL2, zVar));
        aVarY.t();
        aVarY.g();
        aVarY.q(sa.e.W, Boolean.TRUE);
        return (f1) aVarY.build();
    }

    private final sa.f J0(ca.y0 y0Var, l9.l lVar) {
        f1 f1VarX0;
        fa.m0 m0VarM = null;
        if (!P0(y0Var, lVar)) {
            return null;
        }
        f1 f1VarW0 = W0(y0Var, lVar);
        m9.t.b(f1VarW0);
        if (y0Var.l0()) {
            f1VarX0 = X0(y0Var, lVar);
            m9.t.b(f1VarX0);
        } else {
            f1VarX0 = null;
        }
        if (f1VarX0 != null) {
            f1VarX0.q();
            f1VarW0.q();
        }
        sa.d dVar = new sa.d(R(), f1VarW0, f1VarX0, y0Var);
        yb.r0 r0VarG = f1VarW0.g();
        m9.t.b(r0VarG);
        dVar.h1(r0VarG, z8.u.l(), O(), null, z8.u.l());
        fa.l0 l0VarK = kb.h.k(dVar, f1VarW0.getAnnotations(), false, false, false, f1VarW0.n());
        l0VarK.S0(f1VarW0);
        l0VarK.V0(dVar.getType());
        m9.t.d(l0VarK, "apply(...)");
        if (f1VarX0 != null) {
            List listL = f1VarX0.l();
            m9.t.d(listL, "getValueParameters(...)");
            s1 s1Var = (s1) z8.u.d0(listL);
            if (s1Var == null) {
                throw new AssertionError("No parameter found for " + f1VarX0);
            }
            m0VarM = kb.h.m(dVar, f1VarX0.getAnnotations(), s1Var.getAnnotations(), false, false, false, f1VarX0.h(), f1VarX0.n());
            m0VarM.S0(f1VarX0);
        }
        dVar.a1(l0VarK, m0VarM);
        return dVar;
    }

    private final sa.f K0(xa.r rVar, yb.r0 r0Var, ca.e0 e0Var) {
        z zVar;
        yb.r0 r0VarA;
        sa.f fVarL1 = sa.f.l1(R(), ta.h.a(L(), rVar), e0Var, qa.v0.d(rVar.h()), false, rVar.getName(), L().a().t().a(rVar), false);
        m9.t.d(fVarL1, "create(...)");
        fa.l0 l0VarD = kb.h.d(fVarL1, da.h.f9348e.b());
        m9.t.d(l0VarD, "createDefaultGetter(...)");
        fVarL1.a1(l0VarD, null);
        if (r0Var == null) {
            ta.k kVarI = ta.c.i(L(), fVarL1, rVar, 0, 4, null);
            zVar = this;
            r0VarA = zVar.A(rVar, kVarI);
        } else {
            zVar = this;
            r0VarA = r0Var;
        }
        fVarL1.h1(r0VarA, z8.u.l(), zVar.O(), null, z8.u.l());
        l0VarD.V0(r0VarA);
        return fVarL1;
    }

    static /* synthetic */ sa.f L0(z zVar, xa.r rVar, yb.r0 r0Var, ca.e0 e0Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            r0Var = null;
        }
        return zVar.K0(rVar, r0Var, e0Var);
    }

    private final List M0(fa.i iVar) {
        Collection<xa.w> collectionM = this.f20409o.m();
        ArrayList arrayList = new ArrayList(collectionM.size());
        va.a aVarB = va.b.b(h2.COMMON, false, false, null, 6, null);
        int i10 = 0;
        for (xa.w wVar : collectionM) {
            int i11 = i10 + 1;
            yb.r0 r0VarP = L().g().p(wVar.getType(), aVarB);
            arrayList.add(new fa.u0(iVar, null, i10, da.h.f9348e.b(), wVar.getName(), r0VarP, false, false, false, wVar.a() ? L().a().m().i().k(r0VarP) : null, L().a().t().a(wVar)));
            i10 = i11;
        }
        return arrayList;
    }

    private final f1 N0(f1 f1Var, gb.f fVar) {
        ca.z.a aVarY = f1Var.y();
        aVarY.r(fVar);
        aVarY.t();
        aVarY.g();
        ca.z zVarBuild = aVarY.build();
        m9.t.b(zVarBuild);
        return (f1) zVarBuild;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    private final f1 O0(f1 f1Var) {
        gb.c cVarM;
        gb.d dVarP;
        List listL = f1Var.l();
        m9.t.d(listL, "getValueParameters(...)");
        s1 s1Var = (s1) z8.u.o0(listL);
        if (s1Var != null) {
            ca.h hVarD = s1Var.getType().T0().d();
            if (hVarD == null || (dVarP = ob.e.p(hVarD)) == null) {
                cVarM = null;
            } else {
                if (!dVarP.f()) {
                    dVarP = null;
                }
                if (dVarP != null) {
                    cVarM = dVarP.m();
                } else {
                    cVarM = null;
                }
            }
            if (!m9.t.a(cVarM, z9.o.f24430w)) {
                s1Var = null;
            }
            if (s1Var != null) {
                ca.z.a aVarY = f1Var.y();
                List listL2 = f1Var.l();
                m9.t.d(listL2, "getValueParameters(...)");
                f1 f1Var2 = (f1) aVarY.d(z8.u.Y(listL2, 1)).o(((a2) s1Var.getType().R0().get(0)).getType()).build();
                fa.o0 o0Var = (fa.o0) f1Var2;
                if (o0Var != null) {
                    o0Var.n1(true);
                }
                return f1Var2;
            }
        }
        return null;
    }

    private final boolean P0(ca.y0 y0Var, l9.l lVar) {
        if (d.a(y0Var)) {
            return false;
        }
        f1 f1VarW0 = W0(y0Var, lVar);
        f1 f1VarX0 = X0(y0Var, lVar);
        if (f1VarW0 == null) {
            return false;
        }
        if (y0Var.l0()) {
            return f1VarX0 != null && f1VarX0.q() == f1VarW0.q();
        }
        return true;
    }

    private final boolean Q0(ca.a aVar, ca.a aVar2) {
        kb.o.i.a aVarC = kb.o.f13409f.F(aVar2, aVar, true).c();
        m9.t.d(aVarC, "getResult(...)");
        return aVarC == kb.o.i.a.OVERRIDABLE && !qa.z.f17042a.a(aVar2, aVar);
    }

    private final boolean R0(f1 f1Var) {
        qa.u0.a aVar = qa.u0.f16995a;
        gb.f name = f1Var.getName();
        m9.t.d(name, "getName(...)");
        gb.f fVarB = aVar.b(name);
        if (fVarB == null) {
            return false;
        }
        Set setB1 = b1(fVarB);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setB1) {
            if (qa.t0.d((f1) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        f1 f1VarN0 = N0(f1Var, fVarB);
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (S0((f1) it.next(), f1VarN0)) {
                return true;
            }
        }
        return false;
    }

    private final boolean S0(f1 f1Var, ca.z zVar) {
        if (qa.f.f16897o.m(f1Var)) {
            zVar = zVar.a();
        }
        m9.t.b(zVar);
        return Q0(zVar, f1Var);
    }

    private final boolean T0(f1 f1Var) {
        f1 f1VarO0 = O0(f1Var);
        if (f1VarO0 == null) {
            return false;
        }
        gb.f name = f1Var.getName();
        m9.t.d(name, "getName(...)");
        Set<f1> setB1 = b1(name);
        if ((setB1 instanceof Collection) && setB1.isEmpty()) {
            return false;
        }
        for (f1 f1Var2 : setB1) {
            if (f1Var2.x() && Q0(f1VarO0, f1Var2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map U0(z zVar) {
        Collection collectionF = zVar.f20409o.F();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionF) {
            if (((xa.n) obj).I()) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(s9.g.e(z8.p0.e(z8.u.w(arrayList, 10)), 16));
        for (Object obj2 : arrayList) {
            linkedHashMap.put(((xa.n) obj2).getName(), obj2);
        }
        return linkedHashMap;
    }

    private final f1 V0(ca.y0 y0Var, String str, l9.l lVar) {
        f1 f1Var;
        gb.f fVarL = gb.f.l(str);
        m9.t.d(fVarL, "identifier(...)");
        Iterator it = ((Iterable) lVar.m(fVarL)).iterator();
        do {
            f1Var = null;
            if (!it.hasNext()) {
                break;
            }
            f1 f1Var2 = (f1) it.next();
            if (f1Var2.l().size() == 0) {
                zb.e eVar = zb.e.f24639a;
                yb.r0 r0VarG = f1Var2.g();
                if (r0VarG == null ? false : eVar.c(r0VarG, y0Var.getType())) {
                    f1Var = f1Var2;
                }
            }
        } while (f1Var == null);
        return f1Var;
    }

    private final f1 W0(ca.y0 y0Var, l9.l lVar) {
        ca.z0 z0VarD = y0Var.d();
        ca.z0 z0Var = z0VarD != null ? (ca.z0) qa.t0.g(z0VarD) : null;
        String strB = z0Var != null ? qa.m.f16971a.b(z0Var) : null;
        if (strB != null && !qa.t0.l(R(), z0Var)) {
            return V0(y0Var, strB, lVar);
        }
        String strF = y0Var.getName().f();
        m9.t.d(strF, "asString(...)");
        return V0(y0Var, qa.i0.b(strF), lVar);
    }

    private final f1 X0(ca.y0 y0Var, l9.l lVar) {
        f1 f1Var;
        yb.r0 r0VarG;
        String strF = y0Var.getName().f();
        m9.t.d(strF, "asString(...)");
        gb.f fVarL = gb.f.l(qa.i0.e(strF));
        m9.t.d(fVarL, "identifier(...)");
        Iterator it = ((Iterable) lVar.m(fVarL)).iterator();
        do {
            f1Var = null;
            if (!it.hasNext()) {
                break;
            }
            f1 f1Var2 = (f1) it.next();
            if (f1Var2.l().size() == 1 && (r0VarG = f1Var2.g()) != null && z9.i.D0(r0VarG)) {
                zb.e eVar = zb.e.f24639a;
                List listL = f1Var2.l();
                m9.t.d(listL, "getValueParameters(...)");
                if (eVar.b(((s1) z8.u.x0(listL)).getType(), y0Var.getType())) {
                    f1Var = f1Var2;
                }
            }
        } while (f1Var == null);
        return f1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set Y0(ta.k kVar, z zVar) {
        return z8.u.N0(kVar.a().w().d(zVar.R(), kVar));
    }

    private final ca.u Z0(ca.e eVar) {
        ca.u uVarH = eVar.h();
        m9.t.d(uVarH, "getVisibility(...)");
        if (!m9.t.a(uVarH, qa.y.f17039b)) {
            return uVarH;
        }
        ca.u uVar = qa.y.f17040c;
        m9.t.d(uVar, "PROTECTED_AND_PACKAGE");
        return uVar;
    }

    private final Set b1(gb.f fVar) {
        Collection collectionC0 = C0();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = collectionC0.iterator();
        while (it.hasNext()) {
            z8.u.B(linkedHashSet, ((yb.r0) it.next()).u().d(fVar, ka.d.WHEN_GET_SUPER_MEMBERS));
        }
        return linkedHashSet;
    }

    private final Set d1(gb.f fVar) {
        Collection collectionC0 = C0();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionC0.iterator();
        while (it.hasNext()) {
            Collection collectionB = ((yb.r0) it.next()).u().b(fVar, ka.d.WHEN_GET_SUPER_MEMBERS);
            ArrayList arrayList2 = new ArrayList(z8.u.w(collectionB, 10));
            Iterator it2 = collectionB.iterator();
            while (it2.hasNext()) {
                arrayList2.add((ca.y0) it2.next());
            }
            z8.u.B(arrayList, arrayList2);
        }
        return z8.u.N0(arrayList);
    }

    private final boolean e1(f1 f1Var, ca.z zVar) {
        String strC = za.c0.c(f1Var, false, false, 2, null);
        ca.z zVarA = zVar.a();
        m9.t.d(zVarA, "getOriginal(...)");
        return m9.t.a(strC, za.c0.c(zVarA, false, false, 2, null)) && !Q0(f1Var, zVar);
    }

    private final boolean f1(f1 f1Var) {
        gb.f name = f1Var.getName();
        m9.t.d(name, "getName(...)");
        List listA = qa.o0.a(name);
        if (!j0.a(listA) || !listA.isEmpty()) {
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                Set<ca.y0> setD1 = d1((gb.f) it.next());
                if (!(setD1 instanceof Collection) || !setD1.isEmpty()) {
                    for (ca.y0 y0Var : setD1) {
                        if (P0(y0Var, new v(f1Var, this))) {
                            if (!y0Var.l0()) {
                                String strF = f1Var.getName().f();
                                m9.t.d(strF, "asString(...)");
                                if (!qa.i0.d(strF)) {
                                }
                            }
                            return false;
                        }
                    }
                }
            }
        }
        return (R0(f1Var) || s1(f1Var) || T0(f1Var)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection g1(f1 f1Var, z zVar, gb.f fVar) {
        m9.t.e(fVar, "accessorName");
        return m9.t.a(f1Var.getName(), fVar) ? z8.u.e(f1Var) : z8.u.u0(zVar.q1(fVar), zVar.r1(fVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set h1(z zVar) {
        return z8.u.N0(zVar.f20409o.N());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ca.e i1(z zVar, ta.k kVar, gb.f fVar) {
        m9.t.e(fVar, "name");
        if (((Set) zVar.f20412r.b()).contains(fVar)) {
            qa.u uVarD = kVar.a().d();
            gb.b bVarN = ob.e.n(zVar.R());
            m9.t.b(bVarN);
            xa.g gVarB = uVarD.b(new qa.u.a(bVarN.d(fVar), null, zVar.f20409o, 2, null));
            if (gVarB == null) {
                return null;
            }
            n nVar = new n(kVar, zVar.R(), gVarB, null, 8, null);
            kVar.a().e().a(nVar);
            return nVar;
        }
        if (!((Set) zVar.f20413s.b()).contains(fVar)) {
            xa.n nVar2 = (xa.n) ((Map) zVar.f20414t.b()).get(fVar);
            if (nVar2 == null) {
                return null;
            }
            return fa.q.R0(kVar.e(), zVar.R(), fVar, kVar.e().f(new y(zVar)), ta.h.a(kVar, nVar2), kVar.a().t().a(nVar2));
        }
        List listC = z8.u.c();
        kVar.a().w().h(zVar.R(), fVar, listC, kVar);
        List listA = z8.u.a(listC);
        int size = listA.size();
        if (size == 0) {
            return null;
        }
        if (size == 1) {
            return (ca.e) z8.u.x0(listA);
        }
        throw new IllegalStateException(("Multiple classes with same name are generated: " + listA).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set j1(z zVar) {
        return z8.x0.j(zVar.a(), zVar.c());
    }

    private final f1 k1(f1 f1Var, l9.l lVar, Collection collection) {
        f1 f1VarI0;
        ca.z zVarL = qa.i.l(f1Var);
        if (zVarL != null && (f1VarI0 = I0(zVarL, lVar)) != null) {
            if (!f1(f1VarI0)) {
                f1VarI0 = null;
            }
            if (f1VarI0 != null) {
                return H0(f1VarI0, zVarL, collection);
            }
        }
        return null;
    }

    private final f1 l1(f1 f1Var, l9.l lVar, gb.f fVar, Collection collection) {
        f1 f1Var2 = (f1) qa.t0.g(f1Var);
        if (f1Var2 == null) {
            return null;
        }
        String strE = qa.t0.e(f1Var2);
        m9.t.b(strE);
        gb.f fVarL = gb.f.l(strE);
        m9.t.d(fVarL, "identifier(...)");
        Iterator it = ((Collection) lVar.m(fVarL)).iterator();
        while (it.hasNext()) {
            f1 f1VarN0 = N0((f1) it.next(), fVar);
            if (S0(f1Var2, f1VarN0)) {
                return H0(f1VarN0, f1Var2, collection);
            }
        }
        return null;
    }

    private final f1 m1(f1 f1Var, l9.l lVar) {
        if (!f1Var.x()) {
            return null;
        }
        gb.f name = f1Var.getName();
        m9.t.d(name, "getName(...)");
        Iterator it = ((Iterable) lVar.m(name)).iterator();
        while (it.hasNext()) {
            f1 f1VarO0 = O0((f1) it.next());
            if (f1VarO0 == null || !Q0(f1VarO0, f1Var)) {
                f1VarO0 = null;
            }
            if (f1VarO0 != null) {
                return f1VarO0;
            }
        }
        return null;
    }

    private final sa.b o1(xa.k kVar) {
        ca.e eVarR = R();
        sa.b bVarZ1 = sa.b.z1(eVarR, ta.h.a(L(), kVar), false, L().a().t().a(kVar));
        m9.t.d(bVarZ1, "createJavaConstructor(...)");
        ta.k kVarH = ta.c.h(L(), bVarZ1, kVar, eVarR.z().size());
        t0.b bVarD0 = d0(kVarH, bVarZ1, kVar.l());
        List listZ = eVarR.z();
        m9.t.d(listZ, "getDeclaredTypeParameters(...)");
        List typeParameters = kVar.getTypeParameters();
        ArrayList arrayList = new ArrayList(z8.u.w(typeParameters, 10));
        Iterator it = typeParameters.iterator();
        while (it.hasNext()) {
            l1 l1VarA = kVarH.f().a((xa.y) it.next());
            m9.t.b(l1VarA);
            arrayList.add(l1VarA);
        }
        bVarZ1.x1(bVarD0.a(), qa.v0.d(kVar.h()), z8.u.u0(listZ, arrayList));
        bVarZ1.e1(false);
        bVarZ1.f1(bVarD0.b());
        bVarZ1.m1(eVarR.w());
        kVarH.a().h().b(kVar, bVarZ1);
        return bVarZ1;
    }

    private final sa.e p1(xa.w wVar) {
        sa.e eVarV1 = sa.e.v1(R(), ta.h.a(L(), wVar), wVar.getName(), L().a().t().a(wVar), true);
        m9.t.d(eVarV1, "createJavaMethod(...)");
        eVarV1.u1(null, O(), z8.u.l(), z8.u.l(), z8.u.l(), L().g().p(wVar.getType(), va.b.b(h2.COMMON, false, false, null, 6, null)), ca.e0.f7138p.a(false, false, true), ca.t.f7189e, null);
        eVarV1.y1(false, false);
        L().a().h().c(wVar, eVarV1);
        return eVarV1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Collection q1(gb.f fVar) {
        Collection collectionD = ((c) N().b()).d(fVar);
        ArrayList arrayList = new ArrayList(z8.u.w(collectionD, 10));
        Iterator it = collectionD.iterator();
        while (it.hasNext()) {
            arrayList.add(Z((xa.r) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Collection r1(gb.f fVar) {
        Set setB1 = b1(fVar);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setB1) {
            f1 f1Var = (f1) obj;
            if (!qa.t0.d(f1Var) && qa.i.l(f1Var) == null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final void s0(List list, ca.l lVar, int i10, xa.r rVar, yb.r0 r0Var, yb.r0 r0Var2) {
        da.h hVarB = da.h.f9348e.b();
        gb.f name = rVar.getName();
        yb.r0 r0VarN = i2.n(r0Var);
        m9.t.d(r0VarN, "makeNotNullable(...)");
        list.add(new fa.u0(lVar, null, i10, hVarB, name, r0VarN, rVar.O(), false, false, r0Var2 != null ? i2.n(r0Var2) : null, L().a().t().a(rVar)));
    }

    private final boolean s1(f1 f1Var) {
        qa.i iVar = qa.i.f16907o;
        gb.f name = f1Var.getName();
        m9.t.d(name, "getName(...)");
        if (!iVar.n(name)) {
            return false;
        }
        gb.f name2 = f1Var.getName();
        m9.t.d(name2, "getName(...)");
        Set setB1 = b1(name2);
        ArrayList arrayList = new ArrayList();
        Iterator it = setB1.iterator();
        while (it.hasNext()) {
            ca.z zVarL = qa.i.l((f1) it.next());
            if (zVarL != null) {
                arrayList.add(zVarL);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (e1(f1Var, (ca.z) it2.next())) {
                return true;
            }
        }
        return false;
    }

    private final void t0(Collection collection, gb.f fVar, Collection collection2, boolean z10) {
        Collection collectionD = ra.a.d(fVar, collection2, collection, R(), L().a().c(), L().a().k().a());
        m9.t.d(collectionD, "resolveOverridesForNonStaticMembers(...)");
        if (!z10) {
            collection.addAll(collectionD);
            return;
        }
        Collection<f1> collection3 = collectionD;
        List listU0 = z8.u.u0(collection, collection3);
        ArrayList arrayList = new ArrayList(z8.u.w(collection3, 10));
        for (f1 f1VarH0 : collection3) {
            f1 f1Var = (f1) qa.t0.j(f1VarH0);
            if (f1Var == null) {
                m9.t.b(f1VarH0);
            } else {
                m9.t.b(f1VarH0);
                f1VarH0 = H0(f1VarH0, f1Var, listU0);
            }
            arrayList.add(f1VarH0);
        }
        collection.addAll(arrayList);
    }

    private final void u0(gb.f fVar, Collection collection, Collection collection2, Collection collection3, l9.l lVar) {
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            f1 f1Var = (f1) it.next();
            ic.a.a(collection3, l1(f1Var, lVar, fVar, collection));
            ic.a.a(collection3, k1(f1Var, lVar, collection));
            ic.a.a(collection3, m1(f1Var, lVar));
        }
    }

    private final void v0(Set set, Collection collection, Set set2, l9.l lVar) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ca.y0 y0Var = (ca.y0) it.next();
            sa.f fVarJ0 = J0(y0Var, lVar);
            if (fVarJ0 != null) {
                collection.add(fVarJ0);
                if (set2 != null) {
                    set2.add(y0Var);
                    return;
                }
                return;
            }
        }
    }

    private final void w0(gb.f fVar, Collection collection) {
        xa.r rVar = (xa.r) z8.u.y0(((c) N().b()).d(fVar));
        if (rVar == null) {
            return;
        }
        collection.add(L0(this, rVar, null, ca.e0.FINAL, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z0(xa.q qVar) {
        m9.t.e(qVar, "it");
        return !qVar.S();
    }

    @Override // ua.t0
    protected void B(Collection collection, gb.f fVar) {
        m9.t.e(collection, "result");
        m9.t.e(fVar, "name");
        Set setB1 = b1(fVar);
        if (!qa.u0.f16995a.k(fVar) && !qa.i.f16907o.n(fVar)) {
            Set set = setB1;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator it = set.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((ca.z) it.next()).x()) {
                        }
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : set) {
                if (f1((f1) obj)) {
                    arrayList.add(obj);
                }
            }
            t0(collection, fVar, arrayList, false);
            return;
        }
        ic.k kVarA = ic.k.f12172r.a();
        Collection collectionD = ra.a.d(fVar, setB1, z8.u.l(), R(), ub.w.f20561a, L().a().k().a());
        m9.t.d(collectionD, "resolveOverridesForNonStaticMembers(...)");
        u0(fVar, collection, collectionD, collection, new a(this));
        u0(fVar, collection, collectionD, kVarA, new b(this));
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : setB1) {
            if (f1((f1) obj2)) {
                arrayList2.add(obj2);
            }
        }
        t0(collection, fVar, z8.u.u0(arrayList2, kVarA), true);
    }

    @Override // ua.t0
    protected void C(gb.f fVar, Collection collection) {
        m9.t.e(fVar, "name");
        m9.t.e(collection, "result");
        if (this.f20409o.s()) {
            w0(fVar, collection);
        }
        Set setD1 = d1(fVar);
        if (setD1.isEmpty()) {
            return;
        }
        ic.k.b bVar = ic.k.f12172r;
        ic.k kVarA = bVar.a();
        ic.k kVarA2 = bVar.a();
        v0(setD1, collection, kVarA, new w(this));
        v0(z8.x0.h(setD1, kVarA), kVarA2, null, new x(this));
        Collection collectionD = ra.a.d(fVar, z8.x0.j(setD1, kVarA2), collection, R(), L().a().c(), L().a().k().a());
        m9.t.d(collectionD, "resolveOverridesForNonStaticMembers(...)");
        collection.addAll(collectionD);
    }

    @Override // ua.t0
    protected Set D(rb.d dVar, l9.l lVar) {
        m9.t.e(dVar, "kindFilter");
        if (this.f20409o.s()) {
            return a();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(((c) N().b()).f());
        Collection collectionC = R().o().c();
        m9.t.d(collectionC, "getSupertypes(...)");
        Iterator it = collectionC.iterator();
        while (it.hasNext()) {
            z8.u.B(linkedHashSet, ((yb.r0) it.next()).u().c());
        }
        return linkedHashSet;
    }

    @Override // ua.t0
    protected ca.b1 O() {
        return kb.i.l(R());
    }

    @Override // ua.t0
    protected boolean V(sa.e eVar) {
        m9.t.e(eVar, "<this>");
        if (this.f20409o.s()) {
            return false;
        }
        return f1(eVar);
    }

    @Override // ua.t0
    protected t0.a Y(xa.r rVar, List list, yb.r0 r0Var, List list2) {
        m9.t.e(rVar, "method");
        m9.t.e(list, "methodTypeParameters");
        m9.t.e(r0Var, "returnType");
        m9.t.e(list2, "valueParameters");
        ra.o.b bVarA = L().a().s().a(rVar, R(), r0Var, null, list2, list);
        m9.t.d(bVarA, "resolvePropagatedSignature(...)");
        yb.r0 r0VarD = bVarA.d();
        m9.t.d(r0VarD, "getReturnType(...)");
        yb.r0 r0VarC = bVarA.c();
        List listF = bVarA.f();
        m9.t.d(listF, "getValueParameters(...)");
        List listE = bVarA.e();
        m9.t.d(listE, "getTypeParameters(...)");
        boolean zG = bVarA.g();
        List listB = bVarA.b();
        m9.t.d(listB, "getErrors(...)");
        return new t0.a(r0VarD, r0VarC, listF, listE, zG, listB);
    }

    public final xb.i a1() {
        return this.f20411q;
    }

    @Override // ua.t0, rb.l, rb.k
    public Collection b(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        n1(fVar, bVar);
        return super.b(fVar, bVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ua.t0
    /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
    public ca.e R() {
        return this.f20408n;
    }

    @Override // ua.t0, rb.l, rb.k
    public Collection d(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        n1(fVar, bVar);
        return super.d(fVar, bVar);
    }

    @Override // rb.l, rb.n
    public ca.h e(gb.f fVar, ka.b bVar) {
        xb.h hVar;
        ca.e eVar;
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        n1(fVar, bVar);
        z zVar = (z) Q();
        return (zVar == null || (hVar = zVar.f20415u) == null || (eVar = (ca.e) hVar.m(fVar)) == null) ? (ca.h) this.f20415u.m(fVar) : eVar;
    }

    public void n1(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        ja.a.a(L().a().l(), bVar, R(), fVar);
    }

    @Override // ua.t0
    public String toString() {
        return "Lazy Java member scope for " + this.f20409o.e();
    }

    @Override // ua.t0
    protected Set v(rb.d dVar, l9.l lVar) {
        m9.t.e(dVar, "kindFilter");
        return z8.x0.j((Set) this.f20412r.b(), ((Map) this.f20414t.b()).keySet());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ua.t0
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public LinkedHashSet x(rb.d dVar, l9.l lVar) {
        m9.t.e(dVar, "kindFilter");
        Collection collectionC = R().o().c();
        m9.t.d(collectionC, "getSupertypes(...)");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = collectionC.iterator();
        while (it.hasNext()) {
            z8.u.B(linkedHashSet, ((yb.r0) it.next()).u().a());
        }
        linkedHashSet.addAll(((c) N().b()).a());
        linkedHashSet.addAll(((c) N().b()).e());
        linkedHashSet.addAll(v(dVar, lVar));
        linkedHashSet.addAll(L().a().w().c(R(), L()));
        return linkedHashSet;
    }

    @Override // ua.t0
    protected void y(Collection collection, gb.f fVar) {
        m9.t.e(collection, "result");
        m9.t.e(fVar, "name");
        if (this.f20409o.u() && ((c) N().b()).c(fVar) != null) {
            Collection collection2 = collection;
            if (collection2.isEmpty()) {
                xa.w wVarC = ((c) N().b()).c(fVar);
                m9.t.b(wVarC);
                collection.add(p1(wVarC));
            } else {
                Iterator it = collection2.iterator();
                while (it.hasNext()) {
                    if (((f1) it.next()).l().isEmpty()) {
                    }
                }
                xa.w wVarC2 = ((c) N().b()).c(fVar);
                m9.t.b(wVarC2);
                collection.add(p1(wVarC2));
            }
        }
        L().a().w().b(R(), fVar, collection, L());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ua.t0
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public ua.b z() {
        return new ua.b(this.f20409o, u.f20397p);
    }

    public /* synthetic */ z(ta.k kVar, ca.e eVar, xa.g gVar, boolean z10, z zVar, int i10, m9.k kVar2) {
        this(kVar, eVar, gVar, z10, (i10 & 16) != 0 ? null : zVar);
    }
}
