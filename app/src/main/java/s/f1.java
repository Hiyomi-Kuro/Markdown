package s;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f1 {
    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException __r977Rethrow(Throwable failure) throws T {
        throw (T) failure;
    }


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f17673a = new AtomicReference(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final xc.a f17674b = xc.c.b(false, 1, null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c1 f17675a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final oc.q1 f17676b;

        public a(c1 c1Var, oc.q1 q1Var) {
            this.f17675a = c1Var;
            this.f17676b = q1Var;
        }

        public final boolean a(a aVar) {
            return this.f17675a.compareTo(aVar.f17675a) >= 0;
        }

        public final void b() {
            this.f17676b.d(new d1());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.m implements l9.p {
        final /* synthetic */ l9.l A;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f17677t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f17678u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f17679v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f17680w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private /* synthetic */ Object f17681x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ c1 f17682y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ f1 f17683z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(c1 c1Var, f1 f1Var, l9.l lVar, c9.e eVar) {
            super(2, eVar);
            this.f17682y = c1Var;
            this.f17683z = f1Var;
            this.A = lVar;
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
            b bVar = new b(this.f17682y, this.f17683z, this.A, eVar);
            bVar.f17681x = obj;
            return bVar;
        }

        private static void __r977Finish(f1 owner, a mutation, xc.a lock) {
            try {
                e1.a(owner.f17673a, mutation, null);
            } finally {
                lock.c(null);
            }
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object suspended = d9.b.f();
            int state = this.f17680w;
            f1 owner;
            a mutation;
            xc.a lock;
            l9.l action;
            if (state == 0) {
                y8.y.b(obj);
                oc.j0 scope = (oc.j0) this.f17681x;
                c9.i.b context = scope.getCoroutineContext().c(oc.q1.f15017k);
                m9.t.b(context);
                mutation = new a(this.f17682y, (oc.q1) context);
                owner = this.f17683z;
                owner.f(mutation);
                lock = owner.f17674b;
                action = this.A;
                this.f17681x = mutation;
                this.f17677t = lock;
                this.f17678u = action;
                this.f17679v = owner;
                this.f17680w = 1;
                if (lock.d(null, this) == suspended) {
                    return suspended;
                }
            } else if (state == 1) {
                owner = (f1) this.f17679v;
                action = (l9.l) this.f17678u;
                lock = (xc.a) this.f17677t;
                mutation = (a) this.f17681x;
                y8.y.b(obj);
            } else if (state == 2) {
                owner = (f1) this.f17678u;
                lock = (xc.a) this.f17677t;
                mutation = (a) this.f17681x;
                try {
                    y8.y.b(obj);
                    return obj;
                } finally {
                    __r977Finish(owner, mutation, lock);
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.f17681x = mutation;
            this.f17677t = lock;
            this.f17678u = owner;
            this.f17679v = null;
            this.f17680w = 2;
            Object result;
            try {
                result = action.m(this);
            } catch (Throwable failure) {
                __r977Finish(owner, mutation, lock);
                throw __r977Rethrow(failure);
            }
            if (result == suspended) {
                return suspended;
            }
            __r977Finish(owner, mutation, lock);
            return result;
        }
    }

    public static /* synthetic */ Object e(f1 f1Var, c1 c1Var, l9.l lVar, c9.e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            c1Var = c1.Default;
        }
        return f1Var.d(c1Var, lVar, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(a aVar) {
        a aVar2;
        do {
            aVar2 = (a) this.f17673a.get();
            if (aVar2 != null && !aVar.a(aVar2)) {
                throw new CancellationException("Current mutation had a higher priority");
            }
        } while (!e1.a(this.f17673a, aVar2, aVar));
        if (aVar2 != null) {
            aVar2.b();
        }
    }

    public final Object d(c1 c1Var, l9.l lVar, c9.e eVar) {
        return oc.k0.f(new b(c1Var, this, lVar, null), eVar);
    }
}
