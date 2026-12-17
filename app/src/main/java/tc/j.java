package tc;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import oc.c1;
import oc.o2;
import oc.v0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class j extends v0 implements e9.e, c9.e {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f19568w = AtomicReferenceFieldUpdater.newUpdater(j.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final oc.f0 f19569s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final c9.e f19570t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Object f19571u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Object f19572v;

    public j(oc.f0 f0Var, c9.e eVar) {
        super(-1);
        this.f19569s = f0Var;
        this.f19570t = eVar;
        this.f19571u = k.a();
        this.f19572v = j0.b(getContext());
    }

    private final oc.n n() {
        Object obj = f19568w.get(this);
        if (obj instanceof oc.n) {
            return (oc.n) obj;
        }
        return null;
    }

    @Override // oc.v0
    public void b(Object obj, Throwable th) {
        if (obj instanceof oc.b0) {
            ((oc.b0) obj).f14945b.m(th);
        }
    }

    @Override // oc.v0
    public c9.e c() {
        return this;
    }

    @Override // e9.e
    public e9.e g() {
        c9.e eVar = this.f19570t;
        if (eVar instanceof e9.e) {
            return (e9.e) eVar;
        }
        return null;
    }

    @Override // c9.e
    public c9.i getContext() {
        return this.f19570t.getContext();
    }

    @Override // oc.v0
    public Object j() {
        Object obj = this.f19571u;
        this.f19571u = k.a();
        return obj;
    }

    public final void k() {
        while (f19568w.get(this) == k.f19581b) {
        }
    }

    public final oc.n l() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f19568w;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                f19568w.set(this, k.f19581b);
                return null;
            }
            if (obj instanceof oc.n) {
                if (androidx.concurrent.futures.b.a(f19568w, this, obj, k.f19581b)) {
                    return (oc.n) obj;
                }
            } else if (obj != k.f19581b && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    public final void m(c9.i iVar, Object obj) {
        this.f19571u = obj;
        this.f15035r = 1;
        this.f19569s.b0(iVar, this);
    }

    @Override // c9.e
    public void o(Object obj) {
        c9.i context = this.f19570t.getContext();
        Object objD = oc.d0.d(obj, null, 1, null);
        if (this.f19569s.c0(context)) {
            this.f19571u = objD;
            this.f15035r = 0;
            this.f19569s.a0(context, this);
            return;
        }
        c1 c1VarB = o2.f15010a.b();
        if (c1VarB.l0()) {
            this.f19571u = objD;
            this.f15035r = 0;
            c1VarB.h0(this);
            return;
        }
        c1VarB.j0(true);
        try {
            c9.i context2 = getContext();
            Object objC = j0.c(context2, this.f19572v);
            try {
                this.f19570t.o(obj);
                y8.n0 n0Var = y8.n0.f23721a;
                j0.a(context2, objC);
                while (c1VarB.o0()) {
                }
            } catch (Throwable th) {
                j0.a(context2, objC);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                i(th2, null);
            } finally {
                c1VarB.e0(true);
            }
        }
    }

    public final boolean q() {
        return f19568w.get(this) != null;
    }

    public final boolean r(Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f19568w;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            f0 f0Var = k.f19581b;
            if (m9.t.a(obj, f0Var)) {
                if (androidx.concurrent.futures.b.a(f19568w, this, f0Var, th)) {
                    return true;
                }
            } else {
                if (obj instanceof Throwable) {
                    return true;
                }
                if (androidx.concurrent.futures.b.a(f19568w, this, obj, null)) {
                    return false;
                }
            }
        }
    }

    public final void s() {
        k();
        oc.n nVarN = n();
        if (nVarN != null) {
            nVarN.q();
        }
    }

    public final Throwable t(oc.m mVar) {
        f0 f0Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f19568w;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            f0Var = k.f19581b;
            if (obj != f0Var) {
                if (obj instanceof Throwable) {
                    if (androidx.concurrent.futures.b.a(f19568w, this, obj, null)) {
                        return (Throwable) obj;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        } while (!androidx.concurrent.futures.b.a(f19568w, this, f0Var, mVar));
        return null;
    }

    public String toString() {
        return "DispatchedContinuation[" + this.f19569s + ", " + oc.n0.c(this.f19570t) + ']';
    }
}
