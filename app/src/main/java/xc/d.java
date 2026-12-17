package xc;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import l9.l;
import l9.p;
import m9.q;
import m9.t;
import m9.v;
import oc.m;
import oc.v2;
import qc.i;
import tc.c0;
import tc.d0;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f23241c = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "head$volatile");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f23242d = AtomicLongFieldUpdater.newUpdater(d.class, "deqIdx$volatile");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f23243e = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "tail$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f23244f = AtomicLongFieldUpdater.newUpdater(d.class, "enqIdx$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f23245g = AtomicIntegerFieldUpdater.newUpdater(d.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l f23247b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class a extends q implements p {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final a f23248y = new a();

        a() {
            super(2, e.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return y(((Number) obj).longValue(), (f) obj2);
        }

        public final f y(long j10, f fVar) {
            return e.h(j10, fVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class b extends v implements l {
        b() {
            super(1);
        }

        public final void a(Throwable th) {
            d.this.o();
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((Throwable) obj);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class c extends q implements p {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final c f23250y = new c();

        c() {
            super(2, e.class, "createSegment", "createSegment(JLkotlinx/coroutines/sync/SemaphoreSegment;)Lkotlinx/coroutines/sync/SemaphoreSegment;", 1);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return y(((Number) obj).longValue(), (f) obj2);
        }

        public final f y(long j10, f fVar) {
            return e.h(j10, fVar);
        }
    }

    public d(int i10, int i11) {
        this.f23246a = i10;
        if (i10 <= 0) {
            throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i10).toString());
        }
        if (i11 < 0 || i11 > i10) {
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i10).toString());
        }
        f fVar = new f(0L, null, 2);
        this.head$volatile = fVar;
        this.tail$volatile = fVar;
        this._availablePermits$volatile = i10 - i11;
        this.f23247b = new b();
    }

    private final boolean f(v2 v2Var) {
        Object objC;
        f fVar = (f) f23243e.get(this);
        long andIncrement = f23244f.getAndIncrement(this);
        a aVar = a.f23248y;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23243e;
        long j10 = andIncrement / ((long) e.f());
        loop0: while (true) {
            objC = tc.c.c(fVar, j10, aVar);
            if (!d0.c(objC)) {
                c0 c0VarB = d0.b(objC);
                while (true) {
                    c0 c0Var = (c0) atomicReferenceFieldUpdater.get(this);
                    if (c0Var.f19557c >= c0VarB.f19557c) {
                        break loop0;
                    }
                    if (!c0VarB.u()) {
                        break;
                    }
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, c0Var, c0VarB)) {
                        if (!c0Var.p()) {
                            break loop0;
                        }
                        c0Var.n();
                        break loop0;
                    }
                    if (c0VarB.p()) {
                        c0VarB.n();
                    }
                }
            } else {
                break;
            }
        }
        f fVar2 = (f) d0.b(objC);
        int i10 = (int) (andIncrement % ((long) e.f()));
        if (i.a(fVar2.v(), i10, null, v2Var)) {
            v2Var.a(fVar2, i10);
            return true;
        }
        if (!i.a(fVar2.v(), i10, e.e(), e.g())) {
            return false;
        }
        if (v2Var instanceof m) {
            t.c(v2Var, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            ((m) v2Var).H(n0.f23721a, this.f23247b);
            return true;
        }
        throw new IllegalStateException(("unexpected: " + v2Var).toString());
    }

    private final void g() {
        int i10;
        do {
            i10 = f23245g.get(this);
            if (i10 <= this.f23246a) {
                return;
            }
        } while (!f23245g.compareAndSet(this, i10, this.f23246a));
    }

    private final int h() {
        int andDecrement;
        do {
            andDecrement = f23245g.getAndDecrement(this);
        } while (andDecrement > this.f23246a);
        return andDecrement;
    }

    private final boolean q(Object obj) {
        if (!(obj instanceof m)) {
            throw new IllegalStateException(("unexpected: " + obj).toString());
        }
        t.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        m mVar = (m) obj;
        Object objW = mVar.W(n0.f23721a, null, this.f23247b);
        if (objW == null) {
            return false;
        }
        mVar.Y(objW);
        return true;
    }

    private final boolean r() {
        Object objC;
        f fVar = (f) f23241c.get(this);
        long andIncrement = f23242d.getAndIncrement(this);
        long j10 = andIncrement / ((long) e.f());
        c cVar = c.f23250y;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f23241c;
        loop0: while (true) {
            objC = tc.c.c(fVar, j10, cVar);
            if (d0.c(objC)) {
                break;
            }
            c0 c0VarB = d0.b(objC);
            while (true) {
                c0 c0Var = (c0) atomicReferenceFieldUpdater.get(this);
                if (c0Var.f19557c >= c0VarB.f19557c) {
                    break loop0;
                }
                if (!c0VarB.u()) {
                    break;
                }
                if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, c0Var, c0VarB)) {
                    if (!c0Var.p()) {
                        break loop0;
                    }
                    c0Var.n();
                    break loop0;
                }
                if (c0VarB.p()) {
                    c0VarB.n();
                }
            }
        }
        f fVar2 = (f) d0.b(objC);
        fVar2.b();
        if (fVar2.f19557c > j10) {
            return false;
        }
        int i10 = (int) (andIncrement % ((long) e.f()));
        Object andSet = fVar2.v().getAndSet(i10, e.e());
        if (andSet != null) {
            if (andSet == e.c()) {
                return false;
            }
            return q(andSet);
        }
        int i11 = e.d();
        for (int i12 = 0; i12 < i11; i12++) {
            if (fVar2.v().get(i10) == e.g()) {
                return true;
            }
        }
        return !i.a(fVar2.v(), i10, e.e(), e.b());
    }

    protected final void e(m mVar) {
        while (h() <= 0) {
            t.c(mVar, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (f((v2) mVar)) {
                return;
            }
        }
        mVar.H(n0.f23721a, this.f23247b);
    }

    public int i() {
        return Math.max(f23245g.get(this), 0);
    }

    public void o() {
        do {
            int andIncrement = f23245g.getAndIncrement(this);
            if (andIncrement >= this.f23246a) {
                g();
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.f23246a).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!r());
    }

    public boolean p() {
        while (true) {
            int i10 = f23245g.get(this);
            if (i10 > this.f23246a) {
                g();
            } else {
                if (i10 <= 0) {
                    return false;
                }
                if (f23245g.compareAndSet(this, i10, i10 - 1)) {
                    return true;
                }
            }
        }
    }
}
