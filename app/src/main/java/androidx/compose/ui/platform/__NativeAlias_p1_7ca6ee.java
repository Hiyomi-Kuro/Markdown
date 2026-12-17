package androidx.compose.ui.platform;

import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.Rect;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class __NativeAlias_p1_7ca6ee implements __NativeAlias_l1_7ca6ee {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final __NativeAlias_p1_7ca6ee f3023b = new __NativeAlias_p1_7ca6ee();

    private __NativeAlias_p1_7ca6ee() {
    }

    @Override // androidx.compose.ui.platform.l1
    public Rect a(Activity activity) {
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            Object objInvoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
            m9.t.c(objInvoke, "null cannot be cast to non-null type android.graphics.Rect");
            return new Rect((Rect) objInvoke);
        } catch (Exception e10) {
            if ((e10 instanceof NoSuchFieldException) || (e10 instanceof NoSuchMethodException) || (e10 instanceof IllegalAccessException) || (e10 instanceof InvocationTargetException)) {
                return o1.f3016b.a(activity);
            }
            throw o1.sneakyThrow(e10);
        }
    }
}
