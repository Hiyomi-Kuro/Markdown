package g9;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import m9.t;
import z8.n;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: g9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class C0186a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0186a f10896a = new C0186a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Method f10897b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Method f10898c;

        static {
            Method method;
            Method method2;
            Method[] methods = Throwable.class.getMethods();
            t.b(methods);
            int length = methods.length;
            int i10 = 0;
            while (true) {
                method = null;
                if (i10 >= length) {
                    method2 = null;
                    break;
                }
                method2 = methods[i10];
                if (t.a(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    t.d(parameterTypes, "getParameterTypes(...)");
                    if (t.a(n.q0(parameterTypes), Throwable.class)) {
                        break;
                    }
                }
                i10++;
            }
            f10897b = method2;
            for (Method method3 : methods) {
                if (t.a(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
            }
            f10898c = method;
        }

        private C0186a() {
        }
    }

    public void a(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        t.e(th, "cause");
        t.e(th2, "exception");
        Method method = C0186a.f10897b;
        if (method != null) {
            method.invoke(th, th2);
        }
    }

    public q9.c b() {
        return new q9.b();
    }

    public List c(Throwable th) {
        Object objInvoke;
        List listD;
        t.e(th, "exception");
        Method method = C0186a.f10898c;
        return (method == null || (objInvoke = invokeUnchecked(method, th, null)) == null || (listD = n.d((Throwable[]) objInvoke)) == null) ? u.l() : listD;
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> Object invokeUnchecked(Method method, Object receiver, Object[] args) throws T {
        try {
            return method.invoke(receiver, args);
        } catch (IllegalAccessException | InvocationTargetException failure) {
            throw (T) failure;
        }
    }
}
