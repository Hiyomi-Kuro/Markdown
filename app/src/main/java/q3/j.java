package q3;

import android.app.AppOpsManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f16795c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Set f16796d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Object f16797e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f16798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final NotificationManager f16799b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a {
        static boolean a(NotificationManager notificationManager) {
            return notificationManager.areNotificationsEnabled();
        }
    }

    private j(Context context) {
        this.f16798a = context;
        this.f16799b = (NotificationManager) context.getSystemService("notification");
    }

    public static j b(Context context) {
        return new j(context);
    }

    public boolean a() {
        if (Build.VERSION.SDK_INT >= 24) {
            return a.a(this.f16799b);
        }
        AppOpsManager appOpsManager = (AppOpsManager) this.f16798a.getSystemService("appops");
        ApplicationInfo applicationInfo = this.f16798a.getApplicationInfo();
        String packageName = this.f16798a.getApplicationContext().getPackageName();
        int i10 = applicationInfo.uid;
        try {
            Class<?> cls = Class.forName(AppOpsManager.class.getName());
            Class<?> cls2 = Integer.TYPE;
            Method method = cls.getMethod("checkOpNoThrow", cls2, cls2, String.class);
            Integer num = (Integer) cls.getDeclaredField("OP_POST_NOTIFICATION").get(Integer.class);
            num.intValue();
            return ((Integer) method.invoke(appOpsManager, num, Integer.valueOf(i10), packageName)).intValue() == 0;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException | NoSuchMethodException | RuntimeException | InvocationTargetException unused) {
            return true;
        }
    }
}
