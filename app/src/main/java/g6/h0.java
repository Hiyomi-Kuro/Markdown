package g6;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class h0 extends f0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f10803f = true;

    h0() {
    }

    @Override // g6.l0
    public void d(View view, int i10, int i11, int i12, int i13) {
        if (f10803f) {
            try {
                view.setLeftTopRightBottom(i10, i11, i12, i13);
            } catch (NoSuchMethodError unused) {
                f10803f = false;
            }
        }
    }
}
