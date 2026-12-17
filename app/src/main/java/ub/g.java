package ub;

import ca.g1;
import ca.s1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import yb.c1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ca.h0 f20448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ca.m0 f20449b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20450a;

        static {
            int[] iArr = new int[bb.b.C0104b.c.EnumC0107c.values().length];
            try {
                iArr[bb.b.C0104b.c.EnumC0107c.BYTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[bb.b.C0104b.c.EnumC0107c.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[bb.b.C0104b.c.EnumC0107c.SHORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[bb.b.C0104b.c.EnumC0107c.INT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[bb.b.C0104b.c.EnumC0107c.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[bb.b.C0104b.c.EnumC0107c.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[bb.b.C0104b.c.EnumC0107c.DOUBLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[bb.b.C0104b.c.EnumC0107c.BOOLEAN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[bb.b.C0104b.c.EnumC0107c.STRING.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[bb.b.C0104b.c.EnumC0107c.CLASS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[bb.b.C0104b.c.EnumC0107c.ENUM.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[bb.b.C0104b.c.EnumC0107c.ANNOTATION.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[bb.b.C0104b.c.EnumC0107c.ARRAY.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            f20450a = iArr;
        }
    }

    public g(ca.h0 h0Var, ca.m0 m0Var) {
        m9.t.e(h0Var, "module");
        m9.t.e(m0Var, "notFoundClasses");
        this.f20448a = h0Var;
        this.f20449b = m0Var;
    }

    private final boolean b(mb.g gVar, yb.r0 r0Var, bb.b.C0104b.c cVar) {
        bb.b.C0104b.c.EnumC0107c enumC0107cS = cVar.S();
        int i10 = enumC0107cS == null ? -1 : a.f20450a[enumC0107cS.ordinal()];
        if (i10 == 10) {
            ca.h hVarD = r0Var.T0().d();
            ca.e eVar = hVarD instanceof ca.e ? (ca.e) hVarD : null;
            return eVar == null || z9.i.m0(eVar);
        }
        if (i10 != 13) {
            return m9.t.a(gVar.a(this.f20448a), r0Var);
        }
        if (!(gVar instanceof mb.b) || ((List) ((mb.b) gVar).b()).size() != cVar.J().size()) {
            throw new IllegalStateException(("Deserialized ArrayValue should have the same number of elements as the original array value: " + gVar).toString());
        }
        yb.r0 r0VarL = c().l(r0Var);
        if (r0VarL == null) {
            return false;
        }
        mb.b bVar = (mb.b) gVar;
        Iterable iterableM = z8.u.m((Collection) bVar.b());
        if ((iterableM instanceof Collection) && ((Collection) iterableM).isEmpty()) {
            return true;
        }
        Iterator it = iterableM.iterator();
        while (it.hasNext()) {
            int iNextInt = ((z8.o0) it).nextInt();
            mb.g gVar2 = (mb.g) ((List) bVar.b()).get(iNextInt);
            bb.b.C0104b.c cVarH = cVar.H(iNextInt);
            m9.t.d(cVarH, "getArrayElement(...)");
            if (!b(gVar2, r0VarL, cVarH)) {
                return false;
            }
        }
        return true;
    }

    private final z9.i c() {
        return this.f20448a.i();
    }

    private final y8.v d(bb.b.C0104b c0104b, Map map, db.d dVar) {
        s1 s1Var = (s1) map.get(m0.b(dVar, c0104b.w()));
        if (s1Var == null) {
            return null;
        }
        gb.f fVarB = m0.b(dVar, c0104b.w());
        yb.r0 type = s1Var.getType();
        m9.t.d(type, "getType(...)");
        bb.b.C0104b.c cVarX = c0104b.x();
        m9.t.d(cVarX, "getValue(...)");
        return new y8.v(fVarB, g(type, cVarX, dVar));
    }

    private final ca.e e(gb.b bVar) {
        return ca.y.d(this.f20448a, bVar, this.f20449b);
    }

    private final mb.g g(yb.r0 r0Var, bb.b.C0104b.c cVar, db.d dVar) {
        mb.g gVarF = f(r0Var, cVar, dVar);
        if (!b(gVarF, r0Var, cVar)) {
            gVarF = null;
        }
        if (gVarF != null) {
            return gVarF;
        }
        return mb.l.f14477b.a("Unexpected argument value: actual type " + cVar.S() + " != expected type " + r0Var);
    }

    public final da.c a(bb.b bVar, db.d dVar) {
        m9.t.e(bVar, "proto");
        m9.t.e(dVar, "nameResolver");
        ca.e eVarE = e(m0.a(dVar, bVar.A()));
        Map mapI = z8.p0.i();
        if (bVar.x() != 0 && !ac.l.m(eVarE) && kb.i.t(eVarE)) {
            Collection collectionR = eVarE.r();
            m9.t.d(collectionR, "getConstructors(...)");
            ca.d dVar2 = (ca.d) z8.u.y0(collectionR);
            if (dVar2 != null) {
                List listL = dVar2.l();
                m9.t.d(listL, "getValueParameters(...)");
                LinkedHashMap linkedHashMap = new LinkedHashMap(s9.g.e(z8.p0.e(z8.u.w(listL, 10)), 16));
                for (Object obj : listL) {
                    linkedHashMap.put(((s1) obj).getName(), obj);
                }
                List<bb.b.C0104b> listY = bVar.y();
                m9.t.d(listY, "getArgumentList(...)");
                ArrayList arrayList = new ArrayList();
                for (bb.b.C0104b c0104b : listY) {
                    m9.t.b(c0104b);
                    y8.v vVarD = d(c0104b, linkedHashMap, dVar);
                    if (vVarD != null) {
                        arrayList.add(vVarD);
                    }
                }
                mapI = z8.p0.r(arrayList);
            }
        }
        return new da.d(eVarE.w(), mapI, g1.f7161a);
    }

    public final mb.g f(yb.r0 r0Var, bb.b.C0104b.c cVar, db.d dVar) {
        m9.t.e(r0Var, "expectedType");
        m9.t.e(cVar, "value");
        m9.t.e(dVar, "nameResolver");
        Boolean boolD = db.b.S.d(cVar.O());
        m9.t.d(boolD, "get(...)");
        boolean zBooleanValue = boolD.booleanValue();
        bb.b.C0104b.c.EnumC0107c enumC0107cS = cVar.S();
        switch (enumC0107cS == null ? -1 : a.f20450a[enumC0107cS.ordinal()]) {
            case 1:
                byte bQ = (byte) cVar.Q();
                return zBooleanValue ? new mb.a0(bQ) : new mb.d(bQ);
            case 2:
                return new mb.e((char) cVar.Q());
            case 3:
                short sQ = (short) cVar.Q();
                return zBooleanValue ? new mb.d0(sQ) : new mb.w(sQ);
            case 4:
                int iQ = (int) cVar.Q();
                return zBooleanValue ? new mb.b0(iQ) : new mb.n(iQ);
            case 5:
                long jQ = cVar.Q();
                return zBooleanValue ? new mb.c0(jQ) : new mb.t(jQ);
            case 6:
                return new mb.m(cVar.P());
            case 7:
                return new mb.j(cVar.M());
            case 8:
                return new mb.c(cVar.Q() != 0);
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                return new mb.x(dVar.getString(cVar.R()));
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                return new mb.s(m0.a(dVar, cVar.K()), cVar.G());
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                return new mb.k(m0.a(dVar, cVar.K()), m0.b(dVar, cVar.N()));
            case 12:
                bb.b bVarF = cVar.F();
                m9.t.d(bVarF, "getAnnotation(...)");
                return new mb.a(a(bVarF, dVar));
            case 13:
                mb.i iVar = mb.i.f14474a;
                List<bb.b.C0104b.c> listJ = cVar.J();
                m9.t.d(listJ, "getArrayElementList(...)");
                ArrayList arrayList = new ArrayList(z8.u.w(listJ, 10));
                for (bb.b.C0104b.c cVar2 : listJ) {
                    c1 c1VarI = c().i();
                    m9.t.d(c1VarI, "getAnyType(...)");
                    m9.t.b(cVar2);
                    arrayList.add(f(c1VarI, cVar2, dVar));
                }
                return iVar.c(arrayList, r0Var);
            default:
                throw new IllegalStateException(("Unsupported annotation argument type: " + cVar.S() + " (expected " + r0Var + ')').toString());
        }
    }
}
