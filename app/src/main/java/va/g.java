package va;

import ca.l1;
import java.util.List;
import m9.t;
import yb.a2;
import yb.c2;
import yb.f0;
import yb.g0;
import yb.i2;
import yb.m2;
import yb.r0;
import yb.z1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends f0 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20884a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.FLEXIBLE_LOWER_BOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.FLEXIBLE_UPPER_BOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.INFLEXIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f20884a = iArr;
        }
    }

    @Override // yb.f0
    public a2 a(l1 l1Var, g0 g0Var, z1 z1Var, r0 r0Var) {
        t.e(l1Var, "parameter");
        t.e(g0Var, "typeAttr");
        t.e(z1Var, "typeParameterUpperBoundEraser");
        t.e(r0Var, "erasedUpperBound");
        if (!(g0Var instanceof va.a)) {
            return super.a(l1Var, g0Var, z1Var, r0Var);
        }
        va.a aVarL = (va.a) g0Var;
        if (!aVarL.i()) {
            aVarL = aVarL.l(c.INFLEXIBLE);
        }
        int i10 = a.f20884a[aVarL.g().ordinal()];
        if (i10 == 1) {
            return new c2(m2.INVARIANT, r0Var);
        }
        if (i10 != 2 && i10 != 3) {
            throw new y8.t();
        }
        if (!l1Var.t().f()) {
            return new c2(m2.INVARIANT, ob.e.m(l1Var).I());
        }
        List listA = r0Var.T0().a();
        t.d(listA, "getParameters(...)");
        if (!listA.isEmpty()) {
            return new c2(m2.OUT_VARIANCE, r0Var);
        }
        a2 a2VarT = i2.t(l1Var, aVarL);
        t.b(a2VarT);
        return a2VarT;
    }
}
