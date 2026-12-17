package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List f5012a = z8.u.o(Application.class, f0.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List f5013b = z8.u.e(f0.class);

    public static final List a() {
        return f5012a;
    }

    public static final List b() {
        return f5013b;
    }

    public static final Constructor c(Class cls, List list) {
        m9.t.e(cls, "modelClass");
        m9.t.e(list, "signature");
        Iterator itA = m9.c.a(cls.getConstructors());
        while (itA.hasNext()) {
            Constructor constructor = (Constructor) itA.next();
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            m9.t.d(parameterTypes, "getParameterTypes(...)");
            List listB0 = z8.n.B0(parameterTypes);
            if (m9.t.a(list, listB0)) {
                m9.t.c(constructor, "null cannot be cast to non-null type java.lang.reflect.Constructor<T of androidx.lifecycle.SavedStateViewModelFactory_androidKt.findMatchingConstructor>");
                return constructor;
            }
            if (list.size() == listB0.size() && listB0.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final q0 d(Class cls, Constructor constructor, Object... objArr) {
        m9.t.e(cls, "modelClass");
        m9.t.e(constructor, "constructor");
        m9.t.e(objArr, "params");
        try {
            return (q0) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Failed to access " + cls, e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e12.getCause());
        }
    }
}
