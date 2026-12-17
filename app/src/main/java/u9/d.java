package u9;

import ca.h;
import ca.l1;
import java.util.ArrayList;
import java.util.List;
import m9.t;
import t9.o;
import t9.q;
import t9.r;
import w9.b1;
import w9.d3;
import w9.i3;
import yb.a2;
import yb.c1;
import yb.c2;
import yb.j1;
import yb.m2;
import yb.q1;
import yb.r0;
import yb.u0;
import yb.u1;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f20294a;

        static {
            int[] iArr = new int[r.values().length];
            try {
                iArr[r.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[r.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f20294a = iArr;
        }
    }

    private static final c1 a(q1 q1Var, u1 u1Var, List list, boolean z10) {
        a2 j1Var;
        List listA = u1Var.a();
        t.d(listA, "getParameters(...)");
        ArrayList arrayList = new ArrayList(u.w(list, 10));
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                u.v();
            }
            q qVar = (q) obj;
            d3 d3Var = (d3) qVar.c();
            r0 r0VarU = d3Var != null ? d3Var.u() : null;
            r rVarD = qVar.d();
            int i12 = rVarD == null ? -1 : a.f20294a[rVarD.ordinal()];
            if (i12 == -1) {
                Object obj2 = listA.get(i10);
                t.d(obj2, "get(...)");
                j1Var = new j1((l1) obj2);
            } else if (i12 == 1) {
                m2 m2Var = m2.INVARIANT;
                t.b(r0VarU);
                j1Var = new c2(m2Var, r0VarU);
            } else if (i12 == 2) {
                m2 m2Var2 = m2.IN_VARIANCE;
                t.b(r0VarU);
                j1Var = new c2(m2Var2, r0VarU);
            } else {
                if (i12 != 3) {
                    throw new y8.t();
                }
                m2 m2Var3 = m2.OUT_VARIANCE;
                t.b(r0VarU);
                j1Var = new c2(m2Var3, r0VarU);
            }
            arrayList.add(j1Var);
            i10 = i11;
        }
        return u0.k(q1Var, u1Var, arrayList, z10, null, 16, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final o b(t9.d dVar, List list, boolean z10, List list2) {
        h hVarA;
        t.e(dVar, "<this>");
        t.e(list, "arguments");
        t.e(list2, "annotations");
        l9.a aVar = null;
        b1 b1Var = dVar instanceof b1 ? (b1) dVar : null;
        if (b1Var == null || (hVarA = b1Var.a()) == null) {
            throw new i3("Cannot create type for an unsupported classifier: " + dVar + " (" + dVar.getClass() + ')');
        }
        u1 u1VarO = hVarA.o();
        t.d(u1VarO, "getTypeConstructor(...)");
        List listA = u1VarO.a();
        t.d(listA, "getParameters(...)");
        if (listA.size() == list.size()) {
            return new d3(a(list2.isEmpty() ? q1.f23977q.k() : q1.f23977q.k(), u1VarO, list, z10), aVar, 2, null);
        }
        throw new IllegalArgumentException("Class declares " + listA.size() + " type parameters, but " + list.size() + " were provided.");
    }
}
