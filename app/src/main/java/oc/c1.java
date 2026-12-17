package oc;

import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c1 extends f0 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f14947r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f14948s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private z8.m f14949t;

    public static /* synthetic */ void f0(c1 c1Var, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        c1Var.e0(z10);
    }

    private final long g0(boolean z10) {
        return z10 ? 4294967296L : 1L;
    }

    public static /* synthetic */ void k0(c1 c1Var, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        c1Var.j0(z10);
    }

    public final void e0(boolean z10) {
        long jG0 = this.f14947r - g0(z10);
        this.f14947r = jG0;
        if (jG0 <= 0 && this.f14948s) {
            shutdown();
        }
    }

    public final void h0(v0 v0Var) {
        z8.m mVar = this.f14949t;
        if (mVar == null) {
            mVar = new z8.m();
            this.f14949t = mVar;
        }
        mVar.addLast(v0Var);
    }

    protected long i0() {
        z8.m mVar = this.f14949t;
        if (mVar == null || mVar.isEmpty()) {
            return LongCompanionObject.MAX_VALUE;
        }
        return 0L;
    }

    public final void j0(boolean z10) {
        this.f14947r += g0(z10);
        if (z10) {
            return;
        }
        this.f14948s = true;
    }

    public final boolean l0() {
        return this.f14947r >= g0(true);
    }

    public final boolean m0() {
        z8.m mVar = this.f14949t;
        if (mVar != null) {
            return mVar.isEmpty();
        }
        return true;
    }

    public abstract long n0();

    public final boolean o0() {
        v0 v0Var;
        z8.m mVar = this.f14949t;
        if (mVar == null || (v0Var = (v0) mVar.y()) == null) {
            return false;
        }
        v0Var.run();
        return true;
    }

    public boolean p0() {
        return false;
    }

    public abstract void shutdown();
}
