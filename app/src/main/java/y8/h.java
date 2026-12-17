package y8;

import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static void a(Throwable th, Throwable th2) {
        m9.t.e(th, "<this>");
        m9.t.e(th2, "exception");
        if (th != th2) {
            try {
                g9.b.f10899a.a(th, th2);
            } catch (IllegalAccessException | InvocationTargetException failure) {
                throw throwUnchecked(failure);
            }
        }
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable failure) throws T {
        throw (T) failure;
    }

    public static List b(Throwable th) {
        m9.t.e(th, "<this>");
        return g9.b.f10899a.c(th);
    }
}
