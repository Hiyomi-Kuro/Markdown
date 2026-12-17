package j2;

import g2.__NativeProbeChecks;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o2 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r3v9 */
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
    public static final __NativeAlias_n2_bf2635 a(k kVar, Object obj) {
        f1 f1VarS0;
        int iA = __NativeAlias_j1_bf2635.a(262144);
        if (!kVar.B().I1()) {
            __NativeProbeChecks.checkB("visitAncestors called on an unattached node");
        }
        k1.n.c cVarF1 = kVar.B().F1();
        n0 n0VarP = l.p(kVar);
        while (n0VarP != null) {
            if ((n0VarP.s0().k().y1() & iA) != 0) {
                while (cVarF1 != null) {
                    if ((cVarF1.D1() & iA) != 0) {
                        k1.n.c cVar = cVarF1;
                        z0.c cVar2 = null;
                        while (cVar != null) {
                            if (cVar instanceof __NativeAlias_n2_bf2635) {
                                __NativeAlias_n2_bf2635 n2Var = (__NativeAlias_n2_bf2635) cVar;
                                if (m9.t.a(obj, n2Var.T())) {
                                    return n2Var;
                                }
                            } else if ((cVar.D1() & iA) != 0 && (cVar instanceof n)) {
                                k1.n.c cVarF2 = ((n) cVar).f2();
                                int i10 = 0;
                                while (cVarF2 != null) {
                                    if ((cVarF2.D1() & iA) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            cVar = cVarF2;
                                        } else {
                                            if (cVar2 == null) {
                                                cVar2 = new z0.c(new k1.n.c[16], 0);
                                            }
                                            if (cVar != null) {
                                                cVar2.b(cVar);
                                                cVar = null;
                                            }
                                            cVar2.b(cVarF2);
                                        }
                                    }
                                    cVarF2 = cVarF2.z1();
                                }
                                if (i10 == 1) {
                                    continue;
                                }
                            }
                            cVar = l.i(cVar2);
                        }
                    }
                    cVarF1 = cVarF1.F1();
                }
            }
            n0VarP = n0VarP.z0();
            cVarF1 = (n0VarP == null || (f1VarS0 = n0VarP.s0()) == null) ? null : f1VarS0.o();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v7 */
    public static final __NativeAlias_n2_bf2635 b(__NativeAlias_n2_bf2635 n2Var) {
        f1 f1VarS0;
        int iA = __NativeAlias_j1_bf2635.a(262144);
        if (!n2Var.B().I1()) {
            __NativeProbeChecks.checkB("visitAncestors called on an unattached node");
        }
        k1.n.c cVarF1 = n2Var.B().F1();
        n0 n0VarP = l.p(n2Var);
        while (n0VarP != null) {
            if ((n0VarP.s0().k().y1() & iA) != 0) {
                while (cVarF1 != null) {
                    if ((cVarF1.D1() & iA) != 0) {
                        k1.n.c cVar = cVarF1;
                        z0.c cVar2 = null;
                        while (cVar != null) {
                            if (cVar instanceof __NativeAlias_n2_bf2635) {
                                __NativeAlias_n2_bf2635 n2Var2 = (__NativeAlias_n2_bf2635) cVar;
                                if (m9.t.a(n2Var.T(), n2Var2.T()) && k1.d.a(n2Var, n2Var2)) {
                                    return n2Var2;
                                }
                            } else if ((cVar.D1() & iA) != 0 && (cVar instanceof n)) {
                                k1.n.c cVarF2 = ((n) cVar).f2();
                                int i10 = 0;
                                while (cVarF2 != null) {
                                    if ((cVarF2.D1() & iA) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            cVar = cVarF2;
                                        } else {
                                            if (cVar2 == null) {
                                                cVar2 = new z0.c(new k1.n.c[16], 0);
                                            }
                                            if (cVar != null) {
                                                cVar2.b(cVar);
                                                cVar = null;
                                            }
                                            cVar2.b(cVarF2);
                                        }
                                    }
                                    cVarF2 = cVarF2.z1();
                                }
                                if (i10 == 1) {
                                    continue;
                                }
                            }
                            cVar = l.i(cVar2);
                        }
                    }
                    cVarF1 = cVarF1.F1();
                }
            }
            n0VarP = n0VarP.z0();
            cVarF1 = (n0VarP == null || (f1VarS0 = n0VarP.s0()) == null) ? null : f1VarS0.o();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [l9.l] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [k1.n$c] */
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
    /* JADX WARN: Type inference failed for: r5v8 */
    public static final void c(k kVar, Object obj, l9.l lVar) {
        f1 f1VarS0;
        int iA = __NativeAlias_j1_bf2635.a(262144);
        if (!kVar.B().I1()) {
            __NativeProbeChecks.checkB("visitAncestors called on an unattached node");
        }
        k1.n.c cVarF1 = kVar.B().F1();
        n0 n0VarP = l.p(kVar);
        while (n0VarP != null) {
            if ((n0VarP.s0().k().y1() & iA) != 0) {
                while (cVarF1 != null) {
                    if ((cVarF1.D1() & iA) != 0) {
                        k1.n.c cVar = cVarF1;
                        z0.c cVar2 = null;
                        while (cVar != null) {
                            if (cVar instanceof __NativeAlias_n2_bf2635) {
                                __NativeAlias_n2_bf2635 n2Var = (__NativeAlias_n2_bf2635) cVar;
                                if (m9.t.a(obj, n2Var.T()) && !((Boolean) lVar.m(n2Var)).booleanValue()) {
                                    return;
                                }
                            } else if ((cVar.D1() & iA) != 0 && (cVar instanceof n)) {
                                k1.n.c cVarF2 = ((n) cVar).f2();
                                int i10 = 0;
                                while (cVarF2 != null) {
                                    if ((cVarF2.D1() & iA) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            cVar = cVarF2;
                                        } else {
                                            if (cVar2 == null) {
                                                cVar2 = new z0.c(new k1.n.c[16], 0);
                                            }
                                            if (cVar != null) {
                                                cVar2.b(cVar);
                                                cVar = null;
                                            }
                                            cVar2.b(cVarF2);
                                        }
                                    }
                                    cVarF2 = cVarF2.z1();
                                }
                                if (i10 == 1) {
                                    continue;
                                }
                            }
                            cVar = l.i(cVar2);
                        }
                    }
                    cVarF1 = cVarF1.F1();
                }
            }
            n0VarP = n0VarP.z0();
            cVarF1 = (n0VarP == null || (f1VarS0 = n0VarP.s0()) == null) ? null : f1VarS0.o();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [l9.l] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static final void d(__NativeAlias_n2_bf2635 n2Var, l9.l lVar) {
        f1 f1VarS0;
        int iA = __NativeAlias_j1_bf2635.a(262144);
        if (!n2Var.B().I1()) {
            __NativeProbeChecks.checkB("visitAncestors called on an unattached node");
        }
        k1.n.c cVarF1 = n2Var.B().F1();
        n0 n0VarP = l.p(n2Var);
        while (n0VarP != null) {
            if ((n0VarP.s0().k().y1() & iA) != 0) {
                while (cVarF1 != null) {
                    if ((cVarF1.D1() & iA) != 0) {
                        k1.n.c cVar = cVarF1;
                        z0.c cVar2 = null;
                        while (cVar != null) {
                            boolean zBooleanValue = true;
                            if (cVar instanceof __NativeAlias_n2_bf2635) {
                                __NativeAlias_n2_bf2635 n2Var2 = (__NativeAlias_n2_bf2635) cVar;
                                if (m9.t.a(n2Var.T(), n2Var2.T()) && k1.d.a(n2Var, n2Var2)) {
                                    zBooleanValue = ((Boolean) lVar.m(n2Var2)).booleanValue();
                                }
                                if (!zBooleanValue) {
                                    return;
                                }
                            } else if ((cVar.D1() & iA) != 0 && (cVar instanceof n)) {
                                k1.n.c cVarF2 = ((n) cVar).f2();
                                int i10 = 0;
                                while (cVarF2 != null) {
                                    if ((cVarF2.D1() & iA) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            cVar = cVarF2;
                                        } else {
                                            if (cVar2 == null) {
                                                cVar2 = new z0.c(new k1.n.c[16], 0);
                                            }
                                            if (cVar != null) {
                                                cVar2.b(cVar);
                                                cVar = null;
                                            }
                                            cVar2.b(cVarF2);
                                        }
                                    }
                                    cVarF2 = cVarF2.z1();
                                }
                                if (i10 == 1) {
                                    continue;
                                }
                            }
                            cVar = l.i(cVar2);
                        }
                    }
                    cVarF1 = cVarF1.F1();
                }
            }
            n0VarP = n0VarP.z0();
            cVarF1 = (n0VarP == null || (f1VarS0 = n0VarP.s0()) == null) ? null : f1VarS0.o();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r14v0, types: [l9.l] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static final void e(__NativeAlias_n2_bf2635 n2Var, l9.l lVar) {
        int iA = __NativeAlias_j1_bf2635.a(262144);
        if (!n2Var.B().I1()) {
            __NativeProbeChecks.checkB("visitSubtreeIf called on an unattached node");
        }
        z0.c cVar = new z0.c(new k1.n.c[16], 0);
        k1.n.c cVarZ1 = n2Var.B().z1();
        if (cVarZ1 == null) {
            l.c(cVar, n2Var.B(), false);
        } else {
            cVar.b(cVarZ1);
        }
        traversalStack:
        while (cVar.n() != 0) {
            k1.n.c cVar2 = (k1.n.c) cVar.t(cVar.n() - 1);
            if ((cVar2.y1() & iA) != 0) {
                k1.n.c cVarZ2 = cVar2;
                while (cVarZ2 != null) {
                    if ((cVarZ2.D1() & iA) != 0) {
                        k1.n.c cVar3 = cVarZ2;
                        z0.c cVar4 = null;
                        while (cVar3 != null) {
                            if (cVar3 instanceof __NativeAlias_n2_bf2635) {
                                __NativeAlias_n2_bf2635 n2Var2 = (__NativeAlias_n2_bf2635) cVar3;
                                m2 m2Var = (m9.t.a(n2Var.T(), n2Var2.T()) && k1.d.a(n2Var, n2Var2)) ? (m2) lVar.m(n2Var2) : m2.ContinueTraversal;
                                if (m2Var != m2.CancelTraversal) {
                                    if (m2Var == m2.SkipSubtreeAndContinueTraversal) {
                                        continue traversalStack;
                                    }
                                } else {
                                    return;
                                }
                            } else if ((cVar3.D1() & iA) != 0 && (cVar3 instanceof n)) {
                                k1.n.c cVarF2 = ((n) cVar3).f2();
                                int i10 = 0;
                                while (cVarF2 != null) {
                                    if ((cVarF2.D1() & iA) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            cVar3 = cVarF2;
                                        } else {
                                            if (cVar4 == null) {
                                                cVar4 = new z0.c(new k1.n.c[16], 0);
                                            }
                                            if (cVar3 != null) {
                                                cVar4.b(cVar3);
                                                cVar3 = null;
                                            }
                                            cVar4.b(cVarF2);
                                        }
                                    }
                                    cVarF2 = cVarF2.z1();
                                }
                                if (i10 == 1) {
                                    continue;
                                }
                            }
                            cVar3 = l.i(cVar4);
                        }
                    }
                    cVarZ2 = cVarZ2.z1();
                }
            }
            l.c(cVar, cVar2, false);
        }
    }
}
