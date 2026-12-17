package oc;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class o0 extends d1 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final o0 f15006x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final long f15007y;

    static {
        Long l10;
        o0 o0Var = new o0();
        f15006x = o0Var;
        c1.k0(o0Var, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l10 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l10 = 1000L;
        }
        f15007y = timeUnit.toNanos(l10.longValue());
    }

    private o0() {
    }

    private final synchronized void J0() {
        if (M0()) {
            debugStatus = 3;
            D0();
            m9.t.c(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    private final synchronized Thread K0() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setContextClassLoader(o0.class.getClassLoader());
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    private final boolean L0() {
        return debugStatus == 4;
    }

    private final boolean M0() {
        int i10 = debugStatus;
        return i10 == 2 || i10 == 3;
    }

    private final synchronized boolean N0() {
        if (M0()) {
            return false;
        }
        debugStatus = 1;
        m9.t.c(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return true;
    }

    private final void O0() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // oc.e1
    protected Thread q0() {
        Thread thread = _thread;
        return thread == null ? K0() : thread;
    }

    @Override // oc.e1
    protected void r0(long j10, d1.c cVar) {
        O0();
    }

    @Override // java.lang.Runnable
    public void run() {
        o2.f15010a.d(this);
        oc.c.a();
        try {
            if (!N0()) {
                return;
            }
            long j10 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jN0 = n0();
                if (jN0 == LongCompanionObject.MAX_VALUE) {
                    oc.c.a();
                    long jNanoTime = System.nanoTime();
                    if (j10 == LongCompanionObject.MAX_VALUE) {
                        j10 = f15007y + jNanoTime;
                    }
                    long j11 = j10 - jNanoTime;
                    if (j11 <= 0) {
                        return;
                    }
                    jN0 = s9.g.i(jN0, j11);
                } else {
                    j10 = Long.MAX_VALUE;
                }
                if (jN0 > 0) {
                    if (M0()) {
                        return;
                    } else {
                        oc.c.a();
                        LockSupport.parkNanos(this, jN0);
                    }
                }
            }
        } finally {
            _thread = null;
            J0();
            oc.c.a();
            if (!B0()) {
                q0();
            }
        }
    }

    @Override // oc.d1, oc.c1
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // oc.d1, oc.s0
    public y0 u(long j10, Runnable runnable, c9.i iVar) {
        return G0(j10, runnable);
    }

    @Override // oc.d1
    public void w0(Runnable runnable) {
        if (L0()) {
            O0();
        }
        super.w0(runnable);
    }
}
