package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j0 {
    public static final void c(final h3 h3Var, final l9.p pVar, o oVar, final int i10) {
        o oVarP = oVar.p(-149765515);
        if (y.L()) {
            y.U(-149765515, i10, -1, "androidx.compose.runtime.CompositionLocalProvider (CompositionLocal.kt:387)");
        }
        oVarP.E(h3Var);
        pVar.u(oVarP, Integer.valueOf((i10 >> 3) & 14));
        oVarP.P();
        if (y.L()) {
            y.T();
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: x0.i0
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return j0.f(h3Var, pVar, i10, (o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void d(final h3[] h3VarArr, final l9.p pVar, o oVar, final int i10) {
        o oVarP = oVar.p(415205898);
        if (y.L()) {
            y.U(415205898, i10, -1, "androidx.compose.runtime.CompositionLocalProvider (CompositionLocal.kt:367)");
        }
        oVarP.J(h3VarArr);
        pVar.u(oVarP, Integer.valueOf((i10 >> 3) & 14));
        oVarP.F();
        if (y.L()) {
            y.T();
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: x0.h0
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return j0.e(h3VarArr, pVar, i10, (o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 e(h3[] h3VarArr, l9.p pVar, int i10, o oVar, int i11) {
        d(h3VarArr, pVar, oVar, l3.a(i10 | 1));
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 f(h3 h3Var, l9.p pVar, int i10, o oVar, int i11) {
        c(h3Var, pVar, oVar, l3.a(i10 | 1));
        return y8.n0.f23721a;
    }

    public static final g3 g(z4 z4Var, l9.a aVar) {
        return new __NativeAlias_z0_2c7c1a(z4Var, aVar);
    }

    public static /* synthetic */ g3 h(z4 z4Var, l9.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z4Var = a5.n();
        }
        return g(z4Var, aVar);
    }

    public static final g3 i(l9.l lVar) {
        return new p0(lVar);
    }

    public static final g3 j(l9.a aVar) {
        return new o5(aVar);
    }
}
