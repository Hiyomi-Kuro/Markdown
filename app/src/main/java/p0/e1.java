package p0;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.t4;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e1 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f15503s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f15504t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f15505u;

        a(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f15504t = obj;
            this.f15505u |= IntCompanionObject.MIN_VALUE;
            return e1.h(null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f15506s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f15507t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f15508u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f15509v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f15510w;

        b(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f15509v = obj;
            this.f15510w |= IntCompanionObject.MIN_VALUE;
            return e1.k(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f15511a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d0.e2 f15512b;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends e9.k implements l9.p {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            int f15513r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private /* synthetic */ Object f15514s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ p f15515t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ l f15516u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ d0.e2 f15517v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(p pVar, l lVar, d0.e2 e2Var, c9.e eVar) {
                super(2, eVar);
                this.f15515t = pVar;
                this.f15516u = lVar;
                this.f15517v = e2Var;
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
                a aVar = new a(this.f15515t, this.f15516u, this.f15517v, eVar);
                aVar.f15514s = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:26:0x0074, code lost:
            
                if (p0.e1.k(r1, r2, r4, r10, r9) == r0) goto L32;
             */
            /* JADX WARN: Code restructure failed: missing block: B:31:0x0087, code lost:
            
                if (p0.e1.o(r1, r3, r10, r9) == r0) goto L32;
             */
            @Override // e9.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object z(Object obj) {
                Object suspended = d9.b.f();
                d2.c pointer;
                int state = this.f15513r;
                if (state == 2 || state == 3) { y8.y.b(obj); return y8.n0.f23721a; }
                if (state == 0) {
                    y8.y.b(obj);
                    pointer = (d2.c) this.f15514s;
                    this.f15514s = pointer; this.f15513r = 1;
                    obj = e1.h(pointer, this);
                    if (obj == suspended) return suspended;
                } else if (state == 1) {
                    pointer = (d2.c) this.f15514s; y8.y.b(obj);
                } else throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                d2.r event = (d2.r) obj;
                boolean handled = e1.j(event);
                if (handled && d2.w.b(event.b())) {
                    List changes = event.c();
                    int i = 0;
                    while (i < changes.size() && !((d2.d0) changes.get(i)).p()) i++;
                    if (i == changes.size()) {
                        this.f15514s = null; this.f15513r = 2;
                        obj = e1.k(pointer, this.f15515t, this.f15516u, event, this);
                        return obj == suspended ? suspended : y8.n0.f23721a;
                    }
                }
                if (!handled) {
                    this.f15514s = null; this.f15513r = 3;
                    obj = e1.o(pointer, this.f15517v, event, this);
                    if (obj == suspended) return suspended;
                }
                return y8.n0.f23721a;
            }
        }

        c(p pVar, d0.e2 e2Var) {
            this.f15511a = pVar;
            this.f15512b = e2Var;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(d2.k0 k0Var, c9.e eVar) {
            Object objD = migration.probe.alias.__NativeAliasP0RootW.d(k0Var, new a(this.f15511a, new l(k0Var.getViewConfiguration()), this.f15512b, null), eVar);
            return objD == d9.b.f() ? objD : y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f15518s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f15519t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f15520u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f15521v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f15522w;

        d(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f15521v = obj;
            this.f15522w |= IntCompanionObject.MIN_VALUE;
            return e1.o(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l9.l f15523a;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends e9.k implements l9.p {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            int f15524r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private /* synthetic */ Object f15525s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ l9.l f15526t;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(l9.l lVar, c9.e eVar) {
                super(2, eVar);
                this.f15526t = lVar;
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
                a aVar = new a(this.f15526t, eVar);
                aVar.f15525s = obj;
                return aVar;
            }

            /* JADX WARN: Code duplicated, block: B:11:0x002f A[RETURN] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002d -> B:12:0x0030). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x002f
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // e9.a
            public final java.lang.Object z(java.lang.Object r5) {
                /*
                    r4 = this;
                    java.lang.Object r0 = d9.b.f()
                    int r1 = r4.f15524r
                    r2 = 1
                    if (r1 == 0) goto L1b
                    if (r1 != r2) goto L13
                    java.lang.Object r1 = r4.f15525s
                    d2.c r1 = (d2.c) r1
                    y8.y.b(r5)
                    goto L30
                L13:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r0)
                    throw r5
                L1b:
                    y8.y.b(r5)
                    java.lang.Object r5 = r4.f15525s
                    d2.c r5 = (d2.c) r5
                    r1 = r5
                L23:
                    d2.t r5 = d2.t.Initial
                    r4.f15525s = r1
                    r4.f15524r = r2
                    java.lang.Object r5 = r1.j1(r5, r4)
                    if (r5 != r0) goto L30
                    return r0
                L30:
                    d2.r r5 = (d2.r) r5
                    l9.l r3 = r4.f15526t
                    boolean r5 = p0.e1.j(r5)
                    r5 = r5 ^ r2
                    java.lang.Boolean r5 = e9.b.a(r5)
                    r3.m(r5)
                    goto L23
                */
                throw new UnsupportedOperationException("Method not decompiled: p0.e1.e.a.z(java.lang.Object):java.lang.Object");
            }
        }

        e(l9.l lVar) {
            this.f15523a = lVar;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(d2.k0 k0Var, c9.e eVar) {
            Object objD0 = k0Var.d0(new a(this.f15523a, null), eVar);
            return objD0 == d9.b.f() ? objD0 : y8.n0.f23721a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0052  */
    /* JADX WARN: Code duplicated, block: B:23:0x005f A[LOOP:0: B:19:0x0050->B:23:0x005f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0038 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0042 -> B:18:0x0045). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object h(d2.c r7, c9.e r8) {
        /*
            boolean r0 = r8 instanceof p0.e1.a
            if (r0 == 0) goto L13
            r0 = r8
            p0.e1$a r0 = (p0.e1.a) r0
            int r1 = r0.f15505u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15505u = r1
            goto L18
        L13:
            p0.e1$a r0 = new p0.e1$a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f15504t
            java.lang.Object r1 = d9.b.f()
            int r2 = r0.f15505u
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r7 = r0.f15503s
            d2.c r7 = (d2.c) r7
            y8.y.b(r8)
            goto L45
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            y8.y.b(r8)
        L38:
            d2.t r8 = d2.t.Main
            r0.f15503s = r7
            r0.f15505u = r3
            java.lang.Object r8 = r7.j1(r8, r0)
            if (r8 != r1) goto L45
            return r1
        L45:
            d2.r r8 = (d2.r) r8
            java.util.List r2 = r8.c()
            int r4 = r2.size()
            r5 = 0
        L50:
            if (r5 >= r4) goto L62
            java.lang.Object r6 = r2.get(r5)
            d2.d0 r6 = (d2.d0) r6
            boolean r6 = d2.s.b(r6)
            if (r6 != 0) goto L5f
            goto L38
        L5f:
            int r5 = r5 + 1
            goto L50
        L62:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.e1.h(d2.c, c9.e):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(t4 t4Var, d2.d0 d0Var, d2.d0 d0Var2) {
        return q1.e.k(q1.e.p(d0Var.h(), d0Var2.h())) < migration.probe.alias.__NativeAliasP0RootW.n(t4Var, d0Var.n());
    }

    public static final boolean j(d2.r rVar) {
        List listC = rVar.c();
        int size = listC.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!d2.m0.g(((d2.d0) listC.get(i10)).n(), d2.m0.f9120a.b())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:50:0x0124  */
    /* JADX WARN: Code duplicated, block: B:52:0x0130  */
    /* JADX WARN: Code duplicated, block: B:59:0x0133 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0082, code lost:
    
        if (r13 == r1) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object k(d2.c cVar, p pVar, l lVar, d2.r rVar, c9.e eVar) {
        b bVar;
        final __NativeAlias_x0_f187ce x0VarL;
        d2.c cVar2;
        m9.k0 k0Var;
        List listC;
        int size;
        d2.d0 d0Var;
        if (eVar instanceof b) {
            bVar = (b) eVar;
            int i10 = bVar.f15510w;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                bVar.f15510w = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                bVar = new b(eVar);
            }
        } else {
            bVar = new b(eVar);
        }
        Object objL = bVar.f15509v;
        Object objF = d9.b.f();
        int i11 = bVar.f15510w;
        int i12 = 0;
        if (i11 == 0) {
            y8.y.b(objL);
            lVar.d(rVar);
            d2.d0 d0Var2 = (d2.d0) rVar.c().get(0);
            if (!i3.G(rVar)) {
                int iA = lVar.a();
                if (iA != 1) {
                    x0VarL = iA != 2 ? __NativeAlias_x0_f187ce.f15747a.m() : __NativeAlias_x0_f187ce.f15747a.n();
                } else {
                    x0VarL = __NativeAlias_x0_f187ce.f15747a.l();
                }
                if (pVar.b(d0Var2.h(), x0VarL, lVar.a())) {
                    final m9.k0 k0Var2 = new m9.k0();
                    k0Var2.f14416p = !m9.t.a(x0VarL, __NativeAlias_x0_f187ce.f15747a.l());
                    long jF = d0Var2.f();
                    final p captured = pVar;
                    l9.l lVar2 = new l9.l() { // from class: p0.d1
                        @Override // l9.l
                        public final Object m(Object obj) {
                            return e1.m(captured, x0VarL, k0Var2, (d2.d0) obj);
                        }
                    };
                    bVar.f15506s = cVar;
                    bVar.f15507t = pVar;
                    bVar.f15508u = k0Var2;
                    bVar.f15510w = 2;
                    objL = migration.probe.alias.__NativeAliasP0RootW.l(cVar, jF, lVar2, bVar);
                    if (objL != objF) {
                        cVar2 = cVar;
                        k0Var = k0Var2;
                        if (((Boolean) objL).booleanValue()) {
                            listC = cVar2.V().c();
                            size = listC.size();
                            while (i12 < size) {
                                d0Var = (d2.d0) listC.get(i12);
                                if (d2.s.c(d0Var)) {
                                    d0Var.a();
                                }
                                i12++;
                            }
                        }
                        pVar.d();
                    }
                    return objF;
                }
            } else if (pVar.e(d0Var2.h())) {
                long jF2 = d0Var2.f();
                final p captured = pVar;
                l9.l lVar3 = new l9.l() { // from class: p0.c1
                    @Override // l9.l
                    public final Object m(Object obj) {
                        return e1.l(captured, (d2.d0) obj);
                    }
                };
                bVar.f15506s = cVar;
                bVar.f15507t = pVar;
                bVar.f15510w = 1;
                objL = migration.probe.alias.__NativeAliasP0RootW.l(cVar, jF2, lVar3, bVar);
            }
        } else if (i11 == 1) {
            pVar = (p) bVar.f15507t;
            cVar = (d2.c) bVar.f15506s;
            y8.y.b(objL);
            if (((Boolean) objL).booleanValue()) {
                List listC2 = cVar.V().c();
                int size2 = listC2.size();
                while (i12 < size2) {
                    d2.d0 d0Var3 = (d2.d0) listC2.get(i12);
                    if (d2.s.c(d0Var3)) {
                        d0Var3.a();
                    }
                    i12++;
                }
            }
            pVar.d();
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            k0Var = (m9.k0) bVar.f15508u;
            pVar = (p) bVar.f15507t;
            cVar2 = (d2.c) bVar.f15506s;
            y8.y.b(objL);
            if (((Boolean) objL).booleanValue() && k0Var.f14416p) {
                listC = cVar2.V().c();
                size = listC.size();
                while (i12 < size) {
                    d0Var = (d2.d0) listC.get(i12);
                    if (d2.s.c(d0Var)) {
                        d0Var.a();
                    }
                    i12++;
                }
            }
            pVar.d();
        }
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 l(p pVar, d2.d0 d0Var) {
        if (pVar.a(d0Var.h())) {
            d0Var.a();
        }
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 m(p pVar, __NativeAlias_x0_f187ce x0Var, m9.k0 k0Var, d2.d0 d0Var) {
        if (pVar.c(d0Var.h(), x0Var)) {
            d0Var.a();
            k0Var.f14416p = true;
        }
        return y8.n0.f23721a;
    }

    public static final k1.n n(k1.n nVar, p pVar, d0.e2 e2Var) {
        return d2.q0.d(nVar, pVar, e2Var, new c(pVar, e2Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009e, code lost:
    
        if (r11 == r1) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object o(d2.c pointer, d0.e2 gesture, d2.r event, c9.e continuation) {
        d state;
        if (continuation instanceof d && ((((d) continuation).f15522w & IntCompanionObject.MIN_VALUE) != 0)) {
            state = (d) continuation; state.f15522w &= ~IntCompanionObject.MIN_VALUE;
        } else state = new d(continuation);
        Object result = state.f15521v, suspended = d9.b.f();
        int label = state.f15522w;
        if (label == 1) {
            pointer = (d2.c) state.f15518s; gesture = (d0.e2) state.f15519t;
        } else if (label == 2) {
            pointer = (d2.c) state.f15518s; gesture = (d0.e2) state.f15519t;
        }
        try {
            if (label == 0) {
                y8.y.b(result);
                d2.d0 first = (d2.d0) z8.u.b0(event.c());
                state.f15518s = pointer; state.f15519t = gesture; state.f15520u = first; state.f15522w = 1;
                result = migration.probe.alias.__NativeAliasP0RootW.f(pointer, first.f(), state);
                if (result == suspended) return suspended;
                event = null;
                d2.d0 next = (d2.d0) result;
                if (next == null || !i(pointer.getViewConfiguration(), first, next)) return y8.n0.f23721a;
                gesture.b(next.h());
                final d0.e2 captured = gesture;
                l9.l callback = new l9.l() { public Object m(Object obj) { return e1.p(captured, (d2.d0) obj); } };
                state.f15518s = pointer; state.f15519t = gesture; state.f15520u = null; state.f15522w = 2;
                result = migration.probe.alias.__NativeAliasP0RootW.l(pointer, next.f(), callback, state);
                if (result == suspended) return suspended;
                label = 2;
            } else if (label == 1) {
                y8.y.b(result);
                d2.d0 first = (d2.d0) state.f15520u, next = (d2.d0) result;
                if (next == null || !i(pointer.getViewConfiguration(), first, next)) return y8.n0.f23721a;
                gesture.b(next.h());
                final d0.e2 captured = gesture;
                l9.l callback = new l9.l() { public Object m(Object obj) { return e1.p(captured, (d2.d0) obj); } };
                state.f15518s = pointer; state.f15519t = gesture; state.f15520u = null; state.f15522w = 2;
                result = migration.probe.alias.__NativeAliasP0RootW.l(pointer, next.f(), callback, state);
                if (result == suspended) return suspended;
                label = 2;
            } else if (label == 2) y8.y.b(result);
            else throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            if (((Boolean) result).booleanValue()) {
                List changes = pointer.V().c();
                for (int n = 0; n < changes.size(); n++) {
                    d2.d0 change = (d2.d0) changes.get(n);
                    if (d2.s.c(change)) change.a();
                }
                gesture.c();
            } else gesture.onCancel();
            return y8.n0.f23721a;
        } catch (CancellationException failure) { gesture.onCancel(); throw failure; }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 p(d0.e2 e2Var, d2.d0 d0Var) {
        e2Var.e(d2.s.g(d0Var));
        d0Var.a();
        return y8.n0.f23721a;
    }

    public static final k1.n q(k1.n nVar, l9.l lVar) {
        return d2.q0.c(nVar, 8675309, new e(lVar));
    }
}
