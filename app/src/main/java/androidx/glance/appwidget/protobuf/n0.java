package androidx.glance.appwidget.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class n0 implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j0 f4825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e1 f4826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f4827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f4828d;

    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException __nativeRethrow$R967(Throwable failure) throws E {
        throw (E) failure;
    }

    private n0(e1 e1Var, n nVar, j0 j0Var) {
        this.f4826b = e1Var;
        this.f4827c = nVar.e(j0Var);
        this.f4828d = nVar;
        this.f4825a = j0Var;
    }

    private int j(e1 e1Var, Object obj) {
        return e1Var.i(e1Var.g(obj));
    }

    private void k(e1 e1Var, n nVar, Object obj, x0 x0Var, m mVar) {
        Object objF = e1Var.f(obj);
        q qVarD = nVar.d(obj);
        while (true) {
            int tag;
            try {
                tag = x0Var.w();
            } catch (Throwable failure) {
                e1Var.o(obj, objF);
                throw n0.<RuntimeException>__nativeRethrow$R967(failure);
            }
            if (tag == Integer.MAX_VALUE) {
                break;
            }
            boolean keepGoing;
            try {
                keepGoing = m(x0Var, mVar, nVar, qVarD, e1Var, objF);
            } catch (Throwable failure) {
                e1Var.o(obj, objF);
                throw n0.<RuntimeException>__nativeRethrow$R967(failure);
            }
            if (!keepGoing) {
                e1Var.o(obj, objF);
                return;
            }
        }
        e1Var.o(obj, objF);
    }

    static n0 l(e1 e1Var, n nVar, j0 j0Var) {
        return new n0(e1Var, nVar, j0Var);
    }

    private boolean m(x0 x0Var, m mVar, n nVar, q qVar, e1 e1Var, Object obj) {
            try {
        int iQ = x0Var.q();
        int iK = 0;
        if (iQ != j1.f4770a) {
            if (j1.b(iQ) != 2) {
                return x0Var.C();
            }
            Object objB = nVar.b(mVar, this.f4825a, j1.a(iQ));
            if (objB == null) {
                return e1Var.m(obj, x0Var, 0);
            }
            nVar.h(x0Var, objB, mVar, qVar);
            return true;
        }
        Object objB2 = null;
        f fVarZ = null;
        while (x0Var.w() != Integer.MAX_VALUE) {
            int iQ2 = x0Var.q();
            if (iQ2 == j1.f4772c) {
                iK = x0Var.k();
                objB2 = nVar.b(mVar, this.f4825a, iK);
            } else if (iQ2 == j1.f4773d) {
                if (objB2 != null) {
                    nVar.h(x0Var, objB2, mVar, qVar);
                } else {
                    fVarZ = x0Var.z();
                }
            } else if (!x0Var.C()) {
                break;
            }
        }
        if (x0Var.q() != j1.f4771b) {
            throw v.b();
        }
        if (fVarZ != null) {
            if (objB2 != null) {
                nVar.i(fVarZ, objB2, mVar, qVar);
            } else {
                e1Var.d(obj, iK, fVarZ);
            }
        }
        return true;
    
            } catch (IOException failure) {
                throw n0.<RuntimeException>__nativeRethrow$R967(failure);
            }
        }

    private void n(e1 e1Var, Object obj, k1 k1Var) {
        e1Var.s(e1Var.g(obj), k1Var);
    }

    @Override // androidx.glance.appwidget.protobuf.y0
    public void a(Object obj, Object obj2) {
        a1.F(this.f4826b, obj, obj2);
        if (this.f4827c) {
            a1.D(this.f4828d, obj, obj2);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.y0
    public void b(Object obj) {
        this.f4826b.j(obj);
        this.f4828d.f(obj);
    }

    @Override // androidx.glance.appwidget.protobuf.y0
    public final boolean c(Object obj) {
        return this.f4828d.c(obj).e();
    }

    @Override // androidx.glance.appwidget.protobuf.y0
    public boolean d(Object obj, Object obj2) {
        if (!this.f4826b.g(obj).equals(this.f4826b.g(obj2))) {
            return false;
        }
        if (this.f4827c) {
            return this.f4828d.c(obj).equals(this.f4828d.c(obj2));
        }
        return true;
    }

    @Override // androidx.glance.appwidget.protobuf.y0
    public int e(Object obj) {
        int iJ = j(this.f4826b, obj);
        return this.f4827c ? iJ + this.f4828d.c(obj).b() : iJ;
    }

    @Override // androidx.glance.appwidget.protobuf.y0
    public Object f() {
        j0 j0Var = this.f4825a;
        return j0Var instanceof t ? ((t) j0Var).I() : j0Var.c().e();
    }

    @Override // androidx.glance.appwidget.protobuf.y0
    public int g(Object obj) {
        int iHashCode = this.f4826b.g(obj).hashCode();
        return this.f4827c ? (iHashCode * 53) + this.f4828d.c(obj).hashCode() : iHashCode;
    }

    @Override // androidx.glance.appwidget.protobuf.y0
    public void h(Object obj, k1 k1Var) {
        Iterator itF = this.f4828d.c(obj).f();
        if (itF.hasNext()) {
            androidx.appcompat.app.g0.a(((Map.Entry) itF.next()).getKey());
            throw null;
        }
        n(this.f4826b, obj, k1Var);
    }

    @Override // androidx.glance.appwidget.protobuf.y0
    public void i(Object obj, x0 x0Var, m mVar) {
        k(this.f4826b, this.f4828d, obj, x0Var, mVar);
    }
}
