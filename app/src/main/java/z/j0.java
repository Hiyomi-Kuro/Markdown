package z;

import j2.w1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class j0 extends k1.n.c implements w1 {
    private float D;
    private boolean E;

    public j0(float f10, boolean z10) {
        this.D = f10;
        this.E = z10;
    }

    @Override // j2.w1
    /* JADX INFO: renamed from: e2, reason: merged with bridge method [inline-methods] */
    public __NativeAlias_x0_395df8 S0(f3.e eVar, Object obj) {
        __NativeAlias_x0_395df8 x0Var = obj instanceof __NativeAlias_x0_395df8 ? (__NativeAlias_x0_395df8) obj : null;
        if (x0Var == null) {
            x0Var = new __NativeAlias_x0_395df8(0.0f, false, null, null, 15, null);
        }
        x0Var.f(this.D);
        x0Var.e(this.E);
        return x0Var;
    }

    public final void f2(boolean z10) {
        this.E = z10;
    }

    public final void g2(float f10) {
        this.D = f10;
    }
}
