package yb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f0 {
    public static /* synthetic */ a2 b(f0 f0Var, ca.l1 l1Var, g0 g0Var, z1 z1Var, r0 r0Var, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: computeProjection");
        }
        if ((i10 & 8) != 0) {
            r0Var = z1Var.e(l1Var, g0Var);
        }
        return f0Var.a(l1Var, g0Var, z1Var, r0Var);
    }

    public a2 a(ca.l1 l1Var, g0 g0Var, z1 z1Var, r0 r0Var) {
        m9.t.e(l1Var, "parameter");
        m9.t.e(g0Var, "typeAttr");
        m9.t.e(z1Var, "typeParameterUpperBoundEraser");
        m9.t.e(r0Var, "erasedUpperBound");
        return new c2(m2.OUT_VARIANCE, r0Var);
    }
}
