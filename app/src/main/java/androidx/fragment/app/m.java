package androidx.fragment.app;

import p.e1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final e1 f4491a = new e1();

    static boolean b(ClassLoader classLoader, String str) {
        try {
            return androidx.fragment.app.i.class.isAssignableFrom(c(classLoader, str));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private static Class c(ClassLoader classLoader, String str) throws ClassNotFoundException {
        e1 e1Var = f4491a;
        e1 e1Var2 = (e1) e1Var.get(classLoader);
        if (e1Var2 == null) {
            e1Var2 = new e1();
            e1Var.put(classLoader, e1Var2);
        }
        Class cls = (Class) e1Var2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        e1Var2.put(str, cls2);
        return cls2;
    }

    public static Class d(ClassLoader classLoader, String str) {
        try {
            return c(classLoader, str);
        } catch (ClassCastException e10) {
            throw new androidx.fragment.app.i.l("Unable to instantiate fragment " + str + ": make sure class is a valid subclass of Fragment", e10);
        } catch (ClassNotFoundException e11) {
            throw new androidx.fragment.app.i.l("Unable to instantiate fragment " + str + ": make sure class name exists", e11);
        }
    }

    public abstract androidx.fragment.app.i a(ClassLoader classLoader, String str);
}
