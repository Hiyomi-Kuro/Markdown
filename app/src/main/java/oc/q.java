package oc;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class q extends a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f15016c = AtomicIntegerFieldUpdater.newUpdater(q.class, "_resumed$volatile");
    private volatile /* synthetic */ int _resumed$volatile;

    public q(c9.e eVar, Throwable th, boolean z10) {
        super(th == null ? new CancellationException("Continuation " + eVar + " was cancelled normally") : th, z10);
        this._resumed$volatile = 0;
    }

    public final boolean e() {
        return f15016c.compareAndSet(this, 0, 1);
    }
}
