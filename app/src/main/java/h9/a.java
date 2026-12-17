package h9;

import java.lang.reflect.InvocationTargetException;
import java.util.List;
import m9.t;
import z8.n;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends g9.a {

    /* JADX INFO: renamed from: h9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class C0207a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0207a f11643a = new C0207a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Integer f11644b;

        static {
            Integer num = null;
            Integer num2 = null;
            try {
                Object obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
                num = obj instanceof Integer ? (Integer) obj : null;
            } catch (Throwable unused) {
            }
            if (num != null && num.intValue() > 0) {
                num2 = num;
            }
            f11644b = num2;
        }

        private C0207a() {
        }
    }

    private final boolean d(int i10) {
        Integer num = C0207a.f11644b;
        return num == null || num.intValue() >= i10;
    }

    @Override // g9.a
    public void a(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        t.e(th, "cause");
        t.e(th2, "exception");
        if (d(19)) {
            th.addSuppressed(th2);
        } else {
            super.a(th, th2);
        }
    }

    @Override // g9.a
    public List c(Throwable th) {
        t.e(th, "exception");
        if (!d(19)) {
            return super.c(th);
        }
        Throwable[] suppressed = th.getSuppressed();
        t.d(suppressed, "getSuppressed(...)");
        return n.d(suppressed);
    }
}
