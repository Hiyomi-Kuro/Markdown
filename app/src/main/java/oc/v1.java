package oc;

import java.util.concurrent.CancellationException;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class v1 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class a extends m9.q implements l9.l {
        a(Object obj) {
            super(1, obj, n1.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            y((Throwable) obj);
            return y8.n0.f23721a;
        }

        public final void y(Throwable th) {
            ((n1) this.f14404q).c(th);
        }
    }

    public static final y a(q1 q1Var) {
        return new t1(q1Var);
    }

    public static /* synthetic */ y b(q1 q1Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            q1Var = null;
        }
        return u1.a(q1Var);
    }

    public static final void c(c9.i iVar, CancellationException cancellationException) {
        q1 q1Var = (q1) iVar.c(q1.f15017k);
        if (q1Var != null) {
            q1Var.d(cancellationException);
        }
    }

    public static final void d(q1 q1Var, String str, Throwable th) {
        q1Var.d(h1.a(str, th));
    }

    public static /* synthetic */ void e(c9.i iVar, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        u1.c(iVar, cancellationException);
    }

    public static /* synthetic */ void f(q1 q1Var, String str, Throwable th, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            th = null;
        }
        u1.d(q1Var, str, th);
    }

    public static final Object g(q1 q1Var, c9.e eVar) {
        q1.a.a(q1Var, null, 1, null);
        Object objX = q1Var.X(eVar);
        return objX == d9.b.f() ? objX : y8.n0.f23721a;
    }

    public static final y0 h(q1 q1Var, y0 y0Var) {
        return m(q1Var, false, false, new a1(y0Var), 3, null);
    }

    public static final void i(c9.i iVar) {
        q1 q1Var = (q1) iVar.c(q1.f15017k);
        if (q1Var != null) {
            u1.j(q1Var);
        }
    }

    public static final void j(q1 q1Var) {
        if (!q1Var.b()) {
            throw q1Var.v();
        }
    }

    public static final q1 k(c9.i iVar) {
        q1 q1Var = (q1) iVar.c(q1.f15017k);
        if (q1Var != null) {
            return q1Var;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + iVar).toString());
    }

    public static final y0 l(q1 q1Var, boolean z10, boolean z11, n1 n1Var) {
        return q1Var instanceof x1 ? ((x1) q1Var).z0(z10, z11, n1Var) : q1Var.r(z10, z11, new a(n1Var));
    }

    public static /* synthetic */ y0 m(q1 q1Var, boolean z10, boolean z11, n1 n1Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        return u1.l(q1Var, z10, z11, n1Var);
    }

    public static final boolean n(c9.i iVar) {
        q1 q1Var = (q1) iVar.c(q1.f15017k);
        if (q1Var != null) {
            return q1Var.b();
        }
        return true;
    }
}
