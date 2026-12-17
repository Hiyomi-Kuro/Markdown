package va;

import ac.l;
import ca.l1;
import da.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m9.t;
import qa.v0;
import ta.p;
import xa.a0;
import xa.c0;
import xa.v;
import xa.x;
import xa.y;
import yb.a2;
import yb.c1;
import yb.c2;
import yb.h2;
import yb.i2;
import yb.m2;
import yb.q1;
import yb.r0;
import yb.r1;
import yb.u0;
import yb.u1;
import yb.x0;
import yb.z1;
import z8.l0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ta.k f20879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f20880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f20881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final z1 f20882d;

    /* JADX WARN: Multi-variable type inference failed */
    public e(ta.k kVar, p pVar) {
        t.e(kVar, "c");
        t.e(pVar, "typeParameterResolver");
        this.f20879a = kVar;
        this.f20880b = pVar;
        g gVar = new g();
        this.f20881c = gVar;
        this.f20882d = new z1(gVar, null, 2, null);
    }

    private final boolean b(xa.j jVar, ca.e eVar) {
        m2 m2VarT;
        if (!a0.a((x) u.o0(jVar.H()))) {
            return false;
        }
        List listA = ba.d.f6309a.b(eVar).o().a();
        t.d(listA, "getParameters(...)");
        l1 l1Var = (l1) u.o0(listA);
        return (l1Var == null || (m2VarT = l1Var.t()) == null || m2VarT == m2.OUT_VARIANCE) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    private final List c(xa.j jVar, a aVar, u1 u1Var) {
        boolean z10 = jVar.z();
        if (!z10 && jVar.H().isEmpty()) {
            List listA = u1Var.a();
            t.d(listA, "getParameters(...)");
            z10 = !listA.isEmpty();
        }
        List<l1> listA2 = u1Var.a();
        t.d(listA2, "getParameters(...)");
        if (z10) {
            return d(jVar, listA2, u1Var, aVar);
        }
        if (listA2.size() != jVar.H().size()) {
            ArrayList arrayList = new ArrayList(u.w(listA2, 10));
            for (l1 l1Var : listA2) {
                ac.k kVar = ac.k.f956k0;
                String strF = l1Var.getName().f();
                t.d(strF, "asString(...)");
                arrayList.add(new c2(l.d(kVar, strF)));
            }
            return u.J0(arrayList);
        }
        Iterable<l0> iterableP0 = u.P0(jVar.H());
        ArrayList arrayList2 = new ArrayList(u.w(iterableP0, 10));
        for (l0 l0Var : iterableP0) {
            int iA = l0Var.a();
            x xVar = (x) l0Var.b();
            listA2.size();
            l1 l1Var2 = (l1) listA2.get(iA);
            a aVarB = b.b(h2.COMMON, false, false, null, 7, null);
            t.b(l1Var2);
            arrayList2.add(q(xVar, aVarB, l1Var2));
        }
        return u.J0(arrayList2);
    }

    private final List d(xa.j jVar, List list, u1 u1Var, a aVar) {
        xa.j jVar2;
        u1 u1Var2;
        a aVar2;
        a2 a2VarA;
        ArrayList arrayList = new ArrayList(u.w(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            l1 l1Var = (l1) it.next();
            if (dc.d.q(l1Var, null, aVar.c())) {
                a2VarA = i2.t(l1Var, aVar);
                jVar2 = jVar;
                u1Var2 = u1Var;
                aVar2 = aVar;
            } else {
                jVar2 = jVar;
                u1Var2 = u1Var;
                aVar2 = aVar;
                a2VarA = this.f20881c.a(l1Var, aVar2.j(jVar2.z()), this.f20882d, new x0(this.f20879a.e(), new d(this, l1Var, aVar2, u1Var2, jVar2)));
            }
            arrayList.add(a2VarA);
            aVar = aVar2;
            u1Var = u1Var2;
            jVar = jVar2;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 e(e eVar, l1 l1Var, a aVar, u1 u1Var, xa.j jVar) {
        z1 z1Var = eVar.f20882d;
        ca.h hVarD = u1Var.d();
        return z1Var.e(l1Var, aVar.k(hVarD != null ? hVarD.w() : null).j(jVar.z()));
    }

    private final c1 f(xa.j jVar, a aVar, c1 c1Var) {
        xa.j jVar2;
        q1 q1VarB;
        if (c1Var == null || (q1VarB = c1Var.S0()) == null) {
            jVar2 = jVar;
            q1VarB = r1.b(new ta.g(this.f20879a, jVar2, false, 4, null));
        } else {
            jVar2 = jVar;
        }
        q1 q1Var = q1VarB;
        u1 u1VarG = g(jVar2, aVar);
        if (u1VarG == null) {
            return null;
        }
        boolean zJ = j(aVar);
        return (t.a(c1Var != null ? c1Var.T0() : null, u1VarG) && !jVar2.z() && zJ) ? c1Var.a1(true) : u0.k(q1Var, u1VarG, c(jVar2, aVar, u1VarG), zJ, null, 16, null);
    }

    private final u1 g(xa.j jVar, a aVar) {
        u1 u1VarO;
        xa.i iVarF = jVar.f();
        if (iVarF == null) {
            return h(jVar);
        }
        if (!(iVarF instanceof xa.g)) {
            if (iVarF instanceof y) {
                l1 l1VarA = this.f20880b.a((y) iVarF);
                if (l1VarA != null) {
                    return l1VarA.o();
                }
                return null;
            }
            throw new IllegalStateException("Unknown classifier kind: " + iVarF);
        }
        xa.g gVar = (xa.g) iVarF;
        gb.c cVarE = gVar.e();
        if (cVarE != null) {
            ca.e eVarK = k(jVar, aVar, cVarE);
            if (eVarK == null) {
                eVarK = this.f20879a.a().n().a(gVar);
            }
            return (eVarK == null || (u1VarO = eVarK.o()) == null) ? h(jVar) : u1VarO;
        }
        throw new AssertionError("Class type should have a FQ name: " + iVarF);
    }

    private final u1 h(xa.j jVar) {
        u1 u1VarO = this.f20879a.a().b().f().r().d(gb.b.f10911d.c(new gb.c(jVar.A())), u.e(0)).o();
        t.d(u1VarO, "getTypeConstructor(...)");
        return u1VarO;
    }

    private final boolean i(m2 m2Var, l1 l1Var) {
        return (l1Var.t() == m2.INVARIANT || m2Var == l1Var.t()) ? false : true;
    }

    private final boolean j(a aVar) {
        return (aVar.g() == c.FLEXIBLE_LOWER_BOUND || aVar.h() || aVar.b() == h2.SUPERTYPE) ? false : true;
    }

    private final ca.e k(xa.j jVar, a aVar, gb.c cVar) {
        if (aVar.h() && t.a(cVar, f.a())) {
            return this.f20879a.a().p().d();
        }
        ba.d dVar = ba.d.f6309a;
        ca.e eVarF = ba.d.f(dVar, cVar, this.f20879a.d().i(), null, 4, null);
        if (eVarF == null) {
            return null;
        }
        return (dVar.d(eVarF) && (aVar.g() == c.FLEXIBLE_LOWER_BOUND || aVar.b() == h2.SUPERTYPE || b(jVar, eVarF))) ? dVar.b(eVarF) : eVarF;
    }

    public static /* synthetic */ r0 m(e eVar, xa.f fVar, a aVar, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return eVar.l(fVar, aVar, z10);
    }

    private final r0 n(xa.j jVar, a aVar) {
        boolean z10 = (aVar.h() || aVar.b() == h2.SUPERTYPE) ? false : true;
        boolean z11 = jVar.z();
        if (!z11 && !z10) {
            c1 c1VarF = f(jVar, aVar, null);
            return c1VarF != null ? c1VarF : o(jVar);
        }
        c1 c1VarF2 = f(jVar, aVar.l(c.FLEXIBLE_LOWER_BOUND), null);
        if (c1VarF2 == null) {
            return o(jVar);
        }
        c1 c1VarF3 = f(jVar, aVar.l(c.FLEXIBLE_UPPER_BOUND), c1VarF2);
        if (c1VarF3 == null) {
            return o(jVar);
        }
        return z11 ? new k(c1VarF2, c1VarF3) : u0.e(c1VarF2, c1VarF3);
    }

    private static final ac.i o(xa.j jVar) {
        return l.d(ac.k.f969u, jVar.q());
    }

    private final a2 q(x xVar, a aVar, l1 l1Var) {
        if (!(xVar instanceof c0)) {
            return new c2(m2.INVARIANT, p(xVar, aVar));
        }
        c0 c0Var = (c0) xVar;
        x xVarE = c0Var.E();
        m2 m2Var = c0Var.M() ? m2.OUT_VARIANCE : m2.IN_VARIANCE;
        if (xVarE == null || i(m2Var, l1Var)) {
            a2 a2VarT = i2.t(l1Var, aVar);
            t.d(a2VarT, "makeStarProjection(...)");
            return a2VarT;
        }
        da.c cVarA = v0.a(this.f20879a, c0Var);
        r0 r0VarP = p(xVarE, b.b(h2.COMMON, false, false, null, 7, null));
        if (cVarA != null) {
            r0VarP = dc.d.C(r0VarP, da.h.f9348e.a(u.t0(r0VarP.getAnnotations(), cVarA)));
        }
        return dc.d.k(r0VarP, m2Var, l1Var);
    }

    public final r0 l(xa.f fVar, a aVar, boolean z10) {
        t.e(fVar, "arrayType");
        t.e(aVar, "attr");
        x xVarO = fVar.o();
        v vVar = xVarO instanceof v ? (v) xVarO : null;
        z9.l type = vVar != null ? vVar.getType() : null;
        ta.g gVar = new ta.g(this.f20879a, fVar, true);
        if (type != null) {
            c1 c1VarP = this.f20879a.d().i().P(type);
            t.b(c1VarP);
            r0 r0VarC = dc.d.C(c1VarP, new o(c1VarP.getAnnotations(), gVar));
            t.c(r0VarC, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
            c1 c1Var = (c1) r0VarC;
            return aVar.h() ? c1Var : u0.e(c1Var, c1Var.a1(true));
        }
        r0 r0VarP = p(xVarO, b.b(h2.COMMON, aVar.h(), false, null, 6, null));
        if (aVar.h()) {
            c1 c1VarN = this.f20879a.d().i().n(z10 ? m2.OUT_VARIANCE : m2.INVARIANT, r0VarP, gVar);
            t.d(c1VarN, "getArrayType(...)");
            return c1VarN;
        }
        c1 c1VarN2 = this.f20879a.d().i().n(m2.INVARIANT, r0VarP, gVar);
        t.d(c1VarN2, "getArrayType(...)");
        return u0.e(c1VarN2, this.f20879a.d().i().n(m2.OUT_VARIANCE, r0VarP, gVar).a1(true));
    }

    public final r0 p(x xVar, a aVar) {
        r0 r0VarP;
        t.e(aVar, "attr");
        if (xVar instanceof v) {
            z9.l type = ((v) xVar).getType();
            c1 c1VarS = type != null ? this.f20879a.d().i().S(type) : this.f20879a.d().i().a0();
            t.b(c1VarS);
            return c1VarS;
        }
        if (xVar instanceof xa.j) {
            return n((xa.j) xVar, aVar);
        }
        if (xVar instanceof xa.f) {
            return m(this, (xa.f) xVar, aVar, false, 4, null);
        }
        if (xVar instanceof c0) {
            x xVarE = ((c0) xVar).E();
            if (xVarE != null && (r0VarP = p(xVarE, aVar)) != null) {
                return r0VarP;
            }
            c1 c1VarZ = this.f20879a.d().i().z();
            t.d(c1VarZ, "getDefaultBound(...)");
            return c1VarZ;
        }
        if (xVar == null) {
            c1 c1VarZ2 = this.f20879a.d().i().z();
            t.d(c1VarZ2, "getDefaultBound(...)");
            return c1VarZ2;
        }
        throw new UnsupportedOperationException("Unsupported type: " + xVar);
    }
}
