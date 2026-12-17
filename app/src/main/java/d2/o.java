package d2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z0.c f9134a = new z0.c(new n[16], 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p.l0 f9135b = new p.l0(10);

    public boolean a(p.x xVar, h2.q qVar, h hVar, boolean z10) {
        z0.c cVar = this.f9134a;
        Object[] objArr = cVar.f24249p;
        int iN = cVar.n();
        boolean z11 = false;
        for (int i10 = 0; i10 < iN; i10++) {
            z11 = ((n) objArr[i10]).a(xVar, qVar, hVar, z10) || z11;
        }
        return z11;
    }

    public void b(h hVar) {
        int iN = this.f9134a.n();
        while (true) {
            iN--;
            if (-1 >= iN) {
                return;
            }
            if (((n) this.f9134a.f24249p[iN]).l().f()) {
                this.f9134a.t(iN);
            }
        }
    }

    public final void c() {
        this.f9134a.k();
    }

    public void d() {
        z0.c cVar = this.f9134a;
        Object[] objArr = cVar.f24249p;
        int iN = cVar.n();
        for (int i10 = 0; i10 < iN; i10++) {
            ((n) objArr[i10]).d();
        }
    }

    public boolean e(h hVar) {
        z0.c cVar = this.f9134a;
        Object[] objArr = cVar.f24249p;
        int iN = cVar.n();
        boolean z10 = false;
        for (int i10 = 0; i10 < iN; i10++) {
            z10 = ((n) objArr[i10]).e(hVar) || z10;
        }
        b(hVar);
        return z10;
    }

    public boolean f(p.x xVar, h2.q qVar, h hVar, boolean z10) {
        z0.c cVar = this.f9134a;
        Object[] objArr = cVar.f24249p;
        int iN = cVar.n();
        boolean z11 = false;
        for (int i10 = 0; i10 < iN; i10++) {
            z11 = ((n) objArr[i10]).f(xVar, qVar, hVar, z10) || z11;
        }
        return z11;
    }

    public final z0.c g() {
        return this.f9134a;
    }

    public void h(long j10, p.l0 l0Var) {
        z0.c cVar = this.f9134a;
        Object[] objArr = cVar.f24249p;
        int iN = cVar.n();
        for (int i10 = 0; i10 < iN; i10++) {
            ((n) objArr[i10]).h(j10, l0Var);
        }
    }

    public void i(k1.n.c cVar) {
        this.f9135b.u();
        this.f9135b.n(this);
        while (this.f9135b.h()) {
            p.l0 l0Var = this.f9135b;
            o oVar = (o) l0Var.B(l0Var.e() - 1);
            int i10 = 0;
            while (i10 < oVar.f9134a.n()) {
                n nVar = (n) oVar.f9134a.f24249p[i10];
                if (m9.t.a(nVar.k(), cVar)) {
                    oVar.f9134a.r(nVar);
                    nVar.d();
                } else {
                    this.f9135b.n(nVar);
                    i10++;
                }
            }
        }
    }
}
