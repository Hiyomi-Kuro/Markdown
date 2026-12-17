package g6;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class k0 extends j0 {
    k0() {
    }

    @Override // g6.d0, g6.l0
    public float b(View view) {
        return view.getTransitionAlpha();
    }

    @Override // g6.h0, g6.l0
    public void d(View view, int i10, int i11, int i12, int i13) {
        view.setLeftTopRightBottom(i10, i11, i12, i13);
    }

    @Override // g6.d0, g6.l0
    public void e(View view, float f10) {
        view.setTransitionAlpha(f10);
    }

    @Override // g6.j0, g6.l0
    public void f(View view, int i10) {
        view.setTransitionVisibility(i10);
    }

    @Override // g6.f0, g6.l0
    public void g(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // g6.f0, g6.l0
    public void h(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
