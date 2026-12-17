package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class f3925a = A();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g1 f3926b = B();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final g1 f3927c = new i1();

    private static Class A() {
        if (v0.f4183d) {
            return null;
        }
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static g1 B() {
        try {
            Class clsC = C();
            if (clsC == null) {
                return null;
            }
            return (g1) clsC.getConstructor(null).newInstance(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class C() {
        if (v0.f4183d) {
            return null;
        }
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static void D(n nVar, Object obj, Object obj2) {
        q qVarC = nVar.c(obj2);
        if (qVarC.j()) {
            return;
        }
        nVar.d(obj).p(qVarC);
    }

    static void E(f0 f0Var, Object obj, Object obj2, long j10) {
        j1.O(obj, j10, f0Var.a(j1.z(obj, j10), j1.z(obj2, j10)));
    }

    static void F(g1 g1Var, Object obj, Object obj2) {
        g1Var.p(obj, g1Var.k(g1Var.g(obj), g1Var.g(obj2)));
    }

    public static void G(Class cls) {
        Class cls2;
        if (!t.class.isAssignableFrom(cls) && !v0.f4183d && (cls2 = f3925a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static boolean H(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static Object I(Object obj, int i10, int i11, Object obj2, g1 g1Var) {
        if (obj2 == null) {
            obj2 = g1Var.f(obj);
        }
        g1Var.e(obj2, i10, i11);
        return obj2;
    }

    public static g1 J() {
        return f3926b;
    }

    public static g1 K() {
        return f3927c;
    }

    public static void L(int i10, List list, m1 m1Var, boolean z10) throws java.io.IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1Var.w(i10, list, z10);
    }

    public static void M(int i10, List list, m1 m1Var) throws java.io.IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1Var.I(i10, list);
    }

    public static void N(int i10, List list, m1 m1Var, boolean z10) throws java.io.IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1Var.G(i10, list, z10);
    }

    public static void O(int i10, List list, m1 m1Var, boolean z10) throws java.io.IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1Var.F(i10, list, z10);
    }

    public static void P(int i10, List list, m1 m1Var, boolean z10) throws java.io.IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1Var.v(i10, list, z10);
    }

    public static void Q(int i10, List list, m1 m1Var, boolean z10) throws java.io.IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1Var.s(i10, list, z10);
    }

    public static void R(int i10, List list, m1 m1Var, boolean z10) throws java.io.IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1Var.a(i10, list, z10);
    }

    public static void S(int i10, List list, m1 m1Var, z0 z0Var) throws java.io.IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1Var.K(i10, list, z0Var);
    }

    public static void T(int i10, List list, m1 m1Var, boolean z10) throws java.io.IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1Var.m(i10, list, z10);
    }

    public static void U(int i10, List list, m1 m1Var, boolean z10) throws java.io.IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1Var.E(i10, list, z10);
    }

    public static void V(int i10, List list, m1 m1Var, z0 z0Var) throws java.io.IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1Var.J(i10, list, z0Var);
    }

    public static void W(int i10, List list, m1 m1Var, boolean z10) throws java.io.IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1Var.t(i10, list, z10);
    }

    public static void X(int i10, List list, m1 m1Var, boolean z10) throws java.io.IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1Var.f(i10, list, z10);
    }

    public static void Y(int i10, List list, m1 m1Var, boolean z10) throws java.io.IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1Var.C(i10, list, z10);
    }

    public static void Z(int i10, List list, m1 m1Var, boolean z10) throws java.io.IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1Var.y(i10, list, z10);
    }

    static int a(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? i.O(i10) + i.y(size) : size * i.c(i10, true);
    }

    public static void a0(int i10, List list, m1 m1Var) throws java.io.IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1Var.j(i10, list);
    }

    static int b(List list) {
        return list.size();
    }

    public static void b0(int i10, List list, m1 m1Var, boolean z10) throws java.io.IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1Var.x(i10, list, z10);
    }

    static int c(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iO = size * i.O(i10);
        for (int i11 = 0; i11 < list.size(); i11++) {
            iO += i.g((f) list.get(i11));
        }
        return iO;
    }

    public static void c0(int i10, List list, m1 m1Var, boolean z10) throws java.io.IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        m1Var.g(i10, list, z10);
    }

    static int d(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iE = e(list);
        return z10 ? i.O(i10) + i.y(iE) : iE + (size * i.O(i10));
    }

    static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iK = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iK += i.k(((Integer) list.get(i10)).intValue());
        }
        return iK;
    }

    static int f(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? i.O(i10) + i.y(size * 4) : size * i.l(i10, 0);
    }

    static int g(List list) {
        return list.size() * 4;
    }

    static int h(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return z10 ? i.O(i10) + i.y(size * 8) : size * i.n(i10, 0L);
    }

    static int i(List list) {
        return list.size() * 8;
    }

    static int j(int i10, List list, z0 z0Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iR = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iR += i.r(i10, (k0) list.get(i11), z0Var);
        }
        return iR;
    }

    static int k(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iL = l(list);
        return z10 ? i.O(i10) + i.y(iL) : iL + (size * i.O(i10));
    }

    static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iV = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iV += i.v(((Integer) list.get(i10)).intValue());
        }
        return iV;
    }

    static int m(int i10, List list, boolean z10) {
        if (list.size() == 0) {
            return 0;
        }
        int iN = n(list);
        return z10 ? i.O(i10) + i.y(iN) : iN + (list.size() * i.O(i10));
    }

    static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iX = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iX += i.x(((Long) list.get(i10)).longValue());
        }
        return iX;
    }

    static int o(int i10, Object obj, z0 z0Var) {
        return i.z(i10, (k0) obj, z0Var);
    }

    static int p(int i10, List list, z0 z0Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iO = i.O(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            iO += i.B((k0) list.get(i11), z0Var);
        }
        return iO;
    }

    static int q(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iR = r(list);
        return z10 ? i.O(i10) + i.y(iR) : iR + (size * i.O(i10));
    }

    static int r(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iJ = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iJ += i.J(((Integer) list.get(i10)).intValue());
        }
        return iJ;
    }

    static int s(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iT = t(list);
        return z10 ? i.O(i10) + i.y(iT) : iT + (size * i.O(i10));
    }

    static int t(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iL = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iL += i.L(((Long) list.get(i10)).longValue());
        }
        return iL;
    }

    static int u(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iO = i.O(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            iO += obj instanceof f ? i.g((f) obj) : i.N((String) obj);
        }
        return iO;
    }

    static int v(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iW = w(list);
        return z10 ? i.O(i10) + i.y(iW) : iW + (size * i.O(i10));
    }

    static int w(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iQ = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iQ += i.Q(((Integer) list.get(i10)).intValue());
        }
        return iQ;
    }

    static int x(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iY = y(list);
        return z10 ? i.O(i10) + i.y(iY) : iY + (size * i.O(i10));
    }

    static int y(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iS = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iS += i.S(((Long) list.get(i10)).longValue());
        }
        return iS;
    }

    static Object z(Object obj, int i10, List list, u.a aVar, Object obj2, g1 g1Var) {
        if (aVar == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!aVar.a(iIntValue)) {
                    obj2 = I(obj, i10, iIntValue, obj2, g1Var);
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
            if (aVar.a(iIntValue2)) {
                if (i12 != i11) {
                    list.set(i11, num);
                }
                i11++;
            } else {
                obj2 = I(obj, i10, iIntValue2, obj2, g1Var);
            }
        }
        if (i11 != size) {
            list.subList(i11, size).clear();
        }
        return obj2;
    }
}
