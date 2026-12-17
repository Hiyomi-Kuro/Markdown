package k1;

import java.util.concurrent.atomic.AtomicReference;
import oc.j0;
import oc.k0;
import oc.q1;
import oc.u1;
import s.e1;
import y8.n0;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final q1 f13194a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f13195b;

        public a(q1 q1Var, Object obj) {
            this.f13194a = q1Var;
            this.f13195b = obj;
        }

        public final q1 a() {
            return this.f13194a;
        }

        public final Object b() {
            return this.f13195b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f13196t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f13197u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ l9.l f13198v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ AtomicReference f13199w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ l9.p f13200x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(l9.l lVar, AtomicReference atomicReference, l9.p pVar, c9.e eVar) {
            super(2, eVar);
            this.f13198v = lVar;
            this.f13199w = atomicReference;
            this.f13200x = pVar;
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
            b bVar = new b(this.f13198v, this.f13199w, this.f13200x, eVar);
            bVar.f13197u = obj;
            return bVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            a aVar;
            Object objF = d9.b.f();
            int i10 = this.f13196t;
            if (i10 == 0) {
                y.b(obj);
                j0 j0Var = (j0) this.f13197u;
                aVar = new a(u1.k(j0Var.getCoroutineContext()), this.f13198v.m(j0Var));
                a aVar3 = (a) this.f13199w.getAndSet(aVar);
                q1 q1VarA = aVar3 != null ? aVar3.a() : null;
                if (q1VarA != null) {
                    this.f13197u = aVar;
                    this.f13196t = 1;
                    if (u1.g(q1VarA, this) == objF) {
                        return objF;
                    }
                }
            } else if (i10 == 1) {
                aVar = (a) this.f13197u;
                y.b(obj);
            } else if (i10 == 2) {
                a aVar2 = (a) this.f13197u;
                try {
                    y.b(obj);
                } catch (Throwable thrown) {
                    e1.a(this.f13199w, aVar2, null);
                    kotlin.ResultKt.throwOnFailure(kotlin.ResultKt.createFailure(thrown));
                    throw new AssertionError(thrown);
                }
                e1.a(this.f13199w, aVar2, null);
                return obj;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
                l9.p pVar = this.f13200x;
                Object objB = aVar.b();
                this.f13197u = aVar;
                this.f13196t = 2;
                Object result = pVar.u(objB, this);
                if (result != objF) {
                    e1.a(this.f13199w, aVar, null);
                    return result;
                }
                return objF;
            } catch (Throwable thrown) {
                e1.a(this.f13199w, aVar, null);
                kotlin.ResultKt.throwOnFailure(kotlin.ResultKt.createFailure(thrown));
                throw new AssertionError(thrown);
            }
        }
    }

    public static AtomicReference a() {
        return b(new AtomicReference(null));
    }

    private static AtomicReference b(AtomicReference atomicReference) {
        return atomicReference;
    }

    public static final Object c(AtomicReference atomicReference) {
        a aVar = (a) atomicReference.get();
        if (aVar != null) {
            return aVar.b();
        }
        return null;
    }

    public static final Object d(AtomicReference atomicReference, l9.l lVar, l9.p pVar, c9.e eVar) {
        return k0.f(new b(lVar, atomicReference, pVar, null), eVar);
    }
}
