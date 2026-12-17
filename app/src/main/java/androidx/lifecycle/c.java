package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static c f4961c = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f4962a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f4963b = new HashMap();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map f4964a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Map f4965b;

        a(Map map) {
            this.f4965b = map;
            for (Object entryObject : map.entrySet()) {
                Map.Entry entry = (Map.Entry) entryObject;
                l.a aVar = (l.a) entry.getValue();
                List arrayList = (List) this.f4964a.get(aVar);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.f4964a.put(aVar, arrayList);
                }
                arrayList.add((b) entry.getKey());
            }
        }

        private static void b(List list, p pVar, l.a aVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((b) list.get(size)).a(pVar, aVar, obj);
                }
            }
        }

        void a(p pVar, l.a aVar, Object obj) {
            b((List) this.f4964a.get(aVar), pVar, aVar, obj);
            b((List) this.f4964a.get(l.a.ON_ANY), pVar, aVar, obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f4966a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Method f4967b;

        b(int i10, Method method) {
            this.f4966a = i10;
            this.f4967b = method;
            method.setAccessible(true);
        }

        void a(p pVar, l.a aVar, Object obj) {
            try {
                int i10 = this.f4966a;
                if (i10 == 0) {
                    this.f4967b.invoke(obj, null);
                } else if (i10 == 1) {
                    this.f4967b.invoke(obj, pVar);
                } else {
                    if (i10 != 2) {
                        return;
                    }
                    this.f4967b.invoke(obj, pVar, aVar);
                }
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(e10);
            } catch (InvocationTargetException e11) {
                throw new RuntimeException("Failed to call observer method", e11.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f4966a == bVar.f4966a && this.f4967b.getName().equals(bVar.f4967b.getName());
        }

        public int hashCode() {
            return (this.f4966a * 31) + this.f4967b.getName().hashCode();
        }
    }

    c() {
    }

    private a a(Class cls, Method[] methodArr) {
        int i10;
        a aVarC;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (aVarC = c(superclass)) != null) {
            map.putAll(aVarC.f4965b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Object entryObject : c(cls2).f4965b.entrySet()) {
                Map.Entry entry = (Map.Entry) entryObject;
                e(map, (b) entry.getKey(), (l.a) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = b(cls);
        }
        boolean z10 = false;
        for (Method method : methodArr) {
            z zVar = (z) method.getAnnotation(z.class);
            if (zVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i10 = 0;
                } else {
                    if (!p.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i10 = 1;
                }
                l.a aVarValue = zVar.value();
                if (parameterTypes.length > 1) {
                    if (!l.a.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (aVarValue != l.a.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i10 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                e(map, new b(i10, method), aVarValue, cls);
                z10 = true;
            }
        }
        a aVar = new a(map);
        this.f4962a.put(cls, aVar);
        this.f4963b.put(cls, Boolean.valueOf(z10));
        return aVar;
    }

    private Method[] b(Class cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e10) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e10);
        }
    }

    private void e(Map map, b bVar, l.a aVar, Class cls) {
        l.a aVar2 = (l.a) map.get(bVar);
        if (aVar2 == null || aVar == aVar2) {
            if (aVar2 == null) {
                map.put(bVar, aVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + bVar.f4967b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aVar2 + ", new value " + aVar);
    }

    a c(Class cls) {
        a aVar = (a) this.f4962a.get(cls);
        return aVar != null ? aVar : a(cls, null);
    }

    boolean d(Class cls) {
        Boolean bool = (Boolean) this.f4963b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] methodArrB = b(cls);
        for (Method method : methodArrB) {
            if (((z) method.getAnnotation(z.class)) != null) {
                a(cls, methodArrB);
                return true;
            }
        }
        this.f4963b.put(cls, Boolean.FALSE);
        return false;
    }
}
