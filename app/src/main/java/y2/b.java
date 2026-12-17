package y2;

import android.view.inputmethod.CursorAnchorInfo;
import n0.b0;
import r1.p3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f23441a = new b();

    private b() {
    }

    public static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder builder, q1.g gVar) {
        return builder.setEditorBoundsInfo(b0.a().setEditorBounds(p3.c(gVar)).setHandwritingBounds(p3.c(gVar)).build());
    }
}
