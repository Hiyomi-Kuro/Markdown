package androidx.compose.ui.platform;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class __NativeAlias_t1_7ca6ee implements s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f3115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f3116b;

    public /* synthetic */ __NativeAlias_t1_7ca6ee(float[] fArr, m9.k kVar) {
        this(fArr);
    }

    private final void b(float[] fArr, Matrix matrix) {
        r1.p0.b(this.f3115a, matrix);
        q0.i(fArr, this.f3115a);
    }

    private final void c(float[] fArr, float f10, float f11) {
        q0.j(fArr, f10, f11, this.f3115a);
    }

    private final void d(View view, float[] fArr) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            d((View) parent, fArr);
            c(fArr, -view.getScrollX(), -view.getScrollY());
            c(fArr, view.getLeft(), view.getTop());
        } else {
            int[] iArr = this.f3116b;
            view.getLocationInWindow(iArr);
            c(fArr, -view.getScrollX(), -view.getScrollY());
            c(fArr, iArr[0], iArr[1]);
        }
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        b(fArr, matrix);
    }

    @Override // androidx.compose.ui.platform.s1
    public void a(View view, float[] fArr) {
        r1.c3.h(fArr);
        d(view, fArr);
    }

    private __NativeAlias_t1_7ca6ee(float[] fArr) {
        this.f3115a = fArr;
        this.f3116b = new int[2];
    }
}
