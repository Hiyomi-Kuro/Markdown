package yb;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c0 {
    private static /* synthetic */ void a(int i10) {
        String str = i10 != 4 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 4 ? 3 : 2];
        switch (i10) {
            case 1:
            case 6:
                objArr[0] = "originalSubstitution";
                break;
            case 2:
            case 7:
                objArr[0] = "newContainingDeclaration";
                break;
            case 3:
            case 8:
                objArr[0] = "result";
                break;
            case 4:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            case 5:
            default:
                objArr[0] = "typeParameters";
                break;
        }
        if (i10 != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
        } else {
            objArr[1] = "substituteTypeParameters";
        }
        if (i10 != 4) {
            objArr[2] = "substituteTypeParameters";
        }
        String str2 = String.format(str, objArr);
        if (i10 == 4) {
            throw new IllegalStateException(str2);
        }
    }

    public static f2 b(List list, d2 d2Var, ca.m mVar, List list2) {
        if (list == null) {
            a(0);
        }
        if (d2Var == null) {
            a(1);
        }
        if (mVar == null) {
            a(2);
        }
        if (list2 == null) {
            a(3);
        }
        f2 f2VarC = c(list, d2Var, mVar, list2, null);
        if (f2VarC != null) {
            return f2VarC;
        }
        throw new AssertionError("Substitution failed");
    }

    public static f2 c(List list, d2 d2Var, ca.m mVar, List list2, boolean[] zArr) {
        if (list == null) {
            a(5);
        }
        if (d2Var == null) {
            a(6);
        }
        if (mVar == null) {
            a(7);
        }
        if (list2 == null) {
            a(8);
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Iterator it = list.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            ca.l1 l1Var = (ca.l1) it.next();
            fa.t0 t0VarW0 = fa.t0.W0(mVar, l1Var.getAnnotations(), l1Var.K(), l1Var.t(), l1Var.getName(), i10, ca.g1.f7161a, l1Var.k0());
            map.put(l1Var.o(), new c2(t0VarW0.w()));
            map2.put(l1Var, t0VarW0);
            list2.add(t0VarW0);
            i10++;
        }
        v1 v1VarJ = v1.j(map);
        f2 f2VarI = f2.i(d2Var, v1VarJ);
        f2 f2VarI2 = f2.i(d2Var.h(), v1VarJ);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ca.l1 l1Var2 = (ca.l1) it2.next();
            fa.t0 t0Var = (fa.t0) map2.get(l1Var2);
            for (r0 r0Var : (java.lang.Iterable<r0>) l1Var2.getUpperBounds()) {
                ca.h hVarD = r0Var.T0().d();
                r0 r0VarQ = (((hVarD instanceof ca.l1) && dc.d.p((ca.l1) hVarD)) ? f2VarI : f2VarI2).q(r0Var, m2.OUT_VARIANCE);
                if (r0VarQ == null) {
                    return null;
                }
                if (r0VarQ != r0Var && zArr != null) {
                    zArr[0] = true;
                }
                t0Var.S0(r0VarQ);
            }
            t0Var.b1();
        }
        return f2VarI;
    }
}
