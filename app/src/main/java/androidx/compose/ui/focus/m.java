package androidx.compose.ui.focus;

import java.util.Spliterator;
import j2.__NativeAlias_j1_bf2635;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f2377q = new a();

        a() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean m(q qVar) {
            return Boolean.valueOf(p1.q.a(qVar, 0, 1, null));
        }

        @Override
        public Object m(Object codexArg1) {
            return m((q) codexArg1);
        }
    }

    public static final boolean a(p1.n nVar) {
        int iA = __NativeAlias_j1_bf2635.a(Spliterator.IMMUTABLE);
        k1.n.c cVarB = nVar.B();
        z0.c cVar = null;
        while (cVarB != null) {
            if (cVarB instanceof q) {
                q qVar = (q) cVarB;
                return qVar.j2().q() ? p1.q.a(qVar, 0, 1, null) : w.k(qVar, d.f2344b.b(), a.f2377q);
            }
            if ((cVarB.D1() & iA) != 0 && (cVarB instanceof j2.n)) {
                int i10 = 0;
                for (k1.n.c cVarF2 = ((j2.n) cVarB).f2(); cVarF2 != null; cVarF2 = cVarF2.z1()) {
                    if ((cVarF2.D1() & iA) != 0) {
                        i10++;
                        if (i10 == 1) {
                            cVarB = cVarF2;
                        } else {
                            if (cVar == null) {
                                cVar = new z0.c(new k1.n.c[16], 0);
                            }
                            if (cVarB != null) {
                                cVar.b(cVarB);
                                cVarB = null;
                            }
                            cVar.b(cVarF2);
                        }
                    }
                }
                if (i10 == 1) {
                }
            }
            cVarB = j2.l.i(cVar);
        }
        if (!nVar.B().I1()) {
            g2.a.b("visitChildren called on an unattached node");
        }
        z0.c cVar2 = new z0.c(new k1.n.c[16], 0);
        k1.n.c cVarZ1 = nVar.B().z1();
        if (cVarZ1 == null) {
            j2.l.c(cVar2, nVar.B(), false);
        } else {
            cVar2.b(cVarZ1);
        }
        while (cVar2.n() != 0) {
            k1.n.c cVarI = (k1.n.c) cVar2.t(cVar2.n() - 1);
            if ((cVarI.y1() & iA) == 0) {
                j2.l.c(cVar2, cVarI, false);
            } else {
                while (cVarI != null) {
                    if ((cVarI.D1() & iA) != 0) {
                        z0.c cVar3 = null;
                        while (cVarI != null) {
                            if (cVarI instanceof q) {
                                q qVar2 = (q) cVarI;
                                return qVar2.j2().q() ? p1.q.a(qVar2, 0, 1, null) : w.k(qVar2, d.f2344b.b(), a.f2377q);
                            }
                            if ((cVarI.D1() & iA) != 0 && (cVarI instanceof j2.n)) {
                                int i11 = 0;
                                for (k1.n.c cVarF3 = ((j2.n) cVarI).f2(); cVarF3 != null; cVarF3 = cVarF3.z1()) {
                                    if ((cVarF3.D1() & iA) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            cVarI = cVarF3;
                                        } else {
                                            if (cVar3 == null) {
                                                cVar3 = new z0.c(new k1.n.c[16], 0);
                                            }
                                            if (cVarI != null) {
                                                cVar3.b(cVarI);
                                                cVarI = null;
                                            }
                                            cVar3.b(cVarF3);
                                        }
                                    }
                                }
                                if (i11 == 1) {
                                }
                            }
                            cVarI = j2.l.i(cVar3);
                        }
                        break;
                    }
                    cVarI = cVarI.z1();
                }
            }
        }
        return false;
    }
}
