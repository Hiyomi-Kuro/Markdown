package p1;

import java.util.Spliterator;
import j2.__NativeAlias_j1_bf2635;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {
    public static final void a(l lVar) {
        int iA = __NativeAlias_j1_bf2635.a(Spliterator.IMMUTABLE);
        if (!lVar.B().I1()) {
            g2.a.b("visitChildren called on an unattached node");
        }
        z0.c cVar = new z0.c(new k1.n.c[16], 0);
        k1.n.c cVarZ1 = lVar.B().z1();
        if (cVarZ1 == null) {
            j2.l.c(cVar, lVar.B(), false);
        } else {
            cVar.b(cVarZ1);
        }
        while (cVar.n() != 0) {
            k1.n.c cVarI = (k1.n.c) cVar.t(cVar.n() - 1);
            if ((cVarI.y1() & iA) == 0) {
                j2.l.c(cVar, cVarI, false);
            } else {
                while (cVarI != null) {
                    if ((cVarI.D1() & iA) != 0) {
                        z0.c cVar2 = null;
                        while (cVarI != null) {
                            if (cVarI instanceof androidx.compose.ui.focus.q) {
                                r.a((androidx.compose.ui.focus.q) cVarI);
                            } else if ((cVarI.D1() & iA) != 0 && (cVarI instanceof j2.n)) {
                                int i10 = 0;
                                for (k1.n.c cVarF2 = ((j2.n) cVarI).f2(); cVarF2 != null; cVarF2 = cVarF2.z1()) {
                                    if ((cVarF2.D1() & iA) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            cVarI = cVarF2;
                                        } else {
                                            if (cVar2 == null) {
                                                cVar2 = new z0.c(new k1.n.c[16], 0);
                                            }
                                            if (cVarI != null) {
                                                cVar2.b(cVarI);
                                                cVarI = null;
                                            }
                                            cVar2.b(cVarF2);
                                        }
                                    }
                                }
                                if (i10 == 1) {
                                }
                            }
                            cVarI = j2.l.i(cVar2);
                        }
                        break;
                    }
                    cVarI = cVarI.z1();
                }
            }
        }
    }
}
