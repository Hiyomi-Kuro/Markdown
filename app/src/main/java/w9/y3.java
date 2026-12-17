package w9;

import migration.probe.alias.__NativeAliasRootC;

import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.UInt;
import kotlin.text.Typography;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final gb.c f22361a = new gb.c("kotlin.jvm.JvmStatic");

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22362a;

        static {
            int[] iArr = new int[z9.l.values().length];
            try {
                iArr[z9.l.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[z9.l.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[z9.l.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[z9.l.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[z9.l.INT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[z9.l.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[z9.l.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[z9.l.DOUBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f22362a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final Object a(mb.b bVar, ClassLoader classLoader) {
        yb.r0 r0VarE;
        Class clsO;
        mb.z zVar = bVar instanceof mb.z ? (mb.z) bVar : null;
        if (zVar == null || (r0VarE = zVar.e()) == null) {
            return null;
        }
        Iterable iterable = (Iterable) bVar.b();
        ArrayList arrayList = new ArrayList(z8.u.w(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(r((mb.g) it.next(), classLoader));
        }
        z9.l lVarO = z9.i.O(r0VarE);
        int i10 = 0;
        switch (lVarO == null ? -1 : a.f22362a[lVarO.ordinal()]) {
            case UInt.MAX_VALUE /* -1 */:
                if (!z9.i.d0(r0VarE)) {
                    throw new IllegalStateException(("Not an array type: " + r0VarE).toString());
                }
                yb.r0 type = ((yb.a2) z8.u.x0(r0VarE.R0())).getType();
                m9.t.d(type, "getType(...)");
                ca.h hVarD = type.T0().d();
                ca.e eVar = hVarD instanceof ca.e ? (ca.e) hVarD : null;
                if (eVar == null) {
                    throw new IllegalStateException(("Not a class type: " + type).toString());
                }
                if (z9.i.w0(type)) {
                    int size = ((List) bVar.b()).size();
                    String[] strArr = new String[size];
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        m9.t.c(obj, "null cannot be cast to non-null type kotlin.String");
                        strArr[i10] = (String) obj;
                        i10++;
                    }
                    return strArr;
                }
                if (z9.i.m0(eVar)) {
                    int size2 = ((List) bVar.b()).size();
                    Class[] clsArr = new Class[size2];
                    while (i10 < size2) {
                        Object obj2 = arrayList.get(i10);
                        m9.t.c(obj2, "null cannot be cast to non-null type java.lang.Class<*>");
                        clsArr[i10] = (Class) obj2;
                        i10++;
                    }
                    return clsArr;
                }
                gb.b bVarN = ob.e.n(eVar);
                if (bVarN == null || (clsO = o(classLoader, bVarN, 0, 2, null)) == null) {
                    return null;
                }
                Object objNewInstance = Array.newInstance((Class<?>) clsO, ((List) bVar.b()).size());
                m9.t.c(objNewInstance, "null cannot be cast to non-null type kotlin.Array<in kotlin.Any?>");
                Object[] objArr = (Object[]) objNewInstance;
                int size3 = arrayList.size();
                while (i10 < size3) {
                    objArr[i10] = arrayList.get(i10);
                    i10++;
                }
                return objArr;
            case 0:
            default:
                throw new y8.t();
            case 1:
                int size4 = ((List) bVar.b()).size();
                boolean[] zArr = new boolean[size4];
                while (i10 < size4) {
                    Object obj3 = arrayList.get(i10);
                    m9.t.c(obj3, "null cannot be cast to non-null type kotlin.Boolean");
                    zArr[i10] = ((Boolean) obj3).booleanValue();
                    i10++;
                }
                return zArr;
            case 2:
                int size5 = ((List) bVar.b()).size();
                char[] cArr = new char[size5];
                while (i10 < size5) {
                    Object obj4 = arrayList.get(i10);
                    m9.t.c(obj4, "null cannot be cast to non-null type kotlin.Char");
                    cArr[i10] = ((Character) obj4).charValue();
                    i10++;
                }
                return cArr;
            case 3:
                int size6 = ((List) bVar.b()).size();
                byte[] bArr = new byte[size6];
                while (i10 < size6) {
                    Object obj5 = arrayList.get(i10);
                    m9.t.c(obj5, "null cannot be cast to non-null type kotlin.Byte");
                    bArr[i10] = ((Byte) obj5).byteValue();
                    i10++;
                }
                return bArr;
            case 4:
                int size7 = ((List) bVar.b()).size();
                short[] sArr = new short[size7];
                while (i10 < size7) {
                    Object obj6 = arrayList.get(i10);
                    m9.t.c(obj6, "null cannot be cast to non-null type kotlin.Short");
                    sArr[i10] = ((Short) obj6).shortValue();
                    i10++;
                }
                return sArr;
            case 5:
                int size8 = ((List) bVar.b()).size();
                int[] iArr = new int[size8];
                while (i10 < size8) {
                    Object obj7 = arrayList.get(i10);
                    m9.t.c(obj7, "null cannot be cast to non-null type kotlin.Int");
                    iArr[i10] = ((Integer) obj7).intValue();
                    i10++;
                }
                return iArr;
            case 6:
                int size9 = ((List) bVar.b()).size();
                float[] fArr = new float[size9];
                while (i10 < size9) {
                    Object obj8 = arrayList.get(i10);
                    m9.t.c(obj8, "null cannot be cast to non-null type kotlin.Float");
                    fArr[i10] = ((Float) obj8).floatValue();
                    i10++;
                }
                return fArr;
            case 7:
                int size10 = ((List) bVar.b()).size();
                long[] jArr = new long[size10];
                while (i10 < size10) {
                    Object obj9 = arrayList.get(i10);
                    m9.t.c(obj9, "null cannot be cast to non-null type kotlin.Long");
                    jArr[i10] = ((Long) obj9).longValue();
                    i10++;
                }
                return jArr;
            case 8:
                int size11 = ((List) bVar.b()).size();
                double[] dArr = new double[size11];
                while (i10 < size11) {
                    Object obj10 = arrayList.get(i10);
                    m9.t.c(obj10, "null cannot be cast to non-null type kotlin.Double");
                    dArr[i10] = ((Double) obj10).doubleValue();
                    i10++;
                }
                return dArr;
        }
    }

    public static final c0 b(Object obj) {
        c0 c0Var = obj instanceof c0 ? (c0) obj : null;
        if (c0Var != null) {
            return c0Var;
        }
        l1 l1VarC = c(obj);
        return l1VarC != null ? l1VarC : d(obj);
    }

    public static final l1 c(Object obj) {
        l1 l1Var = obj instanceof l1 ? (l1) obj : null;
        if (l1Var != null) {
            return l1Var;
        }
        m9.p pVar = obj instanceof m9.p ? (m9.p) obj : null;
        t9.b bVarF = pVar != null ? pVar.f() : null;
        if (bVarF instanceof l1) {
            return (l1) bVarF;
        }
        return null;
    }

    public static final q2 d(Object obj) {
        q2 q2Var = obj instanceof q2 ? (q2) obj : null;
        if (q2Var != null) {
            return q2Var;
        }
        m9.j0 j0Var = obj instanceof m9.j0 ? (m9.j0) obj : null;
        t9.b bVarF = j0Var != null ? j0Var.f() : null;
        if (bVarF instanceof q2) {
            return (q2) bVarF;
        }
        return null;
    }

    public static final <T extends Throwable> List e(da.a aVar) throws T {
        Annotation annotationP;
        m9.t.e(aVar, "<this>");
        da.h annotations = aVar.getAnnotations();
        ArrayList arrayList = new ArrayList();
        for (Object annotation : annotations) {
            da.c cVar = (da.c) annotation;
            ca.g1 g1VarN = cVar.n();
            if (g1VarN instanceof ha.b) {
                annotationP = ((ha.b) g1VarN).d();
            } else if (g1VarN instanceof ha.l.a) {
                ia.u uVarB = ((ha.l.a) g1VarN).b();
                ia.g gVar = uVarB instanceof ia.g ? (ia.g) uVarB : null;
                annotationP = gVar != null ? gVar.T() : null;
            } else {
                annotationP = p(cVar);
            }
            if (annotationP != null) {
                arrayList.add(annotationP);
            }
        }
        return s(arrayList);
    }

    public static final Class f(Class cls) {
        m9.t.e(cls, "<this>");
        return Array.newInstance((Class<?>) cls, 0).getClass();
    }

    public static final Object g(Type type) {
        m9.t.e(type, "type");
        if (!(type instanceof Class)) {
            return null;
        }
        Class cls = (Class) type;
        if (!cls.isPrimitive()) {
            return null;
        }
        if (m9.t.a(cls, Boolean.TYPE)) {
            return Boolean.FALSE;
        }
        if (m9.t.a(cls, Character.TYPE)) {
            return (char) 0;
        }
        if (m9.t.a(cls, Byte.TYPE)) {
            return (byte) 0;
        }
        if (m9.t.a(cls, Short.TYPE)) {
            return (short) 0;
        }
        if (m9.t.a(cls, Integer.TYPE)) {
            return 0;
        }
        if (m9.t.a(cls, Float.TYPE)) {
            return Float.valueOf(0.0f);
        }
        if (m9.t.a(cls, Long.TYPE)) {
            return 0L;
        }
        if (m9.t.a(cls, Double.TYPE)) {
            return Double.valueOf(0.0d);
        }
        if (m9.t.a(cls, Void.TYPE)) {
            throw new IllegalStateException("Parameter with void type is illegal");
        }
        throw new UnsupportedOperationException("Unknown primitive: " + type);
    }

    public static final ca.a h(Class cls, ib.p pVar, db.d dVar, db.h hVar, db.a aVar, l9.p pVar2) {
        List listZ0;
        m9.t.e(cls, "moduleAnchor");
        m9.t.e(pVar, "proto");
        m9.t.e(dVar, "nameResolver");
        m9.t.e(hVar, "typeTable");
        m9.t.e(aVar, "metadataVersion");
        m9.t.e(pVar2, "createDescriptor");
        ha.k kVarA = k3.a(cls);
        if (pVar instanceof bb.j) {
            listZ0 = ((bb.j) pVar).E0();
        } else {
            if (!(pVar instanceof bb.o)) {
                throw new IllegalStateException(("Unsupported message: " + pVar).toString());
            }
            listZ0 = ((bb.o) pVar).Z0();
        }
        List list = listZ0;
        ub.n nVarA = kVarA.a();
        ca.h0 h0VarB = kVarA.b();
        db.j jVarB = db.j.f9462b.b();
        m9.t.b(list);
        return (ca.a) pVar2.u(new ub.l0(new ub.p(nVarA, dVar, h0VarB, hVar, jVarB, aVar, null, null, list)), pVar);
    }

    public static final ca.b1 i(ca.a aVar) {
        m9.t.e(aVar, "<this>");
        if (aVar.i0() == null) {
            return null;
        }
        ca.m mVarB = aVar.b();
        m9.t.c(mVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        return ((ca.e) mVarB).P0();
    }

    public static final gb.c j() {
        return f22361a;
    }

    public static final boolean k(t9.o oVar) {
        m9.t.e(oVar, "<this>");
        t9.d dVarF = oVar.f();
        f0 f0Var = dVarF instanceof f0 ? (f0) dVarF : null;
        return (f0Var == null || !f0Var.s() || f0Var.Y()) ? false : true;
    }

    public static final boolean l(t9.o oVar) {
        m9.t.e(oVar, "<this>");
        t9.d dVarF = oVar.f();
        f0 f0Var = dVarF instanceof f0 ? (f0) dVarF : null;
        return f0Var != null && f0Var.Y();
    }

    public static final Class m(ClassLoader classLoader, gb.b bVar, int i10) {
        m9.t.e(classLoader, "<this>");
        m9.t.e(bVar, "kotlinClassId");
        gb.b bVarN = ba.c.f6289a.n(bVar.a().i());
        if (bVarN == null) {
            bVarN = bVar;
        }
        if (!m9.t.a(bVarN, bVar)) {
            classLoader = ia.f.j(y8.n0.class);
        }
        return n(classLoader, bVarN.f().a(), bVarN.g().a(), i10);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static final Class n(ClassLoader classLoader, String str, String str2, int i10) {
        if (m9.t.a(str, "kotlin")) {
            switch (str2.hashCode()) {
                case -901856463:
                    if (str2.equals("BooleanArray")) {
                        return boolean[].class;
                    }
                    break;
                case -763279523:
                    if (str2.equals("ShortArray")) {
                        return short[].class;
                    }
                    break;
                case -755911549:
                    if (str2.equals("CharArray")) {
                        return char[].class;
                    }
                    break;
                case -74930671:
                    if (str2.equals("ByteArray")) {
                        return byte[].class;
                    }
                    break;
                case 22374632:
                    if (str2.equals("DoubleArray")) {
                        return double[].class;
                    }
                    break;
                case 63537721:
                    if (str2.equals("Array")) {
                        return Object[].class;
                    }
                    break;
                case 601811914:
                    if (str2.equals("IntArray")) {
                        return int[].class;
                    }
                    break;
                case 948852093:
                    if (str2.equals("FloatArray")) {
                        return float[].class;
                    }
                    break;
                case 2104330525:
                    if (str2.equals("LongArray")) {
                        return long[].class;
                    }
                    break;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        if (i10 > 0) {
            for (int i11 = 0; i11 < i10; i11++) {
                sb2.append("[");
            }
            sb2.append("L");
        }
        if (str.length() > 0) {
            sb2.append(str + '.');
        }
        sb2.append(lc.p.H(str2, '.', Typography.dollar, false, 4, null));
        if (i10 > 0) {
            sb2.append(";");
        }
        return ha.e.a(classLoader, sb2.toString());
    }

    public static /* synthetic */ Class o(ClassLoader classLoader, gb.b bVar, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return m(classLoader, bVar, i10);
    }

    private static final Annotation p(da.c cVar) {
        ca.e eVarL = ob.e.l(cVar);
        Class clsQ = eVarL != null ? q(eVarL) : null;
        if (!__NativeAliasRootC.a(clsQ)) {
            clsQ = null;
        }
        if (clsQ == null) {
            return null;
        }
        Set<Map.Entry> setEntrySet = cVar.a().entrySet();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : setEntrySet) {
            gb.f fVar = (gb.f) entry.getKey();
            mb.g gVar = (mb.g) entry.getValue();
            ClassLoader classLoader = clsQ.getClassLoader();
            m9.t.d(classLoader, "getClassLoader(...)");
            Object objR = r(gVar, classLoader);
            y8.v vVarA = objR != null ? y8.c0.a(fVar.f(), objR) : null;
            if (vVarA != null) {
                arrayList.add(vVarA);
            }
        }
        return (Annotation) x9.f.<RuntimeException>h(clsQ, z8.p0.r(arrayList), null, 4, null);
    }

    public static final Class q(ca.e eVar) {
        m9.t.e(eVar, "<this>");
        ca.g1 g1VarN = eVar.n();
        m9.t.d(g1VarN, "getSource(...)");
        if (g1VarN instanceof za.z) {
            za.x xVarD = ((za.z) g1VarN).d();
            m9.t.c(xVarD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.components.ReflectKotlinClass");
            return ((ha.f) xVarD).e();
        }
        if (g1VarN instanceof ha.l.a) {
            ia.u uVarB = ((ha.l.a) g1VarN).b();
            m9.t.c(uVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.structure.ReflectJavaClass");
            return ((ia.q) uVarB).y();
        }
        gb.b bVarN = ob.e.n(eVar);
        if (bVarN == null) {
            return null;
        }
        return o(ia.f.j(eVar.getClass()), bVarN, 0, 2, null);
    }

    private static final Object r(mb.g gVar, ClassLoader classLoader) {
        if (gVar instanceof mb.a) {
            return p((da.c) ((mb.a) gVar).b());
        }
        if (gVar instanceof mb.b) {
            return a((mb.b) gVar, classLoader);
        }
        if (gVar instanceof mb.k) {
            y8.v vVar = (y8.v) ((mb.k) gVar).b();
            gb.b bVar = (gb.b) vVar.a();
            gb.f fVar = (gb.f) vVar.b();
            Class clsO = o(classLoader, bVar, 0, 2, null);
            if (clsO != null) {
                return x3.a(clsO, fVar.f());
            }
            return null;
        }
        if (!(gVar instanceof mb.s)) {
            if ((gVar instanceof mb.l) || (gVar instanceof mb.u)) {
                return null;
            }
            return gVar.b();
        }
        mb.s.b bVar2 = (mb.s.b) ((mb.s) gVar).b();
        if (bVar2 instanceof mb.s.b.C0272b) {
            mb.s.b.C0272b c0272b = (mb.s.b.C0272b) bVar2;
            return m(classLoader, c0272b.b(), c0272b.a());
        }
        if (!(bVar2 instanceof mb.s.b.a)) {
            throw new y8.t();
        }
        ca.h hVarD = ((mb.s.b.a) bVar2).a().T0().d();
        ca.e eVar = hVarD instanceof ca.e ? (ca.e) hVarD : null;
        if (eVar != null) {
            return q(eVar);
        }
        return null;
    }

    public static final <T extends Throwable> List s(List list) throws T {
        List listE;
        m9.t.e(list, "<this>");
        if (__NativeAliasRootC.a(list) && list.isEmpty()) {
            return list;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (m9.t.a(k9.a.b(k9.a.a((Annotation) it.next())).getSimpleName(), "Container")) {
                ArrayList arrayList = new ArrayList();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    Annotation annotation = (Annotation) it2.next();
                    Class clsB = k9.a.b(k9.a.a(annotation));
                    if (!m9.t.a(clsB.getSimpleName(), "Container") || clsB.getAnnotation(m9.r0.class) == null) {
                        listE = z8.u.e(annotation);
                    } else {
                        Object objInvoke;
                        try {
                            objInvoke = clsB.getDeclaredMethod("value", null).invoke(annotation, null);
                        } catch (Throwable failure) {
                            throw (T) failure;
                        }
                        m9.t.c(objInvoke, "null cannot be cast to non-null type kotlin.Array<out kotlin.Annotation>");
                        listE = z8.n.d((Annotation[]) objInvoke);
                    }
                    z8.u.B(arrayList, listE);
                }
                return arrayList;
            }
        }
        return list;
    }
}
