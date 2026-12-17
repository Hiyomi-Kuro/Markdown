package yb;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class l1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f23937c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final l1 f23938d = new l1(n1.a.f23961a, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n1 f23939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f23940b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(int i10, ca.k1 k1Var) {
            if (i10 <= 100) {
                return;
            }
            throw new AssertionError("Too deep recursion while expanding type alias " + k1Var.getName());
        }

        private a() {
        }
    }

    public l1(n1 n1Var, boolean z10) {
        m9.t.e(n1Var, "reportStrategy");
        this.f23939a = n1Var;
        this.f23940b = z10;
    }

    private final void a(da.h hVar, da.h hVar2) {
        HashSet hashSet = new HashSet();
        Iterator it = hVar.iterator();
        while (it.hasNext()) {
            hashSet.add(((da.c) it.next()).e());
        }
        Iterator it2 = hVar2.iterator();
        while (it2.hasNext()) {
            da.c cVar = (da.c) it2.next();
            if (hashSet.contains(cVar.e())) {
                this.f23939a.c(cVar);
            }
        }
    }

    private final void b(r0 r0Var, r0 r0Var2) {
        f2 f2VarG = f2.g(r0Var2);
        m9.t.d(f2VarG, "create(...)");
        int i10 = 0;
        for (Object obj : r0Var2.R0()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                z8.u.v();
            }
            a2 a2Var = (a2) obj;
            if (!a2Var.c()) {
                r0 type = a2Var.getType();
                m9.t.d(type, "getType(...)");
                if (!dc.d.g(type)) {
                    a2 a2Var2 = (a2) r0Var.R0().get(i10);
                    ca.l1 l1Var = (ca.l1) r0Var.T0().a().get(i10);
                    if (this.f23940b) {
                        n1 n1Var = this.f23939a;
                        r0 type2 = a2Var2.getType();
                        m9.t.d(type2, "getType(...)");
                        r0 type3 = a2Var.getType();
                        m9.t.d(type3, "getType(...)");
                        m9.t.b(l1Var);
                        n1Var.d(f2VarG, type2, type3, l1Var);
                    }
                }
            }
            i10 = i11;
        }
    }

    private final c1 c(c1 c1Var, q1 q1Var) {
        return v0.a(c1Var) ? c1Var : e2.f(c1Var, null, g(c1Var, q1Var), 1, null);
    }

    private final c1 d(c1 c1Var, r0 r0Var) {
        c1 c1VarR = i2.r(c1Var, r0Var.U0());
        m9.t.d(c1VarR, "makeNullableIfNeeded(...)");
        return c1VarR;
    }

    private final c1 e(c1 c1Var, r0 r0Var) {
        return c(d(c1Var, r0Var), r0Var.S0());
    }

    private final c1 f(m1 m1Var, q1 q1Var, boolean z10) {
        u1 u1VarO = m1Var.b().o();
        m9.t.d(u1VarO, "getTypeConstructor(...)");
        return u0.m(q1Var, u1VarO, m1Var.a(), z10, rb.k.b.f17382b);
    }

    private final q1 g(r0 r0Var, q1 q1Var) {
        return v0.a(r0Var) ? r0Var.S0() : q1Var.s(r0Var.S0());
    }

    private final a2 i(a2 a2Var, m1 m1Var, int i10) {
        l2 l2VarW0 = a2Var.getType().W0();
        if (!e0.a(l2VarW0)) {
            c1 c1VarA = e2.a(l2VarW0);
            if (!v0.a(c1VarA) && dc.d.E(c1VarA)) {
                u1 u1VarT0 = c1VarA.T0();
                ca.h hVarD = u1VarT0.d();
                u1VarT0.a().size();
                c1VarA.R0().size();
                if (!(hVarD instanceof ca.l1)) {
                    if (!(hVarD instanceof ca.k1)) {
                        c1 c1VarL = l(c1VarA, m1Var, i10);
                        b(c1VarA, c1VarL);
                        return new c2(a2Var.a(), c1VarL);
                    }
                    ca.k1 k1Var = (ca.k1) hVarD;
                    if (m1Var.d(k1Var)) {
                        this.f23939a.a(k1Var);
                        m2 m2Var = m2.INVARIANT;
                        ac.k kVar = ac.k.H;
                        String string = k1Var.getName().toString();
                        m9.t.d(string, "toString(...)");
                        return new c2(m2Var, ac.l.d(kVar, string));
                    }
                    List listR0 = c1VarA.R0();
                    ArrayList arrayList = new ArrayList(z8.u.w(listR0, 10));
                    int i11 = 0;
                    for (Object obj : listR0) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            z8.u.v();
                        }
                        arrayList.add(k((a2) obj, m1Var, (ca.l1) u1VarT0.a().get(i11), i10 + 1));
                        i11 = i12;
                    }
                    c1 c1VarJ = j(m1.f23945e.a(m1Var, k1Var, arrayList), c1VarA.S0(), c1VarA.U0(), i10 + 1, false);
                    c1 c1VarL2 = l(c1VarA, m1Var, i10);
                    if (!e0.a(c1VarJ)) {
                        c1VarJ = g1.j(c1VarJ, c1VarL2);
                    }
                    return new c2(a2Var.a(), c1VarJ);
                }
            }
        }
        return a2Var;
    }

    private final c1 j(m1 m1Var, q1 q1Var, boolean z10, int i10, boolean z11) {
        a2 a2VarK = k(new c2(m2.INVARIANT, m1Var.b().j0()), m1Var, null, i10);
        r0 type = a2VarK.getType();
        m9.t.d(type, "getType(...)");
        c1 c1VarA = e2.a(type);
        if (v0.a(c1VarA)) {
            return c1VarA;
        }
        a2VarK.a();
        a(c1VarA.getAnnotations(), t.a(q1Var));
        c1 c1VarR = i2.r(c(c1VarA, q1Var), z10);
        m9.t.d(c1VarR, "let(...)");
        return z11 ? g1.j(c1VarR, f(m1Var, q1Var, z10)) : c1VarR;
    }

    private final a2 k(a2 a2Var, m1 m1Var, ca.l1 l1Var, int i10) {
        m2 m2VarT;
        m2 m2Var;
        m2 m2Var2;
        f23937c.b(i10, m1Var.b());
        if (a2Var.c()) {
            m9.t.b(l1Var);
            a2 a2VarS = i2.s(l1Var);
            m9.t.d(a2VarS, "makeStarProjection(...)");
            return a2VarS;
        }
        r0 type = a2Var.getType();
        m9.t.d(type, "getType(...)");
        a2 a2VarC = m1Var.c(type.T0());
        if (a2VarC == null) {
            return i(a2Var, m1Var, i10);
        }
        if (a2VarC.c()) {
            m9.t.b(l1Var);
            a2 a2VarS2 = i2.s(l1Var);
            m9.t.d(a2VarS2, "makeStarProjection(...)");
            return a2VarS2;
        }
        l2 l2VarW0 = a2VarC.getType().W0();
        m2 m2VarA = a2VarC.a();
        m9.t.d(m2VarA, "getProjectionKind(...)");
        m2 m2VarA2 = a2Var.a();
        m9.t.d(m2VarA2, "getProjectionKind(...)");
        if (m2VarA2 != m2VarA && m2VarA2 != (m2Var2 = m2.INVARIANT)) {
            if (m2VarA == m2Var2) {
                m2VarA = m2VarA2;
            } else {
                this.f23939a.b(m1Var.b(), l1Var, l2VarW0);
            }
        }
        if (l1Var == null || (m2VarT = l1Var.t()) == null) {
            m2VarT = m2.INVARIANT;
        }
        if (m2VarT != m2VarA && m2VarT != (m2Var = m2.INVARIANT)) {
            if (m2VarA == m2Var) {
                m2VarA = m2Var;
            } else {
                this.f23939a.b(m1Var.b(), l1Var, l2VarW0);
            }
        }
        a(type.getAnnotations(), l2VarW0.getAnnotations());
        return new c2(m2VarA, e(e2.a(l2VarW0), type));
    }

    private final c1 l(c1 c1Var, m1 m1Var, int i10) {
        u1 u1VarT0 = c1Var.T0();
        List listR0 = c1Var.R0();
        ArrayList arrayList = new ArrayList(z8.u.w(listR0, 10));
        int i11 = 0;
        for (Object obj : listR0) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                z8.u.v();
            }
            a2 a2Var = (a2) obj;
            a2 a2VarK = k(a2Var, m1Var, (ca.l1) u1VarT0.a().get(i11), i10 + 1);
            if (!a2VarK.c()) {
                a2VarK = new c2(a2VarK.a(), i2.q(a2VarK.getType(), a2Var.getType().U0()));
            }
            arrayList.add(a2VarK);
            i11 = i12;
        }
        return e2.f(c1Var, arrayList, null, 2, null);
    }

    public final c1 h(m1 m1Var, q1 q1Var) {
        m9.t.e(m1Var, "typeAliasExpansion");
        m9.t.e(q1Var, "attributes");
        return j(m1Var, q1Var, false, 0, true);
    }
}
