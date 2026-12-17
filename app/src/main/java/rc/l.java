package rc;

import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.IntCompanionObject;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class l {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f17462s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f17463t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f17464u;

        a(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f17463t = obj;
            this.f17464u |= IntCompanionObject.MIN_VALUE;
            return l.c(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b implements d {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ d f17465p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ l9.q f17466q;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public final class a extends e9.d {

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            /* synthetic */ Object f17467s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f17468t;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            Object f17470v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            Object f17471w;

            public a(c9.e eVar) {
                super(eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                this.f17467s = obj;
                this.f17468t |= IntCompanionObject.MIN_VALUE;
                return b.this.a(null, this);
            }
        }

        public b(d dVar, l9.q qVar) {
            this.f17465p = dVar;
            this.f17466q = qVar;
        }

        /* JADX WARN: Code duplicated, block: B:35:0x0088  */
        /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // rc.d
        public Object a(e eVar, c9.e eVar2) {
            a aVar;
            b bVar;
            i0 i0Var;
            l9.q qVar;
            sc.q qVar2;
            Throwable th;
            sc.q qVar3;
            Object objL;
            if (eVar2 instanceof a) {
                aVar = (a) eVar2;
                int i10 = aVar.f17468t;
                if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                    aVar.f17468t = i10 - IntCompanionObject.MIN_VALUE;
                } else {
                    aVar = new a(eVar2);
                }
            } else {
                aVar = new a(eVar2);
            }
            Object obj = aVar.f17467s;
            Object objF = d9.b.f();
            int i11 = aVar.f17468t;
            if (i11 == 0) {
                y8.y.b(obj);
                try {
                    d dVar = this.f17465p;
                    aVar.f17470v = this;
                    aVar.f17471w = eVar;
                    aVar.f17468t = 1;
                    if (dVar.a(eVar, aVar) != objF) {
                        bVar = this;
                        qVar2 = new sc.q(eVar, aVar.getContext());
                        l9.q qVar4 = bVar.f17466q;
                        aVar.f17470v = qVar2;
                        aVar.f17471w = null;
                        aVar.f17468t = 3;
                        m9.r.a(6);
                        objL = qVar4.l(qVar2, null, aVar);
                        m9.r.a(7);
                        if (objL != objF) {
                            qVar3 = qVar2;
                            qVar3.A();
                            return n0.f23721a;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bVar = this;
                    i0Var = new i0(th);
                    qVar = bVar.f17466q;
                    aVar.f17470v = th;
                    aVar.f17471w = null;
                    aVar.f17468t = 2;
                    Object resumed = l.c(i0Var, qVar, th, aVar);
                    if (resumed == objF) {
                        return resumed;
                    }
                    throw throwUnchecked(th);
                }
                return objF;
            }
            if (i11 != 1) {
                if (i11 == 2) {
                    Throwable th3 = (Throwable) aVar.f17470v;
                    y8.y.b(obj);
                    throw throwUnchecked(th3);
                }
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                qVar3 = (sc.q) aVar.f17470v;
                try {
                    y8.y.b(obj);
                    qVar3.A();
                    return n0.f23721a;
                } catch (Throwable th4) {
                    th = th4;
                    qVar3.A();
                    throw throwUnchecked(th);
                }
            }
            eVar = (e) aVar.f17471w;
            bVar = (b) aVar.f17470v;
            try {
                y8.y.b(obj);
                qVar2 = new sc.q(eVar, aVar.getContext());
                try {
                    l9.q qVar5 = bVar.f17466q;
                    aVar.f17470v = qVar2;
                    aVar.f17471w = null;
                    aVar.f17468t = 3;
                    m9.r.a(6);
                    objL = qVar5.l(qVar2, null, aVar);
                    m9.r.a(7);
                    if (objL != objF) {
                        qVar3 = qVar2;
                        qVar3.A();
                        return n0.f23721a;
                    }
                    return objF;
                } catch (Throwable th5) {
                    th = th5;
                    qVar3 = qVar2;
                    qVar3.A();
                    throw throwUnchecked(th);
                }
            } catch (Throwable th6) {
                th = th6;
                i0Var = new i0(th);
                qVar = bVar.f17466q;
                aVar.f17470v = th;
                aVar.f17471w = null;
                aVar.f17468t = 2;
                Object resumed = l.c(i0Var, qVar, th, aVar);
                if (resumed == objF) {
                    return resumed;
                }
                throw throwUnchecked(th);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c implements d {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ l9.p f17472p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ d f17473q;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public final class a extends e9.d {

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            /* synthetic */ Object f17474s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f17475t;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            Object f17477v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            Object f17478w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            Object f17479x;

            public a(c9.e eVar) {
                super(eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                this.f17474s = obj;
                this.f17475t |= IntCompanionObject.MIN_VALUE;
                return c.this.a(null, this);
            }
        }

        public c(l9.p pVar, d dVar) {
            this.f17472p = pVar;
            this.f17473q = dVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0080, code lost:
        
            if (r7.a(r2, r0) == r1) goto L27;
         */
        @Override // rc.d
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object a(e eVar, c9.e eVar2) {
            a aVar;
            Throwable th;
            sc.q qVar;
            c cVar;
            e eVar3;
            if (eVar2 instanceof a) {
                aVar = (a) eVar2;
                int i10 = aVar.f17475t;
                if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                    aVar.f17475t = i10 - IntCompanionObject.MIN_VALUE;
                } else {
                    aVar = new a(eVar2);
                }
            } else {
                aVar = new a(eVar2);
            }
            Object obj = aVar.f17474s;
            Object objF = d9.b.f();
            int i11 = aVar.f17475t;
            if (i11 != 0) {
                if (i11 == 1) {
                    qVar = (sc.q) aVar.f17479x;
                    eVar3 = (e) aVar.f17478w;
                    cVar = (c) aVar.f17477v;
                    try {
                        y8.y.b(obj);
                        qVar.A();
                        d dVar = cVar.f17473q;
                        aVar.f17477v = null;
                        aVar.f17478w = null;
                        aVar.f17479x = null;
                        aVar.f17475t = 2;
                    } catch (Throwable th2) {
                        th = th2;
                        qVar.A();
                        throw throwUnchecked(th);
                    }
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(obj);
                }
                return n0.f23721a;
            }
            y8.y.b(obj);
            sc.q qVar2 = new sc.q(eVar, aVar.getContext());
            try {
                l9.p pVar = this.f17472p;
                aVar.f17477v = this;
                aVar.f17478w = eVar;
                aVar.f17479x = qVar2;
                aVar.f17475t = 1;
                m9.r.a(6);
                Object objU = pVar.u(qVar2, aVar);
                m9.r.a(7);
                if (objU != objF) {
                    cVar = this;
                    eVar3 = eVar;
                    qVar = qVar2;
                    qVar.A();
                    d dVar2 = cVar.f17473q;
                    aVar.f17477v = null;
                    aVar.f17478w = null;
                    aVar.f17479x = null;
                    aVar.f17475t = 2;
                }
                return objF;
            } catch (Throwable th3) {
                th = th3;
                qVar = qVar2;
                qVar.A();
                throw throwUnchecked(th);
            }
        }
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable failure) throws T {
        throw (T) failure;
    }

    public static final void b(e eVar) throws Throwable {
        if (eVar instanceof i0) {
            throw ((i0) eVar).f17457p;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(e eVar, l9.q qVar, Throwable th, c9.e eVar2) {
        a aVar;
        if (eVar2 instanceof a) {
            aVar = (a) eVar2;
            int i10 = aVar.f17464u;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                aVar.f17464u = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                aVar = new a(eVar2);
            }
        } else {
            aVar = new a(eVar2);
        }
        Object obj = aVar.f17463t;
        Object objF = d9.b.f();
        int i11 = aVar.f17464u;
        try {
            if (i11 == 0) {
                y8.y.b(obj);
                aVar.f17462s = th;
                aVar.f17464u = 1;
                if (qVar.l(eVar, th, aVar) == objF) {
                    return objF;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) aVar.f17462s;
                y8.y.b(obj);
            }
            return n0.f23721a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                y8.g.a(th2, th);
            }
            throw th2;
        }
    }

    public static final d d(d dVar, l9.q qVar) {
        return new b(dVar, qVar);
    }

    public static final d e(d dVar, l9.p pVar) {
        return new c(pVar, dVar);
    }
}
