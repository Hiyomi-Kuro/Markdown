package oc;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e1 extends c1 {
    protected abstract Thread q0();

    protected void r0(long j10, d1.c cVar) {
        o0.f15006x.E0(j10, cVar);
    }

    protected final void s0() {
        Thread threadQ0 = q0();
        if (Thread.currentThread() != threadQ0) {
            migration.probe.alias.__NativeAliasOcC.a();
            LockSupport.unpark(threadQ0);
        }
    }
}
