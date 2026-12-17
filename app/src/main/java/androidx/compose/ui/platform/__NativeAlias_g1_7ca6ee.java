package androidx.compose.ui.platform;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Display;
import android.view.DisplayCutout;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class __NativeAlias_g1_7ca6ee {
    public static final DisplayCutout a(Display display) {
        return f(display);
    }

    public static final int b(Context context) {
        return g(context);
    }

    public static final void c(Activity activity, Rect rect) {
        h(activity, rect);
    }

    public static final long d(AndroidComposeView androidComposeView) {
        Context context = androidComposeView.getContext();
        Activity activityE = e(context);
        if (activityE != null) {
            Rect rectA = __NativeAlias_l1_7ca6ee.f2969a.a().a(activityE);
            return f3.t.c((4294967295L & ((long) rectA.height())) | (((long) rectA.width()) << 32));
        }
        Configuration configuration = context.getResources().getConfiguration();
        float f10 = context.getResources().getDisplayMetrics().density;
        return f3.t.c((4294967295L & ((long) Math.round(configuration.screenHeightDp * f10))) | (((long) Math.round(configuration.screenWidthDp * f10)) << 32));
    }

    private static final Activity e(Context context) {
        while (!(context instanceof Activity)) {
            if (!(context instanceof ContextWrapper)) {
                return null;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return (Activity) context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressWarnings("unchecked")
    private static final <T extends Throwable> DisplayCutout f(Display display) throws T {
        try {
            Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(null);
            constructor.setAccessible(true);
            Object objNewInstance = constructor.newInstance(null);
            Method declaredMethod = display.getClass().getDeclaredMethod("getDisplayInfo", objNewInstance.getClass());
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(display, objNewInstance);
            Field declaredField = objNewInstance.getClass().getDeclaredField("displayCutout");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(objNewInstance);
            if (e1.a(obj)) {
                return f1.a(obj);
            }
        } catch (Exception e10) {
            if (!(e10 instanceof ClassNotFoundException) && !(e10 instanceof NoSuchMethodException) && !(e10 instanceof NoSuchFieldException) && !(e10 instanceof IllegalAccessException) && !(e10 instanceof InvocationTargetException) && !(e10 instanceof InstantiationException)) {
                throw (T) e10;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    private static final int g(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    private static final void h(Activity activity, Rect rect) {
        activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
    }
}
