package oc;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.time.DurationKt;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d1 extends e1 implements s0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f14951u = AtomicReferenceFieldUpdater.newUpdater(d1.class, Object.class, "_queue$volatile");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f14952v = AtomicReferenceFieldUpdater.newUpdater(d1.class, Object.class, "_delayed$volatile");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f14953w = AtomicIntegerFieldUpdater.newUpdater(d1.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private final class a extends c {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final m f14954r;

        public a(long j10, m mVar) {
            super(j10);
            this.f14954r = mVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f14954r.B(d1.this, y8.n0.f23721a);
        }

        @Override // oc.d1.c
        public String toString() {
            return super.toString() + this.f14954r;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class b extends c {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final Runnable f14956r;

        public b(long j10, Runnable runnable) {
            super(j10);
            this.f14956r = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f14956r.run();
        }

        @Override // oc.d1.c
        public String toString() {
            return super.toString() + this.f14956r;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class c implements Runnable, Comparable, y0, tc.m0 {
        private volatile Object _heap;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public long f14957p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f14958q = -1;

        public c(long j10) {
            this.f14957p = j10;
        }

        @Override // oc.y0
        public final void a() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    if (obj == g1.b()) {
                        return;
                    }
                    d dVar = obj instanceof d ? (d) obj : null;
                    if (dVar != null) {
                        dVar.h(this);
                    }
                    this._heap = g1.b();
                    y8.n0 n0Var = y8.n0.f23721a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // tc.m0
        public void f(tc.l0 l0Var) {
            if (this._heap == g1.b()) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this._heap = l0Var;
        }

        @Override // tc.m0
        public int getIndex() {
            return this.f14958q;
        }

        @Override // tc.m0
        public tc.l0 i() {
            Object obj = this._heap;
            if (obj instanceof tc.l0) {
                return (tc.l0) obj;
            }
            return null;
        }

        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public int j(c cVar) {
            long j10 = this.f14957p - cVar.f14957p;
            if (j10 > 0) {
                return 1;
            }
            return j10 < 0 ? -1 : 0;
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return j((c) obj);
        }

        public final int l(long j10, d dVar, d1 d1Var) {
            synchronized (this) {
                if (this._heap == g1.b()) {
                    return 2;
                }
                synchronized (dVar) {
                    try {
                        c cVar = (c) dVar.b();
                        if (d1Var.f()) {
                            return 1;
                        }
                        if (cVar == null) {
                            dVar.f14959c = j10;
                        } else {
                            long j11 = cVar.f14957p;
                            if (j11 - j10 < 0) {
                                j10 = j11;
                            }
                            if (j10 - dVar.f14959c > 0) {
                                dVar.f14959c = j10;
                            }
                        }
                        long j12 = this.f14957p;
                        long j13 = dVar.f14959c;
                        if (j12 - j13 < 0) {
                            this.f14957p = j13;
                        }
                        dVar.a(this);
                        return 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public final boolean m(long j10) {
            return j10 - this.f14957p >= 0;
        }

        @Override // tc.m0
        public void setIndex(int i10) {
            this.f14958q = i10;
        }

        public String toString() {
            return "Delayed[nanos=" + this.f14957p + ']';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d extends tc.l0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f14959c;

        public d(long j10) {
            this.f14959c = j10;
        }
    }

    private final void C0() {
        c cVar;
        oc.c.a();
        long jNanoTime = System.nanoTime();
        while (true) {
            d dVar = (d) f14952v.get(this);
            if (dVar == null || (cVar = (c) dVar.j()) == null) {
                return;
            } else {
                r0(jNanoTime, cVar);
            }
        }
    }

    private final int F0(long j10, c cVar) {
        if (f()) {
            return 1;
        }
        d dVar = (d) f14952v.get(this);
        if (dVar == null) {
            androidx.concurrent.futures.b.a(f14952v, this, null, new d(j10));
            Object obj = f14952v.get(this);
            m9.t.b(obj);
            dVar = (d) obj;
        }
        return cVar.l(j10, dVar, this);
    }

    private final void H0(boolean z10) {
        f14953w.set(this, z10 ? 1 : 0);
    }

    private final boolean I0(c cVar) {
        d dVar = (d) f14952v.get(this);
        return (dVar != null ? (c) dVar.f() : null) == cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean f() {
        return f14953w.get(this) != 0;
    }

    private final void u0() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f14951u;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                if (androidx.concurrent.futures.b.a(f14951u, this, null, g1.a())) {
                    return;
                }
            } else if (obj instanceof tc.s) {
                ((tc.s) obj).d();
                return;
            } else {
                if (obj == g1.a()) {
                    return;
                }
                tc.s sVar = new tc.s(8, true);
                m9.t.c(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                sVar.a((Runnable) obj);
                if (androidx.concurrent.futures.b.a(f14951u, this, obj, sVar)) {
                    return;
                }
            }
        }
    }

    private final Runnable v0() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f14951u;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof tc.s) {
                m9.t.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }");
                tc.s sVar = (tc.s) obj;
                Object objM = sVar.m();
                if (objM != tc.s.f19606h) {
                    return (Runnable) objM;
                }
                androidx.concurrent.futures.b.a(f14951u, this, obj, sVar.l());
            } else {
                if (obj == g1.a()) {
                    return null;
                }
                if (androidx.concurrent.futures.b.a(f14951u, this, obj, null)) {
                    m9.t.c(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                    return (Runnable) obj;
                }
            }
        }
    }

    private final boolean x0(Runnable runnable) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f14951u;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (f()) {
                return false;
            }
            if (obj == null) {
                if (androidx.concurrent.futures.b.a(f14951u, this, null, runnable)) {
                    return true;
                }
            } else if (obj instanceof tc.s) {
                m9.t.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }");
                tc.s sVar = (tc.s) obj;
                int iA = sVar.a(runnable);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    androidx.concurrent.futures.b.a(f14951u, this, obj, sVar.l());
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (obj == g1.a()) {
                    return false;
                }
                tc.s sVar2 = new tc.s(8, true);
                m9.t.c(obj, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
                sVar2.a((Runnable) obj);
                sVar2.a(runnable);
                if (androidx.concurrent.futures.b.a(f14951u, this, obj, sVar2)) {
                    return true;
                }
            }
        }
    }

    protected boolean B0() {
        if (!m0()) {
            return false;
        }
        d dVar = (d) f14952v.get(this);
        if (dVar != null && !dVar.e()) {
            return false;
        }
        Object obj = f14951u.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof tc.s) {
            return ((tc.s) obj).j();
        }
        return obj == g1.a();
    }

    protected final void D0() {
        f14951u.set(this, null);
        f14952v.set(this, null);
    }

    public final void E0(long j10, c cVar) {
        int iF0 = F0(j10, cVar);
        if (iF0 == 0) {
            if (I0(cVar)) {
                s0();
            }
        } else if (iF0 == 1) {
            r0(j10, cVar);
        } else if (iF0 != 2) {
            throw new IllegalStateException("unexpected result");
        }
    }

    protected final y0 G0(long j10, Runnable runnable) {
        long jC = g1.c(j10);
        if (jC >= DurationKt.MAX_MILLIS) {
            return e2.f14973p;
        }
        oc.c.a();
        long jNanoTime = System.nanoTime();
        b bVar = new b(jC + jNanoTime, runnable);
        E0(jNanoTime, bVar);
        return bVar;
    }

    @Override // oc.f0
    public final void a0(c9.i iVar, Runnable runnable) {
        w0(runnable);
    }

    @Override // oc.c1
    protected long i0() {
        c cVar;
        if (super.i0() == 0) {
            return 0L;
        }
        Object obj = f14951u.get(this);
        if (obj != null) {
            if (!(obj instanceof tc.s)) {
                if (obj == g1.a()) {
                    return LongCompanionObject.MAX_VALUE;
                }
                return 0L;
            }
            if (!((tc.s) obj).j()) {
                return 0L;
            }
        }
        d dVar = (d) f14952v.get(this);
        if (dVar == null || (cVar = (c) dVar.f()) == null) {
            return LongCompanionObject.MAX_VALUE;
        }
        long j10 = cVar.f14957p;
        oc.c.a();
        return s9.g.f(j10 - System.nanoTime(), 0L);
    }

    @Override // oc.s0
    public void l(long j10, m mVar) {
        long jC = g1.c(j10);
        if (jC < DurationKt.MAX_MILLIS) {
            oc.c.a();
            long jNanoTime = System.nanoTime();
            a aVar = new a(jC + jNanoTime, mVar);
            E0(jNanoTime, aVar);
            p.a(mVar, aVar);
        }
    }

    @Override // oc.c1
    public long n0() {
        tc.m0 m0VarI;
        if (o0()) {
            return 0L;
        }
        d dVar = (d) f14952v.get(this);
        if (dVar != null && !dVar.e()) {
            oc.c.a();
            long jNanoTime = System.nanoTime();
            do {
                synchronized (dVar) {
                    try {
                        tc.m0 m0VarB = dVar.b();
                        m0VarI = null;
                        if (m0VarB != null) {
                            c cVar = (c) m0VarB;
                            m0VarI = cVar.m(jNanoTime) && x0(cVar) ? dVar.i(0) : null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } while (((c) m0VarI) != null);
        }
        Runnable runnableV0 = v0();
        if (runnableV0 == null) {
            return i0();
        }
        runnableV0.run();
        return 0L;
    }

    @Override // oc.c1
    public void shutdown() {
        o2.f15010a.c();
        H0(true);
        u0();
        while (n0() <= 0) {
        }
        C0();
    }

    @Override // oc.s0
    public y0 u(long j10, Runnable runnable, c9.i iVar) {
        return s0.a.a(this, j10, runnable, iVar);
    }

    public void w0(Runnable runnable) {
        if (x0(runnable)) {
            s0();
        } else {
            o0.f15006x.w0(runnable);
        }
    }
}
