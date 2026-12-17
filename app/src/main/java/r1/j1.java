package r1;

import android.graphics.Canvas;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j1 f17158a = new j1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Method f17159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Method f17160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f17161d;

    private j1() {
    }

    public final void a(Canvas canvas, boolean z10) {
        Method method;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            m1.f17172a.a(canvas, z10);
            return;
        }
        if (!f17161d) {
            try {
                if (i10 == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    f17159b = (Method) declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    f17160c = (Method) declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    f17159b = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    f17160c = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method2 = f17159b;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = f17160c;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            f17161d = true;
        }
        if (z10) {
            try {
                Method method4 = f17159b;
                if (method4 != null) {
                    m9.t.b(method4);
                    method4.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z10 || (method = f17160c) == null) {
            return;
        }
        m9.t.b(method);
        try {
            method.invoke(canvas, null);
        } catch (IllegalAccessException | InvocationTargetException unused3) {
            return;
        }
    }
}
