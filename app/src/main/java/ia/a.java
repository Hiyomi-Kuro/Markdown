package ia;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f11955a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static C0212a f11956b;

    /* JADX INFO: renamed from: ia.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0212a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f11957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f11958b;

        public C0212a(Method method, Method method2) {
            this.f11957a = method;
            this.f11958b = method2;
        }

        public final Method a() {
            return this.f11958b;
        }

        public final Method b() {
            return this.f11957a;
        }
    }

    private a() {
    }

    private final C0212a a(Object obj) {
        Class<?> cls = obj.getClass();
        try {
            return new C0212a(cls.getMethod("getType", null), cls.getMethod("getAccessor", null));
        } catch (NoSuchMethodException unused) {
            return new C0212a(null, null);
        }
    }

    private final C0212a b(Object obj) {
        C0212a c0212a = f11956b;
        if (c0212a != null) {
            return c0212a;
        }
        C0212a c0212aA = a(obj);
        f11956b = c0212aA;
        return c0212aA;
    }

    public final Method c(Object obj) throws IllegalAccessException, InvocationTargetException {
        m9.t.e(obj, "recordComponent");
        Method methodA = b(obj).a();
        if (methodA == null) {
            return null;
        }
        Object objInvoke = methodA.invoke(obj, null);
        m9.t.c(objInvoke, "null cannot be cast to non-null type java.lang.reflect.Method");
        return (Method) objInvoke;
    }

    public final Class d(Object obj) throws IllegalAccessException, InvocationTargetException {
        m9.t.e(obj, "recordComponent");
        Method methodB = b(obj).b();
        if (methodB == null) {
            return null;
        }
        Object objInvoke = methodB.invoke(obj, null);
        m9.t.c(objInvoke, "null cannot be cast to non-null type java.lang.Class<*>");
        return (Class) objInvoke;
    }
}
