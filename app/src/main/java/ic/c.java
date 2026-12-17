package ic;

import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static final boolean a(Throwable th) {
        t.e(th, "<this>");
        Class<?> superclass = th.getClass();
        while (!t.a(superclass.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                return false;
            }
        }
        return true;
    }

    public static final <T extends Throwable> RuntimeException b(Throwable th) throws T {
        t.e(th, "e");
        throw (T) th;
    }
}
