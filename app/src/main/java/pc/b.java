package pc;

import android.os.Build;
import c9.i;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import oc.g0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends c9.a implements g0 {
    private volatile Object _preHandler;

    public b() {
        super(g0.f14978j);
        this._preHandler = this;
    }

    private final Method a0() {
        Object obj = this._preHandler;
        if (obj != this) {
            return (Method) obj;
        }
        Method method = null;
        try {
            Method declaredMethod = Thread.class.getDeclaredMethod("getUncaughtExceptionPreHandler", null);
            if (Modifier.isPublic(declaredMethod.getModifiers()) && Modifier.isStatic(declaredMethod.getModifiers())) {
                method = declaredMethod;
            }
        } catch (Throwable unused) {
        }
        this._preHandler = method;
        return method;
    }

    @Override // oc.g0
    public void P(i iVar, Throwable th) {
        int i10 = Build.VERSION.SDK_INT;
        if (26 > i10 || i10 >= 28) {
            return;
        }
        Method methodA0 = a0();
        Object objInvoke;
        try { objInvoke = methodA0 != null ? methodA0.invoke(null, null) : null; }
        catch (ReflectiveOperationException failure) { throw y8.y.nativeRethrow(failure); }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = objInvoke instanceof Thread.UncaughtExceptionHandler ? (Thread.UncaughtExceptionHandler) objInvoke : null;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th);
        }
    }
}
