package androidx.compose.ui.focus;

import java.util.Spliterator;
import j2.f1;
import j2.__NativeAlias_j1_bf2635;
import j2.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final Object a(q qVar, int i10, l9.l lVar) {
        k1.n.c cVarI;
        f1 f1VarS0;
        int iA = __NativeAlias_j1_bf2635.a(Spliterator.IMMUTABLE);
        if (!qVar.B().I1()) {
            g2.a.b("visitAncestors called on an unattached node");
        }
        k1.n.c cVarF1 = qVar.B().F1();
        n0 n0VarP = j2.l.p(qVar);
        loop0: while (true) {
            if (n0VarP == null) {
                cVarI = null;
                break;
            }
            if ((n0VarP.s0().k().y1() & iA) != 0) {
                while (cVarF1 != null) {
                    if ((cVarF1.D1() & iA) != 0) {
                        cVarI = cVarF1;
                        z0.c cVar = null;
                        while (cVarI != null) {
                            if (cVarI instanceof q) {
                                break loop0;
                            }
                            if ((cVarI.D1() & iA) != 0 && (cVarI instanceof j2.n)) {
                                int i11 = 0;
                                for (k1.n.c cVarF2 = ((j2.n) cVarI).f2(); cVarF2 != null; cVarF2 = cVarF2.z1()) {
                                    if ((cVarF2.D1() & iA) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            cVarI = cVarF2;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new z0.c(new k1.n.c[16], 0);
                                            }
                                            if (cVarI != null) {
                                                cVar.b(cVarI);
                                                cVarI = null;
                                            }
                                            cVar.b(cVarF2);
                                        }
                                    }
                                }
                                if (i11 == 1) {
                                }
                            }
                            cVarI = j2.l.i(cVar);
                        }
                    }
                    cVarF1 = cVarF1.F1();
                }
            }
            n0VarP = n0VarP.z0();
            cVarF1 = (n0VarP == null || (f1VarS0 = n0VarP.s0()) == null) ? null : f1VarS0.o();
        }
        q qVar2 = (q) cVarI;
        if (qVar2 != null) {
            qVar2.k2();
            qVar.k2();
            if (m9.t.a(null, null)) {
                return null;
            }
        }
        qVar.k2();
        return null;
    }
}
