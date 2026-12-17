package ia;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f11966a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f11967b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f11968a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f11969b;

        public a(Method method, Method method2) {
            this.f11968a = method;
            this.f11969b = method2;
        }

        public final Method a() {
            return this.f11969b;
        }

        public final Method b() {
            return this.f11968a;
        }
    }

    private c() {
    }

    @SuppressWarnings("unchecked")
    public final <T extends Throwable> a a(Member member) throws T {
        m9.t.e(member, "member");
        Class<?> cls = member.getClass();
        Method parametersMethod;
        try {
            parametersMethod = cls.getMethod("getParameters", null);
        } catch (NoSuchMethodException unused) {
            return new a(null, null);
        }
        Class<?> parameterClass;
        try {
            parameterClass = f.j(cls).loadClass("java.lang.reflect.Parameter");
        } catch (ClassNotFoundException failure) {
            throw (T) failure;
        }
        Method nameMethod;
        try {
            nameMethod = parameterClass.getMethod("getName", null);
        } catch (NoSuchMethodException failure) {
            throw (T) failure;
        }
        return new a(parametersMethod, nameMethod);
    }

    public final List b(Member member) throws IllegalAccessException, InvocationTargetException {
        Method methodA;
        m9.t.e(member, "member");
        a aVarA = f11967b;
        if (aVarA == null) {
            synchronized (this) {
                aVarA = f11967b;
                if (aVarA == null) {
                    aVarA = f11966a.a(member);
                    f11967b = aVarA;
                }
            }
        }
        Method methodB = aVarA.b();
        if (methodB == null || (methodA = aVarA.a()) == null) {
            return null;
        }
        Object objInvoke = methodB.invoke(member, null);
        m9.t.c(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
        Object[] objArr = (Object[]) objInvoke;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            Object objInvoke2 = methodA.invoke(obj, null);
            m9.t.c(objInvoke2, "null cannot be cast to non-null type kotlin.String");
            arrayList.add((String) objInvoke2);
        }
        return arrayList;
    }
}
