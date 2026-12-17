package w;

import x0.g2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class n implements g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l9.l f21252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u0 f21253b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u.c1 f21254c = new u.c1();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g2 f21255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g2 f21256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final g2 f21257f;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class a extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f21258t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ u.a1 f21260v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ l9.p f21261w;

        /* JADX INFO: renamed from: w.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0373a extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f21262t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private /* synthetic */ Object f21263u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ n f21264v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ l9.p f21265w;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0373a(n nVar, l9.p pVar, c9.e eVar) {
                super(2, eVar);
                this.f21264v = nVar;
                this.f21265w = pVar;
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object D(u0 u0Var, c9.e eVar) {
                return ((C0373a) a(u0Var, eVar)).z(y8.n0.f23721a);
            }

            @Override // l9.p
            public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                return D((u0) obj, (c9.e) obj2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                C0373a c0373a = new C0373a(this.f21264v, this.f21265w, eVar);
                c0373a.f21263u = obj;
                return c0373a;
            }

            @Override // e9.a
            public final Object z(Object obj) {
                Object objF = d9.b.f();
                int i10 = this.f21262t;
                try {
                    if (i10 == 0) {
                        y8.y.b(obj);
                        u0 u0Var = (u0) this.f21263u;
                        this.f21264v.f21255d.setValue(e9.b.a(true));
                        l9.p pVar = this.f21265w;
                        this.f21262t = 1;
                        if (pVar.u(u0Var, this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        y8.y.b(obj);
                    }
                    this.f21264v.f21255d.setValue(e9.b.a(false));
                    return y8.n0.f23721a;
                } catch (Throwable th) {
                    this.f21264v.f21255d.setValue(e9.b.a(false));
                    throw th;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(u.a1 a1Var, l9.p pVar, c9.e eVar) {
            super(2, eVar);
            this.f21260v = a1Var;
            this.f21261w = pVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((a) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((oc.j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return n.this.new a(this.f21260v, this.f21261w, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f21258t;
            if (i10 == 0) {
                y8.y.b(obj);
                u.c1 c1Var = n.this.f21254c;
                u0 u0Var = n.this.f21253b;
                u.a1 a1Var = this.f21260v;
                C0373a c0373a = new C0373a(n.this, this.f21261w, null);
                this.f21258t = 1;
                if (c1Var.f(u0Var, a1Var, c0373a, this) == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
            }
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public final class b implements u0 {
        b() {
        }

        @Override // w.u0
        public float a(float f10) {
            if (Float.isNaN(f10)) {
                return 0.0f;
            }
            float fFloatValue = ((Number) n.this.k().m(Float.valueOf(f10))).floatValue();
            n.this.f21256e.setValue(Boolean.valueOf(fFloatValue > 0.0f));
            n.this.f21257f.setValue(Boolean.valueOf(fFloatValue < 0.0f));
            return fFloatValue;
        }
    }

    public n(l9.l lVar) {
        this.f21252a = lVar;
        Boolean bool = Boolean.FALSE;
        this.f21255d = x0.a5.f(bool, x0.a5.n());
        this.f21256e = x0.a5.f(bool, x0.a5.n());
        this.f21257f = x0.a5.f(bool, x0.a5.n());
    }

    @Override // w.g1
    public boolean a() {
        return ((Boolean) this.f21255d.getValue()).booleanValue();
    }

    @Override // w.g1
    public Object b(u.a1 a1Var, l9.p pVar, c9.e eVar) {
        Object objF = oc.k0.f(new a(a1Var, pVar, null), eVar);
        return objF == d9.b.f() ? objF : y8.n0.f23721a;
    }

    @Override // w.g1
    public /* synthetic */ boolean c() {
        return f1.a(this);
    }

    @Override // w.g1
    public /* synthetic */ boolean d() {
        return f1.b(this);
    }

    @Override // w.g1
    public float e(float f10) {
        return ((Number) this.f21252a.m(Float.valueOf(f10))).floatValue();
    }

    public final l9.l k() {
        return this.f21252a;
    }
}
