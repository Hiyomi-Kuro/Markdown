package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class w3 implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f22953d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f22954e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p.e0 f22955a = new p.e0(0, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p.l0 f22956b = new p.l0(0, 1, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f22957c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    public w3(Object obj) {
        this.f22957c = obj;
    }

    @Override // x0.e
    public Object a() {
        return this.f22957c;
    }

    @Override // x0.e
    public void b(int i10, int i11) {
        this.f22955a.i(2);
        this.f22955a.i(i10);
        this.f22955a.i(i11);
    }

    @Override // x0.e
    public void c(int i10, Object obj) {
        this.f22955a.i(5);
        this.f22955a.i(i10);
        this.f22956b.n(obj);
    }

    @Override // x0.e
    public void clear() {
        this.f22955a.i(4);
    }

    @Override // x0.e
    public void d(Object obj) {
        this.f22955a.i(1);
        this.f22956b.n(obj);
    }

    @Override // x0.e
    public void e() {
        this.f22955a.i(8);
    }

    @Override // x0.e
    public /* synthetic */ void f() {
        d.b(this);
    }

    @Override // x0.e
    public void g(l9.p pVar, Object obj) {
        this.f22955a.i(7);
        this.f22956b.n(pVar);
        this.f22956b.n(obj);
    }

    @Override // x0.e
    public void h(int i10, int i11, int i12) {
        this.f22955a.i(3);
        this.f22955a.i(i10);
        this.f22955a.i(i11);
        this.f22955a.i(i12);
    }

    @Override // x0.e
    public void i() {
        this.f22955a.i(0);
    }

    @Override // x0.e
    public void j(int i10, Object obj) {
        this.f22955a.i(6);
        this.f22955a.i(i10);
        this.f22956b.n(obj);
    }

    @Override // x0.e
    public /* synthetic */ void k() {
        d.c(this);
    }

    public final void l(e eVar, f1.p pVar) {
        Exception exc;
        int i10;
        p.e0 e0Var = this.f22955a;
        int i11 = e0Var.f15315b;
        p.l0 l0Var = this.f22956b;
        p.l0 l0Var2 = new p.l0(0, 1, null);
        eVar.f();
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            int i14 = i12 + 1;
            try {
                try {
                    switch (e0Var.d(i12)) {
                        case 0:
                            eVar.i();
                            i12 = i14;
                            break;
                        case 1:
                            int i15 = i13 + 1;
                            eVar.d(l0Var.d(i13));
                            i13 = i15;
                            i12 = i14;
                            break;
                        case 2:
                            int i16 = i12 + 2;
                            i12 += 3;
                            eVar.b(e0Var.d(i14), e0Var.d(i16));
                            break;
                        case 3:
                            int i17 = i12 + 2;
                            try {
                                int i18 = i12 + 3;
                                try {
                                    i12 += 4;
                                    eVar.h(e0Var.d(i14), e0Var.d(i17), e0Var.d(i18));
                                } catch (Exception e10) {
                                    exc = e10;
                                    i12 = i18;
                                    throw new k(l0Var, l0Var2, e0Var, i12, exc);
                                }
                            } catch (Exception e11) {
                                exc = e11;
                                i12 = i17;
                            }
                            break;
                        case 4:
                            eVar.clear();
                            i12 = i14;
                            break;
                        case 5:
                            i12 += 2;
                            i10 = i13 + 1;
                            eVar.c(e0Var.d(i14), l0Var.d(i13));
                            i13 = i10;
                            break;
                        case 6:
                            i12 += 2;
                            try {
                                i10 = i13 + 1;
                                eVar.j(e0Var.d(i14), l0Var.d(i13));
                                i13 = i10;
                            } catch (Exception e12) {
                                exc = e12;
                                throw new k(l0Var, l0Var2, e0Var, i12, exc);
                            }
                            break;
                        case 7:
                            int i19 = i13 + 1;
                            Object objD = l0Var.d(i13);
                            m9.t.c(objD, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
                            i13 += 2;
                            eVar.g((l9.p) m9.v0.d(objD, 2), l0Var.d(i19));
                            i12 = i14;
                            break;
                        case 8:
                            Object objA = eVar.a();
                            if (objA instanceof j) {
                                pVar.k((j) objA);
                            }
                            l0Var2.n(objA);
                            eVar.e();
                            i12 = i14;
                            break;
                        default:
                            i12 = i14;
                            break;
                    }
                } catch (Exception e13) {
                    exc = e13;
                    i12 = i14;
                }
            } catch (Throwable th) {
                eVar.k();
                throw th;
            }
        }
        if (!(i13 == l0Var.e())) {
            y.t("Applier operation size mismatch");
        }
        l0Var.u();
        e0Var.k();
        eVar.k();
    }
}
