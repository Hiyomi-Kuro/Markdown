package w;

import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l9.q f21150a = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.m implements l9.q {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f21151t;

        a(c9.e eVar) {
            super(3, eVar);
        }

        public final Object D(p0 p0Var, long j10, c9.e eVar) {
            return new a(eVar).z(y8.n0.f23721a);
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            return D((p0) obj, ((q1.e) obj2).t(), (c9.e) obj3);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            d9.b.f();
            if (this.f21151t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y8.y.b(obj);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f21152s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f21153t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        boolean f21154u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f21155v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f21156w;

        b(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f21155v = obj;
            this.f21156w |= IntCompanionObject.MIN_VALUE;
            return l1.e(null, false, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends e9.k implements l9.p {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        long f21157r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f21158s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private /* synthetic */ Object f21159t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ d2.d0 f21160u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(d2.d0 d0Var, c9.e eVar) {
            super(2, eVar);
            this.f21160u = d0Var;
        }

        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object C(d2.c cVar, c9.e eVar) {
            return ((c) a(cVar, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return C((d2.c) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            c cVar = new c(this.f21160u, eVar);
            cVar.f21159t = obj;
            return cVar;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0046 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:14:0x0051 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0044 -> B:12:0x0047). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // e9.a
        public final java.lang.Object z(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = d9.b.f()
                int r1 = r11.f21158s
                r2 = 1
                if (r1 == 0) goto L1e
                if (r1 != r2) goto L16
                long r3 = r11.f21157r
                java.lang.Object r1 = r11.f21159t
                d2.c r1 = (d2.c) r1
                y8.y.b(r12)
                r5 = r1
                goto L47
            L16:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L1e:
                y8.y.b(r12)
                java.lang.Object r12 = r11.f21159t
                d2.c r12 = (d2.c) r12
                d2.d0 r1 = r11.f21160u
                long r3 = r1.o()
                androidx.compose.ui.platform.t4 r1 = r12.getViewConfiguration()
                long r5 = r1.b()
                long r3 = r3 + r5
                r5 = r12
            L35:
                r11.f21159t = r5
                r11.f21157r = r3
                r11.f21158s = r2
                r6 = 0
                r7 = 0
                r9 = 3
                r10 = 0
                r8 = r11
                java.lang.Object r12 = w.l1.f(r5, r6, r7, r8, r9, r10)
                if (r12 != r0) goto L47
                return r0
            L47:
                d2.d0 r12 = (d2.d0) r12
                long r6 = r12.o()
                int r1 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
                if (r1 < 0) goto L35
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: w.l1.c.z(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f21161s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f21162t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f21163u;

        d(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f21162t = obj;
            this.f21163u |= IntCompanionObject.MIN_VALUE;
            return l1.h(null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f21164t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f21165u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ d2.k0 f21166v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ l9.q f21167w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ l9.l f21168x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ q0 f21169y;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends e9.k implements l9.p {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            Object f21170r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            int f21171s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            private /* synthetic */ Object f21172t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ oc.j0 f21173u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ l9.q f21174v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ l9.l f21175w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ q0 f21176x;

            /* JADX INFO: renamed from: w.l1$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class C0370a extends e9.m implements l9.p {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                int f21177t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                final /* synthetic */ l9.q f21178u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                final /* synthetic */ q0 f21179v;

                /* JADX INFO: renamed from: w, reason: collision with root package name */
                final /* synthetic */ d2.d0 f21180w;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0370a(l9.q qVar, q0 q0Var, d2.d0 d0Var, c9.e eVar) {
                    super(2, eVar);
                    this.f21178u = qVar;
                    this.f21179v = q0Var;
                    this.f21180w = d0Var;
                }

                /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
                public final Object D(oc.j0 j0Var, c9.e eVar) {
                    return ((C0370a) a(j0Var, eVar)).z(y8.n0.f23721a);
                }

                @Override // l9.p
                public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                    return D((oc.j0) obj, (c9.e) obj2);
                }

                @Override // e9.a
                public final c9.e a(Object obj, c9.e eVar) {
                    return new C0370a(this.f21178u, this.f21179v, this.f21180w, eVar);
                }

                @Override // e9.a
                public final Object z(Object obj) {
                    Object objF = d9.b.f();
                    int i10 = this.f21177t;
                    if (i10 == 0) {
                        y8.y.b(obj);
                        l9.q qVar = this.f21178u;
                        q0 q0Var = this.f21179v;
                        q1.e eVarD = q1.e.d(this.f21180w.h());
                        this.f21177t = 1;
                        if (qVar.l(q0Var, eVarD, this) == objF) {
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
            static final class b extends e9.m implements l9.p {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                int f21181t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                final /* synthetic */ q0 f21182u;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(q0 q0Var, c9.e eVar) {
                    super(2, eVar);
                    this.f21182u = q0Var;
                }

                /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
                public final Object D(oc.j0 j0Var, c9.e eVar) {
                    return ((b) a(j0Var, eVar)).z(y8.n0.f23721a);
                }

                @Override // l9.p
                public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                    return D((oc.j0) obj, (c9.e) obj2);
                }

                @Override // e9.a
                public final c9.e a(Object obj, c9.e eVar) {
                    return new b(this.f21182u, eVar);
                }

                @Override // e9.a
                public final Object z(Object obj) {
                    d9.b.f();
                    if (this.f21181t != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(obj);
                    this.f21182u.f();
                    return y8.n0.f23721a;
                }
            }

            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class c extends e9.m implements l9.p {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                int f21183t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                final /* synthetic */ q0 f21184u;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(q0 q0Var, c9.e eVar) {
                    super(2, eVar);
                    this.f21184u = q0Var;
                }

                /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
                public final Object D(oc.j0 j0Var, c9.e eVar) {
                    return ((c) a(j0Var, eVar)).z(y8.n0.f23721a);
                }

                @Override // l9.p
                public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                    return D((oc.j0) obj, (c9.e) obj2);
                }

                @Override // e9.a
                public final c9.e a(Object obj, c9.e eVar) {
                    return new c(this.f21184u, eVar);
                }

                @Override // e9.a
                public final Object z(Object obj) {
                    d9.b.f();
                    if (this.f21183t != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(obj);
                    this.f21184u.h();
                    return y8.n0.f23721a;
                }
            }

            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class d extends e9.m implements l9.p {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                int f21185t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                final /* synthetic */ q0 f21186u;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                d(q0 q0Var, c9.e eVar) {
                    super(2, eVar);
                    this.f21186u = q0Var;
                }

                /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
                public final Object D(oc.j0 j0Var, c9.e eVar) {
                    return ((d) a(j0Var, eVar)).z(y8.n0.f23721a);
                }

                @Override // l9.p
                public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                    return D((oc.j0) obj, (c9.e) obj2);
                }

                @Override // e9.a
                public final c9.e a(Object obj, c9.e eVar) {
                    return new d(this.f21186u, eVar);
                }

                @Override // e9.a
                public final Object z(Object obj) {
                    Object objF = d9.b.f();
                    int i10 = this.f21185t;
                    if (i10 == 0) {
                        y8.y.b(obj);
                        q0 q0Var = this.f21186u;
                        this.f21185t = 1;
                        if (q0Var.o(this) == objF) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(oc.j0 j0Var, l9.q qVar, l9.l lVar, q0 q0Var, c9.e eVar) {
                super(2, eVar);
                this.f21173u = j0Var;
                this.f21174v = qVar;
                this.f21175w = lVar;
                this.f21176x = q0Var;
            }

            /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
            public final Object C(d2.c cVar, c9.e eVar) {
                return ((a) a(cVar, eVar)).z(y8.n0.f23721a);
            }

            @Override // l9.p
            public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                return C((d2.c) obj, (c9.e) obj2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                a aVar = new a(this.f21173u, this.f21174v, this.f21175w, this.f21176x, eVar);
                aVar.f21172t = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:18:0x008a, code lost:
            
                if (r0 == r6) goto L19;
             */
            @Override // e9.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object z(Object obj) {
                Object suspended = d9.b.f();
                int label = this.f21171s;
                d2.c cVar;
                oc.q1 q1Var;
                Object second;
                if (label == 0) {
                    y8.y.b(obj);
                    cVar = (d2.c) this.f21172t;
                    q1Var = oc.k.d(this.f21173u, null, l1.l(), new d(this.f21176x, null), 1, null);
                    this.f21172t = cVar;
                    this.f21170r = q1Var;
                    this.f21171s = 1;
                    Object first = l1.f(cVar, false, null, this, 3, null);
                    if (first == suspended) {
                        return suspended;
                    }
                    d2.d0 d0Var = (d2.d0) first;
                    d0Var.a();
                    if (this.f21174v != l1.f21150a) {
                        l1.p(this.f21173u, q1Var, null, new C0370a(this.f21174v, this.f21176x, d0Var, null), 2, null);
                    }
                    this.f21172t = q1Var;
                    this.f21170r = null;
                    this.f21171s = 2;
                    second = l1.t(cVar, null, this, 1, null);
                    if (second == suspended) {
                        return suspended;
                    }
                } else if (label == 1) {
                    q1Var = (oc.q1) this.f21170r;
                    cVar = (d2.c) this.f21172t;
                    y8.y.b(obj);
                    d2.d0 d0Var = (d2.d0) obj;
                    d0Var.a();
                    if (this.f21174v != l1.f21150a) {
                        l1.p(this.f21173u, q1Var, null, new C0370a(this.f21174v, this.f21176x, d0Var, null), 2, null);
                    }
                    this.f21172t = q1Var;
                    this.f21170r = null;
                    this.f21171s = 2;
                    second = l1.t(cVar, null, this, 1, null);
                    if (second == suspended) {
                        return suspended;
                    }
                } else if (label == 2) {
                    q1Var = (oc.q1) this.f21172t;
                    y8.y.b(obj);
                    second = obj;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                d2.d0 d0Var2 = (d2.d0) second;
                if (d0Var2 == null) {
                    l1.p(this.f21173u, q1Var, null, new b(this.f21176x, null), 2, null);
                } else {
                    d0Var2.a();
                    l1.p(this.f21173u, q1Var, null, new c(this.f21176x, null), 2, null);
                    l9.l lVar = this.f21175w;
                    if (lVar != null) {
                        lVar.m(q1.e.d(d0Var2.h()));
                    }
                }
                return y8.n0.f23721a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(d2.k0 k0Var, l9.q qVar, l9.l lVar, q0 q0Var, c9.e eVar) {
            super(2, eVar);
            this.f21166v = k0Var;
            this.f21167w = qVar;
            this.f21168x = lVar;
            this.f21169y = q0Var;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((e) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((oc.j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            e eVar2 = new e(this.f21166v, this.f21167w, this.f21168x, this.f21169y, eVar);
            eVar2.f21165u = obj;
            return eVar2;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f21164t;
            if (i10 == 0) {
                y8.y.b(obj);
                oc.j0 j0Var = (oc.j0) this.f21165u;
                d2.k0 k0Var = this.f21166v;
                a aVar = new a(j0Var, this.f21167w, this.f21168x, this.f21169y, null);
                this.f21164t = 1;
                if (d0.d(k0Var, aVar, this) == objF) {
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
    static final class f extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f21187t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f21188u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ d2.k0 f21189v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ l9.q f21190w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ l9.l f21191x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ l9.l f21192y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ l9.l f21193z;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends e9.k implements l9.p {
            final /* synthetic */ l9.l A;
            final /* synthetic */ q0 B;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            Object f21194r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            Object f21195s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            Object f21196t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f21197u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            private /* synthetic */ Object f21198v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ oc.j0 f21199w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ l9.q f21200x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            final /* synthetic */ l9.l f21201y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            final /* synthetic */ l9.l f21202z;

            /* JADX INFO: renamed from: w.l1$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class C0371a extends e9.m implements l9.p {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                int f21203t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                final /* synthetic */ l9.q f21204u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                final /* synthetic */ q0 f21205v;

                /* JADX INFO: renamed from: w, reason: collision with root package name */
                final /* synthetic */ d2.d0 f21206w;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0371a(l9.q qVar, q0 q0Var, d2.d0 d0Var, c9.e eVar) {
                    super(2, eVar);
                    this.f21204u = qVar;
                    this.f21205v = q0Var;
                    this.f21206w = d0Var;
                }

                /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
                public final Object D(oc.j0 j0Var, c9.e eVar) {
                    return ((C0371a) a(j0Var, eVar)).z(y8.n0.f23721a);
                }

                @Override // l9.p
                public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                    return D((oc.j0) obj, (c9.e) obj2);
                }

                @Override // e9.a
                public final c9.e a(Object obj, c9.e eVar) {
                    return new C0371a(this.f21204u, this.f21205v, this.f21206w, eVar);
                }

                @Override // e9.a
                public final Object z(Object obj) {
                    Object objF = d9.b.f();
                    int i10 = this.f21203t;
                    if (i10 == 0) {
                        y8.y.b(obj);
                        l9.q qVar = this.f21204u;
                        q0 q0Var = this.f21205v;
                        q1.e eVarD = q1.e.d(this.f21206w.h());
                        this.f21203t = 1;
                        if (qVar.l(q0Var, eVarD, this) == objF) {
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
            static final class b extends e9.m implements l9.p {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                int f21207t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                final /* synthetic */ q0 f21208u;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(q0 q0Var, c9.e eVar) {
                    super(2, eVar);
                    this.f21208u = q0Var;
                }

                /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
                public final Object D(oc.j0 j0Var, c9.e eVar) {
                    return ((b) a(j0Var, eVar)).z(y8.n0.f23721a);
                }

                @Override // l9.p
                public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                    return D((oc.j0) obj, (c9.e) obj2);
                }

                @Override // e9.a
                public final c9.e a(Object obj, c9.e eVar) {
                    return new b(this.f21208u, eVar);
                }

                @Override // e9.a
                public final Object z(Object obj) {
                    d9.b.f();
                    if (this.f21207t != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(obj);
                    this.f21208u.h();
                    return y8.n0.f23721a;
                }
            }

            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class c extends e9.m implements l9.p {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                int f21209t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                final /* synthetic */ q0 f21210u;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(q0 q0Var, c9.e eVar) {
                    super(2, eVar);
                    this.f21210u = q0Var;
                }

                /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
                public final Object D(oc.j0 j0Var, c9.e eVar) {
                    return ((c) a(j0Var, eVar)).z(y8.n0.f23721a);
                }

                @Override // l9.p
                public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                    return D((oc.j0) obj, (c9.e) obj2);
                }

                @Override // e9.a
                public final c9.e a(Object obj, c9.e eVar) {
                    return new c(this.f21210u, eVar);
                }

                @Override // e9.a
                public final Object z(Object obj) {
                    d9.b.f();
                    if (this.f21209t != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(obj);
                    this.f21210u.f();
                    return y8.n0.f23721a;
                }
            }

            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class d extends e9.m implements l9.p {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                int f21211t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                final /* synthetic */ q0 f21212u;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                d(q0 q0Var, c9.e eVar) {
                    super(2, eVar);
                    this.f21212u = q0Var;
                }

                /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
                public final Object D(oc.j0 j0Var, c9.e eVar) {
                    return ((d) a(j0Var, eVar)).z(y8.n0.f23721a);
                }

                @Override // l9.p
                public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                    return D((oc.j0) obj, (c9.e) obj2);
                }

                @Override // e9.a
                public final c9.e a(Object obj, c9.e eVar) {
                    return new d(this.f21212u, eVar);
                }

                @Override // e9.a
                public final Object z(Object obj) {
                    d9.b.f();
                    if (this.f21211t != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(obj);
                    this.f21212u.h();
                    return y8.n0.f23721a;
                }
            }

            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class e extends e9.m implements l9.p {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                int f21213t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                final /* synthetic */ oc.q1 f21214u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                final /* synthetic */ q0 f21215v;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                e(oc.q1 q1Var, q0 q0Var, c9.e eVar) {
                    super(2, eVar);
                    this.f21214u = q1Var;
                    this.f21215v = q0Var;
                }

                /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
                public final Object D(oc.j0 j0Var, c9.e eVar) {
                    return ((e) a(j0Var, eVar)).z(y8.n0.f23721a);
                }

                @Override // l9.p
                public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                    return D((oc.j0) obj, (c9.e) obj2);
                }

                @Override // e9.a
                public final c9.e a(Object obj, c9.e eVar) {
                    return new e(this.f21214u, this.f21215v, eVar);
                }

                /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
                
                    if (r5.o(r4) == r0) goto L15;
                 */
                @Override // e9.a
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object z(Object obj) {
                    Object suspended = d9.b.f();
                    int label = this.f21213t;
                    if (label == 0) {
                        y8.y.b(obj);
                        this.f21213t = 1;
                        obj = this.f21214u.X(this);
                        if (obj == suspended) {
                            return suspended;
                        }
                    } else if (label == 1) {
                        y8.y.b(obj);
                    } else if (label == 2) {
                        y8.y.b(obj);
                        return y8.n0.f23721a;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    this.f21213t = 2;
                    obj = this.f21215v.o(this);
                    if (obj == suspended) {
                        return suspended;
                    }
                    return y8.n0.f23721a;
                }
            }

            /* JADX INFO: renamed from: w.l1$f$a$f, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class C0372f extends e9.m implements l9.p {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                int f21216t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                final /* synthetic */ l9.q f21217u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                final /* synthetic */ q0 f21218v;

                /* JADX INFO: renamed from: w, reason: collision with root package name */
                final /* synthetic */ d2.d0 f21219w;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0372f(l9.q qVar, q0 q0Var, d2.d0 d0Var, c9.e eVar) {
                    super(2, eVar);
                    this.f21217u = qVar;
                    this.f21218v = q0Var;
                    this.f21219w = d0Var;
                }

                /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
                public final Object D(oc.j0 j0Var, c9.e eVar) {
                    return ((C0372f) a(j0Var, eVar)).z(y8.n0.f23721a);
                }

                @Override // l9.p
                public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                    return D((oc.j0) obj, (c9.e) obj2);
                }

                @Override // e9.a
                public final c9.e a(Object obj, c9.e eVar) {
                    return new C0372f(this.f21217u, this.f21218v, this.f21219w, eVar);
                }

                @Override // e9.a
                public final Object z(Object obj) {
                    Object objF = d9.b.f();
                    int i10 = this.f21216t;
                    if (i10 == 0) {
                        y8.y.b(obj);
                        l9.q qVar = this.f21217u;
                        q0 q0Var = this.f21218v;
                        q1.e eVarD = q1.e.d(this.f21219w.h());
                        this.f21216t = 1;
                        if (qVar.l(q0Var, eVarD, this) == objF) {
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
            static final class g extends e9.m implements l9.p {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                int f21220t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                final /* synthetic */ q0 f21221u;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                g(q0 q0Var, c9.e eVar) {
                    super(2, eVar);
                    this.f21221u = q0Var;
                }

                /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
                public final Object D(oc.j0 j0Var, c9.e eVar) {
                    return ((g) a(j0Var, eVar)).z(y8.n0.f23721a);
                }

                @Override // l9.p
                public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                    return D((oc.j0) obj, (c9.e) obj2);
                }

                @Override // e9.a
                public final c9.e a(Object obj, c9.e eVar) {
                    return new g(this.f21221u, eVar);
                }

                @Override // e9.a
                public final Object z(Object obj) {
                    d9.b.f();
                    if (this.f21220t != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(obj);
                    this.f21221u.h();
                    return y8.n0.f23721a;
                }
            }

            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class h extends e9.m implements l9.p {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                int f21222t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                final /* synthetic */ q0 f21223u;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                h(q0 q0Var, c9.e eVar) {
                    super(2, eVar);
                    this.f21223u = q0Var;
                }

                /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
                public final Object D(oc.j0 j0Var, c9.e eVar) {
                    return ((h) a(j0Var, eVar)).z(y8.n0.f23721a);
                }

                @Override // l9.p
                public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                    return D((oc.j0) obj, (c9.e) obj2);
                }

                @Override // e9.a
                public final c9.e a(Object obj, c9.e eVar) {
                    return new h(this.f21223u, eVar);
                }

                @Override // e9.a
                public final Object z(Object obj) {
                    d9.b.f();
                    if (this.f21222t != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(obj);
                    this.f21223u.f();
                    return y8.n0.f23721a;
                }
            }

            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class i extends e9.m implements l9.p {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                int f21224t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                final /* synthetic */ q0 f21225u;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                i(q0 q0Var, c9.e eVar) {
                    super(2, eVar);
                    this.f21225u = q0Var;
                }

                /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
                public final Object D(oc.j0 j0Var, c9.e eVar) {
                    return ((i) a(j0Var, eVar)).z(y8.n0.f23721a);
                }

                @Override // l9.p
                public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                    return D((oc.j0) obj, (c9.e) obj2);
                }

                @Override // e9.a
                public final c9.e a(Object obj, c9.e eVar) {
                    return new i(this.f21225u, eVar);
                }

                @Override // e9.a
                public final Object z(Object obj) {
                    Object objF = d9.b.f();
                    int i10 = this.f21224t;
                    if (i10 == 0) {
                        y8.y.b(obj);
                        q0 q0Var = this.f21225u;
                        this.f21224t = 1;
                        if (q0Var.o(this) == objF) {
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
            static final class j extends e9.m implements l9.p {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                int f21226t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                final /* synthetic */ q0 f21227u;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                j(q0 q0Var, c9.e eVar) {
                    super(2, eVar);
                    this.f21227u = q0Var;
                }

                /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
                public final Object D(oc.j0 j0Var, c9.e eVar) {
                    return ((j) a(j0Var, eVar)).z(y8.n0.f23721a);
                }

                @Override // l9.p
                public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                    return D((oc.j0) obj, (c9.e) obj2);
                }

                @Override // e9.a
                public final c9.e a(Object obj, c9.e eVar) {
                    return new j(this.f21227u, eVar);
                }

                @Override // e9.a
                public final Object z(Object obj) {
                    d9.b.f();
                    if (this.f21226t != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(obj);
                    this.f21227u.h();
                    return y8.n0.f23721a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(oc.j0 j0Var, l9.q qVar, l9.l lVar, l9.l lVar2, l9.l lVar3, q0 q0Var, c9.e eVar) {
                super(2, eVar);
                this.f21199w = j0Var;
                this.f21200x = qVar;
                this.f21201y = lVar;
                this.f21202z = lVar2;
                this.A = lVar3;
                this.B = q0Var;
            }

            /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
            public final Object C(d2.c cVar, c9.e eVar) {
                return ((a) a(cVar, eVar)).z(y8.n0.f23721a);
            }

            @Override // l9.p
            public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                return C((d2.c) obj, (c9.e) obj2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                a aVar = new a(this.f21199w, this.f21200x, this.f21201y, this.f21202z, this.A, this.B, eVar);
                aVar.f21198v = obj;
                return aVar;
            }

            // Each saved state resumes at the matching Smali await boundary.
            @Override // e9.a
            public final Object z(Object obj) {
                Object suspended = d9.b.f();
                int state = this.f21197u;
                boolean resumed = true;
                d2.c cVar = null;
                d2.d0 previousD0 = null;
                d2.d0 updateD0 = null;
                oc.q1 q1Var = null;
                while (true) {
                    switch (state) {
                        case 0: {
                            y8.y.b(obj);
                            cVar = (d2.c) this.f21198v;
                            this.f21198v = cVar;
                            this.f21197u = 1;
                            obj = l1.f(cVar, false, null, this, 3, null);
                            if (obj == suspended) {
                                return suspended;
                            }
                            state = 1;
                            resumed = false;
                            continue;
                        }
                        case 1: {
                            cVar = (d2.c) this.f21198v;
                            if (resumed) {
                                y8.y.b(obj);
                            }
                            d2.d0 d0Var = (d2.d0) obj;
                            d0Var.a();
                            q1Var = oc.k.d(this.f21199w, null, l1.l(), new i(this.B, null), 1, null);
                            if (this.f21200x != l1.f21150a) {
                                l1.p(this.f21199w, q1Var, null, new C0371a(this.f21200x, this.B, d0Var, null), 2, null);
                            }
                            if (this.f21201y == null) {
                                this.f21198v = cVar;
                                this.f21194r = q1Var;
                                this.f21197u = 2;
                                obj = l1.t(cVar, null, this, 1, null);
                                if (obj == suspended) {
                                    return suspended;
                                }
                                state = 2;
                                resumed = false;
                                continue;
                            }
                            this.f21198v = cVar;
                            this.f21194r = d0Var;
                            this.f21195s = q1Var;
                            this.f21197u = 3;
                            obj = l1.r(cVar, null, this, 1, null);
                            if (obj == suspended) {
                                return suspended;
                            }
                            state = 3;
                            resumed = false;
                            continue;
                        }
                        case 2: {
                            q1Var = (oc.q1) this.f21194r;
                            cVar = (d2.c) this.f21198v;
                            if (resumed) {
                                y8.y.b(obj);
                            }
                            updateD0 = (d2.d0) obj;
                            state = 9;
                            resumed = false;
                            continue;
                        }
                        case 3: {
                            q1Var = (oc.q1) this.f21195s;
                            previousD0 = (d2.d0) this.f21194r;
                            cVar = (d2.c) this.f21198v;
                            if (resumed) {
                                y8.y.b(obj);
                            }
                            e0 event = (e0) obj;
                            if (m9.t.a(event, e0.c.f20990a)) {
                                this.f21201y.m(q1.e.d(previousD0.h()));
                                this.f21198v = q1Var;
                                this.f21194r = null;
                                this.f21195s = null;
                                this.f21197u = 4;
                                obj = l1.h(cVar, this);
                                if (obj == suspended) {
                                    return suspended;
                                }
                                state = 4;
                                resumed = false;
                                continue;
                            }
                            if (event instanceof e0.b) {
                                updateD0 = ((e0.b) event).a();
                            } else if (event instanceof e0.a) {
                                throw new y8.t();
                            } else {
                                updateD0 = null;
                            }
                            state = 9;
                            resumed = false;
                            continue;
                        }
                        case 4: {
                            q1Var = (oc.q1) this.f21198v;
                            if (resumed) {
                                y8.y.b(obj);
                            }
                            l1.p(this.f21199w, q1Var, null, new b(this.B, null), 2, null);
                            return y8.n0.f23721a;
                        }
                        case 5: {
                            cVar = (d2.c) this.f21198v;
                            previousD0 = (d2.d0) this.f21194r;
                            oc.q1 q1VarP = (oc.q1) this.f21195s;
                            if (resumed) {
                                y8.y.b(obj);
                            }
                            updateD0 = (d2.d0) obj;
                            if (updateD0 == null) {
                                l9.l lVar = this.A;
                                if (lVar != null) {
                                    lVar.m(q1.e.d(previousD0.h()));
                                }
                                return y8.n0.f23721a;
                            }
                            oc.q1 q1VarD2 = oc.k.d(this.f21199w, null, l1.l(), new e(q1VarP, this.B, null), 1, null);
                            if (this.f21200x != l1.f21150a) {
                                l1.p(this.f21199w, q1VarD2, null, new C0372f(this.f21200x, this.B, updateD0, null), 2, null);
                            }
                            if (this.f21201y == null) {
                                this.f21198v = q1VarD2;
                                this.f21194r = previousD0;
                                this.f21195s = null;
                                this.f21197u = 6;
                                obj = l1.t(cVar, null, this, 1, null);
                                if (obj == suspended) {
                                    return suspended;
                                }
                                state = 6;
                                resumed = false;
                                continue;
                            }
                            this.f21198v = cVar;
                            this.f21194r = q1VarD2;
                            this.f21195s = previousD0;
                            this.f21196t = updateD0;
                            this.f21197u = 7;
                            obj = l1.r(cVar, null, this, 1, null);
                            if (obj == suspended) {
                                return suspended;
                            }
                            state = 7;
                            resumed = false;
                            continue;
                        }
                        case 6: {
                            q1Var = (oc.q1) this.f21198v;
                            previousD0 = (d2.d0) this.f21194r;
                            if (resumed) {
                                y8.y.b(obj);
                            }
                            updateD0 = (d2.d0) obj;
                            if (updateD0 != null) {
                                updateD0.a();
                                l1.p(this.f21199w, q1Var, null, new g(this.B, null), 2, null);
                                this.f21202z.m(q1.e.d(updateD0.h()));
                            } else {
                                l1.p(this.f21199w, q1Var, null, new h(this.B, null), 2, null);
                                l9.l lVar = this.A;
                                if (lVar != null) {
                                    lVar.m(q1.e.d(previousD0.h()));
                                }
                            }
                            return y8.n0.f23721a;
                        }
                        case 7: {
                            cVar = (d2.c) this.f21198v;
                            q1Var = (oc.q1) this.f21194r;
                            previousD0 = (d2.d0) this.f21195s;
                            d2.d0 delayedD0 = (d2.d0) this.f21196t;
                            if (resumed) {
                                y8.y.b(obj);
                            }
                            e0 event = (e0) obj;
                            if (m9.t.a(event, e0.c.f20990a)) {
                                this.f21201y.m(q1.e.d(delayedD0.h()));
                                this.f21198v = q1Var;
                                this.f21194r = null;
                                this.f21195s = null;
                                this.f21196t = null;
                                this.f21197u = 8;
                                obj = l1.h(cVar, this);
                                if (obj == suspended) {
                                    return suspended;
                                }
                                state = 8;
                                resumed = false;
                                continue;
                            }
                            if (event instanceof e0.b) {
                                updateD0 = ((e0.b) event).a();
                            } else if (event instanceof e0.a) {
                                throw new y8.t();
                            } else {
                                updateD0 = null;
                            }
                            if (updateD0 != null) {
                                updateD0.a();
                                l1.p(this.f21199w, q1Var, null, new g(this.B, null), 2, null);
                                this.f21202z.m(q1.e.d(updateD0.h()));
                            } else {
                                l1.p(this.f21199w, q1Var, null, new h(this.B, null), 2, null);
                                l9.l lVar = this.A;
                                if (lVar != null) {
                                    lVar.m(q1.e.d(previousD0.h()));
                                }
                            }
                            return y8.n0.f23721a;
                        }
                        case 8: {
                            q1Var = (oc.q1) this.f21198v;
                            if (resumed) {
                                y8.y.b(obj);
                            }
                            l1.p(this.f21199w, q1Var, null, new j(this.B, null), 2, null);
                            return y8.n0.f23721a;
                        }
                        case 9: {
                            oc.q1 q1VarP;
                            if (updateD0 == null) {
                                q1VarP = l1.p(this.f21199w, q1Var, null, new c(this.B, null), 2, null);
                            } else {
                                updateD0.a();
                                q1VarP = l1.p(this.f21199w, q1Var, null, new d(this.B, null), 2, null);
                            }
                            if (updateD0 != null) {
                                if (this.f21202z != null) {
                                    this.f21198v = cVar;
                                    this.f21194r = updateD0;
                                    this.f21195s = q1VarP;
                                    this.f21197u = 5;
                                    obj = l1.g(cVar, updateD0, this);
                                    if (obj == suspended) {
                                        return suspended;
                                    }
                                    state = 5;
                                    resumed = false;
                                    continue;
                                }
                                l9.l lVar = this.A;
                                if (lVar != null) {
                                    lVar.m(q1.e.d(updateD0.h()));
                                }
                            }
                            return y8.n0.f23721a;
                        }
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(d2.k0 k0Var, l9.q qVar, l9.l lVar, l9.l lVar2, l9.l lVar3, c9.e eVar) {
            super(2, eVar);
            this.f21189v = k0Var;
            this.f21190w = qVar;
            this.f21191x = lVar;
            this.f21192y = lVar2;
            this.f21193z = lVar3;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((f) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((oc.j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            f fVar = new f(this.f21189v, this.f21190w, this.f21191x, this.f21192y, this.f21193z, eVar);
            fVar.f21188u = obj;
            return fVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f21187t;
            if (i10 == 0) {
                y8.y.b(obj);
                oc.j0 j0Var = (oc.j0) this.f21188u;
                q0 q0Var = new q0(this.f21189v);
                d2.k0 k0Var = this.f21189v;
                a aVar = new a(j0Var, this.f21190w, this.f21191x, this.f21192y, this.f21193z, q0Var, null);
                this.f21187t = 1;
                if (d0.d(k0Var, aVar, this) == objF) {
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
    static final class g extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f21228t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f21229u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ oc.q1 f21230v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ l9.p f21231w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(oc.q1 q1Var, l9.p pVar, c9.e eVar) {
            super(2, eVar);
            this.f21230v = q1Var;
            this.f21231w = pVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((g) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((oc.j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            g gVar = new g(this.f21230v, this.f21231w, eVar);
            gVar.f21229u = obj;
            return gVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0046, code lost:
        
            if (r5.u(r1, r4) == r0) goto L17;
         */
        @Override // e9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object z(Object obj) {
            Object suspended = d9.b.f();
            int label = this.f21228t;
            oc.j0 j0Var;
            if (label == 0) {
                y8.y.b(obj);
                j0Var = (oc.j0) this.f21229u;
                if (u.c0.f19717c) {
                    oc.q1 q1Var = this.f21230v;
                    this.f21229u = j0Var;
                    this.f21228t = 1;
                    obj = q1Var.X(this);
                    if (obj == suspended) {
                        return suspended;
                    }
                }
            } else if (label == 1) {
                j0Var = (oc.j0) this.f21229u;
                y8.y.b(obj);
            } else if (label == 2) {
                y8.y.b(obj);
                return y8.n0.f23721a;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l9.p pVar = this.f21231w;
            this.f21229u = null;
            this.f21228t = 2;
            obj = pVar.u(j0Var, this);
            if (obj == suspended) {
                return suspended;
            }
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class h extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f21232s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f21233t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f21234u;

        h(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f21233t = obj;
            this.f21234u |= IntCompanionObject.MIN_VALUE;
            return l1.q(null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class i extends e9.k implements l9.p {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f21235r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private /* synthetic */ Object f21236s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ d2.t f21237t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ m9.o0 f21238u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(d2.t tVar, m9.o0 o0Var, c9.e eVar) {
            super(2, eVar);
            this.f21237t = tVar;
            this.f21238u = o0Var;
        }

        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object C(d2.c cVar, c9.e eVar) {
            return ((i) a(cVar, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return C((d2.c) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            i iVar = new i(this.f21237t, this.f21238u, eVar);
            iVar.f21236s = obj;
            return iVar;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x004c  */
        /* JADX WARN: Code duplicated, block: B:21:0x005e  */
        /* JADX WARN: Code duplicated, block: B:22:0x0066  */
        /* JADX WARN: Code duplicated, block: B:26:0x007d  */
        /* JADX WARN: Code duplicated, block: B:41:0x00c9 A[LOOP:1: B:16:0x004a->B:41:0x00c9, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:47:0x00cd A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:48:0x0058 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:50:0x008f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00a0 -> B:34:0x00a3). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // e9.a
        public final java.lang.Object z(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 227
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: w.l1.i.z(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class j extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f21239s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f21240t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f21241u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f21242v;

        j(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f21241u = obj;
            this.f21242v |= IntCompanionObject.MIN_VALUE;
            return l1.s(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0050 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x005c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x004e -> B:18:0x0051). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object e(d2.c r7, boolean r8, d2.t r9, c9.e r10) {
        /*
            boolean r0 = r10 instanceof w.l1.b
            if (r0 == 0) goto L13
            r0 = r10
            w.l1$b r0 = (w.l1.b) r0
            int r1 = r0.f21156w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f21156w = r1
            goto L18
        L13:
            w.l1$b r0 = new w.l1$b
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f21155v
            java.lang.Object r1 = d9.b.f()
            int r2 = r0.f21156w
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            boolean r7 = r0.f21154u
            java.lang.Object r8 = r0.f21153t
            d2.t r8 = (d2.t) r8
            java.lang.Object r9 = r0.f21152s
            d2.c r9 = (d2.c) r9
            y8.y.b(r10)
            r6 = r8
            r8 = r7
            r7 = r9
            r9 = r6
            goto L51
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3f:
            y8.y.b(r10)
        L42:
            r0.f21152s = r7
            r0.f21153t = r9
            r0.f21154u = r8
            r0.f21156w = r3
            java.lang.Object r10 = r7.j1(r9, r0)
            if (r10 != r1) goto L51
            return r1
        L51:
            d2.r r10 = (d2.r) r10
            r2 = 2
            r4 = 0
            r5 = 0
            boolean r2 = n(r10, r8, r5, r2, r4)
            if (r2 == 0) goto L42
            java.util.List r7 = r10.c()
            java.lang.Object r7 = r7.get(r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: w.l1.e(d2.c, boolean, d2.t, c9.e):java.lang.Object");
    }

    public static /* synthetic */ Object f(d2.c cVar, boolean z10, d2.t tVar, c9.e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            tVar = d2.t.Main;
        }
        return e(cVar, z10, tVar, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object g(d2.c cVar, d2.d0 d0Var, c9.e eVar) {
        return cVar.o0(cVar.getViewConfiguration().a(), new c(d0Var, null), eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0043 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0052 A[LOOP:0: B:19:0x0050->B:20:0x0052, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x0068  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075 A[LOOP:1: B:22:0x0066->B:26:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0038 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0041 -> B:18:0x0044). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x0068
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object h(d2.c r8, c9.e r9) {
        /*
            boolean r0 = r9 instanceof w.l1.d
            if (r0 == 0) goto L13
            r0 = r9
            w.l1$d r0 = (w.l1.d) r0
            int r1 = r0.f21163u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f21163u = r1
            goto L18
        L13:
            w.l1$d r0 = new w.l1$d
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f21162t
            java.lang.Object r1 = d9.b.f()
            int r2 = r0.f21163u
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r8 = r0.f21161s
            d2.c r8 = (d2.c) r8
            y8.y.b(r9)
            goto L44
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L35:
            y8.y.b(r9)
        L38:
            r0.f21161s = r8
            r0.f21163u = r3
            r9 = 0
            java.lang.Object r9 = d2.b.a(r8, r9, r0, r3, r9)
            if (r9 != r1) goto L44
            return r1
        L44:
            d2.r r9 = (d2.r) r9
            java.util.List r2 = r9.c()
            int r4 = r2.size()
            r5 = 0
            r6 = 0
        L50:
            if (r6 >= r4) goto L5e
            java.lang.Object r7 = r2.get(r6)
            d2.d0 r7 = (d2.d0) r7
            r7.a()
            int r6 = r6 + 1
            goto L50
        L5e:
            java.util.List r9 = r9.c()
            int r2 = r9.size()
        L66:
            if (r5 >= r2) goto L78
            java.lang.Object r4 = r9.get(r5)
            d2.d0 r4 = (d2.d0) r4
            boolean r4 = r4.i()
            if (r4 == 0) goto L75
            goto L38
        L75:
            int r5 = r5 + 1
            goto L66
        L78:
            y8.n0 r8 = y8.n0.f23721a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: w.l1.h(d2.c, c9.e):java.lang.Object");
    }

    public static final Object i(d2.k0 k0Var, l9.q qVar, l9.l lVar, c9.e eVar) {
        Object objF = oc.k0.f(new e(k0Var, qVar, lVar, new q0(k0Var), null), eVar);
        return objF == d9.b.f() ? objF : y8.n0.f23721a;
    }

    public static final Object j(d2.k0 k0Var, l9.l lVar, l9.l lVar2, l9.q qVar, l9.l lVar3, c9.e eVar) {
        Object objF = oc.k0.f(new f(k0Var, qVar, lVar2, lVar, lVar3, null), eVar);
        return objF == d9.b.f() ? objF : y8.n0.f23721a;
    }

    public static /* synthetic */ Object k(d2.k0 k0Var, l9.l lVar, l9.l lVar2, l9.q qVar, l9.l lVar3, c9.e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lVar = null;
        }
        if ((i10 & 2) != 0) {
            lVar2 = null;
        }
        if ((i10 & 4) != 0) {
            qVar = f21150a;
        }
        if ((i10 & 8) != 0) {
            lVar3 = null;
        }
        return j(k0Var, lVar, lVar2, qVar, lVar3, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final oc.l0 l() {
        return u.c0.f19717c ? oc.l0.UNDISPATCHED : oc.l0.DEFAULT;
    }

    public static final boolean m(d2.r rVar, boolean z10, boolean z11) {
        if (z11) {
            List listC = rVar.c();
            int size = listC.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    if (d2.w.b(rVar.b())) {
                        break;
                    }
                    return false;
                }
                if (!d2.m0.g(((d2.d0) listC.get(i10)).n(), d2.m0.f9120a.b())) {
                    break;
                }
                i10++;
            }
        }
        List listC2 = rVar.c();
        int size2 = listC2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            d2.d0 d0Var = (d2.d0) listC2.get(i11);
            if (!(z10 ? d2.s.a(d0Var) : d2.s.b(d0Var))) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean n(d2.r rVar, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z11 = m1.a();
        }
        return m(rVar, z10, z11);
    }

    private static final oc.q1 o(oc.j0 j0Var, oc.q1 q1Var, oc.l0 l0Var, l9.p pVar) {
        return oc.k.d(j0Var, null, l0Var, new g(q1Var, pVar, null), 1, null);
    }

    static /* synthetic */ oc.q1 p(oc.j0 j0Var, oc.q1 q1Var, oc.l0 l0Var, l9.p pVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            l0Var = l();
        }
        return o(j0Var, q1Var, l0Var, pVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object q(d2.c cVar, d2.t tVar, c9.e eVar) {
        h hVar;
        m9.o0 o0Var;
        if (eVar instanceof h) {
            hVar = (h) eVar;
            int i10 = hVar.f21234u;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                hVar.f21234u = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                hVar = new h(eVar);
            }
        } else {
            hVar = new h(eVar);
        }
        Object obj = hVar.f21233t;
        Object objF = d9.b.f();
        int i11 = hVar.f21234u;
        try {
            if (i11 == 0) {
                y8.y.b(obj);
                m9.o0 o0Var2 = new m9.o0();
                o0Var2.f14422p = e0.a.f20988a;
                long jC = cVar.getViewConfiguration().c();
                l9.p iVar = new i(tVar, o0Var2, null);
                hVar.f21232s = o0Var2;
                hVar.f21234u = 1;
                if (cVar.Q0(jC, iVar, hVar) == objF) {
                    return objF;
                }
                o0Var = o0Var2;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o0Var = (m9.o0) hVar.f21232s;
                y8.y.b(obj);
            }
            return o0Var.f14422p;
        } catch (d2.u unused) {
            return e0.c.f20990a;
        }
    }

    public static /* synthetic */ Object r(d2.c cVar, d2.t tVar, c9.e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            tVar = d2.t.Main;
        }
        return q(cVar, tVar, eVar);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0095  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e3 A[LOOP:1: B:23:0x007c->B:45:0x00e3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x008a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00b3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00c0 -> B:13:0x0037). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object s(d2.c r17, d2.t r18, c9.e r19) {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w.l1.s(d2.c, d2.t, c9.e):java.lang.Object");
    }

    public static /* synthetic */ Object t(d2.c cVar, d2.t tVar, c9.e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            tVar = d2.t.Main;
        }
        return s(cVar, tVar, eVar);
    }
}
