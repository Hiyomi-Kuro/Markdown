package androidx.compose.ui.platform;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class v1 implements s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Matrix f3152a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f3153b = new int[2];

    @Override // androidx.compose.ui.platform.s1
    public void a(View view, float[] fArr) {
        this.f3152a.reset();
        view.transformMatrixToGlobal(this.f3152a);
        ViewParent parent = view.getParent();
        while (parent instanceof View) {
            view = (View) parent;
            parent = view.getParent();
        }
        view.getLocationOnScreen(this.f3153b);
        int[] iArr = this.f3153b;
        int i10 = iArr[0];
        int i11 = iArr[1];
        view.getLocationInWindow(iArr);
        int[] iArr2 = this.f3153b;
        this.f3152a.postTranslate(iArr2[0] - i10, iArr2[1] - i11);
        r1.p0.b(fArr, this.f3152a);
    }
}
