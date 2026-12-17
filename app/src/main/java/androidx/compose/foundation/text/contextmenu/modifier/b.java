package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.ui.platform.r0;
import j2.h;
import j2.i;
import j2.n;
import l9.l;
import l9.p;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class b extends n implements h {
    private p F;

    public b(p pVar) {
        this.F = pVar;
        e2(new j0.a(new l() { // from class: androidx.compose.foundation.text.contextmenu.modifier.a
            @Override // l9.l
            public final Object m(Object obj) {
                return b.l2(b.this, (f0.a) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 l2(b bVar, f0.a aVar) {
        bVar.F.u(aVar, i.a(bVar, r0.g()));
        return n0.f23721a;
    }

    public final void m2(p pVar) {
        this.F = pVar;
    }
}
