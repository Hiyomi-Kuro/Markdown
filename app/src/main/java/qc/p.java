package qc;

import oc.e0;
import oc.j0;
import oc.l0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p {
    public static final s a(j0 j0Var, c9.i iVar, int i10, a aVar, l0 l0Var, l9.l lVar, l9.p pVar) {
        q qVar = new q(e0.e(j0Var, iVar), g.b(i10, aVar, null, 4, null));
        if (lVar != null) {
            qVar.V(lVar);
        }
        qVar.g1(l0Var, qVar, pVar);
        return qVar;
    }

    public static /* synthetic */ s b(j0 j0Var, c9.i iVar, int i10, a aVar, l0 l0Var, l9.l lVar, l9.p pVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            iVar = c9.j.f7120p;
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            aVar = a.SUSPEND;
        }
        if ((i11 & 8) != 0) {
            l0Var = l0.DEFAULT;
        }
        if ((i11 & 16) != 0) {
            lVar = null;
        }
        l9.l lVar2 = lVar;
        return a(j0Var, iVar, i10, aVar, l0Var, lVar2, pVar);
    }
}
