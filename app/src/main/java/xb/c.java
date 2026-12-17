package xb;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f23193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l9.l f23194d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Lock lock, Runnable runnable, l9.l lVar) {
        super(lock);
        t.e(lock, "lock");
        t.e(runnable, "checkCancelled");
        t.e(lVar, "interruptedExceptionHandler");
        this.f23193c = runnable;
        this.f23194d = lVar;
    }

    @Override // xb.d, xb.k
    public void lock() {
        while (true) {
            try {
                if (a().tryLock(50L, TimeUnit.MILLISECONDS)) {
                    return;
                }
                this.f23193c.run();
            } catch (InterruptedException e10) {
                this.f23194d.m(e10);
                return;
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(Runnable runnable, l9.l lVar) {
        this(new ReentrantLock(), runnable, lVar);
        t.e(runnable, "checkCancelled");
        t.e(lVar, "interruptedExceptionHandler");
    }
}
