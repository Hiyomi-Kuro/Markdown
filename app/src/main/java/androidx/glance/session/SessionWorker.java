package androidx.glance.session;

import android.content.Context;
import android.util.Log;
import androidx.work.CoroutineWorker;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import c9.e;
import e9.d;
import e9.m;
import j5.g;
import j5.i;
import j5.o;
import j5.q;
import j5.r;
import j5.s;
import kotlin.Metadata;
import kotlin.jvm.internal.IntCompanionObject;
import l9.l;
import l9.p;
import m9.k;
import m9.v;
import oc.d2;
import oc.f0;
import oc.j0;
import oc.q1;
import oc.v1;
import oc.x0;
import y8.n0;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 *2\u00020\u0001:\u0001+B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R \u0010\u000b\u001a\u00020\n8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R*\u0010)\u001a\u0004\u0018\u00010\"8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b#\u0010$\u0012\u0004\b(\u0010\u001d\u001a\u0004\b%\u0010&\"\u0004\b\u001f\u0010'¨\u0006,"}, d2 = {"Landroidx/glance/session/SessionWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "Lj5/i;", "sessionManager", "Lj5/q;", "timeouts", "Loc/f0;", "coroutineContext", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lj5/i;Lj5/q;Loc/f0;)V", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/ListenableWorker$a;", "r", "(Lc9/e;)Ljava/lang/Object;", "x", "Landroidx/work/WorkerParameters;", "y", "Lj5/i;", "z", "Lj5/q;", "A", "Loc/f0;", "s", "()Loc/f0;", "getCoroutineContext$annotations", "()V", "", "B", "Ljava/lang/String;", "key", "Loc/q1;", "C", "Loc/q1;", "getEffectJob$glance_release", "()Loc/q1;", "(Loc/q1;)V", "getEffectJob$glance_release$annotations", "effectJob", "D", "a", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SessionWorker extends CoroutineWorker {
    public static final int E = 8;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final f0 coroutineContext;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final String key;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private q1 effectJob;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final WorkerParameters params;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final i sessionManager;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final q timeouts;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        /* synthetic */ Object f4923s;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f4925u;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ SessionWorker t;

        b(SessionWorker sessionWorker, e eVar) {
            super(eVar);
            this.t = sessionWorker;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f4923s = obj;
            this.f4925u |= IntCompanionObject.MIN_VALUE;
            return this.t.r(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends m implements p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f4926t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f4927u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ SessionWorker v;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends m implements l {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f4929t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ r f4930u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ SessionWorker f4931v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(r rVar, SessionWorker sessionWorker, e eVar) {
                super(1, eVar);
                this.f4930u = rVar;
                this.f4931v = sessionWorker;
            }

            public final e D(e eVar) {
                return new a(this.f4930u, this.f4931v, eVar);
            }

            /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
            public final Object m(e eVar) {
                return ((a) D(eVar)).z(n0.f23721a);
            }

            @Override
            public Object m(Object codexArg1) {
                return m((e) codexArg1);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                d9.b.f();
                if (this.f4929t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y.b(obj);
                this.f4930u.E(this.f4931v.timeouts.b());
                return n0.f23721a;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class b extends m implements l {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            Object f4932t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f4933u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ SessionWorker f4934v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ r f4935w;

            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class a extends v implements l9.a {

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ SessionWorker f4936q;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(SessionWorker sessionWorker) {
                    super(0);
                    this.f4936q = sessionWorker;
                }

                @Override // l9.a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final q1 b() {
                    oc.y yVarB = v1.b(null, 1, null);
                    this.f4936q.B(yVarB);
                    return yVarB;
                }
            }

            /* JADX INFO: renamed from: androidx.glance.session.SessionWorker$c$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class C0074b extends m implements p {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                int f4937t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                final /* synthetic */ SessionWorker f4938u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                final /* synthetic */ g f4939v;

                /* JADX INFO: renamed from: androidx.glance.session.SessionWorker$c$b$b$a */
                /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
                static final class a extends m implements p {

                    /* JADX INFO: renamed from: t, reason: collision with root package name */
                    int f4940t;

                    /* JADX INFO: renamed from: u, reason: collision with root package name */
                    private /* synthetic */ Object f4941u;

                    /* JADX INFO: renamed from: v, reason: collision with root package name */
                    final /* synthetic */ g f4942v;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    a(g gVar, e eVar) {
                        super(2, eVar);
                        this.f4942v = gVar;
                    }

                    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
                    public final Object u(j5.l lVar, e eVar) {
                        return ((a) a(lVar, eVar)).z(n0.f23721a);
                    }

                    @Override
                    public Object u(Object codexArg1, Object codexArg2) {
                        return u((j5.l) codexArg1, (e) codexArg2);
                    }

                    @Override // e9.a
                    public final e a(Object obj, e eVar) {
                        a aVar = new a(this.f4942v, eVar);
                        aVar.f4941u = obj;
                        return aVar;
                    }

                    @Override // e9.a
                    public final Object z(Object obj) {
                        Object objF = d9.b.f();
                        int i10 = this.f4940t;
                        if (i10 == 0) {
                            y.b(obj);
                            j5.l lVar = (j5.l) this.f4941u;
                            String strC = this.f4942v.c();
                            this.f4940t = 1;
                            if (lVar.d(strC, this) == objF) {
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

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0074b(SessionWorker sessionWorker, g gVar, e eVar) {
                    super(2, eVar);
                    this.f4938u = sessionWorker;
                    this.f4939v = gVar;
                }

                /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
                public final Object u(j0 j0Var, e eVar) {
                    return ((C0074b) a(j0Var, eVar)).z(n0.f23721a);
                }

                @Override
                public Object u(Object codexArg1, Object codexArg2) {
                    return u((j0) codexArg1, (e) codexArg2);
                }

                @Override // e9.a
                public final e a(Object obj, e eVar) {
                    return new C0074b(this.f4938u, this.f4939v, eVar);
                }

                @Override // e9.a
                public final Object z(Object obj) {
                    Object objF = d9.b.f();
                    int i10 = this.f4937t;
                    if (i10 == 0) {
                        y.b(obj);
                        i iVar = this.f4938u.sessionManager;
                        a aVar = new a(this.f4939v, null);
                        this.f4937t = 1;
                        if (iVar.b(aVar, this) == objF) {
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

            /* JADX INFO: renamed from: androidx.glance.session.SessionWorker$c$b$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class C0075c extends m implements p {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                int f4943t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                private /* synthetic */ Object f4944u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                final /* synthetic */ SessionWorker f4945v;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0075c(SessionWorker sessionWorker, e eVar) {
                    super(2, eVar);
                    this.f4945v = sessionWorker;
                }

                /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
                public final Object u(j5.l lVar, e eVar) {
                    return ((C0075c) a(lVar, eVar)).z(n0.f23721a);
                }

                @Override
                public Object u(Object codexArg1, Object codexArg2) {
                    return u((j5.l) codexArg1, (e) codexArg2);
                }

                @Override // e9.a
                public final e a(Object obj, e eVar) {
                    C0075c c0075c = new C0075c(this.f4945v, eVar);
                    c0075c.f4944u = obj;
                    return c0075c;
                }

                @Override // e9.a
                public final Object z(Object obj) {
                    d9.b.f();
                    if (this.f4943t != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y.b(obj);
                    return ((j5.l) this.f4944u).b(this.f4945v.key);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(SessionWorker sessionWorker, r rVar, e eVar) {
                super(1, eVar);
                this.f4934v = sessionWorker;
                this.f4935w = rVar;
            }

            public final e D(e eVar) {
                return new b(this.f4934v, this.f4935w, eVar);
            }

            /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
            public final Object m(e eVar) {
                return ((b) D(eVar)).z(n0.f23721a);
            }

            @Override
            public Object m(Object codexArg1) {
                return m((e) codexArg1);
            }

            /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Code restructure failed: missing block: B:36:0x00e2, code lost:
            
                if (oc.i.g(r14, r0, r13) == r1) goto L46;
             */
            @Override // e9.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object z(Object obj) {
                g gVar;
                Object objF = d9.b.f();
                int i10 = this.f4933u;
                if (i10 == 0) {
                    y.b(obj);
                    i iVar = this.f4934v.sessionManager;
                    C0075c c0075c = new C0075c(this.f4934v, null);
                    this.f4933u = 1;
                    obj = iVar.b(c0075c, this);
                    if (obj == objF) {
                        return objF;
                    }
                    gVar = (g) obj;
                } else if (i10 == 1) {
                    y.b(obj);
                    gVar = (g) obj;
                } else if (i10 == 2) {
                    gVar = (g) this.f4932t;
                    try {
                        y.b(obj);
                    } catch (Throwable th2) {
                        C0074b c0074b = new C0074b(this.f4934v, gVar, null);
                        this.f4932t = th2;
                        this.f4933u = 4;
                        if (oc.i.g(d2.f14960q, c0074b, this) == objF) {
                            return objF;
                        }
                        throw throwUnchecked(th2);
                    }
                } else if (i10 == 3) {
                    y.b(obj);
                    return ListenableWorker.a.c();
                } else if (i10 == 4) {
                    Throwable th4 = (Throwable) this.f4932t;
                    y.b(obj);
                    throw throwUnchecked(th4);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                if (gVar == null) {
                    if (this.f4934v.params.e() == 0) {
                        throw new IllegalStateException(("No session available for key " + this.f4934v.key).toString());
                    }
                    Log.w("GlanceSessionWorker", "SessionWorker attempted restart but Session is not available for " + this.f4934v.key);
                    return ListenableWorker.a.c();
                }
                try {
                    r rVar = this.f4935w;
                    Context contextA = this.f4934v.a();
                    q qVar = this.f4934v.timeouts;
                    a aVar = new a(this.f4934v);
                    this.f4932t = gVar;
                    this.f4933u = 2;
                    obj = j5.m.b(rVar, contextA, gVar, qVar, aVar, this);
                    if (obj == objF) {
                        return objF;
                    }
                } catch (Throwable th3) {
                    C0074b c0074b2 = new C0074b(this.f4934v, gVar, null);
                    this.f4932t = th3;
                    this.f4933u = 4;
                    if (oc.i.g(d2.f14960q, c0074b2, this) == objF) {
                        return objF;
                    }
                    throw throwUnchecked(th3);
                }
                C0074b c0074b3 = new C0074b(this.f4934v, gVar, null);
                this.f4932t = null;
                this.f4933u = 3;
                if (oc.i.g(d2.f14960q, c0074b3, this) == objF) {
                    return objF;
                }
                return ListenableWorker.a.c();
            }

            @SuppressWarnings("unchecked")
            private static <T extends Throwable> RuntimeException throwUnchecked(Throwable th) throws T {
                throw (T) th;
            }
        }

        c(SessionWorker sessionWorker, e eVar) {
            super(2, eVar);
            this.v = sessionWorker;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(r rVar, e eVar) {
            return ((c) a(rVar, eVar)).z(n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((r) codexArg1, (e) codexArg2);
        }

        @Override // e9.a
        public final e a(Object obj, e eVar) {
            c cVar = new c(this.v, eVar);
            cVar.f4927u = obj;
            return cVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f4926t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y.b(obj);
                return obj;
            }
            y.b(obj);
            r rVar = (r) this.f4927u;
            Context contextA = this.v.a();
            a aVar = new a(rVar, this.v, null);
            b bVar = new b(this.v, rVar, null);
            this.f4926t = 1;
            Object objA = j5.e.a(contextA, aVar, bVar, this);
            return objA == objF ? objF : objA;
        }
    }

    public /* synthetic */ SessionWorker(Context context, WorkerParameters workerParameters, i iVar, q qVar, f0 f0Var, int i10, k kVar) {
        this(context, workerParameters, (i10 & 4) != 0 ? j5.k.a() : iVar, (i10 & 8) != 0 ? new q(0L, 0L, 0L, null, 15, null) : qVar, (i10 & 16) != 0 ? x0.c() : f0Var);
    }

    public final void B(q1 q1Var) {
        this.effectJob = q1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public Object r(e eVar) {
        b bVar;
        if (eVar instanceof b) {
            bVar = (b) eVar;
            int i10 = bVar.f4925u;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                bVar.f4925u = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                bVar = new b(this, eVar);
            }
        } else {
            bVar = new b(this, eVar);
        }
        Object objD = bVar.f4923s;
        Object objF = d9.b.f();
        int i11 = bVar.f4925u;
        if (i11 == 0) {
            y.b(objD);
            o oVarD = this.timeouts.d();
            c cVar = new c(this, null);
            bVar.f4925u = 1;
            objD = s.d(oVarD, cVar, bVar);
            if (objD == objF) {
                return objF;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y.b(objD);
        }
        ListenableWorker.a aVar = (ListenableWorker.a) objD;
        return aVar == null ? ListenableWorker.a.d(new androidx.work.b.a().e("TIMEOUT_EXIT_REASON", true).a()) : aVar;
    }

    @Override // androidx.work.CoroutineWorker
    /* JADX INFO: renamed from: s, reason: from getter */
    public f0 getCoroutineContext() {
        return this.coroutineContext;
    }

    public SessionWorker(Context context, WorkerParameters workerParameters, i iVar, q qVar, f0 f0Var) {
        super(context, workerParameters);
        this.params = workerParameters;
        this.sessionManager = iVar;
        this.timeouts = qVar;
        this.coroutineContext = f0Var;
        String strI = g().i(iVar.a());
        if (strI == null) {
            throw new IllegalStateException("SessionWorker must be started with a key");
        }
        this.key = strI;
    }

    public SessionWorker(Context context, WorkerParameters workerParameters) {
        this(context, workerParameters, j5.k.a(), null, null, 24, null);
    }
}
