package n0;

import s.e1;
import java.util.concurrent.atomic.AtomicReference;
import x0.b3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f14600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AtomicReference f14601b = new AtomicReference(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x0.b2 f14602c = b3.a(0.0f);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.m implements l9.p {
        final f0 owner;


        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f14603t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f14604u;

        /* JADX INFO: renamed from: n0.f0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0278a extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f14606t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ oc.q1 f14607u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ f0 f14608v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0278a(oc.q1 q1Var, f0 f0Var, c9.e eVar) {
                super(2, eVar);
                this.f14607u = q1Var;
                this.f14608v = f0Var;
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object u(oc.j0 j0Var, c9.e eVar) {
                return ((C0278a) a(j0Var, eVar)).z(y8.n0.f23721a);
            }

            @Override
            public Object u(Object codexArg1, Object codexArg2) {
                return u((oc.j0) codexArg1, (c9.e) codexArg2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                return new C0278a(this.f14607u, this.f14608v, eVar);
            }

            /* JADX WARN: Code duplicated, block: B:32:0x0067  */
            /* JADX WARN: Code duplicated, block: B:33:0x0068 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:8:0x0019, B:36:0x0076, B:30:0x005f, B:33:0x0068, B:14:0x0027, B:15:0x002b, B:28:0x0059, B:29:0x005e, B:23:0x0043, B:25:0x0050), top: B:40:0x000f }] */
            /* JADX WARN: Code restructure failed: missing block: B:34:0x0073, code lost:
            
                if (oc.t0.b(500, r10) == r0) goto L35;
             */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0073 -> B:36:0x0076). Please report as a decompilation issue!!! */
            @Override // e9.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object z(Object obj) {
                Object objF = d9.b.f();
                int i10 = this.f14606t;
                try {
                    if (i10 == 0) {
                        y8.y.b(obj);
                        oc.q1 q1Var = this.f14607u;
                        if (q1Var != null) {
                            this.f14606t = 1;
                            if (oc.u1.g(q1Var, this) != objF) {
                            }
                        }
                        return objF;
                    }
                    if (i10 != 1) {
                        if (i10 == 2) {
                            y8.y.b(obj);
                            throw new y8.k();
                        }
                        if (i10 == 3) {
                            y8.y.b(obj);
                            this.f14608v.e(0.0f);
                            this.f14606t = 4;
                        } else {
                            if (i10 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            y8.y.b(obj);
                        }
                        this.f14608v.e(1.0f);
                        this.f14606t = 3;
                        if (oc.t0.b(500L, this) == objF) {
                            this.f14608v.e(0.0f);
                            this.f14606t = 4;
                        }
                        return objF;
                    }
                    y8.y.b(obj);
                    this.f14608v.e(1.0f);
                    if (!this.f14608v.c()) {
                        this.f14606t = 2;
                        if (oc.t0.a(this) == objF) {
                        }
                        throw new y8.k();
                    }
                    this.f14606t = 3;
                    if (oc.t0.b(500L, this) == objF) {
                        this.f14608v.e(0.0f);
                        this.f14606t = 4;
                    }
                    return objF;
                } catch (Throwable th) {
                    this.f14608v.e(0.0f);
                    throw th;
                }
            }
        }

        a(f0 owner, c9.e eVar) {
            super(2, eVar);
            this.owner = owner;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(oc.j0 j0Var, c9.e eVar) {
            return ((a) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((oc.j0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            a aVar = new a(this.owner, eVar);
            aVar.f14604u = obj;
            return aVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            d9.b.f();
            if (this.f14603t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y8.y.b(obj);
            return e9.b.a(e1.a(this.owner.f14601b, null, oc.k.d((oc.j0) this.f14604u, null, null, new C0278a((oc.q1) this.owner.f14601b.getAndSet(null), this.owner, null), 3, null)));
        }
    }

    public f0(boolean z10) {
        this.f14600a = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(float f10) {
        this.f14602c.g(f10);
    }

    public final boolean c() {
        return this.f14600a;
    }

    public final float d() {
        return this.f14602c.b();
    }

    public final Object f(c9.e eVar) {
        Object objF = oc.k0.f(new a(this, null), eVar);
        return objF == d9.b.f() ? objF : y8.n0.f23721a;
    }
}
