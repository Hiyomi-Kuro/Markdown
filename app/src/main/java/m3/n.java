package m3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class n extends p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f14330k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    g f14331l;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14332a;

        static {
            int[] iArr = new int[p.b.values().length];
            f14332a = iArr;
            try {
                iArr[p.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14332a[p.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14332a[p.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public n(l3.e eVar) {
        super(eVar);
        f fVar = new f(this);
        this.f14330k = fVar;
        this.f14331l = null;
        this.f14355h.f14299e = f.a.TOP;
        this.f14356i.f14299e = f.a.BOTTOM;
        fVar.f14299e = f.a.BASELINE;
        this.f14353f = 1;
    }

    @Override // m3.p, m3.d
    public void a(d dVar) {
        float f10;
        float fV;
        float fV2;
        int i10;
        int i11 = a.f14332a[this.f14357j.ordinal()];
        if (i11 == 1) {
            p(dVar);
        } else if (i11 == 2) {
            o(dVar);
        } else if (i11 == 3) {
            l3.e eVar = this.f14349b;
            n(dVar, eVar.P, eVar.R, 1);
            return;
        }
        g gVar = this.f14352e;
        if (gVar.f14297c && !gVar.f14304j && this.f14351d == l3.e.b.MATCH_CONSTRAINT) {
            l3.e eVar2 = this.f14349b;
            int i12 = eVar2.f13720x;
            if (i12 == 2) {
                l3.e eVarK = eVar2.K();
                if (eVarK != null) {
                    g gVar2 = eVarK.f13684f.f14352e;
                    if (gVar2.f14304j) {
                        this.f14352e.d((int) ((gVar2.f14301g * this.f14349b.E) + 0.5f));
                    }
                }
            } else if (i12 == 3 && eVar2.f13682e.f14352e.f14304j) {
                int side = eVar2.w();
                int size;
                if (side == 0) {
                    l3.e widget = this.f14349b;
                    size = (int) ((widget.f13682e.f14352e.f14301g * widget.v()) + 0.5f);
                } else if (side == -1 || side == 1) {
                    l3.e widget = this.f14349b;
                    size = (int) ((widget.f13682e.f14352e.f14301g / widget.v()) + 0.5f);
                } else {
                    size = 0;
                }
                this.f14352e.d(size);
            }
        }
        f fVar = this.f14355h;
        if (fVar.f14297c) {
            f fVar2 = this.f14356i;
            if (fVar2.f14297c) {
                if (fVar.f14304j && fVar2.f14304j && this.f14352e.f14304j) {
                    return;
                }
                if (!this.f14352e.f14304j && this.f14351d == l3.e.b.MATCH_CONSTRAINT) {
                    l3.e eVar6 = this.f14349b;
                    if (eVar6.f13718w == 0 && !eVar6.k0()) {
                        f fVar3 = (f) this.f14355h.f14306l.get(0);
                        f fVar4 = (f) this.f14356i.f14306l.get(0);
                        int i13 = fVar3.f14301g;
                        f fVar5 = this.f14355h;
                        int i14 = i13 + fVar5.f14300f;
                        int i15 = fVar4.f14301g + this.f14356i.f14300f;
                        fVar5.d(i14);
                        this.f14356i.d(i15);
                        this.f14352e.d(i15 - i14);
                        return;
                    }
                }
                if (!this.f14352e.f14304j && this.f14351d == l3.e.b.MATCH_CONSTRAINT && this.f14348a == 1 && this.f14355h.f14306l.size() > 0 && this.f14356i.f14306l.size() > 0) {
                    f fVar6 = (f) this.f14355h.f14306l.get(0);
                    int i16 = (((f) this.f14356i.f14306l.get(0)).f14301g + this.f14356i.f14300f) - (fVar6.f14301g + this.f14355h.f14300f);
                    g gVar3 = this.f14352e;
                    int i17 = gVar3.f14316m;
                    if (i16 < i17) {
                        gVar3.d(i16);
                    } else {
                        gVar3.d(i17);
                    }
                }
                if (this.f14352e.f14304j && this.f14355h.f14306l.size() > 0 && this.f14356i.f14306l.size() > 0) {
                    f fVar7 = (f) this.f14355h.f14306l.get(0);
                    f fVar8 = (f) this.f14356i.f14306l.get(0);
                    int i18 = fVar7.f14301g + this.f14355h.f14300f;
                    int i19 = fVar8.f14301g + this.f14356i.f14300f;
                    float fR = this.f14349b.R();
                    if (fVar7 == fVar8) {
                        i18 = fVar7.f14301g;
                        i19 = fVar8.f14301g;
                        fR = 0.5f;
                    }
                    this.f14355h.d((int) (i18 + 0.5f + (((i19 - i18) - this.f14352e.f14301g) * fR)));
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
            this.f14352e.d(eVar.x());
        }
        if (!this.f14352e.f14304j) {
            this.f14351d = this.f14349b.T();
            if (this.f14349b.Z()) {
                this.f14331l = new m3.a(this);
            }
            l3.e.b bVar = this.f14351d;
            if (bVar != l3.e.b.MATCH_CONSTRAINT) {
                if (bVar == l3.e.b.MATCH_PARENT && (eVarK2 = this.f14349b.K()) != null && eVarK2.T() == l3.e.b.FIXED) {
                    int iX = (eVarK2.x() - this.f14349b.P.f()) - this.f14349b.R.f();
                    b(this.f14355h, eVarK2.f13684f.f14355h, this.f14349b.P.f());
                    b(this.f14356i, eVarK2.f13684f.f14356i, -this.f14349b.R.f());
                    this.f14352e.d(iX);
                    return;
                }
                if (this.f14351d == l3.e.b.FIXED) {
                    this.f14352e.d(this.f14349b.x());
                }
            }
        } else if (this.f14351d == l3.e.b.MATCH_PARENT && (eVarK = this.f14349b.K()) != null && eVarK.T() == l3.e.b.FIXED) {
            b(this.f14355h, eVarK.f13684f.f14355h, this.f14349b.P.f());
            b(this.f14356i, eVarK.f13684f.f14356i, -this.f14349b.R.f());
            return;
        }
        g gVar = this.f14352e;
        boolean z10 = gVar.f14304j;
        if (z10) {
            l3.e eVar2 = this.f14349b;
            if (eVar2.f13674a) {
                l3.d[] dVarArr = eVar2.W;
                l3.d dVar = dVarArr[2];
                l3.d dVar2 = dVar.f13659f;
                if (dVar2 != null && dVarArr[3].f13659f != null) {
                    if (eVar2.k0()) {
                        this.f14355h.f14300f = this.f14349b.W[2].f();
                        this.f14356i.f14300f = -this.f14349b.W[3].f();
                    } else {
                        f fVarH = h(this.f14349b.W[2]);
                        if (fVarH != null) {
                            b(this.f14355h, fVarH, this.f14349b.W[2].f());
                        }
                        f fVarH2 = h(this.f14349b.W[3]);
                        if (fVarH2 != null) {
                            b(this.f14356i, fVarH2, -this.f14349b.W[3].f());
                        }
                        this.f14355h.f14296b = true;
                        this.f14356i.f14296b = true;
                    }
                    if (this.f14349b.Z()) {
                        b(this.f14330k, this.f14355h, this.f14349b.p());
                        return;
                    }
                    return;
                }
                if (dVar2 != null) {
                    f fVarH3 = h(dVar);
                    if (fVarH3 != null) {
                        b(this.f14355h, fVarH3, this.f14349b.W[2].f());
                        b(this.f14356i, this.f14355h, this.f14352e.f14301g);
                        if (this.f14349b.Z()) {
                            b(this.f14330k, this.f14355h, this.f14349b.p());
                            return;
                        }
                        return;
                    }
                    return;
                }
                l3.d dVar3 = dVarArr[3];
                if (dVar3.f13659f != null) {
                    f fVarH4 = h(dVar3);
                    if (fVarH4 != null) {
                        b(this.f14356i, fVarH4, -this.f14349b.W[3].f());
                        b(this.f14355h, this.f14356i, -this.f14352e.f14301g);
                    }
                    if (this.f14349b.Z()) {
                        b(this.f14330k, this.f14355h, this.f14349b.p());
                        return;
                    }
                    return;
                }
                l3.d dVar4 = dVarArr[4];
                if (dVar4.f13659f != null) {
                    f fVarH5 = h(dVar4);
                    if (fVarH5 != null) {
                        b(this.f14330k, fVarH5, 0);
                        b(this.f14355h, this.f14330k, -this.f14349b.p());
                        b(this.f14356i, this.f14355h, this.f14352e.f14301g);
                        return;
                    }
                    return;
                }
                if ((eVar2 instanceof l3.i) || eVar2.K() == null || this.f14349b.o(l3.d.b.CENTER).f13659f != null) {
                    return;
                }
                b(this.f14355h, this.f14349b.K().f13684f.f14355h, this.f14349b.Y());
                b(this.f14356i, this.f14355h, this.f14352e.f14301g);
                if (this.f14349b.Z()) {
                    b(this.f14330k, this.f14355h, this.f14349b.p());
                    return;
                }
                return;
            }
        }
        if (z10 || this.f14351d != l3.e.b.MATCH_CONSTRAINT) {
            gVar.b(this);
        } else {
            l3.e eVar3 = this.f14349b;
            int i10 = eVar3.f13720x;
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
            } else if (i10 == 3 && !eVar3.k0()) {
                l3.e eVar4 = this.f14349b;
                if (eVar4.f13718w != 3) {
                    g gVar4 = eVar4.f13682e.f14352e;
                    this.f14352e.f14306l.add(gVar4);
                    gVar4.f14305k.add(this.f14352e);
                    g gVar5 = this.f14352e;
                    gVar5.f14296b = true;
                    gVar5.f14305k.add(this.f14355h);
                    this.f14352e.f14305k.add(this.f14356i);
                }
            }
        }
        l3.e eVar5 = this.f14349b;
        l3.d[] dVarArr2 = eVar5.W;
        l3.d dVar5 = dVarArr2[2];
        l3.d dVar6 = dVar5.f13659f;
        if (dVar6 != null && dVarArr2[3].f13659f != null) {
            if (eVar5.k0()) {
                this.f14355h.f14300f = this.f14349b.W[2].f();
                this.f14356i.f14300f = -this.f14349b.W[3].f();
            } else {
                f fVarH6 = h(this.f14349b.W[2]);
                f fVarH7 = h(this.f14349b.W[3]);
                if (fVarH6 != null) {
                    fVarH6.b(this);
                }
                if (fVarH7 != null) {
                    fVarH7.b(this);
                }
                this.f14357j = p.b.CENTER;
            }
            if (this.f14349b.Z()) {
                c(this.f14330k, this.f14355h, 1, this.f14331l);
            }
        } else if (dVar6 != null) {
            f fVarH8 = h(dVar5);
            if (fVarH8 != null) {
                b(this.f14355h, fVarH8, this.f14349b.W[2].f());
                c(this.f14356i, this.f14355h, 1, this.f14352e);
                if (this.f14349b.Z()) {
                    c(this.f14330k, this.f14355h, 1, this.f14331l);
                }
                l3.e.b bVar2 = this.f14351d;
                l3.e.b bVar3 = l3.e.b.MATCH_CONSTRAINT;
                if (bVar2 == bVar3 && this.f14349b.v() > 0.0f) {
                    l lVar = this.f14349b.f13682e;
                    if (lVar.f14351d == bVar3) {
                        lVar.f14352e.f14305k.add(this.f14352e);
                        this.f14352e.f14306l.add(this.f14349b.f13682e.f14352e);
                        this.f14352e.f14295a = this;
                    }
                }
            }
        } else {
            l3.d dVar7 = dVarArr2[3];
            if (dVar7.f13659f != null) {
                f fVarH9 = h(dVar7);
                if (fVarH9 != null) {
                    b(this.f14356i, fVarH9, -this.f14349b.W[3].f());
                    c(this.f14355h, this.f14356i, -1, this.f14352e);
                    if (this.f14349b.Z()) {
                        c(this.f14330k, this.f14355h, 1, this.f14331l);
                    }
                }
            } else {
                l3.d dVar8 = dVarArr2[4];
                if (dVar8.f13659f != null) {
                    f fVarH10 = h(dVar8);
                    if (fVarH10 != null) {
                        b(this.f14330k, fVarH10, 0);
                        c(this.f14355h, this.f14330k, -1, this.f14331l);
                        c(this.f14356i, this.f14355h, 1, this.f14352e);
                    }
                } else if (!(eVar5 instanceof l3.i) && eVar5.K() != null) {
                    b(this.f14355h, this.f14349b.K().f13684f.f14355h, this.f14349b.Y());
                    c(this.f14356i, this.f14355h, 1, this.f14352e);
                    if (this.f14349b.Z()) {
                        c(this.f14330k, this.f14355h, 1, this.f14331l);
                    }
                    l3.e.b bVar4 = this.f14351d;
                    l3.e.b bVar5 = l3.e.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar5 && this.f14349b.v() > 0.0f) {
                        l lVar2 = this.f14349b.f13682e;
                        if (lVar2.f14351d == bVar5) {
                            lVar2.f14352e.f14305k.add(this.f14352e);
                            this.f14352e.f14306l.add(this.f14349b.f13682e.f14352e);
                            this.f14352e.f14295a = this;
                        }
                    }
                }
            }
        }
        if (this.f14352e.f14306l.size() == 0) {
            this.f14352e.f14297c = true;
        }
    }

    @Override // m3.p
    public void e() {
        f fVar = this.f14355h;
        if (fVar.f14304j) {
            this.f14349b.n1(fVar.f14301g);
        }
    }

    @Override // m3.p
    void f() {
        this.f14350c = null;
        this.f14355h.c();
        this.f14356i.c();
        this.f14330k.c();
        this.f14352e.c();
        this.f14354g = false;
    }

    @Override // m3.p
    boolean m() {
        return this.f14351d != l3.e.b.MATCH_CONSTRAINT || this.f14349b.f13720x == 0;
    }

    void q() {
        this.f14354g = false;
        this.f14355h.c();
        this.f14355h.f14304j = false;
        this.f14356i.c();
        this.f14356i.f14304j = false;
        this.f14330k.c();
        this.f14330k.f14304j = false;
        this.f14352e.f14304j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f14349b.t();
    }
}
