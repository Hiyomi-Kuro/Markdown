package j5;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.IntCompanionObject;
import m9.t;
import m9.v;
import oc.j0;
import oc.k0;
import oc.q1;
import oc.t0;
import s.e1;
import y8.n0;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f12827t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f12828u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ l9.p f12829v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ o f12830w;

        /* JADX INFO: renamed from: j5.s$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0236a extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f12831t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private /* synthetic */ Object f12832u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ l9.p f12833v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ o f12834w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ j0 f12835x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            final /* synthetic */ AtomicReference f12836y;

            /* JADX INFO: renamed from: j5.s$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            public static final class C0237a implements r, j0 {

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                private final /* synthetic */ j0 f12837p;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                private final AtomicReference f12838q = new AtomicReference(null);

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                final /* synthetic */ o f12839r;

                /* JADX INFO: renamed from: s, reason: collision with root package name */
                final /* synthetic */ j0 f12840s;

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                final /* synthetic */ l9.p f12841t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                final /* synthetic */ AtomicReference f12842u;

                /* JADX INFO: renamed from: j5.s$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
                static final class C0238a extends v implements l9.l {

                    /* JADX INFO: renamed from: q, reason: collision with root package name */
                    final /* synthetic */ long f12843q;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0238a(long j10) {
                        super(1);
                        this.f12843q = j10;
                    }

                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Long a(Long l10) {
                        if (l10 == null) {
                            throw new IllegalStateException("Start the timer with startTimer before calling addTime");
                        }
                        if (mc.a.I(this.f12843q)) {
                            return Long.valueOf(l10.longValue() + mc.a.u(this.f12843q));
                        }
                        throw new IllegalArgumentException("Cannot call addTime with a negative duration");
                    }

                    @Override // l9.l
                    public final Object m(Object obj) {
                        return a((Long) obj);
                    }
                }

                /* JADX INFO: renamed from: j5.s$a$a$a$b */
                /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
                static final class b extends e9.m implements l9.p {

                    final C0237a u;

                    /* JADX INFO: renamed from: t, reason: collision with root package name */
                    int f12844t;

                    /* JADX INFO: renamed from: v, reason: collision with root package name */
                    final /* synthetic */ o f12846v;

                    /* JADX INFO: renamed from: w, reason: collision with root package name */
                    final /* synthetic */ j0 f12847w;

                    /* JADX INFO: renamed from: x, reason: collision with root package name */
                    final /* synthetic */ l9.p f12848x;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    b(C0237a c0237a, o oVar, j0 j0Var, l9.p pVar, c9.e eVar) {
                        super(2, eVar);
                        this.u = c0237a;
                        this.f12846v = oVar;
                        this.f12847w = j0Var;
                        this.f12848x = pVar;
                    }

                    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
                    public final Object D(j0 j0Var, c9.e eVar) {
                        return ((b) a(j0Var, eVar)).z(n0.f23721a);
                    }

                    @Override // l9.p
                    public final Object u(Object obj, Object obj2) {
                        return D((j0) obj, (c9.e) obj2);
                    }

                    @Override // e9.a
                    public final c9.e a(Object obj, c9.e eVar) {
                        return new b(this.u, this.f12846v, this.f12847w, this.f12848x, eVar);
                    }

                    @Override // e9.a
                    public final Object z(Object obj) {
                        long jU;
                        Object objF = d9.b.f();
                        int i10 = this.f12844t;
                        if (i10 != 0 && i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        y.b(obj);
                        do {
                            Object obj2 = this.u.f12838q.get();
                            t.b(obj2);
                            if (((Number) obj2).longValue() <= this.f12846v.a()) {
                                k0.d(this.f12847w, new p("Timed out of executing block.", this.f12848x.hashCode()));
                                return n0.f23721a;
                            }
                            jU = this.u.u();
                            this.f12844t = 1;
                        } while (t0.c(jU, this) != objF);
                        return objF;
                    }
                }

                C0237a(j0 j0Var, o oVar, j0 j0Var2, l9.p pVar, AtomicReference atomicReference) {
                    this.f12839r = oVar;
                    this.f12840s = j0Var2;
                    this.f12841t = pVar;
                    this.f12842u = atomicReference;
                    this.f12837p = j0Var;
                }

                @Override // j5.r
                public void E(long j10) {
                    if (mc.a.u(j10) <= 0) {
                        k0.d(this.f12840s, new p("Timed out immediately", this.f12841t.hashCode()));
                        return;
                    }
                    if (mc.a.m(u(), j10) < 0) {
                        return;
                    }
                    this.f12838q.set(Long.valueOf(this.f12839r.a() + mc.a.u(j10)));
                    AtomicReference atomicReference = this.f12842u;
                    j0 j0Var = this.f12840s;
                    q1 q1Var = (q1) atomicReference.getAndSet(oc.k.d(j0Var, null, null, new b(this, this.f12839r, j0Var, this.f12841t, null), 3, null));
                    if (q1Var != null) {
                        q1.a.a(q1Var, null, 1, null);
                    }
                }

                @Override // oc.j0
                public c9.i getCoroutineContext() {
                    return this.f12837p.getCoroutineContext();
                }

                @Override // j5.r
                public void l(long j10) {
                    s.b(this.f12838q, new C0238a(j10));
                }

                @Override // j5.r
                public long u() {
                    Long l10 = (Long) this.f12838q.get();
                    if (l10 == null) {
                        return mc.a.f14497q.a();
                    }
                    long jLongValue = l10.longValue() - this.f12839r.a();
                    mc.a.C0273a c0273a = mc.a.f14497q;
                    return mc.c.t(jLongValue, mc.d.MILLISECONDS);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0236a(l9.p pVar, o oVar, j0 j0Var, AtomicReference atomicReference, c9.e eVar) {
                super(2, eVar);
                this.f12833v = pVar;
                this.f12834w = oVar;
                this.f12835x = j0Var;
                this.f12836y = atomicReference;
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object D(j0 j0Var, c9.e eVar) {
                return ((C0236a) a(j0Var, eVar)).z(n0.f23721a);
            }

            @Override // l9.p
            public final Object u(Object obj, Object obj2) {
                return D((j0) obj, (c9.e) obj2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                C0236a c0236a = new C0236a(this.f12833v, this.f12834w, this.f12835x, this.f12836y, eVar);
                c0236a.f12832u = obj;
                return c0236a;
            }

            @Override // e9.a
            public final Object z(Object obj) {
                Object objF = d9.b.f();
                int i10 = this.f12831t;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y.b(obj);
                    return obj;
                }
                y.b(obj);
                C0237a c0237a = new C0237a((j0) this.f12832u, this.f12834w, this.f12835x, this.f12833v, this.f12836y);
                l9.p pVar = this.f12833v;
                this.f12831t = 1;
                Object objU = pVar.u(c0237a, this);
                return objU == objF ? objF : objU;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l9.p pVar, o oVar, c9.e eVar) {
            super(2, eVar);
            this.f12829v = pVar;
            this.f12830w = oVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(j0 j0Var, c9.e eVar) {
            return ((a) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return D((j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            a aVar = new a(this.f12829v, this.f12830w, eVar);
            aVar.f12828u = obj;
            return aVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            AtomicReference atomicReference;
            Object objF = d9.b.f();
            int i10 = this.f12827t;
            if (i10 == 0) {
                y.b(obj);
                j0 j0Var = (j0) this.f12828u;
                AtomicReference atomicReference2 = new AtomicReference(null);
                C0236a c0236a = new C0236a(this.f12829v, this.f12830w, j0Var, atomicReference2, null);
                this.f12828u = atomicReference2;
                this.f12827t = 1;
                obj = k0.f(c0236a, this);
                if (obj == objF) {
                    return objF;
                }
                atomicReference = atomicReference2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                atomicReference = (AtomicReference) this.f12828u;
                y.b(obj);
            }
            q1 q1Var = (q1) atomicReference.get();
            if (q1Var != null) {
                q1.a.a(q1Var, null, 1, null);
            }
            return obj;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f12849s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f12850t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f12851u;

        b(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f12850t = obj;
            this.f12851u |= IntCompanionObject.MIN_VALUE;
            return s.d(null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(AtomicReference atomicReference, l9.l lVar) {
        Object obj;
        do {
            obj = atomicReference.get();
        } while (!e1.a(atomicReference, obj, lVar.m(obj)));
    }

    public static final Object c(o oVar, l9.p pVar, c9.e eVar) {
        return k0.f(new a(pVar, oVar, null), eVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(o oVar, l9.p pVar, c9.e eVar) {
        b bVar;
        if (eVar instanceof b) {
            bVar = (b) eVar;
            int i10 = bVar.f12851u;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                bVar.f12851u = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                bVar = new b(eVar);
            }
        } else {
            bVar = new b(eVar);
        }
        Object obj = bVar.f12850t;
        Object objF = d9.b.f();
        int i11 = bVar.f12851u;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y.b(obj);
                return obj;
            }
            y.b(obj);
            bVar.f12849s = pVar;
            bVar.f12851u = 1;
            Object objC = c(oVar, pVar, bVar);
            return objC == objF ? objF : objC;
        } catch (p e10) {
            if (e10.b() == pVar.hashCode()) {
                return null;
            }
            throw e10;
        }
    }
}
