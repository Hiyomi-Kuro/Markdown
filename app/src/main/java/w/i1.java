package w;

import x0.a5;
import x0.n5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i1 {
    public static final g1 b(l9.l lVar) {
        return new n(lVar);
    }

    public static final g1 c(l9.l lVar, x0.o oVar, int i10) {
        if (x0.y.L()) {
            x0.y.U(-180460798, i10, -1, "androidx.compose.foundation.gestures.rememberScrollableState (ScrollableState.kt:159)");
        }
        final n5 n5VarL = a5.l(lVar, oVar, i10 & 14);
        Object objG = oVar.g();
        if (objG == x0.o.f22761a.a()) {
            objG = b(new l9.l() { // from class: w.h1
                @Override // l9.l
                public final Object m(Object obj) {
                    return Float.valueOf(i1.d(n5VarL, ((Float) obj).floatValue()));
                }
            });
            oVar.L(objG);
        }
        g1 g1Var = (g1) objG;
        if (x0.y.L()) {
            x0.y.T();
        }
        return g1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float d(n5 n5Var, float f10) {
        return ((Number) ((l9.l) n5Var.getValue()).m(Float.valueOf(f10))).floatValue();
    }
}
