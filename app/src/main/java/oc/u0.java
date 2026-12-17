package oc;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class u0 extends tc.b0 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f15033t = AtomicIntegerFieldUpdater.newUpdater(u0.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    public u0(c9.i iVar, c9.e eVar) {
        super(iVar, eVar);
    }

    private final boolean j1() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f15033t;
        do {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f15033t.compareAndSet(this, 0, 2));
        return true;
    }

    private final boolean k1() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f15033t;
        do {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f15033t.compareAndSet(this, 0, 1));
        return true;
    }

    @Override // tc.b0, oc.x1
    protected void C(Object obj) {
        d1(obj);
    }

    @Override // tc.b0, oc.a
    protected void d1(Object obj) {
        if (j1()) {
            return;
        }
        tc.k.c(d9.b.c(this.f19554s), d0.a(obj, this.f19554s), null, 2, null);
    }

    public final <T extends Throwable> Object h1() throws T {
        if (k1()) {
            return d9.b.f();
        }
        Object objH = y1.h(t0());
        if (objH instanceof a0) {
            throw (T) ((a0) objH).f14941a;
        }
        return objH;
    }
}
