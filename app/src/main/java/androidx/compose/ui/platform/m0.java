package androidx.compose.ui.platform;

import android.content.Context;
import android.view.PointerIcon;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m0 f2992a = new m0();

    private m0() {
    }

    public final void a(View view, d2.y yVar) {
        PointerIcon pointerIconB = b(view.getContext(), yVar);
        if (m9.t.a(view.getPointerIcon(), pointerIconB)) {
            return;
        }
        view.setPointerIcon(pointerIconB);
    }

    public final PointerIcon b(Context context, d2.y yVar) {
        return yVar instanceof d2.a ? PointerIcon.getSystemIcon(context, ((d2.a) yVar).a()) : PointerIcon.getSystemIcon(context, 1000);
    }
}
