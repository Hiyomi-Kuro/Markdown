package w9;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w3 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence a(Class cls) {
        m9.t.b(cls);
        return ia.f.f(cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String d(Method method) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(method.getName());
        Class<?>[] parameterTypes = method.getParameterTypes();
        m9.t.d(parameterTypes, "getParameterTypes(...)");
        sb2.append(z8.n.j0(parameterTypes, "", "(", ")", 0, null, v3.f22345p, 24, null));
        Class<?> returnType = method.getReturnType();
        m9.t.d(returnType, "getReturnType(...)");
        sb2.append(ia.f.f(returnType));
        return sb2.toString();
    }
}
