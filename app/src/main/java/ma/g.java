package ma;

import bb.i;
import bb.l;
import bb.o;
import bb.r;
import bb.t;
import bb.u;
import bb.w;
import bb.x;
import bb.y;
import db.h;
import db.j;
import java.util.Iterator;
import java.util.List;
import la.a0;
import la.b0;
import la.c0;
import la.d0;
import la.e0;
import la.k;
import la.m;
import la.p;
import la.q;
import la.s;
import la.v;
import la.z;
import na.n;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f14463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f14464c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final /* synthetic */ int[] f14465d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final /* synthetic */ int[] f14466e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int[] f14467f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final /* synthetic */ int[] f14468g;

        static {
            int[] iArr = new int[t.c.values().length];
            try {
                iArr[t.c.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[t.c.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[t.c.INV.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f14462a = iArr;
            int[] iArr2 = new int[r.b.c.values().length];
            try {
                iArr2[r.b.c.IN.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[r.b.c.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[r.b.c.INV.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[r.b.c.STAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            f14463b = iArr2;
            int[] iArr3 = new int[w.d.values().length];
            try {
                iArr3[w.d.LANGUAGE_VERSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[w.d.COMPILER_VERSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr3[w.d.API_VERSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            f14464c = iArr3;
            int[] iArr4 = new int[y8.f.values().length];
            try {
                iArr4[y8.f.WARNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr4[y8.f.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr4[y8.f.HIDDEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            f14465d = iArr4;
            int[] iArr5 = new int[bb.g.d.values().length];
            try {
                iArr5[bb.g.d.RETURNS_CONSTANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr5[bb.g.d.CALLS.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr5[bb.g.d.RETURNS_NOT_NULL.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            f14466e = iArr5;
            int[] iArr6 = new int[bb.g.e.values().length];
            try {
                iArr6[bb.g.e.AT_MOST_ONCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr6[bb.g.e.EXACTLY_ONCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr6[bb.g.e.AT_LEAST_ONCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused19) {
            }
            f14467f = iArr6;
            int[] iArr7 = new int[i.c.values().length];
            try {
                iArr7[i.c.TRUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr7[i.c.FALSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr7[i.c.NULL.ordinal()] = 3;
            } catch (NoSuchFieldError unused22) {
            }
            f14468g = iArr7;
        }
    }

    public static final int a(int i10) {
        Boolean boolD = db.b.f9414c.d(i10);
        m9.t.d(boolD, "get(...)");
        return db.b.b(boolD.booleanValue(), (y) db.b.f9415d.d(i10), (l) db.b.f9416e.d(i10), false, false, false);
    }

    public static final int b(o oVar) {
        m9.t.e(oVar, "<this>");
        return oVar.c1() ? oVar.L0() : a(oVar.H0());
    }

    public static final int c(o oVar) {
        m9.t.e(oVar, "<this>");
        return oVar.j1() ? oVar.V0() : a(oVar.H0());
    }

    private static final int d(r rVar) {
        boolean zD0 = rVar.d0();
        return (zD0 ? 1 : 0) + (rVar.Z() << 1);
    }

    private static final int e(t tVar) {
        return tVar.O() ? 1 : 0;
    }

    private static final z f(v vVar) {
        z zVar = new z(0, "_");
        zVar.e(vVar);
        return zVar;
    }

    private static final r g(bb.c cVar, e eVar) {
        r rVarI = db.g.i(cVar, eVar.g());
        if (rVarI != null) {
            return rVarI;
        }
        if (!cVar.j1()) {
            return null;
        }
        List listR0 = cVar.R0();
        m9.t.d(listR0, "getPropertyList(...)");
        Iterator it = listR0.iterator();
        boolean z10 = false;
        Object obj = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z10) {
                    break;
                }
                break;
            }
            Object next = it.next();
            o oVar = (o) next;
            m9.t.b(oVar);
            if (db.g.m(oVar, eVar.g()) == null && m9.t.a(eVar.b(oVar.M0()), eVar.b(cVar.L0()))) {
                if (!z10) {
                    z10 = true;
                    obj = next;
                }
            }
            obj = null;
            break;
        }
        o oVar2 = (o) obj;
        if (oVar2 != null) {
            return db.g.o(oVar2, eVar.g());
        }
        return null;
    }

    private static final c0 h(int i10, e eVar) {
        e0 e0Var;
        d0 d0Var;
        db.i.b bVarE;
        c0 c0Var = new c0();
        db.i iVarA = db.i.f9450f.a(i10, eVar.e(), eVar.h());
        if (iVarA == null && !eVar.d()) {
            throw new la.c("No VersionRequirement with the given id in the table", null, 2, null);
        }
        w.d dVarB = iVarA != null ? iVarA.b() : null;
        int i11 = dVarB == null ? -1 : a.f14464c[dVarB.ordinal()];
        if (i11 == -1) {
            e0Var = e0.UNKNOWN;
        } else if (i11 == 1) {
            e0Var = e0.LANGUAGE_VERSION;
        } else if (i11 == 2) {
            e0Var = e0.COMPILER_VERSION;
        } else {
            if (i11 != 3) {
                throw new y8.t();
            }
            e0Var = e0.API_VERSION;
        }
        y8.f fVarC = iVarA != null ? iVarA.c() : null;
        int i12 = fVarC == null ? -1 : a.f14465d[fVarC.ordinal()];
        if (i12 == -1) {
            d0Var = d0.HIDDEN;
        } else if (i12 == 1) {
            d0Var = d0.WARNING;
        } else if (i12 != 2) {
            if (i12 != 3) {
                throw new y8.t();
            }
            d0Var = d0.HIDDEN;
        } else {
            d0Var = d0.ERROR;
        }
        c0Var.e(e0Var);
        c0Var.f(d0Var);
        c0Var.d(iVarA != null ? iVarA.a() : null);
        c0Var.g(iVarA != null ? iVarA.d() : null);
        if (iVarA == null || (bVarE = iVarA.e()) == null) {
            bVarE = db.i.b.f9458e;
        }
        c0Var.h(new b0(bVarE.b(), bVarE.c(), bVarE.d()));
        return c0Var;
    }

    public static final la.g i(bb.c cVar, db.d dVar, boolean z10, List list) {
        m9.t.e(cVar, "<this>");
        m9.t.e(dVar, "strings");
        m9.t.e(list, "contextExtensions");
        la.g gVar = new la.g();
        u uVarD1 = cVar.d1();
        m9.t.d(uVarD1, "getTypeTable(...)");
        h hVar = new h(uVarD1);
        j.a aVar = j.f9462b;
        x xVarF1 = cVar.f1();
        m9.t.d(xVarF1, "getVersionRequirementTable(...)");
        e eVar = new e(dVar, hVar, aVar.a(xVarF1), z10, null, list, 16, null);
        List listC1 = cVar.c1();
        m9.t.d(listC1, "getTypeParameterList(...)");
        e eVarI = eVar.i(listC1);
        gVar.s(cVar.G0());
        gVar.v(eVarI.a(cVar.H0()));
        List<t> listC2 = cVar.c1();
        m9.t.d(listC2, "getTypeParameterList(...)");
        List listP = gVar.p();
        for (t tVar : listC2) {
            m9.t.b(tVar);
            listP.add(t(tVar, eVarI));
        }
        List listP2 = db.g.p(cVar, eVarI.g());
        List listO = gVar.o();
        Iterator it = listP2.iterator();
        while (it.hasNext()) {
            listO.add(r((r) it.next(), eVarI));
        }
        List<bb.e> listW0 = cVar.w0();
        m9.t.d(listW0, "getConstructorList(...)");
        List listE = gVar.e();
        for (bb.e eVar2 : listW0) {
            m9.t.b(eVar2);
            listE.add(k(eVar2, eVarI));
        }
        List listK0 = cVar.K0();
        m9.t.d(listK0, "getFunctionList(...)");
        List listR0 = cVar.R0();
        m9.t.d(listR0, "getPropertyList(...)");
        List listZ0 = cVar.Z0();
        m9.t.d(listZ0, "getTypeAliasList(...)");
        v(gVar, listK0, listR0, listZ0, eVarI);
        if (cVar.g1()) {
            gVar.r(eVarI.b(cVar.r0()));
        }
        List<Integer> listO0 = cVar.O0();
        m9.t.d(listO0, "getNestedClassNameList(...)");
        List listM = gVar.m();
        for (Integer num : listO0) {
            m9.t.b(num);
            listM.add(eVarI.b(num.intValue()));
        }
        Iterator it2 = cVar.F0().iterator();
        while (true) {
            if (!it2.hasNext()) {
                List<Integer> listS0 = cVar.S0();
                m9.t.d(listS0, "getSealedSubclassFqNameList(...)");
                List listN = gVar.n();
                for (Integer num2 : listS0) {
                    m9.t.b(num2);
                    listN.add(eVarI.a(num2.intValue()));
                }
                if (cVar.j1()) {
                    gVar.t(eVarI.b(cVar.L0()));
                }
                r rVarG = g(cVar, eVarI);
                gVar.u(rVarG != null ? r(rVarG, eVarI) : null);
                List listB = db.g.b(cVar, eVarI.g());
                List listF = gVar.f();
                Iterator it3 = listB.iterator();
                while (it3.hasNext()) {
                    listF.add(r((r) it3.next(), eVarI));
                }
                List<Integer> listE1 = cVar.e1();
                m9.t.d(listE1, "getVersionRequirementList(...)");
                List listQ = gVar.q();
                for (Integer num3 : listE1) {
                    m9.t.b(num3);
                    listQ.add(h(num3.intValue(), eVarI));
                }
                Iterator it4 = eVarI.c().iterator();
                while (it4.hasNext()) {
                    ((n) it4.next()).f(gVar, cVar, eVarI);
                }
                return gVar;
            }
            bb.h hVar2 = (bb.h) it2.next();
            if (!hVar2.L()) {
                throw new la.c("No name for EnumEntry", null, 2, null);
            }
            gVar.g().add(eVarI.b(hVar2.K()));
            List listK = gVar.k();
            m9.t.b(hVar2);
            listK.add(o(hVar2, eVarI));
        }
    }

    public static /* synthetic */ la.g j(bb.c cVar, db.d dVar, boolean z10, List list, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            list = z8.u.l();
        }
        return i(cVar, dVar, z10, list);
    }

    private static final la.j k(bb.e eVar, e eVar2) {
        la.j jVar = new la.j(eVar.S());
        List<bb.v> listV = eVar.V();
        m9.t.d(listV, "getValueParameterList(...)");
        List listD = jVar.d();
        for (bb.v vVar : listV) {
            m9.t.b(vVar);
            listD.add(u(vVar, eVar2));
        }
        List<Integer> listW = eVar.W();
        m9.t.d(listW, "getVersionRequirementList(...)");
        List listE = jVar.e();
        for (Integer num : listW) {
            m9.t.b(num);
            listE.add(h(num.intValue(), eVar2));
        }
        Iterator it = eVar2.c().iterator();
        while (it.hasNext()) {
            ((n) it.next()).a(jVar, eVar, eVar2);
        }
        return jVar;
    }

    private static final k l(bb.__NativeAlias_f_9a900f fVar, e eVar) {
        p pVar;
        la.o oVar;
        k kVar = new k();
        for (bb.g gVar : (java.lang.Iterable<bb.g>) fVar.x()) {
            if (gVar.J()) {
                bb.g.d dVarF = gVar.F();
                if (dVarF == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                int i10 = a.f14466e[dVarF.ordinal()];
                if (i10 == 1) {
                    pVar = p.RETURNS_CONSTANT;
                } else if (i10 == 2) {
                    pVar = p.CALLS;
                } else {
                    if (i10 != 3) {
                        throw new y8.t();
                    }
                    pVar = p.RETURNS_NOT_NULL;
                }
                if (gVar.K()) {
                    bb.g.e eVarG = gVar.G();
                    if (eVarG == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    int i11 = a.f14467f[eVarG.ordinal()];
                    if (i11 == 1) {
                        oVar = la.o.AT_MOST_ONCE;
                    } else if (i11 == 2) {
                        oVar = la.o.EXACTLY_ONCE;
                    } else {
                        if (i11 != 3) {
                            throw new y8.t();
                        }
                        oVar = la.o.AT_LEAST_ONCE;
                    }
                } else {
                    oVar = null;
                }
                List listA = kVar.a();
                m9.t.b(gVar);
                listA.add(m(gVar, pVar, oVar, eVar));
            }
        }
        return kVar;
    }

    private static final m m(bb.g gVar, p pVar, la.o oVar, e eVar) {
        m mVar = new m(pVar, oVar);
        List<i> listE = gVar.E();
        m9.t.d(listE, "getEffectConstructorArgumentList(...)");
        List listA = mVar.a();
        for (i iVar : listE) {
            m9.t.b(iVar);
            listA.add(n(iVar, eVar));
        }
        if (gVar.H()) {
            i iVarZ = gVar.z();
            m9.t.d(iVarZ, "getConclusionOfConditionalEffect(...)");
            mVar.b(n(iVarZ, eVar));
        }
        return mVar;
    }

    private static final la.n n(i iVar, e eVar) {
        Boolean bool;
        la.n nVar = new la.n();
        nVar.e(iVar.H());
        nVar.g(iVar.S() ? Integer.valueOf(iVar.N()) : null);
        if (iVar.O()) {
            i.c cVarF = iVar.F();
            if (cVarF == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            int i10 = a.f14468g[cVarF.ordinal()];
            if (i10 == 1) {
                bool = Boolean.TRUE;
            } else if (i10 == 2) {
                bool = Boolean.FALSE;
            } else {
                if (i10 != 3) {
                    throw new y8.t();
                }
                bool = null;
            }
            nVar.d(new la.i(bool));
        }
        r rVarJ = db.g.j(iVar, eVar.g());
        nVar.f(rVarJ != null ? r(rVarJ, eVar) : null);
        List<i> listE = iVar.E();
        m9.t.d(listE, "getAndArgumentList(...)");
        List listA = nVar.a();
        for (i iVar2 : listE) {
            m9.t.b(iVar2);
            listA.add(n(iVar2, eVar));
        }
        List<i> listM = iVar.M();
        m9.t.d(listM, "getOrArgumentList(...)");
        List listC = nVar.c();
        for (i iVar3 : listM) {
            m9.t.b(iVar3);
            listC.add(n(iVar3, eVar));
        }
        return nVar;
    }

    private static final q o(bb.h hVar, e eVar) {
        q qVar = new q(eVar.b(hVar.K()));
        Iterator it = eVar.c().iterator();
        while (it.hasNext()) {
            ((n) it.next()).i(qVar, hVar, eVar);
        }
        return qVar;
    }

    private static final s p(bb.j jVar, e eVar) {
        s sVar = new s(jVar.v0(), eVar.b(jVar.w0()));
        List listE0 = jVar.E0();
        m9.t.d(listE0, "getTypeParameterList(...)");
        e eVarI = eVar.i(listE0);
        List<t> listE1 = jVar.E0();
        m9.t.d(listE1, "getTypeParameterList(...)");
        List listF = sVar.f();
        for (t tVar : listE1) {
            m9.t.b(tVar);
            listF.add(t(tVar, eVarI));
        }
        r rVarL = db.g.l(jVar, eVarI.g());
        sVar.k(rVarL != null ? r(rVarL, eVarI) : null);
        List<bb.v> listK0 = jVar.k0();
        m9.t.d(listK0, "getContextParameterList(...)");
        List listB = sVar.b();
        for (bb.v vVar : listK0) {
            m9.t.b(vVar);
            listB.add(u(vVar, eVarI));
        }
        if (jVar.k0().isEmpty()) {
            List listO0 = jVar.o0();
            m9.t.d(listO0, "getContextReceiverTypeList(...)");
            if (!listO0.isEmpty()) {
                List listC = db.g.c(jVar, eVarI.g());
                List listB2 = sVar.b();
                Iterator it = listC.iterator();
                while (it.hasNext()) {
                    listB2.add(f(r((r) it.next(), eVarI)));
                }
            }
        }
        List<bb.v> listI0 = jVar.I0();
        m9.t.d(listI0, "getValueParameterList(...)");
        List listG = sVar.g();
        for (bb.v vVar2 : listI0) {
            m9.t.b(vVar2);
            listG.add(u(vVar2, eVarI));
        }
        sVar.l(r(db.g.n(jVar, eVarI.g()), eVarI));
        if (jVar.K0()) {
            bb.__NativeAlias_f_9a900f fVarP0 = jVar.p0();
            m9.t.d(fVarP0, "getContract(...)");
            sVar.i(l(fVarP0, eVarI));
        }
        List<Integer> listJ0 = jVar.J0();
        m9.t.d(listJ0, "getVersionRequirementList(...)");
        List listH = sVar.h();
        for (Integer num : listJ0) {
            m9.t.b(num);
            listH.add(h(num.intValue(), eVarI));
        }
        Iterator it2 = eVarI.c().iterator();
        while (it2.hasNext()) {
            ((n) it2.next()).l(sVar, jVar, eVarI);
        }
        return sVar;
    }

    public static final la.t q(o oVar, e eVar) {
        m9.t.e(oVar, "<this>");
        m9.t.e(eVar, "outer");
        la.t tVar = new la.t(oVar.H0(), eVar.b(oVar.M0()), b(oVar), c(oVar));
        List listZ0 = oVar.Z0();
        m9.t.d(listZ0, "getTypeParameterList(...)");
        e eVarI = eVar.i(listZ0);
        List<t> listZ1 = oVar.Z0();
        m9.t.d(listZ1, "getTypeParameterList(...)");
        List listJ = tVar.j();
        for (t tVar2 : listZ1) {
            m9.t.b(tVar2);
            listJ.add(t(tVar2, eVarI));
        }
        r rVarM = db.g.m(oVar, eVarI.g());
        tVar.n(rVarM != null ? r(rVarM, eVarI) : null);
        List<bb.v> listU0 = oVar.u0();
        m9.t.d(listU0, "getContextParameterList(...)");
        List listC = tVar.c();
        for (bb.v vVar : listU0) {
            m9.t.b(vVar);
            listC.add(u(vVar, eVarI));
        }
        if (oVar.u0().isEmpty()) {
            List listY0 = oVar.y0();
            m9.t.d(listY0, "getContextReceiverTypeList(...)");
            if (!listY0.isEmpty()) {
                List listD = db.g.d(oVar, eVarI.g());
                List listC2 = tVar.c();
                Iterator it = listD.iterator();
                while (it.hasNext()) {
                    listC2.add(f(r((r) it.next(), eVarI)));
                }
            }
        }
        if (oVar.k1()) {
            bb.v vVarW0 = oVar.W0();
            m9.t.d(vVarW0, "getSetterValueParameter(...)");
            tVar.p(u(vVarW0, eVarI));
        }
        tVar.o(r(db.g.o(oVar, eVarI.g()), eVarI));
        List<Integer> listA1 = oVar.a1();
        m9.t.d(listA1, "getVersionRequirementList(...)");
        List listK = tVar.k();
        for (Integer num : listA1) {
            m9.t.b(num);
            listK.add(h(num.intValue(), eVarI));
        }
        Iterator it2 = eVarI.c().iterator();
        while (it2.hasNext()) {
            ((n) it2.next()).o(tVar, oVar, eVarI);
        }
        return tVar;
    }

    private static final v r(r rVar, e eVar) {
        la.h cVar;
        v vVarR;
        a0 a0Var;
        v vVar = new v(d(rVar));
        la.r rVar2 = null;
        rVar2 = null;
        if (rVar.l0()) {
            cVar = new la.h.a(eVar.a(rVar.W()));
        } else if (rVar.t0()) {
            cVar = new la.h.b(eVar.a(rVar.g0()));
        } else if (rVar.u0()) {
            cVar = new la.h.c(rVar.h0());
        } else {
            if (!rVar.v0()) {
                throw new la.c("No classifier (class, type alias or type parameter) recorded for Type", null, 2, null);
            }
            Integer numF = eVar.f(rVar.i0());
            if (numF == null) {
                throw new la.c("No type parameter id for " + eVar.b(rVar.i0()), null, 2, null);
            }
            cVar = new la.h.c(numF.intValue());
        }
        vVar.f(cVar);
        for (r.b bVar : (java.lang.Iterable<r.b>) rVar.V()) {
            r.b.c cVarX = bVar.x();
            if (cVarX == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            int i10 = a.f14463b[cVarX.ordinal()];
            if (i10 == 1) {
                a0Var = a0.IN;
            } else if (i10 == 2) {
                a0Var = a0.OUT;
            } else if (i10 == 3) {
                a0Var = a0.INVARIANT;
            } else {
                if (i10 != 4) {
                    throw new y8.t();
                }
                a0Var = null;
            }
            if (a0Var != null) {
                m9.t.b(bVar);
                r rVarQ = db.g.q(bVar, eVar.g());
                if (rVarQ == null) {
                    throw new la.c("No type argument for non-STAR projection in Type", null, 2, null);
                }
                vVar.a().add(new la.y(a0Var, r(rVarQ, eVar)));
            } else {
                vVar.a().add(la.y.f14135d);
            }
        }
        r rVarA = db.g.a(rVar, eVar.g());
        vVar.e(rVarA != null ? r(rVarA, eVar) : null);
        r rVarK = db.g.k(rVar, eVar.g());
        vVar.i(rVarK != null ? r(rVarK, eVar) : null);
        r rVarF = db.g.f(rVar, eVar.g());
        if (rVarF != null && (vVarR = r(rVarF, eVar)) != null) {
            rVar2 = new la.r(vVarR, rVar.n0() ? eVar.b(rVar.a0()) : null);
        }
        vVar.h(rVar2);
        Iterator it = eVar.c().iterator();
        while (it.hasNext()) {
            ((n) it.next()).h(vVar, rVar, eVar);
        }
        return vVar;
    }

    private static final la.w s(bb.s sVar, e eVar) {
        la.w wVar = new la.w(sVar.Z(), eVar.b(sVar.a0()));
        List listD0 = sVar.d0();
        m9.t.d(listD0, "getTypeParameterList(...)");
        e eVarI = eVar.i(listD0);
        List<t> listD1 = sVar.d0();
        m9.t.d(listD1, "getTypeParameterList(...)");
        List listC = wVar.c();
        for (t tVar : listD1) {
            m9.t.b(tVar);
            listC.add(t(tVar, eVarI));
        }
        wVar.g(r(db.g.s(sVar, eVarI.g()), eVarI));
        wVar.e(r(db.g.e(sVar, eVarI.g()), eVarI));
        List<bb.b> listS = sVar.S();
        m9.t.d(listS, "getAnnotationList(...)");
        List listA = wVar.a();
        for (bb.b bVar : listS) {
            m9.t.b(bVar);
            listA.add(f.b(bVar, eVarI.e()));
        }
        List<Integer> listG0 = sVar.g0();
        m9.t.d(listG0, "getVersionRequirementList(...)");
        List listD = wVar.d();
        for (Integer num : listG0) {
            m9.t.b(num);
            listD.add(h(num.intValue(), eVarI));
        }
        Iterator it = eVarI.c().iterator();
        while (it.hasNext()) {
            ((n) it.next()).g(wVar, sVar, eVarI);
        }
        return wVar;
    }

    private static final la.x t(t tVar, e eVar) {
        a0 a0Var;
        t.c cVarT = tVar.T();
        if (cVarT == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        int i10 = a.f14462a[cVarT.ordinal()];
        if (i10 == 1) {
            a0Var = a0.IN;
        } else if (i10 == 2) {
            a0Var = a0.OUT;
        } else {
            if (i10 != 3) {
                throw new y8.t();
            }
            a0Var = a0.INVARIANT;
        }
        la.x xVar = new la.x(e(tVar), eVar.b(tVar.N()), tVar.M(), a0Var);
        List listT = db.g.t(tVar, eVar.g());
        List listC = xVar.c();
        Iterator it = listT.iterator();
        while (it.hasNext()) {
            listC.add(r((r) it.next(), eVar));
        }
        Iterator it2 = eVar.c().iterator();
        while (it2.hasNext()) {
            ((n) it2.next()).q(xVar, tVar, eVar);
        }
        return xVar;
    }

    private static final z u(bb.v vVar, e eVar) {
        z zVar = new z(vVar.R(), eVar.b(vVar.S()));
        zVar.e(r(db.g.r(vVar, eVar.g()), eVar));
        r rVarU = db.g.u(vVar, eVar.g());
        zVar.f(rVarU != null ? r(rVarU, eVar) : null);
        if (vVar.X()) {
            bb.b.C0104b.c cVarO = vVar.O();
            m9.t.d(cVarO, "getAnnotationParameterDefaultValue(...)");
            zVar.c(f.c(cVarO, eVar.e()));
        }
        Iterator it = eVar.c().iterator();
        while (it.hasNext()) {
            ((n) it.next()).m(zVar, vVar, eVar);
        }
        return zVar;
    }

    private static final void v(la.l lVar, List list, List list2, List list3, e eVar) {
        List listB = lVar.b();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            listB.add(p((bb.j) it.next(), eVar));
        }
        List listA = lVar.a();
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            listA.add(q((o) it2.next(), eVar));
        }
        List listC = lVar.c();
        Iterator it3 = list3.iterator();
        while (it3.hasNext()) {
            listC.add(s((bb.s) it3.next(), eVar));
        }
    }
}
