package u;

import androidx.compose.foundation.ScrollingLayoutElement;
import java.util.Spliterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class __NativeAlias_t1_51e698 {
    public static final e2 b(final int i10, x0.o oVar, int i11, int i12) {
        final int resolved = (i12 & 1) != 0 ? 0 : i10;
        boolean z10 = true;
        if (x0.y.L()) {
            x0.y.U(-1464256199, i11, -1, "androidx.compose.foundation.rememberScrollState (Scroll.kt:68)");
        }
        Object[] objArr = new Object[0];
        g1.k kVarA = e2.f19771i.a();
        if ((((i11 & 14) ^ 6) <= 4 || !oVar.i(resolved)) && (i11 & 6) != 4) {
            z10 = false;
        }
        Object objG = oVar.g();
        if (z10 || objG == x0.o.f22761a.a()) {
            objG = new l9.a() { // from class: u.s1
                @Override // l9.a
                public final Object b() {
                    return __NativeAlias_t1_51e698.c(resolved);
                }
            };
            oVar.L(objG);
        }
        e2 e2Var = (e2) g1.d.e(objArr, kVarA, (l9.a) objG, oVar, 0);
        if (x0.y.L()) {
            x0.y.T();
        }
        return e2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e2 c(int i10) {
        return new e2(i10);
    }

    private static final k1.n d(k1.n nVar, e2 e2Var, boolean z10, w.__NativeAlias_b0_aff024 b0Var, boolean z11, boolean z12, boolean z13, __NativeAlias_h1_51e698 h1Var) {
        return androidx.compose.foundation.j.a(nVar, e2Var, z12 ? w.o0.Vertical : w.o0.Horizontal, z11, z10, b0Var, e2Var.p(), z13, h1Var, (Spliterator.NONNULL & Spliterator.NONNULL) != 0 ? null : null).e(new ScrollingLayoutElement(e2Var, z10, z12));
    }

    static /* synthetic */ k1.n e(k1.n nVar, e2 e2Var, boolean z10, w.__NativeAlias_b0_aff024 b0Var, boolean z11, boolean z12, boolean z13, __NativeAlias_h1_51e698 h1Var, int i10, Object obj) {
        return d(nVar, e2Var, z10, b0Var, z11, z12, z13, (i10 & 64) != 0 ? null : h1Var);
    }

    public static final k1.n f(k1.n nVar, e2 e2Var, boolean z10, w.__NativeAlias_b0_aff024 b0Var, boolean z11) {
        return e(nVar, e2Var, z11, b0Var, z10, true, true, null, 64, null);
    }

    public static /* synthetic */ k1.n g(k1.n nVar, e2 e2Var, boolean z10, w.__NativeAlias_b0_aff024 b0Var, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            b0Var = null;
        }
        if ((i10 & 8) != 0) {
            z11 = false;
        }
        return f(nVar, e2Var, z10, b0Var, z11);
    }
}
