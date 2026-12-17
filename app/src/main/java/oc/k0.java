package oc;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k0 {
    public static final j0 a(c9.i iVar) {
        if (iVar.c(q1.f15017k) == null) {
            iVar = iVar.y(v1.b(null, 1, null));
        }
        return new tc.f(iVar);
    }

    public static final j0 b() {
        return new tc.f(m2.b(null, 1, null).y(x0.c()));
    }

    public static final void c(j0 j0Var, String str, Throwable th) {
        d(j0Var, h1.a(str, th));
    }

    public static final void d(j0 j0Var, CancellationException cancellationException) {
        q1 q1Var = (q1) j0Var.getCoroutineContext().c(q1.f15017k);
        if (q1Var != null) {
            q1Var.d(cancellationException);
            return;
        }
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + j0Var).toString());
    }

    public static /* synthetic */ void e(j0 j0Var, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        d(j0Var, cancellationException);
    }

    public static final Object f(l9.p pVar, c9.e eVar) {
        tc.b0 b0Var = new tc.b0(eVar.getContext(), eVar);
        Object objB = uc.b.b(b0Var, b0Var, pVar);
        if (objB == d9.b.f()) {
            e9.h.c(eVar);
        }
        return objB;
    }

    public static final void g(j0 j0Var) {
        u1.i(j0Var.getCoroutineContext());
    }

    public static final boolean h(j0 j0Var) {
        q1 q1Var = (q1) j0Var.getCoroutineContext().c(q1.f15017k);
        if (q1Var != null) {
            return q1Var.b();
        }
        return true;
    }

    public static final j0 i(j0 j0Var, c9.i iVar) {
        return new tc.f(j0Var.getCoroutineContext().y(iVar));
    }
}
