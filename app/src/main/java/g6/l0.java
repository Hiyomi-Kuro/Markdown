package g6;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Field f10827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f10828b;

    l0() {
    }

    public abstract void a(View view);

    public abstract float b(View view);

    public abstract void c(View view);

    public abstract void d(View view, int i10, int i11, int i12, int i13);

    public abstract void e(View view, float f10);

    public void f(View view, int i10) {
        if (!f10828b) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                f10827a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtilsBase", "fetchViewFlagsField: ");
            }
            f10828b = true;
        }
        Field field = f10827a;
        if (field != null) {
            try {
                f10827a.setInt(view, i10 | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    public abstract void g(View view, Matrix matrix);

    public abstract void h(View view, Matrix matrix);
}
