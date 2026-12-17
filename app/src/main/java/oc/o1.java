package oc;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class o1 extends s1 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f15008u = AtomicIntegerFieldUpdater.newUpdater(o1.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final n1 f15009t;

    public o1(n1 n1Var) {
        this.f15009t = n1Var;
    }

    @Override // oc.n1
    public void c(Throwable th) {
        if (f15008u.compareAndSet(this, 0, 1)) {
            this.f15009t.c(th);
        }
    }
}
