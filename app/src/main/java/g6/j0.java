package g6;

import android.os.Build;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class j0 extends h0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f10807g = true;

    j0() {
    }

    @Override // g6.l0
    public void f(View view, int i10) {
        if (Build.VERSION.SDK_INT == 28) {
            super.f(view, i10);
        } else if (f10807g) {
            try {
                view.setTransitionVisibility(i10);
            } catch (NoSuchMethodError unused) {
                f10807g = false;
            }
        }
    }
}
