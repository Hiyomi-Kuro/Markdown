package xb;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class d implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lock f23195b;

    public d(Lock lock) {
        t.e(lock, "lock");
        this.f23195b = lock;
    }

    protected final Lock a() {
        return this.f23195b;
    }

    @Override // xb.k
    public void lock() {
        this.f23195b.lock();
    }

    @Override // xb.k
    public void unlock() {
        this.f23195b.unlock();
    }

    public /* synthetic */ d(Lock lock, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? new ReentrantLock() : lock);
    }
}
