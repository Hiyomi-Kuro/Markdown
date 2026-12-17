package m3;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b.a f14317a = new b.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f14318b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f14319c = 0;

    private static boolean a(int i10, l3.e eVar) {
        l3.e.b bVar;
        l3.e.b bVar2;
        l3.e.b bVarA = eVar.A();
        l3.e.b bVarT = eVar.T();
        l3.f fVar = eVar.K() != null ? (l3.f) eVar.K() : null;
        if (fVar != null) {
            fVar.A();
            l3.e.b bVar3 = l3.e.b.FIXED;
        }
        if (fVar != null) {
            fVar.T();
            l3.e.b bVar4 = l3.e.b.FIXED;
        }
        l3.e.b bVar5 = l3.e.b.FIXED;
        boolean z10 = bVarA == bVar5 || eVar.n0() || bVarA == l3.e.b.WRAP_CONTENT || (bVarA == (bVar2 = l3.e.b.MATCH_CONSTRAINT) && eVar.f13718w == 0 && eVar.f13681d0 == 0.0f && eVar.a0(0)) || (bVarA == bVar2 && eVar.f13718w == 1 && eVar.d0(0, eVar.W()));
        boolean z11 = bVarT == bVar5 || eVar.o0() || bVarT == l3.e.b.WRAP_CONTENT || (bVarT == (bVar = l3.e.b.MATCH_CONSTRAINT) && eVar.f13720x == 0 && eVar.f13681d0 == 0.0f && eVar.a0(1)) || (bVarT == bVar && eVar.f13720x == 1 && eVar.d0(1, eVar.x()));
        if (eVar.f13681d0 <= 0.0f || !(z10 || z11)) {
            return z10 && z11;
        }
        return true;
    }

    private static void b(int i10, l3.e eVar, b.InterfaceC0265b interfaceC0265b, boolean z10) {
        l3.d dVar;
        l3.d dVar2;
        l3.d dVar3;
        l3.d dVar4;
        if (eVar.g0()) {
            return;
        }
        f14318b++;
        if (!(eVar instanceof l3.f) && eVar.m0()) {
            int i11 = i10 + 1;
            if (a(i11, eVar)) {
                l3.f.S1(i11, eVar, interfaceC0265b, new b.a(), b.a.f14271k);
            }
        }
        l3.d dVarO = eVar.o(l3.d.b.LEFT);
        l3.d dVarO2 = eVar.o(l3.d.b.RIGHT);
        int iE = dVarO.e();
        int iE2 = dVarO2.e();
        if (dVarO.d() != null && dVarO.n()) {
            for (l3.d dVar5 : (java.lang.Iterable<l3.d>) dVarO.d()) {
                l3.e eVar2 = dVar5.f13657d;
                int i12 = i10 + 1;
                boolean zA = a(i12, eVar2);
                if (eVar2.m0() && zA) {
                    l3.f.S1(i12, eVar2, interfaceC0265b, new b.a(), b.a.f14271k);
                }
                boolean z11 = (dVar5 == eVar2.O && (dVar4 = eVar2.Q.f13659f) != null && dVar4.n()) || (dVar5 == eVar2.Q && (dVar3 = eVar2.O.f13659f) != null && dVar3.n());
                l3.e.b bVarA = eVar2.A();
                l3.e.b bVar = l3.e.b.MATCH_CONSTRAINT;
                if (bVarA != bVar || zA) {
                    if (!eVar2.m0()) {
                        l3.d dVar6 = eVar2.O;
                        if (dVar5 == dVar6 && eVar2.Q.f13659f == null) {
                            int iF = dVar6.f() + iE;
                            eVar2.F0(iF, eVar2.W() + iF);
                            b(i12, eVar2, interfaceC0265b, z10);
                        } else {
                            l3.d dVar7 = eVar2.Q;
                            if (dVar5 == dVar7 && dVar6.f13659f == null) {
                                int iF2 = iE - dVar7.f();
                                eVar2.F0(iF2 - eVar2.W(), iF2);
                                b(i12, eVar2, interfaceC0265b, z10);
                            } else if (z11 && !eVar2.i0()) {
                                d(i12, interfaceC0265b, eVar2, z10);
                            }
                        }
                    }
                } else if (eVar2.A() == bVar && eVar2.A >= 0 && eVar2.f13724z >= 0 && ((eVar2.V() == 8 || (eVar2.f13718w == 0 && eVar2.v() == 0.0f)) && !eVar2.i0() && !eVar2.l0() && z11 && !eVar2.i0())) {
                    e(i12, eVar, interfaceC0265b, eVar2, z10);
                }
            }
        }
        if (eVar instanceof l3.h) {
            return;
        }
        if (dVarO2.d() != null && dVarO2.n()) {
            for (l3.d dVar8 : (java.lang.Iterable<l3.d>) dVarO2.d()) {
                l3.e eVar3 = dVar8.f13657d;
                int i13 = i10 + 1;
                boolean zA2 = a(i13, eVar3);
                if (eVar3.m0() && zA2) {
                    l3.f.S1(i13, eVar3, interfaceC0265b, new b.a(), b.a.f14271k);
                }
                boolean z12 = (dVar8 == eVar3.O && (dVar2 = eVar3.Q.f13659f) != null && dVar2.n()) || (dVar8 == eVar3.Q && (dVar = eVar3.O.f13659f) != null && dVar.n());
                l3.e.b bVarA2 = eVar3.A();
                l3.e.b bVar2 = l3.e.b.MATCH_CONSTRAINT;
                if (bVarA2 != bVar2 || zA2) {
                    if (!eVar3.m0()) {
                        l3.d dVar9 = eVar3.O;
                        if (dVar8 == dVar9 && eVar3.Q.f13659f == null) {
                            int iF3 = dVar9.f() + iE2;
                            eVar3.F0(iF3, eVar3.W() + iF3);
                            b(i13, eVar3, interfaceC0265b, z10);
                        } else {
                            l3.d dVar10 = eVar3.Q;
                            if (dVar8 == dVar10 && dVar9.f13659f == null) {
                                int iF4 = iE2 - dVar10.f();
                                eVar3.F0(iF4 - eVar3.W(), iF4);
                                b(i13, eVar3, interfaceC0265b, z10);
                            } else if (z12 && !eVar3.i0()) {
                                d(i13, interfaceC0265b, eVar3, z10);
                            }
                        }
                    }
                } else if (eVar3.A() == bVar2 && eVar3.A >= 0 && eVar3.f13724z >= 0 && (eVar3.V() == 8 || (eVar3.f13718w == 0 && eVar3.v() == 0.0f))) {
                    if (!eVar3.i0() && !eVar3.l0() && z12 && !eVar3.i0()) {
                        e(i13, eVar, interfaceC0265b, eVar3, z10);
                    }
                }
            }
        }
        eVar.q0();
    }

    private static void c(int i10, l3.a aVar, b.InterfaceC0265b interfaceC0265b, int i11, boolean z10) {
        if (aVar.t1()) {
            if (i11 == 0) {
                b(i10 + 1, aVar, interfaceC0265b, z10);
            } else {
                i(i10 + 1, aVar, interfaceC0265b);
            }
        }
    }

    private static void d(int i10, b.InterfaceC0265b interfaceC0265b, l3.e eVar, boolean z10) {
        float fY = eVar.y();
        int iE = eVar.O.f13659f.e();
        int iE2 = eVar.Q.f13659f.e();
        int iF = eVar.O.f() + iE;
        int iF2 = iE2 - eVar.Q.f();
        if (iE == iE2) {
            fY = 0.5f;
        } else {
            iE = iF;
            iE2 = iF2;
        }
        int iW = eVar.W();
        int i11 = (iE2 - iE) - iW;
        if (iE > iE2) {
            i11 = (iE - iE2) - iW;
        }
        int i12 = ((int) (i11 > 0 ? (fY * i11) + 0.5f : fY * i11)) + iE;
        int i13 = i12 + iW;
        if (iE > iE2) {
            i13 = i12 - iW;
        }
        eVar.F0(i12, i13);
        b(i10 + 1, eVar, interfaceC0265b, z10);
    }

    private static void e(int i10, l3.e eVar, b.InterfaceC0265b interfaceC0265b, l3.e eVar2, boolean z10) {
        float fY = eVar2.y();
        int iE = eVar2.O.f13659f.e() + eVar2.O.f();
        int iE2 = eVar2.Q.f13659f.e() - eVar2.Q.f();
        if (iE2 >= iE) {
            int iW = eVar2.W();
            if (eVar2.V() != 8) {
                int i11 = eVar2.f13718w;
                if (i11 == 2) {
                    iW = (int) (eVar2.y() * 0.5f * (eVar instanceof l3.f ? eVar.W() : eVar.K().W()));
                } else if (i11 == 0) {
                    iW = iE2 - iE;
                }
                iW = Math.max(eVar2.f13724z, iW);
                int i12 = eVar2.A;
                if (i12 > 0) {
                    iW = Math.min(i12, iW);
                }
            }
            int i13 = iE + ((int) ((fY * ((iE2 - iE) - iW)) + 0.5f));
            eVar2.F0(i13, iW + i13);
            b(i10 + 1, eVar2, interfaceC0265b, z10);
        }
    }

    private static void f(int i10, b.InterfaceC0265b interfaceC0265b, l3.e eVar) {
        float fR = eVar.R();
        int iE = eVar.P.f13659f.e();
        int iE2 = eVar.R.f13659f.e();
        int iF = eVar.P.f() + iE;
        int iF2 = iE2 - eVar.R.f();
        if (iE == iE2) {
            fR = 0.5f;
        } else {
            iE = iF;
            iE2 = iF2;
        }
        int iX = eVar.x();
        int i11 = (iE2 - iE) - iX;
        if (iE > iE2) {
            i11 = (iE - iE2) - iX;
        }
        int i12 = (int) (i11 > 0 ? (fR * i11) + 0.5f : fR * i11);
        int i13 = iE + i12;
        int i14 = i13 + iX;
        if (iE > iE2) {
            i13 = iE - i12;
            i14 = i13 - iX;
        }
        eVar.I0(i13, i14);
        i(i10 + 1, eVar, interfaceC0265b);
    }

    private static void g(int i10, l3.e eVar, b.InterfaceC0265b interfaceC0265b, l3.e eVar2) {
        float fR = eVar2.R();
        int iE = eVar2.P.f13659f.e() + eVar2.P.f();
        int iE2 = eVar2.R.f13659f.e() - eVar2.R.f();
        if (iE2 >= iE) {
            int iX = eVar2.x();
            if (eVar2.V() != 8) {
                int i11 = eVar2.f13720x;
                if (i11 == 2) {
                    iX = (int) (fR * 0.5f * (eVar instanceof l3.f ? eVar.x() : eVar.K().x()));
                } else if (i11 == 0) {
                    iX = iE2 - iE;
                }
                iX = Math.max(eVar2.C, iX);
                int i12 = eVar2.D;
                if (i12 > 0) {
                    iX = Math.min(i12, iX);
                }
            }
            int i13 = iE + ((int) ((fR * ((iE2 - iE) - iX)) + 0.5f));
            eVar2.I0(i13, iX + i13);
            i(i10 + 1, eVar2, interfaceC0265b);
        }
    }

    public static void h(l3.f fVar, b.InterfaceC0265b interfaceC0265b) {
        l3.e.b bVarA = fVar.A();
        l3.e.b bVarT = fVar.T();
        f14318b = 0;
        f14319c = 0;
        fVar.v0();
        ArrayList arrayListR1 = fVar.r1();
        int size = arrayListR1.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((l3.e) arrayListR1.get(i10)).v0();
        }
        boolean zP1 = fVar.P1();
        if (bVarA == l3.e.b.FIXED) {
            fVar.F0(0, fVar.W());
        } else {
            fVar.G0(0);
        }
        boolean z10 = false;
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            l3.e eVar = (l3.e) arrayListR1.get(i11);
            if (eVar instanceof l3.h) {
                l3.h hVar = (l3.h) eVar;
                if (hVar.s1() == 1) {
                    if (hVar.t1() != -1) {
                        hVar.w1(hVar.t1());
                    } else if (hVar.u1() != -1 && fVar.n0()) {
                        hVar.w1(fVar.W() - hVar.u1());
                    } else if (fVar.n0()) {
                        hVar.w1((int) ((hVar.v1() * fVar.W()) + 0.5f));
                    }
                    z10 = true;
                }
            } else if ((eVar instanceof l3.a) && ((l3.a) eVar).x1() == 0) {
                z11 = true;
            }
        }
        if (z10) {
            for (int i12 = 0; i12 < size; i12++) {
                l3.e eVar2 = (l3.e) arrayListR1.get(i12);
                if (eVar2 instanceof l3.h) {
                    l3.h hVar2 = (l3.h) eVar2;
                    if (hVar2.s1() == 1) {
                        b(0, hVar2, interfaceC0265b, zP1);
                    }
                }
            }
        }
        b(0, fVar, interfaceC0265b, zP1);
        if (z11) {
            for (int i13 = 0; i13 < size; i13++) {
                l3.e eVar3 = (l3.e) arrayListR1.get(i13);
                if (eVar3 instanceof l3.a) {
                    l3.a aVar = (l3.a) eVar3;
                    if (aVar.x1() == 0) {
                        c(0, aVar, interfaceC0265b, 0, zP1);
                    }
                }
            }
        }
        if (bVarT == l3.e.b.FIXED) {
            fVar.I0(0, fVar.x());
        } else {
            fVar.H0(0);
        }
        boolean z12 = false;
        boolean z13 = false;
        for (int i14 = 0; i14 < size; i14++) {
            l3.e eVar4 = (l3.e) arrayListR1.get(i14);
            if (eVar4 instanceof l3.h) {
                l3.h hVar3 = (l3.h) eVar4;
                if (hVar3.s1() == 0) {
                    if (hVar3.t1() != -1) {
                        hVar3.w1(hVar3.t1());
                    } else if (hVar3.u1() != -1 && fVar.o0()) {
                        hVar3.w1(fVar.x() - hVar3.u1());
                    } else if (fVar.o0()) {
                        hVar3.w1((int) ((hVar3.v1() * fVar.x()) + 0.5f));
                    }
                    z12 = true;
                }
            } else if ((eVar4 instanceof l3.a) && ((l3.a) eVar4).x1() == 1) {
                z13 = true;
            }
        }
        if (z12) {
            for (int i15 = 0; i15 < size; i15++) {
                l3.e eVar5 = (l3.e) arrayListR1.get(i15);
                if (eVar5 instanceof l3.h) {
                    l3.h hVar4 = (l3.h) eVar5;
                    if (hVar4.s1() == 0) {
                        i(1, hVar4, interfaceC0265b);
                    }
                }
            }
        }
        i(0, fVar, interfaceC0265b);
        if (z13) {
            for (int i16 = 0; i16 < size; i16++) {
                l3.e eVar6 = (l3.e) arrayListR1.get(i16);
                if (eVar6 instanceof l3.a) {
                    l3.a aVar2 = (l3.a) eVar6;
                    if (aVar2.x1() == 1) {
                        c(0, aVar2, interfaceC0265b, 1, zP1);
                    }
                }
            }
        }
        for (int i17 = 0; i17 < size; i17++) {
            l3.e eVar7 = (l3.e) arrayListR1.get(i17);
            if (eVar7.m0() && a(0, eVar7)) {
                l3.f.S1(0, eVar7, interfaceC0265b, f14317a, b.a.f14271k);
                if (!(eVar7 instanceof l3.h)) {
                    b(0, eVar7, interfaceC0265b, zP1);
                    i(0, eVar7, interfaceC0265b);
                } else if (((l3.h) eVar7).s1() == 0) {
                    i(0, eVar7, interfaceC0265b);
                } else {
                    b(0, eVar7, interfaceC0265b, zP1);
                }
            }
        }
    }

    private static void i(int i10, l3.e eVar, b.InterfaceC0265b interfaceC0265b) {
        l3.d dVar;
        l3.d dVar2;
        l3.d dVar3;
        l3.d dVar4;
        if (eVar.p0()) {
            return;
        }
        f14319c++;
        if (!(eVar instanceof l3.f) && eVar.m0()) {
            int i11 = i10 + 1;
            if (a(i11, eVar)) {
                l3.f.S1(i11, eVar, interfaceC0265b, new b.a(), b.a.f14271k);
            }
        }
        l3.d dVarO = eVar.o(l3.d.b.TOP);
        l3.d dVarO2 = eVar.o(l3.d.b.BOTTOM);
        int iE = dVarO.e();
        int iE2 = dVarO2.e();
        if (dVarO.d() != null && dVarO.n()) {
            for (l3.d dVar5 : (java.lang.Iterable<l3.d>) dVarO.d()) {
                l3.e eVar2 = dVar5.f13657d;
                int i12 = i10 + 1;
                boolean zA = a(i12, eVar2);
                if (eVar2.m0() && zA) {
                    l3.f.S1(i12, eVar2, interfaceC0265b, new b.a(), b.a.f14271k);
                }
                boolean z10 = (dVar5 == eVar2.P && (dVar4 = eVar2.R.f13659f) != null && dVar4.n()) || (dVar5 == eVar2.R && (dVar3 = eVar2.P.f13659f) != null && dVar3.n());
                l3.e.b bVarT = eVar2.T();
                l3.e.b bVar = l3.e.b.MATCH_CONSTRAINT;
                if (bVarT != bVar || zA) {
                    if (!eVar2.m0()) {
                        l3.d dVar6 = eVar2.P;
                        if (dVar5 == dVar6 && eVar2.R.f13659f == null) {
                            int iF = dVar6.f() + iE;
                            eVar2.I0(iF, eVar2.x() + iF);
                            i(i12, eVar2, interfaceC0265b);
                        } else {
                            l3.d dVar7 = eVar2.R;
                            if (dVar5 == dVar7 && dVar6.f13659f == null) {
                                int iF2 = iE - dVar7.f();
                                eVar2.I0(iF2 - eVar2.x(), iF2);
                                i(i12, eVar2, interfaceC0265b);
                            } else if (z10 && !eVar2.k0()) {
                                f(i12, interfaceC0265b, eVar2);
                            }
                        }
                    }
                } else if (eVar2.T() == bVar && eVar2.D >= 0 && eVar2.C >= 0 && ((eVar2.V() == 8 || (eVar2.f13720x == 0 && eVar2.v() == 0.0f)) && !eVar2.k0() && !eVar2.l0() && z10 && !eVar2.k0())) {
                    g(i12, eVar, interfaceC0265b, eVar2);
                }
            }
        }
        if (eVar instanceof l3.h) {
            return;
        }
        if (dVarO2.d() != null && dVarO2.n()) {
            for (l3.d dVar8 : (java.lang.Iterable<l3.d>) dVarO2.d()) {
                l3.e eVar3 = dVar8.f13657d;
                int i13 = i10 + 1;
                boolean zA2 = a(i13, eVar3);
                if (eVar3.m0() && zA2) {
                    l3.f.S1(i13, eVar3, interfaceC0265b, new b.a(), b.a.f14271k);
                }
                boolean z11 = (dVar8 == eVar3.P && (dVar2 = eVar3.R.f13659f) != null && dVar2.n()) || (dVar8 == eVar3.R && (dVar = eVar3.P.f13659f) != null && dVar.n());
                l3.e.b bVarT2 = eVar3.T();
                l3.e.b bVar2 = l3.e.b.MATCH_CONSTRAINT;
                if (bVarT2 != bVar2 || zA2) {
                    if (!eVar3.m0()) {
                        l3.d dVar9 = eVar3.P;
                        if (dVar8 == dVar9 && eVar3.R.f13659f == null) {
                            int iF3 = dVar9.f() + iE2;
                            eVar3.I0(iF3, eVar3.x() + iF3);
                            i(i13, eVar3, interfaceC0265b);
                        } else {
                            l3.d dVar10 = eVar3.R;
                            if (dVar8 == dVar10 && dVar9.f13659f == null) {
                                int iF4 = iE2 - dVar10.f();
                                eVar3.I0(iF4 - eVar3.x(), iF4);
                                i(i13, eVar3, interfaceC0265b);
                            } else if (z11 && !eVar3.k0()) {
                                f(i13, interfaceC0265b, eVar3);
                            }
                        }
                    }
                } else if (eVar3.T() == bVar2 && eVar3.D >= 0 && eVar3.C >= 0 && (eVar3.V() == 8 || (eVar3.f13720x == 0 && eVar3.v() == 0.0f))) {
                    if (!eVar3.k0() && !eVar3.l0() && z11 && !eVar3.k0()) {
                        g(i13, eVar, interfaceC0265b, eVar3);
                    }
                }
            }
        }
        l3.d dVarO3 = eVar.o(l3.d.b.BASELINE);
        if (dVarO3.d() != null && dVarO3.n()) {
            int iE3 = dVarO3.e();
            for (l3.d dVar11 : (java.lang.Iterable<l3.d>) dVarO3.d()) {
                l3.e eVar4 = dVar11.f13657d;
                int i14 = i10 + 1;
                boolean zA3 = a(i14, eVar4);
                if (eVar4.m0() && zA3) {
                    l3.f.S1(i14, eVar4, interfaceC0265b, new b.a(), b.a.f14271k);
                }
                if (eVar4.T() != l3.e.b.MATCH_CONSTRAINT || zA3) {
                    if (!eVar4.m0() && dVar11 == eVar4.S) {
                        eVar4.E0(dVar11.f() + iE3);
                        i(i14, eVar4, interfaceC0265b);
                    }
                }
            }
        }
        eVar.r0();
    }
}
