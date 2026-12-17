package q3;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final Class f16772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final Field f16773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final Field f16774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final Method f16775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final Method f16776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected static final Method f16777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Handler f16778g = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ C0314d f16779p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Object f16780q;

        a(C0314d c0314d, Object obj) {
            this.f16779p = c0314d;
            this.f16780q = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f16779p.f16785a = this.f16780q;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Application f16781p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ C0314d f16782q;

        b(Application application, C0314d c0314d) {
            this.f16781p = application;
            this.f16782q = c0314d;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f16781p.unregisterActivityLifecycleCallbacks(this.f16782q);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class c implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Object f16783p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Object f16784q;

        c(Object obj, Object obj2) {
            this.f16783p = obj;
            this.f16784q = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Method method = d.f16775d;
                if (method != null) {
                    method.invoke(this.f16783p, this.f16784q, Boolean.FALSE, "AppCompat recreation");
                } else {
                    d.f16776e.invoke(this.f16783p, this.f16784q, Boolean.FALSE);
                }
            } catch (RuntimeException e10) {
                if (e10.getClass() == RuntimeException.class && e10.getMessage() != null && e10.getMessage().startsWith("Unable to stop")) {
                    throw e10;
                }
            } catch (Throwable th) {
                Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
            }
        }
    }

    /* JADX INFO: renamed from: q3.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class C0314d implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f16785a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Activity f16786b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f16787c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f16788d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f16789e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f16790f = false;

        C0314d(Activity activity) {
            this.f16786b = activity;
            this.f16787c = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f16786b == activity) {
                this.f16786b = null;
                this.f16789e = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.f16789e || this.f16790f || this.f16788d || !d.h(this.f16785a, this.f16787c, activity)) {
                return;
            }
            this.f16790f = true;
            this.f16785a = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f16786b == activity) {
                this.f16788d = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    static {
        Class clsA = a();
        f16772a = clsA;
        f16773b = b();
        f16774c = f();
        f16775d = d(clsA);
        f16776e = c(clsA);
        f16777f = e(clsA);
    }

    private static Class a() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Field b() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method c(Class cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method d(Class cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method e(Class cls) {
        if (g() && cls != null) {
            try {
                Class<?> cls2 = Boolean.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, cls2, Configuration.class, Configuration.class, cls2, cls2);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private static Field f() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean g() {
        int i10 = Build.VERSION.SDK_INT;
        return i10 == 26 || i10 == 27;
    }

    protected static boolean h(Object obj, int i10, Activity activity) {
        try {
            Object obj2 = f16774c.get(activity);
            if (obj2 == obj && activity.hashCode() == i10) {
                f16778g.postAtFrontOfQueue(new c(f16773b.get(activity), obj2));
                return true;
            }
            return false;
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
            return false;
        }
    }

    static boolean i(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if (g() && f16777f == null) {
            return false;
        }
        if (f16776e == null && f16775d == null) {
            return false;
        }
        try {
            Object obj2 = f16774c.get(activity);
            if (obj2 == null || (obj = f16773b.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            C0314d c0314d = new C0314d(activity);
            application.registerActivityLifecycleCallbacks(c0314d);
            f16778g.post(new a(c0314d, obj2));
            try {
                if (g()) {
                    Method method = f16777f;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                return true;
            } finally {
                f16778g.post(new b(application, c0314d));
            }
        } catch (Throwable unused) {
            return false;
        }
    }
}
