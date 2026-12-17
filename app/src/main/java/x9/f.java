package x9;

import c.j0;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.text.Typography;
import m9.p0;
import m9.t;
import w9.i3;
import y8.p;
import z8.f0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f {
    public static final Object g(Class cls, Map map, List list) {
        t.e(cls, "annotationClass");
        t.e(map, "values");
        t.e(list, "methods");
        y8.o oVarA = p.a(new b(map));
        Object objNewProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new d(cls, map, p.a(new c(cls, map)), oVarA, list));
        t.c(objNewProxyInstance, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt.createAnnotationInstance");
        return objNewProxyInstance;
    }

    @SuppressWarnings("unchecked")
    public static <T extends Throwable> Object h(Class cls, Map map, List list, int i10, Object obj) throws T {
        if ((i10 & 4) != 0) {
            Set setKeySet = map.keySet();
            ArrayList arrayList = new ArrayList(u.w(setKeySet, 10));
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                try {
                    arrayList.add(cls.getDeclaredMethod((String) it.next(), null));
                } catch (NoSuchMethodException failure) {
                    throw (T) failure;
                }
            }
            list = arrayList;
        }
        return g(cls, map, list);
    }

    @SuppressWarnings("unchecked")
    private static final <T extends Throwable> boolean i(Class cls, List list, Map map, Object obj) throws T {
        boolean zA;
        boolean z10;
        t9.c cVarA;
        Annotation annotation = obj instanceof Annotation ? (Annotation) obj : null;
        if (t.a((annotation == null || (cVarA = k9.a.a(annotation)) == null) ? null : k9.a.b(cVarA), cls)) {
            if (j0.a(list) && list.isEmpty()) {
                z10 = true;
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Method method = (Method) it.next();
                    Object obj2 = map.get(method.getName());
                    Object objInvoke;
                    try {
                        objInvoke = method.invoke(obj, null);
                    } catch (IllegalAccessException | InvocationTargetException failure) {
                        throw (T) failure;
                    }
                    if (obj2 instanceof boolean[]) {
                        t.c(objInvoke, "null cannot be cast to non-null type kotlin.BooleanArray");
                        zA = Arrays.equals((boolean[]) obj2, (boolean[]) objInvoke);
                    } else if (obj2 instanceof char[]) {
                        t.c(objInvoke, "null cannot be cast to non-null type kotlin.CharArray");
                        zA = Arrays.equals((char[]) obj2, (char[]) objInvoke);
                    } else if (obj2 instanceof byte[]) {
                        t.c(objInvoke, "null cannot be cast to non-null type kotlin.ByteArray");
                        zA = Arrays.equals((byte[]) obj2, (byte[]) objInvoke);
                    } else if (obj2 instanceof short[]) {
                        t.c(objInvoke, "null cannot be cast to non-null type kotlin.ShortArray");
                        zA = Arrays.equals((short[]) obj2, (short[]) objInvoke);
                    } else if (obj2 instanceof int[]) {
                        t.c(objInvoke, "null cannot be cast to non-null type kotlin.IntArray");
                        zA = Arrays.equals((int[]) obj2, (int[]) objInvoke);
                    } else if (obj2 instanceof float[]) {
                        t.c(objInvoke, "null cannot be cast to non-null type kotlin.FloatArray");
                        zA = Arrays.equals((float[]) obj2, (float[]) objInvoke);
                    } else if (obj2 instanceof long[]) {
                        t.c(objInvoke, "null cannot be cast to non-null type kotlin.LongArray");
                        zA = Arrays.equals((long[]) obj2, (long[]) objInvoke);
                    } else if (obj2 instanceof double[]) {
                        t.c(objInvoke, "null cannot be cast to non-null type kotlin.DoubleArray");
                        zA = Arrays.equals((double[]) obj2, (double[]) objInvoke);
                    } else if (obj2 instanceof Object[]) {
                        t.c(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
                        zA = Arrays.equals((Object[]) obj2, (Object[]) objInvoke);
                    } else {
                        zA = t.a(obj2, objInvoke);
                    }
                    if (!zA) {
                        z10 = false;
                    }
                }
                z10 = true;
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int j(Map map) {
        int iHashCode;
        int iHashCode2 = 0;
        for (Map.Entry entry : (java.util.Set<Map.Entry>) map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof boolean[]) {
                iHashCode = Arrays.hashCode((boolean[]) value);
            } else if (value instanceof char[]) {
                iHashCode = Arrays.hashCode((char[]) value);
            } else if (value instanceof byte[]) {
                iHashCode = Arrays.hashCode((byte[]) value);
            } else if (value instanceof short[]) {
                iHashCode = Arrays.hashCode((short[]) value);
            } else if (value instanceof int[]) {
                iHashCode = Arrays.hashCode((int[]) value);
            } else if (value instanceof float[]) {
                iHashCode = Arrays.hashCode((float[]) value);
            } else if (value instanceof long[]) {
                iHashCode = Arrays.hashCode((long[]) value);
            } else if (value instanceof double[]) {
                iHashCode = Arrays.hashCode((double[]) value);
            } else {
                iHashCode = value instanceof Object[] ? Arrays.hashCode((Object[]) value) : value.hashCode();
            }
            iHashCode2 += iHashCode ^ (str.hashCode() * 127);
        }
        return iHashCode2;
    }

    private static final int k(y8.o oVar) {
        return ((Number) oVar.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressWarnings("unchecked")
    private static final <T extends Throwable> String l(Class cls, Map map) throws T {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('@');
        sb2.append(cls.getCanonicalName());
        try {
        f0.h0(map.entrySet(), sb2, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "(", (124 & 8) == 0 ? ")" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : e.f23153p);
        } catch (IOException failure) {
            throw (T) failure;
        }
        return sb2.toString();
    }

    /* R968 source projection of the package-visible DEX synthetic d accessor. */
    static String d(Class cls, Map map) {
        return l(cls, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence m(Map.Entry entry) {
        String string;
        t.e(entry, "entry");
        String str = (String) entry.getKey();
        Object value = entry.getValue();
        if (value instanceof boolean[]) {
            string = Arrays.toString((boolean[]) value);
            t.d(string, "toString(...)");
        } else if (value instanceof char[]) {
            string = Arrays.toString((char[]) value);
            t.d(string, "toString(...)");
        } else if (value instanceof byte[]) {
            string = Arrays.toString((byte[]) value);
            t.d(string, "toString(...)");
        } else if (value instanceof short[]) {
            string = Arrays.toString((short[]) value);
            t.d(string, "toString(...)");
        } else if (value instanceof int[]) {
            string = Arrays.toString((int[]) value);
            t.d(string, "toString(...)");
        } else if (value instanceof float[]) {
            string = Arrays.toString((float[]) value);
            t.d(string, "toString(...)");
        } else if (value instanceof long[]) {
            string = Arrays.toString((long[]) value);
            t.d(string, "toString(...)");
        } else if (value instanceof double[]) {
            string = Arrays.toString((double[]) value);
            t.d(string, "toString(...)");
        } else if (value instanceof Object[]) {
            string = Arrays.toString((Object[]) value);
            t.d(string, "toString(...)");
        } else {
            string = value.toString();
        }
        return str + '=' + string;
    }

    private static final String n(y8.o oVar) {
        return (String) oVar.getValue();
    }

    /* R967 B82 source projection of the DEX synthetic e accessor. */
    static Object e(Class cls, Map map, y8.o oVar, y8.o oVar2, List list, Object obj, Method method, Object[] objArr) {
        return o(cls, map, oVar, oVar2, list, obj, method, objArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    private static final Object o(Class cls, Map map, y8.o oVar, y8.o oVar2, List list, Object obj, Method method, Object[] objArr) {
        String name = method.getName();
        if (name != null) {
            int iHashCode = name.hashCode();
            if (iHashCode != -1776922004) {
                if (iHashCode != 147696667) {
                    if (iHashCode == 1444986633 && name.equals("annotationType")) {
                        return cls;
                    }
                } else if (name.equals("hashCode")) {
                    return Integer.valueOf(k(oVar2));
                }
            } else if (name.equals("toString")) {
                return n(oVar);
            }
        }
        if (t.a(name, "equals") && objArr != null && objArr.length == 1) {
            return Boolean.valueOf(f.<RuntimeException>i(cls, list, map, z8.n.p0(objArr)));
        }
        if (map.containsKey(name)) {
            return map.get(name);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Method is not supported: ");
        sb2.append(method);
        sb2.append(" (args: ");
        if (objArr == null) {
            objArr = new Object[0];
        }
        sb2.append(z8.n.B0(objArr));
        sb2.append(')');
        throw new i3(sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void p(int i10, String str, Class cls) {
        t9.c cVarB;
        String strB;
        if (t.a(cls, Class.class)) {
            cVarB = p0.b(t9.c.class);
        } else {
            cVarB = (cls.isArray() && t.a(cls.getComponentType(), Class.class)) ? p0.b(t9.c[].class) : k9.a.e(cls);
        }
        if (t.a(cVarB.b(), p0.b(Object[].class).b())) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(cVarB.b());
            sb2.append(Typography.less);
            Class<?> componentType = k9.a.b(cVarB).getComponentType();
            t.d(componentType, "getComponentType(...)");
            sb2.append(k9.a.e(componentType).b());
            sb2.append(Typography.greater);
            strB = sb2.toString();
        } else {
            strB = cVarB.b();
        }
        throw new IllegalArgumentException("Argument #" + i10 + ' ' + str + " is not of the required type " + strB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object q(Object obj, Class cls) {
        if (obj instanceof Class) {
            return null;
        }
        if (obj instanceof t9.c) {
            obj = k9.a.b((t9.c) obj);
        } else if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr instanceof Class[]) {
                return null;
            }
            if (objArr instanceof t9.c[]) {
                t.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.reflect.KClass<*>>");
                t9.c[] cVarArr = (t9.c[]) obj;
                ArrayList arrayList = new ArrayList(cVarArr.length);
                for (t9.c cVar : cVarArr) {
                    arrayList.add(k9.a.b(cVar));
                }
                obj = arrayList.toArray(new Class[0]);
            } else {
                obj = objArr;
            }
        }
        if (cls.isInstance(obj)) {
            return obj;
        }
        return null;
    }
}
