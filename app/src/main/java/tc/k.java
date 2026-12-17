package tc;

import java.util.concurrent.CancellationException;
import oc.c1;
import oc.o2;
import oc.q1;
import oc.t2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f0 f19580a = new f0("UNDEFINED");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f0 f19581b = new f0("REUSABLE_CLAIMED");

    public static final void b(c9.e eVar, Object obj, l9.l lVar) {
        if (!(eVar instanceof j)) {
            eVar.o(obj);
            return;
        }
        j jVar = (j) eVar;
        Object objB = oc.d0.b(obj, lVar);
        if (jVar.f19569s.c0(jVar.getContext())) {
            jVar.f19571u = objB;
            jVar.f15035r = 1;
            jVar.f19569s.a0(jVar.getContext(), jVar);
            return;
        }
        c1 c1VarB = o2.f15010a.b();
        if (c1VarB.l0()) {
            jVar.f19571u = objB;
            jVar.f15035r = 1;
            c1VarB.h0(jVar);
            return;
        }
        c1VarB.j0(true);
        try {
            q1 q1Var = (q1) jVar.getContext().c(q1.f15017k);
            if (q1Var == null || q1Var.b()) {
                c9.e eVar2 = jVar.f19570t;
                Object obj2 = jVar.f19572v;
                c9.i context = eVar2.getContext();
                Object objC = j0.c(context, obj2);
                t2 t2VarG = objC != j0.f19573a ? oc.e0.g(eVar2, context, objC) : null;
                try {
                    jVar.f19570t.o(obj);
                    y8.n0 n0Var = y8.n0.f23721a;
                    if (t2VarG == null || t2VarG.h1()) {
                        j0.a(context, objC);
                    }
                } catch (Throwable th) {
                    if (t2VarG == null || t2VarG.h1()) {
                        j0.a(context, objC);
                    }
                    throw th;
                }
            } else {
                CancellationException cancellationExceptionV = q1Var.v();
                jVar.b(objB, cancellationExceptionV);
                y8.x.a aVar = y8.x.f23732q;
                jVar.o(y8.x.b(y8.y.a(cancellationExceptionV)));
            }
            while (c1VarB.o0()) {
            }
        } catch (Throwable th2) {
            try {
                jVar.i(th2, null);
            } finally {
                c1VarB.e0(true);
            }
        }
    }

    public static /* synthetic */ void c(c9.e eVar, Object obj, l9.l lVar, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            lVar = null;
        }
        b(eVar, obj, lVar);
    }

    public static final boolean d(j jVar) {
        y8.n0 n0Var = y8.n0.f23721a;
        c1 c1VarB = o2.f15010a.b();
        if (c1VarB.m0()) {
            return false;
        }
        if (c1VarB.l0()) {
            jVar.f19571u = n0Var;
            jVar.f15035r = 1;
            c1VarB.h0(jVar);
            return true;
        }
        c1VarB.j0(true);
        try {
            jVar.run();
            do {
            } while (c1VarB.o0());
        } catch (Throwable th) {
            try {
                jVar.i(th, null);
            } finally {
                c1VarB.e0(true);
            }
        }
        return false;
    }
    public static final f0 a() {
        return f19580a;
    }

}
