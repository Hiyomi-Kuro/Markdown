package r1;

import android.graphics.Canvas;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m1 f17172a = new m1();

    private m1() {
    }

    public final void a(Canvas canvas, boolean z10) {
        if (z10) {
            canvas.enableZ();
        } else {
            canvas.disableZ();
        }
    }
}
