package i0;

import android.os.Build;
import android.view.ActionMode;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j1 f11735a = new j1();

    private j1() {
    }

    public final void a(ActionMode actionMode) {
        if (Build.VERSION.SDK_INT >= 23) {
            m1.f11762a.a(actionMode);
        }
    }

    public final ActionMode b(View view, l0 l0Var) {
        return Build.VERSION.SDK_INT >= 23 ? m1.f11762a.b(view, new d0(l0Var), 1) : view.startActionMode(new __NativeAlias_k0_3553fb(l0Var));
    }
}
