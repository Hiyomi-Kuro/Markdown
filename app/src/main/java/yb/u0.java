package yb;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u0 f24015a = new u0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final l9.l f24016b = a.f24017p;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements l9.l {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final a f24017p = new a();

        a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void a(zb.g gVar) {
            m9.t.e(gVar, "<unused var>");
            return null;
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            return a((zb.g) obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c1 f24018a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final u1 f24019b;

        public b(c1 c1Var, u1 u1Var) {
            this.f24018a = c1Var;
            this.f24019b = u1Var;
        }

        public final c1 a() {
            return this.f24018a;
        }

        public final u1 b() {
            return this.f24019b;
        }
    }

    private u0() {
    }

    public static final c1 c(ca.k1 k1Var, List list) {
        m9.t.e(k1Var, "<this>");
        m9.t.e(list, "arguments");
        return new l1(n1.a.f23961a, false).h(m1.f23945e.a(null, k1Var, list), q1.f23977q.k());
    }

    private final rb.k d(u1 u1Var, List list, zb.g gVar) {
        ca.h hVarD = u1Var.d();
        if (hVarD instanceof ca.l1) {
            return ((ca.l1) hVarD).w().u();
        }
        if (hVarD instanceof ca.e) {
            if (gVar == null) {
                gVar = ob.e.r(ob.e.s(hVarD));
            }
            return list.isEmpty() ? fa.a0.b((ca.e) hVarD, gVar) : fa.a0.a((ca.e) hVarD, v1.f24021c.b(u1Var, list), gVar);
        }
        if (hVarD instanceof ca.k1) {
            ac.h hVar = ac.h.SCOPE_FOR_ABBREVIATION_TYPE;
            String string = ((ca.k1) hVarD).getName().toString();
            m9.t.d(string, "toString(...)");
            return ac.l.a(hVar, true, string);
        }
        if (u1Var instanceof q0) {
            return ((q0) u1Var).k();
        }
        throw new IllegalStateException("Unsupported classifier: " + hVarD + " for constructor: " + u1Var);
    }

    public static final l2 e(c1 c1Var, c1 c1Var2) {
        m9.t.e(c1Var, "lowerBound");
        m9.t.e(c1Var2, "upperBound");
        return m9.t.a(c1Var, c1Var2) ? c1Var : new j0(c1Var, c1Var2);
    }

    public static final c1 f(q1 q1Var, mb.q qVar, boolean z10) {
        m9.t.e(q1Var, "attributes");
        m9.t.e(qVar, "constructor");
        return m(q1Var, qVar, z8.u.l(), z10, ac.l.a(ac.h.INTEGER_LITERAL_TYPE_SCOPE, true, "unknown integer literal type"));
    }

    private final b g(u1 u1Var, zb.g gVar, List list) {
        ca.h hVarF;
        ca.h hVarD = u1Var.d();
        if (hVarD == null || (hVarF = gVar.f(hVarD)) == null) {
            return null;
        }
        if (hVarF instanceof ca.k1) {
            return new b(c((ca.k1) hVarF, list), null);
        }
        u1 u1VarB = hVarF.o().b(gVar);
        m9.t.d(u1VarB, "refine(...)");
        return new b(null, u1VarB);
    }

    public static final c1 h(q1 q1Var, ca.e eVar, List list) {
        m9.t.e(q1Var, "attributes");
        m9.t.e(eVar, "descriptor");
        m9.t.e(list, "arguments");
        u1 u1VarO = eVar.o();
        m9.t.d(u1VarO, "getTypeConstructor(...)");
        return k(q1Var, u1VarO, list, false, null, 16, null);
    }

    public static final c1 i(q1 q1Var, u1 u1Var, List list, boolean z10) {
        m9.t.e(q1Var, "attributes");
        m9.t.e(u1Var, "constructor");
        m9.t.e(list, "arguments");
        return k(q1Var, u1Var, list, z10, null, 16, null);
    }

    public static final c1 j(q1 q1Var, u1 u1Var, List list, boolean z10, zb.g gVar) {
        m9.t.e(q1Var, "attributes");
        m9.t.e(u1Var, "constructor");
        m9.t.e(list, "arguments");
        if (!q1Var.isEmpty() || !list.isEmpty() || z10 || u1Var.d() == null) {
            return n(q1Var, u1Var, list, z10, f24015a.d(u1Var, list, gVar), new s0(u1Var, list, q1Var, z10));
        }
        ca.h hVarD = u1Var.d();
        m9.t.b(hVarD);
        c1 c1VarW = hVarD.w();
        m9.t.d(c1VarW, "getDefaultType(...)");
        return c1VarW;
    }

    public static /* synthetic */ c1 k(q1 q1Var, u1 u1Var, List list, boolean z10, zb.g gVar, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            gVar = null;
        }
        return j(q1Var, u1Var, list, z10, gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c1 l(u1 u1Var, List list, q1 q1Var, boolean z10, zb.g gVar) {
        m9.t.e(gVar, "refiner");
        b bVarG = f24015a.g(u1Var, gVar, list);
        if (bVarG == null) {
            return null;
        }
        c1 c1VarA = bVarG.a();
        if (c1VarA != null) {
            return c1VarA;
        }
        u1 u1VarB = bVarG.b();
        m9.t.b(u1VarB);
        return j(q1Var, u1VarB, list, z10, gVar);
    }

    public static final c1 m(q1 q1Var, u1 u1Var, List list, boolean z10, rb.k kVar) {
        m9.t.e(q1Var, "attributes");
        m9.t.e(u1Var, "constructor");
        m9.t.e(list, "arguments");
        m9.t.e(kVar, "memberScope");
        d1 d1Var = new d1(u1Var, list, z10, kVar, new t0(u1Var, list, q1Var, z10, kVar));
        return q1Var.isEmpty() ? d1Var : new e1(d1Var, q1Var);
    }

    public static final c1 n(q1 q1Var, u1 u1Var, List list, boolean z10, rb.k kVar, l9.l lVar) {
        m9.t.e(q1Var, "attributes");
        m9.t.e(u1Var, "constructor");
        m9.t.e(list, "arguments");
        m9.t.e(kVar, "memberScope");
        m9.t.e(lVar, "refinedTypeFactory");
        d1 d1Var = new d1(u1Var, list, z10, kVar, lVar);
        return q1Var.isEmpty() ? d1Var : new e1(d1Var, q1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c1 o(u1 u1Var, List list, q1 q1Var, boolean z10, rb.k kVar, zb.g gVar) {
        m9.t.e(gVar, "kotlinTypeRefiner");
        b bVarG = f24015a.g(u1Var, gVar, list);
        if (bVarG == null) {
            return null;
        }
        c1 c1VarA = bVarG.a();
        if (c1VarA != null) {
            return c1VarA;
        }
        u1 u1VarB = bVarG.b();
        m9.t.b(u1VarB);
        return m(q1Var, u1VarB, list, z10, kVar);
    }
}
