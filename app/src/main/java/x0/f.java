package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements u1 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final l9.a f22588p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Throwable f22590r;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f22589q = new Object();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final f1.a f22591s = a.b();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private p.l0 f22592t = new p.l0(0, 1, null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private p.l0 f22593u = new p.l0(0, 1, null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0389a f22594a = new C0389a(null);

        /* JADX INFO: renamed from: x0.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0389a {
            public /* synthetic */ C0389a(m9.k kVar) {
                this();
            }

            private C0389a() {
            }
        }

        public static f1.a b() {
            return c(new f1.a(0));
        }

        private static f1.a c(f1.a aVar) {
            return aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int d(f1.a aVar, int i10, int i11) {
            return ((i10 & 15) << 27) | (134217727 & i11);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private l9.l f22595a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private oc.m f22596b;

        public b(l9.l lVar, oc.m mVar) {
            this.f22595a = lVar;
            this.f22596b = mVar;
        }

        public final void a() {
            this.f22595a = null;
            this.f22596b = null;
        }

        public final void b(long j10) {
            oc.m mVar;
            Object objB;
            l9.l lVar = this.f22595a;
            if (lVar == null || (mVar = this.f22596b) == null) {
                return;
            }
            try {
                y8.x.a aVar = y8.x.f23732q;
                objB = y8.x.b(lVar.m(Long.valueOf(j10)));
            } catch (Throwable th) {
                y8.x.a aVar2 = y8.x.f23732q;
                objB = y8.x.b(y8.y.a(th));
            }
            mVar.o(objB);
        }

        public final void c(Throwable th) {
            oc.m mVar = this.f22596b;
            if (mVar != null) {
                y8.x.a aVar = y8.x.f23732q;
                mVar.o(y8.x.b(y8.y.a(th)));
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c implements l9.l {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ b f22597p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ f f22598q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ m9.m0 f22599r;

        c(b bVar, f fVar, m9.m0 m0Var) {
            this.f22597p = bVar;
            this.f22598q = fVar;
            this.f22599r = m0Var;
        }

        public final void a(Throwable th) {
            int i10;
            this.f22597p.a();
            f1.a aVar = this.f22598q.f22591s;
            int i11 = this.f22599r.f14420p;
            do {
                i10 = aVar.get();
            } while (!aVar.compareAndSet(i10, ((i10 >>> 27) & 15) == i11 ? i10 - 1 : i10));
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((Throwable) obj);
            return y8.n0.f23721a;
        }
    }

    public f(l9.a aVar) {
        this.f22588p = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(Throwable th) {
        int i10;
        synchronized (this.f22589q) {
            try {
                if (this.f22590r != null) {
                    return;
                }
                this.f22590r = th;
                p.l0 l0Var = this.f22592t;
                Object[] objArr = l0Var.f15388a;
                int i11 = l0Var.f15389b;
                for (int i12 = 0; i12 < i11; i12++) {
                    ((b) objArr[i12]).c(th);
                }
                this.f22592t.u();
                f1.a aVar = this.f22591s;
                do {
                    i10 = aVar.get();
                } while (!aVar.compareAndSet(i10, a.d(aVar, ((i10 >>> 27) & 15) + 1, 0)));
                y8.n0 n0Var = y8.n0.f23721a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // c9.i
    public c9.i R(c9.i.c cVar) {
        return u1.a.c(this, cVar);
    }

    @Override // c9.i
    public Object U(Object obj, l9.p pVar) {
        return u1.a.a(this, obj, pVar);
    }

    @Override // c9.i.b, c9.i
    public c9.i.b c(c9.i.c cVar) {
        return u1.a.b(this, cVar);
    }

    @Override // c9.i.b
    public /* synthetic */ c9.i.c getKey() {
        return t1.a(this);
    }

    public final boolean n() {
        return (this.f22591s.get() & 134217727) > 0;
    }

    public final void o(long j10) {
        int i10;
        int i11;
        synchronized (this.f22589q) {
            try {
                p.l0 l0Var = this.f22592t;
                this.f22592t = this.f22593u;
                this.f22593u = l0Var;
                f1.a aVar = this.f22591s;
                do {
                    i10 = aVar.get();
                } while (!aVar.compareAndSet(i10, a.d(aVar, ((i10 >>> 27) & 15) + 1, 0)));
                int iE = l0Var.e();
                for (i11 = 0; i11 < iE; i11++) {
                    ((b) l0Var.d(i11)).b(j10);
                }
                l0Var.u();
                y8.n0 n0Var = y8.n0.f23721a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // x0.u1
    public Object p(l9.l lVar, c9.e eVar) {
        int i10;
        int i11;
        boolean z10 = true;
        oc.n nVar = new oc.n(d9.b.c(eVar), 1);
        nVar.C();
        b bVar = new b(lVar, nVar);
        m9.m0 m0Var = new m9.m0();
        m0Var.f14420p = -1;
        synchronized (this.f22589q) {
            Throwable th = this.f22590r;
            if (th != null) {
                y8.x.a aVar = y8.x.f23732q;
                nVar.o(y8.x.b(y8.y.a(th)));
            } else {
                f1.a aVar2 = this.f22591s;
                do {
                    i10 = aVar2.get();
                    i11 = i10 + 1;
                } while (!aVar2.compareAndSet(i10, i11));
                if ((134217727 & i11) != 1) {
                    z10 = false;
                }
                m0Var.f14420p = (i11 >>> 27) & 15;
                this.f22592t.n(bVar);
                nVar.h(new c(bVar, this, m0Var));
                if (z10 && this.f22588p != null) {
                    try {
                        this.f22588p.b();
                    } catch (Throwable th2) {
                        m(th2);
                    }
                }
            }
        }
        Object objV = nVar.v();
        if (objV == d9.b.f()) {
            e9.h.c(eVar);
        }
        return objV;
    }

    @Override // c9.i
    public c9.i y(c9.i iVar) {
        return u1.a.d(this, iVar);
    }
}
