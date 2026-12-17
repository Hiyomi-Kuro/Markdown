package vc;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.LongCompanionObject;
import m9.o0;
import m9.t;
import oc.n0;
import tc.a0;
import tc.f0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements Executor, Closeable {
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f20901p;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f20902q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final long f20903r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f20904s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final vc.d f20905t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final vc.d f20906u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final a0 f20907v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final C0368a f20897w = new C0368a(null);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f20898x = AtomicLongFieldUpdater.newUpdater(a.class, "parkedWorkersStack$volatile");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f20899y = AtomicLongFieldUpdater.newUpdater(a.class, "controlState$volatile");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f20900z = AtomicIntegerFieldUpdater.newUpdater(a.class, "_isTerminated$volatile");
    public static final f0 A = new f0("NOT_IN_STACK");

    /* JADX INFO: renamed from: vc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0368a {
        public /* synthetic */ C0368a(m9.k kVar) {
            this();
        }

        private C0368a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20908a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.PARKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.BLOCKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.CPU_ACQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[d.DORMANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[d.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f20908a = iArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum d {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED;


        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final /* synthetic */ f9.a f20924v = f9.b.a(d.values());
    }

    public a(int i10, int i11, long j10, String str) {
        this.f20901p = i10;
        this.f20902q = i11;
        this.f20903r = j10;
        this.f20904s = str;
        if (i10 < 1) {
            throw new IllegalArgumentException(("Core pool size " + i10 + " should be at least 1").toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(("Max pool size " + i11 + " should be greater than or equals to core pool size " + i10).toString());
        }
        if (i11 > 2097150) {
            throw new IllegalArgumentException(("Max pool size " + i11 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j10 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j10 + " must be positive").toString());
        }
        this.f20905t = new vc.d();
        this.f20906u = new vc.d();
        this.f20907v = new a0((i10 + 1) * 2);
        this.controlState$volatile = ((long) i10) << 42;
        this._isTerminated$volatile = 0;
    }

    private final void I(long j10, boolean z10) {
        if (z10 || O() || M(j10)) {
            return;
        }
        O();
    }

    private final h L(c cVar, h hVar, boolean z10) {
        if (cVar == null || cVar.f20912r == d.TERMINATED) {
            return hVar;
        }
        if (hVar.f20935q.b() == 0 && cVar.f20912r == d.BLOCKING) {
            return hVar;
        }
        cVar.f20916v = true;
        return cVar.f20910p.a(hVar, z10);
    }

    private final boolean M(long j10) {
        if (s9.g.e(((int) (2097151 & j10)) - ((int) ((j10 & 4398044413952L) >> 21)), 0) < this.f20901p) {
            int iC = c();
            if (iC == 1 && this.f20901p > 1) {
                c();
            }
            if (iC > 0) {
                return true;
            }
        }
        return false;
    }

    static /* synthetic */ boolean N(a aVar, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = f20899y.get(aVar);
        }
        return aVar.M(j10);
    }

    private final boolean O() {
        c cVarU;
        do {
            cVarU = u();
            if (cVarU == null) {
                return false;
            }
        } while (!c.f20909x.compareAndSet(cVarU, -1, 0));
        LockSupport.unpark(cVarU);
        return true;
    }

    private final boolean b(h hVar) {
        return hVar.f20935q.b() == 1 ? this.f20906u.a(hVar) : this.f20905t.a(hVar);
    }

    private final int c() {
        synchronized (this.f20907v) {
            try {
                if (isTerminated()) {
                    return -1;
                }
                long j10 = f20899y.get(this);
                int i10 = (int) (j10 & 2097151);
                int iE = s9.g.e(i10 - ((int) ((j10 & 4398044413952L) >> 21)), 0);
                if (iE >= this.f20901p) {
                    return 0;
                }
                if (i10 >= this.f20902q) {
                    return 0;
                }
                int i11 = ((int) (p().get(this) & 2097151)) + 1;
                if (i11 <= 0 || this.f20907v.b(i11) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                c cVar = new c(this, i11);
                this.f20907v.c(i11, cVar);
                if (i11 != ((int) (2097151 & f20899y.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i12 = iE + 1;
                cVar.start();
                return i12;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final c f() {
        Thread threadCurrentThread = Thread.currentThread();
        c cVar = threadCurrentThread instanceof c ? (c) threadCurrentThread : null;
        if (cVar == null || !t.a(a.this, this)) {
            return null;
        }
        return cVar;
    }

    public static /* synthetic */ void l(a aVar, Runnable runnable, i iVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            iVar = l.f20944g;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        aVar.i(runnable, iVar, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicLongFieldUpdater p() {
        return f20899y;
    }

    private final int t(c cVar) {
        Object objI = cVar.i();
        while (objI != A) {
            if (objI == null) {
                return 0;
            }
            c cVar2 = (c) objI;
            int iH = cVar2.h();
            if (iH != 0) {
                return iH;
            }
            objI = cVar2.i();
        }
        return -1;
    }

    private final c u() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f20898x;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            c cVar = (c) this.f20907v.b((int) (2097151 & j10));
            if (cVar == null) {
                return null;
            }
            long j11 = (2097152 + j10) & (-2097152);
            int iT = t(cVar);
            if (iT >= 0 && f20898x.compareAndSet(this, j10, ((long) iT) | j11)) {
                cVar.r(A);
                return cVar;
            }
        }
    }

    public final void A(h hVar) {
        try {
            hVar.run();
            oc.c.a();
        } catch (Throwable th) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
            } finally {
                oc.c.a();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    public final void F(long j10) throws InterruptedException {
        int i10;
        h hVarG;
        if (f20900z.compareAndSet(this, 0, 1)) {
            c cVarF = f();
            synchronized (this.f20907v) {
                i10 = (int) (p().get(this) & 2097151);
            }
            if (1 <= i10) {
                int i11 = 1;
                while (true) {
                    Object objB = this.f20907v.b(i11);
                    t.b(objB);
                    c cVar = (c) objB;
                    if (cVar != cVarF) {
                        while (cVar.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(cVar);
                            cVar.join(j10);
                        }
                        cVar.f20910p.j(this.f20906u);
                    }
                    if (i11 == i10) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.f20906u.b();
            this.f20905t.b();
            while (true) {
                if (cVarF == null) {
                    hVarG = (h) this.f20905t.e();
                    if (hVarG == null && (hVarG = (h) this.f20906u.e()) == null) {
                        break;
                    }
                } else {
                    hVarG = cVarF.g(true);
                    if (hVarG == null) {
                        hVarG = (h) this.f20905t.e();
                        if (hVarG == null) {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
                A(hVarG);
            }
            if (cVarF != null) {
                cVarF.u(d.TERMINATED);
            }
            f20898x.set(this, 0L);
            f20899y.set(this, 0L);
        }
    }

    public final void K() {
        if (O() || N(this, 0L, 1, null)) {
            return;
        }
        O();
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable failure) throws T {
        throw (T) failure;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            F(10000L);
        } catch (InterruptedException failure) {
            throw throwUnchecked(failure);
        }
    }

    public final h d(Runnable runnable, i iVar) {
        long jA = l.f20943f.a();
        if (!(runnable instanceof h)) {
            return new k(runnable, jA, iVar);
        }
        h hVar = (h) runnable;
        hVar.f20934p = jA;
        hVar.f20935q = iVar;
        return hVar;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        l(this, runnable, null, false, 6, null);
    }

    public final void i(Runnable runnable, i iVar, boolean z10) {
        oc.c.a();
        h hVarD = d(runnable, iVar);
        boolean z11 = false;
        boolean z12 = hVarD.f20935q.b() == 1;
        long jAddAndGet = z12 ? f20899y.addAndGet(this, 2097152L) : 0L;
        c cVarF = f();
        h hVarL = L(cVarF, hVarD, z10);
        if (hVarL != null && !b(hVarL)) {
            throw new RejectedExecutionException(this.f20904s + " was terminated");
        }
        if (z10 && cVarF != null) {
            z11 = true;
        }
        if (z12) {
            I(jAddAndGet, z11);
        } else {
            if (z11) {
                return;
            }
            K();
        }
    }

    public final boolean isTerminated() {
        return f20900z.get(this) != 0;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int iA = this.f20907v.a();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 1; i15 < iA; i15++) {
            c cVar = (c) this.f20907v.b(i15);
            if (cVar != null) {
                int i16 = cVar.f20910p.i();
                int i17 = b.f20908a[cVar.f20912r.ordinal()];
                if (i17 == 1) {
                    i12++;
                } else if (i17 == 2) {
                    i11++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i16);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (i17 == 3) {
                    i10++;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(i16);
                    sb3.append('c');
                    arrayList.add(sb3.toString());
                } else if (i17 == 4) {
                    i13++;
                    if (i16 > 0) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(i16);
                        sb4.append('d');
                        arrayList.add(sb4.toString());
                    }
                } else if (i17 == 5) {
                    i14++;
                }
            }
        }
        long j10 = f20899y.get(this);
        return this.f20904s + '@' + n0.b(this) + "[Pool Size {core = " + this.f20901p + ", max = " + this.f20902q + "}, Worker States {CPU = " + i10 + ", blocking = " + i11 + ", parked = " + i12 + ", dormant = " + i13 + ", terminated = " + i14 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.f20905t.c() + ", global blocking queue size = " + this.f20906u.c() + ", Control State {created workers= " + ((int) (2097151 & j10)) + ", blocking tasks = " + ((int) ((4398044413952L & j10) >> 21)) + ", CPUs acquired = " + (this.f20901p - ((int) ((9223367638808264704L & j10) >> 42))) + "}]";
    }

    public final boolean v(c cVar) {
        long j10;
        int iH;
        if (cVar.i() != A) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f20898x;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            iH = cVar.h();
            cVar.r(this.f20907v.b((int) (2097151 & j10)));
        } while (!f20898x.compareAndSet(this, j10, ((2097152 + j10) & (-2097152)) | ((long) iH)));
        return true;
    }

    public final void y(c cVar, int i10, int i11) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f20898x;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            int iT = (int) (2097151 & j10);
            long j11 = (2097152 + j10) & (-2097152);
            if (iT == i10) {
                iT = i11 == 0 ? t(cVar) : i11;
            }
            if (iT >= 0 && f20898x.compareAndSet(this, j10, j11 | ((long) iT))) {
                return;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public final class c extends Thread {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f20909x = AtomicIntegerFieldUpdater.newUpdater(c.class, "workerCtl$volatile");
        private volatile int indexInArray;
        private volatile Object nextParkedWorker;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final n f20910p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final o0 f20911q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public d f20912r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private long f20913s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private long f20914t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private int f20915u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public boolean f20916v;
        private volatile /* synthetic */ int workerCtl$volatile;

        private c() {
            setDaemon(true);
            setContextClassLoader(a.this.getClass().getClassLoader());
            this.f20910p = new n();
            this.f20911q = new o0();
            this.f20912r = d.DORMANT;
            this.nextParkedWorker = a.A;
            int iNanoTime = (int) System.nanoTime();
            this.f20915u = iNanoTime == 0 ? 42 : iNanoTime;
        }

        private final void b(int i10) {
            if (i10 == 0) {
                return;
            }
            a.p().addAndGet(a.this, -2097152L);
            if (this.f20912r != d.TERMINATED) {
                this.f20912r = d.DORMANT;
            }
        }

        private final void c(int i10) {
            if (i10 != 0 && u(d.BLOCKING)) {
                a.this.K();
            }
        }

        private final void d(h hVar) {
            int iB = hVar.f20935q.b();
            k(iB);
            c(iB);
            a.this.A(hVar);
            b(iB);
        }

        private final h e(boolean z10) {
            h hVarO;
            h hVarO2;
            if (z10) {
                boolean z11 = m(a.this.f20901p * 2) == 0;
                if (z11 && (hVarO2 = o()) != null) {
                    return hVarO2;
                }
                h hVarK = this.f20910p.k();
                if (hVarK != null) {
                    return hVarK;
                }
                if (!z11 && (hVarO = o()) != null) {
                    return hVarO;
                }
            } else {
                h hVarO3 = o();
                if (hVarO3 != null) {
                    return hVarO3;
                }
            }
            return v(3);
        }

        private final h f() {
            h hVarL = this.f20910p.l();
            if (hVarL != null) {
                return hVarL;
            }
            h hVar = (h) a.this.f20906u.e();
            return hVar == null ? v(1) : hVar;
        }

        private final void k(int i10) {
            this.f20913s = 0L;
            if (this.f20912r == d.PARKING) {
                this.f20912r = d.BLOCKING;
            }
        }

        private final boolean l() {
            return this.nextParkedWorker != a.A;
        }

        private final void n() {
            if (this.f20913s == 0) {
                this.f20913s = System.nanoTime() + a.this.f20903r;
            }
            LockSupport.parkNanos(a.this.f20903r);
            if (System.nanoTime() - this.f20913s >= 0) {
                this.f20913s = 0L;
                w();
            }
        }

        private final h o() {
            if (m(2) == 0) {
                h hVar = (h) a.this.f20905t.e();
                return hVar != null ? hVar : (h) a.this.f20906u.e();
            }
            h hVar2 = (h) a.this.f20906u.e();
            return hVar2 != null ? hVar2 : (h) a.this.f20905t.e();
        }

        private final void p() {
            loop0: while (true) {
                boolean z10 = false;
                while (true) {
                    if (a.this.isTerminated() || this.f20912r == d.TERMINATED) {
                        break loop0;
                    }
                    h hVarG = g(this.f20916v);
                    if (hVarG != null) {
                        this.f20914t = 0L;
                        d(hVarG);
                        break;
                    }
                    this.f20916v = false;
                    if (this.f20914t == 0) {
                        t();
                    } else {
                        if (z10) {
                            u(d.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f20914t);
                            this.f20914t = 0L;
                            break;
                        }
                        z10 = true;
                    }
                }
            }
            u(d.TERMINATED);
        }

        private final boolean s() {
            long j10;
            if (this.f20912r == d.CPU_ACQUIRED) {
                return true;
            }
            a aVar = a.this;
            AtomicLongFieldUpdater atomicLongFieldUpdaterP = a.p();
            do {
                j10 = atomicLongFieldUpdaterP.get(aVar);
                if (((int) ((9223367638808264704L & j10) >> 42)) == 0) {
                    return false;
                }
            } while (!a.p().compareAndSet(aVar, j10, j10 - 4398046511104L));
            this.f20912r = d.CPU_ACQUIRED;
            return true;
        }

        private final void t() {
            if (!l()) {
                a.this.v(this);
                return;
            }
            f20909x.set(this, -1);
            while (l() && f20909x.get(this) == -1 && !a.this.isTerminated() && this.f20912r != d.TERMINATED) {
                u(d.PARKING);
                Thread.interrupted();
                n();
            }
        }

        private final h v(int i10) {
            int i11 = (int) (a.p().get(a.this) & 2097151);
            if (i11 < 2) {
                return null;
            }
            int iM = m(i11);
            a aVar = a.this;
            long jMin = Long.MAX_VALUE;
            for (int i12 = 0; i12 < i11; i12++) {
                iM++;
                if (iM > i11) {
                    iM = 1;
                }
                c cVar = (c) aVar.f20907v.b(iM);
                if (cVar != null && cVar != this) {
                    long jR = cVar.f20910p.r(i10, this.f20911q);
                    if (jR == -1) {
                        o0 o0Var = this.f20911q;
                        h hVar = (h) o0Var.f14422p;
                        o0Var.f14422p = null;
                        return hVar;
                    }
                    if (jR > 0) {
                        jMin = Math.min(jMin, jR);
                    }
                }
            }
            if (jMin == LongCompanionObject.MAX_VALUE) {
                jMin = 0;
            }
            this.f20914t = jMin;
            return null;
        }

        private final void w() {
            a aVar = a.this;
            synchronized (aVar.f20907v) {
                try {
                    if (aVar.isTerminated()) {
                        return;
                    }
                    if (((int) (a.p().get(aVar) & 2097151)) <= aVar.f20901p) {
                        return;
                    }
                    if (f20909x.compareAndSet(this, -1, 1)) {
                        int i10 = this.indexInArray;
                        q(0);
                        aVar.y(this, i10, 0);
                        int andDecrement = (int) (2097151 & a.p().getAndDecrement(aVar));
                        if (andDecrement != i10) {
                            Object objB = aVar.f20907v.b(andDecrement);
                            t.b(objB);
                            c cVar = (c) objB;
                            aVar.f20907v.c(i10, cVar);
                            cVar.q(i10);
                            aVar.y(cVar, andDecrement, i10);
                        }
                        aVar.f20907v.c(andDecrement, null);
                        y8.n0 n0Var = y8.n0.f23721a;
                        this.f20912r = d.TERMINATED;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final h g(boolean z10) {
            return s() ? e(z10) : f();
        }

        public final int h() {
            return this.indexInArray;
        }

        public final Object i() {
            return this.nextParkedWorker;
        }

        public final int m(int i10) {
            int i11 = this.f20915u;
            int i12 = i11 ^ (i11 << 13);
            int i13 = i12 ^ (i12 >> 17);
            int i14 = i13 ^ (i13 << 5);
            this.f20915u = i14;
            int i15 = i10 - 1;
            return (i15 & i10) == 0 ? i14 & i15 : (i14 & IntCompanionObject.MAX_VALUE) % i10;
        }

        public final void q(int i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(a.this.f20904s);
            sb2.append("-worker-");
            sb2.append(i10 == 0 ? "TERMINATED" : String.valueOf(i10));
            setName(sb2.toString());
            this.indexInArray = i10;
        }

        public final void r(Object obj) {
            this.nextParkedWorker = obj;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            p();
        }

        public final boolean u(d dVar) {
            d dVar2 = this.f20912r;
            boolean z10 = dVar2 == d.CPU_ACQUIRED;
            if (z10) {
                a.p().addAndGet(a.this, 4398046511104L);
            }
            if (dVar2 != dVar) {
                this.f20912r = dVar;
            }
            return z10;
        }

        public c(a aVar, int i10) {
            this();
            q(i10);
        }
    }
}
