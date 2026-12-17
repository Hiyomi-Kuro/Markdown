package m3;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class c extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    ArrayList f14284k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f14285l;

    public c(l3.e eVar, int i10) {
        super(eVar);
        this.f14284k = new ArrayList();
        this.f14353f = i10;
        q();
    }

    private void q() {
        l3.e eVar;
        l3.e eVar2 = this.f14349b;
        l3.e eVarL = eVar2.L(this.f14353f);
        while (true) {
            l3.e eVar3 = eVarL;
            eVar = eVar2;
            eVar2 = eVar3;
            if (eVar2 == null) {
                break;
            } else {
                eVarL = eVar2.L(this.f14353f);
            }
        }
        this.f14349b = eVar;
        this.f14284k.add(eVar.N(this.f14353f));
        l3.e eVarJ = eVar.J(this.f14353f);
        while (eVarJ != null) {
            this.f14284k.add(eVarJ.N(this.f14353f));
            eVarJ = eVarJ.J(this.f14353f);
        }
        for (p pVar : (java.lang.Iterable<p>) this.f14284k) {
            int i10 = this.f14353f;
            if (i10 == 0) {
                pVar.f14349b.f13678c = this;
            } else if (i10 == 1) {
                pVar.f14349b.f13680d = this;
            }
        }
        if (this.f14353f == 0 && ((l3.f) this.f14349b.K()).P1() && this.f14284k.size() > 1) {
            ArrayList arrayList = this.f14284k;
            this.f14349b = ((p) arrayList.get(arrayList.size() - 1)).f14349b;
        }
        this.f14285l = this.f14353f == 0 ? this.f14349b.z() : this.f14349b.S();
    }

    private l3.e r() {
        for (int i10 = 0; i10 < this.f14284k.size(); i10++) {
            p pVar = (p) this.f14284k.get(i10);
            if (pVar.f14349b.V() != 8) {
                return pVar.f14349b;
            }
        }
        return null;
    }

    private l3.e s() {
        for (int size = this.f14284k.size() - 1; size >= 0; size--) {
            p pVar = (p) this.f14284k.get(size);
            if (pVar.f14349b.V() != 8) {
                return pVar.f14349b;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:90:0x0160  */
    @Override // m3.p, m3.d
    public void a(d dVar) {
        int i10;
        int i11;
        boolean z10;
        float f10;
        int i12;
        int i13;
        int i14;
        float f11;
        int i15;
        int i16;
        int i17;
        float f12;
        int i18;
        int i19;
        boolean z11;
        if (this.f14355h.f14304j && this.f14356i.f14304j) {
            l3.e eVarK = this.f14349b.K();
            boolean zP1 = eVarK instanceof l3.f ? ((l3.f) eVarK).P1() : false;
            int i20 = this.f14356i.f14301g - this.f14355h.f14301g;
            int size = this.f14284k.size();
            int i21 = 0;
            while (true) {
                i10 = -1;
                i11 = 8;
                if (i21 >= size) {
                    i21 = -1;
                    break;
                } else if (((p) this.f14284k.get(i21)).f14349b.V() != 8) {
                    break;
                } else {
                    i21++;
                }
            }
            int i22 = size - 1;
            for (int i23 = i22; i23 >= 0; i23--) {
                if (((p) this.f14284k.get(i23)).f14349b.V() != 8) {
                    i10 = i23;
                    break;
                }
            }
            int i24 = 0;
            while (true) {
                if (i24 >= 2) {
                    z10 = zP1;
                    f10 = 0.0f;
                    i12 = 0;
                    i13 = 0;
                    i14 = 0;
                    f11 = 0.0f;
                    break;
                }
                int i25 = 0;
                i13 = 0;
                i14 = 0;
                int i26 = 0;
                f11 = 0.0f;
                while (i25 < size) {
                    p pVar = (p) this.f14284k.get(i25);
                    if (pVar.f14349b.V() == i11) {
                        z11 = zP1;
                    } else {
                        i26++;
                        if (i25 > 0 && i25 >= i21) {
                            i13 += pVar.f14355h.f14300f;
                        }
                        g gVar = pVar.f14352e;
                        int i27 = gVar.f14301g;
                        boolean z12 = pVar.f14351d != l3.e.b.MATCH_CONSTRAINT;
                        if (z12) {
                            int i28 = this.f14353f;
                            if (i28 == 0 && !pVar.f14349b.f13682e.f14352e.f14304j) {
                                return;
                            }
                            if (i28 == 1 && !pVar.f14349b.f13684f.f14352e.f14304j) {
                                return;
                            } else {
                                z11 = zP1;
                            }
                        } else {
                            z11 = zP1;
                            if (pVar.f14348a == 1 && i24 == 0) {
                                i27 = gVar.f14316m;
                                i14++;
                            } else if (gVar.f14304j) {
                            }
                            z12 = true;
                        }
                        if (z12) {
                            i13 += i27;
                        } else {
                            i14++;
                            float f13 = pVar.f14349b.D0[this.f14353f];
                            if (f13 >= 0.0f) {
                                f11 += f13;
                            }
                        }
                        if (i25 < i22 && i25 < i10) {
                            i13 += -pVar.f14356i.f14300f;
                        }
                    }
                    i25++;
                    zP1 = z11;
                    i11 = 8;
                }
                z10 = zP1;
                f10 = 0.0f;
                if (i13 < i20 || i14 == 0) {
                    i12 = i26;
                    break;
                } else {
                    i24++;
                    zP1 = z10;
                    i11 = 8;
                }
            }
            int i29 = this.f14355h.f14301g;
            if (z10) {
                i29 = this.f14356i.f14301g;
            }
            if (i13 > i20) {
                i29 = z10 ? i29 + ((int) (((i13 - i20) / 2.0f) + 0.5f)) : i29 - ((int) (((i13 - i20) / 2.0f) + 0.5f));
            }
            if (i14 > 0) {
                float f14 = i20 - i13;
                int i30 = (int) ((f14 / i14) + 0.5f);
                int i31 = 0;
                int i32 = 0;
                while (i31 < size) {
                    p pVar2 = (p) this.f14284k.get(i31);
                    int i33 = i29;
                    if (pVar2.f14349b.V() != 8 && pVar2.f14351d == l3.e.b.MATCH_CONSTRAINT) {
                        g gVar2 = pVar2.f14352e;
                        if (gVar2.f14304j) {
                            i30 = i30;
                            i32 = i32;
                        } else {
                            int i34 = f11 > f10 ? (int) (((pVar2.f14349b.D0[this.f14353f] * f14) / f11) + 0.5f) : i30;
                            if (this.f14353f == 0) {
                                l3.e eVar = pVar2.f14349b;
                                i18 = eVar.A;
                                i19 = eVar.f13724z;
                            } else {
                                l3.e eVar2 = pVar2.f14349b;
                                i18 = eVar2.D;
                                i19 = eVar2.C;
                            }
                            int i35 = i32;
                            int iMax = Math.max(i19, pVar2.f14348a == 1 ? Math.min(i34, gVar2.f14316m) : i34);
                            if (i18 > 0) {
                                iMax = Math.min(i18, iMax);
                            }
                            if (iMax != i34) {
                                i32 = i35 + 1;
                                i34 = iMax;
                            } else {
                                i32 = i35;
                            }
                            pVar2.f14352e.d(i34);
                        }
                    } else {
                        i30 = i30;
                        i32 = i32;
                    }
                    i31++;
                    i29 = i33;
                    f14 = f14;
                    i30 = i30;
                }
                i15 = i29;
                int i36 = i32;
                f12 = 0.5f;
                if (i36 > 0) {
                    i14 -= i36;
                    i13 = 0;
                    for (int i37 = 0; i37 < size; i37++) {
                        p pVar3 = (p) this.f14284k.get(i37);
                        if (pVar3.f14349b.V() != 8) {
                            if (i37 > 0 && i37 >= i21) {
                                i13 += pVar3.f14355h.f14300f;
                            }
                            i13 += pVar3.f14352e.f14301g;
                            if (i37 < i22 && i37 < i10) {
                                i13 += -pVar3.f14356i.f14300f;
                            }
                        }
                    }
                }
                i17 = 2;
                if (this.f14285l == 2 && i36 == 0) {
                    i16 = 0;
                    this.f14285l = 0;
                } else {
                    i16 = 0;
                }
            } else {
                i15 = i29;
                i16 = 0;
                i17 = 2;
                f12 = 0.5f;
            }
            if (i13 > i20) {
                this.f14285l = i17;
            }
            if (i12 > 0 && i14 == 0 && i21 == i10) {
                this.f14285l = i17;
            }
            int i38 = this.f14285l;
            if (i38 == 1) {
                int i39 = i12 > 1 ? (i20 - i13) / (i12 - 1) : i12 == 1 ? (i20 - i13) / 2 : 0;
                if (i14 > 0) {
                    i39 = 0;
                }
                int i40 = i15;
                while (i16 < size) {
                    p pVar4 = (p) this.f14284k.get(z10 ? size - (i16 + 1) : i16);
                    if (pVar4.f14349b.V() == 8) {
                        pVar4.f14355h.d(i40);
                        pVar4.f14356i.d(i40);
                    } else {
                        if (i16 > 0) {
                            i40 = z10 ? i40 - i39 : i40 + i39;
                        }
                        if (i16 > 0 && i16 >= i21) {
                            i40 = z10 ? i40 - pVar4.f14355h.f14300f : i40 + pVar4.f14355h.f14300f;
                        }
                        if (z10) {
                            pVar4.f14356i.d(i40);
                        } else {
                            pVar4.f14355h.d(i40);
                        }
                        g gVar3 = pVar4.f14352e;
                        int i41 = gVar3.f14301g;
                        if (pVar4.f14351d == l3.e.b.MATCH_CONSTRAINT && pVar4.f14348a == 1) {
                            i41 = gVar3.f14316m;
                        }
                        i40 = z10 ? i40 - i41 : i40 + i41;
                        if (z10) {
                            pVar4.f14355h.d(i40);
                        } else {
                            pVar4.f14356i.d(i40);
                        }
                        pVar4.f14354g = true;
                        if (i16 < i22 && i16 < i10) {
                            i40 = z10 ? i40 - (-pVar4.f14356i.f14300f) : i40 + (-pVar4.f14356i.f14300f);
                        }
                    }
                    i16++;
                }
                return;
            }
            if (i38 == 0) {
                int i42 = (i20 - i13) / (i12 + 1);
                if (i14 > 0) {
                    i42 = 0;
                }
                int i43 = i15;
                while (i16 < size) {
                    p pVar5 = (p) this.f14284k.get(z10 ? size - (i16 + 1) : i16);
                    if (pVar5.f14349b.V() == 8) {
                        pVar5.f14355h.d(i43);
                        pVar5.f14356i.d(i43);
                    } else {
                        int i44 = z10 ? i43 - i42 : i43 + i42;
                        if (i16 > 0 && i16 >= i21) {
                            i44 = z10 ? i44 - pVar5.f14355h.f14300f : i44 + pVar5.f14355h.f14300f;
                        }
                        if (z10) {
                            pVar5.f14356i.d(i44);
                        } else {
                            pVar5.f14355h.d(i44);
                        }
                        g gVar4 = pVar5.f14352e;
                        int iMin = gVar4.f14301g;
                        if (pVar5.f14351d == l3.e.b.MATCH_CONSTRAINT && pVar5.f14348a == 1) {
                            iMin = Math.min(iMin, gVar4.f14316m);
                        }
                        i43 = z10 ? i44 - iMin : i44 + iMin;
                        if (z10) {
                            pVar5.f14355h.d(i43);
                        } else {
                            pVar5.f14356i.d(i43);
                        }
                        if (i16 < i22 && i16 < i10) {
                            i43 = z10 ? i43 - (-pVar5.f14356i.f14300f) : i43 + (-pVar5.f14356i.f14300f);
                        }
                    }
                    i16++;
                }
                return;
            }
            if (i38 == 2) {
                float fY = this.f14353f == 0 ? this.f14349b.y() : this.f14349b.R();
                if (z10) {
                    fY = 1.0f - fY;
                }
                int i45 = (int) (((i20 - i13) * fY) + f12);
                if (i45 < 0 || i14 > 0) {
                    i45 = 0;
                }
                int i46 = z10 ? i15 - i45 : i15 + i45;
                while (i16 < size) {
                    p pVar6 = (p) this.f14284k.get(z10 ? size - (i16 + 1) : i16);
                    if (pVar6.f14349b.V() == 8) {
                        pVar6.f14355h.d(i46);
                        pVar6.f14356i.d(i46);
                    } else {
                        if (i16 > 0 && i16 >= i21) {
                            i46 = z10 ? i46 - pVar6.f14355h.f14300f : i46 + pVar6.f14355h.f14300f;
                        }
                        if (z10) {
                            pVar6.f14356i.d(i46);
                        } else {
                            pVar6.f14355h.d(i46);
                        }
                        g gVar5 = pVar6.f14352e;
                        int i47 = gVar5.f14301g;
                        if (pVar6.f14351d == l3.e.b.MATCH_CONSTRAINT && pVar6.f14348a == 1) {
                            i47 = gVar5.f14316m;
                        }
                        i46 = z10 ? i46 - i47 : i46 + i47;
                        if (z10) {
                            pVar6.f14355h.d(i46);
                        } else {
                            pVar6.f14356i.d(i46);
                        }
                        if (i16 < i22 && i16 < i10) {
                            i46 = z10 ? i46 - (-pVar6.f14356i.f14300f) : i46 + (-pVar6.f14356i.f14300f);
                        }
                    }
                    i16++;
                }
            }
        }
    }

    @Override // m3.p
    void d() {
        Iterator it = this.f14284k.iterator();
        while (it.hasNext()) {
            ((p) it.next()).d();
        }
        int size = this.f14284k.size();
        if (size < 1) {
            return;
        }
        l3.e eVar = ((p) this.f14284k.get(0)).f14349b;
        l3.e eVar2 = ((p) this.f14284k.get(size - 1)).f14349b;
        if (this.f14353f == 0) {
            l3.d dVar = eVar.O;
            l3.d dVar2 = eVar2.Q;
            f fVarI = i(dVar, 0);
            int iF = dVar.f();
            l3.e eVarR = r();
            if (eVarR != null) {
                iF = eVarR.O.f();
            }
            if (fVarI != null) {
                b(this.f14355h, fVarI, iF);
            }
            f fVarI2 = i(dVar2, 0);
            int iF2 = dVar2.f();
            l3.e eVarS = s();
            if (eVarS != null) {
                iF2 = eVarS.Q.f();
            }
            if (fVarI2 != null) {
                b(this.f14356i, fVarI2, -iF2);
            }
        } else {
            l3.d dVar3 = eVar.P;
            l3.d dVar4 = eVar2.R;
            f fVarI3 = i(dVar3, 1);
            int iF3 = dVar3.f();
            l3.e eVarR2 = r();
            if (eVarR2 != null) {
                iF3 = eVarR2.P.f();
            }
            if (fVarI3 != null) {
                b(this.f14355h, fVarI3, iF3);
            }
            f fVarI4 = i(dVar4, 1);
            int iF4 = dVar4.f();
            l3.e eVarS2 = s();
            if (eVarS2 != null) {
                iF4 = eVarS2.R.f();
            }
            if (fVarI4 != null) {
                b(this.f14356i, fVarI4, -iF4);
            }
        }
        this.f14355h.f14295a = this;
        this.f14356i.f14295a = this;
    }

    @Override // m3.p
    public void e() {
        for (int i10 = 0; i10 < this.f14284k.size(); i10++) {
            ((p) this.f14284k.get(i10)).e();
        }
    }

    @Override // m3.p
    void f() {
        this.f14350c = null;
        Iterator it = this.f14284k.iterator();
        while (it.hasNext()) {
            ((p) it.next()).f();
        }
    }

    @Override // m3.p
    public long j() {
        int size = this.f14284k.size();
        long j10 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            p pVar = (p) this.f14284k.get(i10);
            j10 = j10 + ((long) pVar.f14355h.f14300f) + pVar.j() + ((long) pVar.f14356i.f14300f);
        }
        return j10;
    }

    @Override // m3.p
    boolean m() {
        int size = this.f14284k.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!((p) this.f14284k.get(i10)).m()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ChainRun ");
        sb2.append(this.f14353f == 0 ? "horizontal : " : "vertical : ");
        for (p pVar : (java.lang.Iterable<p>) this.f14284k) {
            sb2.append("<");
            sb2.append(pVar);
            sb2.append("> ");
        }
        return sb2.toString();
    }
}
