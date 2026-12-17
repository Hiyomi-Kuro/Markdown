package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c4 implements oc.j0, a4 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f22538t = new a(null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f22539u = 8;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final c9.i f22540v = new g();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final c9.i f22541p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final c9.i f22542q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object f22543r = this;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile c9.i f22544s;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends c9.a implements oc.g0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ j1.h f22545q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ c4 f22546r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(oc.g0.b bVar, j1.h hVar, c4 c4Var) {
            super(bVar);
            this.f22545q = hVar;
            this.f22546r = c4Var;
        }

        @Override // oc.g0
        public void P(c9.i iVar, Throwable th) {
            this.f22545q.e(th, this.f22546r);
            c9.i iVar2 = this.f22546r.f22542q;
            oc.g0.b bVar = oc.g0.f14978j;
            oc.g0 g0Var = (oc.g0) iVar2.c(bVar);
            if (g0Var != null) {
                g0Var.P(iVar, th);
                return;
            }
            oc.g0 g0Var2 = (oc.g0) this.f22546r.f22541p.c(bVar);
            if (g0Var2 == null) {
                throw c4.<RuntimeException>__r971Rethrow(th);
            }
            g0Var2.P(iVar, th);
        }
    }


    @SuppressWarnings("unchecked")
    private static <T extends Throwable> T __r971Rethrow(Throwable failure) throws T {
        throw (T) failure;
    }

    public c4(c9.i iVar, c9.i iVar2) {
        this.f22541p = iVar;
        this.f22542q = iVar2;
    }

    public final void c() {
        synchronized (this.f22543r) {
            try {
                c9.i iVar = this.f22544s;
                if (iVar == null) {
                    this.f22544s = f22540v;
                } else {
                    oc.u1.c(iVar, new d1());
                }
                y8.n0 n0Var = y8.n0.f23721a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // x0.a4
    public void e() {
        c();
    }

    @Override // x0.a4
    public void g() {
        c();
    }

    @Override // oc.j0
    public c9.i getCoroutineContext() {
        c9.i iVarY;
        c9.i iVar = this.f22544s;
        if (iVar == null || iVar == f22540v) {
            j1.h hVar = (j1.h) this.f22541p.c(j1.h.f12311q);
            c9.i bVar = hVar != null ? new b(oc.g0.f14978j, hVar, this) : c9.j.f7120p;
            synchronized (this.f22543r) {
                try {
                    iVarY = this.f22544s;
                    if (iVarY == null) {
                        c9.i iVar2 = this.f22541p;
                        iVarY = iVar2.y(oc.u1.a((oc.q1) iVar2.c(oc.q1.f15017k))).y(this.f22542q).y(bVar);
                    } else if (iVarY == f22540v) {
                        c9.i iVar3 = this.f22541p;
                        oc.y yVarA = oc.u1.a((oc.q1) iVar3.c(oc.q1.f15017k));
                        yVarA.d(new d1());
                        iVarY = iVar3.y(yVarA).y(this.f22542q).y(bVar);
                    }
                    this.f22544s = iVarY;
                    y8.n0 n0Var = y8.n0.f23721a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            iVar = iVarY;
        }
        m9.t.b(iVar);
        return iVar;
    }

    @Override // x0.a4
    public void h() {
    }
}
