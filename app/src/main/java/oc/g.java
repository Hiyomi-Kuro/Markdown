package oc;

import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class g extends a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Thread f14976s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final c1 f14977t;

    public g(c9.i iVar, Thread thread, c1 c1Var) {
        super(iVar, true, true);
        this.f14976s = thread;
        this.f14977t = c1Var;
    }

    @Override // oc.x1
    protected boolean B0() {
        return true;
    }

    @Override // oc.x1
    protected void C(Object obj) {
        if (m9.t.a(Thread.currentThread(), this.f14976s)) {
            return;
        }
        Thread thread = this.f14976s;
        migration.probe.alias.__NativeAliasOcC.a();
        LockSupport.unpark(thread);
    }

    public final <T extends Throwable> Object h1() throws T {
        migration.probe.alias.__NativeAliasOcC.a();
        try {
            c1 c1Var = this.f14977t;
            if (c1Var != null) {
                c1.k0(c1Var, false, 1, null);
            }
            while (!Thread.interrupted()) {
                try {
                    c1 c1Var2 = this.f14977t;
                    long jN0 = c1Var2 != null ? c1Var2.n0() : LongCompanionObject.MAX_VALUE;
                    if (f()) {
                        c1 c1Var3 = this.f14977t;
                        if (c1Var3 != null) {
                            c1.f0(c1Var3, false, 1, null);
                        }
                        migration.probe.alias.__NativeAliasOcC.a();
                        Object objH = y1.h(t0());
                        a0 a0Var = objH instanceof a0 ? (a0) objH : null;
                        if (a0Var == null) {
                            return objH;
                        }
                        throw (T) a0Var.f14941a;
                    }
                    migration.probe.alias.__NativeAliasOcC.a();
                    LockSupport.parkNanos(this, jN0);
                } catch (Throwable th) {
                    c1 c1Var4 = this.f14977t;
                    if (c1Var4 != null) {
                        c1.f0(c1Var4, false, 1, null);
                    }
                    throw (T) th;
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            a0(interruptedException);
            throw (T) interruptedException;
        } catch (Throwable th2) {
            migration.probe.alias.__NativeAliasOcC.a();
            throw (T) th2;
        }
    }
}
