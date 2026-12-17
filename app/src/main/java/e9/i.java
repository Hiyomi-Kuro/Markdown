package e9;

import java.lang.reflect.Method;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f9695a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f9696b = new a(null, null, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f9697c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Method f9698a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f9699b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Method f9700c;

        public a(Method method, Method method2, Method method3) {
            this.f9698a = method;
            this.f9699b = method2;
            this.f9700c = method3;
        }
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> Object invokeUnchecked(Method method, Object receiver, Object[] args) throws T {
        try {
            return method.invoke(receiver, args);
        } catch (IllegalAccessException | java.lang.reflect.InvocationTargetException failure) {
            throw (T) failure;
        }
    }

    private i() {
    }

    private final a a(e9.a aVar) {
        try {
            a aVar2 = new a(Class.class.getDeclaredMethod("getModule", null), aVar.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), aVar.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
            f9697c = aVar2;
            return aVar2;
        } catch (Exception unused) {
            a aVar3 = f9696b;
            f9697c = aVar3;
            return aVar3;
        }
    }

    public final String b(e9.a aVar) {
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        t.e(aVar, "continuation");
        a aVarA = f9697c;
        if (aVarA == null) {
            aVarA = a(aVar);
        }
        if (aVarA != f9696b && (method = aVarA.f9698a) != null && (objInvoke = invokeUnchecked(method, aVar.getClass(), null)) != null && (method2 = aVarA.f9699b) != null && (objInvoke2 = invokeUnchecked(method2, objInvoke, null)) != null) {
            Method method3 = aVarA.f9700c;
            Object objInvoke3 = method3 != null ? invokeUnchecked(method3, objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                return (String) objInvoke3;
            }
        }
        return null;
    }
}
