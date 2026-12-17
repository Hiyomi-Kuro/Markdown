package pc;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;
import m9.t;
import y8.x;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f16580a;
    private static volatile Choreographer choreographer;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object objB;
        try {
            x.a aVar = x.f23732q;
            objB = x.b(new d(a(Looper.getMainLooper(), true), null, 2, null));
        } catch (Throwable th) {
            x.a aVar2 = x.f23732q;
            objB = x.b(y.a(th));
        }
        f16580a = (e) (x.g(objB) ? null : objB);
    }

    @SuppressWarnings("unchecked")
    public static final <T extends Throwable> Handler a(Looper looper, boolean z10) throws T {
        if (!z10) {
            return new Handler(looper);
        }
        if (Build.VERSION.SDK_INT < 28) {
            try {
                return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
            } catch (NoSuchMethodException unused) {
                return new Handler(looper);
            } catch (InstantiationException | IllegalAccessException | InvocationTargetException failure) {
                throw (T) failure;
            }
        }
        try {
            Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
            t.c(objInvoke, "null cannot be cast to non-null type android.os.Handler");
            return (Handler) objInvoke;
        } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException failure) {
            throw (T) failure;
        }
    }

    public static final e b(Handler handler, String str) {
        return new d(handler, str);
    }
}
