package ec;

import ca.l1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import lb.e;
import m9.t;
import y8.v;
import yb.a2;
import yb.c1;
import yb.c2;
import yb.e2;
import yb.f2;
import yb.i2;
import yb.k2;
import yb.l0;
import yb.l2;
import yb.m2;
import yb.r0;
import yb.u0;
import yb.u1;
import yb.v1;
import z8.u;
import z9.i;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9796a;

        static {
            int[] iArr = new int[m2.values().length];
            try {
                iArr[m2.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m2.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[m2.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f9796a = iArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends v1 {
        b() {
        }

        @Override // yb.v1
        public a2 k(u1 u1Var) {
            t.e(u1Var, "key");
            lb.b bVar = u1Var instanceof lb.b ? (lb.b) u1Var : null;
            if (bVar == null) {
                return null;
            }
            return bVar.f().c() ? new c2(m2.OUT_VARIANCE, bVar.f().getType()) : bVar.f();
        }
    }

    public static final ec.a b(r0 r0Var) {
        Object objG;
        t.e(r0Var, "type");
        if (l0.b(r0Var)) {
            ec.a aVarB = b(l0.c(r0Var));
            ec.a aVarB2 = b(l0.d(r0Var));
            return new ec.a(k2.b(u0.e(l0.c((r0) aVarB.c()), l0.d((r0) aVarB2.c())), r0Var), k2.b(u0.e(l0.c((r0) aVarB.d()), l0.d((r0) aVarB2.d())), r0Var));
        }
        u1 u1VarT0 = r0Var.T0();
        if (e.f(r0Var)) {
            t.c(u1VarT0, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor");
            a2 a2VarF = ((lb.b) u1VarT0).f();
            r0 type = a2VarF.getType();
            t.d(type, "getType(...)");
            r0 r0VarC = c(type, r0Var);
            int i10 = a.f9796a[a2VarF.a().ordinal()];
            if (i10 == 2) {
                return new ec.a(r0VarC, dc.d.n(r0Var).J());
            }
            if (i10 == 3) {
                c1 c1VarI = dc.d.n(r0Var).I();
                t.d(c1VarI, "getNothingType(...)");
                return new ec.a(c(c1VarI, r0Var), r0VarC);
            }
            throw new AssertionError("Only nontrivial projections should have been captured, not: " + a2VarF);
        }
        if (r0Var.R0().isEmpty() || r0Var.R0().size() != u1VarT0.a().size()) {
            return new ec.a(r0Var, r0Var);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List listR0 = r0Var.R0();
        List listA = u1VarT0.a();
        t.d(listA, "getParameters(...)");
        for (v vVar : (java.lang.Iterable<v>) u.R0(listR0, listA)) {
            a2 a2Var = (a2) vVar.a();
            l1 l1Var = (l1) vVar.b();
            t.b(l1Var);
            d dVarI = i(a2Var, l1Var);
            if (a2Var.c()) {
                arrayList.add(dVarI);
                arrayList2.add(dVarI);
            } else {
                ec.a aVarF = f(dVarI);
                d dVar = (d) aVarF.a();
                d dVar2 = (d) aVarF.b();
                arrayList.add(dVar);
                arrayList2.add(dVar2);
            }
        }
        boolean z10 = false;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (!((d) it.next()).d()) {
                    z10 = true;
                    break;
                }
            }
        }
        if (z10) {
            objG = dc.d.n(r0Var).I();
            t.d(objG, "getNothingType(...)");
        } else {
            objG = g(r0Var, arrayList);
        }
        return new ec.a(objG, g(r0Var, arrayList2));
    }

    private static final r0 c(r0 r0Var, r0 r0Var2) {
        r0 r0VarQ = i2.q(r0Var, r0Var2.U0());
        t.d(r0VarQ, "makeNullableIfNeeded(...)");
        return r0VarQ;
    }

    public static final a2 d(a2 a2Var, boolean z10) {
        if (a2Var == null) {
            return null;
        }
        if (!a2Var.c()) {
            r0 type = a2Var.getType();
            t.d(type, "getType(...)");
            if (i2.c(type, ec.b.f9795p)) {
                m2 m2VarA = a2Var.a();
                t.d(m2VarA, "getProjectionKind(...)");
                if (m2VarA == m2.OUT_VARIANCE) {
                    return new c2(m2VarA, (r0) b(type).d());
                }
                return z10 ? new c2(m2VarA, (r0) b(type).c()) : h(a2Var);
            }
        }
        return a2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean e(l2 l2Var) {
        t.b(l2Var);
        return Boolean.valueOf(e.f(l2Var));
    }

    private static final ec.a f(d dVar) {
        ec.a aVarB = b(dVar.a());
        r0 r0Var = (r0) aVarB.a();
        r0 r0Var2 = (r0) aVarB.b();
        ec.a aVarB2 = b(dVar.b());
        return new ec.a(new d(dVar.c(), r0Var2, (r0) aVarB2.a()), new d(dVar.c(), r0Var, (r0) aVarB2.b()));
    }

    private static final r0 g(r0 r0Var, List list) {
        r0Var.R0().size();
        list.size();
        ArrayList arrayList = new ArrayList(u.w(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(j((d) it.next()));
        }
        return e2.e(r0Var, arrayList, null, null, 6, null);
    }

    private static final a2 h(a2 a2Var) {
        f2 f2VarH = f2.h(new b());
        t.d(f2VarH, "create(...)");
        return f2VarH.u(a2Var);
    }

    private static final d i(a2 a2Var, l1 l1Var) {
        int i10 = a.f9796a[f2.c(l1Var.t(), a2Var).ordinal()];
        if (i10 == 1) {
            r0 type = a2Var.getType();
            t.d(type, "getType(...)");
            r0 type2 = a2Var.getType();
            t.d(type2, "getType(...)");
            return new d(l1Var, type, type2);
        }
        if (i10 == 2) {
            r0 type3 = a2Var.getType();
            t.d(type3, "getType(...)");
            c1 c1VarJ = ob.e.m(l1Var).J();
            t.d(c1VarJ, "getNullableAnyType(...)");
            return new d(l1Var, type3, c1VarJ);
        }
        if (i10 != 3) {
            throw new y8.t();
        }
        c1 c1VarI = ob.e.m(l1Var).I();
        t.d(c1VarI, "getNothingType(...)");
        r0 type4 = a2Var.getType();
        t.d(type4, "getType(...)");
        return new d(l1Var, c1VarI, type4);
    }

    private static final a2 j(d dVar) {
        dVar.d();
        if (!t.a(dVar.a(), dVar.b())) {
            m2 m2VarT = dVar.c().t();
            m2 m2Var = m2.IN_VARIANCE;
            if (m2VarT != m2Var) {
                if (!i.o0(dVar.a()) || dVar.c().t() == m2Var) {
                    return i.q0(dVar.b()) ? new c2(k(dVar, m2Var), dVar.a()) : new c2(k(dVar, m2.OUT_VARIANCE), dVar.b());
                }
                return new c2(k(dVar, m2.OUT_VARIANCE), dVar.b());
            }
        }
        return new c2(dVar.a());
    }

    private static final m2 k(d dVar, m2 m2Var) {
        return m2Var == dVar.c().t() ? m2.INVARIANT : m2Var;
    }
}
