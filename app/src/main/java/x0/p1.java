package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class p1 implements a4, oc.g0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final c9.i f22777p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final l9.p f22778q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final oc.j0 f22779r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private oc.q1 f22780s;

    public p1(c9.i iVar, l9.p pVar) {
        this.f22777p = iVar;
        this.f22778q = pVar;
        this.f22779r = oc.k0.a(iVar.y(iVar.c(j1.h.f12311q) != null ? this : c9.j.f7120p));
    }

    @Override // oc.g0
    public void P(c9.i iVar, Throwable th) {
        j1.h hVar = (j1.h) iVar.c(j1.h.f12311q);
        if (hVar != null) {
            hVar.e(th, this);
        }
        oc.g0 g0Var = (oc.g0) this.f22777p.c(oc.g0.f14978j);
        if (g0Var == null) {
            throw p1.<RuntimeException>__r971Rethrow(th);
        }
        g0Var.P(iVar, th);
    }

    @Override // c9.i
    public c9.i R(c9.i.c cVar) {
        return oc.g0.a.c(this, cVar);
    }

    @Override // c9.i
    public Object U(Object obj, l9.p pVar) {
        return oc.g0.a.a(this, obj, pVar);
    }

    @Override // c9.i.b, c9.i
    public c9.i.b c(c9.i.c cVar) {
        return oc.g0.a.b(this, cVar);
    }

    @Override // x0.a4
    public void e() {
        oc.q1 q1Var = this.f22780s;
        if (q1Var != null) {
            q1Var.d(new r1());
        }
        this.f22780s = null;
    }

    @Override // x0.a4
    public void g() {
        oc.q1 q1Var = this.f22780s;
        if (q1Var != null) {
            q1Var.d(new r1());
        }
        this.f22780s = null;
    }

    @Override // c9.i.b
    public c9.i.c getKey() {
        return oc.g0.f14978j;
    }

    @Override // x0.a4
    public void h() {
        oc.q1 q1Var = this.f22780s;
        if (q1Var != null) {
            oc.v1.f(q1Var, "Old job was still running!", null, 2, null);
        }
        this.f22780s = oc.k.d(this.f22779r, null, null, this.f22778q, 3, null);
    }

    @Override // c9.i
    public c9.i y(c9.i iVar) {
        return oc.g0.a.d(this, iVar);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> T __r971Rethrow(Throwable failure) throws T {
        throw (T) failure;
    }
}
