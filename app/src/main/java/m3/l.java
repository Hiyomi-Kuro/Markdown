package m3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class l extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static int[] f14320k = new int[2];

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14321a;

        static {
            int[] iArr = new int[p.b.values().length];
            f14321a = iArr;
            try {
                iArr[p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14321a[p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14321a[p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public l(l3.e eVar) {
        super(eVar);
        this.f14355h.f14299e = f.a.LEFT;
        this.f14356i.f14299e = f.a.RIGHT;
        this.f14353f = 0;
    }

    private void q(int[] iArr, int i10, int i11, int i12, int i13, float f10, int i14) {
        int i15 = i11 - i10;
        int i16 = i13 - i12;
        if (i14 != -1) {
            if (i14 == 0) {
                iArr[0] = (int) ((i16 * f10) + 0.5f);
                iArr[1] = i16;
                return;
            } else {
                if (i14 != 1) {
                    return;
                }
                iArr[0] = i15;
                iArr[1] = (int) ((i15 * f10) + 0.5f);
                return;
            }
        }
        int i17 = (int) ((i16 * f10) + 0.5f);
        int i18 = (int) ((i15 / f10) + 0.5f);
        if (i17 <= i15) {
            iArr[0] = i17;
            iArr[1] = i16;
        } else if (i18 <= i16) {
            iArr[0] = i15;
            iArr[1] = i18;
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:124:0x02dd  */
    @Override // m3.p, m3.d
    public void a(d dVar) {
        int iG;
        int i10;
        int iG2;
        float f10;
        float fV;
        float fV2;
        int i11;
        int i12 = a.f14321a[this.f14357j.ordinal()];
        if (i12 == 1) {
            p(dVar);
        } else if (i12 == 2) {
            o(dVar);
        } else if (i12 == 3) {
            l3.e eVar = this.f14349b;
            n(dVar, eVar.O, eVar.Q, 0);
            return;
        }
        if (!this.f14352e.f14304j && this.f14351d == l3.e.b.MATCH_CONSTRAINT) {
            l3.e eVar2 = this.f14349b;
            int i13 = eVar2.f13718w;
            if (i13 == 2) {
                l3.e eVarK = eVar2.K();
                if (eVarK != null) {
                    g gVar = eVarK.f13682e.f14352e;
                    if (gVar.f14304j) {
                        this.f14352e.d((int) ((gVar.f14301g * this.f14349b.B) + 0.5f));
                    }
                }
            } else if (i13 == 3) {
                int i14 = eVar2.f13720x;
                if (i14 == 0 || i14 == 3) {
                    n nVar = eVar2.f13684f;
                    f fVar = nVar.f14355h;
                    f fVar2 = nVar.f14356i;
                    boolean z10 = eVar2.O.f13659f != null;
                    boolean z11 = eVar2.P.f13659f != null;
                    boolean z12 = eVar2.Q.f13659f != null;
                    boolean z13 = eVar2.R.f13659f != null;
                    int iW = eVar2.w();
                    if (z10 && z11 && z12 && z13) {
                        float fV3 = this.f14349b.v();
                        if (fVar.f14304j && fVar2.f14304j) {
                            f fVar3 = this.f14355h;
                            if (fVar3.f14297c && this.f14356i.f14297c) {
                                q(f14320k, this.f14355h.f14300f + ((f) fVar3.f14306l.get(0)).f14301g, ((f) this.f14356i.f14306l.get(0)).f14301g - this.f14356i.f14300f, fVar.f14300f + fVar.f14301g, fVar2.f14301g - fVar2.f14300f, fV3, iW);
                                this.f14352e.d(f14320k[0]);
                                this.f14349b.f13684f.f14352e.d(f14320k[1]);
                                return;
                            }
                            return;
                        }
                        f fVar4 = this.f14355h;
                        if (fVar4.f14304j) {
                            f fVar5 = this.f14356i;
                            if (fVar5.f14304j) {
                                if (!fVar.f14297c || !fVar2.f14297c) {
                                    return;
                                }
                                q(f14320k, fVar4.f14301g + fVar4.f14300f, fVar5.f14301g - fVar5.f14300f, fVar.f14300f + ((f) fVar.f14306l.get(0)).f14301g, ((f) fVar2.f14306l.get(0)).f14301g - fVar2.f14300f, fV3, iW);
                                this.f14352e.d(f14320k[0]);
                                this.f14349b.f13684f.f14352e.d(f14320k[1]);
                            }
                        }
                        f fVar6 = this.f14355h;
                        if (!fVar6.f14297c || !this.f14356i.f14297c || !fVar.f14297c || !fVar2.f14297c) {
                            return;
                        }
                        q(f14320k, this.f14355h.f14300f + ((f) fVar6.f14306l.get(0)).f14301g, ((f) this.f14356i.f14306l.get(0)).f14301g - this.f14356i.f14300f, fVar.f14300f + ((f) fVar.f14306l.get(0)).f14301g, ((f) fVar2.f14306l.get(0)).f14301g - fVar2.f14300f, fV3, iW);
                        this.f14352e.d(f14320k[0]);
                        this.f14349b.f13684f.f14352e.d(f14320k[1]);
                    } else if (z10 && z12) {
                        if (!this.f14355h.f14297c || !this.f14356i.f14297c) {
                            return;
                        }
                        float fV4 = this.f14349b.v();
                        int i15 = ((f) this.f14355h.f14306l.get(0)).f14301g + this.f14355h.f14300f;
                        int i16 = ((f) this.f14356i.f14306l.get(0)).f14301g - this.f14356i.f14300f;
                        if (iW == -1 || iW == 0) {
                            int iG3 = g(i16 - i15, 0);
                            int i17 = (int) ((iG3 * fV4) + 0.5f);
                            int iG4 = g(i17, 1);
                            if (i17 != iG4) {
                                iG3 = (int) ((iG4 / fV4) + 0.5f);
                            }
                            this.f14352e.d(iG3);
                            this.f14349b.f13684f.f14352e.d(iG4);
                        } else if (iW == 1) {
                            int iG5 = g(i16 - i15, 0);
                            int i18 = (int) ((iG5 / fV4) + 0.5f);
                            int iG6 = g(i18, 1);
                            if (i18 != iG6) {
                                iG5 = (int) ((iG6 * fV4) + 0.5f);
                            }
                            this.f14352e.d(iG5);
                            this.f14349b.f13684f.f14352e.d(iG6);
                        }
                    } else if (z11 && z13) {
                        if (!fVar.f14297c || !fVar2.f14297c) {
                            return;
                        }
                        float fV5 = this.f14349b.v();
                        int i19 = ((f) fVar.f14306l.get(0)).f14301g + fVar.f14300f;
                        int i20 = ((f) fVar2.f14306l.get(0)).f14301g - fVar2.f14300f;
                        if (iW == -1) {
                            iG = g(i20 - i19, 1);
                            i10 = (int) ((iG / fV5) + 0.5f);
                            iG2 = g(i10, 0);
                            if (i10 != iG2) {
                                iG = (int) ((iG2 * fV5) + 0.5f);
                            }
                            this.f14352e.d(iG2);
                            this.f14349b.f13684f.f14352e.d(iG);
                        } else if (iW == 0) {
                            int iG7 = g(i20 - i19, 1);
                            int i21 = (int) ((iG7 * fV5) + 0.5f);
                            int iG8 = g(i21, 0);
                            if (i21 != iG8) {
                                iG7 = (int) ((iG8 / fV5) + 0.5f);
                            }
                            this.f14352e.d(iG8);
                            this.f14349b.f13684f.f14352e.d(iG7);
                        } else if (iW == 1) {
                            iG = g(i20 - i19, 1);
                            i10 = (int) ((iG / fV5) + 0.5f);
                            iG2 = g(i10, 0);
                            if (i10 != iG2) {
                                iG = (int) ((iG2 * fV5) + 0.5f);
                            }
                            this.f14352e.d(iG2);
                            this.f14349b.f13684f.f14352e.d(iG);
                        }
                    }
                } else {
                    int side = eVar2.w();
                    int size;
                    if (side == 0) {
                        l3.e widget = this.f14349b;
                        size = (int) ((widget.f13684f.f14352e.f14301g / widget.v()) + 0.5f);
                    } else if (side == -1 || side == 1) {
                        l3.e widget = this.f14349b;
                        size = (int) ((widget.f13684f.f14352e.f14301g * widget.v()) + 0.5f);
                    } else {
                        size = 0;
                    }
                    this.f14352e.d(size);
                }
            }
        }
        f fVar7 = this.f14355h;
        if (fVar7.f14297c) {
            f fVar8 = this.f14356i;
            if (fVar8.f14297c) {
                if (fVar7.f14304j && fVar8.f14304j && this.f14352e.f14304j) {
                    return;
                }
                if (!this.f14352e.f14304j && this.f14351d == l3.e.b.MATCH_CONSTRAINT) {
                    l3.e eVar6 = this.f14349b;
                    if (eVar6.f13718w == 0 && !eVar6.i0()) {
                        f fVar9 = (f) this.f14355h.f14306l.get(0);
                        f fVar10 = (f) this.f14356i.f14306l.get(0);
                        int i22 = fVar9.f14301g;
                        f fVar11 = this.f14355h;
                        int i23 = i22 + fVar11.f14300f;
                        int i24 = fVar10.f14301g + this.f14356i.f14300f;
                        fVar11.d(i23);
                        this.f14356i.d(i24);
                        this.f14352e.d(i24 - i23);
                        return;
                    }
                }
                if (!this.f14352e.f14304j && this.f14351d == l3.e.b.MATCH_CONSTRAINT && this.f14348a == 1 && this.f14355h.f14306l.size() > 0 && this.f14356i.f14306l.size() > 0) {
                    int iMin = Math.min((((f) this.f14356i.f14306l.get(0)).f14301g + this.f14356i.f14300f) - (((f) this.f14355h.f14306l.get(0)).f14301g + this.f14355h.f14300f), this.f14352e.f14316m);
                    l3.e eVar7 = this.f14349b;
                    int i25 = eVar7.A;
                    int iMax = Math.max(eVar7.f13724z, iMin);
                    if (i25 > 0) {
                        iMax = Math.min(i25, iMax);
                    }
                    this.f14352e.d(iMax);
                }
                if (this.f14352e.f14304j) {
                    f fVar12 = (f) this.f14355h.f14306l.get(0);
                    f fVar13 = (f) this.f14356i.f14306l.get(0);
                    int i26 = fVar12.f14301g + this.f14355h.f14300f;
                    int i27 = fVar13.f14301g + this.f14356i.f14300f;
                    float fY = this.f14349b.y();
                    if (fVar12 == fVar13) {
                        i26 = fVar12.f14301g;
                        i27 = fVar13.f14301g;
                        fY = 0.5f;
                    }
                    this.f14355h.d((int) (i26 + 0.5f + (((i27 - i26) - this.f14352e.f14301g) * fY)));
                    this.f14356i.d(this.f14355h.f14301g + this.f14352e.f14301g);
                }
            }
        }
    }

    @Override // m3.p
    void d() {
        l3.e eVarK;
        l3.e eVarK2;
        l3.e eVar = this.f14349b;
        if (eVar.f13674a) {
            this.f14352e.d(eVar.W());
        }
        if (this.f14352e.f14304j) {
            l3.e.b bVar = this.f14351d;
            l3.e.b bVar2 = l3.e.b.MATCH_PARENT;
            if (bVar == bVar2 && (eVarK = this.f14349b.K()) != null && (eVarK.A() == l3.e.b.FIXED || eVarK.A() == bVar2)) {
                b(this.f14355h, eVarK.f13682e.f14355h, this.f14349b.O.f());
                b(this.f14356i, eVarK.f13682e.f14356i, -this.f14349b.Q.f());
                return;
            }
        } else {
            l3.e.b bVarA = this.f14349b.A();
            this.f14351d = bVarA;
            if (bVarA != l3.e.b.MATCH_CONSTRAINT) {
                l3.e.b bVar3 = l3.e.b.MATCH_PARENT;
                if (bVarA == bVar3 && (eVarK2 = this.f14349b.K()) != null && (eVarK2.A() == l3.e.b.FIXED || eVarK2.A() == bVar3)) {
                    int iW = (eVarK2.W() - this.f14349b.O.f()) - this.f14349b.Q.f();
                    b(this.f14355h, eVarK2.f13682e.f14355h, this.f14349b.O.f());
                    b(this.f14356i, eVarK2.f13682e.f14356i, -this.f14349b.Q.f());
                    this.f14352e.d(iW);
                    return;
                }
                if (this.f14351d == l3.e.b.FIXED) {
                    this.f14352e.d(this.f14349b.W());
                }
            }
        }
        g gVar = this.f14352e;
        if (gVar.f14304j) {
            l3.e eVar2 = this.f14349b;
            if (eVar2.f13674a) {
                l3.d[] dVarArr = eVar2.W;
                l3.d dVar = dVarArr[0];
                l3.d dVar2 = dVar.f13659f;
                if (dVar2 != null && dVarArr[1].f13659f != null) {
                    if (eVar2.i0()) {
                        this.f14355h.f14300f = this.f14349b.W[0].f();
                        this.f14356i.f14300f = -this.f14349b.W[1].f();
                        return;
                    }
                    f fVarH = h(this.f14349b.W[0]);
                    if (fVarH != null) {
                        b(this.f14355h, fVarH, this.f14349b.W[0].f());
                    }
                    f fVarH2 = h(this.f14349b.W[1]);
                    if (fVarH2 != null) {
                        b(this.f14356i, fVarH2, -this.f14349b.W[1].f());
                    }
                    this.f14355h.f14296b = true;
                    this.f14356i.f14296b = true;
                    return;
                }
                if (dVar2 != null) {
                    f fVarH3 = h(dVar);
                    if (fVarH3 != null) {
                        b(this.f14355h, fVarH3, this.f14349b.W[0].f());
                        b(this.f14356i, this.f14355h, this.f14352e.f14301g);
                        return;
                    }
                    return;
                }
                l3.d dVar3 = dVarArr[1];
                if (dVar3.f13659f != null) {
                    f fVarH4 = h(dVar3);
                    if (fVarH4 != null) {
                        b(this.f14356i, fVarH4, -this.f14349b.W[1].f());
                        b(this.f14355h, this.f14356i, -this.f14352e.f14301g);
                        return;
                    }
                    return;
                }
                if ((eVar2 instanceof l3.i) || eVar2.K() == null || this.f14349b.o(l3.d.b.CENTER).f13659f != null) {
                    return;
                }
                b(this.f14355h, this.f14349b.K().f13682e.f14355h, this.f14349b.X());
                b(this.f14356i, this.f14355h, this.f14352e.f14301g);
                return;
            }
        }
        if (this.f14351d == l3.e.b.MATCH_CONSTRAINT) {
            l3.e eVar3 = this.f14349b;
            int i10 = eVar3.f13718w;
            if (i10 == 2) {
                l3.e eVarK3 = eVar3.K();
                if (eVarK3 != null) {
                    g gVar2 = eVarK3.f13684f.f14352e;
                    this.f14352e.f14306l.add(gVar2);
                    gVar2.f14305k.add(this.f14352e);
                    g gVar3 = this.f14352e;
                    gVar3.f14296b = true;
                    gVar3.f14305k.add(this.f14355h);
                    this.f14352e.f14305k.add(this.f14356i);
                }
            } else if (i10 == 3) {
                if (eVar3.f13720x == 3) {
                    this.f14355h.f14295a = this;
                    this.f14356i.f14295a = this;
                    n nVar = eVar3.f13684f;
                    nVar.f14355h.f14295a = this;
                    nVar.f14356i.f14295a = this;
                    gVar.f14295a = this;
                    if (eVar3.k0()) {
                        this.f14352e.f14306l.add(this.f14349b.f13684f.f14352e);
                        this.f14349b.f13684f.f14352e.f14305k.add(this.f14352e);
                        n nVar2 = this.f14349b.f13684f;
                        nVar2.f14352e.f14295a = this;
                        this.f14352e.f14306l.add(nVar2.f14355h);
                        this.f14352e.f14306l.add(this.f14349b.f13684f.f14356i);
                        this.f14349b.f13684f.f14355h.f14305k.add(this.f14352e);
                        this.f14349b.f13684f.f14356i.f14305k.add(this.f14352e);
                    } else if (this.f14349b.i0()) {
                        this.f14349b.f13684f.f14352e.f14306l.add(this.f14352e);
                        this.f14352e.f14305k.add(this.f14349b.f13684f.f14352e);
                    } else {
                        this.f14349b.f13684f.f14352e.f14306l.add(this.f14352e);
                    }
                } else {
                    g gVar4 = eVar3.f13684f.f14352e;
                    gVar.f14306l.add(gVar4);
                    gVar4.f14305k.add(this.f14352e);
                    this.f14349b.f13684f.f14355h.f14305k.add(this.f14352e);
                    this.f14349b.f13684f.f14356i.f14305k.add(this.f14352e);
                    g gVar5 = this.f14352e;
                    gVar5.f14296b = true;
                    gVar5.f14305k.add(this.f14355h);
                    this.f14352e.f14305k.add(this.f14356i);
                    this.f14355h.f14306l.add(this.f14352e);
                    this.f14356i.f14306l.add(this.f14352e);
                }
            }
        }
        l3.e eVar4 = this.f14349b;
        l3.d[] dVarArr2 = eVar4.W;
        l3.d dVar4 = dVarArr2[0];
        l3.d dVar5 = dVar4.f13659f;
        if (dVar5 != null && dVarArr2[1].f13659f != null) {
            if (eVar4.i0()) {
                this.f14355h.f14300f = this.f14349b.W[0].f();
                this.f14356i.f14300f = -this.f14349b.W[1].f();
                return;
            }
            f fVarH5 = h(this.f14349b.W[0]);
            f fVarH6 = h(this.f14349b.W[1]);
            if (fVarH5 != null) {
                fVarH5.b(this);
            }
            if (fVarH6 != null) {
                fVarH6.b(this);
            }
            this.f14357j = p.b.CENTER;
            return;
        }
        if (dVar5 != null) {
            f fVarH7 = h(dVar4);
            if (fVarH7 != null) {
                b(this.f14355h, fVarH7, this.f14349b.W[0].f());
                c(this.f14356i, this.f14355h, 1, this.f14352e);
                return;
            }
            return;
        }
        l3.d dVar6 = dVarArr2[1];
        if (dVar6.f13659f != null) {
            f fVarH8 = h(dVar6);
            if (fVarH8 != null) {
                b(this.f14356i, fVarH8, -this.f14349b.W[1].f());
                c(this.f14355h, this.f14356i, -1, this.f14352e);
                return;
            }
            return;
        }
        if ((eVar4 instanceof l3.i) || eVar4.K() == null) {
            return;
        }
        b(this.f14355h, this.f14349b.K().f13682e.f14355h, this.f14349b.X());
        c(this.f14356i, this.f14355h, 1, this.f14352e);
    }

    @Override // m3.p
    public void e() {
        f fVar = this.f14355h;
        if (fVar.f14304j) {
            this.f14349b.m1(fVar.f14301g);
        }
    }

    @Override // m3.p
    void f() {
        this.f14350c = null;
        this.f14355h.c();
        this.f14356i.c();
        this.f14352e.c();
        this.f14354g = false;
    }

    @Override // m3.p
    boolean m() {
        return this.f14351d != l3.e.b.MATCH_CONSTRAINT || this.f14349b.f13718w == 0;
    }

    void r() {
        this.f14354g = false;
        this.f14355h.c();
        this.f14355h.f14304j = false;
        this.f14356i.c();
        this.f14356i.f14304j = false;
        this.f14352e.f14304j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f14349b.t();
    }
}
