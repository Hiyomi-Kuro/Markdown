package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b0 implements p {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final b f4949x = new b(null);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final b0 f4950y = new b0();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f4951p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f4952q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Handler f4955t;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f4953r = true;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f4954s = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final q f4956u = new q(this);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Runnable f4957v = new Runnable() { // from class: androidx.lifecycle.a0
        @Override // java.lang.Runnable
        public final void run() {
            b0.j(b0.this);
        }
    };

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final d0.a f4958w = new d(this);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f4959a = new a();

        private a() {
        }

        public static final void a(Activity activity, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
            m9.t.e(activity, "activity");
            m9.t.e(activityLifecycleCallbacks, "callback");
            activity.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {
        public /* synthetic */ b(m9.k kVar) {
            this();
        }

        public final p a() {
            return b0.f4950y;
        }

        public final void b(Context context) {
            m9.t.e(context, "context");
            b0.f4950y.i(context);
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c extends h {

        /* JADX INFO: renamed from: this$0, reason: collision with root package name */
        final /* synthetic */ b0 this$0;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a extends h {
            final /* synthetic */ b0 this$0;

            a(b0 b0Var) {
                this.this$0 = b0Var;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostResumed(Activity activity) {
                m9.t.e(activity, "activity");
                this.this$0.f();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostStarted(Activity activity) {
                m9.t.e(activity, "activity");
                this.this$0.g();
            }
        }

        c(b0 b0Var) {
            this.this$0 = b0Var;
        }

        @Override // androidx.lifecycle.h, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            m9.t.e(activity, "activity");
            if (Build.VERSION.SDK_INT < 29) {
                d0.INSTANCE.b(activity).e(this.this$0.f4958w);
            }
        }

        @Override // androidx.lifecycle.h, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            m9.t.e(activity, "activity");
            this.this$0.e();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(Activity activity, Bundle bundle) {
            m9.t.e(activity, "activity");
            b0.a.a(activity, new b0.c.a(this.this$0));
        }

        @Override // androidx.lifecycle.h, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            m9.t.e(activity, "activity");
            this.this$0.h();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d implements d0.a {
        final /* synthetic */ b0 a;

        d(b0 b0Var) {
            this.a = b0Var;
        }

        @Override // androidx.lifecycle.d0.a
        public void a() {
            this.a.f();
        }

        @Override // androidx.lifecycle.d0.a
        public void b() {
            this.a.g();
        }

        @Override // androidx.lifecycle.d0.a
        public void onCreate() {
        }
    }

    private b0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(b0 b0Var) {
        b0Var.k();
        b0Var.l();
    }

    public final void e() {
        int i10 = this.f4952q - 1;
        this.f4952q = i10;
        if (i10 == 0) {
            Handler handler = this.f4955t;
            m9.t.b(handler);
            handler.postDelayed(this.f4957v, 700L);
        }
    }

    public final void f() {
        int i10 = this.f4952q + 1;
        this.f4952q = i10;
        if (i10 == 1) {
            if (this.f4953r) {
                this.f4956u.h(l.a.ON_RESUME);
                this.f4953r = false;
            } else {
                Handler handler = this.f4955t;
                m9.t.b(handler);
                handler.removeCallbacks(this.f4957v);
            }
        }
    }

    public final void g() {
        int i10 = this.f4951p + 1;
        this.f4951p = i10;
        if (i10 == 1 && this.f4954s) {
            this.f4956u.h(l.a.ON_START);
            this.f4954s = false;
        }
    }

    public final void h() {
        this.f4951p--;
        l();
    }

    public final void i(Context context) {
        m9.t.e(context, "context");
        this.f4955t = new Handler();
        this.f4956u.h(l.a.ON_CREATE);
        Context applicationContext = context.getApplicationContext();
        m9.t.c(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new c(this));
    }

    public final void k() {
        if (this.f4952q == 0) {
            this.f4953r = true;
            this.f4956u.h(l.a.ON_PAUSE);
        }
    }

    public final void l() {
        if (this.f4951p == 0 && this.f4953r) {
            this.f4956u.h(l.a.ON_STOP);
            this.f4954s = true;
        }
    }

    @Override // androidx.lifecycle.p
    public l w() {
        return this.f4956u;
    }
}
