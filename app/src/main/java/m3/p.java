package m3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    l3.e f14349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    m f14350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected l3.e.b f14351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    g f14352e = new g(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14353f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f14354g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public f f14355h = new f(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f f14356i = new f(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected b f14357j = b.NONE;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14358a;

        static {
            int[] iArr = new int[l3.d.b.values().length];
            f14358a = iArr;
            try {
                iArr[l3.d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14358a[l3.d.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14358a[l3.d.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14358a[l3.d.b.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14358a[l3.d.b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    enum b {
        NONE,
        START,
        END,
        CENTER
    }

    public p(l3.e eVar) {
        this.f14349b = eVar;
    }

    private void l(int i10, int i11) {
        int i12 = this.f14348a;
        if (i12 == 0) {
            this.f14352e.d(g(i11, i10));
            return;
        }
        if (i12 == 1) {
            this.f14352e.d(Math.min(g(this.f14352e.f14316m, i10), i11));
            return;
        }
        if (i12 == 2) {
            l3.e eVarK = this.f14349b.K();
            if (eVarK != null) {
                g gVar = (i10 == 0 ? eVarK.f13682e : eVarK.f13684f).f14352e;
                if (gVar.f14304j) {
                    l3.e eVar = this.f14349b;
                    this.f14352e.d(g((int) ((gVar.f14301g * (i10 == 0 ? eVar.B : eVar.E)) + 0.5f), i10));
                    return;
                }
                return;
            }
            return;
        }
        if (i12 != 3) {
            return;
        }
        l3.e eVar2 = this.f14349b;
        p pVar = eVar2.f13682e;
        l3.e.b bVar = pVar.f14351d;
        l3.e.b bVar2 = l3.e.b.MATCH_CONSTRAINT;
        if (bVar == bVar2 && pVar.f14348a == 3) {
            n nVar = eVar2.f13684f;
            if (nVar.f14351d == bVar2 && nVar.f14348a == 3) {
                return;
            }
        }
        if (i10 == 0) {
            pVar = eVar2.f13684f;
        }
        if (pVar.f14352e.f14304j) {
            float fV = eVar2.v();
            this.f14352e.d(i10 == 1 ? (int) ((pVar.f14352e.f14301g / fV) + 0.5f) : (int) ((fV * pVar.f14352e.f14301g) + 0.5f));
        }
    }

    @Override // m3.d
    public abstract void a(d dVar);

    protected final void b(f fVar, f fVar2, int i10) {
        fVar.f14306l.add(fVar2);
        fVar.f14300f = i10;
        fVar2.f14305k.add(fVar);
    }

    protected final void c(f fVar, f fVar2, int i10, g gVar) {
        fVar.f14306l.add(fVar2);
        fVar.f14306l.add(this.f14352e);
        fVar.f14302h = i10;
        fVar.f14303i = gVar;
        fVar2.f14305k.add(fVar);
        gVar.f14305k.add(fVar);
    }

    abstract void d();

    abstract void e();

    abstract void f();

    protected final int g(int i10, int i11) {
        if (i11 == 0) {
            l3.e eVar = this.f14349b;
            int i12 = eVar.A;
            int iMax = Math.max(eVar.f13724z, i10);
            if (i12 > 0) {
                iMax = Math.min(i12, i10);
            }
            if (iMax != i10) {
                return iMax;
            }
        } else {
            l3.e eVar2 = this.f14349b;
            int i13 = eVar2.D;
            int iMax2 = Math.max(eVar2.C, i10);
            if (i13 > 0) {
                iMax2 = Math.min(i13, i10);
            }
            if (iMax2 != i10) {
                return iMax2;
            }
        }
        return i10;
    }

    protected final f h(l3.d dVar) {
        l3.d dVar2 = dVar.f13659f;
        if (dVar2 == null) {
            return null;
        }
        l3.e eVar = dVar2.f13657d;
        int i10 = a.f14358a[dVar2.f13658e.ordinal()];
        if (i10 == 1) {
            return eVar.f13682e.f14355h;
        }
        if (i10 == 2) {
            return eVar.f13682e.f14356i;
        }
        if (i10 == 3) {
            return eVar.f13684f.f14355h;
        }
        if (i10 == 4) {
            return eVar.f13684f.f14330k;
        }
        if (i10 != 5) {
            return null;
        }
        return eVar.f13684f.f14356i;
    }

    protected final f i(l3.d dVar, int i10) {
        l3.d dVar2 = dVar.f13659f;
        if (dVar2 == null) {
            return null;
        }
        l3.e eVar = dVar2.f13657d;
        p pVar = i10 == 0 ? eVar.f13682e : eVar.f13684f;
        int i11 = a.f14358a[dVar2.f13658e.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 5) {
                        return null;
                    }
                }
            }
            return pVar.f14356i;
        }
        return pVar.f14355h;
    }

    public long j() {
        g gVar = this.f14352e;
        if (gVar.f14304j) {
            return gVar.f14301g;
        }
        return 0L;
    }

    public boolean k() {
        return this.f14354g;
    }

    abstract boolean m();

    protected void n(d dVar, l3.d dVar2, l3.d dVar3, int i10) {
        f fVarH = h(dVar2);
        f fVarH2 = h(dVar3);
        if (fVarH.f14304j && fVarH2.f14304j) {
            int iF = fVarH.f14301g + dVar2.f();
            int iF2 = fVarH2.f14301g - dVar3.f();
            int i11 = iF2 - iF;
            if (!this.f14352e.f14304j && this.f14351d == l3.e.b.MATCH_CONSTRAINT) {
                l(i10, i11);
            }
            g gVar = this.f14352e;
            if (gVar.f14304j) {
                if (gVar.f14301g == i11) {
                    this.f14355h.d(iF);
                    this.f14356i.d(iF2);
                    return;
                }
                l3.e eVar = this.f14349b;
                float fY = i10 == 0 ? eVar.y() : eVar.R();
                if (fVarH == fVarH2) {
                    iF = fVarH.f14301g;
                    iF2 = fVarH2.f14301g;
                    fY = 0.5f;
                }
                this.f14355h.d((int) (iF + 0.5f + (((iF2 - iF) - this.f14352e.f14301g) * fY)));
                this.f14356i.d(this.f14355h.f14301g + this.f14352e.f14301g);
            }
        }
    }

    protected void o(d dVar) {
    }

    protected void p(d dVar) {
    }
}
