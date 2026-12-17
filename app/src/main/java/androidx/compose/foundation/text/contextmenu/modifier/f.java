package androidx.compose.foundation.text.contextmenu.modifier;

import h2.q;
import h2.r;
import j0.h;
import k1.n;
import l9.l;
import q1.g;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static final n a(n nVar, h hVar, l lVar, l lVar2, l lVar3) {
        return nVar.e(new TextContextMenuToolbarHandlerElement(hVar, lVar, lVar2, lVar3));
    }

    public static final g b(g gVar, q qVar, q qVar2) {
        if (!qVar.f() || !qVar2.f()) {
            return g.f16611e.a();
        }
        return q1.h.b(qVar2.K(r.d(qVar), gVar.l()), gVar.j());
    }
}
