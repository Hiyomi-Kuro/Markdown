package w9;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g1 implements m9.h {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final a f22214p = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Class f22215q = m9.k.class;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final lc.n f22216r = new lc.n("<v#(\\d+)>");

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final lc.n a() {
            return g1.f22216r;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public abstract class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ t9.k[] f22217c = {m9.p0.g(new m9.g0(b.class, "moduleData", "getModuleData()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;", 0))};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l3.a f22218a;

        public b() {
            this.f22218a = l3.c(new h1(g1.this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ha.k c(g1 g1Var) {
            return k3.a(g1Var.e());
        }

        public final ha.k b() {
            Object objC = this.f22218a.c(this, f22217c[0]);
            m9.t.d(objC, "getValue(...)");
            return (ha.k) objC;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f22220a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f22221b;

        public c(List list, Class cls) {
            m9.t.e(list, "parameters");
            this.f22220a = list;
            this.f22221b = cls;
        }

        public final List a() {
            return this.f22220a;
        }

        public final Class b() {
            return this.f22221b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    protected enum d {
        DECLARED,
        INHERITED;


        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final /* synthetic */ f9.a f22225s = f9.b.a(a());

        public final boolean f(ca.b bVar) {
            m9.t.e(bVar, "member");
            return bVar.k().a() == (this == DECLARED);
        }

        /* JADX INFO: restored Kotlin $values() accessor (R938); DEX: private static final synthetic a()[Lw9/g1$d; */
        private static final /* synthetic */ d[] a() {
            return new d[]{DECLARED, INHERITED};
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class e extends k {
        e(g1 g1Var) {
            super(g1Var);
        }


        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public c0 f(ca.l lVar, y8.n0 n0Var) {
            m9.t.e(lVar, "descriptor");
            m9.t.e(n0Var, "data");
            throw new IllegalStateException("No constructors should appear here: " + lVar);
        }
    }

    private final Method D(Class cls, String str, Class[] clsArr, Class cls2, boolean z10) {
        String str2;
        Class[] clsArr2;
        Class cls3;
        boolean z11;
        if (z10) {
            clsArr[0] = cls;
        }
        Method methodH = H(cls, str, clsArr, cls2);
        if (methodH != null) {
            return methodH;
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null) {
            Method methodD = D(superclass, str, clsArr, cls2, z10);
            str2 = str;
            clsArr2 = clsArr;
            cls3 = cls2;
            z11 = z10;
            if (methodD != null) {
                return methodD;
            }
        } else {
            str2 = str;
            clsArr2 = clsArr;
            cls3 = cls2;
            z11 = z10;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        m9.t.d(interfaces, "getInterfaces(...)");
        for (Class<?> cls4 : interfaces) {
            m9.t.b(cls4);
            Method methodD2 = D(cls4, str2, clsArr2, cls3, z11);
            if (methodD2 != null) {
                return methodD2;
            }
            if (z11) {
                Class clsA = ha.e.a(ia.f.j(cls4), cls4.getName() + "$DefaultImpls");
                if (clsA != null) {
                    clsArr2[0] = cls4;
                    Method methodH2 = H(clsA, str2, clsArr2, cls3);
                    if (methodH2 != null) {
                        return methodH2;
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    private final c E(String str, boolean z10) {
        String str2;
        int iD0;
        ArrayList arrayList = new ArrayList();
        int i10 = 1;
        while (true) {
            if (str.charAt(i10) == ')') {
                String str3 = str;
                return new c(arrayList, z10 ? F(str3, i10 + 1, str3.length()) : null);
            }
            int i11 = i10;
            while (str.charAt(i11) == '[') {
                i11++;
            }
            char cCharAt = str.charAt(i11);
            if (lc.p.R("VZCBSIFJD", cCharAt, false, 2, null)) {
                int i12 = i11 + 1;
                str2 = str;
                iD0 = i12;
            } else {
                if (cCharAt != 'L') {
                    throw new i3("Unknown type prefix in the method signature: " + str);
                }
                str2 = str;
                iD0 = lc.p.d0(str2, ';', i10, false, 4, null) + 1;
            }
            arrayList.add(F(str2, i10, iD0));
            i10 = iD0;
            str = str2;
        }
    }

    @SuppressWarnings("unchecked")
    private final <E extends Throwable> Class F(String str, int i10, int i11) throws E {
        char cCharAt = str.charAt(i10);
        if (cCharAt == 'F') {
            return Float.TYPE;
        }
        if (cCharAt == 'L') {
            ClassLoader classLoaderJ = ia.f.j(e());
            String strSubstring = str.substring(i10 + 1, i11 - 1);
            m9.t.d(strSubstring, "substring(...)");
            Class<?> clsLoadClass;
            try {
                clsLoadClass = classLoaderJ.loadClass(lc.p.H(strSubstring, '/', '.', false, 4, null));
            } catch (ClassNotFoundException failure) {
                throw (E) failure;
            }
            m9.t.d(clsLoadClass, "loadClass(...)");
            return clsLoadClass;
        }
        if (cCharAt == 'S') {
            return Short.TYPE;
        }
        if (cCharAt == 'V') {
            Class cls = Void.TYPE;
            m9.t.d(cls, "TYPE");
            return cls;
        }
        if (cCharAt == 'I') {
            return Integer.TYPE;
        }
        if (cCharAt == 'J') {
            return Long.TYPE;
        }
        if (cCharAt == 'Z') {
            return Boolean.TYPE;
        }
        if (cCharAt == '[') {
            return y3.f(F(str, i10 + 1, i11));
        }
        switch (cCharAt) {
            case 'B':
                return Byte.TYPE;
            case 'C':
                return Character.TYPE;
            case 'D':
                return Double.TYPE;
            default:
                throw new i3("Unknown type prefix in the method signature: " + str);
        }
    }

    private final Constructor G(Class cls, List list) {
        try {
            Class[] clsArr = (Class[]) list.toArray(new Class[0]);
            return cls.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private final Method H(Class cls, String str, Class[] clsArr, Class cls2) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (m9.t.a(declaredMethod.getReturnType(), cls2)) {
                return declaredMethod;
            }
            Method[] declaredMethods = cls.getDeclaredMethods();
            m9.t.d(declaredMethods, "getDeclaredMethods(...)");
            for (Method method : declaredMethods) {
                if (m9.t.a(method.getName(), str) && m9.t.a(method.getReturnType(), cls2) && Arrays.equals(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
        } catch (NoSuchMethodException unused) {
        }
        return null;
    }

    private final void k(List list, List list2, boolean z10) {
        if (m9.t.a(z8.u.o0(list2), f22215q)) {
            list2 = list2.subList(0, list2.size() - 1);
        }
        list.addAll(list2);
        int size = (list2.size() + 31) / 32;
        for (int i10 = 0; i10 < size; i10++) {
            Class cls = Integer.TYPE;
            m9.t.d(cls, "TYPE");
            list.add(cls);
        }
        Class<Object> cls2 = z10 ? f22215q : Object.class;
        m9.t.b(cls2);
        list.add(cls2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressWarnings("unchecked")
    public static final <E extends Throwable> CharSequence p(ca.z zVar) throws E {
        m9.t.e(zVar, "descriptor");
        try {
            return jb.n.f12997k.M(zVar) + " | " + u3.f22340a.g(zVar).a();
        } catch (java.io.IOException failure) {
            throw (E) failure;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int u(ca.u uVar, ca.u uVar2) {
        Integer numD = ca.t.d(uVar, uVar2);
        if (numD != null) {
            return numD.intValue();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int v(l9.p pVar, Object obj, Object obj2) {
        return ((Number) pVar.u(obj, obj2)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressWarnings("unchecked")
    public static final <E extends Throwable> CharSequence w(ca.y0 y0Var) throws E {
        m9.t.e(y0Var, "descriptor");
        try {
            return jb.n.f12997k.M(y0Var) + " | " + u3.f22340a.f(y0Var).a();
        } catch (java.io.IOException failure) {
            throw (E) failure;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x004e  */
    protected final Collection A(rb.k kVar, d dVar) {
        c0 c0Var;
        m9.t.e(kVar, "scope");
        m9.t.e(dVar, "belonginess");
        e eVar = new e(this);
        Collection<ca.m> collectionA = rb.n.a.a(kVar, null, null, 3, null);
        ArrayList arrayList = new ArrayList();
        for (ca.m mVar : collectionA) {
            if (mVar instanceof ca.b) {
                ca.b bVar = (ca.b) mVar;
                if (m9.t.a(bVar.h(), ca.t.f7192h) || !dVar.f(bVar)) {
                    c0Var = null;
                } else {
                    c0Var = (c0) mVar.s0(eVar, y8.n0.f23721a);
                }
            } else {
                c0Var = null;
            }
            if (c0Var != null) {
                arrayList.add(c0Var);
            }
        }
        return z8.u.J0(arrayList);
    }

    protected Class B() {
        Class clsK = ia.f.k(e());
        return clsK == null ? e() : clsK;
    }

    public abstract Collection C(gb.f fVar);

    public final Constructor l(String str) {
        m9.t.e(str, "desc");
        return G(e(), E(str, false).a());
    }

    public final Constructor m(String str) {
        m9.t.e(str, "desc");
        Class clsE = e();
        ArrayList arrayList = new ArrayList();
        k(arrayList, E(str, false).a(), true);
        y8.n0 n0Var = y8.n0.f23721a;
        return G(clsE, arrayList);
    }

    public final Method n(String str, String str2, boolean z10) {
        m9.t.e(str, "name");
        m9.t.e(str2, "desc");
        if (m9.t.a(str, "<init>")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (z10) {
            arrayList.add(e());
        }
        c cVarE = E(str2, true);
        k(arrayList, cVarE.a(), false);
        Class clsB = B();
        String str3 = str + "$default";
        Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        Class clsB2 = cVarE.b();
        m9.t.b(clsB2);
        return D(clsB, str3, clsArr, clsB2, z10);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00a8  */
    public final ca.z o(String str, String str2) {
        Collection collectionY;
        ArrayList arrayList;
        String strA;
        m9.t.e(str, "name");
        m9.t.e(str2, "signature");
        if (m9.t.a(str, "<init>")) {
            collectionY = z8.u.J0(x());
            arrayList = new ArrayList();
            for (Object obj : collectionY) {
                ca.l lVar = (ca.l) obj;
                if (lVar.G()) {
                    ca.i iVarB = lVar.b();
                    m9.t.d(iVarB, "getContainingDeclaration(...)");
                    if (kb.k.d(iVarB)) {
                        String strA2 = u3.f22340a.g(lVar).a();
                        if (!lc.p.O(strA2, "constructor-impl", false, 2, null) || !lc.p.A(strA2, ")V", false, 2, null)) {
                            throw new IllegalArgumentException(("Invalid signature of " + lVar + ": " + strA2).toString());
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(lc.p.s0(strA2, "V"));
                        ca.i iVarB2 = lVar.b();
                        m9.t.d(iVarB2, "getContainingDeclaration(...)");
                        sb2.append(x9.o.u(iVarB2));
                        strA = sb2.toString();
                    } else {
                        strA = u3.f22340a.g(lVar).a();
                    }
                } else {
                    strA = u3.f22340a.g(lVar).a();
                }
                if (m9.t.a(strA, str2)) {
                    arrayList.add(obj);
                }
            }
        } else {
            gb.f fVarL = gb.f.l(str);
            m9.t.d(fVarL, "identifier(...)");
            collectionY = y(fVarL);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : collectionY) {
                if (m9.t.a(u3.f22340a.g((ca.z) obj2).a(), str2)) {
                    arrayList2.add(obj2);
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList.size() == 1) {
            return (ca.z) z8.u.x0(arrayList);
        }
        String strK0 = z8.u.k0(collectionY, "\n", null, null, 0, null, f1.f22208p, 30, null);
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Function '");
        sb3.append(str);
        sb3.append("' (JVM signature: ");
        sb3.append(str2);
        sb3.append(") not resolved in ");
        sb3.append(this);
        sb3.append(':');
        sb3.append(strK0.length() == 0 ? " no members found" : '\n' + strK0);
        throw new i3(sb3.toString());
    }

    public final Method q(String str, String str2) {
        Method methodD;
        m9.t.e(str, "name");
        m9.t.e(str2, "desc");
        if (m9.t.a(str, "<init>")) {
            return null;
        }
        c cVarE = E(str2, true);
        Class[] clsArr = (Class[]) cVarE.a().toArray(new Class[0]);
        Class clsB = cVarE.b();
        m9.t.b(clsB);
        Method methodD2 = D(B(), str, clsArr, clsB, false);
        if (methodD2 != null) {
            return methodD2;
        }
        if (!B().isInterface() || (methodD = D(Object.class, str, clsArr, clsB, false)) == null) {
            return null;
        }
        return methodD;
    }

    public final ca.y0 r(String str, String str2) {
        m9.t.e(str, "name");
        m9.t.e(str2, "signature");
        lc.k kVarC = f22216r.c(str2);
        if (kVarC != null) {
            String str3 = (String) kVarC.a().a().b().get(1);
            ca.y0 y0VarZ = z(Integer.parseInt(str3));
            if (y0VarZ != null) {
                return y0VarZ;
            }
            throw new i3("Local property #" + str3 + " not found in " + e());
        }
        gb.f fVarL = gb.f.l(str);
        m9.t.d(fVarL, "identifier(...)");
        Collection collectionC = C(fVarL);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionC) {
            if (m9.t.a(u3.f22340a.f((ca.y0) obj).a(), str2)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            throw new i3("Property '" + str + "' (JVM signature: " + str2 + ") not resolved in " + this);
        }
        if (arrayList.size() == 1) {
            return (ca.y0) z8.u.x0(arrayList);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList) {
            ca.u uVarH = ((ca.y0) obj2).h();
            Object arrayList2 = linkedHashMap.get(uVarH);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(uVarH, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        Collection collectionValues = z8.p0.h(linkedHashMap, new d1(c1.f22153p)).values();
        m9.t.d(collectionValues, "<get-values>(...)");
        List list = (List) z8.u.l0(collectionValues);
        if (list.size() == 1) {
            m9.t.b(list);
            return (ca.y0) z8.u.b0(list);
        }
        gb.f fVarL2 = gb.f.l(str);
        m9.t.d(fVarL2, "identifier(...)");
        String strK0 = z8.u.k0(C(fVarL2), "\n", null, null, 0, null, e1.f22171p, 30, null);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Property '");
        sb2.append(str);
        sb2.append("' (JVM signature: ");
        sb2.append(str2);
        sb2.append(") not resolved in ");
        sb2.append(this);
        sb2.append(':');
        sb2.append(strK0.length() == 0 ? " no members found" : '\n' + strK0);
        throw new i3(sb2.toString());
    }

    public abstract Collection x();

    public abstract Collection y(gb.f fVar);

    public abstract ca.y0 z(int i10);
}
