package d2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j2.n0 f9107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f9108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e0 f9109c = new e0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j2.y f9110d = new j2.y();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f9111e;

    public h0(j2.n0 n0Var) {
        this.f9107a = n0Var;
        this.f9108b = new f(n0Var.t());
    }

    public final void a() {
        this.f9108b.c();
    }

    public final int b(f0 f0Var, n0 n0Var, boolean z10) {
        boolean z11;
        boolean z12;
        if (this.f9111e) {
            return i0.a(false, false, false);
        }
        boolean z13 = true;
        try {
            this.f9111e = true;
            h hVarB = this.f9109c.b(f0Var, n0Var);
            int iO = hVarB.b().o();
            z11 = true;
            for (int i10 = 0; i10 < iO; i10++) {
                d0 d0Var = (d0) hVarB.b().p(i10);
                if (d0Var.i() || d0Var.l()) {
                    z11 = false;
                    break;
                }
            }
            int iO2 = hVarB.b().o();
            for (int i11 = 0; i11 < iO2; i11++) {
                d0 d0Var2 = (d0) hVarB.b().p(i11);
                if (z11 || s.b(d0Var2)) {
                    j2.n0.J0(this.f9107a, d0Var2.h(), this.f9110d, d0Var2.n(), false, 8, null);
                    if (!this.f9110d.isEmpty()) {
                        this.f9108b.b(d0Var2.f(), this.f9110d, s.b(d0Var2));
                        this.f9110d.clear();
                    }
                }
            }
            boolean zD = this.f9108b.d(hVarB, z10);
            if (hVarB.d()) {
                z12 = false;
            } else {
                int iO3 = hVarB.b().o();
                int i12 = 0;
                while (true) {
                    if (i12 >= iO3) {
                        z12 = false;
                        break;
                    }
                    d0 d0Var3 = (d0) hVarB.b().p(i12);
                    if (s.j(d0Var3) && d0Var3.p()) {
                        z12 = true;
                        break;
                    }
                    i12++;
                }
            }
            int iO4 = hVarB.b().o();
            int i13 = 0;
            while (true) {
                if (i13 >= iO4) {
                    z13 = false;
                    break;
                }
                if (((d0) hVarB.b().p(i13)).p()) {
                    break;
                }
                i13++;
            }
            return i0.a(zD, z12, z13);
        } finally {
            this.f9111e = false;
        }
    }

    public final void c() {
        if (this.f9111e) {
            return;
        }
        this.f9109c.a();
        this.f9108b.e();
    }
}
