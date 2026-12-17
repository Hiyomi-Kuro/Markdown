package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l0 {
    public static final boolean a(z2 z2Var, f0 f0Var) {
        m9.t.c(f0Var, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        return z2Var.containsKey(f0Var);
    }

    public static final Object b(z2 z2Var, f0 f0Var) {
        m9.t.c(f0Var, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        Object objA = z2Var.get(f0Var);
        if (objA == null) {
            objA = f0Var.a();
        }
        return ((s5) objA).a(z2Var);
    }

    public static final z2 c(h3[] h3VarArr, z2 z2Var, z2 z2Var2) {
        f1.l.a aVarY = f1.m.a().builder();
        for (h3 h3Var : h3VarArr) {
            f0 f0VarB = h3Var.b();
            m9.t.c(f0VarB, "null cannot be cast to non-null type androidx.compose.runtime.ProvidableCompositionLocal<kotlin.Any?>");
            g3 g3Var = (g3) f0VarB;
            if (h3Var.a() || !a(z2Var, g3Var)) {
                s5 s5Var = (s5) z2Var2.get(g3Var);
                m9.t.c(h3Var, "null cannot be cast to non-null type androidx.compose.runtime.ProvidedValue<kotlin.Any?>");
                aVarY.put(g3Var, g3Var.b(h3Var, s5Var));
            }
        }
        return aVarY.f();
    }

    public static /* synthetic */ z2 d(h3[] h3VarArr, z2 z2Var, z2 z2Var2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z2Var2 = f1.m.a();
        }
        return c(h3VarArr, z2Var, z2Var2);
    }
}
