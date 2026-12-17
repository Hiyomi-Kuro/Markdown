package ha;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f11663a = new m();

    private m() {
    }

    public final String a(Constructor constructor) {
        t.e(constructor, "constructor");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("(");
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        t.d(parameterTypes, "getParameterTypes(...)");
        for (Class<?> cls : parameterTypes) {
            t.b(cls);
            sb2.append(ia.f.f(cls));
        }
        sb2.append(")V");
        String string = sb2.toString();
        t.d(string, "toString(...)");
        return string;
    }

    public final String b(Field field) {
        t.e(field, "field");
        Class<?> type = field.getType();
        t.d(type, "getType(...)");
        return ia.f.f(type);
    }

    public final String c(Method method) {
        t.e(method, "method");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("(");
        Class<?>[] parameterTypes = method.getParameterTypes();
        t.d(parameterTypes, "getParameterTypes(...)");
        for (Class<?> cls : parameterTypes) {
            t.b(cls);
            sb2.append(ia.f.f(cls));
        }
        sb2.append(")");
        Class<?> returnType = method.getReturnType();
        t.d(returnType, "getReturnType(...)");
        sb2.append(ia.f.f(returnType));
        String string = sb2.toString();
        t.d(string, "toString(...)");
        return string;
    }
}
