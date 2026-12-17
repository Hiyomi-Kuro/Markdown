package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class o0 implements z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k0 f4103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g1 f4104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f4105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f4106d;

    private o0(g1 g1Var, n nVar, k0 k0Var) {
        this.f4104b = g1Var;
        this.f4105c = nVar.e(k0Var);
        this.f4106d = nVar;
        this.f4103a = k0Var;
    }

    private int j(g1 g1Var, Object obj) {
        return g1Var.i(g1Var.g(obj));
    }

    private void k(g1 g1Var, n nVar, Object obj, y0 y0Var, m mVar) throws java.io.IOException {
        Object objF = g1Var.f(obj);
        q qVarD = nVar.d(obj);
        try {
            while (y0Var.w() != Integer.MAX_VALUE) {
                if (!m(y0Var, mVar, nVar, qVarD, g1Var, objF)) {
                    return;
                }
            }
        } finally {
            g1Var.o(obj, objF);
        }
    }

    static o0 l(g1 g1Var, n nVar, k0 k0Var) {
        return new o0(g1Var, nVar, k0Var);
    }

    private boolean m(y0 y0Var, m mVar, n nVar, q qVar, g1 g1Var, Object obj) throws java.io.IOException {
        int iQ = y0Var.q();
        int iK = 0;
        if (iQ != l1.f4049a) {
            if (l1.b(iQ) != 2) {
                return y0Var.C();
            }
            Object objB = nVar.b(mVar, this.f4103a, l1.a(iQ));
            if (objB == null) {
                return g1Var.m(obj, y0Var, 0);
            }
            nVar.h(y0Var, objB, mVar, qVar);
            return true;
        }
        Object objB2 = null;
        f fVarZ = null;
        while (y0Var.w() != Integer.MAX_VALUE) {
            int iQ2 = y0Var.q();
            if (iQ2 == l1.f4051c) {
                iK = y0Var.k();
                objB2 = nVar.b(mVar, this.f4103a, iK);
            } else if (iQ2 == l1.f4052d) {
                if (objB2 != null) {
                    nVar.h(y0Var, objB2, mVar, qVar);
                } else {
                    fVarZ = y0Var.z();
                }
            } else if (!y0Var.C()) {
                break;
            }
        }
        if (y0Var.q() != l1.f4050b) {
            throw v.b();
        }
        if (fVarZ != null) {
            if (objB2 != null) {
                nVar.i(fVarZ, objB2, mVar, qVar);
            } else {
                g1Var.d(obj, iK, fVarZ);
            }
        }
        return true;
    }

    private void n(g1 g1Var, Object obj, m1 m1Var) throws java.io.IOException {
        g1Var.s(g1Var.g(obj), m1Var);
    }

    @Override // androidx.datastore.preferences.protobuf.z0
    public void a(Object obj, Object obj2) {
        b1.F(this.f4104b, obj, obj2);
        if (this.f4105c) {
            b1.D(this.f4106d, obj, obj2);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.z0
    public void b(Object obj) {
        this.f4104b.j(obj);
        this.f4106d.f(obj);
    }

    @Override // androidx.datastore.preferences.protobuf.z0
    public final boolean c(Object obj) {
        return this.f4106d.c(obj).k();
    }

    @Override // androidx.datastore.preferences.protobuf.z0
    public boolean d(Object obj, Object obj2) {
        if (!this.f4104b.g(obj).equals(this.f4104b.g(obj2))) {
            return false;
        }
        if (this.f4105c) {
            return this.f4106d.c(obj).equals(this.f4106d.c(obj2));
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.z0
    public int e(Object obj) {
        int iJ = j(this.f4104b, obj);
        return this.f4105c ? iJ + this.f4106d.c(obj).f() : iJ;
    }

    @Override // androidx.datastore.preferences.protobuf.z0
    public Object f() {
        k0 k0Var = this.f4103a;
        return k0Var instanceof t ? ((t) k0Var).I() : k0Var.c().e();
    }

    @Override // androidx.datastore.preferences.protobuf.z0
    public int g(Object obj) {
        int iHashCode = this.f4104b.g(obj).hashCode();
        return this.f4105c ? (iHashCode * 53) + this.f4106d.c(obj).hashCode() : iHashCode;
    }

    @Override // androidx.datastore.preferences.protobuf.z0
    public void h(Object obj, y0 y0Var, m mVar) throws java.io.IOException {
        try {
        k(this.f4104b, this.f4106d, obj, y0Var, mVar);

        } catch (Throwable failure) {
            throw y8.y.nativeRethrow(failure);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.z0
    public void i(Object obj, m1 m1Var) throws java.io.IOException {
        Iterator itN = this.f4106d.c(obj).n();
        if (itN.hasNext()) {
            androidx.appcompat.app.g0.a(((Map.Entry) itN.next()).getKey());
            throw null;
        }
        n(this.f4104b, obj, m1Var);
    }
}
