package w9;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class k extends fa.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g1 f22251a;

    public k(g1 g1Var) {
        m9.t.e(g1Var, "container");
        this.f22251a = g1Var;
    }


    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public c0 e(ca.z zVar, y8.n0 n0Var) {
        m9.t.e(zVar, "descriptor");
        m9.t.e(n0Var, "data");
        return new l1(this.f22251a, zVar);
    }


    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public c0 a(ca.y0 y0Var, y8.n0 n0Var) {
        int i10;
        m9.t.e(y0Var, "descriptor");
        m9.t.e(n0Var, "data");
        List listV0 = y0Var.v0();
        m9.t.d(listV0, "getContextReceiverParameters(...)");
        if (listV0.isEmpty()) {
            i10 = (y0Var.i0() != null ? 1 : 0) + (y0Var.n0() != null ? 1 : 0);
        } else {
            i10 = -1;
        }
        if (y0Var.l0()) {
            if (i10 == -1) {
                return new t1(this.f22251a, y0Var);
            }
            if (i10 == 0) {
                return new n1(this.f22251a, y0Var);
            }
            if (i10 == 1) {
                return new p1(this.f22251a, y0Var);
            }
            if (i10 == 2) {
                return new r1(this.f22251a, y0Var);
            }
        } else {
            if (i10 == -1) {
                return new x2(this.f22251a, y0Var);
            }
            if (i10 == 0) {
                return new h2(this.f22251a, y0Var);
            }
            if (i10 == 1) {
                return new k2(this.f22251a, y0Var);
            }
            if (i10 == 2) {
                return new n2(this.f22251a, y0Var);
            }
        }
        throw new i3("Unsupported property: " + y0Var);
    }


    /* Source projection for DEX bridge e(Lca/z;Ljava/lang/Object;)Ljava/lang/Object;. */
    public Object e(ca.z zVar, Object data) {
        return e(zVar, (y8.n0) data);
    }


    /* Source projection for DEX bridge a(Lca/y0;Ljava/lang/Object;)Ljava/lang/Object;. */
    public Object a(ca.y0 y0Var, Object data) {
        return a(y0Var, (y8.n0) data);
    }
}
