package w;

import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;
import oc.m2;
import oc.r2;
import oc.u1;
import s.y1;
import x0.w1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final __NativeAlias_k1_aff024 f21045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s0 f21046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l9.p f21047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f3.e f21048d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f21050f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private oc.q1 f21051g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final qc.d f21049e = qc.g.b(IntCompanionObject.MAX_VALUE, null, null, 6, null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final l0 f21052h = new l0();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f21053a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f21054b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f21055c;

        public /* synthetic */ a(long j10, long j11, boolean z10, m9.k kVar) {
            this(j10, j11, z10);
        }

        public static /* synthetic */ a b(a aVar, long j10, long j11, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = aVar.f21053a;
            }
            long j12 = j10;
            if ((i10 & 2) != 0) {
                j11 = aVar.f21054b;
            }
            long j13 = j11;
            if ((i10 & 4) != 0) {
                z10 = aVar.f21055c;
            }
            return aVar.a(j12, j13, z10);
        }

        public final a a(long j10, long j11, boolean z10) {
            return new a(j10, j11, z10, null);
        }

        public final boolean c() {
            return this.f21055c;
        }

        public final long d() {
            return this.f21054b;
        }

        public final long e() {
            return this.f21053a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return q1.e.j(this.f21053a, aVar.f21053a) && this.f21054b == aVar.f21054b && this.f21055c == aVar.f21055c;
        }

        public final a f(a aVar) {
            return new a(q1.e.q(this.f21053a, aVar.f21053a), Math.max(this.f21054b, aVar.f21054b), this.f21055c, null);
        }

        public int hashCode() {
            return (((q1.e.o(this.f21053a) * 31) + p.r.a(this.f21054b)) * 31) + u.__NativeAlias_w_51e698.a(this.f21055c);
        }

        public String toString() {
            return "MouseWheelScrollDelta(value=" + ((Object) q1.e.s(this.f21053a)) + ", timeMillis=" + this.f21054b + ", shouldApplyImmediately=" + this.f21055c + ')';
        }

        private a(long j10, long j11, boolean z10) {
            this.f21053a = j10;
            this.f21054b = j11;
            this.f21055c = z10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f21056t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f21057u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ qc.d f21058v;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f21059t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private /* synthetic */ Object f21060u;

            a(c9.e eVar) {
                super(2, eVar);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final y8.n0 F(long j10) {
                return y8.n0.f23721a;
            }

            /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
            public final Object u(oc.j0 j0Var, c9.e eVar) {
                return ((a) a(j0Var, eVar)).z(y8.n0.f23721a);
            }

            @Override
            public Object u(Object codexArg1, Object codexArg2) {
                return u((oc.j0) codexArg1, (c9.e) codexArg2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                a aVar = new a(eVar);
                aVar.f21060u = obj;
                return aVar;
            }

            @Override // e9.a
            public final Object z(Object obj) {
                oc.j0 j0Var;
                Object objF = d9.b.f();
                int i10 = this.f21059t;
                if (i10 == 0) {
                    y8.y.b(obj);
                    j0Var = (oc.j0) this.f21060u;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j0Var = (oc.j0) this.f21060u;
                    y8.y.b(obj);
                }
                while (u1.n(j0Var.getCoroutineContext())) {
                    l9.l lVar = new l9.l() { // from class: w.j0
                        @Override // l9.l
                        public final Object m(Object obj2) {
                            return i0.b.a.F(((Long) obj2).longValue());
                        }
                    };
                    this.f21060u = j0Var;
                    this.f21059t = 1;
                    if (w1.c(lVar, this) == objF) {
                        return objF;
                    }
                }
                return y8.n0.f23721a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(qc.d dVar, c9.e eVar) {
            super(2, eVar);
            this.f21058v = dVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(oc.j0 j0Var, c9.e eVar) {
            return ((b) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((oc.j0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            b bVar = new b(this.f21058v, eVar);
            bVar.f21057u = obj;
            return bVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [oc.q1] */
        /* JADX WARN: Type inference failed for: r1v3, types: [oc.q1] */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r1v7 */
        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int state = this.f21056t;
            oc.q1 acquired = state == 1 ? (oc.q1) this.f21057u : null;
            try {
                if (state == 0) {
                    y8.y.b(obj);
                    oc.q1 q1VarD = oc.k.d((oc.j0) this.f21057u, null, null, new a(null), 3, null);
                    qc.d dVar = this.f21058v;
                    this.f21057u = q1VarD;
                    this.f21056t = 1;
                    acquired = q1VarD;
                    obj = dVar.k(this);
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (state != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    oc.q1 q1Var = (oc.q1) this.f21057u;
                    y8.y.b(obj);
                }
                a aVar = (a) obj;
                if (acquired != null) oc.q1.a.a(acquired, null, 1, null);
                return aVar;
            } catch (Throwable th) {
                if (acquired != null) oc.q1.a.a(acquired, null, 1, null);
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f21061s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f21062t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        float f21063u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f21064v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f21066x;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ i0 w;

        c(i0 i0Var, c9.e eVar) {
            super(eVar);
            this.w = i0Var;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f21064v = obj;
            this.f21066x |= IntCompanionObject.MIN_VALUE;
            return this.w.u(null, null, 0.0f, 0.0f, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends e9.m implements l9.p {
        final /* synthetic */ m9.o0 A;
        final /* synthetic */ float B;
        final /* synthetic */ i0 C;
        final /* synthetic */ float D;
        final /* synthetic */ __NativeAlias_k1_aff024 E;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f21067t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f21068u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f21069v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f21070w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private /* synthetic */ Object f21071x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ m9.l0 f21072y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ m9.o0 f21073z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(m9.l0 l0Var, m9.o0 o0Var, m9.o0 o0Var2, float f10, i0 i0Var, float f11, __NativeAlias_k1_aff024 k1Var, c9.e eVar) {
            super(2, eVar);
            this.f21072y = l0Var;
            this.f21073z = o0Var;
            this.A = o0Var2;
            this.B = f10;
            this.C = i0Var;
            this.D = f11;
            this.E = k1Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean F(i0 i0Var, m9.o0 o0Var, m9.l0 l0Var, __NativeAlias_k1_aff024 k1Var, m9.k0 k0Var, float f10) {
            a aVarZ = i0Var.z(i0Var.f21049e);
            if (aVarZ != null) {
                i0Var.B(aVarZ);
                a aVarF = ((a) o0Var.f14422p).f(aVarZ);
                o0Var.f14422p = aVarF;
                float fI = k1Var.I(k1Var.B(aVarF.e()));
                l0Var.f14418p = fI;
                k0Var.f14416p = !f0.d(fI - f10);
            }
            return aVarZ != null;
        }

        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public final Object u(m0 m0Var, c9.e eVar) {
            return ((d) a(m0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((m0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            d dVar = new d(this.f21072y, this.f21073z, this.A, this.B, this.C, this.D, this.E, eVar);
            dVar.f21071x = obj;
            return dVar;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x006b  */
        /* JADX WARN: Code duplicated, block: B:17:0x008f  */
        /* JADX WARN: Code duplicated, block: B:36:0x0182  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0150 -> B:30:0x0152). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x015e -> B:13:0x0067). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // e9.a
        public final java.lang.Object z(java.lang.Object r24) {
            /*
                Method dump skipped, instruction units count: 402
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: w.i0.d.z(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f21074s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f21075t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f21076u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f21077v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f21078w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        /* synthetic */ Object f21079x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f21080y;

        e(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f21079x = obj;
            this.f21080y |= IntCompanionObject.MIN_VALUE;
            return i0.v(null, null, null, null, null, 0L, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class f extends e9.m implements l9.p {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ i0 u;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f21081t;

        f(i0 i0Var, c9.e eVar) {
            super(2, eVar);
            this.u = i0Var;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(oc.j0 j0Var, c9.e eVar) {
            return ((f) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((oc.j0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new f(this.u, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f21081t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
                return obj;
            }
            y8.y.b(obj);
            i0 i0Var = this.u;
            qc.d dVar = i0Var.f21049e;
            this.f21081t = 1;
            Object objQ = i0Var.q(dVar, this);
            return objQ == objF ? objF : objQ;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class g extends e9.m implements l9.p {

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ i0 v;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f21083t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f21084u;

        g(i0 i0Var, c9.e eVar) {
            super(2, eVar);
            this.v = i0Var;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(oc.j0 j0Var, c9.e eVar) {
            return ((g) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((oc.j0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            g gVar = new g(this.v, eVar);
            gVar.f21084u = obj;
            return gVar;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x003f A[Catch: all -> 0x0088, TryCatch #1 {all -> 0x0088, blocks: (B:18:0x0035, B:20:0x003f, B:24:0x0054), top: B:39:0x0035 }] */
        /* JADX WARN: Code duplicated, block: B:22:0x004f  */
        /* JADX WARN: Code duplicated, block: B:23:0x0051  */
        /* JADX WARN: Code duplicated, block: B:9:0x0017  */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // e9.a
        public final java.lang.Object z(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = d9.b.f()
                int r1 = r12.f21083t
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L2e
                if (r1 == r4) goto L26
                if (r1 != r3) goto L1e
                java.lang.Object r1 = r12.f21084u
                oc.j0 r1 = (oc.j0) r1
                y8.y.b(r13)     // Catch: java.lang.Throwable -> L19
                r10 = r12
            L17:
                r13 = r1
                goto L35
            L19:
                r0 = move-exception
                r13 = r0
                r10 = r12
                goto L94
            L1e:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r0)
                throw r13
            L26:
                java.lang.Object r1 = r12.f21084u
                oc.j0 r1 = (oc.j0) r1
                y8.y.b(r13)     // Catch: java.lang.Throwable -> L19
                goto L54
            L2e:
                y8.y.b(r13)
                java.lang.Object r13 = r12.f21084u
                oc.j0 r13 = (oc.j0) r13
            L35:
                c9.i r1 = r13.getCoroutineContext()     // Catch: java.lang.Throwable -> L88
                boolean r1 = oc.u1.n(r1)     // Catch: java.lang.Throwable -> L88
                if (r1 == 0) goto L8b
                w.i0 r1 = w.i0.this     // Catch: java.lang.Throwable -> L88
                qc.d r1 = w.i0.h(r1)     // Catch: java.lang.Throwable -> L88
                r12.f21084u = r13     // Catch: java.lang.Throwable -> L88
                r12.f21083t = r4     // Catch: java.lang.Throwable -> L88
                java.lang.Object r1 = r1.k(r12)     // Catch: java.lang.Throwable -> L88
                if (r1 != r0) goto L51
                r10 = r12
                goto L84
            L51:
                r11 = r1
                r1 = r13
                r13 = r11
            L54:
                r7 = r13
                w.i0$a r7 = (w.i0.a) r7     // Catch: java.lang.Throwable -> L88
                w.i0 r13 = w.i0.this     // Catch: java.lang.Throwable -> L88
                f3.e r13 = w.i0.i(r13)     // Catch: java.lang.Throwable -> L88
                float r5 = w.f0.b()     // Catch: java.lang.Throwable -> L88
                float r8 = r13.R0(r5)     // Catch: java.lang.Throwable -> L88
                w.i0 r13 = w.i0.this     // Catch: java.lang.Throwable -> L88
                f3.e r13 = w.i0.i(r13)     // Catch: java.lang.Throwable -> L88
                float r5 = w.f0.a()     // Catch: java.lang.Throwable -> L88
                float r9 = r13.R0(r5)     // Catch: java.lang.Throwable -> L88
                w.i0 r5 = w.i0.this     // Catch: java.lang.Throwable -> L88
                w.k1 r6 = w.i0.j(r5)     // Catch: java.lang.Throwable -> L88
                r12.f21084u = r1     // Catch: java.lang.Throwable -> L88
                r12.f21083t = r3     // Catch: java.lang.Throwable -> L88
                r10 = r12
                java.lang.Object r13 = w.i0.f(r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L85
                if (r13 != r0) goto L17
            L84:
                return r0
            L85:
                r0 = move-exception
            L86:
                r13 = r0
                goto L94
            L88:
                r0 = move-exception
                r10 = r12
                goto L86
            L8b:
                r10 = r12
                w.i0 r13 = w.i0.this
                w.i0.k(r13, r2)
                y8.n0 r13 = y8.n0.f23721a
                return r13
            L94:
                w.i0 r0 = w.i0.this
                w.i0.k(r0, r2)
                throw r13
            */
            throw new UnsupportedOperationException("Method not decompiled: w.i0.g.z(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class h extends e9.k implements l9.p {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Object f21086r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f21087s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private /* synthetic */ Object f21088t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ l9.a f21089u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(l9.a aVar, c9.e eVar) {
            super(2, eVar);
            this.f21089u = aVar;
        }

        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object u(kc.j jVar, c9.e eVar) {
            return ((h) a(jVar, eVar)).z(y8.n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((kc.j) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            h hVar = new h(this.f21089u, eVar);
            hVar.f21088t = obj;
            return hVar;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x002d  */
        /* JADX WARN: Code duplicated, block: B:13:0x0039 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:14:0x003a  */
        /* JADX WARN: Code duplicated, block: B:16:0x003d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0037 -> B:15:0x003b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x003a -> B:15:0x003b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:16:0x003d
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // e9.a
        public final java.lang.Object z(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = d9.b.f()
                int r1 = r4.f21087s
                r2 = 1
                if (r1 == 0) goto L1d
                if (r1 != r2) goto L15
                java.lang.Object r1 = r4.f21086r
                java.lang.Object r3 = r4.f21088t
                kc.j r3 = (kc.j) r3
                y8.y.b(r5)
                goto L3b
            L15:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1d:
                y8.y.b(r5)
                java.lang.Object r5 = r4.f21088t
                kc.j r5 = (kc.j) r5
                r3 = r5
            L25:
                l9.a r5 = r4.f21089u
                java.lang.Object r1 = r5.b()
                if (r1 == 0) goto L3a
                r4.f21088t = r3
                r4.f21086r = r1
                r4.f21087s = r2
                java.lang.Object r5 = r3.c(r1, r4)
                if (r5 != r0) goto L3b
                return r0
            L3a:
                r1 = 0
            L3b:
                if (r1 != 0) goto L25
                y8.n0 r5 = y8.n0.f23721a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: w.i0.h.z(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class i extends e9.d {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ i0 t;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        /* synthetic */ Object f21090s;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f21092u;

        i(i0 i0Var, c9.e eVar) {
            super(eVar);
            this.t = i0Var;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f21090s = obj;
            this.f21092u |= IntCompanionObject.MIN_VALUE;
            return this.t.E(null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class j extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f21093t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ __NativeAlias_k1_aff024 f21094u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ l9.p f21095v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(__NativeAlias_k1_aff024 k1Var, l9.p pVar, c9.e eVar) {
            super(2, eVar);
            this.f21094u = k1Var;
            this.f21095v = pVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(oc.j0 j0Var, c9.e eVar) {
            return ((j) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((oc.j0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new j(this.f21094u, this.f21095v, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f21093t;
            if (i10 == 0) {
                y8.y.b(obj);
                __NativeAlias_k1_aff024 k1Var = this.f21094u;
                u.a1 a1Var = u.a1.UserInput;
                l9.p pVar = this.f21095v;
                this.f21093t = 1;
                if (k1Var.C(a1Var, pVar, this) == objF) {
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

    public i0(__NativeAlias_k1_aff024 k1Var, s0 s0Var, l9.p pVar, f3.e eVar) {
        this.f21045a = k1Var;
        this.f21046b = s0Var;
        this.f21047c = pVar;
        this.f21048d = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a A(qc.d dVar) {
        return (a) qc.h.f(dVar.j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(a aVar) {
        this.f21052h.a(aVar.d(), aVar.e());
    }

    private final kc.h C(l9.a aVar) {
        return kc.k.b(new h(aVar, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object E(__NativeAlias_k1_aff024 k1Var, l9.p pVar, c9.e eVar) {
        i iVar;
        if (eVar instanceof i) {
            iVar = (i) eVar;
            int i10 = iVar.f21092u;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                iVar.f21092u = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                iVar = new i(this, eVar);
            }
        } else {
            iVar = new i(this, eVar);
        }
        Object obj = iVar.f21090s;
        Object objF = d9.b.f();
        int i11 = iVar.f21092u;
        if (i11 == 0) {
            y8.y.b(obj);
            this.f21050f = true;
            j jVar = new j(k1Var, pVar, null);
            iVar.f21092u = 1;
            if (m2.c(jVar, iVar) == objF) {
                return objF;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y8.y.b(obj);
        }
        this.f21050f = false;
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object o(final m0 m0Var, s.n nVar, float f10, int i10, final l9.l lVar, c9.e eVar) {
        final m9.l0 l0Var = new m9.l0();
        l0Var.f14418p = ((Number) nVar.getValue()).floatValue();
        Object objW = y1.w(nVar, e9.b.b(f10), s.m.j(i10, 0, s.h0.e(), 2, null), true, new l9.l() { // from class: w.h0
            @Override // l9.l
            public final Object m(Object obj) {
                return i0.p(l0Var, i0.this, m0Var, lVar, (s.k) obj);
            }
        }, eVar);
        return objW == d9.b.f() ? objW : y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 p(m9.l0 l0Var, i0 i0Var, m0 m0Var, l9.l lVar, s.k kVar) {
        float fFloatValue = ((Number) kVar.e()).floatValue() - l0Var.f14418p;
        if (!f0.d(fFloatValue)) {
            if (!f0.d(fFloatValue - i0Var.t(m0Var, fFloatValue))) {
                kVar.a();
                return y8.n0.f23721a;
            }
            l0Var.f14418p += fFloatValue;
        }
        if (((Boolean) lVar.m(Float.valueOf(l0Var.f14418p))).booleanValue()) {
            kVar.a();
        }
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object q(qc.d dVar, c9.e eVar) {
        return oc.k0.f(new b(dVar, null), eVar);
    }

    private final boolean r(__NativeAlias_k1_aff024 k1Var, long j10) {
        float fI = k1Var.I(k1Var.B(j10));
        if (fI == 0.0f) {
            return false;
        }
        return fI > 0.0f ? k1Var.u().d() : k1Var.u().c();
    }

    private final void s(d2.r rVar) {
        List listC = rVar.c();
        int size = listC.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((d2.d0) listC.get(i10)).a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float t(m0 m0Var, float f10) {
        __NativeAlias_k1_aff024 k1Var = this.f21045a;
        return k1Var.I(k1Var.B(m0Var.b(k1Var.J(k1Var.A(f10)), c2.f.f7005a.b())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0109, code lost:
    
        if (r0.u(r1, r9) == r10) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(__NativeAlias_k1_aff024 k1Var, a aVar, float f10, float f11, c9.e eVar) {
        c continuation;
        if (eVar instanceof c && ((((c) eVar).f21066x & Integer.MIN_VALUE) != 0)) {
            continuation = (c) eVar;
            continuation.f21066x -= Integer.MIN_VALUE;
        } else {
            continuation = new c(this, eVar);
        }
        Object obj = continuation.f21064v;
        Object suspended = d9.b.f();
        m9.l0 value;
        if (continuation.f21066x == 0) {
            y8.y.b(obj);
            m9.o0 event = new m9.o0();
            event.f14422p = aVar;
            B(aVar);
            a previous = z(this.f21049e);
            if (previous != null) {
                B(previous);
                event.f14422p = ((a) event.f14422p).f(previous);
            }
            value = new m9.l0();
            value.f14418p = k1Var.I(k1Var.B(((a) event.f14422p).e()));
            if (f0.d(value.f14418p)) return y8.n0.f23721a;
            m9.o0 animation = new m9.o0();
            animation.f14422p = s.o.b(0.0f, 0.0f, 0L, 0L, false, 30, null);
            l9.p block = new d(value, animation, event, f10, this, f11, k1Var, null);
            continuation.f21061s = k1Var;
            continuation.f21062t = value;
            continuation.f21063u = f11;
            continuation.f21066x = 1;
            if (E(k1Var, block, continuation) == suspended) return suspended;
        } else if (continuation.f21066x == 1) {
            f11 = continuation.f21063u;
            value = (m9.l0) continuation.f21062t;
            k1Var = (__NativeAlias_k1_aff024) continuation.f21061s;
            y8.y.b(obj);
        } else if (continuation.f21066x == 2) {
            y8.y.b(obj);
            return y8.n0.f23721a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        long velocity = this.f21052h.b();
        if (f3.a0.g(velocity, f3.a0.f9982b.a())) {
            float fraction = Math.min(Math.abs(value.f14418p) / 100.0f, f11);
            velocity = k1Var.K(k1Var.A(Math.signum(value.f14418p)) * fraction * 1000.0f);
        }
        l9.p callback = this.f21047c;
        continuation.f21061s = null;
        continuation.f21062t = null;
        continuation.f21066x = 2;
        if (callback.u(f3.a0.b(velocity), continuation) == suspended) return suspended;
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public static final Object v(i0 i0Var, m9.o0 o0Var, m9.l0 l0Var, __NativeAlias_k1_aff024 k1Var, m9.o0 o0Var2, long j10, c9.e eVar) {
        e eVar2;
        m9.l0 l0Var2;
        __NativeAlias_k1_aff024 k1Var2;
        m9.o0 o0Var3;
        m9.o0 o0Var4;
        i0 i0Var2 = i0Var;
        if (eVar instanceof e) {
            eVar2 = (e) eVar;
            int i10 = eVar2.f21080y;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                eVar2.f21080y = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                eVar2 = new e(eVar);
            }
        } else {
            eVar2 = new e(eVar);
        }
        Object objC = eVar2.f21079x;
        Object objF = d9.b.f();
        int i11 = eVar2.f21080y;
        boolean z10 = false;
        if (i11 == 0) {
            y8.y.b(objC);
            if (j10 < 0) {
                return e9.b.a(false);
            }
            f fVar = new f(i0Var2, null);
            eVar2.f21074s = i0Var2;
            eVar2.f21075t = o0Var;
            l0Var2 = l0Var;
            eVar2.f21076u = l0Var2;
            k1Var2 = k1Var;
            eVar2.f21077v = k1Var2;
            o0Var3 = o0Var2;
            eVar2.f21078w = o0Var3;
            eVar2.f21080y = 1;
            objC = r2.c(j10, fVar, eVar2);
            if (objC == objF) {
                return objF;
            }
            o0Var4 = o0Var;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            m9.o0 o0Var5 = (m9.o0) eVar2.f21078w;
            __NativeAlias_k1_aff024 k1Var3 = (__NativeAlias_k1_aff024) eVar2.f21077v;
            m9.l0 l0Var3 = (m9.l0) eVar2.f21076u;
            o0Var4 = (m9.o0) eVar2.f21075t;
            i0 i0Var3 = (i0) eVar2.f21074s;
            y8.y.b(objC);
            o0Var3 = o0Var5;
            k1Var2 = k1Var3;
            l0Var2 = l0Var3;
            i0Var2 = i0Var3;
        }
        a aVar = (a) objC;
        if (aVar != null) {
            a aVarB = a.b(aVar, 0L, 0L, ((a) o0Var4.f14422p).c(), 3, null);
            o0Var4.f14422p = aVarB;
            l0Var2.f14418p = k1Var2.I(k1Var2.B(aVarB.e()));
            o0Var3.f14422p = s.o.b(0.0f, 0.0f, 0L, 0L, false, 30, null);
            i0Var2.B(aVar);
            z10 = !f0.d(l0Var2.f14418p);
        }
        return e9.b.a(z10);
    }

    private final boolean w(d2.r rVar, long j10) {
        long jC = this.f21046b.c(this.f21048d, rVar, j10);
        if (r(this.f21045a, jC)) {
            return qc.h.i(this.f21049e.n(new a(jC, ((d2.d0) z8.u.b0(rVar.c())).o(), !this.f21046b.a() || this.f21046b.b(rVar), null)));
        }
        return this.f21050f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final a z(final qc.d dVar) {
        a aVarF = null;
        java.util.Iterator __nativeProbeIteratorR846 = C(new l9.a() { // from class: w.g0
            @Override // l9.a
            public final Object b() {
                return i0.A(dVar);
            }
        }).iterator();
        while (__nativeProbeIteratorR846.hasNext()) {
            a aVar = (a) __nativeProbeIteratorR846.next();
            aVarF = aVarF == null ? aVar : aVarF.f(aVar);
        }
        return aVarF;
    }

    public final void D(f3.e eVar) {
        this.f21048d = eVar;
    }

    public final void x(d2.r rVar, d2.t tVar, long j10) {
        if (tVar == d2.t.Main && d2.v.i(rVar.f(), d2.v.f9169a.f())) {
            List listC = rVar.c();
            int size = listC.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((d2.d0) listC.get(i10)).p()) {
                    return;
                }
            }
            if (w(rVar, j10)) {
                s(rVar);
            }
        }
    }

    public final void y(oc.j0 j0Var) {
        if (this.f21051g == null) {
            this.f21051g = oc.k.d(j0Var, null, null, new g(this, null), 3, null);
        }
    }
}
