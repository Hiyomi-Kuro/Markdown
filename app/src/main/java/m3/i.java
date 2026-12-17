package m3;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public static o a(l3.e eVar, int i10, ArrayList arrayList, o oVar) {
        int iS1;
        int i11 = i10 == 0 ? eVar.I0 : eVar.J0;
        if (i11 != -1 && (oVar == null || i11 != oVar.f14335b)) {
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                o oVar2 = (o) arrayList.get(i12);
                if (oVar2.c() == i11) {
                    if (oVar != null) {
                        oVar.g(i10, oVar2);
                        arrayList.remove(oVar);
                    }
                    oVar = oVar2;
                    break;
                }
            }
        } else if (i11 != -1) {
            return oVar;
        }
        if (oVar == null) {
            if ((eVar instanceof l3.j) && (iS1 = ((l3.j) eVar).s1(i10)) != -1) {
                for (int i13 = 0; i13 < arrayList.size(); i13++) {
                    o oVar3 = (o) arrayList.get(i13);
                    if (oVar3.c() == iS1) {
                        oVar = oVar3;
                        break;
                    }
                }
            }
            if (oVar == null) {
                oVar = new o(i10);
            }
            arrayList.add(oVar);
        }
        if (oVar.a(eVar)) {
            if (eVar instanceof l3.h) {
                l3.h hVar = (l3.h) eVar;
                hVar.r1().c(hVar.s1() == 0 ? 1 : 0, arrayList, oVar);
            }
            if (i10 == 0) {
                eVar.I0 = oVar.c();
                eVar.O.c(i10, arrayList, oVar);
                eVar.Q.c(i10, arrayList, oVar);
            } else {
                eVar.J0 = oVar.c();
                eVar.P.c(i10, arrayList, oVar);
                eVar.S.c(i10, arrayList, oVar);
                eVar.R.c(i10, arrayList, oVar);
            }
            eVar.V.c(i10, arrayList, oVar);
        }
        return oVar;
    }

    private static o b(ArrayList arrayList, int i10) {
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            o oVar = (o) arrayList.get(i11);
            if (i10 == oVar.f14335b) {
                return oVar;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:176:0x0349  */
    public static boolean c(l3.f fVar, b.InterfaceC0265b interfaceC0265b) {
        o oVar;
        o oVar2 = null;
        ArrayList arrayListR1 = fVar.r1();
        int size = arrayListR1.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            l3.e eVar = (l3.e) arrayListR1.get(i11);
            if (!d(fVar.A(), fVar.T(), eVar.A(), eVar.T()) || (eVar instanceof l3.g)) {
                return false;
            }
        }
        int i12 = 0;
        ArrayList arrayList = null;
        ArrayList<l3.j> arrayList2 = null;
        ArrayList arrayList3 = null;
        ArrayList<l3.j> arrayList4 = null;
        ArrayList arrayList5 = null;
        ArrayList arrayList6 = null;
        while (i12 < size) {
            l3.e eVar2 = (l3.e) arrayListR1.get(i12);
            if (!d(fVar.A(), fVar.T(), eVar2.A(), eVar2.T())) {
                l3.f.S1(i10, eVar2, interfaceC0265b, fVar.f13748p1, b.a.f14271k);
            }
            boolean z11 = eVar2 instanceof l3.h;
            if (z11) {
                l3.h hVar = (l3.h) eVar2;
                if (hVar.s1() == 0) {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(hVar);
                }
                if (hVar.s1() == 1) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(hVar);
                }
            }
            if (eVar2 instanceof l3.j) {
                if (eVar2 instanceof l3.a) {
                    l3.a aVar = (l3.a) eVar2;
                    if (aVar.x1() == 0) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(aVar);
                    }
                    if (aVar.x1() == 1) {
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList4.add(aVar);
                    }
                } else {
                    l3.j jVar = (l3.j) eVar2;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(jVar);
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    arrayList4.add(jVar);
                }
            }
            if (eVar2.O.f13659f == null && eVar2.Q.f13659f == null && !z11 && !(eVar2 instanceof l3.a)) {
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                }
                arrayList5.add(eVar2);
            }
            if (eVar2.P.f13659f == null && eVar2.R.f13659f == null && eVar2.S.f13659f == null && !z11 && !(eVar2 instanceof l3.a)) {
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList();
                }
                arrayList6.add(eVar2);
            }
            i12++;
            i10 = 0;
        }
        ArrayList<o> arrayList7 = new ArrayList();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                a((l3.h) it.next(), 0, arrayList7, null);
            }
        }
        o oVar3 = null;
        int i13 = 0;
        if (arrayList2 != null) {
            for (l3.j jVar2 : arrayList2) {
                o oVarA = a(jVar2, i13, arrayList7, oVar3);
                jVar2.r1(arrayList7, i13, oVarA);
                oVarA.b(arrayList7);
                oVar3 = null;
                i13 = 0;
            }
        }
        l3.d dVarO = fVar.o(l3.d.b.LEFT);
        if (dVarO.d() != null) {
            Iterator it2 = dVarO.d().iterator();
            while (it2.hasNext()) {
                a(((l3.d) it2.next()).f13657d, 0, arrayList7, null);
            }
        }
        l3.d dVarO2 = fVar.o(l3.d.b.RIGHT);
        if (dVarO2.d() != null) {
            Iterator it3 = dVarO2.d().iterator();
            while (it3.hasNext()) {
                a(((l3.d) it3.next()).f13657d, 0, arrayList7, null);
            }
        }
        l3.d dVarO3 = fVar.o(l3.d.b.CENTER);
        if (dVarO3.d() != null) {
            Iterator it4 = dVarO3.d().iterator();
            while (it4.hasNext()) {
                a(((l3.d) it4.next()).f13657d, 0, arrayList7, null);
            }
        }
        o oVar4 = null;
        if (arrayList5 != null) {
            Iterator it5 = arrayList5.iterator();
            while (it5.hasNext()) {
                a((l3.e) it5.next(), 0, arrayList7, null);
            }
        }
        if (arrayList3 != null) {
            Iterator it6 = arrayList3.iterator();
            while (it6.hasNext()) {
                a((l3.h) it6.next(), 1, arrayList7, null);
            }
        }
        int i14 = 1;
        if (arrayList4 != null) {
            for (l3.j jVar3 : arrayList4) {
                o oVarA2 = a(jVar3, i14, arrayList7, oVar4);
                jVar3.r1(arrayList7, i14, oVarA2);
                oVarA2.b(arrayList7);
                oVar4 = null;
                i14 = 1;
            }
        }
        l3.d dVarO4 = fVar.o(l3.d.b.TOP);
        if (dVarO4.d() != null) {
            Iterator it7 = dVarO4.d().iterator();
            while (it7.hasNext()) {
                a(((l3.d) it7.next()).f13657d, 1, arrayList7, null);
            }
        }
        l3.d dVarO5 = fVar.o(l3.d.b.BASELINE);
        if (dVarO5.d() != null) {
            Iterator it8 = dVarO5.d().iterator();
            while (it8.hasNext()) {
                a(((l3.d) it8.next()).f13657d, 1, arrayList7, null);
            }
        }
        l3.d dVarO6 = fVar.o(l3.d.b.BOTTOM);
        if (dVarO6.d() != null) {
            Iterator it9 = dVarO6.d().iterator();
            while (it9.hasNext()) {
                a(((l3.d) it9.next()).f13657d, 1, arrayList7, null);
            }
        }
        l3.d dVarO7 = fVar.o(l3.d.b.CENTER);
        if (dVarO7.d() != null) {
            Iterator it10 = dVarO7.d().iterator();
            while (it10.hasNext()) {
                a(((l3.d) it10.next()).f13657d, 1, arrayList7, null);
            }
        }
        if (arrayList6 != null) {
            Iterator it11 = arrayList6.iterator();
            while (it11.hasNext()) {
                a((l3.e) it11.next(), 1, arrayList7, null);
            }
        }
        for (int i15 = 0; i15 < size; i15++) {
            l3.e eVar3 = (l3.e) arrayListR1.get(i15);
            if (eVar3.s0()) {
                o oVarB = b(arrayList7, eVar3.I0);
                o oVarB2 = b(arrayList7, eVar3.J0);
                if (oVarB != null && oVarB2 != null) {
                    oVarB.g(0, oVarB2);
                    oVarB2.i(2);
                    arrayList7.remove(oVarB);
                }
            }
        }
        if (arrayList7.size() <= 1) {
            return false;
        }
        if (fVar.A() == l3.e.b.WRAP_CONTENT) {
            oVar = null;
            int i16 = 0;
            for (o oVar5 : arrayList7) {
                if (oVar5.d() != 1) {
                    oVar5.h(false);
                    int iF = oVar5.f(fVar.K1(), 0);
                    if (iF > i16) {
                        oVar = oVar5;
                        i16 = iF;
                    }
                }
            }
            if (oVar != null) {
                fVar.P0(l3.e.b.FIXED);
                fVar.k1(i16);
                oVar.h(true);
            } else {
                oVar = null;
            }
        } else {
            oVar = null;
        }
        if (fVar.T() == l3.e.b.WRAP_CONTENT) {
            o oVar6 = null;
            int i17 = 0;
            for (o oVar7 : arrayList7) {
                if (oVar7.d() != 0) {
                    oVar7.h(false);
                    int iF2 = oVar7.f(fVar.K1(), 1);
                    if (iF2 > i17) {
                        oVar6 = oVar7;
                        i17 = iF2;
                    }
                }
            }
            if (oVar6 != null) {
                fVar.g1(l3.e.b.FIXED);
                fVar.L0(i17);
                oVar6.h(true);
                oVar2 = oVar6;
            }
        }
        return oVar != null || oVar2 != null;
    }

    public static boolean d(l3.e.b bVar, l3.e.b bVar2, l3.e.b bVar3, l3.e.b bVar4) {
        l3.e.b bVar5;
        l3.e.b bVar6;
        l3.e.b bVar7 = l3.e.b.FIXED;
        return (bVar3 == bVar7 || bVar3 == (bVar6 = l3.e.b.WRAP_CONTENT) || (bVar3 == l3.e.b.MATCH_PARENT && bVar != bVar6)) || (bVar4 == bVar7 || bVar4 == (bVar5 = l3.e.b.WRAP_CONTENT) || (bVar4 == l3.e.b.MATCH_PARENT && bVar2 != bVar5));
    }
}
