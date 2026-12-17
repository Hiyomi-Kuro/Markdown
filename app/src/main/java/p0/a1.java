package p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a1 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 e(j1 j1Var, k kVar) {
        boolean z10 = j1Var.h() == m.CROSSED;
        return new r0(f(j1Var.j(), z10, true, j1Var.k(), kVar), f(j1Var.f(), z10, false, j1Var.e(), kVar), z10);
    }

    private static final r0.a f(p0 p0Var, boolean z10, boolean z11, int i10, k kVar) {
        int iG = z11 ? p0Var.g() : p0Var.e();
        if (i10 != p0Var.i()) {
            return p0Var.a(iG);
        }
        long jA = kVar.a(p0Var, iG);
        return p0Var.a(z10 ^ z11 ? t2.v2.n(jA) : t2.v2.i(jA));
    }

    private static final r0.a g(r0.a aVar, p0 p0Var, int i10) {
        return r0.a.b(aVar, p0Var.k().c(i10), i10, 0L, 4, null);
    }

    public static final r0 h(r0 r0Var, j1 j1Var) {
        if (l1.c(r0Var, j1Var)) {
            return (j1Var.l() > 1 || j1Var.c() == null || j1Var.b().c().length() == 0) ? r0Var : i(r0Var, j1Var);
        }
        return r0Var;
    }

    private static final r0 i(r0 r0Var, j1 j1Var) {
        p0 p0VarB = j1Var.b();
        String strC = p0VarB.c();
        int iG = p0VarB.g();
        int length = strC.length();
        if (iG == 0) {
            int iC = d0.__NativeAlias_y1_98c4c2.c(strC, 0);
            return j1Var.a() ? r0.b(r0Var, g(r0Var.e(), p0VarB, iC), null, true, 2, null) : r0.b(r0Var, null, g(r0Var.c(), p0VarB, iC), false, 1, null);
        }
        if (iG == length) {
            int iD = d0.__NativeAlias_y1_98c4c2.d(strC, length);
            return j1Var.a() ? r0.b(r0Var, g(r0Var.e(), p0VarB, iD), null, false, 2, null) : r0.b(r0Var, null, g(r0Var.c(), p0VarB, iD), true, 1, null);
        }
        r0 r0VarC = j1Var.c();
        boolean z10 = r0VarC != null && r0VarC.d();
        int iD2 = j1Var.a() ^ z10 ? d0.__NativeAlias_y1_98c4c2.d(strC, iG) : d0.__NativeAlias_y1_98c4c2.c(strC, iG);
        return j1Var.a() ? r0.b(r0Var, g(r0Var.e(), p0VarB, iD2), null, z10, 2, null) : r0.b(r0Var, null, g(r0Var.c(), p0VarB, iD2), z10, 1, null);
    }

    private static final boolean j(p0 p0Var, int i10, boolean z10) {
        if (p0Var.f() == -1) {
            return true;
        }
        if (i10 == p0Var.f()) {
            return false;
        }
        if (z10 ^ (p0Var.d() == m.CROSSED)) {
            return i10 < p0Var.f();
        }
        return i10 > p0Var.f();
    }

    private static final r0.a k(p0 p0Var, int i10, int i11, int i12, boolean z10, boolean z11) {
        int iU;
        int iP;
        long jC = p0Var.k().C(i11);
        if (p0Var.k().q(t2.v2.n(jC)) == i10) {
            iU = t2.v2.n(jC);
        } else {
            iU = i10 >= p0Var.k().n() ? p0Var.k().u(p0Var.k().n() - 1) : p0Var.k().u(i10);
        }
        if (p0Var.k().q(t2.v2.i(jC)) == i10) {
            iP = t2.v2.i(jC);
        } else {
            iP = i10 >= p0Var.k().n() ? t2.s2.p(p0Var.k(), p0Var.k().n() - 1, false, 2, null) : t2.s2.p(p0Var.k(), i10, false, 2, null);
        }
        if (iU == i12) {
            return p0Var.a(iP);
        }
        if (iP == i12) {
            return p0Var.a(iU);
        }
        if (!(z10 ^ z11) ? i11 >= iU : i11 > iP) {
            iU = iP;
        }
        return p0Var.a(iU);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0.a l(final j1 j1Var, final p0 p0Var, r0.a aVar) {
        final int iG = j1Var.a() ? p0Var.g() : p0Var.e();
        if ((j1Var.a() ? j1Var.k() : j1Var.e()) != p0Var.i()) {
            return p0Var.a(iG);
        }
        y8.s sVar = y8.s.NONE;
        final y8.o oVarB = y8.p.b(sVar, new l9.a() { // from class: p0.y0
            @Override // l9.a
            public final Object b() {
                return Integer.valueOf(a1.m(p0Var, iG));
            }
        });
        final int iE = j1Var.a() ? p0Var.e() : p0Var.g();
        y8.o oVarB2 = y8.p.b(sVar, new l9.a() { // from class: p0.z0
            @Override // l9.a
            public final Object b() {
                return a1.o(p0Var, iG, iE, j1Var, oVarB);
            }
        });
        if (p0Var.h() != aVar.d()) {
            return p(oVarB2);
        }
        int iF = p0Var.f();
        if (iG == iF) {
            return aVar;
        }
        if (n(oVarB) != p0Var.k().q(iF)) {
            return p(oVarB2);
        }
        int iC = aVar.c();
        long jC = p0Var.k().C(iC);
        if (j(p0Var, iG, j1Var.a())) {
            return (iC == t2.v2.n(jC) || iC == t2.v2.i(jC)) ? p(oVarB2) : p0Var.a(iG);
        }
        return p0Var.a(iG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int m(p0 p0Var, int i10) {
        return p0Var.k().q(i10);
    }

    private static final int n(y8.o oVar) {
        return ((Number) oVar.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0.a o(p0 p0Var, int i10, int i11, j1 j1Var, y8.o oVar) {
        return k(p0Var, n(oVar), i10, i11, j1Var.a(), j1Var.h() == m.CROSSED);
    }

    private static final r0.a p(y8.o oVar) {
        return (r0.a) oVar.getValue();
    }
}
