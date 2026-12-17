package oc;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v0 extends vc.h {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f15035r;

    public v0(int i10) {
        this.f15035r = i10;
    }

    public abstract void b(Object obj, Throwable th);

    public abstract c9.e c();

    public Throwable d(Object obj) {
        a0 a0Var = obj instanceof a0 ? (a0) obj : null;
        if (a0Var != null) {
            return a0Var.f14941a;
        }
        return null;
    }

    public Object e(Object obj) {
        return obj;
    }

    public final void i(Throwable th, Throwable th2) {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            y8.g.a(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        m9.t.b(th);
        h0.a(c().getContext(), new m0("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
    }

    public abstract Object j();

    @Override // java.lang.Runnable
    public final void run() {
        Object objB;
        Object objB2;
        vc.i iVar = this.f20935q;
        try {
            c9.e eVarC = c();
            m9.t.c(eVarC, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            tc.j jVar = (tc.j) eVarC;
            c9.e eVar = jVar.f19570t;
            Object obj = jVar.f19572v;
            c9.i context = eVar.getContext();
            Object objC = tc.j0.c(context, obj);
            t2 t2VarG = objC != tc.j0.f19573a ? e0.g(eVar, context, objC) : null;
            try {
                c9.i context2 = eVar.getContext();
                Object objJ = j();
                Throwable thD = d(objJ);
                q1 q1Var = (thD == null && w0.b(this.f15035r)) ? (q1) context2.c(q1.f15017k) : null;
                if (q1Var != null && !q1Var.b()) {
                    CancellationException cancellationExceptionV = q1Var.v();
                    b(objJ, cancellationExceptionV);
                    y8.x.a aVar = y8.x.f23732q;
                    eVar.o(y8.x.b(y8.y.a(cancellationExceptionV)));
                } else if (thD != null) {
                    y8.x.a aVar2 = y8.x.f23732q;
                    eVar.o(y8.x.b(y8.y.a(thD)));
                } else {
                    y8.x.a aVar3 = y8.x.f23732q;
                    eVar.o(y8.x.b(e(objJ)));
                }
                y8.n0 n0Var = y8.n0.f23721a;
                if (t2VarG == null || t2VarG.h1()) {
                    tc.j0.a(context, objC);
                }
                try {
                    iVar.a();
                    objB2 = y8.x.b(y8.n0.f23721a);
                } catch (Throwable th) {
                    y8.x.a aVar4 = y8.x.f23732q;
                    objB2 = y8.x.b(y8.y.a(th));
                }
                i(null, y8.x.e(objB2));
            } catch (Throwable th2) {
                if (t2VarG == null || t2VarG.h1()) {
                    tc.j0.a(context, objC);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                y8.x.a aVar5 = y8.x.f23732q;
                iVar.a();
                objB = y8.x.b(y8.n0.f23721a);
            } catch (Throwable th4) {
                y8.x.a aVar6 = y8.x.f23732q;
                objB = y8.x.b(y8.y.a(th4));
            }
            i(th3, y8.x.e(objB));
        }
    }
}
