package yb;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class z1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f24038f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f0 f24039a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w1 f24040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final xb.f f24041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y8.o f24042d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final xb.g f24043e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00a4  */
        /* JADX WARN: Code duplicated, block: B:57:0x0136  */
        /* JADX WARN: Code duplicated, block: B:88:0x01cf  */
        public final r0 a(r0 r0Var, f2 f2Var, Set set, boolean z10) {
            l2 l2VarF;
            r0 type;
            r0 type2;
            r0 type3;
            m9.t.e(r0Var, "<this>");
            m9.t.e(f2Var, "substitutor");
            l2 l2VarW0 = r0Var.W0();
            if (l2VarW0 instanceof i0) {
                i0 i0Var = (i0) l2VarW0;
                c1 c1VarB1 = i0Var.b1();
                if (!c1VarB1.T0().a().isEmpty() && c1VarB1.T0().d() != null) {
                    List<ca.l1> listA = c1VarB1.T0().a();
                    m9.t.d(listA, "getParameters(...)");
                    ArrayList arrayList = new ArrayList(z8.u.w(listA, 10));
                    for (ca.l1 l1Var : listA) {
                        a2 j1Var = (a2) z8.u.e0(r0Var.R0(), l1Var.getIndex());
                        if (!z10 || j1Var == null || (type3 = j1Var.getType()) == null || dc.d.i(type3)) {
                            boolean z11 = set != null && set.contains(l1Var);
                            if (j1Var == null || z11) {
                                j1Var = new j1(l1Var);
                            } else {
                                d2 d2VarK = f2Var.k();
                                r0 type4 = j1Var.getType();
                                m9.t.d(type4, "getType(...)");
                                if (d2VarK.e(type4) == null) {
                                    j1Var = new j1(l1Var);
                                }
                            }
                        }
                        arrayList.add(j1Var);
                    }
                    c1VarB1 = e2.f(c1VarB1, arrayList, null, 2, null);
                }
                c1 c1VarC1 = i0Var.c1();
                if (!c1VarC1.T0().a().isEmpty() && c1VarC1.T0().d() != null) {
                    List<ca.l1> listA2 = c1VarC1.T0().a();
                    m9.t.d(listA2, "getParameters(...)");
                    ArrayList arrayList2 = new ArrayList(z8.u.w(listA2, 10));
                    for (ca.l1 l1Var2 : listA2) {
                        a2 j1Var2 = (a2) z8.u.e0(r0Var.R0(), l1Var2.getIndex());
                        if (!z10 || j1Var2 == null || (type2 = j1Var2.getType()) == null || dc.d.i(type2)) {
                            boolean z12 = set != null && set.contains(l1Var2);
                            if (j1Var2 == null || z12) {
                                j1Var2 = new j1(l1Var2);
                            } else {
                                d2 d2VarK2 = f2Var.k();
                                r0 type5 = j1Var2.getType();
                                m9.t.d(type5, "getType(...)");
                                if (d2VarK2.e(type5) == null) {
                                    j1Var2 = new j1(l1Var2);
                                }
                            }
                        }
                        arrayList2.add(j1Var2);
                    }
                    c1VarC1 = e2.f(c1VarC1, arrayList2, null, 2, null);
                }
                l2VarF = u0.e(c1VarB1, c1VarC1);
            } else {
                if (!(l2VarW0 instanceof c1)) {
                    throw new y8.t();
                }
                c1 c1Var = (c1) l2VarW0;
                if (c1Var.T0().a().isEmpty() || c1Var.T0().d() == null) {
                    l2VarF = c1Var;
                } else {
                    List<ca.l1> listA3 = c1Var.T0().a();
                    m9.t.d(listA3, "getParameters(...)");
                    ArrayList arrayList3 = new ArrayList(z8.u.w(listA3, 10));
                    for (ca.l1 l1Var3 : listA3) {
                        a2 j1Var3 = (a2) z8.u.e0(r0Var.R0(), l1Var3.getIndex());
                        if (!z10 || j1Var3 == null || (type = j1Var3.getType()) == null || dc.d.i(type)) {
                            boolean z13 = set != null && set.contains(l1Var3);
                            if (j1Var3 == null || z13) {
                                j1Var3 = new j1(l1Var3);
                            } else {
                                d2 d2VarK3 = f2Var.k();
                                r0 type6 = j1Var3.getType();
                                m9.t.d(type6, "getType(...)");
                                if (d2VarK3.e(type6) == null) {
                                    j1Var3 = new j1(l1Var3);
                                }
                            }
                        }
                        arrayList3.add(j1Var3);
                    }
                    l2VarF = e2.f(c1Var, arrayList3, null, 2, null);
                }
            }
            r0 r0VarO = f2Var.o(k2.b(l2VarF, l2VarW0), m2.OUT_VARIANCE);
            m9.t.d(r0VarO, "safeSubstitute(...)");
            return r0VarO;
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ca.l1 f24044a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g0 f24045b;

        public b(ca.l1 l1Var, g0 g0Var) {
            m9.t.e(l1Var, "typeParameter");
            m9.t.e(g0Var, "typeAttr");
            this.f24044a = l1Var;
            this.f24045b = g0Var;
        }

        public final g0 a() {
            return this.f24045b;
        }

        public final ca.l1 b() {
            return this.f24044a;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return m9.t.a(bVar.f24044a, this.f24044a) && m9.t.a(bVar.f24045b, this.f24045b);
        }

        public int hashCode() {
            int iHashCode = this.f24044a.hashCode();
            return iHashCode + (iHashCode * 31) + this.f24045b.hashCode();
        }

        public String toString() {
            return "DataToEraseUpperBound(typeParameter=" + this.f24044a + ", typeAttr=" + this.f24045b + ')';
        }
    }

    public z1(f0 f0Var, w1 w1Var) {
        m9.t.e(f0Var, "projectionComputer");
        m9.t.e(w1Var, "options");
        this.f24039a = f0Var;
        this.f24040b = w1Var;
        xb.f fVar = new xb.f("Type parameter upper bound erasure results");
        this.f24041c = fVar;
        this.f24042d = y8.p.a(new x1(this));
        xb.g gVarE = fVar.e(new y1(this));
        m9.t.d(gVarE, "createMemoizedFunction(...)");
        this.f24043e = gVarE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ac.i c(z1 z1Var) {
        return ac.l.d(ac.k.K0, z1Var.toString());
    }

    private final r0 d(g0 g0Var) {
        r0 r0VarD;
        c1 c1VarA = g0Var.a();
        return (c1VarA == null || (r0VarD = dc.d.D(c1VarA)) == null) ? h() : r0VarD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 f(z1 z1Var, b bVar) {
        return z1Var.g(bVar.b(), bVar.a());
    }

    private final r0 g(ca.l1 l1Var, g0 g0Var) {
        a2 a2VarA;
        Set setC = g0Var.c();
        if (setC != null && setC.contains(l1Var.a())) {
            return d(g0Var);
        }
        c1 c1VarW = l1Var.w();
        m9.t.d(c1VarW, "getDefaultType(...)");
        Set<ca.l1> setL = dc.d.l(c1VarW, setC);
        LinkedHashMap linkedHashMap = new LinkedHashMap(s9.g.e(z8.p0.e(z8.u.w(setL, 10)), 16));
        for (ca.l1 l1Var2 : setL) {
            if (setC == null || !setC.contains(l1Var2)) {
                a2VarA = this.f24039a.a(l1Var2, g0Var, this, e(l1Var2, g0Var.d(l1Var)));
            } else {
                a2VarA = i2.t(l1Var2, g0Var);
                m9.t.d(a2VarA, "makeStarProjection(...)");
            }
            y8.v vVarA = y8.c0.a(l1Var2.o(), a2VarA);
            linkedHashMap.put(vVarA.c(), vVarA.d());
        }
        f2 f2VarH = f2.h(v1.a.e(v1.f24021c, linkedHashMap, false, 2, null));
        m9.t.d(f2VarH, "create(...)");
        List upperBounds = l1Var.getUpperBounds();
        m9.t.d(upperBounds, "getUpperBounds(...)");
        Set setI = i(f2VarH, upperBounds, g0Var);
        if (setI.isEmpty()) {
            return d(g0Var);
        }
        if (!this.f24040b.a()) {
            if (setI.size() == 1) {
                return (r0) z8.u.w0(setI);
            }
            throw new IllegalArgumentException("Should only be one computed upper bound if no need to intersect all bounds");
        }
        List listJ0 = z8.u.J0(setI);
        ArrayList arrayList = new ArrayList(z8.u.w(listJ0, 10));
        Iterator it = listJ0.iterator();
        while (it.hasNext()) {
            arrayList.add(((r0) it.next()).W0());
        }
        return zb.d.a(arrayList);
    }

    private final ac.i h() {
        return (ac.i) this.f24042d.getValue();
    }

    private final Set i(f2 f2Var, List list, g0 g0Var) {
        Set setB = z8.x0.b();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            r0 r0Var = (r0) it.next();
            ca.h hVarD = r0Var.T0().d();
            if (hVarD instanceof ca.e) {
                setB.add(f24038f.a(r0Var, f2Var, g0Var.c(), this.f24040b.b()));
            } else if (hVarD instanceof ca.l1) {
                Set setC = g0Var.c();
                if (setC == null || !setC.contains(hVarD)) {
                    List upperBounds = ((ca.l1) hVarD).getUpperBounds();
                    m9.t.d(upperBounds, "getUpperBounds(...)");
                    setB.addAll(i(f2Var, upperBounds, g0Var));
                } else {
                    setB.add(d(g0Var));
                }
            }
            if (!this.f24040b.a()) {
                break;
            }
        }
        return z8.x0.a(setB);
    }

    public final r0 e(ca.l1 l1Var, g0 g0Var) {
        m9.t.e(l1Var, "typeParameter");
        m9.t.e(g0Var, "typeAttr");
        Object objM = this.f24043e.m(new b(l1Var, g0Var));
        m9.t.d(objM, "invoke(...)");
        return (r0) objM;
    }

    public /* synthetic */ z1(f0 f0Var, w1 w1Var, int i10, m9.k kVar) {
        this(f0Var, (i10 & 2) != 0 ? new w1(false, false) : w1Var);
    }
}
