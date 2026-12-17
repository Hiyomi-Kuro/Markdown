package h1;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final d f11365s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f11366t;

    public e(long j10, q qVar, l9.l lVar, l9.l lVar2, d dVar) {
        super(j10, qVar, lVar, lVar2);
        this.f11365s = dVar;
        dVar.m(this);
    }

    private final void U() {
        if (this.f11366t) {
            return;
        }
        this.f11366t = true;
        this.f11365s.n(this);
    }

    @Override // h1.d
    public n C() {
        e eVar;
        if (this.f11365s.D() || this.f11365s.e()) {
            return new n.a(this);
        }
        p.p0 p0VarE = E();
        long jI = i();
        Map mapY = p0VarE != null ? w.Y(this.f11365s.i(), this, this.f11365s.f()) : null;
        synchronized (w.O()) {
            try {
                w.o0(this);
                try {
                    if (p0VarE == null || p0VarE.c() == 0) {
                        eVar = this;
                        b();
                        y8.n0 n0Var = y8.n0.f23721a;
                    } else {
                        eVar = this;
                        n nVarJ = eVar.J(this.f11365s.i(), p0VarE, mapY, this.f11365s.f());
                        if (!m9.t.a(nVarJ, n.b.f11420a)) {
                            return nVarJ;
                        }
                        p.p0 p0VarE2 = eVar.f11365s.E();
                        if (p0VarE2 != null) {
                            p0VarE2.j(p0VarE);
                        } else {
                            eVar.f11365s.Q(p0VarE);
                            Q(null);
                        }
                    }
                    if (m9.t.h(eVar.f11365s.i(), jI) < 0) {
                        eVar.f11365s.B();
                    }
                    d dVar = eVar.f11365s;
                    dVar.u(dVar.f().s(jI).r(F()));
                    eVar.f11365s.K(jI);
                    eVar.f11365s.M(y());
                    eVar.f11365s.L(F());
                    eVar.f11365s.N(G());
                    y8.n0 n0Var2 = y8.n0.f23721a;
                    P(true);
                    U();
                    i1.b.c(this, p0VarE);
                    return n.b.f11420a;
                } catch (Throwable th) {
                    throw e.<RuntimeException>__r971Rethrow(th);
                }
            } catch (Throwable th2) {
                throw e.<RuntimeException>__r971Rethrow(th2);
            }
        }
    }

    @Override // h1.d, h1.l
    public void d() {
        if (e()) {
            return;
        }
        super.d();
        U();
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> T __r971Rethrow(Throwable failure) throws T {
        throw (T) failure;
    }
}
