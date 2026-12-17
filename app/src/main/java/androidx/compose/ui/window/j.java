package androidx.compose.ui.window;

import android.graphics.Rect;
import android.view.View;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class j extends k {
    @Override // androidx.compose.ui.window.k, androidx.compose.ui.window.h
    public void b(View view, int i10, int i11) {
        view.setSystemGestureExclusionRects(u.r(new Rect(0, 0, i10, i11)));
    }
}
