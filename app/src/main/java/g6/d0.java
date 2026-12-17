package g6;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class d0 extends l0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f10782c = true;

    d0() {
    }

    @Override // g6.l0
    public void a(View view) {
    }

    @Override // g6.l0
    public float b(View view) {
        if (f10782c) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                f10782c = false;
            }
        }
        return view.getAlpha();
    }

    @Override // g6.l0
    public void c(View view) {
    }

    @Override // g6.l0
    public void e(View view, float f10) {
        if (f10782c) {
            try {
                view.setTransitionAlpha(f10);
                return;
            } catch (NoSuchMethodError unused) {
                f10782c = false;
            }
        }
        view.setAlpha(f10);
    }
}
