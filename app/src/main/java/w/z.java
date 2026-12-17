package w;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import j2.a2;
import j2.__NativeAlias_z1_bf2635;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z extends j2.n implements a2 {
    private o0 F;
    private l9.l G;
    private boolean H;
    private x.l I;
    private qc.d K;
    private x.b L;
    private boolean M;
    private d2.s0 O;
    private final l9.l J = new l9.l() { // from class: w.t
        @Override // l9.l
        public final Object m(Object obj) {
            return Boolean.valueOf(z.l2(z.this, (d2.d0) obj));
        }
    };
    private long N = q1.e.f16606b.c();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements PointerInputEventHandler {

        final z a;

        a(z zVar) {
            this.a = zVar;
        }

        /* JADX INFO: renamed from: w.z$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0374a extends e9.m implements l9.p {
            final /* synthetic */ l9.a A;
            final /* synthetic */ l9.p B;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f21354t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private /* synthetic */ Object f21355u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ d2.k0 f21356v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ z f21357w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ l9.q f21358x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            final /* synthetic */ l9.l f21359y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            final /* synthetic */ l9.a f21360z;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0374a(d2.k0 k0Var, z zVar, l9.q qVar, l9.l lVar, l9.a aVar, l9.a aVar2, l9.p pVar, c9.e eVar) {
                super(2, eVar);
                this.f21356v = k0Var;
                this.f21357w = zVar;
                this.f21358x = qVar;
                this.f21359y = lVar;
                this.f21360z = aVar;
                this.A = aVar2;
                this.B = pVar;
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object u(oc.j0 j0Var, c9.e eVar) {
                return ((C0374a) a(j0Var, eVar)).z(y8.n0.f23721a);
            }

            @Override
            public Object u(Object codexArg1, Object codexArg2) {
                return u((oc.j0) codexArg1, (c9.e) codexArg2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                C0374a c0374a = new C0374a(this.f21356v, this.f21357w, this.f21358x, this.f21359y, this.f21360z, this.A, this.B, eVar);
                c0374a.f21355u = obj;
                return c0374a;
            }

            /* JADX WARN: Code duplicated, block: B:24:0x0055  */
            /* JADX WARN: Code duplicated, block: B:29:0x0067  */
            @Override // e9.a
            public final Object z(Object obj) {
                Object suspended = d9.b.f();
                oc.j0 context;
                if (this.f21354t == 0) {
                    y8.y.b(obj);
                    context = (oc.j0) this.f21355u;
                    try {
                        d2.k0 scope = this.f21356v;
                        o0 options = this.f21357w.F;
                        l9.q predicate = this.f21358x;
                        l9.l callback = this.f21359y;
                        l9.a first = this.f21360z;
                        l9.a second = this.A;
                        l9.p block = this.B;
                        this.f21355u = context;
                        this.f21354t = 1;
                        if (__NativeAlias_s_aff024.h(scope, options, predicate, callback, first, second, block, this) == suspended) {
                            return suspended;
                        }
                    } catch (CancellationException failure) {
                        qc.d channel = this.f21357w.K;
                        if (channel != null) qc.h.b(channel.n(o.a.f21269a));
                        if (!oc.k0.h(context)) throw failure;
                    }
                } else if (this.f21354t == 1) {
                    context = (oc.j0) this.f21355u;
                    try {
                        y8.y.b(obj);
                    } catch (CancellationException failure) {
                        qc.d channel = this.f21357w.K;
                        if (channel != null) qc.h.b(channel.n(o.a.f21269a));
                        if (!oc.k0.h(context)) throw failure;
                    }
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                return y8.n0.f23721a;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y8.n0 f(z zVar, e2.d dVar, d2.d0 d0Var, d2.d0 d0Var2, q1.e eVar) {
            zVar.N = q1.e.f16606b.c();
            if (((Boolean) zVar.y2().m(d0Var)).booleanValue()) {
                if (!zVar.M) {
                    if (zVar.K == null) {
                        zVar.K = qc.g.b(IntCompanionObject.MAX_VALUE, null, null, 6, null);
                    }
                    zVar.H2();
                }
                e2.e.c(dVar, d0Var);
                long jP = q1.e.p(d0Var2.h(), eVar.t());
                qc.d dVar2 = zVar.K;
                if (dVar2 != null) {
                    qc.h.b(dVar2.n(new o.c(jP, null)));
                }
            }
            return y8.n0.f23721a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y8.n0 g(e2.d dVar, d2.k0 k0Var, z zVar, d2.d0 d0Var) {
            e2.e.c(dVar, d0Var);
            float f10 = k0Var.getViewConfiguration().f();
            long jB = dVar.b(f3.b0.a(f10, f10));
            dVar.e();
            qc.d dVar2 = zVar.K;
            if (dVar2 != null) {
                qc.h.b(dVar2.n(new o.d(a0.b(jB), null)));
            }
            return y8.n0.f23721a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y8.n0 h(z zVar) {
            qc.d dVar = zVar.K;
            if (dVar != null) {
                qc.h.b(dVar.n(o.a.f21269a));
            }
            return y8.n0.f23721a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean i(z zVar) {
            return !zVar.G2();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y8.n0 j(z zVar, m9.n0 n0Var, e2.d dVar, d2.d0 d0Var, q1.e eVar) {
            if (u.c0.f19723i) {
                long jG = h2.r.g(j2.l.n(zVar));
                if (!q1.e.j(jG, n0Var.f14421p)) {
                    zVar.N = q1.e.q(zVar.N, q1.e.p(jG, n0Var.f14421p));
                }
                n0Var.f14421p = jG;
            }
            e2.e.d(dVar, d0Var, zVar.N);
            qc.d dVar2 = zVar.K;
            if (dVar2 != null) {
                qc.h.b(dVar2.n(new o.b(eVar.t(), null)));
            }
            return y8.n0.f23721a;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(final d2.k0 k0Var, c9.e eVar) {
            final e2.d dVar = new e2.d();
            final m9.n0 n0Var = new m9.n0();
            n0Var.f14421p = u.c0.f19723i ? h2.r.g(j2.l.n(this.a)) : q1.e.f16606b.c();
            final z zVar = this.a;
            l9.q qVar = new l9.q() { // from class: w.u
                @Override // l9.q
                public final Object l(Object obj, Object obj2, Object obj3) {
                    return z.a.f(zVar, dVar, (d2.d0) obj, (d2.d0) obj2, (q1.e) obj3);
                }
            };
            final z zVar2 = this.a;
            l9.l lVar = new l9.l() { // from class: w.v
                @Override // l9.l
                public final Object m(Object obj) {
                    return z.a.g(dVar, k0Var, zVar2, (d2.d0) obj);
                }
            };
            final z zVar3 = this.a;
            l9.a aVar = new l9.a() { // from class: w.w
                @Override // l9.a
                public final Object b() {
                    return z.a.h(zVar3);
                }
            };
            final z zVar4 = this.a;
            l9.a aVar2 = new l9.a() { // from class: w.x
                @Override // l9.a
                public final Object b() {
                    return Boolean.valueOf(z.a.i(zVar4));
                }
            };
            final z zVar5 = this.a;
            Object objF = oc.k0.f(new C0374a(k0Var, this.a, qVar, lVar, aVar, aVar2, new l9.p() { // from class: w.y
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return z.a.j(zVar5, n0Var, dVar, (d2.d0) obj, (q1.e) obj2);
                }
            }, null), eVar);
            return objF == d9.b.f() ? objF : y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        /* synthetic */ Object f21361s;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f21363u;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final z f21362t;

        b(z zVar, c9.e eVar) {
            super(eVar);
            this.f21362t = zVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f21361s = obj;
            this.f21363u |= IntCompanionObject.MIN_VALUE;
            return this.f21362t.D2(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f21364s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f21365t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f21366u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f21368w;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final z f21367v;

        c(z zVar, c9.e eVar) {
            super(eVar);
            this.f21367v = zVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f21366u = obj;
            this.f21368w |= IntCompanionObject.MIN_VALUE;
            return this.f21367v.E2(null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f21369s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f21370t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f21372v;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final z f21371u;

        d(z zVar, c9.e eVar) {
            super(eVar);
            this.f21371u = zVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f21370t = obj;
            this.f21372v |= IntCompanionObject.MIN_VALUE;
            return this.f21371u.F2(null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f21373t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f21374u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f21375v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private /* synthetic */ Object f21376w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final z f21377x;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            Object f21378t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f21379u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            /* synthetic */ Object f21380v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ m9.o0 f21381w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ z f21382x;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(m9.o0 o0Var, z zVar, c9.e eVar) {
                super(2, eVar);
                this.f21381w = o0Var;
                this.f21382x = zVar;
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object u(l9.l lVar, c9.e eVar) {
                return ((a) a(lVar, eVar)).z(y8.n0.f23721a);
            }

            @Override
            public Object u(Object codexArg1, Object codexArg2) {
                return u((l9.l) codexArg1, (c9.e) codexArg2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                a aVar = new a(this.f21381w, this.f21382x, eVar);
                aVar.f21380v = obj;
                return aVar;
            }

            /* JADX WARN: Code duplicated, block: B:11:0x002f  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0049 -> B:25:0x005b). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0055 -> B:24:0x0058). Please report as a decompilation issue!!! */
            @Override // e9.a
            public final Object z(Object obj) {
                l9.l lVar;
                Object obj2;
                o oVar;
                m9.o0 o0Var;
                Object objF = d9.b.f();
                int i10 = this.f21379u;
                if (i10 == 0) {
                    y8.y.b(obj);
                    lVar = (l9.l) this.f21380v;
                    obj2 = this.f21381w.f14422p;
                    if (!(obj2 instanceof o.d) || (obj2 instanceof o.a)) {
                        return y8.n0.f23721a;
                    }
                    oVar = null;
                    o.b bVar = obj2 instanceof o.b ? (o.b) obj2 : null;
                    if (bVar != null) {
                        lVar.m(bVar);
                    }
                    o0Var = this.f21381w;
                    qc.d dVar = this.f21382x.K;
                    if (dVar != null) {
                        this.f21380v = lVar;
                        this.f21378t = o0Var;
                        this.f21379u = 1;
                        obj = dVar.k(this);
                        if (obj == objF) {
                            return objF;
                        }
                    }
                    o0Var.f14422p = oVar;
                    obj2 = this.f21381w.f14422p;
                    if (obj2 instanceof o.d) {
                    }
                    return y8.n0.f23721a;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o0Var = (m9.o0) this.f21378t;
                lVar = (l9.l) this.f21380v;
                y8.y.b(obj);
                oVar = (o) obj;
                o0Var.f14422p = oVar;
                obj2 = this.f21381w.f14422p;
                if (obj2 instanceof o.d) {
                }
                return y8.n0.f23721a;
            }
        }

        e(z zVar, c9.e eVar) {
            super(2, eVar);
            this.f21377x = zVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(oc.j0 j0Var, c9.e eVar) {
            return ((e) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((oc.j0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            e eVar2 = new e(this.f21377x, eVar);
            eVar2.f21376w = obj;
            return eVar2;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0037 A[PHI: r1 r3
  0x0037: PHI (r1v14 m9.o0) = (r1v6 m9.o0), (r1v19 m9.o0) binds: [B:14:0x0034, B:37:0x00bc] A[DONT_GENERATE, DONT_INLINE]
  0x0037: PHI (r3v8 oc.j0) = (r3v5 oc.j0), (r3v11 oc.j0) binds: [B:14:0x0034, B:37:0x00bc] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:20:0x0062 A[PHI: r4
  0x0062: PHI (r4v7 oc.j0) = (r4v0 oc.j0), (r4v3 oc.j0), (r4v3 oc.j0), (r4v3 oc.j0), (r4v5 oc.j0), (r4v8 oc.j0) binds: [B:19:0x005a, B:46:0x00e1, B:48:0x00f0, B:42:0x00d9, B:31:0x0092, B:12:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:22:0x0068  */
        /* JADX WARN: Code duplicated, block: B:24:0x0075  */
        /* JADX WARN: Code duplicated, block: B:27:0x0086  */
        /* JADX WARN: Code duplicated, block: B:32:0x0094  */
        /* JADX WARN: Code duplicated, block: B:35:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:45:0x00df A[Catch: CancellationException -> 0x00dc, TryCatch #1 {CancellationException -> 0x00dc, blocks: (B:39:0x00bf, B:41:0x00c5, B:45:0x00df, B:47:0x00e3), top: B:57:0x00bf }] */
        /* JADX WARN: Code duplicated, block: B:47:0x00e3 A[Catch: CancellationException -> 0x00dc, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x00dc, blocks: (B:39:0x00bf, B:41:0x00c5, B:45:0x00df, B:47:0x00e3), top: B:57:0x00bf }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0092 -> B:20:0x0062). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00d9 -> B:20:0x0062). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00e1 -> B:20:0x0062). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x00f0 -> B:20:0x0062). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0100 -> B:12:0x002a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // e9.a
        public final java.lang.Object z(java.lang.Object r7) {
            /*
                Method dump skipped, instruction units count: 280
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: w.z.e.z(java.lang.Object):java.lang.Object");
        }
    }

    public z(l9.l lVar, boolean z10, x.l lVar2, o0 o0Var) {
        this.F = o0Var;
        this.G = lVar;
        this.H = z10;
        this.I = lVar2;
    }

    private final d2.s0 A2() {
        return d2.q0.a(new a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object D2(c9.e eVar) {
        b bVar;
        if (eVar instanceof b) {
            bVar = (b) eVar;
            int i10 = bVar.f21363u;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                bVar.f21363u = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                bVar = new b(this, eVar);
            }
        } else {
            bVar = new b(this, eVar);
        }
        Object obj = bVar.f21361s;
        Object objF = d9.b.f();
        int i11 = bVar.f21363u;
        if (i11 == 0) {
            y8.y.b(obj);
            x.b bVar2 = this.L;
            if (bVar2 != null) {
                x.l lVar = this.I;
                if (lVar != null) {
                    x.a aVar = new x.a(bVar2);
                    bVar.f21363u = 1;
                    if (lVar.b(aVar, bVar) == objF) {
                        return objF;
                    }
                }
            }
            C2(f3.a0.f9982b.a());
            return y8.n0.f23721a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        y8.y.b(obj);
        this.L = null;
        C2(f3.a0.f9982b.a());
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object E2(o.c event, c9.e eVar) {
        c continuation;
        if (eVar instanceof c && ((((c) eVar).f21368w & Integer.MIN_VALUE) != 0)) {
            continuation = (c) eVar;
            continuation.f21368w -= Integer.MIN_VALUE;
        } else {
            continuation = new c(this, eVar);
        }
        Object obj = continuation.f21366u;
        Object suspended = d9.b.f();
        x.b next;
        if (continuation.f21368w == 0) {
            y8.y.b(obj);
            x.b previous = this.L;
            x.l interaction = this.I;
            if (previous != null && interaction != null) {
                x.a cancel = new x.a(previous);
                continuation.f21364s = event;
                continuation.f21368w = 1;
                if (interaction.b(cancel, continuation) == suspended) return suspended;
            }
        } else if (continuation.f21368w == 1) {
            event = (o.c) continuation.f21364s;
            y8.y.b(obj);
        } else if (continuation.f21368w == 2) {
            next = (x.b) continuation.f21365t;
            event = (o.c) continuation.f21364s;
            y8.y.b(obj);
            this.L = next;
            B2(event.a());
            return y8.n0.f23721a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        next = new x.b();
        x.l interaction = this.I;
        if (interaction != null) {
            continuation.f21364s = event;
            continuation.f21365t = next;
            continuation.f21368w = 2;
            if (interaction.b(next, continuation) == suspended) return suspended;
        }
        this.L = next;
        B2(event.a());
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object F2(o.d dVar, c9.e eVar) {
        d dVar2;
        if (eVar instanceof d) {
            dVar2 = (d) eVar;
            int i10 = dVar2.f21372v;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                dVar2.f21372v = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                dVar2 = new d(this, eVar);
            }
        } else {
            dVar2 = new d(this, eVar);
        }
        Object obj = dVar2.f21370t;
        Object objF = d9.b.f();
        int i11 = dVar2.f21372v;
        if (i11 == 0) {
            y8.y.b(obj);
            x.b bVar = this.L;
            if (bVar != null) {
                x.l lVar = this.I;
                if (lVar != null) {
                    x.c cVar = new x.c(bVar);
                    dVar2.f21369s = dVar;
                    dVar2.f21372v = 1;
                    if (lVar.b(cVar, dVar2) == objF) {
                        return objF;
                    }
                }
            }
            C2(dVar.a());
            return y8.n0.f23721a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        dVar = (o.d) dVar2.f21369s;
        y8.y.b(obj);
        this.L = null;
        C2(dVar.a());
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void H2() {
        this.M = true;
        oc.k.d(B1(), null, null, new e(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l2(z zVar, d2.d0 d0Var) {
        return ((Boolean) zVar.G.m(d0Var)).booleanValue();
    }

    public abstract void B2(long j10);

    public abstract void C2(long j10);

    public abstract boolean G2();

    public final void I2(l9.l lVar, boolean z10, x.l lVar2, o0 o0Var, boolean z11) {
        d2.s0 s0Var;
        this.G = lVar;
        boolean z12 = true;
        if (this.H != z10) {
            this.H = z10;
            if (!z10) {
                w2();
                d2.s0 s0Var2 = this.O;
                if (s0Var2 != null) {
                    h2(s0Var2);
                }
                this.O = null;
            }
            z11 = true;
        }
        if (!m9.t.a(this.I, lVar2)) {
            w2();
            this.I = lVar2;
        }
        if (this.F != o0Var) {
            this.F = o0Var;
        } else {
            z12 = z11;
        }
        if (!z12 || (s0Var = this.O) == null) {
            return;
        }
        s0Var.x1();
    }

    @Override // k1.n.c
    public void N1() {
        this.M = false;
        w2();
        this.N = q1.e.f16606b.c();
    }

    @Override // j2.a2
    public /* synthetic */ long W() {
        return __NativeAlias_z1_bf2635.a(this);
    }

    @Override // j2.a2
    public /* synthetic */ boolean i1() {
        return __NativeAlias_z1_bf2635.e(this);
    }

    public void l0(d2.r rVar, d2.t tVar, long j10) {
        if (this.H && this.O == null) {
            this.O = (d2.s0) e2(A2());
        }
        d2.s0 s0Var = this.O;
        if (s0Var != null) {
            s0Var.l0(rVar, tVar, j10);
        }
    }

    @Override // j2.a2
    public /* synthetic */ void m1() {
        __NativeAlias_z1_bf2635.d(this);
    }

    @Override // j2.a2
    public void s0() {
        d2.s0 s0Var = this.O;
        if (s0Var != null) {
            s0Var.s0();
        }
    }

    public final void w2() {
        x.b bVar = this.L;
        if (bVar != null) {
            x.l lVar = this.I;
            if (lVar != null) {
                lVar.a(new x.a(bVar));
            }
            this.L = null;
        }
    }

    public abstract Object x2(l9.p pVar, c9.e eVar);

    protected final l9.l y2() {
        return this.G;
    }

    @Override // j2.a2
    public /* synthetic */ boolean z0() {
        return __NativeAlias_z1_bf2635.b(this);
    }

    protected final boolean z2() {
        return this.H;
    }
}
