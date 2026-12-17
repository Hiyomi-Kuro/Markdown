package m3;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private l3.f f14286a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private l3.f f14289d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f14287b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f14288c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList f14290e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList f14291f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b.InterfaceC0265b f14292g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b.a f14293h = new b.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ArrayList f14294i = new ArrayList();

    public e(l3.f fVar) {
        this.f14286a = fVar;
        this.f14289d = fVar;
    }

    private void a(f fVar, int i10, int i11, f fVar2, ArrayList arrayList, m mVar) {
        int i12;
        f fVar3;
        ArrayList arrayList2;
        p pVar = fVar.f14298d;
        if (pVar.f14350c == null) {
            l3.f fVar4 = this.f14286a;
            if (pVar == fVar4.f13682e || pVar == fVar4.f13684f) {
                return;
            }
            if (mVar == null) {
                mVar = new m(pVar, i11);
                arrayList.add(mVar);
            }
            m mVar2 = mVar;
            pVar.f14350c = mVar2;
            mVar2.a(pVar);
            for (d dVar : (java.lang.Iterable<d>) pVar.f14355h.f14305k) {
                if (dVar instanceof f) {
                    i12 = i10;
                    fVar3 = fVar2;
                    arrayList2 = arrayList;
                    a((f) dVar, i12, 0, fVar3, arrayList2, mVar2);
                } else {
                    i12 = i10;
                    fVar3 = fVar2;
                    arrayList2 = arrayList;
                }
                i10 = i12;
                fVar2 = fVar3;
                arrayList = arrayList2;
            }
            int i13 = i10;
            f fVar5 = fVar2;
            ArrayList arrayList3 = arrayList;
            for (d dVar2 : (java.lang.Iterable<d>) pVar.f14356i.f14305k) {
                if (dVar2 instanceof f) {
                    a((f) dVar2, i13, 1, fVar5, arrayList3, mVar2);
                }
            }
            if (i13 == 1 && (pVar instanceof n)) {
                for (d dVar3 : (java.lang.Iterable<d>) ((n) pVar).f14330k.f14305k) {
                    if (dVar3 instanceof f) {
                        a((f) dVar3, i13, 2, fVar5, arrayList3, mVar2);
                    }
                }
            }
            for (f fVar6 : (java.lang.Iterable<f>) pVar.f14355h.f14306l) {
                if (fVar6 == fVar5) {
                    mVar2.f14324b = true;
                }
                a(fVar6, i13, 0, fVar5, arrayList3, mVar2);
            }
            for (f fVar7 : (java.lang.Iterable<f>) pVar.f14356i.f14306l) {
                if (fVar7 == fVar5) {
                    mVar2.f14324b = true;
                }
                a(fVar7, i13, 1, fVar5, arrayList3, mVar2);
            }
            if (i13 == 1 && (pVar instanceof n)) {
                Iterator it = ((n) pVar).f14330k.f14306l.iterator();
                while (it.hasNext()) {
                    a((f) it.next(), i13, 2, fVar5, arrayList3, mVar2);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:167:0x0279 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x0008 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    private boolean b(l3.f fVar) {
        char c10;
        float f10;
        l3.e.b bVar;
        l3.e.b bVar2;
        l3.e.b bVar3;
        for (l3.e eVar : (java.lang.Iterable<l3.e>) fVar.L0) {
            l3.e.b[] bVarArr = eVar.Z;
            l3.e.b bVar4 = bVarArr[0];
            l3.e.b bVar5 = bVarArr[1];
            if (eVar.V() == 8) {
                eVar.f13674a = true;
            } else {
                if (eVar.B < 1.0f && bVar4 == l3.e.b.MATCH_CONSTRAINT) {
                    eVar.f13718w = 2;
                }
                if (eVar.E < 1.0f && bVar5 == l3.e.b.MATCH_CONSTRAINT) {
                    eVar.f13720x = 2;
                }
                if (eVar.v() > 0.0f) {
                    l3.e.b bVar6 = l3.e.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar6 && (bVar5 == l3.e.b.WRAP_CONTENT || bVar5 == l3.e.b.FIXED)) {
                        eVar.f13718w = 3;
                    } else if (bVar5 == bVar6 && (bVar4 == l3.e.b.WRAP_CONTENT || bVar4 == l3.e.b.FIXED)) {
                        eVar.f13720x = 3;
                    } else if (bVar4 == bVar6 && bVar5 == bVar6) {
                        if (eVar.f13718w == 0) {
                            eVar.f13718w = 3;
                        }
                        if (eVar.f13720x == 0) {
                            eVar.f13720x = 3;
                        }
                    }
                }
                l3.e.b bVar7 = l3.e.b.MATCH_CONSTRAINT;
                if (bVar4 == bVar7 && eVar.f13718w == 1 && (eVar.O.f13659f == null || eVar.Q.f13659f == null)) {
                    bVar4 = l3.e.b.WRAP_CONTENT;
                }
                if (bVar5 == bVar7 && eVar.f13720x == 1 && (eVar.P.f13659f == null || eVar.R.f13659f == null)) {
                    bVar5 = l3.e.b.WRAP_CONTENT;
                }
                l3.e.b bVar8 = bVar5;
                l lVar = eVar.f13682e;
                lVar.f14351d = bVar4;
                int i10 = eVar.f13718w;
                lVar.f14348a = i10;
                n nVar = eVar.f13684f;
                nVar.f14351d = bVar8;
                int i11 = eVar.f13720x;
                nVar.f14348a = i11;
                l3.e.b bVar9 = l3.e.b.MATCH_PARENT;
                if ((bVar4 == bVar9 || bVar4 == l3.e.b.FIXED || bVar4 == l3.e.b.WRAP_CONTENT) && (bVar8 == bVar9 || bVar8 == l3.e.b.FIXED || bVar8 == l3.e.b.WRAP_CONTENT)) {
                    l3.e.b bVar10 = bVar4;
                    int iW = eVar.W();
                    if (bVar10 == bVar9) {
                        iW = (fVar.W() - eVar.O.f13660g) - eVar.Q.f13660g;
                        bVar10 = l3.e.b.FIXED;
                    }
                    int i12 = iW;
                    int iX = eVar.x();
                    if (bVar8 == bVar9) {
                        iX = (fVar.x() - eVar.P.f13660g) - eVar.R.f13660g;
                        bVar8 = l3.e.b.FIXED;
                    }
                    l(eVar, bVar10, i12, bVar8, iX);
                    eVar.f13682e.f14352e.d(eVar.W());
                    eVar.f13684f.f14352e.d(eVar.x());
                    eVar.f13674a = true;
                } else {
                    if (bVar4 == bVar7) {
                        l3.e.b bVar11 = l3.e.b.WRAP_CONTENT;
                        c10 = 0;
                        if (bVar8 == bVar11 || bVar8 == l3.e.b.FIXED) {
                            if (i10 == 3) {
                                if (bVar8 == bVar11) {
                                    l(eVar, bVar11, 0, bVar11, 0);
                                }
                                int iX2 = eVar.x();
                                int i13 = (int) ((iX2 * eVar.f13681d0) + 0.5f);
                                l3.e.b bVar12 = l3.e.b.FIXED;
                                l(eVar, bVar12, i13, bVar12, iX2);
                                eVar.f13682e.f14352e.d(eVar.W());
                                eVar.f13684f.f14352e.d(eVar.x());
                                eVar.f13674a = true;
                            } else if (i10 == 1) {
                                l(eVar, bVar11, 0, bVar8, 0);
                                eVar.f13682e.f14352e.f14316m = eVar.W();
                            } else if (i10 == 2) {
                                l3.e.b bVar13 = fVar.Z[0];
                                l3.e.b bVar14 = l3.e.b.FIXED;
                                if (bVar13 == bVar14 || bVar13 == bVar9) {
                                    l(eVar, bVar14, (int) ((eVar.B * fVar.W()) + 0.5f), bVar8, eVar.x());
                                    eVar.f13682e.f14352e.d(eVar.W());
                                    eVar.f13684f.f14352e.d(eVar.x());
                                    eVar.f13674a = true;
                                }
                            } else {
                                l3.d[] dVarArr = eVar.W;
                                f10 = 1.0f;
                                if (dVarArr[0].f13659f == null || dVarArr[1].f13659f == null) {
                                    l(eVar, bVar11, 0, bVar8, 0);
                                    eVar.f13682e.f14352e.d(eVar.W());
                                    eVar.f13684f.f14352e.d(eVar.x());
                                    eVar.f13674a = true;
                                } else if (bVar8 == bVar7 || !(bVar4 == (bVar2 = l3.e.b.WRAP_CONTENT) || bVar4 == l3.e.b.FIXED)) {
                                    bVar = bVar4;
                                    if (bVar != bVar7 && bVar8 == bVar7) {
                                        if (i10 == 1 || i11 == 1) {
                                            l3.e.b bVar15 = l3.e.b.WRAP_CONTENT;
                                            l(eVar, bVar15, 0, bVar15, 0);
                                            eVar.f13682e.f14352e.f14316m = eVar.W();
                                            eVar.f13684f.f14352e.f14316m = eVar.x();
                                        } else if (i11 == 2 && i10 == 2) {
                                            l3.e.b[] bVarArr2 = fVar.Z;
                                            l3.e.b bVar16 = bVarArr2[c10];
                                            l3.e.b bVar17 = l3.e.b.FIXED;
                                            if (bVar16 == bVar17 && bVarArr2[1] == bVar17) {
                                                l(eVar, bVar17, (int) ((eVar.B * fVar.W()) + 0.5f), bVar17, (int) ((eVar.E * fVar.x()) + 0.5f));
                                                eVar.f13682e.f14352e.d(eVar.W());
                                                eVar.f13684f.f14352e.d(eVar.x());
                                                eVar.f13674a = true;
                                            }
                                        }
                                    }
                                } else if (i11 == 3) {
                                    if (bVar4 == bVar2) {
                                        l(eVar, bVar2, 0, bVar2, 0);
                                    }
                                    int iW2 = eVar.W();
                                    float f11 = eVar.f13681d0;
                                    if (eVar.w() == -1) {
                                        f11 = f10 / f11;
                                    }
                                    l3.e.b bVar18 = l3.e.b.FIXED;
                                    l(eVar, bVar18, iW2, bVar18, (int) ((iW2 * f11) + 0.5f));
                                    eVar.f13682e.f14352e.d(eVar.W());
                                    eVar.f13684f.f14352e.d(eVar.x());
                                    eVar.f13674a = true;
                                } else if (i11 == 1) {
                                    l(eVar, bVar4, 0, bVar2, 0);
                                    eVar.f13684f.f14352e.f14316m = eVar.x();
                                } else {
                                    bVar = bVar4;
                                    if (i11 == 2) {
                                        l3.e.b bVar19 = fVar.Z[1];
                                        bVar3 = bVar8;
                                        l3.e.b bVar20 = l3.e.b.FIXED;
                                        if (bVar19 == bVar20 || bVar19 == bVar9) {
                                            l(eVar, bVar, eVar.W(), bVar20, (int) ((eVar.E * fVar.x()) + 0.5f));
                                            eVar.f13682e.f14352e.d(eVar.W());
                                            eVar.f13684f.f14352e.d(eVar.x());
                                            eVar.f13674a = true;
                                        } else {
                                            bVar8 = bVar3;
                                            if (bVar != bVar7) {
                                            }
                                        }
                                    } else {
                                        bVar3 = bVar8;
                                        l3.d[] dVarArr2 = eVar.W;
                                        if (dVarArr2[2].f13659f == null || dVarArr2[3].f13659f == null) {
                                            l(eVar, bVar2, 0, bVar3, 0);
                                            eVar.f13682e.f14352e.d(eVar.W());
                                            eVar.f13684f.f14352e.d(eVar.x());
                                            eVar.f13674a = true;
                                        } else {
                                            bVar8 = bVar3;
                                            if (bVar != bVar7) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        c10 = 0;
                    }
                    f10 = 1.0f;
                    if (bVar8 == bVar7) {
                    }
                    bVar = bVar4;
                    if (bVar != bVar7) {
                    }
                }
            }
        }
        return false;
    }

    private int e(l3.f fVar, int i10) {
        int size = this.f14294i.size();
        long jMax = 0;
        for (int i11 = 0; i11 < size; i11++) {
            jMax = Math.max(jMax, ((m) this.f14294i.get(i11)).b(fVar, i10));
        }
        return (int) jMax;
    }

    private void i(p pVar, int i10, ArrayList arrayList) {
        for (d dVar : (java.lang.Iterable<d>) pVar.f14355h.f14305k) {
            if (dVar instanceof f) {
                a((f) dVar, i10, 0, pVar.f14356i, arrayList, null);
            } else if (dVar instanceof p) {
                a(((p) dVar).f14355h, i10, 0, pVar.f14356i, arrayList, null);
            }
        }
        for (d dVar2 : (java.lang.Iterable<d>) pVar.f14356i.f14305k) {
            if (dVar2 instanceof f) {
                a((f) dVar2, i10, 1, pVar.f14355h, arrayList, null);
            } else if (dVar2 instanceof p) {
                a(((p) dVar2).f14356i, i10, 1, pVar.f14355h, arrayList, null);
            }
        }
        int i11 = i10;
        if (i11 == 1) {
            for (d dVar3 : (java.lang.Iterable<d>) ((n) pVar).f14330k.f14305k) {
                if (dVar3 instanceof f) {
                    a((f) dVar3, i11, 2, null, arrayList, null);
                }
                i11 = i10;
            }
        }
    }

    private void l(l3.e eVar, l3.e.b bVar, int i10, l3.e.b bVar2, int i11) {
        b.a aVar = this.f14293h;
        aVar.f14274a = bVar;
        aVar.f14275b = bVar2;
        aVar.f14276c = i10;
        aVar.f14277d = i11;
        this.f14292g.b(eVar, aVar);
        eVar.k1(this.f14293h.f14278e);
        eVar.L0(this.f14293h.f14279f);
        eVar.K0(this.f14293h.f14281h);
        eVar.A0(this.f14293h.f14280g);
    }

    public void c() {
        d(this.f14290e);
        this.f14294i.clear();
        m.f14322h = 0;
        i(this.f14286a.f13682e, 0, this.f14294i);
        i(this.f14286a.f13684f, 1, this.f14294i);
        this.f14287b = false;
    }

    public void d(ArrayList arrayList) {
        arrayList.clear();
        this.f14289d.f13682e.f();
        this.f14289d.f13684f.f();
        arrayList.add(this.f14289d.f13682e);
        arrayList.add(this.f14289d.f13684f);
        HashSet hashSet = null;
        for (l3.e eVar : (java.lang.Iterable<l3.e>) this.f14289d.L0) {
            if (eVar instanceof l3.h) {
                arrayList.add(new j(eVar));
            } else {
                if (eVar.i0()) {
                    if (eVar.f13678c == null) {
                        eVar.f13678c = new c(eVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f13678c);
                } else {
                    arrayList.add(eVar.f13682e);
                }
                if (eVar.k0()) {
                    if (eVar.f13680d == null) {
                        eVar.f13680d = new c(eVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(eVar.f13680d);
                } else {
                    arrayList.add(eVar.f13684f);
                }
                if (eVar instanceof l3.j) {
                    arrayList.add(new k(eVar));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((p) it.next()).f();
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            p pVar = (p) it2.next();
            if (pVar.f14349b != this.f14289d) {
                pVar.d();
            }
        }
    }

    public boolean f(boolean z10) {
        boolean z11;
        boolean z12 = false;
        if (this.f14287b || this.f14288c) {
            for (l3.e eVar : (java.lang.Iterable<l3.e>) this.f14286a.L0) {
                eVar.n();
                eVar.f13674a = false;
                eVar.f13682e.r();
                eVar.f13684f.q();
            }
            this.f14286a.n();
            l3.f fVar = this.f14286a;
            fVar.f13674a = false;
            fVar.f13682e.r();
            this.f14286a.f13684f.q();
            this.f14288c = false;
        }
        if (b(this.f14289d)) {
            return false;
        }
        this.f14286a.m1(0);
        this.f14286a.n1(0);
        l3.e.b bVarU = this.f14286a.u(0);
        l3.e.b bVarU2 = this.f14286a.u(1);
        if (this.f14287b) {
            c();
        }
        int iX = this.f14286a.X();
        int iY = this.f14286a.Y();
        this.f14286a.f13682e.f14355h.d(iX);
        this.f14286a.f13684f.f14355h.d(iY);
        m();
        l3.e.b bVar = l3.e.b.WRAP_CONTENT;
        if (bVarU == bVar || bVarU2 == bVar) {
            if (z10) {
                Iterator it = this.f14290e.iterator();
                while (it.hasNext()) {
                    if (!((p) it.next()).m()) {
                        z10 = false;
                        break;
                    }
                }
            }
            if (z10 && bVarU == l3.e.b.WRAP_CONTENT) {
                this.f14286a.P0(l3.e.b.FIXED);
                l3.f fVar2 = this.f14286a;
                fVar2.k1(e(fVar2, 0));
                l3.f fVar3 = this.f14286a;
                fVar3.f13682e.f14352e.d(fVar3.W());
            }
            if (z10 && bVarU2 == l3.e.b.WRAP_CONTENT) {
                this.f14286a.g1(l3.e.b.FIXED);
                l3.f fVar4 = this.f14286a;
                fVar4.L0(e(fVar4, 1));
                l3.f fVar5 = this.f14286a;
                fVar5.f13684f.f14352e.d(fVar5.x());
            }
        }
        l3.f fVar6 = this.f14286a;
        l3.e.b bVar2 = fVar6.Z[0];
        l3.e.b bVar3 = l3.e.b.FIXED;
        if (bVar2 == bVar3 || bVar2 == l3.e.b.MATCH_PARENT) {
            int iW = fVar6.W() + iX;
            this.f14286a.f13682e.f14356i.d(iW);
            this.f14286a.f13682e.f14352e.d(iW - iX);
            m();
            l3.f fVar7 = this.f14286a;
            l3.e.b bVar4 = fVar7.Z[1];
            if (bVar4 == bVar3 || bVar4 == l3.e.b.MATCH_PARENT) {
                int iX2 = fVar7.x() + iY;
                this.f14286a.f13684f.f14356i.d(iX2);
                this.f14286a.f13684f.f14352e.d(iX2 - iY);
            }
            m();
            z11 = true;
        } else {
            z11 = false;
        }
        for (p pVar : (java.lang.Iterable<p>) this.f14290e) {
            if (pVar.f14349b != this.f14286a || pVar.f14354g) {
                pVar.e();
            }
        }
        for (p pVar2 : (java.lang.Iterable<p>) this.f14290e) {
            if (z11 || pVar2.f14349b != this.f14286a) {
                if (!pVar2.f14355h.f14304j || ((!pVar2.f14356i.f14304j && !(pVar2 instanceof j)) || (!pVar2.f14352e.f14304j && !(pVar2 instanceof c) && !(pVar2 instanceof j)))) {
                    this.f14286a.P0(bVarU);
                    this.f14286a.g1(bVarU2);
                    return z12;
                }
            }
        }
        z12 = true;
        this.f14286a.P0(bVarU);
        this.f14286a.g1(bVarU2);
        return z12;
    }

    public boolean g(boolean z10) {
        if (this.f14287b) {
            for (l3.e eVar : (java.lang.Iterable<l3.e>) this.f14286a.L0) {
                eVar.n();
                eVar.f13674a = false;
                l lVar = eVar.f13682e;
                lVar.f14352e.f14304j = false;
                lVar.f14354g = false;
                lVar.r();
                n nVar = eVar.f13684f;
                nVar.f14352e.f14304j = false;
                nVar.f14354g = false;
                nVar.q();
            }
            this.f14286a.n();
            l3.f fVar = this.f14286a;
            fVar.f13674a = false;
            l lVar2 = fVar.f13682e;
            lVar2.f14352e.f14304j = false;
            lVar2.f14354g = false;
            lVar2.r();
            n nVar2 = this.f14286a.f13684f;
            nVar2.f14352e.f14304j = false;
            nVar2.f14354g = false;
            nVar2.q();
            c();
        }
        if (b(this.f14289d)) {
            return false;
        }
        this.f14286a.m1(0);
        this.f14286a.n1(0);
        this.f14286a.f13682e.f14355h.d(0);
        this.f14286a.f13684f.f14355h.d(0);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    public boolean h(boolean z10, int i10) {
        boolean z11;
        l3.e.b bVar;
        boolean z12 = false;
        l3.e.b bVarU = this.f14286a.u(0);
        l3.e.b bVarU2 = this.f14286a.u(1);
        int iX = this.f14286a.X();
        int iY = this.f14286a.Y();
        if (z10 && (bVarU == (bVar = l3.e.b.WRAP_CONTENT) || bVarU2 == bVar)) {
            for (p pVar : (java.lang.Iterable<p>) this.f14290e) {
                if (pVar.f14353f == i10 && !pVar.m()) {
                    z10 = false;
                    break;
                }
            }
            if (i10 == 0) {
                if (z10 && bVarU == l3.e.b.WRAP_CONTENT) {
                    this.f14286a.P0(l3.e.b.FIXED);
                    l3.f fVar = this.f14286a;
                    fVar.k1(e(fVar, 0));
                    l3.f fVar2 = this.f14286a;
                    fVar2.f13682e.f14352e.d(fVar2.W());
                }
            } else if (z10 && bVarU2 == l3.e.b.WRAP_CONTENT) {
                this.f14286a.g1(l3.e.b.FIXED);
                l3.f fVar3 = this.f14286a;
                fVar3.L0(e(fVar3, 1));
                l3.f fVar4 = this.f14286a;
                fVar4.f13684f.f14352e.d(fVar4.x());
            }
        }
        if (i10 == 0) {
            l3.f fVar5 = this.f14286a;
            l3.e.b bVar2 = fVar5.Z[0];
            if (bVar2 == l3.e.b.FIXED || bVar2 == l3.e.b.MATCH_PARENT) {
                int iW = fVar5.W() + iX;
                this.f14286a.f13682e.f14356i.d(iW);
                this.f14286a.f13682e.f14352e.d(iW - iX);
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            l3.f fVar6 = this.f14286a;
            l3.e.b bVar3 = fVar6.Z[1];
            if (bVar3 == l3.e.b.FIXED || bVar3 == l3.e.b.MATCH_PARENT) {
                int iX2 = fVar6.x() + iY;
                this.f14286a.f13684f.f14356i.d(iX2);
                this.f14286a.f13684f.f14352e.d(iX2 - iY);
                z11 = true;
            } else {
                z11 = false;
            }
        }
        m();
        for (p pVar2 : (java.lang.Iterable<p>) this.f14290e) {
            if (pVar2.f14353f == i10 && (pVar2.f14349b != this.f14286a || pVar2.f14354g)) {
                pVar2.e();
            }
        }
        for (p pVar3 : (java.lang.Iterable<p>) this.f14290e) {
            if (pVar3.f14353f == i10 && (z11 || pVar3.f14349b != this.f14286a)) {
                if (!pVar3.f14355h.f14304j || !pVar3.f14356i.f14304j || (!(pVar3 instanceof c) && !pVar3.f14352e.f14304j)) {
                    this.f14286a.P0(bVarU);
                    this.f14286a.g1(bVarU2);
                    return z12;
                }
            }
        }
        z12 = true;
        this.f14286a.P0(bVarU);
        this.f14286a.g1(bVarU2);
        return z12;
    }

    public void j() {
        this.f14287b = true;
    }

    public void k() {
        this.f14288c = true;
    }

    public void m() {
        g gVar;
        for (l3.e eVar : (java.lang.Iterable<l3.e>) this.f14286a.L0) {
            if (!eVar.f13674a) {
                l3.e.b[] bVarArr = eVar.Z;
                boolean z10 = false;
                l3.e.b bVar = bVarArr[0];
                l3.e.b bVar2 = bVarArr[1];
                int i10 = eVar.f13718w;
                int i11 = eVar.f13720x;
                l3.e.b bVar3 = l3.e.b.WRAP_CONTENT;
                boolean z11 = bVar == bVar3 || (bVar == l3.e.b.MATCH_CONSTRAINT && i10 == 1);
                if (bVar2 == bVar3 || (bVar2 == l3.e.b.MATCH_CONSTRAINT && i11 == 1)) {
                    z10 = true;
                }
                g gVar2 = eVar.f13682e.f14352e;
                boolean z12 = gVar2.f14304j;
                g gVar3 = eVar.f13684f.f14352e;
                boolean z13 = gVar3.f14304j;
                if (z12 && z13) {
                    l3.e.b bVar4 = l3.e.b.FIXED;
                    l(eVar, bVar4, gVar2.f14301g, bVar4, gVar3.f14301g);
                    eVar.f13674a = true;
                } else if (z12 && z10) {
                    l(eVar, l3.e.b.FIXED, gVar2.f14301g, bVar3, gVar3.f14301g);
                    if (bVar2 == l3.e.b.MATCH_CONSTRAINT) {
                        eVar.f13684f.f14352e.f14316m = eVar.x();
                    } else {
                        eVar.f13684f.f14352e.d(eVar.x());
                        eVar.f13674a = true;
                    }
                } else if (z13 && z11) {
                    l(eVar, bVar3, gVar2.f14301g, l3.e.b.FIXED, gVar3.f14301g);
                    if (bVar == l3.e.b.MATCH_CONSTRAINT) {
                        eVar.f13682e.f14352e.f14316m = eVar.W();
                    } else {
                        eVar.f13682e.f14352e.d(eVar.W());
                        eVar.f13674a = true;
                    }
                }
                if (eVar.f13674a && (gVar = eVar.f13684f.f14331l) != null) {
                    gVar.d(eVar.p());
                }
            }
        }
    }

    public void n(b.InterfaceC0265b interfaceC0265b) {
        this.f14292g = interfaceC0265b;
    }
}
