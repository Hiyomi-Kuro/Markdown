package q2;

import j2.f1;
import j2.f2;
import j2.__NativeAlias_j1_bf2635;
import j2.n0;
import kotlin.time.InstantKt;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s {
    /* JADX WARN: Code duplicated, block: B:36:0x0075 A[LOOP:0: B:5:0x0016->B:36:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x007a A[EDGE_INSN: B:44:0x007a->B:37:0x007a BREAK  A[LOOP:0: B:5:0x0016->B:36:0x0075], SYNTHETIC] */
    public static final r a(n0 n0Var, boolean z10) {
        f1 f1VarS0 = n0Var.s0();
        int iA = __NativeAlias_j1_bf2635.a(8);
        Object obj = null;
        if ((j2.f1.c(f1VarS0) & iA) != 0) {
            loop0: for (k1.n.c cVarK = f1VarS0.k(); cVarK != null; cVarK = cVarK.z1()) {
                if ((cVarK.D1() & iA) == 0) {
                    if ((cVarK.y1() & iA) != 0) {
                        break;
                    }
                } else {
                    k1.n.c cVarI = cVarK;
                    z0.c cVar = null;
                    while (cVarI != null) {
                        if (cVarI instanceof f2) {
                            obj = cVarI;
                            break loop0;
                        }
                        if ((cVarI.D1() & iA) != 0 && (cVarI instanceof j2.n)) {
                            int i10 = 0;
                            for (k1.n.c cVarF2 = ((j2.n) cVarI).f2(); cVarF2 != null; cVarF2 = cVarF2.z1()) {
                                if ((cVarF2.D1() & iA) != 0) {
                                    i10++;
                                    if (i10 == 1) {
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
                            if (i10 == 1) {
                            }
                        }
                        cVarI = j2.l.i(cVar);
                    }
                    if ((cVarK.y1() & iA) != 0) {
                        break;
                    }
                }
            }
        }
        m9.t.b(obj);
        k1.n.c cVarB = ((f2) obj).B();
        k kVarC = n0Var.c();
        if (kVarC == null) {
            kVarC = new k();
        }
        return new r(cVarB, z10, n0Var, kVarC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(r rVar) {
        return rVar.q() + 2000000000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f f(r rVar) {
        return (f) l.a(rVar.y(), w.f16720a.B());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int g(r rVar) {
        return rVar.q() + InstantKt.NANOS_PER_SECOND;
    }
}
