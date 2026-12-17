package c;

import android.view.View;
import android.view.Window;
import f4.g1;
import f4.t2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class a0 extends x {
    @Override // c.v, c.d0
    public void a(o0 o0Var, o0 o0Var2, Window window, View view, boolean z10, boolean z11) {
        m9.t.e(o0Var, "statusBarStyle");
        m9.t.e(o0Var2, "navigationBarStyle");
        m9.t.e(window, "window");
        m9.t.e(view, "view");
        g1.b(window, false);
        window.setStatusBarColor(o0Var.e(z10));
        window.setNavigationBarColor(o0Var2.e(z11));
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(o0Var2.c() == 0);
        t2 t2Var = new t2(window, view);
        t2Var.d(!z10);
        t2Var.c(true ^ z11);
    }
}
