package oc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w0 {
    public static final void a(v0 v0Var, int i10) {
        c9.e eVarC = v0Var.c();
        boolean z10 = i10 == 4;
        if (z10 || !(eVarC instanceof tc.j) || b(i10) != b(v0Var.f15035r)) {
            d(v0Var, eVarC, z10);
            return;
        }
        f0 f0Var = ((tc.j) eVarC).f19569s;
        c9.i context = eVarC.getContext();
        if (f0Var.c0(context)) {
            f0Var.a0(context, v0Var);
        } else {
            e(v0Var);
        }
    }

    public static final boolean b(int i10) {
        return i10 == 1 || i10 == 2;
    }

    public static final boolean c(int i10) {
        return i10 == 2;
    }

    public static final void d(v0 v0Var, c9.e eVar, boolean z10) {
        Object objE;
        Object objJ = v0Var.j();
        Throwable thD = v0Var.d(objJ);
        if (thD != null) {
            y8.x.a aVar = y8.x.f23732q;
            objE = y8.y.a(thD);
        } else {
            y8.x.a aVar2 = y8.x.f23732q;
            objE = v0Var.e(objJ);
        }
        Object objB = y8.x.b(objE);
        if (!z10) {
            eVar.o(objB);
            return;
        }
        m9.t.c(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        tc.j jVar = (tc.j) eVar;
        c9.e eVar2 = jVar.f19570t;
        Object obj = jVar.f19572v;
        c9.i context = eVar2.getContext();
        Object objC = tc.j0.c(context, obj);
        t2 t2VarG = objC != tc.j0.f19573a ? e0.g(eVar2, context, objC) : null;
        try {
            jVar.f19570t.o(objB);
            y8.n0 n0Var = y8.n0.f23721a;
        } finally {
            if (t2VarG == null || t2VarG.h1()) {
                tc.j0.a(context, objC);
            }
        }
    }

    private static final void e(v0 v0Var) {
        c1 c1VarB = o2.f15010a.b();
        if (c1VarB.l0()) {
            c1VarB.h0(v0Var);
            return;
        }
        c1VarB.j0(true);
        try {
            d(v0Var, v0Var.c(), true);
            do {
            } while (c1VarB.o0());
        } catch (Throwable th) {
            try {
                v0Var.i(th, null);
            } finally {
                c1VarB.e0(true);
            }
        }
    }
}
