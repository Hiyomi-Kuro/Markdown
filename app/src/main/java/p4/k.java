package p4;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.IntCompanionObject;
import m9.m0;
import m9.o0;
import oc.q1;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class k implements p4.i {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f15954m = new a(null);

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable failure) throws T {
        throw (T) failure;
    }

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e0 f15955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p4.e f15956b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final oc.j0 f15957c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final rc.d f15958d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final xc.a f15959e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f15960f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private q1 f15961g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p4.l f15962h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final b f15963i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final y8.o f15964j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final y8.o f15965k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b0 f15966l;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private final class b extends z {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List f15967c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ k f15968d;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        final class a extends e9.d {

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            Object f15969s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            /* synthetic */ Object f15970t;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            int f15972v;

            a(c9.e eVar) {
                super(eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                this.f15970t = obj;
                this.f15972v |= IntCompanionObject.MIN_VALUE;
                return b.this.b(this);
            }
        }

        /* JADX INFO: renamed from: p4.k$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0304b extends e9.m implements l9.l {
            final /* synthetic */ k A;
            final /* synthetic */ b B;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            Object f15973t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            Object f15974u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            Object f15975v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            Object f15976w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            Object f15977x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            int f15978y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            int f15979z;

            /* JADX INFO: renamed from: p4.k$b$b$a */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            public static final class a implements p4.s {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ xc.a f15980a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ m9.k0 f15981b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ o0 f15982c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ k f15983d;

                /* JADX INFO: renamed from: p4.k$b$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
                final class C0305a extends e9.d {

                    /* JADX INFO: renamed from: s, reason: collision with root package name */
                    Object f15984s;

                    /* JADX INFO: renamed from: t, reason: collision with root package name */
                    Object f15985t;

                    /* JADX INFO: renamed from: u, reason: collision with root package name */
                    Object f15986u;

                    /* JADX INFO: renamed from: v, reason: collision with root package name */
                    Object f15987v;

                    /* JADX INFO: renamed from: w, reason: collision with root package name */
                    Object f15988w;

                    /* JADX INFO: renamed from: x, reason: collision with root package name */
                    /* synthetic */ Object f15989x;

                    /* JADX INFO: renamed from: z, reason: collision with root package name */
                    int f15991z;

                    C0305a(c9.e eVar) {
                        super(eVar);
                    }

                    @Override // e9.a
                    public final Object z(Object obj) {
                        this.f15989x = obj;
                        this.f15991z |= IntCompanionObject.MIN_VALUE;
                        return a.this.a(null, this);
                    }
                }

                a(xc.a aVar, m9.k0 k0Var, o0 o0Var, k kVar) {
                    this.f15980a = aVar;
                    this.f15981b = k0Var;
                    this.f15982c = o0Var;
                    this.f15983d = kVar;
                }

                /* JADX WARN: Code duplicated, block: B:38:0x00ba A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #0 {all -> 0x0056, blocks: (B:21:0x0052, B:36:0x00b2, B:38:0x00ba), top: B:53:0x0052 }] */
                /* JADX WARN: Code duplicated, block: B:41:0x00ca  */
                /* JADX WARN: Code duplicated, block: B:43:0x00d1  */
                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @SuppressWarnings("unchecked")
                private static <T extends Throwable> RuntimeException throwUnchecked(Throwable failure) throws T {
                    throw (T) failure;
                }

                @Override // p4.s
                public Object a(l9.p pVar, c9.e eVar) {
                    C0305a c0305a;
                    xc.a lock;
                    m9.k0 k0Var;
                    o0 o0Var;
                    k kVar;
                    Object out;
                    if (eVar instanceof C0305a) {
                        c0305a = (C0305a) eVar;
                        int i10 = c0305a.f15991z;
                        if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                            c0305a.f15991z = i10 - IntCompanionObject.MIN_VALUE;
                        } else {
                            c0305a = new C0305a(eVar);
                        }
                    } else {
                        c0305a = new C0305a(eVar);
                    }
                    Object obj = c0305a.f15989x;
                    Object objF = d9.b.f();
                    int i11 = c0305a.f15991z;
                    if (i11 == 0) {
                        y8.y.b(obj);
                        lock = this.f15980a;
                        k0Var = this.f15981b;
                        o0Var = this.f15982c;
                        kVar = this.f15983d;
                        c0305a.f15984s = pVar;
                        c0305a.f15985t = lock;
                        c0305a.f15986u = k0Var;
                        c0305a.f15987v = o0Var;
                        c0305a.f15988w = kVar;
                        c0305a.f15991z = 1;
                        if (lock.d(null, c0305a) == objF) {
                            return objF;
                        }
                    } else if (i11 == 1) {
                        kVar = (k) c0305a.f15988w;
                        o0Var = (o0) c0305a.f15987v;
                        k0Var = (m9.k0) c0305a.f15986u;
                        lock = (xc.a) c0305a.f15985t;
                        pVar = (l9.p) c0305a.f15984s;
                        y8.y.b(obj);
                    } else if (i11 == 2) {
                        kVar = (k) c0305a.f15986u;
                        o0Var = (o0) c0305a.f15985t;
                        lock = (xc.a) c0305a.f15984s;
                        try {
                            y8.y.b(obj);
                            if (!m9.t.a(obj, o0Var.f14422p)) {
                                c0305a.f15984s = lock;
                                c0305a.f15985t = o0Var;
                                c0305a.f15986u = obj;
                                c0305a.f15991z = 3;
                                if (kVar.B(obj, false, c0305a) == objF) {
                                    return objF;
                                }
                                o0Var.f14422p = obj;
                            }
                            out = o0Var.f14422p;
                        } catch (Throwable failure) {
                            lock.c(null);
                            throw throwUnchecked(failure);
                        }
                        lock.c(null);
                        return out;
                    } else if (i11 == 3) {
                        Object obj2 = c0305a.f15986u;
                        o0Var = (o0) c0305a.f15985t;
                        lock = (xc.a) c0305a.f15984s;
                        try {
                            y8.y.b(obj);
                            o0Var.f14422p = obj2;
                            out = o0Var.f14422p;
                        } catch (Throwable failure) {
                            lock.c(null);
                            throw throwUnchecked(failure);
                        }
                        lock.c(null);
                        return out;
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    try {
                        if (k0Var.f14416p) {
                            throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                        }
                        Object obj3 = o0Var.f14422p;
                        c0305a.f15984s = lock;
                        c0305a.f15985t = o0Var;
                        c0305a.f15986u = kVar;
                        c0305a.f15987v = null;
                        c0305a.f15988w = null;
                        c0305a.f15991z = 2;
                        Object objU = pVar.u(obj3, c0305a);
                        if (objU == objF) {
                            return objF;
                        }
                        if (!m9.t.a(objU, o0Var.f14422p)) {
                            c0305a.f15984s = lock;
                            c0305a.f15985t = o0Var;
                            c0305a.f15986u = objU;
                            c0305a.f15991z = 3;
                            if (kVar.B(objU, false, c0305a) == objF) {
                                return objF;
                            }
                            o0Var.f14422p = objU;
                        }
                        out = o0Var.f14422p;
                    } catch (Throwable failure) {
                        lock.c(null);
                        throw throwUnchecked(failure);
                    }
                    lock.c(null);
                    return out;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0304b(k kVar, b bVar, c9.e eVar) {
                super(1, eVar);
                this.A = kVar;
                this.B = bVar;
            }

            public final c9.e D(c9.e eVar) {
                return new C0304b(this.A, this.B, eVar);
            }

            /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
            public final Object E(c9.e eVar) {
                return ((C0304b) D(eVar)).z(n0.f23721a);
            }

            @Override // l9.l
            public /* bridge */ /* synthetic */ Object m(Object obj1) {
                return E((c9.e) obj1);
            }

            /* R930: reconstructed from app/src/main/smali/p4/k$b$b.smali:140-753.
             * State 0 builds the xc.a lock, m9.k0 and o0 boxes, calls
             * k.y(true, this) (p4.d sneaky lowering) and then walks the
             * Lp4/k$b;->c task list through l9.p.u; state 1 resumes k.y, state 2
             * the per-task loop, state 3 lock.d(null, cont) and state 4
             * t.c(this).  The smali catchall (633-640) covers only
             * "k0.p = true", i.e. the finally below; JADX duplicated the whole
             * tail into two branches and left one after a "return objF", which
             * is the uninitialized iHashCode/obj2 (434/477) and the unreachable
             * tail (478). */
            @Override // e9.a
            public final Object z(Object obj) {
                xc.a lock;
                m9.k0 k0Var;
                o0 o0Var;
                a aVar;
                Iterator it;
                Object objF = d9.b.f();
                int i11 = this.f15979z;
                if (i11 == 0) {
                    y8.y.b(obj);
                    lock = xc.c.b(false, 1, null);
                    k0Var = new m9.k0();
                    o0Var = new o0();
                    k kVar = this.A;
                    this.f15973t = lock;
                    this.f15974u = k0Var;
                    this.f15975v = o0Var;
                    this.f15976w = o0Var;
                    this.f15979z = 1;
                    try {
                        obj = kVar.y(true, this);
                    } catch (p4.d e14) {
                        throw throwUnchecked(e14);
                    }
                    if (obj == objF) {
                        return objF;
                    }
                    o0Var.f14422p = ((p4.f) obj).c();
                    aVar = new a(lock, k0Var, o0Var, this.A);
                    List list = this.B.f15967c;
                    if (list != null) {
                        it = list.iterator();
                        while (it.hasNext()) {
                            l9.p pVar = (l9.p) it.next();
                            this.f15973t = lock;
                            this.f15974u = k0Var;
                            this.f15975v = o0Var;
                            this.f15976w = aVar;
                            this.f15977x = it;
                            this.f15979z = 2;
                            if (pVar.u(aVar, this) == objF) {
                                return objF;
                            }
                        }
                    }
                } else if (i11 == 1) {
                    o0Var = (o0) this.f15976w;
                    lock = (xc.a) this.f15973t;
                    k0Var = (m9.k0) this.f15974u;
                    y8.y.b(obj);
                    o0Var.f14422p = ((p4.f) obj).c();
                    aVar = new a(lock, k0Var, o0Var, this.A);
                    List list = this.B.f15967c;
                    if (list != null) {
                        it = list.iterator();
                        while (it.hasNext()) {
                            l9.p pVar = (l9.p) it.next();
                            this.f15973t = lock;
                            this.f15974u = k0Var;
                            this.f15975v = o0Var;
                            this.f15976w = aVar;
                            this.f15977x = it;
                            this.f15979z = 2;
                            if (pVar.u(aVar, this) == objF) {
                                return objF;
                            }
                        }
                    }
                } else if (i11 == 2) {
                    it = (Iterator) this.f15977x;
                    aVar = (a) this.f15976w;
                    o0Var = (o0) this.f15975v;
                    k0Var = (m9.k0) this.f15974u;
                    lock = (xc.a) this.f15973t;
                    y8.y.b(obj);
                    while (it.hasNext()) {
                        l9.p pVar = (l9.p) it.next();
                        this.f15973t = lock;
                        this.f15974u = k0Var;
                        this.f15975v = o0Var;
                        this.f15976w = aVar;
                        this.f15977x = it;
                        this.f15979z = 2;
                        if (pVar.u(aVar, this) == objF) {
                            return objF;
                        }
                    }
                } else if (i11 == 3) {
                    lock = (xc.a) this.f15975v;
                    o0Var = (o0) this.f15974u;
                    k0Var = (m9.k0) this.f15973t;
                    y8.y.b(obj);
                } else if (i11 == 4) {
                    int iHash = this.f15978y;
                    Object value = this.f15973t;
                    y8.y.b(obj);
                    return new p4.f(value, iHash, ((Number) obj).intValue());
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (i11 != 3) {
                    this.B.f15967c = null;
                    this.f15973t = k0Var;
                    this.f15974u = o0Var;
                    this.f15975v = lock;
                    this.f15976w = null;
                    this.f15977x = null;
                    this.f15979z = 3;
                    if (lock.d(null, this) == objF) {
                        return objF;
                    }
                }
                try {
                    k0Var.f14416p = true;
                    n0 n0Var = n0.f23721a;
                } finally {
                    lock.c(null);
                }
                Object value2 = o0Var.f14422p;
                int iHash2 = value2 != null ? value2.hashCode() : 0;
                p4.t tVarR = this.A.r();
                this.f15973t = value2;
                this.f15974u = null;
                this.f15975v = null;
                this.f15978y = iHash2;
                this.f15979z = 4;
                Object objResumed = tVarR.c(this);
                if (objResumed == objF) {
                    return objF;
                }
                return new p4.f(value2, iHash2, ((Number) objResumed).intValue());
            }
        }

        public b(k kVar, List list) {
            m9.t.e(list, "initTasksList");
            this.f15968d = kVar;
            this.f15967c = z8.u.J0(list);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x006e  */
        /* JADX WARN: Code duplicated, block: B:29:0x007c  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p4.z
        protected Object b(c9.e eVar) {
            a aVar;
            b bVar;
            p4.f fVar;
            if (eVar instanceof a) {
                aVar = (a) eVar;
                int i10 = aVar.f15972v;
                if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                    aVar.f15972v = i10 - IntCompanionObject.MIN_VALUE;
                } else {
                    aVar = new a(eVar);
                }
            } else {
                aVar = new a(eVar);
            }
            Object objY = aVar.f15970t;
            Object objF = d9.b.f();
            int i11 = aVar.f15972v;
            if (i11 == 0) {
                y8.y.b(objY);
                List list = this.f15967c;
                if (list != null) {
                    m9.t.b(list);
                    if (list.isEmpty()) {
                        aVar.f15969s = this;
                        aVar.f15972v = 1;
                        try {
                            objY = this.f15968d.y(false, aVar);
                        } catch (p4.d e15) {
                            throw throwUnchecked(e15);
                        }
                    } else {
                        p4.t tVarR = this.f15968d.r();
                        aVar.f15969s = this;
                        aVar.f15972v = 2;
                        objY = tVarR.d(new C0304b(this.f15968d, this, null), aVar);
                    }
                } else {
                    aVar.f15969s = this;
                    aVar.f15972v = 1;
                    try {
                        objY = this.f15968d.y(false, aVar);
                    } catch (p4.d e15) {
                        throw throwUnchecked(e15);
                    }
                }
                if (objY == objF) {
                    return objF;
                }
                bVar = this;
                fVar = (p4.f) objY;
            } else if (i11 == 1) {
                bVar = (b) aVar.f15969s;
                y8.y.b(objY);
                fVar = (p4.f) objY;
            } else if (i11 == 2) {
                bVar = (b) aVar.f15969s;
                y8.y.b(objY);
                fVar = (p4.f) objY;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar.f15968d.f15962h.c(fVar);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class c extends m9.v implements l9.a {
        c() {
            super(0);
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final p4.t b() {
            return k.this.s().b();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class d extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f15993t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f15994u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f15995v;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f15997t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ k f15998u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(k kVar, c9.e eVar) {
                super(2, eVar);
                this.f15998u = kVar;
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object D(rc.e eVar, c9.e eVar2) {
                return ((a) a(eVar, eVar2)).z(n0.f23721a);
            }

            @Override // l9.p
            public /* bridge */ /* synthetic */ Object u(Object obj1, Object obj2) {
                return D((rc.e) obj1, (c9.e) obj2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                return new a(this.f15998u, eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                Object objF = d9.b.f();
                int i10 = this.f15997t;
                if (i10 == 0) {
                    y8.y.b(obj);
                    k kVar = this.f15998u;
                    this.f15997t = 1;
                    if (kVar.u(this) == objF) {
                        return objF;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(obj);
                }
                return n0.f23721a;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class b extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f15999t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            /* synthetic */ Object f16000u;

            b(c9.e eVar) {
                super(2, eVar);
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object D(d0 d0Var, c9.e eVar) {
                return ((b) a(d0Var, eVar)).z(n0.f23721a);
            }

            @Override // l9.p
            public /* bridge */ /* synthetic */ Object u(Object obj1, Object obj2) {
                return D((d0) obj1, (c9.e) obj2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                b bVar = new b(eVar);
                bVar.f16000u = obj;
                return bVar;
            }

            @Override // e9.a
            public final Object z(Object obj) {
                d9.b.f();
                if (this.f15999t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
                return e9.b.a(!(((d0) this.f16000u) instanceof p4.r));
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class c extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f16001t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            /* synthetic */ Object f16002u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ d0 f16003v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(d0 d0Var, c9.e eVar) {
                super(2, eVar);
                this.f16003v = d0Var;
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object D(d0 d0Var, c9.e eVar) {
                return ((c) a(d0Var, eVar)).z(n0.f23721a);
            }

            @Override // l9.p
            public /* bridge */ /* synthetic */ Object u(Object obj1, Object obj2) {
                return D((d0) obj1, (c9.e) obj2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                c cVar = new c(this.f16003v, eVar);
                cVar.f16002u = obj;
                return cVar;
            }

            @Override // e9.a
            public final Object z(Object obj) {
                d9.b.f();
                if (this.f16001t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
                d0 d0Var = (d0) this.f16002u;
                return e9.b.a((d0Var instanceof p4.f) && d0Var.a() <= this.f16003v.a());
            }
        }

        /* JADX INFO: renamed from: p4.k$d$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0306d extends e9.m implements l9.q {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f16004t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ k f16005u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0306d(k kVar, c9.e eVar) {
                super(3, eVar);
                this.f16005u = kVar;
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object D(rc.e eVar, Throwable th, c9.e eVar2) {
                return new C0306d(this.f16005u, eVar2).z(n0.f23721a);
            }

            @Override // l9.q
            public /* bridge */ /* synthetic */ Object l(Object obj1, Object obj2, Object obj3) {
                return D((rc.e) obj1, (Throwable) obj2, (c9.e) obj3);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                Object objF = d9.b.f();
                int i10 = this.f16004t;
                if (i10 == 0) {
                    y8.y.b(obj);
                    k kVar = this.f16005u;
                    this.f16004t = 1;
                    if (kVar.p(this) == objF) {
                        return objF;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(obj);
                }
                return n0.f23721a;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class e implements rc.d {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ rc.d f16006p;

            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            public static final class a implements rc.e {

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ rc.e f16007p;

                /* JADX INFO: renamed from: p4.k$d$e$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
                public final class C0307a extends e9.d {

                    /* JADX INFO: renamed from: s, reason: collision with root package name */
                    /* synthetic */ Object f16008s;

                    /* JADX INFO: renamed from: t, reason: collision with root package name */
                    int f16009t;

                    public C0307a(c9.e eVar) {
                        super(eVar);
                    }

                    @Override // e9.a
                    public final Object z(Object obj) {
                        this.f16008s = obj;
                        this.f16009t |= IntCompanionObject.MIN_VALUE;
                        return a.this.c(null, this);
                    }
                }

                public a(rc.e eVar) {
                    this.f16007p = eVar;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // rc.e
                public final Object c(Object obj, c9.e eVar) {
                    C0307a c0307a;
                    if (eVar instanceof C0307a) {
                        c0307a = (C0307a) eVar;
                        int i10 = c0307a.f16009t;
                        if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                            c0307a.f16009t = i10 - IntCompanionObject.MIN_VALUE;
                        } else {
                            c0307a = new C0307a(eVar);
                        }
                    } else {
                        c0307a = new C0307a(eVar);
                    }
                    Object obj2 = c0307a.f16008s;
                    Object objF = d9.b.f();
                    int i11 = c0307a.f16009t;
                    if (i11 == 0) {
                        y8.y.b(obj2);
                        rc.e eVar2 = this.f16007p;
                        d0 d0Var = (d0) obj;
                        if (d0Var instanceof p4.x) {
                            throw throwUnchecked(((p4.x) d0Var).b());
                        }
                        if (!(d0Var instanceof p4.f)) {
                            if (d0Var instanceof p4.r ? true : d0Var instanceof h0) {
                                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                            }
                            throw new y8.t();
                        }
                        Object objC = ((p4.f) d0Var).c();
                        c0307a.f16009t = 1;
                        if (eVar2.c(objC, c0307a) == objF) {
                            return objF;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        y8.y.b(obj2);
                    }
                    return n0.f23721a;
                }
            }

            public e(rc.d dVar) {
                this.f16006p = dVar;
            }

            @Override // rc.d
            public Object a(rc.e eVar, c9.e eVar2) {
                Object objA = this.f16006p.a(new a(eVar), eVar2);
                return objA == d9.b.f() ? objA : n0.f23721a;
            }
        }

        d(c9.e eVar) {
            super(2, eVar);
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(rc.e eVar, c9.e eVar2) {
            return ((d) a(eVar, eVar2)).z(n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj1, Object obj2) {
            return D((rc.e) obj1, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            d dVar = k.this.new d(eVar);
            dVar.f15995v = obj;
            return dVar;
        }

        /* R930: reconstructed from app/src/main/smali/p4/k$d.smali:130-576.
         * State 0 saves the rc.e collector and resumes k.z(false, cont) at
         * state 1; states 0/1 dispatch on the p4.d0 transformer value over the
         * k$d$a/b/c pipeline, p4.f feeds rc.e.c(...) (state 2) and the shared
         * journaling call rc.f.j(collector, pipeline, cont) is state 3.  The
         * smali region is try-free.  JADX dropped the rc.f.j call and moved the
         * whole dispatch tail behind a premature "return n0.a" (998). */
        @Override // e9.a
        public final Object z(Object obj) {
            rc.e eVar;
            d0 d0Var;
            Object objF = d9.b.f();
            int i10 = this.f15994u;
            if (i10 == 0) {
                y8.y.b(obj);
                rc.e eVar3 = (rc.e) this.f15995v;
                k kVar = k.this;
                this.f15995v = eVar3;
                this.f15994u = 1;
                Object objZ = kVar.z(false, this);
                if (objZ == objF) {
                    return objF;
                }
                eVar = eVar3;
                obj = objZ;
            } else if (i10 == 1) {
                eVar = (rc.e) this.f15995v;
                y8.y.b(obj);
            } else if (i10 == 2) {
                eVar = (rc.e) this.f15995v;
                d0Var = (d0) this.f15993t;
                y8.y.b(obj);
                rc.d dVarS2 = rc.f.s(new e(rc.f.h(rc.f.v(rc.f.t(k.this.f15962h.b(), new a(k.this, null)), new b(null)), new c(d0Var, null))), new C0306d(k.this, null));
                this.f15995v = null;
                this.f15993t = null;
                this.f15994u = 3;
                if (rc.f.j(eVar, dVarS2, this) == objF) {
                    return objF;
                }
                return n0.f23721a;
            } else if (i10 == 3) {
                y8.y.b(obj);
                return n0.f23721a;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d0Var = (d0) obj;
            if (d0Var instanceof p4.f) {
                Object objC = ((p4.f) d0Var).c();
                this.f15995v = eVar;
                this.f15993t = d0Var;
                this.f15994u = 2;
                if (eVar.c(objC, this) == objF) {
                    return objF;
                }
            } else {
                if (d0Var instanceof h0) {
                    throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                }
                if (d0Var instanceof p4.x) {
                    throw throwUnchecked(((p4.x) d0Var).b());
                }
                if (d0Var instanceof p4.r) {
                    return n0.f23721a;
                }
            }
            rc.d dVarS = rc.f.s(new e(rc.f.h(rc.f.v(rc.f.t(k.this.f15962h.b(), new a(k.this, null)), new b(null)), new c(d0Var, null))), new C0306d(k.this, null));
            this.f15995v = null;
            this.f15993t = null;
            this.f15994u = 3;
            if (rc.f.j(eVar, dVarS, this) == objF) {
                return objF;
            }
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class e extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f16011s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f16012t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f16013u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f16015w;

        e(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f16013u = obj;
            this.f16015w |= IntCompanionObject.MIN_VALUE;
            return k.this.p(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class f extends e9.m implements l9.l {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f16016t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ l9.l f16017u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(l9.l lVar, c9.e eVar) {
            super(1, eVar);
            this.f16017u = lVar;
        }

        public final c9.e D(c9.e eVar) {
            return new f(this.f16017u, eVar);
        }

        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public final Object E(c9.e eVar) {
            return ((f) D(eVar)).z(n0.f23721a);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj1) {
            return E((c9.e) obj1);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f16016t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
                return obj;
            }
            y8.y.b(obj);
            l9.l lVar = this.f16017u;
            this.f16016t = 1;
            Object objM = lVar.m(this);
            return objM == objF ? objF : objM;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class g extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f16018s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f16019t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f16020u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f16021v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f16023x;

        g(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f16021v = obj;
            this.f16023x |= IntCompanionObject.MIN_VALUE;
            return k.this.t(null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class h extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f16024s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f16025t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f16026u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f16028w;

        h(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f16026u = obj;
            this.f16028w |= IntCompanionObject.MIN_VALUE;
            return k.this.u(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class i extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f16029t;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a implements rc.e {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ k f16031p;

            a(k kVar) {
                this.f16031p = kVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object a(n0 n0Var, c9.e eVar) {
                if (this.f16031p.f15962h.a() instanceof p4.r) {
                    return n0.f23721a;
                }
                Object objW = this.f16031p.w(true, eVar);
                return objW == d9.b.f() ? objW : n0.f23721a;
            }

            @Override // rc.e
            public /* bridge */ /* synthetic */ Object c(Object obj1, c9.e obj2) {
                return a((n0) obj1, (c9.e) obj2);
            }
        }

        i(c9.e eVar) {
            super(2, eVar);
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((i) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj1, Object obj2) {
            return D((oc.j0) obj1, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return k.this.new i(eVar);
        }

        /* R930: reconstructed from app/src/main/smali/p4/k$i.smali:122-297.
         * State 0 awaits the init block (k$b.a), state 1 continues into
         * r().e() -> rc.f.f(...) -> rc.d.a(k$i$a, cont) (state 2) and state 2
         * returns n0.a.  JADX dropped the rc.d.a call and left the tail after a
         * premature "return n0.a" (1243). */
        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f16029t;
            if (i10 == 0) {
                y8.y.b(obj);
                b bVar = k.this.f15963i;
                this.f16029t = 1;
                if (bVar.a(this) == objF) {
                    return objF;
                }
            } else if (i10 == 1) {
                y8.y.b(obj);
            } else if (i10 == 2) {
                y8.y.b(obj);
                return n0.f23721a;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rc.d dVarF = rc.f.f(k.this.r().e());
            a aVar = new a(k.this);
            this.f16029t = 2;
            if (dVarF.a(aVar, this) == objF) {
                return objF;
            }
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class j extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f16032s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f16033t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f16034u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f16036w;

        j(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f16034u = obj;
            this.f16036w |= IntCompanionObject.MIN_VALUE;
            try {
                return k.this.v(this);
            } catch (Throwable th) {
                throw throwUnchecked(th);
            }
        }
    }

    /* JADX INFO: renamed from: p4.k$k, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class C0308k extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f16037s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f16038t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        boolean f16039u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f16040v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f16042x;

        C0308k(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f16040v = obj;
            this.f16042x |= IntCompanionObject.MIN_VALUE;
            return k.this.w(false, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class l extends e9.m implements l9.l {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f16043t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f16044u;

        l(c9.e eVar) {
            super(1, eVar);
        }

        public final c9.e D(c9.e eVar) {
            return k.this.new l(eVar);
        }

        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public final Object E(c9.e eVar) {
            return ((l) D(eVar)).z(n0.f23721a);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj1) {
            return E((c9.e) obj1);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Throwable th;
            d0 xVar;
            Object objF = d9.b.f();
            int i10 = this.f16044u;
            try {
                if (i10 == 0) {
                    y8.y.b(obj);
                    k kVar = k.this;
                    this.f16044u = 1;
                    obj = kVar.y(true, this);
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th = (Throwable) this.f16043t;
                        y8.y.b(obj);
                        xVar = new p4.x(th, ((Number) obj).intValue());
                        return y8.c0.a(xVar, e9.b.a(true));
                    }
                    y8.y.b(obj);
                }
                xVar = (d0) obj;
            } catch (Throwable th2) {
                p4.t tVarR = k.this.r();
                this.f16043t = th2;
                this.f16044u = 2;
                Object objC = tVarR.c(this);
                if (objC != objF) {
                    th = th2;
                    obj = objC;
                }
                return objF;
            }
            return y8.c0.a(xVar, e9.b.a(true));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class m extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f16046t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f16047u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ boolean f16048v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ k f16049w;

        final /* synthetic */ int f16050x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(k kVar, int i10, c9.e eVar) {
            super(2, eVar);
            this.f16049w = kVar;
            this.f16050x = i10;
        }

        public final Object D(boolean z10, c9.e eVar) {
            return ((m) a(Boolean.valueOf(z10), eVar)).z(n0.f23721a);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            m mVar = new m(this.f16049w, this.f16050x, eVar);
            mVar.f16048v = ((Boolean) obj).booleanValue();
            return mVar;
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D(((Boolean) obj).booleanValue(), (c9.e) obj2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10 */
        /* JADX WARN: Type inference failed for: r0v2 */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r0v9 */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v15 */
        /* JADX WARN: Type inference failed for: r1v4, types: [boolean] */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r1v9 */
        /* JADX WARN: Type inference failed for: r4v0 */
        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int state = this.f16047u;
            if (state == 0) {
                y8.y.b(obj);
                boolean z10 = this.f16048v;
                d0 d0Var;
                try {
                    this.f16048v = z10;
                    this.f16047u = 1;
                    Object value = this.f16049w.y(z10, this);
                    if (value == objF) {
                        return objF;
                    }
                    d0Var = (d0) value;
                } catch (Throwable th) {
                    if (z10) {
                        this.f16046t = th;
                        this.f16048v = z10;
                        this.f16047u = 2;
                        Object value = this.f16049w.r().c(this);
                        if (value == objF) {
                            return objF;
                        }
                        d0Var = new p4.x(th, ((Number) value).intValue());
                        return y8.c0.a(d0Var, e9.b.a(z10));
                    }
                    d0Var = new p4.x(th, this.f16050x);
                    return y8.c0.a(d0Var, e9.b.a(false));
                }
                return y8.c0.a(d0Var, e9.b.a(z10));
            }
            if (state == 1) {
                boolean z10 = this.f16048v;
                d0 d0Var;
                try {
                    y8.y.b(obj);
                    d0Var = (d0) obj;
                } catch (Throwable th) {
                    if (z10) {
                        this.f16046t = th;
                        this.f16048v = z10;
                        this.f16047u = 2;
                        Object value = this.f16049w.r().c(this);
                        if (value == objF) {
                            return objF;
                        }
                        d0Var = new p4.x(th, ((Number) value).intValue());
                        return y8.c0.a(d0Var, e9.b.a(z10));
                    }
                    d0Var = new p4.x(th, this.f16050x);
                    return y8.c0.a(d0Var, e9.b.a(false));
                }
                return y8.c0.a(d0Var, e9.b.a(z10));
            }
            if (state == 2) {
                boolean z10 = this.f16048v;
                Throwable th = (Throwable) this.f16046t;
                y8.y.b(obj);
                int value = ((Number) obj).intValue();
                d0 d0Var = new p4.x(th, value);
                return y8.c0.a(d0Var, e9.b.a(z10));
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class n extends e9.d {
        int A;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f16051s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f16052t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f16053u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f16054v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        boolean f16055w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f16056x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        /* synthetic */ Object f16057y;

        n(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f16057y = obj;
            this.A |= IntCompanionObject.MIN_VALUE;
            try {
                return k.this.y(false, this);
            } catch (Throwable th) {
                throw throwUnchecked(th);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class o extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f16059t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f16060u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ boolean f16061v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ int f16063x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(int i10, c9.e eVar) {
            super(2, eVar);
            this.f16063x = i10;
        }

        public final Object D(boolean z10, c9.e eVar) {
            return ((o) a(Boolean.valueOf(z10), eVar)).z(n0.f23721a);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            o oVar = k.this.new o(this.f16063x, eVar);
            oVar.f16061v = ((Boolean) obj).booleanValue();
            return oVar;
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D(((Boolean) obj).booleanValue(), (c9.e) obj2);
        }

        /* R930: reconstructed from app/src/main/smali/p4/k$o.smali:168-391.
         * State 0 saves the z10 flag and resumes k.x(cont) (state 1); z10 then
         * routes to r().c(cont) (state 2) or uses p4.k$o's captured index; the
         * tail always builds p4.f(value, hash, result).
         * JADX left obj2 uninitialized (1607) and the branch tail after a
         * "return p4.f" (1613). */
        @Override // e9.a
        public final Object z(Object obj) {
            boolean z10;
            Object objF = d9.b.f();
            int i10 = this.f16060u;
            if (i10 == 0) {
                y8.y.b(obj);
                z10 = this.f16061v;
                k kVar = k.this;
                this.f16061v = z10;
                this.f16060u = 1;
                obj = kVar.x(this);
                if (obj == objF) {
                    return objF;
                }
            } else if (i10 == 1) {
                z10 = this.f16061v;
                y8.y.b(obj);
            } else if (i10 == 2) {
                Object obj2 = this.f16059t;
                y8.y.b(obj);
                return new p4.f(obj2, obj2 != null ? obj2.hashCode() : 0, ((Number) obj).intValue());
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object value;
            int iInt;
            if (z10) {
                value = obj;
                p4.t tVarR = k.this.r();
                this.f16059t = value;
                this.f16060u = 2;
                Object objC = tVarR.c(this);
                if (objC == objF) {
                    return objF;
                }
                iInt = ((Number) objC).intValue();
            } else {
                value = obj;
                iInt = this.f16063x;
            }
            return new p4.f(value, value != null ? value.hashCode() : 0, iInt);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class p extends e9.m implements l9.l {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f16064t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f16065u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ o0 f16066v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ k f16067w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ m0 f16068x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(o0 o0Var, k kVar, m0 m0Var, c9.e eVar) {
            super(1, eVar);
            this.f16066v = o0Var;
            this.f16067w = kVar;
            this.f16068x = m0Var;
        }

        public final c9.e D(c9.e eVar) {
            return new p(this.f16066v, this.f16067w, this.f16068x, eVar);
        }

        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public final Object E(c9.e eVar) {
            return ((p) D(eVar)).z(n0.f23721a);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj1) {
            return E((c9.e) obj1);
        }

        /* R930: reconstructed from app/src/main/smali/p4/k$p.smali:140-438.
         * try_start_2 (267-360) wraps the k.x(cont) read, the p4.t.c(cont)
         * transform and the m0.p write; catch_0 rebuilds m0.p from
         * B(o0.p, true, cont) (state 3).  Neither k.x nor p4.t.c declares
         * p4.d, so the Java handler is Throwable plus an instanceof filter (the
         * smali handler type is Lp4/d;); other throwables are rethrown
         * unchanged.  JADX lost the catch body and both resume tails
         * (1711/1713/1723). */
        @Override // e9.a
        public final Object z(Object obj) {
            o0 o0Var;
            Object objF = d9.b.f();
            int i10 = this.f16065u;
            try {
                if (i10 == 0) {
                    y8.y.b(obj);
                    o0Var = this.f16066v;
                    k kVar = this.f16067w;
                    this.f16064t = o0Var;
                    this.f16065u = 1;
                    obj = kVar.x(this);
                    if (obj == objF) {
                        return objF;
                    }
                    o0Var.f14422p = obj;
                } else if (i10 == 1) {
                    o0Var = (o0) this.f16064t;
                    y8.y.b(obj);
                    o0Var.f14422p = obj;
                } else if (i10 == 2) {
                    m0 m0Var2 = (m0) this.f16064t;
                    y8.y.b(obj);
                    m0Var2.f14420p = ((Number) obj).intValue();
                    return n0.f23721a;
                } else if (i10 == 3) {
                    m0 m0Var2 = (m0) this.f16064t;
                    y8.y.b(obj);
                    m0Var2.f14420p = ((Number) obj).intValue();
                    return n0.f23721a;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                m0 m0Var = this.f16068x;
                p4.t tVarR = this.f16067w.r();
                this.f16064t = m0Var;
                this.f16065u = 2;
                Object objC = tVarR.c(this);
                if (objC == objF) {
                    return objF;
                }
                m0Var.f14420p = ((Number) objC).intValue();
            } catch (Throwable th) {
                if (!(th instanceof p4.d)) {
                    throw throwUnchecked(th);
                }
                m0 m0Var = this.f16068x;
                k kVar2 = this.f16067w;
                Object obj2 = this.f16066v.f14422p;
                this.f16064t = m0Var;
                this.f16065u = 3;
                Object objB = kVar2.B(obj2, true, this);
                if (objB == objF) {
                    return objF;
                }
                m0Var.f14420p = ((Number) objB).intValue();
            }
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class q extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f16069t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ boolean f16071v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(boolean z10, c9.e eVar) {
            super(2, eVar);
            this.f16071v = z10;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((q) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj1, Object obj2) {
            return D((oc.j0) obj1, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return k.this.new q(this.f16071v, eVar);
        }

        /* R930: reconstructed from app/src/main/smali/p4/k$q.smali:132-347.
         * The catchall (try_start_1 and the state-1 try_start_0) covers only the
         * k.v(cont) call and its resume: any throwable is returned as
         * p4.x(th, -1).  w(z10, cont) stays outside the handler.  JADX dropped
         * the w() call and its sentinel check, leaving them after a premature
         * "return objF" (1802). */
        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f16069t;
            if (i10 == 0) {
                y8.y.b(obj);
                if (k.this.f15962h.a() instanceof p4.r) {
                    return k.this.f15962h.a();
                }
                try {
                    k kVar = k.this;
                    this.f16069t = 1;
                    if (kVar.v(this) == objF) {
                        return objF;
                    }
                } catch (Throwable th) {
                    return new p4.x(th, -1);
                }
                k kVar2 = k.this;
                boolean z10 = this.f16071v;
                this.f16069t = 2;
                obj = kVar2.w(z10, this);
                if (obj == objF) {
                    return objF;
                }
            } else if (i10 == 1) {
                try {
                    y8.y.b(obj);
                } catch (Throwable th) {
                    return new p4.x(th, -1);
                }
                k kVar2 = k.this;
                boolean z10 = this.f16071v;
                this.f16069t = 2;
                obj = kVar2.w(z10, this);
                if (obj == objF) {
                    return objF;
                }
            } else if (i10 == 2) {
                y8.y.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return (d0) obj;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class r extends m9.v implements l9.a {
        r() {
            super(0);
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final f0 b() {
            return k.this.f15955a.a();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class s extends e9.m implements l9.l {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f16073t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f16074u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ c9.i f16076w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ l9.p f16077x;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f16078t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ l9.p f16079u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ p4.f f16080v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(l9.p pVar, p4.f fVar, c9.e eVar) {
                super(2, eVar);
                this.f16079u = pVar;
                this.f16080v = fVar;
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object D(oc.j0 j0Var, c9.e eVar) {
                return ((a) a(j0Var, eVar)).z(n0.f23721a);
            }

            @Override // l9.p
            public /* bridge */ /* synthetic */ Object u(Object obj1, Object obj2) {
                return D((oc.j0) obj1, (c9.e) obj2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                return new a(this.f16079u, this.f16080v, eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                Object objF = d9.b.f();
                int i10 = this.f16078t;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(obj);
                    return obj;
                }
                y8.y.b(obj);
                l9.p pVar = this.f16079u;
                Object objC = this.f16080v.c();
                this.f16078t = 1;
                Object objU = pVar.u(objC, this);
                return objU == objF ? objF : objU;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(c9.i iVar, l9.p pVar, c9.e eVar) {
            super(1, eVar);
            this.f16076w = iVar;
            this.f16077x = pVar;
        }

        public final c9.e D(c9.e eVar) {
            return k.this.new s(this.f16076w, this.f16077x, eVar);
        }

        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public final Object E(c9.e eVar) {
            return ((s) D(eVar)).z(n0.f23721a);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj1) {
            return E((c9.e) obj1);
        }

        /* R930: reconstructed from app/src/main/smali/p4/k$s.smali:140-374.
         * State 0 awaits k.y(true, cont) and builds the rc.e lambda k$s$a over
         * the p4.f; state 1 continues into oc.i.g(c9.i, lambda, cont) (state 2);
         * state 2 compares p4.f.c() with the collected value and calls
         * B(value, true, cont) (state 3), which returns that value.
         * JADX dropped the oc.i.g call and left it after a premature
         * "return objF" (1959). */
        @Override // e9.a
        public final Object z(Object obj) {
            p4.f fVar;
            k kVar;
            Object objF = d9.b.f();
            int i10 = this.f16074u;
            if (i10 == 0) {
                y8.y.b(obj);
                k kVar2 = k.this;
                this.f16074u = 1;
                try {
                    obj = kVar2.y(true, this);
                } catch (p4.d e16) {
                    throw throwUnchecked(e16);
                }
                if (obj == objF) {
                    return objF;
                }
            } else if (i10 == 1) {
                y8.y.b(obj);
            } else if (i10 == 2) {
                fVar = (p4.f) this.f16073t;
                y8.y.b(obj);
                fVar.b();
                if (!m9.t.a(fVar.c(), obj)) {
                    kVar = k.this;
                    this.f16073t = obj;
                    this.f16074u = 3;
                    if (kVar.B(obj, true, this) == objF) {
                        return objF;
                    }
                }
                return obj;
            } else if (i10 == 3) {
                Object obj2 = this.f16073t;
                y8.y.b(obj);
                return obj2;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fVar = (p4.f) obj;
            c9.i iVar = this.f16076w;
            a aVar = new a(this.f16077x, fVar, null);
            this.f16073t = fVar;
            this.f16074u = 2;
            obj = oc.i.g(iVar, aVar, this);
            if (obj == objF) {
                return objF;
            }
            fVar.b();
            if (!m9.t.a(fVar.c(), obj)) {
                kVar = k.this;
                this.f16073t = obj;
                this.f16074u = 3;
                if (kVar.B(obj, true, this) == objF) {
                    return objF;
                }
            }
            return obj;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class t extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f16081t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f16082u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ l9.p f16084w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        t(l9.p pVar, c9.e eVar) {
            super(2, eVar);
            this.f16084w = pVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((t) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj1, Object obj2) {
            return D((oc.j0) obj1, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            t tVar = k.this.new t(this.f16084w, eVar);
            tVar.f16082u = obj;
            return tVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f16081t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
                return obj;
            }
            y8.y.b(obj);
            oc.j0 j0Var = (oc.j0) this.f16082u;
            oc.v vVarB = oc.x.b(null, 1, null);
            k.this.f15966l.e(new p4.w.a(this.f16084w, vVarB, k.this.f15962h.a(), j0Var.getCoroutineContext()));
            this.f16081t = 1;
            Object objO = vVarB.O(this);
            return objO == objF ? objF : objO;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class u extends m9.v implements l9.l {
        u() {
            super(1);
        }

        public final void a(Throwable th) {
            if (th != null) {
                k.this.f15962h.c(new p4.r(th));
            }
            if (k.this.f15964j.d()) {
                k.this.s().close();
            }
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((Throwable) obj);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class v extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final v f16086q = new v();

        v() {
            super(2);
        }

        public final void a(p4.w.a aVar, Throwable th) {
            m9.t.e(aVar, "msg");
            oc.v vVarA = aVar.a();
            if (th == null) {
                th = new CancellationException("DataStore scope was cancelled before updateData could complete");
            }
            vVarA.a(th);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((p4.w.a) obj, (Throwable) obj2);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class w extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f16087t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f16088u;

        w(c9.e eVar) {
            super(2, eVar);
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(p4.w.a aVar, c9.e eVar) {
            return ((w) a(aVar, eVar)).z(n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj1, Object obj2) {
            return D((p4.w.a) obj1, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            w wVar = k.this.new w(eVar);
            wVar.f16088u = obj;
            return wVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f16087t;
            if (i10 == 0) {
                y8.y.b(obj);
                p4.w.a aVar = (p4.w.a) this.f16088u;
                k kVar = k.this;
                this.f16087t = 1;
                if (kVar.t(aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
            }
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class x extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f16090s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f16091t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f16093v;

        x(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f16091t = obj;
            this.f16093v |= IntCompanionObject.MIN_VALUE;
            return k.this.B(null, false, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class y extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f16094t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f16095u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f16096v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ m0 f16097w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ k f16098x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ Object f16099y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ boolean f16100z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        y(m0 m0Var, k kVar, Object obj, boolean z10, c9.e eVar) {
            super(2, eVar);
            this.f16097w = m0Var;
            this.f16098x = kVar;
            this.f16099y = obj;
            this.f16100z = z10;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(k0 k0Var, c9.e eVar) {
            return ((y) a(k0Var, eVar)).z(n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj1, Object obj2) {
            return D((k0) obj1, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            y yVar = new y(this.f16097w, this.f16098x, this.f16099y, this.f16100z, eVar);
            yVar.f16096v = obj;
            return yVar;
        }

        /* R930: reconstructed from app/src/main/smali/p4/k$y.smali:163-440.
         * State 0 saves the p4.k0 anchor and the m9.m0 result box, suspends on
         * t.a(cont) (state 1) and k0.d(this.y, cont) (state 2); the tail writes
         * p4.f(this.y, hash, this.w.p) into the transformer only when this.z.
         * JADX dropped the k0.d call and left the tail after a premature
         * "return objF" (2254). */
        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f16095u;
            if (i10 == 0) {
                y8.y.b(obj);
                k0 k0Var = (k0) this.f16096v;
                m0 m0Var = this.f16097w;
                p4.t tVarR = this.f16098x.r();
                this.f16096v = k0Var;
                this.f16094t = m0Var;
                this.f16095u = 1;
                Object objA = tVarR.a(this);
                if (objA == objF) {
                    return objF;
                }
                m0Var.f14420p = ((Number) objA).intValue();
                Object obj3 = this.f16099y;
                this.f16096v = null;
                this.f16094t = null;
                this.f16095u = 2;
                if (k0Var.d(obj3, this) == objF) {
                    return objF;
                }
            } else if (i10 == 1) {
                k0 k0Var = (k0) this.f16096v;
                m0 m0Var = (m0) this.f16094t;
                y8.y.b(obj);
                m0Var.f14420p = ((Number) obj).intValue();
                Object obj3 = this.f16099y;
                this.f16096v = null;
                this.f16094t = null;
                this.f16095u = 2;
                if (k0Var.d(obj3, this) == objF) {
                    return objF;
                }
            } else if (i10 == 2) {
                y8.y.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            if (this.f16100z) {
                Object obj2 = this.f16099y;
                this.f16098x.f15962h.c(new p4.f(obj2, obj2 != null ? obj2.hashCode() : 0, this.f16097w.f14420p));
            }
            return n0.f23721a;
        }
    }

    public k(e0 e0Var, List list, p4.e eVar, oc.j0 j0Var) {
        m9.t.e(e0Var, "storage");
        m9.t.e(list, "initTasksList");
        m9.t.e(eVar, "corruptionHandler");
        m9.t.e(j0Var, "scope");
        this.f15955a = e0Var;
        this.f15956b = eVar;
        this.f15957c = j0Var;
        this.f15958d = rc.f.o(new d(null));
        this.f15959e = xc.c.b(false, 1, null);
        this.f15962h = new p4.l();
        this.f15963i = new b(this, list);
        this.f15964j = y8.p.a(new r());
        this.f15965k = y8.p.a(new c());
        this.f15966l = new b0(j0Var, new u(), v.f16086q, new w(null));
    }

    private final Object A(l9.p pVar, c9.i iVar, c9.e eVar) {
        return r().d(new s(iVar, pVar, null), eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(c9.e eVar) {
        e eVar2;
        k kVar;
        xc.a aVar;
        if (eVar instanceof e) {
            eVar2 = (e) eVar;
            int i10 = eVar2.f16015w;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                eVar2.f16015w = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                eVar2 = new e(eVar);
            }
        } else {
            eVar2 = new e(eVar);
        }
        Object obj = eVar2.f16013u;
        Object objF = d9.b.f();
        int i11 = eVar2.f16015w;
        if (i11 == 0) {
            y8.y.b(obj);
            xc.a aVar2 = this.f15959e;
            eVar2.f16011s = this;
            eVar2.f16012t = aVar2;
            eVar2.f16015w = 1;
            if (aVar2.d(null, eVar2) == objF) {
                return objF;
            }
            kVar = this;
            aVar = aVar2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (xc.a) eVar2.f16012t;
            kVar = (k) eVar2.f16011s;
            y8.y.b(obj);
        }
        try {
            int i12 = kVar.f15960f - 1;
            kVar.f15960f = i12;
            if (i12 == 0) {
                q1 q1Var = kVar.f15961g;
                if (q1Var != null) {
                    q1.a.a(q1Var, null, 1, null);
                }
                kVar.f15961g = null;
            }
            n0 n0Var = n0.f23721a;
            return n0.f23721a;
        } finally {
            aVar.c(null);
        }
    }

    private final Object q(boolean z10, l9.l lVar, c9.e eVar) {
        return z10 ? lVar.m(eVar) : r().d(new f(lVar, null), eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p4.t r() {
        return (p4.t) this.f15965k.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b4, code lost:
    
        if (r9 == r1) goto L45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, p4.w$a] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17, types: [p4.w$a] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3, types: [oc.v] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    /*
     * R929: reconstructed from app/src/main/smali/p4/k.smali:822-1349.
     *
     * Register map: p0=this, p1=p4.w$a request, p2=continuation p4.k$g,
     * v0=continuation, v1=coroutine sentinel, v2=state/transformer, v3=3, v4=2,
     * v5=1/null, v6=instanceof probe, v7=swap.
     *
     * Continuation p4.k$g slots: s/t/u = saved payloads, v = synthetic resume
     * value, x = state.  State 0 reads a().a() (oc.v update) at 1013-1018 and
     * dispatches this.h.a() (p4.d0 transformer) at 1026-1030:
     *   1038 p4.f        -> d()/b() into A(l9.p, c9.i, cont); save update in s;
     *                       state 1 (1062-1066)
     *   1115 p4.x|p4.h0  -> identity check against a().c(): save request in s,
     *                       this in t, update in u; state 2; v(cont) then
     *                       d()/b() into A(...); state 3 (1148-1219)
     *   1252 p4.x only   -> m9.t.c + throw x.b()
     *   1278 p4.r        -> throw r.b()
     *   1302 otherwise   -> throw new y8.t()
     * States 1 and 3 rejoin at :goto_4, state 2 at :goto_2.  Every exit folds the
     * value into the oc.v update as oc.x.c(update, y8.x.b(value)) at :goto_6
     * (1338-1348); both catchall regions (931, 1226/1314) land on :goto_5 which
     * folds Result.failure(t) instead.  The JADX body merged p4.w$a, oc.v and the
     * resume Object into one local (`r11`), which is why `v -> a`, `Object -> v`
     * and `r11.d()/b()` were reported.
     */
    public final Object t(p4.w.a aVar, c9.e eVar) {
        g gVar;
        oc.v vVar;
        Object obj;
        if (eVar instanceof g) {
            gVar = (g) eVar;
            int i10 = gVar.f16023x;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                gVar.f16023x = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                gVar = new g(eVar);
            }
        } else {
            gVar = new g(eVar);
        }
        Object objV = gVar.f16021v;
        Object objF = d9.b.f();
        int i11 = gVar.f16023x;
        Object objFolded;
        if (i11 == 0) {
            y8.y.b(objV);
            vVar = aVar.a();
            try {
                p4.d0 d0Var = this.f15962h.a();
                if (d0Var instanceof p4.f) {
                    l9.p pVar = aVar.d();
                    c9.i iVar = aVar.b();
                    gVar.f16018s = vVar;
                    gVar.f16023x = 1;
                    obj = A(pVar, iVar, gVar);
                    if (obj == objF) {
                        return objF;
                    }
                } else if (d0Var instanceof p4.x || d0Var instanceof h0) {
                    if (d0Var != aVar.c()) {
                        m9.t.c(d0Var, "null cannot be cast to non-null type androidx.datastore.core.ReadException<T of androidx.datastore.core.DataStoreImpl.handleUpdate$lambda$2>");
                        throw ((p4.x) d0Var).b();
                    }
                    gVar.f16018s = aVar;
                    gVar.f16019t = this;
                    gVar.f16020u = vVar;
                    gVar.f16023x = 2;
                    if (v(gVar) == objF) {
                        return objF;
                    }
                    l9.p pVar2 = aVar.d();
                    c9.i iVar2 = aVar.b();
                    gVar.f16018s = vVar;
                    gVar.f16019t = null;
                    gVar.f16020u = null;
                    gVar.f16023x = 3;
                    obj = A(pVar2, iVar2, gVar);
                    if (obj == objF) {
                        return objF;
                    }
                } else if (d0Var instanceof p4.r) {
                    throw ((p4.r) d0Var).b();
                } else {
                    throw new y8.t();
                }
            } catch (Throwable th) {
                obj = y8.y.a(th);
            }
        } else if (i11 == 1 || i11 == 3) {
            vVar = (oc.v) gVar.f16018s;
            y8.y.b(objV);
            obj = objV;
        } else if (i11 == 2) {
            vVar = (oc.v) gVar.f16020u;
            p4.w.a wVar = (p4.w.a) gVar.f16018s;
            y8.y.b(objV);
            l9.p pVar3 = wVar.d();
            c9.i iVar3 = wVar.b();
            gVar.f16018s = vVar;
            gVar.f16019t = null;
            gVar.f16020u = null;
            gVar.f16023x = 3;
            obj = A(pVar3, iVar3, gVar);
            if (obj == objF) {
                return objF;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        try {
            objFolded = y8.x.b(obj);
        } catch (Throwable th) {
            objFolded = y8.x.b(y8.y.a(th));
        }
        oc.x.c(vVar, objFolded);
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object u(c9.e eVar) {
        h hVar;
        k kVar;
        xc.a aVar;
        if (eVar instanceof h) {
            hVar = (h) eVar;
            int i10 = hVar.f16028w;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                hVar.f16028w = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                hVar = new h(eVar);
            }
        } else {
            hVar = new h(eVar);
        }
        Object obj = hVar.f16026u;
        Object objF = d9.b.f();
        int i11 = hVar.f16028w;
        if (i11 == 0) {
            y8.y.b(obj);
            xc.a aVar2 = this.f15959e;
            hVar.f16024s = this;
            hVar.f16025t = aVar2;
            hVar.f16028w = 1;
            if (aVar2.d(null, hVar) == objF) {
                return objF;
            }
            kVar = this;
            aVar = aVar2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (xc.a) hVar.f16025t;
            kVar = (k) hVar.f16024s;
            y8.y.b(obj);
        }
        try {
            int i12 = kVar.f15960f + 1;
            kVar.f15960f = i12;
            if (i12 == 1) {
                kVar.f15961g = oc.k.d(kVar.f15957c, null, null, new i(null), 3, null);
            }
            n0 n0Var = n0.f23721a;
            return n0.f23721a;
        } finally {
            aVar.c(null);
        }
    }

    /* R930: reconstructed from app/src/main/smali/p4/k.smali:1618-1903.
     * State 0 calls r().c(cont) and converts the int result; the i.c(cont)
     * call (try_start_1) and its state-2 resume (try_start_0) share catchall_1,
     * which publishes p4.x(th, index) through the transformer l and rethrows
     * the same throwable.  JADX lost the "jVar.s = kVar; jVar.t = index;
     * state 2; i.c(cont)" tail, leaving iIntValue/kVar unassigned
     * (2602/2605/2607) and the method without a return (2612). */
    public final Object v(c9.e eVar) throws Throwable {
        j jVar;
        k kVar;
        if (eVar instanceof j) {
            jVar = (j) eVar;
            int i11 = jVar.f16036w;
            if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                jVar.f16036w = i11 - IntCompanionObject.MIN_VALUE;
            } else {
                jVar = new j(eVar);
            }
        } else {
            jVar = new j(eVar);
        }
        Object objC = jVar.f16034u;
        Object objF = d9.b.f();
        int i12 = jVar.f16036w;
        if (i12 == 0) {
            y8.y.b(objC);
            p4.t tVarR = r();
            jVar.f16032s = this;
            jVar.f16036w = 1;
            objC = tVarR.c(jVar);
            if (objC == objF) {
                return objF;
            }
            kVar = this;
        } else if (i12 == 1) {
            kVar = (k) jVar.f16032s;
            y8.y.b(objC);
        } else if (i12 == 2) {
            int iSaved = jVar.f16033t;
            kVar = (k) jVar.f16032s;
            try {
                y8.y.b(objC);
                return n0.f23721a;
            } catch (Throwable th) {
                kVar.f15962h.c(new p4.x(th, iSaved));
                throw th;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int iIntValue = ((Number) objC).intValue();
        try {
            jVar.f16032s = kVar;
            jVar.f16033t = iIntValue;
            jVar.f16036w = 2;
            if (kVar.f15963i.c(jVar) == objF) {
                return objF;
            }
        } catch (Throwable th) {
            kVar.f15962h.c(new p4.x(th, iIntValue));
            throw th;
        }
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:43:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a7, code lost:
    
        if (r11 == r1) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c0, code lost:
    
        if (r11 == r1) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(boolean z10, c9.e eVar) {
        C0308k c0308k;
        d0 d0Var;
        Object obj;
        boolean z11;
        k kVar;
        y8.v vVar;
        d0 d0Var2;
        if (eVar instanceof C0308k) {
            c0308k = (C0308k) eVar;
            int i10 = c0308k.f16042x;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                c0308k.f16042x = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                c0308k = new C0308k(eVar);
            }
        } else {
            c0308k = new C0308k(eVar);
        }
        Object objB = c0308k.f16040v;
        Object objF = d9.b.f();
        int i11 = c0308k.f16042x;
        if (i11 == 0) {
            y8.y.b(objB);
            d0 d0VarA = this.f15962h.a();
            if (d0VarA instanceof h0) {
                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
            }
            p4.t tVarR = r();
            c0308k.f16037s = this;
            c0308k.f16038t = d0VarA;
            c0308k.f16039u = z10;
            c0308k.f16042x = 1;
            Object objC = tVarR.c(c0308k);
            if (objC != objF) {
                d0Var = d0VarA;
                obj = objC;
                z11 = z10;
                kVar = this;
            }
            return objF;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                kVar = (k) c0308k.f16037s;
                y8.y.b(objB);
                vVar = (y8.v) objB;
                d0Var2 = (d0) vVar.a();
                if (((Boolean) vVar.b()).booleanValue()) {
                    kVar.f15962h.c(d0Var2);
                }
                return d0Var2;
            }
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kVar = (k) c0308k.f16037s;
            y8.y.b(objB);
            vVar = (y8.v) objB;
            d0Var2 = (d0) vVar.a();
            if (((Boolean) vVar.b()).booleanValue()) {
                kVar.f15962h.c(d0Var2);
            }
            return d0Var2;
        }
        boolean z12 = c0308k.f16039u;
        d0 d0Var3 = (d0) c0308k.f16038t;
        k kVar2 = (k) c0308k.f16037s;
        y8.y.b(objB);
        z11 = z12;
        kVar = kVar2;
        d0Var = d0Var3;
        obj = objB;
        int iIntValue = ((Number) obj).intValue();
        boolean z13 = d0Var instanceof p4.f;
        int iA = z13 ? d0Var.a() : -1;
        if (z13 && iIntValue == iA) {
            return d0Var;
        }
        if (z11) {
            p4.t tVarR2 = kVar.r();
            l lVar = new l(null);
            c0308k.f16037s = kVar;
            c0308k.f16038t = null;
            c0308k.f16042x = 2;
            objB = tVarR2.d(lVar, c0308k);
        } else {
            p4.t tVarR3 = kVar.r();
            m mVar = new m(kVar, iA, null);
            c0308k.f16037s = kVar;
            c0308k.f16038t = null;
            c0308k.f16042x = 3;
            objB = tVarR3.b(mVar, c0308k);
        }
        return objF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object x(c9.e eVar) {
        return g0.a(s(), eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:45:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:60:0x010d  */
    /* JADX WARN: Code duplicated, block: B:66:0x012c  */
    /* JADX WARN: Code duplicated, block: B:71:0x014d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0155  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:84:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /*
     * R929: reconstructed from app/src/main/smali/p4/k.smali:2427-3263.
     *
     * Register map: p0=this, p1=z boolean, p2=continuation p4.k$n, v0=continuation,
     * v1=coroutine sentinel, v2..v8 working locals.  Continuation slots:
     * s/t/u/v = payloads, w = boolean, x = hash, y = synthetic resume value,
     * A = state.  packed-switch 0..6 (3253-3262):
     *   0 :pswitch_6  z==true -> x(cont) state 1, else r().c(cont) state 3
     *   1 :pswitch_5  resume of x(cont)            -> :goto_2 hash + r().c, p4.f
     *   2 :pswitch_4  resume of t.c(cont)          -> :goto_4 build p4.f
     *   3 :pswitch_3  resume of t.c(cont) (z=false) -> :goto_5 wrap in p4.k$o lambda
     *   4 :pswitch_2  resume of t.b(lambda, cont)  -> :goto_6 return p4.f
     *   5 :pswitch_1  resume of p4.e.a(p4.d, cont) -> :goto_8
     *   6 :pswitch_0  resume of q(z, lambda, cont) -> :goto_a build p4.f
     *
     * The four p4.d handlers (catch_0 2651, catch_1 2719, catch_2 2826,
     * catch_3 2934) all jump to the shared :goto_7 recovery at 3062:
     *   new m9.o0(); save s/t/u/v/w = k, p4.d, o0, o0, z; state 5;
     *   v7.b (p4.e).a(p4.d, cont); m9.o0.p = value; new m9.m0();
     *   save s/t/u/v = p4.d, o0, m0, null; state 6;
     *   new p4.k$p(o0, k, m0, null); q(z, lambda, cont);
     *   `new p4.f(o0.p, hash(m0.p), m0.p)` (3128-3231).
     * catchall_0 (2563) and catchall_1 (3234) call y8.g.a(originalP4d, newer) and
     * rethrow the *original* p4.d, so exception identity is preserved.
     * `throws p4.d` is retained: the recovery feeds the caught p4.d to p4.e.a and
     * rethrows that same object.  JADX's outer `catch (p4.d)` fell through into
     * `kVar = r10` (an int), which is the reported "int cannot be converted to k".
     */
    public final Object y(boolean z10, c9.e eVar) throws p4.d {
        n nVar;
        if (eVar instanceof n) {
            nVar = (n) eVar;
            int i10 = nVar.A;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                nVar.A = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                nVar = new n(eVar);
            }
        } else {
            nVar = new n(eVar);
        }
        Object objY = nVar.f16057y;
        Object objF = d9.b.f();
        int i11 = nVar.A;
        p4.d dVar = null;
        m9.o0 o0Var = null;
        m9.m0 m0Var = null;
        Object objA = null;
        boolean enterGoto8 = false;
        if (i11 == 5) {
            z10 = nVar.f16055w;
            o0Var = (m9.o0) nVar.f16053u;
            dVar = (p4.d) nVar.f16052t;
            try {
                y8.y.b(objY);
                objA = objY;
                enterGoto8 = true;
            } catch (Throwable th) {
                // Smali catch_0 (2651) is typed Lp4/d;, but Java cannot write a
                // checked-exception handler around y8.y.b(Object) because the
                // recovered ResultKt.throwOnFailure declares no throws.  The
                // instanceof filter keeps the p4.d-only semantics; anything else
                // leaves through throwUnchecked unchanged.
                if (th instanceof p4.d) {
                    dVar = (p4.d) th;
                } else {
                    throw throwUnchecked(th);
                }
            }
        } else if (i11 == 6) {
            m0Var = (m9.m0) nVar.f16053u;
            o0Var = (m9.o0) nVar.f16052t;
            dVar = (p4.d) nVar.f16051s;
            try {
                y8.y.b(objY);
            } catch (Throwable th) {
                y8.g.a(dVar, th);
                throw dVar;
            }
            Object objP = o0Var.f14422p;
            return new p4.f(objP, objP != null ? objP.hashCode() : 0, m0Var.f14420p);
        } else {
            try {
                if (i11 == 0) {
                    y8.y.b(objY);
                    if (z10) {
                        nVar.f16051s = this;
                        nVar.f16055w = z10;
                        nVar.A = 1;
                        Object objX = x(nVar);
                        if (objX == objF) {
                            return objF;
                        }
                        int iHashCode = objX != null ? objX.hashCode() : 0;
                        p4.t tVar = r();
                        nVar.f16051s = this;
                        nVar.f16052t = objX;
                        nVar.f16055w = z10;
                        nVar.f16056x = iHashCode;
                        nVar.A = 2;
                        Object objC = tVar.c(nVar);
                        if (objC == objF) {
                            return objF;
                        }
                        return new p4.f(objX, iHashCode, ((Number) objC).intValue());
                    }
                    p4.t tVar2 = r();
                    nVar.f16051s = this;
                    nVar.f16055w = z10;
                    nVar.A = 3;
                    Object objC2 = tVar2.c(nVar);
                    if (objC2 == objF) {
                        return objF;
                    }
                    int iIntValue = ((Number) objC2).intValue();
                    p4.t tVar3 = r();
                    o oVar = new o(iIntValue, null);
                    nVar.f16051s = this;
                    nVar.f16055w = z10;
                    nVar.A = 4;
                    Object objB = tVar3.b(oVar, nVar);
                    if (objB == objF) {
                        return objF;
                    }
                    return (p4.f) objB;
                } else if (i11 == 1) {
                    z10 = nVar.f16055w;
                    y8.y.b(objY);
                    int iHashCode2 = objY != null ? objY.hashCode() : 0;
                    p4.t tVar4 = r();
                    nVar.f16051s = this;
                    nVar.f16052t = objY;
                    nVar.f16055w = z10;
                    nVar.f16056x = iHashCode2;
                    nVar.A = 2;
                    Object objC3 = tVar4.c(nVar);
                    if (objC3 == objF) {
                        return objF;
                    }
                    return new p4.f(objY, iHashCode2, ((Number) objC3).intValue());
                } else if (i11 == 2) {
                    int iHashCode3 = nVar.f16056x;
                    z10 = nVar.f16055w;
                    Object objValue = nVar.f16052t;
                    y8.y.b(objY);
                    return new p4.f(objValue, iHashCode3, ((Number) objY).intValue());
                } else if (i11 == 3) {
                    z10 = nVar.f16055w;
                    y8.y.b(objY);
                    int iIntValue2 = ((Number) objY).intValue();
                    p4.t tVar5 = r();
                    o oVar2 = new o(iIntValue2, null);
                    nVar.f16051s = this;
                    nVar.f16055w = z10;
                    nVar.A = 4;
                    Object objB2 = tVar5.b(oVar2, nVar);
                    if (objB2 == objF) {
                        return objF;
                    }
                    return (p4.f) objB2;
                } else if (i11 == 4) {
                    y8.y.b(objY);
                    return (p4.f) objY;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th) {
                // Smali catch_0/1/2/3 are typed Lp4/d;; see the state-5 note.
                if (th instanceof p4.d) {
                    dVar = (p4.d) th;
                } else {
                    throw throwUnchecked(th);
                }
            }
        }
        if (!enterGoto8) {
            o0Var = new m9.o0();
            nVar.f16051s = this;
            nVar.f16052t = dVar;
            nVar.f16053u = o0Var;
            nVar.f16054v = o0Var;
            nVar.f16055w = z10;
            nVar.A = 5;
            objA = this.f15956b.a(dVar, nVar);
            if (objA == objF) {
                return objF;
            }
        }
        o0Var.f14422p = objA;
        m0Var = new m9.m0();
        l9.l lVar = new p(o0Var, this, m0Var, null);
        nVar.f16051s = dVar;
        nVar.f16052t = o0Var;
        nVar.f16053u = m0Var;
        nVar.f16054v = null;
        nVar.A = 6;
        try {
            if (q(z10, lVar, nVar) == objF) {
                return objF;
            }
        } catch (Throwable th) {
            y8.g.a(dVar, th);
            throw dVar;
        }
        Object objP2 = o0Var.f14422p;
        return new p4.f(objP2, objP2 != null ? objP2.hashCode() : 0, m0Var.f14420p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object z(boolean z10, c9.e eVar) {
        return oc.i.g(this.f15957c.getCoroutineContext(), new q(z10, null), eVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object B(Object obj, boolean z10, c9.e eVar) {
        x xVar;
        m0 m0Var;
        if (eVar instanceof x) {
            xVar = (x) eVar;
            int i10 = xVar.f16093v;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                xVar.f16093v = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                xVar = new x(eVar);
            }
        } else {
            xVar = new x(eVar);
        }
        Object obj2 = xVar.f16091t;
        Object objF = d9.b.f();
        int i11 = xVar.f16093v;
        if (i11 == 0) {
            y8.y.b(obj2);
            m0 m0Var2 = new m0();
            f0 f0VarS = s();
            y yVar = new y(m0Var2, this, obj, z10, null);
            xVar.f16090s = m0Var2;
            xVar.f16093v = 1;
            if (f0VarS.e(yVar, xVar) == objF) {
                return objF;
            }
            m0Var = m0Var2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            m0Var = (m0) xVar.f16090s;
            y8.y.b(obj2);
        }
        return e9.b.c(m0Var.f14420p);
    }

    @Override // p4.i
    public Object a(l9.p pVar, c9.e eVar) {
        j0 j0Var = (j0) eVar.getContext().c(j0.a.C0303a.f15953p);
        if (j0Var != null) {
            j0Var.e(this);
        }
        return oc.i.g(new j0(j0Var, this), new t(pVar, null), eVar);
    }

    @Override // p4.i
    public rc.d getData() {
        return this.f15958d;
    }

    public final f0 s() {
        return (f0) this.f15964j.getValue();
    }
}
