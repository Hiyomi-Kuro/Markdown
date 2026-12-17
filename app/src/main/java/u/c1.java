package u;

import java.util.concurrent.CancellationException;
import s.e1;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c1 {
    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException __r977Rethrow(Throwable failure) throws T {
        throw (T) failure;
    }


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f19728a = new AtomicReference(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final xc.a f19729b = xc.c.b(false, 1, null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a1 f19730a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final oc.q1 f19731b;

        public a(a1 a1Var, oc.q1 q1Var) {
            this.f19730a = a1Var;
            this.f19731b = q1Var;
        }

        public final boolean a(a aVar) {
            return this.f19730a.compareTo(aVar.f19730a) >= 0;
        }

        public final void b() {
            this.f19731b.d(new b1());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.m implements l9.p {
        final /* synthetic */ l9.l A;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f19732t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f19733u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f19734v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f19735w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private /* synthetic */ Object f19736x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ a1 f19737y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ c1 f19738z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(a1 a1Var, c1 c1Var, l9.l lVar, c9.e eVar) {
            super(2, eVar);
            this.f19737y = a1Var;
            this.f19738z = c1Var;
            this.A = lVar;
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
            b bVar = new b(this.f19737y, this.f19738z, this.A, eVar);
            bVar.f19736x = obj;
            return bVar;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int, xc.a] */
        @Override // e9.a
        public final Object z(Object obj) {
            Object suspended = d9.b.f();
            int state = this.f19735w;
            c1 owner;
            xc.a lock;
            a token;
            Object callback;
            if (state == 0) {
                y8.y.b(obj);
                oc.j0 scope = (oc.j0) this.f19736x;
                c9.i.b context = scope.getCoroutineContext().c(oc.q1.f15017k);
                m9.t.b(context);
                token = new a(this.f19737y, (oc.q1) context);
                owner = this.f19738z;
                owner.g(token);
                lock = owner.f19729b;
                callback = this.A;
                this.f19736x = token; this.f19732t = lock;
                this.f19733u = callback; this.f19734v = owner;
                this.f19735w = 1;
                if (lock.d(null, this) == suspended) return suspended;
            } else if (state == 1) {
                owner = (c1) this.f19734v; lock = (xc.a) this.f19732t;
                token = (a) this.f19736x; callback = this.f19733u;
                y8.y.b(obj);
            } else if (state == 2) {
                owner = (c1) this.f19733u; lock = (xc.a) this.f19732t; token = (a) this.f19736x;
                try { y8.y.b(obj); }
                catch (Throwable failure) {
                    try { e1.a(owner.f19728a, token, null); }
                    finally { lock.c(null); }
                    throw __r977Rethrow(failure);
                }
                try { e1.a(owner.f19728a, token, null); }
                finally { lock.c(null); }
                return obj;
            } else throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            l9.l lVar = (l9.l) callback;
            this.f19736x = token; this.f19732t = lock;
            this.f19733u = owner; this.f19734v = null;
            this.f19735w = 2;
            Object result;
            try { result = lVar.m(this); }
            catch (Throwable failure) {
                try { e1.a(owner.f19728a, token, null); }
                finally { lock.c(null); }
                throw __r977Rethrow(failure);
            }
            if (result == suspended) return suspended;
            try { e1.a(owner.f19728a, token, null); }
            finally { lock.c(null); }
            return result;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends e9.m implements l9.p {
        final /* synthetic */ c1 A;
        final /* synthetic */ l9.p B;
        final /* synthetic */ Object C;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f19739t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f19740u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f19741v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f19742w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f19743x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private /* synthetic */ Object f19744y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ a1 f19745z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(a1 a1Var, c1 c1Var, l9.p pVar, Object obj, c9.e eVar) {
            super(2, eVar);
            this.f19745z = a1Var;
            this.A = c1Var;
            this.B = pVar;
            this.C = obj;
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
            c cVar = new c(this.f19745z, this.A, this.B, this.C, eVar);
            cVar.f19744y = obj;
            return cVar;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [int, xc.a] */
        @Override // e9.a
        public final Object z(Object obj) {
            Object suspended = d9.b.f();
            int state = this.f19743x;
            c1 owner;
            xc.a lock;
            a token;
            Object callback;
            if (state == 0) {
                y8.y.b(obj);
                oc.j0 scope = (oc.j0) this.f19744y;
                c9.i.b context = scope.getCoroutineContext().c(oc.q1.f15017k);
                m9.t.b(context);
                token = new a(this.f19745z, (oc.q1) context);
                owner = this.A;
                owner.g(token);
                lock = owner.f19729b;
                callback = this.B;
                this.f19744y = token; this.f19739t = lock;
                this.f19740u = callback; this.f19742w = owner;
                this.f19743x = 1;
                if (lock.d(null, this) == suspended) return suspended;
            } else if (state == 1) {
                owner = (c1) this.f19742w; lock = (xc.a) this.f19739t;
                token = (a) this.f19744y; callback = this.f19740u;
                y8.y.b(obj);
            } else if (state == 2) {
                owner = (c1) this.f19740u; lock = (xc.a) this.f19739t; token = (a) this.f19744y;
                try { y8.y.b(obj); }
                catch (Throwable failure) {
                    try { e1.a(owner.f19728a, token, null); }
                    finally { lock.c(null); }
                    throw __r977Rethrow(failure);
                }
                try { e1.a(owner.f19728a, token, null); }
                finally { lock.c(null); }
                return obj;
            } else throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            l9.p pVar = (l9.p) callback;
            this.f19744y = token; this.f19739t = lock;
            this.f19740u = owner; this.f19742w = null;
            this.f19743x = 2;
            Object result;
            try { result = pVar.u(this.C, this); }
            catch (Throwable failure) {
                try { e1.a(owner.f19728a, token, null); }
                finally { lock.c(null); }
                throw __r977Rethrow(failure);
            }
            if (result == suspended) return suspended;
            try { e1.a(owner.f19728a, token, null); }
            finally { lock.c(null); }
            return result;
        }
    }

    public static /* synthetic */ Object e(c1 c1Var, a1 a1Var, l9.l lVar, c9.e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            a1Var = a1.Default;
        }
        return c1Var.d(a1Var, lVar, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(a aVar) {
        a aVar2;
        do {
            aVar2 = (a) this.f19728a.get();
            if (aVar2 != null && !aVar.a(aVar2)) {
                throw new CancellationException("Current mutation had a higher priority");
            }
        } while (!e1.a(this.f19728a, aVar2, aVar));
        if (aVar2 != null) {
            aVar2.b();
        }
    }

    public final Object d(a1 a1Var, l9.l lVar, c9.e eVar) {
        return oc.k0.f(new b(a1Var, this, lVar, null), eVar);
    }

    public final Object f(Object obj, a1 a1Var, l9.p pVar, c9.e eVar) {
        return oc.k0.f(new c(a1Var, this, pVar, obj, null), eVar);
    }
}
