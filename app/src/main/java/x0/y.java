package x0;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f22973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f22974b = new m2("provider");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f22975c = new m2("provider");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f22976d = new m2("compositionLocalMap");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f22977e = new m2("providerValues");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f22978f = new m2("providers");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object f22979g = new m2("reference");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Comparator f22980h = new Comparator() { // from class: x0.v
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return y.d((k1) obj, (k1) obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final k1 A(List list, int i10, int i11) {
        int iY = y(list, i10);
        if (iY >= list.size()) {
            return null;
        }
        k1 k1Var = (k1) list.get(iY);
        if (k1Var.b() < i11) {
            return k1Var;
        }
        return null;
    }

    public static final boolean B() {
        return f22973a;
    }

    public static final Object C() {
        return f22976d;
    }

    public static final Object D() {
        return f22974b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object E(n1 n1Var) {
        return n1Var.d() != null ? new m1(Integer.valueOf(n1Var.a()), n1Var.d()) : Integer.valueOf(n1Var.a());
    }

    public static final Object F() {
        return f22975c;
    }

    public static final Object G() {
        return f22978f;
    }

    public static final Object H() {
        return f22979g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I(List list, int i10, k3 k3Var, Object obj) {
        int iZ = z(list, i10);
        if (iZ < 0) {
            int i11 = -(iZ + 1);
            if (!(obj instanceof u0)) {
                obj = null;
            }
            list.add(i11, new k1(k3Var, i10, obj));
            return;
        }
        k1 k1Var = (k1) list.get(iZ);
        if (!(obj instanceof u0)) {
            k1Var.e(null);
            return;
        }
        Object objA = k1Var.a();
        if (objA == null) {
            k1Var.e(obj);
        } else if (objA instanceof p.p0) {
            ((p.p0) objA).h(obj);
        } else {
            k1Var.e(p.b1.c(objA, obj));
        }
    }

    public static final boolean J(i4 i4Var) {
        return i4Var.k() > i4Var.u() + 1;
    }

    public static final boolean K(m4 m4Var) {
        return m4Var.Z() > m4Var.a0() + 1;
    }

    public static final boolean L() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p.o0 M(int i10) {
        return z0.b.d(new p.o0(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int N(i4 i4Var, int i10, int i11, int i12) {
        if (i10 != i11) {
            if (i10 == i12 || i11 == i12) {
                return i12;
            }
            if (i4Var.Q(i10) == i11) {
                return i11;
            }
            if (i4Var.Q(i11) != i10) {
                if (i4Var.Q(i10) == i4Var.Q(i11)) {
                    return i4Var.Q(i10);
                }
                int iX = x(i4Var, i10, i12);
                int iX2 = x(i4Var, i11, i12);
                int i13 = iX - iX2;
                for (int i14 = 0; i14 < i13; i14++) {
                    i10 = i4Var.Q(i10);
                }
                int i15 = iX2 - iX;
                for (int i16 = 0; i16 < i15; i16++) {
                    i11 = i4Var.Q(i11);
                }
                while (i10 != i11) {
                    i10 = i4Var.Q(i10);
                    i11 = i4Var.Q(i11);
                }
                return i10;
            }
        }
        return i10;
    }

    public static final void O(m4 m4Var, final z3 z3Var) {
        m4Var.W(m4Var.Z(), new l9.p() { // from class: x0.w
            @Override // l9.p
            public final Object u(Object obj, Object obj2) {
                return y.P(z3Var, ((Integer) obj).intValue(), obj2);
            }
        });
        m4Var.J0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 P(z3 z3Var, int i10, Object obj) {
        if (obj instanceof j) {
            z3Var.f((j) obj);
        }
        if (obj instanceof b4) {
            z3Var.e((b4) obj);
        }
        if (obj instanceof k3) {
            ((k3) obj).A();
        }
        return y8.n0.f23721a;
    }

    private static final void Q(m4 m4Var, int i10, Object obj) {
        Object objH = m4Var.H(i10);
        if (obj == objH) {
            return;
        }
        t("Slot table is out of sync (expected " + obj + ", got " + objH + ')');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k1 R(List list, int i10) {
        int iZ = z(list, i10);
        if (iZ >= 0) {
            return (k1) list.remove(iZ);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(List list, int i10, int i11) {
        int iY = y(list, i10);
        while (iY < list.size() && ((k1) list.get(iY)).b() < i11) {
        }
    }

    public static final void T() {
    }

    public static final void U(int i10, int i11, int i12, String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int d(k1 k1Var, k1 k1Var2) {
        return m9.t.g(k1Var.b(), k1Var2.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(int i10) {
        return i10 != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int q(boolean z10) {
        return z10 ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List r(j4 j4Var, b bVar) {
        ArrayList arrayList = new ArrayList();
        i4 i4VarD = j4Var.D();
        try {
            s(i4VarD, arrayList, j4Var.h(bVar));
            y8.n0 n0Var = y8.n0.f23721a;
            return arrayList;
        } finally {
            i4VarD.d();
        }
    }

    private static final void s(i4 i4Var, List list, int i10) {
        if (i4Var.K(i10)) {
            list.add(i4Var.M(i10));
            return;
        }
        int iF = i10 + 1;
        int iF2 = i10 + i4Var.F(i10);
        while (iF < iF2) {
            s(i4Var, list, iF);
            iF += i4Var.F(iF);
        }
    }

    public static final void t(String str) {
        throw new l("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    public static final Void u(String str) {
        throw new l("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    public static final void v(final m4 m4Var, final z3 z3Var) {
        m4Var.W(m4Var.Z(), new l9.p() { // from class: x0.x
            @Override // l9.p
            public final Object u(Object obj, Object obj2) {
                return y.w(z3Var, m4Var, ((Integer) obj).intValue(), obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 w(z3 z3Var, m4 m4Var, int i10, Object obj) {
        if (obj instanceof j) {
            z3Var.g((j) obj);
        } else if (obj instanceof b4) {
            b4 b4Var = (b4) obj;
            if (!(b4Var.b() instanceof e4)) {
                Q(m4Var, i10, obj);
                z3Var.e(b4Var);
            }
        } else if (obj instanceof k3) {
            Q(m4Var, i10, obj);
            ((k3) obj).A();
        }
        return y8.n0.f23721a;
    }

    private static final int x(i4 i4Var, int i10, int i11) {
        int i12 = 0;
        while (i10 > 0 && i10 != i11) {
            i10 = i4Var.Q(i10);
            i12++;
        }
        return i12;
    }

    private static final int y(List list, int i10) {
        int iZ = z(list, i10);
        return iZ < 0 ? -(iZ + 1) : iZ;
    }

    private static final int z(List list, int i10) {
        int size = list.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            int iG = m9.t.g(((k1) list.get(i12)).b(), i10);
            if (iG < 0) {
                i11 = i12 + 1;
            } else {
                if (iG <= 0) {
                    return i12;
                }
                size = i12 - 1;
            }
        }
        return -(i11 + 1);
    }

    public static final Comparator i() {
        return f22980h;
    }

}
