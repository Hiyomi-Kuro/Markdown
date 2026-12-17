package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public static final int a(o oVar, int i10) {
        if (y.L()) {
            y.U(524444915, i10, -1, "androidx.compose.runtime.<get-currentCompositeKeyHash> (Composables.kt:241)");
        }
        int iM = oVar.M();
        if (y.L()) {
            y.T();
        }
        return iM;
    }

    public static final long b(o oVar, int i10) {
        if (y.L()) {
            y.U(-168259424, i10, -1, "androidx.compose.runtime.<get-currentCompositeKeyHashCode> (Composables.kt:257)");
        }
        long jB = oVar.B();
        if (y.L()) {
            y.T();
        }
        return jB;
    }

    public static final i3 c(o oVar, int i10) {
        if (y.L()) {
            y.U(394957799, i10, -1, "androidx.compose.runtime.<get-currentRecomposeScope> (Composables.kt:205)");
        }
        i3 i3VarB = oVar.b();
        if (i3VarB == null) {
            throw new IllegalStateException("no recompose scope found");
        }
        oVar.S(i3VarB);
        if (y.L()) {
            y.T();
        }
        return i3VarB;
    }

    public static final void d() {
        throw new IllegalStateException("Invalid applier");
    }

    public static final a0 e(o oVar, int i10) {
        if (y.L()) {
            y.U(-1165786124, i10, -1, "androidx.compose.runtime.rememberCompositionContext (Composables.kt:505)");
        }
        a0 a0VarN = oVar.N();
        if (y.L()) {
            y.T();
        }
        return a0VarN;
    }
}
