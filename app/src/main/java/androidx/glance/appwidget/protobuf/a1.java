package androidx.glance.appwidget.protobuf;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class f4672a = A();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final e1 f4673b = B();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final e1 f4674c = new g1();

    private static Class A() {
        if (u0.f4897d) {
            return null;
        }
        try {
            return Class.forName("androidx.glance.appwidget.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static e1 B() {
        try {
            Class clsC = C();
            if (clsC == null) {
                return null;
            }
            return (e1) clsC.getConstructor(null).newInstance(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class C() {
        if (u0.f4897d) {
            return null;
        }
        try {
            return Class.forName("androidx.glance.appwidget.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static void D(n nVar, Object obj, Object obj2) {
        q qVarC = nVar.c(obj2);
        if (qVarC.d()) {
            return;
        }
        nVar.d(obj).h(qVarC);
    }

    static void E(e0 e0Var, Object obj, Object obj2, long j10) {
        h1.O(obj, j10, e0Var.a(h1.z(obj, j10), h1.z(obj2, j10)));
    }

    static void F(e1 e1Var, Object obj, Object obj2) {
        e1Var.p(obj, e1Var.k(e1Var.g(obj), e1Var.g(obj2)));
    }

    public static void G(Class cls) {
        Class cls2;
        if (!t.class.isAssignableFrom(cls) && !u0.f4897d && (cls2 = f4672a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static boolean H(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static Object I(Object obj, int i10, int i11, Object obj2, e1 e1Var) {
        if (obj2 == null) {
            obj2 = e1Var.f(obj);
        }
        e1Var.e(obj2, i10, i11);
        return obj2;
    }

    public static e1 J() {
        return f4673b;
    }

    public static e1 K() {
        return f4674c;
    }

    public static void L(int i10, List list, k1 k1Var, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k1Var.w(i10, list, z10);
    }

    public static void M(int i10, List list, k1 k1Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k1Var.I(i10, list);
    }

    public static void N(int i10, List list, k1 k1Var, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k1Var.G(i10, list, z10);
    }

    public static void O(int i10, List list, k1 k1Var, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k1Var.F(i10, list, z10);
    }

    public static void P(int i10, List list, k1 k1Var, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k1Var.v(i10, list, z10);
    }

    public static void Q(int i10, List list, k1 k1Var, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k1Var.s(i10, list, z10);
    }

    public static void R(int i10, List list, k1 k1Var, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k1Var.a(i10, list, z10);
    }

    public static void S(int i10, List list, k1 k1Var, y0 y0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k1Var.M(i10, list, y0Var);
    }

    public static void T(int i10, List list, k1 k1Var, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k1Var.m(i10, list, z10);
    }

    public static void U(int i10, List list, k1 k1Var, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k1Var.E(i10, list, z10);
    }

    public static void V(int i10, List list, k1 k1Var, y0 y0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k1Var.O(i10, list, y0Var);
    }

    public static void W(int i10, List list, k1 k1Var, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k1Var.t(i10, list, z10);
    }

    public static void X(int i10, List list, k1 k1Var, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k1Var.f(i10, list, z10);
    }

    public static void Y(int i10, List list, k1 k1Var, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k1Var.C(i10, list, z10);
    }

    public static void Z(int i10, List list, k1 k1Var, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k1Var.y(i10, list, z10);
    }

    static int a(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? i.L(i10) + i.w(size) : size * i.c(i10, true);
    }

    public static void a0(int i10, List list, k1 k1Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k1Var.j(i10, list);
    }

    static int b(List list) {
        return list.size();
    }

    public static void b0(int i10, List list, k1 k1Var, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k1Var.x(i10, list, z10);
    }

    static int c(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iL = size * i.L(i10);
        for (int i11 = 0; i11 < list.size(); i11++) {
            iL += i.f((f) list.get(i11));
        }
        return iL;
    }

    public static void c0(int i10, List list, k1 k1Var, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        k1Var.g(i10, list, z10);
    }

    static int d(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iE = e(list);
        return z10 ? i.L(i10) + i.w(iE) : iE + (size * i.L(i10));
    }

    static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJ = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iJ += i.j(((Integer) list.get(i10)).intValue());
        }
        return iJ;
    }

    static int f(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? i.L(i10) + i.w(size * 4) : size * i.k(i10, 0);
    }

    static int g(List list) {
        return list.size() * 4;
    }

    static int h(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? i.L(i10) + i.w(size * 8) : size * i.m(i10, 0L);
    }

    static int i(List list) {
        return list.size() * 8;
    }

    static int j(int i10, List list, y0 y0Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iQ = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iQ += i.q(i10, (j0) list.get(i11), y0Var);
        }
        return iQ;
    }

    static int k(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iL = l(list);
        return z10 ? i.L(i10) + i.w(iL) : iL + (size * i.L(i10));
    }

    static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iT += i.t(((Integer) list.get(i10)).intValue());
        }
        return iT;
    }

    static int m(int i10, List list, boolean z10) {
        if (list.size() == 0) {
            return 0;
        }
        int iN = n(list);
        return z10 ? i.L(i10) + i.w(iN) : iN + (list.size() * i.L(i10));
    }

    static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iV = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iV += i.v(((Long) list.get(i10)).longValue());
        }
        return iV;
    }

    static int o(int i10, Object obj, y0 y0Var) {
        return i.x(i10, (j0) obj, y0Var);
    }

    static int p(int i10, List list, y0 y0Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iL = i.L(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            iL += i.y((j0) list.get(i11), y0Var);
        }
        return iL;
    }

    static int q(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iR = r(list);
        return z10 ? i.L(i10) + i.w(iR) : iR + (size * i.L(i10));
    }

    static int r(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iG = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iG += i.G(((Integer) list.get(i10)).intValue());
        }
        return iG;
    }

    static int s(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT = t(list);
        return z10 ? i.L(i10) + i.w(iT) : iT + (size * i.L(i10));
    }

    static int t(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int I = 0;
        for (int i10 = 0; i10 < size; i10++) {
            I += i.I(((Long) list.get(i10)).longValue());
        }
        return I;
    }

    static int u(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iL = i.L(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            iL += obj instanceof f ? i.f((f) obj) : i.K((String) obj);
        }
        return iL;
    }

    static int v(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iW = w(list);
        return z10 ? i.L(i10) + i.w(iW) : iW + (size * i.L(i10));
    }

    static int w(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iN = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iN += i.N(((Integer) list.get(i10)).intValue());
        }
        return iN;
    }

    static int x(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iY = y(list);
        return z10 ? i.L(i10) + i.w(iY) : iY + (size * i.L(i10));
    }

    static int y(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iP = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iP += i.P(((Long) list.get(i10)).longValue());
        }
        return iP;
    }

    static <T extends Throwable> Object z(Object obj, int i10, List list, u.c cVar, Object obj2, e1 e1Var) throws T {
        if (cVar == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!cVar.a(iIntValue)) {
                    obj2 = I(obj, i10, iIntValue, obj2, e1Var);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Integer num = (Integer) list.get(i12);
            int iIntValue2 = num.intValue();
            if (cVar.a(iIntValue2)) {
                if (i12 != i11) {
                    list.set(i11, num);
                }
                i11++;
            } else {
                obj2 = I(obj, i10, iIntValue2, obj2, e1Var);
            }
        }
        if (i11 != size) {
            list.subList(i11, size).clear();
        }
        return obj2;
    }
}
