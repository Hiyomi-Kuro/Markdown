package ia;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f11959a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f11960b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f11961a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f11962b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Method f11963c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Method f11964d;

        public a(Method method, Method method2, Method method3, Method method4) {
            this.f11961a = method;
            this.f11962b = method2;
            this.f11963c = method3;
            this.f11964d = method4;
        }

        public final Method a() {
            return this.f11962b;
        }

        public final Method b() {
            return this.f11964d;
        }

        public final Method c() {
            return this.f11963c;
        }

        public final Method d() {
            return this.f11961a;
        }
    }

    private b() {
    }

    private final a a() {
        try {
            return new a(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null));
        } catch (NoSuchMethodException unused) {
            return new a(null, null, null, null);
        }
    }

    private final a b() {
        a aVar = f11960b;
        if (aVar != null) {
            return aVar;
        }
        a aVarA = a();
        f11960b = aVarA;
        return aVarA;
    }

    public final Class[] c(Class cls) throws IllegalAccessException, InvocationTargetException {
        m9.t.e(cls, "clazz");
        Method methodA = b().a();
        if (methodA == null) {
            return null;
        }
        Object objInvoke = methodA.invoke(cls, null);
        m9.t.c(objInvoke, "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>");
        return (Class[]) objInvoke;
    }

    @SuppressWarnings("unchecked")
    public final <T extends Throwable> Object[] d(Class cls) throws T {
        m9.t.e(cls, "clazz");
        Method methodB = b().b();
        if (methodB == null) {
            return null;
        }
        Object result;
        try {
            result = methodB.invoke(cls, null);
        } catch (IllegalAccessException | InvocationTargetException failure) {
            throw (T) failure;
        }
        return (Object[]) result;
    }

    public final Boolean e(Class cls) throws IllegalAccessException, InvocationTargetException {
        m9.t.e(cls, "clazz");
        Method methodC = b().c();
        if (methodC == null) {
            return null;
        }
        Object objInvoke = methodC.invoke(cls, null);
        m9.t.c(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
        return (Boolean) objInvoke;
    }

    public final Boolean f(Class cls) throws IllegalAccessException, InvocationTargetException {
        m9.t.e(cls, "clazz");
        Method methodD = b().d();
        if (methodD == null) {
            return null;
        }
        Object objInvoke = methodD.invoke(cls, null);
        m9.t.c(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
        return (Boolean) objInvoke;
    }
}
