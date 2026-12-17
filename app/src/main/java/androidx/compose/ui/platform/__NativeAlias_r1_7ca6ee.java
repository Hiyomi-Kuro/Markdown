package androidx.compose.ui.platform;

import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class __NativeAlias_r1_7ca6ee extends k1.n.c implements n2.a {
    private ViewGroup D;

    public __NativeAlias_r1_7ca6ee(ViewGroup viewGroup) {
        this.D = viewGroup;
    }

    @Override // n2.a
    public Object R(h2.q qVar, l9.a aVar, c9.e eVar) {
        long jE = h2.r.e(qVar);
        q1.g gVar = (q1.g) aVar.b();
        q1.g gVarR = gVar != null ? gVar.r(jE) : null;
        if (gVarR != null) {
            this.D.requestRectangleOnScreen(r1.p3.b(gVarR), false);
        }
        return y8.n0.f23721a;
    }

    public final void e2(ViewGroup viewGroup) {
        this.D = viewGroup;
    }
}
