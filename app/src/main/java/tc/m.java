package tc;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import oc.p0;
import oc.s0;
import oc.y0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class m extends oc.f0 implements s0 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f19584w = AtomicIntegerFieldUpdater.newUpdater(m.class, "runningWorkers$volatile");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final oc.f0 f19585r;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f19586s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final /* synthetic */ s0 f19587t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final r f19588u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Object f19589v;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private final class a implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private Runnable f19590p;

        public a(Runnable runnable) {
            this.f19590p = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10 = 0;
            while (true) {
                try {
                    this.f19590p.run();
                } catch (Throwable th) {
                    oc.h0.a(c9.j.f7120p, th);
                }
                Runnable runnableH0 = m.this.h0();
                if (runnableH0 == null) {
                    return;
                }
                this.f19590p = runnableH0;
                i10++;
                if (i10 >= 16 && m.this.f19585r.c0(m.this)) {
                    m.this.f19585r.a0(m.this, this);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m(oc.f0 f0Var, int i10) {
        this.f19585r = f0Var;
        this.f19586s = i10;
        s0 s0Var = f0Var instanceof s0 ? (s0) f0Var : null;
        this.f19587t = s0Var == null ? p0.a() : s0Var;
        this.f19588u = new r(false);
        this.f19589v = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Runnable h0() {
        while (true) {
            Runnable runnable = (Runnable) this.f19588u.e();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f19589v) {
                f19584w.decrementAndGet(this);
                if (this.f19588u.c() == 0) {
                    return null;
                }
                f19584w.incrementAndGet(this);
            }
        }
    }

    private final boolean i0() {
        synchronized (this.f19589v) {
            if (f19584w.get(this) >= this.f19586s) {
                return false;
            }
            f19584w.incrementAndGet(this);
            return true;
        }
    }

    @Override // oc.f0
    public void a0(c9.i iVar, Runnable runnable) {
        Runnable runnableH0;
        this.f19588u.a(runnable);
        if (f19584w.get(this) >= this.f19586s || !i0() || (runnableH0 = h0()) == null) {
            return;
        }
        this.f19585r.a0(this, new a(runnableH0));
    }

    @Override // oc.f0
    public void b0(c9.i iVar, Runnable runnable) {
        Runnable runnableH0;
        this.f19588u.a(runnable);
        if (f19584w.get(this) >= this.f19586s || !i0() || (runnableH0 = h0()) == null) {
            return;
        }
        this.f19585r.b0(this, new a(runnableH0));
    }

    @Override // oc.s0
    public void l(long j10, oc.m mVar) {
        this.f19587t.l(j10, mVar);
    }

    @Override // oc.s0
    public y0 u(long j10, Runnable runnable, c9.i iVar) {
        return this.f19587t.u(j10, runnable, iVar);
    }
}
