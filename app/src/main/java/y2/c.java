package y2;

import android.view.inputmethod.CursorAnchorInfo;
import t2.s2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f23445a = new c();

    private c() {
    }

    public static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder builder, s2 s2Var, q1.g gVar) {
        int iR;
        int iR2;
        if (!gVar.o() && (iR = s2Var.r(gVar.k())) <= (iR2 = s2Var.r(gVar.e()))) {
            while (true) {
                builder.addVisibleLineBounds(s2Var.s(iR), s2Var.v(iR), s2Var.t(iR), s2Var.m(iR));
                if (iR == iR2) {
                    break;
                }
                iR++;
            }
        }
        return builder;
    }
}
