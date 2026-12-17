package i2;

import j2.f1;
import j2.__NativeAlias_j1_bf2635;
import j2.n0;
import k1.n;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class h {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    public static Object a(i iVar, c cVar) {
        f1 f1VarS0;
        if (!iVar.B().I1()) {
            g2.a.a("ModifierLocal accessed from an unattached node");
        }
        int iA = __NativeAlias_j1_bf2635.a(32);
        if (!iVar.B().I1()) {
            g2.a.b("visitAncestors called on an unattached node");
        }
        n.c cVarF1 = iVar.B().F1();
        n0 n0VarP = j2.l.p(iVar);
        while (n0VarP != null) {
            if ((n0VarP.s0().k().y1() & iA) != 0) {
                while (cVarF1 != null) {
                    if ((cVarF1.D1() & iA) != 0) {
                        n.c cVar2 = cVarF1;
                        z0.c cVar3 = null;
                        while (cVar2 != null) {
                            if (cVar2 instanceof i) {
                                i iVar2 = (i) cVar2;
                                if (iVar2.G0().a(cVar)) {
                                    return iVar2.G0().b(cVar);
                                }
                            } else if ((cVar2.D1() & iA) != 0 && (cVar2 instanceof j2.n)) {
                                n.c cVarF2 = ((j2.n) cVar2).f2();
                                int i10 = 0;
                                while (cVarF2 != null) {
                                    if ((cVarF2.D1() & iA) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            cVar2 = cVarF2;
                                        } else {
                                            if (cVar3 == null) {
                                                cVar3 = new z0.c(new n.c[16], 0);
                                            }
                                            if (cVar2 != null) {
                                                cVar3.b(cVar2);
                                                cVar2 = null;
                                            }
                                            cVar3.b(cVarF2);
                                        }
                                    }
                                    cVarF2 = cVarF2.z1();
                                }
                                if (i10 == 1) {
                                    continue;
                                }
                            }
                            cVar2 = j2.l.i(cVar3);
                        }
                    }
                    cVarF1 = cVarF1.F1();
                }
            }
            n0VarP = n0VarP.z0();
            cVarF1 = (n0VarP == null || (f1VarS0 = n0VarP.s0()) == null) ? null : f1VarS0.o();
        }
        return cVar.a().b();
    }

    public static g b(i iVar) {
        return b.f11813a;
    }
}
