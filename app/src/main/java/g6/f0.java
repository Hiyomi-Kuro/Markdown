package g6;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class f0 extends d0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f10801d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f10802e = true;

    f0() {
    }

    @Override // g6.l0
    public void g(View view, Matrix matrix) {
        if (f10801d) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f10801d = false;
            }
        }
    }

    @Override // g6.l0
    public void h(View view, Matrix matrix) {
        if (f10802e) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f10802e = false;
            }
        }
    }
}
