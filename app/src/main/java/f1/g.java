package f1;

import x0.i3;
import x0.k3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f9949a = new Object();

    public static final int a(int i10, int i11) {
        return i10 << (((i11 % 10) * 3) + 1);
    }

    public static final b b(x0.o oVar, int i10, boolean z10, Object obj) {
        f fVar;
        oVar.q(Integer.rotateLeft(i10, 1), f9949a);
        Object objG = oVar.g();
        if (objG == x0.o.f22761a.a()) {
            fVar = new f(i10, z10, obj);
            oVar.L(fVar);
        } else {
            m9.t.c(objG, "null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaImpl");
            fVar = (f) objG;
            fVar.z(obj);
        }
        oVar.O();
        return fVar;
    }

    public static final b c(int i10, boolean z10, Object obj) {
        return new f(i10, z10, obj);
    }

    public static final int d(int i10) {
        return a(2, i10);
    }

    public static final b e(int i10, boolean z10, Object obj, x0.o oVar, int i11) {
        if (x0.y.L()) {
            x0.y.U(-1573003438, i11, -1, "androidx.compose.runtime.internal.rememberComposableLambda (ComposableLambda.kt:1371)");
        }
        Object objG = oVar.g();
        if (objG == x0.o.f22761a.a()) {
            objG = new f(i10, z10, obj);
            oVar.L(objG);
        }
        f fVar = (f) objG;
        fVar.z(obj);
        if (x0.y.L()) {
            x0.y.T();
        }
        return fVar;
    }

    public static final boolean f(i3 i3Var, i3 i3Var2) {
        if (i3Var == null) {
            return true;
        }
        if (!(i3Var instanceof k3) || !(i3Var2 instanceof k3)) {
            return false;
        }
        k3 k3Var = (k3) i3Var;
        return !k3Var.u() || m9.t.a(i3Var, i3Var2) || m9.t.a(k3Var.h(), ((k3) i3Var2).h());
    }

    public static final int g(int i10) {
        return a(1, i10);
    }
}
