package dc;

import c.j0;
import ca.e;
import ca.f;
import ca.i;
import ca.k1;
import ca.l1;
import da.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import l9.l;
import m9.t;
import yb.a2;
import yb.c1;
import yb.c2;
import yb.e2;
import yb.i0;
import yb.i2;
import yb.j1;
import yb.k2;
import yb.l2;
import yb.m2;
import yb.r0;
import yb.r1;
import yb.u0;
import yb.u1;
import yb.y;
import z8.l0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d {
    public static final r0 A(r0 r0Var) {
        t.e(r0Var, "<this>");
        r0 r0VarN = i2.n(r0Var);
        t.d(r0VarN, "makeNotNullable(...)");
        return r0VarN;
    }

    public static final r0 B(r0 r0Var) {
        t.e(r0Var, "<this>");
        r0 r0VarO = i2.o(r0Var);
        t.d(r0VarO, "makeNullable(...)");
        return r0VarO;
    }

    public static final r0 C(r0 r0Var, h hVar) {
        t.e(r0Var, "<this>");
        t.e(hVar, "newAnnotations");
        return (r0Var.getAnnotations().isEmpty() && hVar.isEmpty()) ? r0Var : r0Var.W0().Z0(r1.a(r0Var.S0(), hVar));
    }

    public static final r0 D(r0 r0Var) {
        c1 c1Var;
        l2 l2VarF;
        t.e(r0Var, "<this>");
        l2 l2VarW0 = r0Var.W0();
        if (l2VarW0 instanceof i0) {
            i0 i0Var = (i0) l2VarW0;
            c1 c1VarB1 = i0Var.b1();
            if (!c1VarB1.T0().a().isEmpty() && c1VarB1.T0().d() != null) {
                List listA = c1VarB1.T0().a();
                t.d(listA, "getParameters(...)");
                ArrayList arrayList = new ArrayList(u.w(listA, 10));
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    arrayList.add(new j1((l1) it.next()));
                }
                c1VarB1 = e2.f(c1VarB1, arrayList, null, 2, null);
            }
            c1 c1VarC1 = i0Var.c1();
            if (!c1VarC1.T0().a().isEmpty() && c1VarC1.T0().d() != null) {
                List listA2 = c1VarC1.T0().a();
                t.d(listA2, "getParameters(...)");
                ArrayList arrayList2 = new ArrayList(u.w(listA2, 10));
                Iterator it2 = listA2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new j1((l1) it2.next()));
                }
                c1VarC1 = e2.f(c1VarC1, arrayList2, null, 2, null);
            }
            l2VarF = u0.e(c1VarB1, c1VarC1);
        } else {
            if (!(l2VarW0 instanceof c1)) {
                throw new y8.t();
            }
            c1Var = (c1) l2VarW0;
            l2VarF = c1Var;
            if (!c1Var.T0().a().isEmpty() && c1Var.T0().d() != null) {
                l2VarF = c1Var;
                l2VarF = c1Var;
                List listA3 = c1Var.T0().a();
                t.d(listA3, "getParameters(...)");
                ArrayList arrayList3 = new ArrayList(u.w(listA3, 10));
                Iterator it3 = listA3.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(new j1((l1) it3.next()));
                }
                l2VarF = e2.f(c1Var, arrayList3, null, 2, null);
            }
        }
        return k2.b(l2VarF, l2VarW0);
    }

    public static final boolean E(r0 r0Var) {
        t.e(r0Var, "<this>");
        return e(r0Var, c.f9467p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean F(l2 l2Var) {
        t.e(l2Var, "it");
        ca.h hVarD = l2Var.T0().d();
        if (hVarD != null) {
            return (hVarD instanceof k1) || (hVarD instanceof l1);
        }
        return false;
    }

    public static final a2 d(r0 r0Var) {
        t.e(r0Var, "<this>");
        return new c2(r0Var);
    }

    public static final boolean e(r0 r0Var, l lVar) {
        t.e(r0Var, "<this>");
        t.e(lVar, "predicate");
        return i2.c(r0Var, lVar);
    }

    private static final boolean f(r0 r0Var, u1 u1Var, Set set) {
        boolean zF;
        if (t.a(r0Var.T0(), u1Var)) {
            return true;
        }
        ca.h hVarD = r0Var.T0().d();
        i iVar = hVarD instanceof i ? (i) hVarD : null;
        List listZ = iVar != null ? iVar.z() : null;
        Iterable<l0> iterableP0 = u.P0(r0Var.R0());
        if ((iterableP0 instanceof Collection) && ((Collection) iterableP0).isEmpty()) {
            return false;
        }
        for (l0 l0Var : iterableP0) {
            int iA = l0Var.a();
            a2 a2Var = (a2) l0Var.b();
            l1 l1Var = listZ != null ? (l1) u.e0(listZ, iA) : null;
            if ((l1Var == null || set == null || !set.contains(l1Var)) && !a2Var.c()) {
                r0 type = a2Var.getType();
                t.d(type, "getType(...)");
                zF = f(type, u1Var, set);
            } else {
                zF = false;
            }
            if (zF) {
                return true;
            }
        }
        return false;
    }

    public static final boolean g(r0 r0Var) {
        t.e(r0Var, "<this>");
        return e(r0Var, b.f9466p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(l2 l2Var) {
        t.e(l2Var, "it");
        ca.h hVarD = l2Var.T0().d();
        if (hVarD != null) {
            return x(hVarD);
        }
        return false;
    }

    public static final boolean i(r0 r0Var) {
        t.e(r0Var, "<this>");
        return i2.c(r0Var, a.f9465p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean j(l2 l2Var) {
        return Boolean.valueOf(i2.m(l2Var));
    }

    public static final a2 k(r0 r0Var, m2 m2Var, l1 l1Var) {
        t.e(r0Var, "type");
        t.e(m2Var, "projectionKind");
        if ((l1Var != null ? l1Var.t() : null) == m2Var) {
            m2Var = m2.INVARIANT;
        }
        return new c2(m2Var, r0Var);
    }

    public static final Set l(r0 r0Var, Set set) {
        t.e(r0Var, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m(r0Var, r0Var, linkedHashSet, set);
        return linkedHashSet;
    }

    private static final void m(r0 r0Var, r0 r0Var2, Set set, Set set2) {
        ca.h hVarD = r0Var.T0().d();
        if (hVarD instanceof l1) {
            if (!t.a(r0Var.T0(), r0Var2.T0())) {
                set.add(hVarD);
                return;
            }
            for (r0 r0Var3 : (java.lang.Iterable<r0>) ((l1) hVarD).getUpperBounds()) {
                t.b(r0Var3);
                m(r0Var3, r0Var2, set, set2);
            }
            return;
        }
        ca.h hVarD2 = r0Var.T0().d();
        i iVar = hVarD2 instanceof i ? (i) hVarD2 : null;
        List listZ = iVar != null ? iVar.z() : null;
        int i10 = 0;
        for (a2 a2Var : (java.lang.Iterable<a2>) r0Var.R0()) {
            int i11 = i10 + 1;
            l1 l1Var = listZ != null ? (l1) u.e0(listZ, i10) : null;
            if ((l1Var == null || set2 == null || !set2.contains(l1Var)) && !a2Var.c() && !u.V(set, a2Var.getType().T0().d()) && !t.a(a2Var.getType().T0(), r0Var2.T0())) {
                r0 type = a2Var.getType();
                t.d(type, "getType(...)");
                m(type, r0Var2, set, set2);
            }
            i10 = i11;
        }
    }

    public static final z9.i n(r0 r0Var) {
        t.e(r0Var, "<this>");
        z9.i iVarI = r0Var.T0().i();
        t.d(iVarI, "getBuiltIns(...)");
        return iVarI;
    }

    public static final r0 o(l1 l1Var) {
        Object obj;
        t.e(l1Var, "<this>");
        List upperBounds = l1Var.getUpperBounds();
        t.d(upperBounds, "getUpperBounds(...)");
        upperBounds.isEmpty();
        List upperBounds2 = l1Var.getUpperBounds();
        t.d(upperBounds2, "getUpperBounds(...)");
        Iterator it = upperBounds2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            ca.h hVarD = ((r0) next).T0().d();
            e eVar = hVarD instanceof e ? (e) hVarD : null;
            if (eVar != null && eVar.k() != f.INTERFACE && eVar.k() != f.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        r0 r0Var = (r0) obj;
        if (r0Var != null) {
            return r0Var;
        }
        List upperBounds3 = l1Var.getUpperBounds();
        t.d(upperBounds3, "getUpperBounds(...)");
        Object objB0 = u.b0(upperBounds3);
        t.d(objB0, "first(...)");
        return (r0) objB0;
    }

    public static final boolean p(l1 l1Var) {
        t.e(l1Var, "typeParameter");
        return r(l1Var, null, null, 6, null);
    }

    public static final boolean q(l1 l1Var, u1 u1Var, Set set) {
        t.e(l1Var, "typeParameter");
        List<r0> upperBounds = l1Var.getUpperBounds();
        t.d(upperBounds, "getUpperBounds(...)");
        if (j0.a(upperBounds) && upperBounds.isEmpty()) {
            return false;
        }
        for (r0 r0Var : upperBounds) {
            t.b(r0Var);
            if (f(r0Var, l1Var.w().T0(), set) && (u1Var == null || t.a(r0Var.T0(), u1Var))) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ boolean r(l1 l1Var, u1 u1Var, Set set, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            u1Var = null;
        }
        if ((i10 & 4) != 0) {
            set = null;
        }
        return q(l1Var, u1Var, set);
    }

    public static final boolean s(r0 r0Var) {
        t.e(r0Var, "<this>");
        return z9.i.g0(r0Var);
    }

    public static final boolean t(r0 r0Var) {
        t.e(r0Var, "<this>");
        return z9.i.o0(r0Var);
    }

    public static final boolean u(r0 r0Var) {
        t.e(r0Var, "<this>");
        if (!(r0Var instanceof y)) {
            return false;
        }
        ((y) r0Var).f1();
        return false;
    }

    public static final boolean v(r0 r0Var) {
        t.e(r0Var, "<this>");
        if (!(r0Var instanceof y)) {
            return false;
        }
        ((y) r0Var).f1();
        return false;
    }

    public static final boolean w(r0 r0Var, r0 r0Var2) {
        t.e(r0Var, "<this>");
        t.e(r0Var2, "superType");
        return zb.e.f24639a.c(r0Var, r0Var2);
    }

    public static final boolean x(ca.h hVar) {
        t.e(hVar, "<this>");
        return (hVar instanceof l1) && (((l1) hVar).b() instanceof k1);
    }

    public static final boolean y(r0 r0Var) {
        t.e(r0Var, "<this>");
        return i2.m(r0Var);
    }

    public static final boolean z(r0 r0Var) {
        t.e(r0Var, "type");
        return (r0Var instanceof ac.i) && ((ac.i) r0Var).d1().g();
    }
}
