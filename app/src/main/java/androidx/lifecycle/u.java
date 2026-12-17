package androidx.lifecycle;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f5050a = new u();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f5051b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f5052c = new HashMap();

    private u() {
    }

    private final i a(Constructor constructor, Object obj) {
        try {
            Object objNewInstance = constructor.newInstance(obj);
            m9.t.b(objNewInstance);
            androidx.appcompat.app.g0.a(objNewInstance);
            return null;
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException(e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException(e12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Constructor b(Class cls) {
        try {
            Package r10 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = r10 != null ? r10.getName() : "";
            m9.t.b(name);
            if (name.length() != 0) {
                m9.t.b(canonicalName);
                canonicalName = canonicalName.substring(name.length() + 1);
                m9.t.d(canonicalName, "substring(...)");
            }
            m9.t.b(canonicalName);
            String strC = c(canonicalName);
            if (name.length() != 0) {
                strC = name + '.' + strC;
            }
            Class<?> cls2 = Class.forName(strC);
            m9.t.c(cls2, "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>");
            Constructor declaredConstructor = cls2.getDeclaredConstructor(cls);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static final String c(String str) {
        m9.t.e(str, "className");
        return lc.p.I(str, ".", "_", false, 4, null) + "_LifecycleAdapter";
    }

    private final int d(Class cls) {
        Map map = f5051b;
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int iG = g(cls);
        map.put(cls, Integer.valueOf(iG));
        return iG;
    }

    private final boolean e(Class cls) {
        return cls != null && o.class.isAssignableFrom(cls);
    }

    public static final n f(Object obj) {
        m9.t.e(obj, "object");
        boolean z10 = obj instanceof n;
        boolean z11 = obj instanceof f;
        if (z10 && z11) {
            return new g((f) obj, (n) obj);
        }
        if (z11) {
            return new g((f) obj, null);
        }
        if (z10) {
            return (n) obj;
        }
        Class<?> cls = obj.getClass();
        u uVar = f5050a;
        if (uVar.d(cls) != 2) {
            return new c0(obj);
        }
        Object obj2 = f5052c.get(cls);
        m9.t.b(obj2);
        List list = (List) obj2;
        if (list.size() == 1) {
            uVar.a((Constructor) list.get(0), obj);
            return new p0(null);
        }
        int size = list.size();
        i[] iVarArr = new i[size];
        for (int i10 = 0; i10 < size; i10++) {
            f5050a.a((Constructor) list.get(i10), obj);
            iVarArr[i10] = null;
        }
        return new d(iVarArr);
    }

    private final int g(Class cls) {
        ArrayList arrayList;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor constructorB = b(cls);
        if (constructorB != null) {
            f5052c.put(cls, z8.u.e(constructorB));
            return 2;
        }
        if (c.f4961c.d(cls)) {
            return 1;
        }
        Class superclass = cls.getSuperclass();
        if (e(superclass)) {
            m9.t.b(superclass);
            if (d(superclass) == 1) {
                return 1;
            }
            Object obj = f5052c.get(superclass);
            m9.t.b(obj);
            arrayList = new ArrayList((Collection) obj);
        } else {
            arrayList = null;
        }
        Iterator itA = m9.c.a(cls.getInterfaces());
        while (itA.hasNext()) {
            Class cls2 = (Class) itA.next();
            if (e(cls2)) {
                m9.t.b(cls2);
                if (d(cls2) == 1) {
                    return 1;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                Object obj2 = f5052c.get(cls2);
                m9.t.b(obj2);
                arrayList.addAll((Collection) obj2);
            }
        }
        if (arrayList == null) {
            return 1;
        }
        f5052c.put(cls, arrayList);
        return 2;
    }
}
