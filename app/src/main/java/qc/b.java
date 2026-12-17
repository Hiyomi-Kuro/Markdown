package qc;

import androidx.appcompat.app.g0;
import c.j0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.time.DurationKt;
import m9.v;
import oc.v2;
import tc.c0;
import tc.d0;
import tc.e0;
import tc.o0;
import tc.x;
import y8.n0;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class b implements d {
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f17058p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final l9.l f17059q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final l9.q f17060r;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f17050s = AtomicLongFieldUpdater.newUpdater(b.class, "sendersAndCloseStatus$volatile");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f17051t = AtomicLongFieldUpdater.newUpdater(b.class, "receivers$volatile");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f17052u = AtomicLongFieldUpdater.newUpdater(b.class, "bufferEnd$volatile");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f17053v = AtomicLongFieldUpdater.newUpdater(b.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f17054w = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "sendSegment$volatile");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f17055x = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "receiveSegment$volatile");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f17056y = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "bufferEndSegment$volatile");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f17057z = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_closeCause$volatile");
    private static final /* synthetic */ AtomicReferenceFieldUpdater A = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "closeHandler$volatile");

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private final class a implements f, v2 {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private Object f17061p = c.m();

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private oc.n f17062q;

        public a() {
        }

        private final <T extends Throwable> Object f(j jVar, int i10, long j10, c9.e eVar) throws T {
            Boolean boolA;
            l9.l lVar;
            c9.i context;
            j jVarF;
            b bVar = b.this;
            oc.n nVarB = oc.p.b(d9.b.c(eVar));
            try {
                this.f17062q = nVarB;
                try {
                    Object objJ0 = bVar.J0(jVar, i10, j10, this);
                    if (objJ0 == c.r()) {
                        bVar.t0(this, jVar, i10);
                    } else {
                        l9.l lVarA = null;
                        if (objJ0 == c.h()) {
                            if (j10 < bVar.U()) {
                                jVar.b();
                            }
                            j jVar2 = (j) b.O().get(bVar);
                            while (true) {
                                if (bVar.c0()) {
                                    h();
                                } else {
                                    long andIncrement = b.P().getAndIncrement(bVar);
                                    int i11 = c.f17068b;
                                    long j11 = andIncrement / ((long) i11);
                                    int i12 = (int) (andIncrement % ((long) i11));
                                    if (jVar2.f19557c != j11) {
                                        jVarF = bVar.F(j11, jVar2);
                                        if (jVarF == null) {
                                        }
                                    } else {
                                        jVarF = jVar2;
                                    }
                                    objJ0 = bVar.J0(jVarF, i12, andIncrement, this);
                                    if (objJ0 == c.r()) {
                                        bVar.t0(this, jVarF, i12);
                                    } else if (objJ0 == c.h()) {
                                        if (andIncrement < bVar.U()) {
                                            jVarF.b();
                                        }
                                        jVar2 = jVarF;
                                    } else {
                                        if (objJ0 == c.s()) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        jVarF.b();
                                        this.f17061p = objJ0;
                                        this.f17062q = null;
                                        boolA = e9.b.a(true);
                                        lVar = bVar.f17059q;
                                        if (lVar != null) {
                                            context = nVarB.getContext();
                                            lVarA = x.a(lVar, objJ0, context);
                                        }
                                        nVarB.H(boolA, lVarA);
                                    }
                                }
                            }
                        } else {
                            jVar.b();
                            this.f17061p = objJ0;
                            this.f17062q = null;
                            boolA = e9.b.a(true);
                            lVar = bVar.f17059q;
                            if (lVar != null) {
                                context = nVarB.getContext();
                                lVarA = x.a(lVar, objJ0, context);
                            }
                            nVarB.H(boolA, lVarA);
                        }
                    }
                    Object objV = nVarB.v();
                    if (objV == d9.b.f()) {
                        e9.h.c(eVar);
                    }
                    return objV;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    nVarB.M();
                    throw (T) th2;
                }
            } catch (Throwable th3) {
                nVarB.M();
                throw (T) th3;
            }
        }

        private final <T extends Throwable> boolean g() throws T {
            this.f17061p = c.z();
            Throwable thK = b.this.K();
            if (thK == null) {
                return false;
            }
            throw (T) e0.a(thK);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void h() {
            oc.n nVar = this.f17062q;
            m9.t.b(nVar);
            this.f17062q = null;
            this.f17061p = c.z();
            Throwable thK = b.this.K();
            if (thK == null) {
                y8.x.a aVar = y8.x.f23732q;
                nVar.o(y8.x.b(Boolean.FALSE));
            } else {
                y8.x.a aVar2 = y8.x.f23732q;
                nVar.o(y8.x.b(y.a(thK)));
            }
        }

        @Override // oc.v2
        public void a(c0 c0Var, int i10) {
            oc.n nVar = this.f17062q;
            if (nVar != null) {
                nVar.a(c0Var, i10);
            }
        }

        @Override // qc.f
        public Object b(c9.e eVar) {
            b bVar = b.this;
            j jVar = (j) b.O().get(bVar);
            while (!bVar.c0()) {
                long andIncrement = b.P().getAndIncrement(bVar);
                int i10 = c.f17068b;
                long j10 = andIncrement / ((long) i10);
                int i11 = (int) (andIncrement % ((long) i10));
                if (jVar.f19557c != j10) {
                    j jVarF = bVar.F(j10, jVar);
                    if (jVarF == null) {
                        continue;
                    } else {
                        jVar = jVarF;
                    }
                }
                Object objJ0 = bVar.J0(jVar, i11, andIncrement, null);
                if (objJ0 == c.r()) {
                    throw new IllegalStateException("unreachable");
                }
                if (objJ0 != c.h()) {
                    if (objJ0 == c.s()) {
                        return f(jVar, i11, andIncrement, eVar);
                    }
                    jVar.b();
                    this.f17061p = objJ0;
                    return e9.b.a(true);
                }
                if (andIncrement < bVar.U()) {
                    jVar.b();
                }
            }
            return e9.b.a(g());
        }

        public final boolean i(Object obj) {
            oc.n nVar = this.f17062q;
            m9.t.b(nVar);
            this.f17062q = null;
            this.f17061p = obj;
            Boolean bool = Boolean.TRUE;
            l9.l lVar = b.this.f17059q;
            return c.B(nVar, bool, lVar != null ? x.a(lVar, obj, nVar.getContext()) : null);
        }

        public final void j() {
            oc.n nVar = this.f17062q;
            m9.t.b(nVar);
            this.f17062q = null;
            this.f17061p = c.z();
            Throwable thK = b.this.K();
            if (thK == null) {
                y8.x.a aVar = y8.x.f23732q;
                nVar.o(y8.x.b(Boolean.FALSE));
            } else {
                y8.x.a aVar2 = y8.x.f23732q;
                nVar.o(y8.x.b(y.a(thK)));
            }
        }

        private static <T extends Throwable> RuntimeException throwUnchecked(Throwable failure) throws T {
            throw (T) failure;
        }

        @Override // qc.f
        public Object next() {
            Object obj = this.f17061p;
            if (obj == c.m()) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.f17061p = c.m();
            if (obj != c.z()) {
                return obj;
            }
            throw throwUnchecked(e0.a(b.this.N()));
        }
    }

    /* JADX INFO: renamed from: qc.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class C0316b extends v implements l9.q {

        /* JADX INFO: renamed from: qc.b$b$a */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends v implements l9.l {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ Object f17065q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ b f17066r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Object obj, b bVar, wc.a aVar) {
                super(1);
                this.f17065q = obj;
                this.f17066r = bVar;
            }

            public final void a(Throwable th) {
                if (this.f17065q == c.z()) {
                    return;
                }
                l9.l lVar = this.f17066r.f17059q;
                throw null;
            }

            @Override // l9.l
            public /* bridge */ /* synthetic */ Object m(Object obj) {
                a((Throwable) obj);
                return n0.f23721a;
            }
        }

        C0316b() {
            super(3);
        }

        public final l9.l a(wc.a aVar, Object obj, Object obj2) {
            return new a(obj2, b.this, aVar);
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            g0.a(obj);
            return a(null, obj2, obj3);
        }
    }

    public b(int i10, l9.l lVar) {
        this.f17058p = i10;
        this.f17059q = lVar;
        if (i10 < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i10 + ", should be >=0").toString());
        }
        this.bufferEnd$volatile = c.A(i10);
        this.completedExpandBuffersAndPauseFlag$volatile = I();
        j jVar = new j(0L, null, this, 3);
        this.sendSegment$volatile = jVar;
        this.receiveSegment$volatile = jVar;
        if (h0()) {
            jVar = c.n();
            m9.t.c(jVar, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = jVar;
        this.f17060r = lVar != null ? new C0316b() : null;
        this._closeCause$volatile = c.l();
    }

    private final j A(long j10) {
        j jVarX = x();
        if (g0()) {
            long jI0 = i0(jVarX);
            if (jI0 != -1) {
                C(jI0);
            }
        }
        w(jVarX, j10);
        return jVarX;
    }

    private final void A0(v2 v2Var, boolean z10) {
        if (v2Var instanceof oc.m) {
            c9.e eVar = (c9.e) v2Var;
            y8.x.a aVar = y8.x.f23732q;
            eVar.o(y8.x.b(y.a(z10 ? N() : R())));
        } else {
            if (v2Var instanceof a) {
                ((a) v2Var).j();
                return;
            }
            throw new IllegalStateException(("Unexpected waiter: " + v2Var).toString());
        }
    }

    private final void B() {
        e0();
    }

    static /* synthetic */ Object B0(b bVar, Object obj, c9.e eVar) {
        j jVar;
        j jVar2 = (j) S().get(bVar);
        while (true) {
            long andIncrement = T().getAndIncrement(bVar);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zF0 = bVar.f0(andIncrement);
            int i10 = c.f17068b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (jVar2.f19557c != j11) {
                j jVarG = bVar.G(j11, jVar2);
                if (jVarG != null) {
                    jVar = jVarG;
                } else if (zF0) {
                    Object objP0 = bVar.p0(obj, eVar);
                    return objP0;
                } else {
                    continue;
                }
            } else {
                jVar = jVar2;
            }
            b bVar2 = bVar;
            Object obj2 = obj;
            int iL0 = bVar2.L0(jVar, i11, obj2, j10, null, zF0);
            if (iL0 == 0) {
                jVar.b();
                break;
            }
            if (iL0 != 1) {
                if (iL0 == 2) {
                    if (!zF0) {
                        break;
                    }
                    jVar.t();
                    Object objP1 = bVar2.p0(obj2, eVar);
                    if (objP1 != d9.b.f()) {
                        break;
                    }
                    return objP1;
                }
                if (iL0 == 3) {
                    Object objC0 = bVar2.C0(jVar, i11, obj2, j10, eVar);
                    if (objC0 != d9.b.f()) {
                        break;
                    }
                    return objC0;
                }
                if (iL0 == 4) {
                    if (j10 < bVar2.Q()) {
                        jVar.b();
                    }
                    Object objP2 = bVar2.p0(obj2, eVar);
                    if (objP2 != d9.b.f()) {
                        break;
                    }
                    return objP2;
                }
                if (iL0 == 5) {
                    jVar.b();
                }
                bVar = bVar2;
                jVar2 = jVar;
                obj = obj2;
            } else {
                break;
            }
        }
        return n0.f23721a;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:67:0x0100 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x0101  */
    private final Object C0(j jVar, int i10, Object obj, long j10, c9.e eVar) {
        n0 n0Var = null;
        Object objV;
        j jVarG;
        oc.n nVarB = oc.p.b(d9.b.c(eVar));
        try {
            continuationResult: {
                int iL0 = L0(jVar, i10, obj, j10, nVarB, false);
                if (iL0 == 0) {
                    jVar.b();
                    y8.x.a aVar = y8.x.f23732q;
                    n0Var = n0.f23721a;
                } else {
                    if (iL0 != 1) {
                        if (iL0 != 2) {
                            if (iL0 != 4) {
                                String str = "unexpected";
                                if (iL0 != 5) {
                                    throw new IllegalStateException("unexpected");
                                }
                                jVar.b();
                                j jVar2 = (j) S().get(this);
                                while (true) {
                                    long andIncrement = T().getAndIncrement(this);
                                    long j11 = 1152921504606846975L & andIncrement;
                                    boolean zF0 = f0(andIncrement);
                                    int i11 = c.f17068b;
                                    long j12 = j11 / ((long) i11);
                                    int i12 = (int) (j11 % ((long) i11));
                                    str = str;
                                    if (jVar2.f19557c != j12) {
                                        jVarG = G(j12, jVar2);
                                        if (jVarG == null) {
                                            if (zF0) {
                                            }
                                        }
                                    } else {
                                        jVarG = jVar2;
                                    }
                                    int iL1 = L0(jVarG, i12, obj, j11, nVarB, zF0);
                                    if (iL1 == 0) {
                                        jVarG.b();
                                        y8.x.a aVar2 = y8.x.f23732q;
                                        n0Var = n0.f23721a;
                                    } else if (iL1 == 1) {
                                        y8.x.a aVar3 = y8.x.f23732q;
                                        n0Var = n0.f23721a;
                                    } else if (iL1 == 2) {
                                        if (!zF0) {
                                            oc.n nVar = j0.a(nVarB) ? nVarB : null;
                                            if (nVar == null) {
                                                break;
                                            }
                                            u0(nVar, jVarG, i12);
                                            break;
                                        }
                                        jVarG.t();
                                    } else {
                                        if (iL1 == 3) {
                                            throw new IllegalStateException(str);
                                        }
                                        if (iL1 != 4) {
                                            if (iL1 == 5) {
                                                jVarG.b();
                                            }
                                            jVar2 = jVarG;
                                        } else if (j11 < Q()) {
                                            jVarG.b();
                                        }
                                    }
                                }
                            } else if (j10 < Q()) {
                                jVar.b();
                            }
                            q0(obj, nVarB);
                            break continuationResult;
                        } else {
                            u0(nVarB, jVar, i10);
                        }
                    }
            objV = nVarB.v();
                    if (objV == d9.b.f()) {
                        e9.h.c(eVar);
                    }
                    if (objV == d9.b.f()) {
                        return objV;
                    }
                    return n0.f23721a;
                }
                y8.x.a aVar4 = y8.x.f23732q;
                n0Var = n0.f23721a;
            }
            if (n0Var != null) nVarB.o(y8.x.b(n0Var));
            objV = nVarB.v();
            if (objV == d9.b.f()) {
                e9.h.c(eVar);
            }
            if (objV == d9.b.f()) {
                return objV;
            }
            return n0.f23721a;
        } catch (Throwable th) {
            nVarB.M();
            throw th;
        }
    }

    private final void D() {
        if (h0()) {
            return;
        }
        j jVar = (j) f17056y.get(this);
        while (true) {
            long andIncrement = f17052u.getAndIncrement(this);
            int i10 = c.f17068b;
            long j10 = andIncrement / ((long) i10);
            if (U() <= andIncrement) {
                if (jVar.f19557c < j10 && jVar.f() != null) {
                    m0(j10, jVar);
                }
                Y(this, 0L, 1, null);
                return;
            }
            if (jVar.f19557c != j10) {
                j jVarE = E(j10, jVar, andIncrement);
                if (jVarE == null) {
                    continue;
                } else {
                    jVar = jVarE;
                }
            }
            if (H0(jVar, (int) (andIncrement % ((long) i10)), andIncrement)) {
                Y(this, 0L, 1, null);
                return;
            }
            Y(this, 0L, 1, null);
        }
    }

    private final boolean D0(long j10) {
        if (f0(j10)) {
            return false;
        }
        return !u(j10 & 1152921504606846975L);
    }

    private final j E(long j10, j jVar, long j11) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17056y;
        l9.p pVar = (l9.p) c.y();
        loop0: while (true) {
            objC = tc.c.c(jVar, j10, pVar);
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
        if (d0.c(objC)) {
            B();
            m0(j10, jVar);
            Y(this, 0L, 1, null);
            return null;
        }
        j jVar2 = (j) d0.b(objC);
        if (jVar2.f19557c <= j10) {
            return jVar2;
        }
        long j12 = jVar2.f19557c;
        int i10 = c.f17068b;
        if (f17052u.compareAndSet(this, j11 + 1, j12 * ((long) i10))) {
            X((jVar2.f19557c * ((long) i10)) - j11);
        } else {
            Y(this, 0L, 1, null);
        }
        return null;
    }

    private final boolean E0(Object obj, Object obj2) {
        if (obj instanceof a) {
            m9.t.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((a) obj).i(obj2);
        }
        if (obj instanceof oc.m) {
            m9.t.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            oc.m mVar = (oc.m) obj;
            l9.l lVar = this.f17059q;
            return c.B(mVar, obj2, lVar != null ? x.a(lVar, obj2, mVar.getContext()) : null);
        }
        throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final j F(long j10, j jVar) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17055x;
        l9.p pVar = (l9.p) c.y();
        loop0: while (true) {
            objC = tc.c.c(jVar, j10, pVar);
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
        if (d0.c(objC)) {
            B();
            if (jVar.f19557c * ((long) c.f17068b) < U()) {
                jVar.b();
            }
            return null;
        }
        j jVar2 = (j) d0.b(objC);
        if (!h0() && j10 <= I() / ((long) c.f17068b)) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f17056y;
            while (true) {
                c0 c0Var2 = (c0) atomicReferenceFieldUpdater2.get(this);
                if (c0Var2.f19557c >= jVar2.f19557c || !jVar2.u()) {
                    break;
                }
                if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater2, this, c0Var2, jVar2)) {
                    if (!c0Var2.p()) {
                        break;
                    }
                    c0Var2.n();
                    break;
                }
                if (jVar2.p()) {
                    jVar2.n();
                }
            }
        }
        long j11 = jVar2.f19557c;
        if (j11 <= j10) {
            return jVar2;
        }
        int i10 = c.f17068b;
        N0(j11 * ((long) i10));
        if (jVar2.f19557c * ((long) i10) < U()) {
            jVar2.b();
        }
        return null;
    }

    private final boolean F0(Object obj, j jVar, int i10) {
        if (obj instanceof oc.m) {
            m9.t.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return c.C((oc.m) obj, n0.f23721a, null, 2, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final j G(long j10, j jVar) {
        Object objC;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17054w;
        l9.p pVar = (l9.p) c.y();
        loop0: while (true) {
            objC = tc.c.c(jVar, j10, pVar);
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
        if (d0.c(objC)) {
            B();
            if (jVar.f19557c * ((long) c.f17068b) < Q()) {
                jVar.b();
            }
            return null;
        }
        j jVar2 = (j) d0.b(objC);
        long j11 = jVar2.f19557c;
        if (j11 <= j10) {
            return jVar2;
        }
        int i10 = c.f17068b;
        O0(j11 * ((long) i10));
        if (jVar2.f19557c * ((long) i10) < Q()) {
            jVar2.b();
        }
        return null;
    }

    private final boolean H0(j jVar, int i10, long j10) {
        Object objB = jVar.B(i10);
        if (!(objB instanceof v2) || j10 < f17051t.get(this) || !jVar.v(i10, objB, c.p())) {
            return I0(jVar, i10, j10);
        }
        if (F0(objB, jVar, i10)) {
            jVar.F(i10, c.f17070d);
            return true;
        }
        jVar.F(i10, c.j());
        jVar.C(i10, false);
        return false;
    }

    private final long I() {
        return f17052u.get(this);
    }

    private final boolean I0(j jVar, int i10, long j10) {
        while (true) {
            Object objB = jVar.B(i10);
            if (objB instanceof v2) {
                if (j10 < f17051t.get(this)) {
                    if (jVar.v(i10, objB, new u((v2) objB))) {
                        return true;
                    }
                } else if (jVar.v(i10, objB, c.p())) {
                    if (F0(objB, jVar, i10)) {
                        jVar.F(i10, c.f17070d);
                        return true;
                    }
                    jVar.F(i10, c.j());
                    jVar.C(i10, false);
                    return false;
                }
            } else {
                if (objB == c.j()) {
                    return false;
                }
                if (objB == null) {
                    if (jVar.v(i10, objB, c.k())) {
                        return true;
                    }
                } else {
                    if (objB == c.f17070d || objB == c.o() || objB == c.f() || objB == c.i() || objB == c.z()) {
                        return true;
                    }
                    if (objB != c.q()) {
                        throw new IllegalStateException(("Unexpected cell state: " + objB).toString());
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object J0(j jVar, int i10, long j10, Object obj) {
        Object objB = jVar.B(i10);
        if (objB == null) {
            if (j10 >= (f17050s.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return c.s();
                }
                if (jVar.v(i10, objB, obj)) {
                    D();
                    return c.r();
                }
            }
        } else if (objB == c.f17070d && jVar.v(i10, objB, c.f())) {
            D();
            return jVar.D(i10);
        }
        return K0(jVar, i10, j10, obj);
    }

    private final Object K0(j jVar, int i10, long j10, Object obj) {
        while (true) {
            Object objB = jVar.B(i10);
            if (objB == null || objB == c.k()) {
                if (j10 < (f17050s.get(this) & 1152921504606846975L)) {
                    if (jVar.v(i10, objB, c.o())) {
                        D();
                        return c.h();
                    }
                } else {
                    if (obj == null) {
                        return c.s();
                    }
                    if (jVar.v(i10, objB, obj)) {
                        D();
                        return c.r();
                    }
                }
            } else {
                if (objB != c.f17070d) {
                    if (objB != c.j() && objB != c.o()) {
                        if (objB == c.z()) {
                            D();
                            return c.h();
                        }
                        if (objB != c.p() && jVar.v(i10, objB, c.q())) {
                            boolean z10 = objB instanceof u;
                            if (z10) {
                                objB = ((u) objB).f17097a;
                            }
                            if (F0(objB, jVar, i10)) {
                                jVar.F(i10, c.f());
                                D();
                                return jVar.D(i10);
                            }
                            jVar.F(i10, c.j());
                            jVar.C(i10, false);
                            if (z10) {
                                D();
                            }
                            return c.h();
                        }
                    }
                    return c.h();
                }
                if (jVar.v(i10, objB, c.f())) {
                    D();
                    return jVar.D(i10);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int L0(j jVar, int i10, Object obj, long j10, Object obj2, boolean z10) {
        jVar.G(i10, obj);
        if (z10) {
            return M0(jVar, i10, obj, j10, obj2, z10);
        }
        Object objB = jVar.B(i10);
        if (objB == null) {
            if (u(j10)) {
                if (jVar.v(i10, null, c.f17070d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (jVar.v(i10, null, obj2)) {
                    return 2;
                }
            }
        } else if (objB instanceof v2) {
            jVar.w(i10);
            if (E0(objB, obj)) {
                jVar.F(i10, c.f());
                r0();
                return 0;
            }
            if (jVar.x(i10, c.i()) == c.i()) {
                return 5;
            }
            jVar.C(i10, true);
            return 5;
        }
        return M0(jVar, i10, obj, j10, obj2, z10);
    }

    private final int M0(j jVar, int i10, Object obj, long j10, Object obj2, boolean z10) {
        while (true) {
            Object objB = jVar.B(i10);
            if (objB == null) {
                if (!u(j10) || z10) {
                    if (z10) {
                        if (jVar.v(i10, null, c.j())) {
                            jVar.C(i10, false);
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (jVar.v(i10, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (jVar.v(i10, null, c.f17070d)) {
                    return 1;
                }
            } else {
                if (objB != c.k()) {
                    if (objB == c.i()) {
                        jVar.w(i10);
                        return 5;
                    }
                    if (objB == c.o()) {
                        jVar.w(i10);
                        return 5;
                    }
                    if (objB == c.z()) {
                        jVar.w(i10);
                        B();
                        return 4;
                    }
                    jVar.w(i10);
                    if (objB instanceof u) {
                        objB = ((u) objB).f17097a;
                    }
                    if (E0(objB, obj)) {
                        jVar.F(i10, c.f());
                        r0();
                        return 0;
                    }
                    if (jVar.x(i10, c.i()) != c.i()) {
                        jVar.C(i10, true);
                    }
                    return 5;
                }
                if (jVar.v(i10, objB, c.f17070d)) {
                    return 1;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Throwable N() {
        Throwable thK = K();
        return thK == null ? new m("Channel was closed") : thK;
    }

    private final void N0(long j10) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f17051t;
        while (true) {
            long j11 = atomicLongFieldUpdater.get(this);
            if (j11 >= j10) {
                return;
            }
            long j12 = j10;
            if (f17051t.compareAndSet(this, j11, j12)) {
                return;
            } else {
                j10 = j12;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater O() {
        return f17055x;
    }

    private final void O0(long j10) {
        long j11;
        long j12;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f17050s;
        do {
            j11 = atomicLongFieldUpdater.get(this);
            j12 = 1152921504606846975L & j11;
            if (j12 >= j10) {
                return;
            }
        } while (!f17050s.compareAndSet(this, j11, c.w(j12, (int) (j11 >> 60))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater P() {
        return f17051t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater S() {
        return f17054w;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater T() {
        return f17050s;
    }

    private final void X(long j10) {
        if ((f17053v.addAndGet(this, j10) & 4611686018427387904L) != 0) {
            while ((f17053v.get(this) & 4611686018427387904L) != 0) {
            }
        }
    }

    static /* synthetic */ void Y(b bVar, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
        }
        if ((i10 & 1) != 0) {
            j10 = 1;
        }
        bVar.X(j10);
    }

    private final void Z() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = A;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, obj, obj == null ? c.d() : c.e()));
        if (obj == null) {
            return;
        }
        ((l9.l) obj).m(K());
    }

    private final boolean a0(j jVar, int i10, long j10) {
        Object objB;
        do {
            objB = jVar.B(i10);
            if (objB != null && objB != c.k()) {
                if (objB == c.f17070d) {
                    return true;
                }
                if (objB == c.j() || objB == c.z() || objB == c.f() || objB == c.o()) {
                    return false;
                }
                if (objB == c.p()) {
                    return true;
                }
                return objB != c.q() && j10 == Q();
            }
        } while (!jVar.v(i10, objB, c.o()));
        D();
        return false;
    }

    private final boolean b0(long j10, boolean z10) {
        int i10 = (int) (j10 >> 60);
        if (i10 == 0 || i10 == 1) {
            return false;
        }
        if (i10 == 2) {
            A(j10 & 1152921504606846975L);
            return (z10 && W()) ? false : true;
        }
        if (i10 == 3) {
            z(j10 & 1152921504606846975L);
            return true;
        }
        throw new IllegalStateException(("unexpected close status: " + i10).toString());
    }

    private final boolean d0(long j10) {
        return b0(j10, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean f0(long j10) {
        return b0(j10, false);
    }

    private final boolean h0() {
        long jI = I();
        return jI == 0 || jI == LongCompanionObject.MAX_VALUE;
    }

    private final long i0(j jVar) {
        do {
            int i10 = c.f17068b;
            while (true) {
                i10--;
                if (-1 < i10) {
                    long j10 = (jVar.f19557c * ((long) c.f17068b)) + ((long) i10);
                    if (j10 >= Q()) {
                        while (true) {
                            Object objB = jVar.B(i10);
                            if (objB != null && objB != c.k()) {
                                if (objB != c.f17070d) {
                                    break;
                                }
                                return j10;
                            }
                            if (jVar.v(i10, objB, c.z())) {
                                jVar.t();
                                break;
                            }
                        }
                    } else {
                        return -1L;
                    }
                } else {
                    break;
                }
            }
            jVar = (j) jVar.h();
        } while (jVar != null);
        return -1L;
    }

    private final void j0() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f17050s;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if (((int) (j10 >> 60)) != 0) {
                return;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, c.w(1152921504606846975L & j10, 1)));
    }

    private final void k0() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f17050s;
        do {
            j10 = atomicLongFieldUpdater.get(this);
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, c.w(1152921504606846975L & j10, 3)));
    }

    private final void l0() {
        long j10;
        long jW;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f17050s;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            int i10 = (int) (j10 >> 60);
            if (i10 == 0) {
                jW = c.w(1152921504606846975L & j10, 2);
            } else if (i10 != 1) {
                return;
            } else {
                jW = c.w(1152921504606846975L & j10, 3);
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, jW));
    }

    private final void m0(long j10, j jVar) {
        j jVar2;
        j jVar3;
        while (jVar.f19557c < j10 && (jVar3 = (j) jVar.f()) != null) {
            jVar = jVar3;
        }
        while (true) {
            if (!jVar.k() || (jVar2 = (j) jVar.f()) == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f17056y;
                while (true) {
                    c0 c0Var = (c0) atomicReferenceFieldUpdater.get(this);
                    if (c0Var.f19557c >= jVar.f19557c) {
                        return;
                    }
                    if (!jVar.u()) {
                        break;
                    }
                    if (androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, c0Var, jVar)) {
                        if (c0Var.p()) {
                            c0Var.n();
                            return;
                        }
                        return;
                    } else if (jVar.p()) {
                        jVar.n();
                    }
                }
            } else {
                jVar = jVar2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o0(oc.m mVar) {
        y8.x.a aVar = y8.x.f23732q;
        mVar.o(y8.x.b(y.a(N())));
    }

    private final Object p0(Object obj, c9.e eVar) {
        o0 o0VarD;
        oc.n nVar = new oc.n(d9.b.c(eVar), 1);
        nVar.C();
        l9.l lVar = this.f17059q;
        if (lVar == null || (o0VarD = x.d(lVar, obj, null, 2, null)) == null) {
            Throwable thR = R();
            y8.x.a aVar = y8.x.f23732q;
            nVar.o(y8.x.b(y.a(thR)));
        } else {
            y8.g.a(o0VarD, R());
            y8.x.a aVar2 = y8.x.f23732q;
            nVar.o(y8.x.b(y.a(o0VarD)));
        }
        Object objV = nVar.v();
        if (objV == d9.b.f()) {
            e9.h.c(eVar);
        }
        return objV == d9.b.f() ? objV : n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q0(Object obj, oc.m mVar) {
        l9.l lVar = this.f17059q;
        if (lVar != null) {
            x.b(lVar, obj, mVar.getContext());
        }
        Throwable thR = R();
        y8.x.a aVar = y8.x.f23732q;
        mVar.o(y8.x.b(y.a(thR)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t0(v2 v2Var, j jVar, int i10) {
        s0();
        v2Var.a(jVar, i10);
    }

    private final boolean u(long j10) {
        return j10 < I() || j10 < Q() + ((long) this.f17058p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u0(v2 v2Var, j jVar, int i10) {
        v2Var.a(jVar, i10 + c.f17068b);
    }

    static /* synthetic */ <T extends Throwable> Object v0(b bVar, c9.e eVar) throws T {
        j jVar;
        j jVar2 = (j) O().get(bVar);
        while (!bVar.c0()) {
            long andIncrement = P().getAndIncrement(bVar);
            int i10 = c.f17068b;
            long j10 = andIncrement / ((long) i10);
            int i11 = (int) (andIncrement % ((long) i10));
            if (jVar2.f19557c != j10) {
                j jVarF = bVar.F(j10, jVar2);
                if (jVarF == null) {
                    continue;
                } else {
                    jVar = jVarF;
                }
            } else {
                jVar = jVar2;
            }
            b bVar2 = bVar;
            Object objJ0 = bVar2.J0(jVar, i11, andIncrement, null);
            if (objJ0 == c.r()) {
                throw new IllegalStateException("unexpected");
            }
            if (objJ0 != c.h()) {
                if (objJ0 == c.s()) {
                    return bVar2.w0(jVar, i11, andIncrement, eVar);
                }
                jVar.b();
                return objJ0;
            }
            if (andIncrement < bVar2.U()) {
                jVar.b();
            }
            bVar = bVar2;
            jVar2 = jVar;
        }
        throw (T) e0.a(bVar.N());
    }

    private final void w(j jVar, long j10) {
        Object objB = tc.l.b(null, 1, null);
        loop0: while (jVar != null) {
            for (int i10 = c.f17068b - 1; -1 < i10; i10--) {
                if ((jVar.f19557c * ((long) c.f17068b)) + ((long) i10) < j10) {
                    break loop0;
                }
                while (true) {
                    Object objB2 = jVar.B(i10);
                    if (objB2 != null && objB2 != c.k()) {
                        if (!(objB2 instanceof u)) {
                            if (!(objB2 instanceof v2)) {
                                break;
                            }
                            if (jVar.v(i10, objB2, c.z())) {
                                objB = tc.l.c(objB, objB2);
                                jVar.C(i10, true);
                                break;
                            }
                        } else {
                            if (jVar.v(i10, objB2, c.z())) {
                                objB = tc.l.c(objB, ((u) objB2).f17097a);
                                jVar.C(i10, true);
                                break;
                            }
                        }
                    } else {
                        if (jVar.v(i10, objB2, c.z())) {
                            jVar.t();
                            break;
                        }
                    }
                }
            }
            jVar = (j) jVar.h();
        }
        if (objB != null) {
            if (!(objB instanceof ArrayList)) {
                y0((v2) objB);
                return;
            }
            m9.t.c(objB, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
            ArrayList arrayList = (ArrayList) objB;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                y0((v2) arrayList.get(size));
            }
        }
    }

    private final Object w0(j jVar, int i10, long j10, c9.e eVar) {
        l9.l lVar;
        c9.i context;
        j jVar2;
        oc.n nVarB = oc.p.b(d9.b.c(eVar));
        try {
            Object objJ0 = J0(jVar, i10, j10, nVarB);
            if (objJ0 == c.r()) {
                t0(nVarB, jVar, i10);
            } else {
                l9.l lVarA = null;
                lVarA = null;
                if (objJ0 == c.h()) {
                    if (j10 < U()) {
                        jVar.b();
                    }
                    j jVar3 = (j) O().get(this);
                    while (true) {
                        if (c0()) {
                            o0(nVarB);
                        } else {
                            long andIncrement = P().getAndIncrement(this);
                            int i11 = c.f17068b;
                            long j11 = andIncrement / ((long) i11);
                            int i12 = (int) (andIncrement % ((long) i11));
                            if (jVar3.f19557c != j11) {
                                j jVarF = F(j11, jVar3);
                                if (jVarF != null) {
                                    jVar2 = jVarF;
                                } else {
                                    continue;
                                }
                            } else {
                                jVar2 = jVar3;
                            }
                            objJ0 = J0(jVar2, i12, andIncrement, nVarB);
                            j jVar4 = jVar2;
                            if (objJ0 == c.r()) {
                                oc.n nVar = j0.a(nVarB) ? nVarB : null;
                                if (nVar != null) {
                                    t0(nVar, jVar4, i12);
                                }
                            } else if (objJ0 == c.h()) {
                                if (andIncrement < U()) {
                                    jVar4.b();
                                }
                                jVar3 = jVar4;
                            } else {
                                if (objJ0 == c.s()) {
                                    throw new IllegalStateException("unexpected");
                                }
                                jVar4.b();
                                lVar = this.f17059q;
                                if (lVar != null) {
                                    context = nVarB.getContext();
                                    lVarA = x.a(lVar, objJ0, context);
                                }
                                nVarB.H(objJ0, lVarA);
                            }
                        }
                    }
                } else {
                    jVar.b();
                    lVar = this.f17059q;
                    if (lVar != null) {
                        context = nVarB.getContext();
                        lVarA = x.a(lVar, objJ0, context);
                    }
                    nVarB.H(objJ0, lVarA);
                }
            }
            Object objV = nVarB.v();
            if (objV == d9.b.f()) {
                e9.h.c(eVar);
            }
            return objV;
        } catch (Throwable th) {
            nVarB.M();
            throw th;
        }
    }

    private final j x() {
        Object obj = f17056y.get(this);
        j jVar = (j) f17054w.get(this);
        if (jVar.f19557c > ((j) obj).f19557c) {
            obj = jVar;
        }
        j jVar2 = (j) f17055x.get(this);
        if (jVar2.f19557c > ((j) obj).f19557c) {
            obj = jVar2;
        }
        return (j) tc.c.b((tc.d) obj);
    }

    private final void x0(j jVar) {
        l9.l lVar = this.f17059q;
        o0 o0VarC = null;
        Object objB = tc.l.b(null, 1, null);
        loop0: do {
            for (int i10 = c.f17068b - 1; -1 < i10; i10--) {
                long j10 = (jVar.f19557c * ((long) c.f17068b)) + ((long) i10);
                while (true) {
                    Object objB2 = jVar.B(i10);
                    if (objB2 == c.f()) {
                        break loop0;
                    }
                    if (objB2 != c.f17070d) {
                        if (objB2 != c.k() && objB2 != null) {
                            if (!(objB2 instanceof v2) && !(objB2 instanceof u)) {
                                if (objB2 != c.p() && objB2 != c.q()) {
                                    if (objB2 != c.p()) {
                                        break;
                                    }
                                } else {
                                    break loop0;
                                }
                            } else {
                                if (j10 < Q()) {
                                    break loop0;
                                }
                                v2 v2Var = objB2 instanceof u ? ((u) objB2).f17097a : (v2) objB2;
                                if (jVar.v(i10, objB2, c.z())) {
                                    if (lVar != null) {
                                        o0VarC = x.c(lVar, jVar.A(i10), o0VarC);
                                    }
                                    objB = tc.l.c(objB, v2Var);
                                    jVar.w(i10);
                                    jVar.t();
                                    break;
                                }
                            }
                        } else {
                            if (jVar.v(i10, objB2, c.z())) {
                                jVar.t();
                                break;
                            }
                        }
                    } else {
                        if (j10 < Q()) {
                            break loop0;
                        }
                        if (jVar.v(i10, objB2, c.z())) {
                            if (lVar != null) {
                                o0VarC = x.c(lVar, jVar.A(i10), o0VarC);
                            }
                            jVar.w(i10);
                            jVar.t();
                            break;
                        }
                    }
                }
            }
            jVar = (j) jVar.h();
        } while (jVar != null);
        if (objB != null) {
            if (objB instanceof ArrayList) {
                m9.t.c(objB, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>{ kotlin.collections.TypeAliasesKt.ArrayList<E of kotlinx.coroutines.internal.InlineList> }");
                ArrayList arrayList = (ArrayList) objB;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    z0((v2) arrayList.get(size));
                }
            } else {
                z0((v2) objB);
            }
        }
        if (o0VarC != null) {
            throw o0VarC;
        }
    }

    private final void y0(v2 v2Var) {
        A0(v2Var, true);
    }

    private final void z(long j10) {
        x0(A(j10));
    }

    private final void z0(v2 v2Var) {
        A0(v2Var, false);
    }

    protected final void C(long j10) {
        j jVarF;
        o0 o0VarD;
        j jVar = (j) f17055x.get(this);
        while (true) {
            long j11 = f17051t.get(this);
            if (j10 < Math.max(((long) this.f17058p) + j11, I())) {
                return;
            }
            if (f17051t.compareAndSet(this, j11, 1 + j11)) {
                int i10 = c.f17068b;
                long j12 = j11 / ((long) i10);
                int i11 = (int) (j11 % ((long) i10));
                if (jVar.f19557c != j12) {
                    jVarF = F(j12, jVar);
                    if (jVarF == null) {
                        continue;
                    }
                } else {
                    jVarF = jVar;
                }
                Object objJ0 = J0(jVarF, i11, j11, null);
                if (objJ0 != c.h()) {
                    jVarF.b();
                    l9.l lVar = this.f17059q;
                    if (lVar != null && (o0VarD = x.d(lVar, objJ0, null, 2, null)) != null) {
                        throw o0VarD;
                    }
                } else if (j11 < U()) {
                    jVarF.b();
                }
                jVar = jVarF;
            }
        }
    }

    protected final Object G0(Object obj) {
        j jVarG;
        Object obj2 = c.f17070d;
        j jVar = (j) S().get(this);
        while (true) {
            long andIncrement = T().getAndIncrement(this);
            long j10 = 1152921504606846975L & andIncrement;
            boolean zF0 = f0(andIncrement);
            int i10 = c.f17068b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (jVar.f19557c != j11) {
                jVarG = G(j11, jVar);
                if (jVarG == null) {
                    if (zF0) {
                        return h.f17091b.a(R());
                    }
                }
            } else {
                jVarG = jVar;
            }
            Object obj3 = obj;
            int iL0 = L0(jVarG, i11, obj3, j10, obj2, zF0);
            jVar = jVarG;
            if (iL0 == 0) {
                jVar.b();
                return h.f17091b.c(n0.f23721a);
            }
            if (iL0 == 1) {
                return h.f17091b.c(n0.f23721a);
            }
            if (iL0 == 2) {
                if (zF0) {
                    jVar.t();
                    return h.f17091b.a(R());
                }
                v2 v2Var = obj2 instanceof v2 ? (v2) obj2 : null;
                if (v2Var != null) {
                    u0(v2Var, jVar, i11);
                }
                C((jVar.f19557c * ((long) i10)) + ((long) i11));
                return h.f17091b.c(n0.f23721a);
            }
            if (iL0 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iL0 == 4) {
                if (j10 < Q()) {
                    jVar.b();
                }
                return h.f17091b.a(R());
            }
            if (iL0 == 5) {
                jVar.b();
            }
            obj = obj3;
        }
    }

    protected final Throwable K() {
        return (Throwable) f17057z.get(this);
    }

    public final void P0(long j10) {
        b bVar = this;
        if (bVar.h0()) {
            return;
        }
        while (bVar.I() <= j10) {
            bVar = this;
        }
        int i10 = c.g();
        for (int i11 = 0; i11 < i10; i11++) {
            long jI = bVar.I();
            if (jI == (DurationKt.MAX_MILLIS & f17053v.get(bVar)) && jI == bVar.I()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f17053v;
        while (true) {
            long j11 = atomicLongFieldUpdater.get(bVar);
            if (atomicLongFieldUpdater.compareAndSet(bVar, j11, c.v(j11 & DurationKt.MAX_MILLIS, true))) {
                break;
            } else {
                bVar = this;
            }
        }
        while (true) {
            long jI2 = bVar.I();
            long j12 = f17053v.get(bVar);
            long j13 = j12 & DurationKt.MAX_MILLIS;
            boolean z10 = (4611686018427387904L & j12) != 0;
            if (jI2 == j13 && jI2 == bVar.I()) {
                break;
            }
            if (z10) {
                bVar = this;
            } else {
                bVar = this;
                f17053v.compareAndSet(bVar, j12, c.v(j13, true));
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f17053v;
        while (true) {
            long j14 = atomicLongFieldUpdater2.get(bVar);
            boolean zCompareAndSet = atomicLongFieldUpdater2.compareAndSet(bVar, j14, c.v(j14 & DurationKt.MAX_MILLIS, false));
            AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
            if (zCompareAndSet) {
                return;
            }
            atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
            bVar = this;
        }
    }

    public final long Q() {
        return f17051t.get(this);
    }

    protected final Throwable R() {
        Throwable thK = K();
        return thK == null ? new n("Channel was closed") : thK;
    }

    public final long U() {
        return f17050s.get(this) & 1152921504606846975L;
    }

    public final boolean W() {
        while (true) {
            j jVarF = (j) f17055x.get(this);
            long jQ = Q();
            if (U() <= jQ) {
                return false;
            }
            int i10 = c.f17068b;
            long j10 = jQ / ((long) i10);
            if (jVarF.f19557c == j10 || (jVarF = F(j10, jVarF)) != null) {
                jVarF.b();
                if (a0(jVarF, (int) (jQ % ((long) i10)), jQ)) {
                    return true;
                }
                f17051t.compareAndSet(this, jQ, 1 + jQ);
            } else if (((j) f17055x.get(this)).f19557c < j10) {
                return false;
            }
        }
    }

    public boolean c0() {
        return d0(f17050s.get(this));
    }

    @Override // qc.s
    public final void d(CancellationException cancellationException) {
        v(cancellationException);
    }

    @Override // qc.t
    public Object e(Object obj, c9.e eVar) {
        return B0(this, obj, eVar);
    }

    public boolean e0() {
        return f0(f17050s.get(this));
    }

    protected boolean g0() {
        return false;
    }

    @Override // qc.s
    public f iterator() {
        return new a();
    }

    @Override // qc.s
    public Object j() {
        j jVarF;
        long j10 = f17051t.get(this);
        long j11 = f17050s.get(this);
        if (d0(j11)) {
            return h.f17091b.a(K());
        }
        if (j10 >= (j11 & 1152921504606846975L)) {
            return h.f17091b.b();
        }
        Object obj = c.i();
        j jVar = (j) O().get(this);
        while (!c0()) {
            long andIncrement = P().getAndIncrement(this);
            int i10 = c.f17068b;
            long j12 = andIncrement / ((long) i10);
            int i11 = (int) (andIncrement % ((long) i10));
            if (jVar.f19557c != j12) {
                jVarF = F(j12, jVar);
                if (jVarF == null) {
                    continue;
                }
            } else {
                jVarF = jVar;
            }
            Object objJ0 = J0(jVarF, i11, andIncrement, obj);
            if (objJ0 == c.r()) {
                v2 v2Var = obj instanceof v2 ? (v2) obj : null;
                if (v2Var != null) {
                    t0(v2Var, jVarF, i11);
                }
                P0(andIncrement);
                jVarF.t();
                return h.f17091b.b();
            }
            if (objJ0 != c.h()) {
                if (objJ0 == c.s()) {
                    throw new IllegalStateException("unexpected");
                }
                jVarF.b();
                return h.f17091b.c(objJ0);
            }
            if (andIncrement < U()) {
                jVarF.b();
            }
            jVar = jVarF;
        }
        return h.f17091b.a(K());
    }

    @Override // qc.s
    public Object k(c9.e eVar) {
        return v0(this, eVar);
    }

    @Override // qc.t
    public boolean m(Throwable th) {
        return y(th, false);
    }

    @Override // qc.t
    public Object n(Object obj) {
        j jVarG;
        if (D0(f17050s.get(this))) {
            return h.f17091b.b();
        }
        Object obj2 = c.j();
        j jVar = (j) S().get(this);
        while (true) {
            long andIncrement = T().getAndIncrement(this);
            long j10 = 1152921504606846975L & andIncrement;
            boolean zF0 = f0(andIncrement);
            int i10 = c.f17068b;
            long j11 = j10 / ((long) i10);
            int i11 = (int) (j10 % ((long) i10));
            if (jVar.f19557c != j11) {
                jVarG = G(j11, jVar);
                if (jVarG == null) {
                    if (zF0) {
                        return h.f17091b.a(R());
                    }
                }
            } else {
                jVarG = jVar;
            }
            Object obj3 = obj;
            int iL0 = L0(jVarG, i11, obj3, j10, obj2, zF0);
            jVar = jVarG;
            if (iL0 == 0) {
                jVar.b();
                return h.f17091b.c(n0.f23721a);
            }
            if (iL0 == 1) {
                return h.f17091b.c(n0.f23721a);
            }
            if (iL0 == 2) {
                if (zF0) {
                    jVar.t();
                    return h.f17091b.a(R());
                }
                v2 v2Var = obj2 instanceof v2 ? (v2) obj2 : null;
                if (v2Var != null) {
                    u0(v2Var, jVar, i11);
                }
                jVar.t();
                return h.f17091b.b();
            }
            if (iL0 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iL0 == 4) {
                if (j10 < Q()) {
                    jVar.b();
                }
                return h.f17091b.a(R());
            }
            if (iL0 == 5) {
                jVar.b();
            }
            obj = obj3;
        }
    }

    protected void n0() {
    }

    protected void r0() {
    }

    protected void s0() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String toString() {
        String string;
        StringBuilder sb2 = new StringBuilder();
        int i10 = (int) (f17050s.get(this) >> 60);
        if (i10 == 2) {
            sb2.append("closed,");
        } else if (i10 == 3) {
            sb2.append("cancelled,");
        }
        sb2.append("capacity=" + this.f17058p + ',');
        sb2.append("data=[");
        List listO = z8.u.o(f17055x.get(this), f17054w.get(this), f17056y.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listO) {
            if (((j) obj) != c.n()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j10 = ((j) next).f19557c;
            do {
                Object next2 = it.next();
                long j11 = ((j) next2).f19557c;
                if (j10 > j11) {
                    next = next2;
                    j10 = j11;
                }
            } while (it.hasNext());
        }
        j jVar = (j) next;
        long jQ = Q();
        long jU = U();
        loop2: do {
            int i11 = c.f17068b;
            for (int i12 = 0; i12 < i11; i12++) {
                long j12 = (jVar.f19557c * ((long) c.f17068b)) + ((long) i12);
                if (j12 >= jU && j12 >= jQ) {
                    break loop2;
                }
                Object objB = jVar.B(i12);
                Object objA = jVar.A(i12);
                if (objB instanceof oc.m) {
                    string = (j12 >= jQ || j12 < jU) ? (j12 >= jU || j12 < jQ) ? "cont" : "send" : "receive";
                } else if (objB instanceof u) {
                    string = "EB(" + objB + ')';
                } else if (m9.t.a(objB, c.q()) ? true : m9.t.a(objB, c.p())) {
                    string = "resuming_sender";
                } else if (objB == null || m9.t.a(objB, c.k()) || m9.t.a(objB, c.f()) || m9.t.a(objB, c.o()) || m9.t.a(objB, c.i()) || m9.t.a(objB, c.j()) || m9.t.a(objB, c.z())) {
                    continue;
                } else {
                    string = objB.toString();
                }
                if (objA != null) {
                    sb2.append('(' + string + ',' + objA + "),");
                } else {
                    sb2.append(string + ',');
                }
            }
            jVar = (j) jVar.f();
        } while (jVar != null);
        if (lc.p.O0(sb2) == ',') {
            m9.t.d(sb2.deleteCharAt(sb2.length() - 1), "deleteCharAt(...)");
        }
        sb2.append("]");
        return sb2.toString();
    }

    public boolean v(Throwable th) {
        if (th == null) {
            th = new CancellationException("Channel was cancelled");
        }
        return y(th, true);
    }

    protected boolean y(Throwable th, boolean z10) {
        if (z10) {
            j0();
        }
        boolean zA = androidx.concurrent.futures.b.a(f17057z, this, c.l(), th);
        if (z10) {
            k0();
        } else {
            l0();
        }
        B();
        n0();
        if (zA) {
            Z();
        }
        return zA;
    }
}
