package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_m_228b86 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final __NativeAlias_m_228b86 f5005a = new __NativeAlias_m_228b86();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f5006b = new AtomicBoolean(false);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends h {
        @Override // androidx.lifecycle.h, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            m9.t.e(activity, "activity");
            d0.INSTANCE.c(activity);
        }
    }

    private __NativeAlias_m_228b86() {
    }

    public static final void a(Context context) {
        m9.t.e(context, "context");
        if (f5006b.getAndSet(true)) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        m9.t.c(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new a());
    }
}
