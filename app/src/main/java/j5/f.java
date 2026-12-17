package j5;

import m9.v;
import oc.j0;
import oc.r2;
import x0.t1;
import x0.u1;
import y8.n0;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements u1 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final j0 f12715p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f12716q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f12717r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final long f12718s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final l9.a f12719t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final x0.f f12720u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Object f12721v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f12722w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f12723x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private oc.m f12724y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final b f12714z = new b(null);
    public static final int A = 8;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f12725q = new a();

        a() {
            super(0);
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Long b() {
            return Long.valueOf(System.nanoTime());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {
        public /* synthetic */ b(m9.k kVar) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends v implements l9.a {
        final f q;

        c(f fVar) {
            super(0);
            this.q = fVar;
        }

        public final void a() {
            this.q.o();
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f12727t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ m9.n0 f12728u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ m9.n0 f12729v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ f f12730w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ long f12731x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(m9.n0 n0Var, m9.n0 n0Var2, f fVar, long j10, c9.e eVar) {
            super(2, eVar);
            this.f12728u = n0Var;
            this.f12729v = n0Var2;
            this.f12730w = fVar;
            this.f12731x = j10;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(j0 j0Var, c9.e eVar) {
            return ((d) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return D((j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new d(this.f12728u, this.f12729v, this.f12730w, this.f12731x, eVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
        
            if (oc.x2.a(r8) == r0) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0049, code lost:
        
            if (oc.t0.b((r6 - r4) / 1000000, r8) == r0) goto L18;
         */
        @Override // e9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f12727t;
            if (i10 == 0) {
                y.b(obj);
                long j10 = this.f12728u.f14421p;
                long j11 = this.f12729v.f14421p;
                if (j10 >= j11) {
                    this.f12727t = 1;
                } else {
                    this.f12727t = 2;
                }
                return objF;
            }
            if (i10 == 1) {
                y.b(obj);
                this.f12730w.s(this.f12731x);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y.b(obj);
                f fVar = this.f12730w;
                fVar.s(((Number) fVar.f12719t.b()).longValue());
            }
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e extends e9.m implements l9.p {

        final f v;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f12732t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f12733u;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends v implements l9.l {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ f f12735q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(f fVar) {
                super(1);
                this.f12735q = fVar;
            }

            public final void a(Throwable th) {
                Object obj = this.f12735q.f12721v;
                f fVar = this.f12735q;
                synchronized (obj) {
                    fVar.f12722w = fVar.f12716q;
                    fVar.f12724y = null;
                    n0 n0Var = n0.f23721a;
                }
            }

            @Override // l9.l
            public /* bridge */ /* synthetic */ Object m(Object obj) {
                a((Throwable) obj);
                return n0.f23721a;
            }
        }

        e(f fVar, c9.e eVar) {
            super(2, eVar);
            this.v = fVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(j0 j0Var, c9.e eVar) {
            return ((e) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return D((j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new e(this.v, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f12733u;
            if (i10 == 0) {
                y.b(obj);
                this.v.w();
                f fVar = this.v;
                this.f12732t = fVar;
                this.f12733u = 1;
                oc.n nVar = new oc.n(d9.b.c(this), 1);
                nVar.C();
                synchronized (fVar.f12721v) {
                    fVar.f12722w = fVar.f12717r;
                    fVar.f12724y = nVar;
                    n0 n0Var = n0.f23721a;
                }
                nVar.h(new a(fVar));
                Object objV = nVar.v();
                if (objV == d9.b.f()) {
                    e9.h.c(this);
                }
                if (objV == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y.b(obj);
            }
            return n0.f23721a;
        }
    }

    public f(j0 j0Var, int i10, int i11, long j10, l9.a aVar) {
        this.f12715p = j0Var;
        this.f12716q = i10;
        this.f12717r = i11;
        this.f12718s = j10;
        this.f12719t = aVar;
        this.f12720u = new x0.f(new c(this));
        this.f12721v = new Object();
        this.f12722w = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        long jLongValue = ((Number) this.f12719t.b()).longValue();
        m9.n0 n0Var = new m9.n0();
        m9.n0 n0Var2 = new m9.n0();
        synchronized (this.f12721v) {
            n0Var.f14421p = jLongValue - this.f12723x;
            n0Var2.f14421p = 1000000000 / ((long) this.f12722w);
            n0 n0Var3 = n0.f23721a;
        }
        oc.k.d(this.f12715p, null, null, new d(n0Var, n0Var2, this, jLongValue, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(long j10) {
        this.f12720u.o(j10);
        synchronized (this.f12721v) {
            this.f12723x = j10;
            n0 n0Var = n0.f23721a;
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

    @Override // x0.u1
    public Object p(l9.l lVar, c9.e eVar) {
        return this.f12720u.p(lVar, eVar);
    }

    public final Object u(c9.e eVar) {
        return r2.c(this.f12718s, new e(this, null), eVar);
    }

    public final void w() {
        synchronized (this.f12721v) {
            oc.m mVar = this.f12724y;
            if (mVar != null) {
                oc.m.a.a(mVar, null, 1, null);
            }
        }
    }

    @Override // c9.i
    public c9.i y(c9.i iVar) {
        return u1.a.d(this, iVar);
    }

    public /* synthetic */ f(j0 j0Var, int i10, int i11, long j10, l9.a aVar, int i12, m9.k kVar) {
        this(j0Var, (i12 & 2) != 0 ? 5 : i10, (i12 & 4) != 0 ? 20 : i11, (i12 & 8) != 0 ? 5000L : j10, (i12 & 16) != 0 ? a.f12725q : aVar);
    }
}
