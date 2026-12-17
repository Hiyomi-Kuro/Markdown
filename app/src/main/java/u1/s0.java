package u1;

import android.os.Build;
import android.view.Surface;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s0 f20106a = new s0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Method f20107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f20108c;

    private s0() {
    }

    private final Method b() {
        Method method;
        synchronized (this) {
            method = null;
            try {
                Method method2 = f20107b;
                if (f20108c) {
                    method = method2;
                } else {
                    f20108c = true;
                    Method declaredMethod = Surface.class.getDeclaredMethod("lockHardwareCanvas", null);
                    declaredMethod.setAccessible(true);
                    f20107b = declaredMethod;
                    method = declaredMethod;
                }
            } catch (Throwable unused) {
                f20107b = null;
            }
        }
        return method;
    }

    public final boolean a() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 23) {
            return true;
        }
        return i10 == 22 && b() != null;
    }
}
