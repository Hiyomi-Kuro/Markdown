package ed;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class m0 extends bd.b implements dd.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f9865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dd.b f9866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t0 f9867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dd.r[] f9868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final fd.b f9869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final dd.f f9870f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f9871g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f9872h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f9873i;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9874a;

        static {
            int[] iArr = new int[t0.values().length];
            try {
                iArr[t0.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[t0.MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[t0.POLY_OBJ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f9874a = iArr;
        }
    }

    public m0(h hVar, dd.b bVar, t0 t0Var, dd.r[] rVarArr) {
        m9.t.e(hVar, "composer");
        m9.t.e(bVar, "json");
        m9.t.e(t0Var, "mode");
        this.f9865a = hVar;
        this.f9866b = bVar;
        this.f9867c = t0Var;
        this.f9868d = rVarArr;
        this.f9869e = d().d();
        this.f9870f = d().c();
        int iOrdinal = t0Var.ordinal();
        if (rVarArr != null) {
            dd.r rVar = rVarArr[iOrdinal];
            if (rVar == null && rVar == this) {
                return;
            }
            rVarArr[iOrdinal] = this;
        }
    }

    private final void H(String str, String str2) {
        this.f9865a.c();
        E(str);
        this.f9865a.f(':');
        this.f9865a.p();
        E(str2);
    }

    @Override // bd.b, bd.j
    public void A(int i10) {
        if (this.f9871g) {
            E(String.valueOf(i10));
        } else {
            this.f9865a.i(i10);
        }
    }

    @Override // bd.b, bd.j
    public void B(long j10) {
        if (this.f9871g) {
            E(String.valueOf(j10));
        } else {
            this.f9865a.j(j10);
        }
    }

    @Override // bd.b, bd.j
    public void E(String str) {
        m9.t.e(str, "value");
        this.f9865a.n(str);
    }

    @Override // bd.b
    public boolean F(ad.f fVar, int i10) {
        m9.t.e(fVar, "descriptor");
        int i11 = a.f9874a[this.f9867c.ordinal()];
        if (i11 != 1) {
            boolean z10 = false;
            if (i11 != 2) {
                if (i11 != 3) {
                    if (!this.f9865a.a()) {
                        this.f9865a.f(',');
                    }
                    this.f9865a.c();
                    E(b0.h(fVar, d(), i10));
                    this.f9865a.f(':');
                    this.f9865a.p();
                } else {
                    if (i10 == 0) {
                        this.f9871g = true;
                    }
                    if (i10 == 1) {
                        this.f9865a.f(',');
                        this.f9865a.p();
                        this.f9871g = false;
                    }
                }
            } else if (this.f9865a.a()) {
                this.f9871g = true;
                this.f9865a.c();
            } else {
                if (i10 % 2 == 0) {
                    this.f9865a.f(',');
                    this.f9865a.c();
                    z10 = true;
                } else {
                    this.f9865a.f(':');
                    this.f9865a.p();
                }
                this.f9871g = z10;
            }
        } else {
            if (!this.f9865a.a()) {
                this.f9865a.f(',');
            }
            this.f9865a.c();
        }
        return true;
    }

    @Override // bd.b, bd.f
    public void a(ad.f fVar) {
        m9.t.e(fVar, "descriptor");
        if (this.f9867c.f9890q != 0) {
            this.f9865a.q();
            this.f9865a.d();
            this.f9865a.f(this.f9867c.f9890q);
        }
    }

    @Override // bd.j
    public fd.b b() {
        return this.f9869e;
    }

    @Override // bd.b, bd.j
    public bd.f c(ad.f fVar) {
        dd.r rVar;
        m9.t.e(fVar, "descriptor");
        t0 t0VarB = u0.b(d(), fVar);
        char c10 = t0VarB.f9889p;
        if (c10 != 0) {
            this.f9865a.f(c10);
            this.f9865a.b();
        }
        String str = this.f9872h;
        if (str != null) {
            String strN = this.f9873i;
            if (strN == null) {
                strN = fVar.n();
            }
            H(str, strN);
            this.f9872h = null;
            this.f9873i = null;
        }
        if (this.f9867c == t0VarB) {
            return this;
        }
        dd.r[] rVarArr = this.f9868d;
        return (rVarArr == null || (rVar = rVarArr[t0VarB.ordinal()]) == null) ? new m0(this.f9865a, d(), t0VarB, this.f9868d) : rVar;
    }

    @Override // dd.r
    public dd.b d() {
        return this.f9866b;
    }

    @Override // bd.j
    public void e() {
        this.f9865a.k("null");
    }

    @Override // bd.b, bd.j
    public void h(double d10) {
        if (this.f9871g) {
            E(String.valueOf(d10));
        } else {
            this.f9865a.g(d10);
        }
        if (!this.f9870f.b() && Math.abs(d10) > Double.MAX_VALUE) {
            throw z.b(Double.valueOf(d10), this.f9865a.f9830a.toString());
        }
    }

    @Override // bd.b, bd.j
    public void i(short s10) {
        if (this.f9871g) {
            E(String.valueOf((int) s10));
        } else {
            this.f9865a.l(s10);
        }
    }

    @Override // bd.b, bd.j
    public void k(byte b10) {
        if (this.f9871g) {
            E(String.valueOf((int) b10));
        } else {
            this.f9865a.e(b10);
        }
    }

    @Override // bd.b, bd.j
    public void l(boolean z10) {
        if (this.f9871g) {
            E(String.valueOf(z10));
        } else {
            this.f9865a.m(z10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0061  */
    @Override // bd.b, bd.j
    public void m(yc.j jVar, Object obj) {
        String strC = null;
        m9.t.e(jVar, "serializer");
        if (d().c().p()) {
            jVar.d(this, obj);
            return;
        }
        boolean z10 = jVar instanceof cd.b;
        if (!z10) {
            int i10 = k0.a.f9854a[d().c().f().ordinal()];
            if (i10 != 1 && i10 != 2) {
                if (i10 != 3) {
                    throw new y8.t();
                }
                ad.l lVarK = jVar.a().k();
                strC = (m9.t.a(lVarK, ad.m.a.f1025a) || m9.t.a(lVarK, ad.m.d.f1028a)) ? k0.c(jVar.a(), d()) : null;
            }
        } else if (d().c().f() != dd.a.NONE) {
        }
        if (z10) {
            cd.b bVar = (cd.b) jVar;
            if (obj == null) {
                throw new IllegalArgumentException(("Value for serializer " + bVar.a() + " should always be non-null. Please report issue to the kotlinx.serialization tracker.").toString());
            }
            yc.j jVarB = yc.d.b(bVar, this, obj);
            if (strC != null) {
                k0.d(jVar, jVarB, strC);
                k0.b(jVarB.a().k());
            }
            m9.t.c(jVarB, "null cannot be cast to non-null type kotlinx.serialization.SerializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.encodePolymorphically>");
            jVar = jVarB;
        }
        if (strC != null) {
            String strN = jVar.a().n();
            this.f9872h = strC;
            this.f9873i = strN;
        }
        jVar.d(this, obj);
    }

    @Override // bd.b, bd.j
    public void o(float f10) {
        if (this.f9871g) {
            E(String.valueOf(f10));
        } else {
            this.f9865a.h(f10);
        }
        if (!this.f9870f.b() && Math.abs(f10) > Float.MAX_VALUE) {
            throw z.b(Float.valueOf(f10), this.f9865a.f9830a.toString());
        }
    }

    @Override // bd.b, bd.j
    public void r(char c10) {
        E(String.valueOf(c10));
    }

    @Override // bd.b, bd.f
    public boolean t(ad.f fVar, int i10) {
        m9.t.e(fVar, "descriptor");
        return this.f9870f.i();
    }

    @Override // bd.b, bd.j
    public bd.j x(ad.f fVar) {
        m9.t.e(fVar, "descriptor");
        if (n0.b(fVar)) {
            h oVar = this.f9865a;
            if (!(oVar instanceof o)) {
                oVar = new o(oVar.f9830a, this.f9871g);
            }
            return new m0(oVar, d(), this.f9867c, (dd.r[]) null);
        }
        if (n0.a(fVar)) {
            h iVar = this.f9865a;
            if (!(iVar instanceof i)) {
                iVar = new i(iVar.f9830a, this.f9871g);
            }
            return new m0(iVar, d(), this.f9867c, (dd.r[]) null);
        }
        if (this.f9872h == null) {
            return super.x(fVar);
        }
        this.f9873i = fVar.n();
        return this;
    }

    @Override // bd.b, bd.f
    public void y(ad.f fVar, int i10, yc.j jVar, Object obj) {
        m9.t.e(fVar, "descriptor");
        m9.t.e(jVar, "serializer");
        if (obj != null || this.f9870f.j()) {
            super.y(fVar, i10, jVar, obj);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m0(t tVar, dd.b bVar, t0 t0Var, dd.r[] rVarArr) {
        this(q.a(tVar, bVar), bVar, t0Var, rVarArr);
        m9.t.e(tVar, "output");
        m9.t.e(bVar, "json");
        m9.t.e(t0Var, "mode");
        m9.t.e(rVarArr, "modeReuseCache");
    }
}
