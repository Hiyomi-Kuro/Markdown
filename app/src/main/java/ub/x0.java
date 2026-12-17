package ub;

import ca.k1;
import ca.l1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import yb.a2;
import yb.c1;
import yb.c2;
import yb.g1;
import yb.h1;
import yb.j1;
import yb.m2;
import yb.p1;
import yb.q1;
import yb.u1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f20564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x0 f20565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f20566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f20567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l9.l f20568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l9.l f20569f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Map f20570g;

    public x0(p pVar, x0 x0Var, List list, String str, String str2) {
        Map linkedHashMap;
        m9.t.e(pVar, "c");
        m9.t.e(list, "typeParameterProtos");
        m9.t.e(str, "debugName");
        m9.t.e(str2, "containerPresentableName");
        this.f20564a = pVar;
        this.f20565b = x0Var;
        this.f20566c = str;
        this.f20567d = str2;
        this.f20568e = pVar.h().a(new s0(this));
        this.f20569f = pVar.h().a(new t0(this));
        if (list.isEmpty()) {
            linkedHashMap = z8.p0.i();
        } else {
            linkedHashMap = new LinkedHashMap();
            Iterator it = list.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                bb.t tVar = (bb.t) it.next();
                linkedHashMap.put(Integer.valueOf(tVar.M()), new wb.r0(this.f20564a, tVar, i10));
                i10++;
            }
        }
        this.f20570g = linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int A(bb.r rVar) {
        m9.t.e(rVar, "it");
        return rVar.U();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ca.h f(x0 x0Var, int i10) {
        return x0Var.g(i10);
    }

    private final ca.h g(int i10) {
        gb.b bVarA = m0.a(this.f20564a.g(), i10);
        return bVarA.i() ? this.f20564a.c().b(bVarA) : ca.y.c(this.f20564a.c().q(), bVarA);
    }

    private final c1 h(int i10) {
        if (m0.a(this.f20564a.g(), i10).i()) {
            return this.f20564a.c().o().a();
        }
        return null;
    }

    private final ca.h i(int i10) {
        gb.b bVarA = m0.a(this.f20564a.g(), i10);
        if (bVarA.i()) {
            return null;
        }
        return ca.y.f(this.f20564a.c().q(), bVarA);
    }

    private final c1 j(yb.r0 r0Var, yb.r0 r0Var2) {
        z9.i iVarN = dc.d.n(r0Var);
        da.h annotations = r0Var.getAnnotations();
        yb.r0 r0VarK = z9.h.k(r0Var);
        List listE = z9.h.e(r0Var);
        List listY = z8.u.Y(z9.h.m(r0Var), 1);
        ArrayList arrayList = new ArrayList(z8.u.w(listY, 10));
        Iterator it = listY.iterator();
        while (it.hasNext()) {
            arrayList.add(((a2) it.next()).getType());
        }
        return z9.h.b(iVarN, annotations, r0VarK, listE, arrayList, null, r0Var2, true).a1(r0Var.U0());
    }

    private final c1 k(q1 q1Var, u1 u1Var, List list, boolean z10) {
        List list2;
        c1 c1VarL;
        int size;
        int size2 = u1Var.a().size() - list.size();
        if (size2 != 0) {
            c1VarL = null;
            if (size2 == 1 && (size = list.size() - 1) >= 0) {
                u1 u1VarO = u1Var.i().Y(size).o();
                m9.t.d(u1VarO, "getTypeConstructor(...)");
                list2 = list;
                c1VarL = yb.u0.k(q1Var, u1VarO, list2, z10, null, 16, null);
            } else {
                list2 = list;
            }
        } else {
            list2 = list;
            c1VarL = l(q1Var, u1Var, list2, z10);
        }
        return c1VarL == null ? ac.l.f983a.f(ac.k.f949d0, list2, u1Var, new String[0]) : c1VarL;
    }

    private final c1 l(q1 q1Var, u1 u1Var, List list, boolean z10) {
        c1 c1VarK = yb.u0.k(q1Var, u1Var, list, z10, null, 16, null);
        if (z9.h.q(c1VarK)) {
            return t(c1VarK);
        }
        return null;
    }

    private final l1 n(int i10) {
        l1 l1Var = (l1) this.f20570g.get(Integer.valueOf(i10));
        if (l1Var != null) {
            return l1Var;
        }
        x0 x0Var = this.f20565b;
        if (x0Var != null) {
            return x0Var.n(i10);
        }
        return null;
    }

    private static final List p(bb.r rVar, x0 x0Var) {
        List listV = rVar.V();
        m9.t.d(listV, "getArgumentList(...)");
        bb.r rVarK = db.g.k(rVar, x0Var.f20564a.j());
        List listP = rVarK != null ? p(rVarK, x0Var) : null;
        if (listP == null) {
            listP = z8.u.l();
        }
        return z8.u.u0(listV, listP);
    }

    public static /* synthetic */ c1 q(x0 x0Var, bb.r rVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return x0Var.o(rVar, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List r(x0 x0Var, bb.r rVar) {
        return x0Var.f20564a.c().d().m(rVar, x0Var.f20564a.g());
    }

    private final q1 s(List list, da.h hVar, u1 u1Var, ca.m mVar) {
        ArrayList arrayList = new ArrayList(z8.u.w(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((p1) it.next()).a(hVar, u1Var, mVar));
        }
        return q1.f23977q.j(z8.u.y(arrayList));
    }

    private final c1 t(yb.r0 r0Var) {
        yb.r0 type;
        a2 a2Var = (a2) z8.u.o0(z9.h.m(r0Var));
        if (a2Var == null || (type = a2Var.getType()) == null) {
            return null;
        }
        ca.h hVarD = type.T0().d();
        gb.c cVarO = hVarD != null ? ob.e.o(hVarD) : null;
        if (type.R0().size() != 1 || (!m9.t.a(cVarO, z9.o.f24430w) && !m9.t.a(cVarO, y0.a()))) {
            return (c1) r0Var;
        }
        yb.r0 type2 = ((a2) z8.u.x0(type.R0())).getType();
        m9.t.d(type2, "getType(...)");
        ca.m mVarE = this.f20564a.e();
        ca.a aVar = mVarE instanceof ca.a ? (ca.a) mVarE : null;
        return m9.t.a(aVar != null ? ob.e.k(aVar) : null, r0.f20547a) ? j(r0Var, type2) : j(r0Var, type2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ca.h v(x0 x0Var, int i10) {
        return x0Var.i(i10);
    }

    private final a2 w(l1 l1Var, bb.r.b bVar) {
        if (bVar.x() == bb.r.b.c.STAR) {
            return l1Var == null ? new h1(this.f20564a.c().q().i()) : new j1(l1Var);
        }
        p0 p0Var = p0.f20533a;
        bb.r.b.c cVarX = bVar.x();
        m9.t.d(cVarX, "getProjection(...)");
        m2 m2VarC = p0Var.c(cVarX);
        bb.r rVarQ = db.g.q(bVar, this.f20564a.j());
        return rVarQ == null ? new c2(ac.l.d(ac.k.N0, bVar.toString())) : new c2(m2VarC, u(rVarQ));
    }

    private final u1 x(bb.r rVar) {
        ca.h hVarY;
        Object next;
        if (rVar.l0()) {
            hVarY = (ca.h) this.f20568e.m(Integer.valueOf(rVar.W()));
            if (hVarY == null) {
                hVarY = y(this, rVar, rVar.W());
            }
        } else if (rVar.u0()) {
            hVarY = n(rVar.h0());
            if (hVarY == null) {
                return ac.l.f983a.e(ac.k.f947b0, String.valueOf(rVar.h0()), this.f20567d);
            }
        } else if (rVar.v0()) {
            String string = this.f20564a.g().getString(rVar.i0());
            Iterator it = m().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!m9.t.a(((l1) next).getName().f(), string));
            hVarY = (l1) next;
            if (hVarY == null) {
                return ac.l.f983a.e(ac.k.f948c0, string, this.f20564a.e().toString());
            }
        } else {
            if (!rVar.t0()) {
                return ac.l.f983a.e(ac.k.f951f0, new String[0]);
            }
            hVarY = (ca.h) this.f20569f.m(Integer.valueOf(rVar.g0()));
            if (hVarY == null) {
                hVarY = y(this, rVar, rVar.g0());
            }
        }
        u1 u1VarO = hVarY.o();
        m9.t.d(u1VarO, "getTypeConstructor(...)");
        return u1VarO;
    }

    private static final ca.e y(x0 x0Var, bb.r rVar, int i10) {
        gb.b bVarA = m0.a(x0Var.f20564a.g(), i10);
        List listP = kc.k.P(kc.k.H(kc.k.n(rVar, new v0(x0Var)), w0.f20562p));
        int iV = kc.k.v(kc.k.n(bVarA, new m9.g0(gb.b.class, "outerClassId", "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;", 0) { // from class: ub.x0.a
            @Override // m9.g0, t9.m
            public Object get(Object obj) {
                return ((gb.b) obj).e();
            }
        }));
        while (listP.size() < iV) {
            listP.add(0);
        }
        return x0Var.f20564a.c().r().d(bVarA, listP);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final bb.r z(x0 x0Var, bb.r rVar) {
        m9.t.e(rVar, "it");
        return db.g.k(rVar, x0Var.f20564a.j());
    }

    public final List m() {
        return z8.u.J0(this.f20570g.values());
    }

    public final c1 o(bb.r rVar, boolean z10) {
        c1 c1VarC;
        c1 c1VarJ;
        m9.t.e(rVar, "proto");
        c1 c1VarH = rVar.l0() ? h(rVar.W()) : rVar.t0() ? h(rVar.g0()) : null;
        if (c1VarH != null) {
            return c1VarH;
        }
        u1 u1VarX = x(rVar);
        if (ac.l.m(u1VarX.d())) {
            return ac.l.f983a.c(ac.k.I0, u1VarX, u1VarX.toString());
        }
        wb.a aVar = new wb.a(this.f20564a.h(), new u0(this, rVar));
        q1 q1VarS = s(this.f20564a.c().v(), aVar, u1VarX, this.f20564a.e());
        List listP = p(rVar, this);
        ArrayList arrayList = new ArrayList(z8.u.w(listP, 10));
        int i10 = 0;
        for (Object obj : listP) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                z8.u.v();
            }
            List listA = u1VarX.a();
            m9.t.d(listA, "getParameters(...)");
            arrayList.add(w((l1) z8.u.e0(listA, i10), (bb.r.b) obj));
            i10 = i11;
        }
        List listJ0 = z8.u.J0(arrayList);
        ca.h hVarD = u1VarX.d();
        if (z10 && (hVarD instanceof k1)) {
            c1 c1VarC2 = yb.u0.c((k1) hVarD, listJ0);
            c1VarC = c1VarC2.a1(yb.v0.b(c1VarC2) || rVar.d0()).b1(s(this.f20564a.c().v(), da.h.f9348e.a(z8.u.s0(aVar, c1VarC2.getAnnotations())), u1VarX, this.f20564a.e()));
        } else if (db.b.f9412a.d(rVar.Z()).booleanValue()) {
            c1VarC = k(q1VarS, u1VarX, listJ0, rVar.d0());
        } else {
            c1 c1VarK = yb.u0.k(q1VarS, u1VarX, listJ0, rVar.d0(), null, 16, null);
            if (db.b.f9413b.d(rVar.Z()).booleanValue()) {
                c1VarC = yb.y.a.c(yb.y.f24033s, c1VarK, true, false, 4, null);
                if (c1VarC == null) {
                    throw new IllegalStateException(("null DefinitelyNotNullType for '" + c1VarK + '\'').toString());
                }
            } else {
                c1VarC = c1VarK;
            }
        }
        bb.r rVarA = db.g.a(rVar, this.f20564a.j());
        return (rVarA == null || (c1VarJ = g1.j(c1VarC, o(rVarA, false))) == null) ? c1VarC : c1VarJ;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f20566c);
        if (this.f20565b == null) {
            str = "";
        } else {
            str = ". Child of " + this.f20565b.f20566c;
        }
        sb2.append(str);
        return sb2.toString();
    }

    public final yb.r0 u(bb.r rVar) {
        m9.t.e(rVar, "proto");
        if (!rVar.n0()) {
            return o(rVar, true);
        }
        String string = this.f20564a.g().getString(rVar.a0());
        c1 c1VarQ = q(this, rVar, false, 2, null);
        bb.r rVarF = db.g.f(rVar, this.f20564a.j());
        m9.t.b(rVarF);
        return this.f20564a.c().m().a(rVar, string, c1VarQ, q(this, rVarF, false, 2, null));
    }
}
