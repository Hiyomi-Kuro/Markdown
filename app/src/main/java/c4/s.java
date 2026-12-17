package c4;

import android.R;
import android.app.Activity;
import android.content.res.Resources;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.window.SplashScreenView;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f7053a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Activity f7054a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final y8.o f7055b;

        /* JADX INFO: renamed from: c4.s$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0115a extends m9.v implements l9.a {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ a f7056c;
            C0115a(a aVar) {
                super(0);
                this.f7056c = aVar;
            }

            @Override // l9.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ViewGroup b() {
                View viewInflate = View.inflate(this.f7056c.b(), f.f7026a, null);
                if (viewInflate != null) {
                    return (ViewGroup) viewInflate;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
            }
        }

        public a(Activity activity) {
            m9.t.e(activity, "activity");
            this.f7054a = activity;
            this.f7055b = y8.p.a(new C0115a(this));
        }

        private final ViewGroup d() {
            return (ViewGroup) this.f7055b.getValue();
        }

        public void a() {
            View rootView = ((ViewGroup) this.f7054a.findViewById(R.id.content)).getRootView();
            ViewGroup viewGroup = rootView instanceof ViewGroup ? (ViewGroup) rootView : null;
            if (viewGroup != null) {
                viewGroup.addView(d());
            }
        }

        public final Activity b() {
            return this.f7054a;
        }

        public ViewGroup c() {
            return d();
        }

        public void e() {
            ViewParent parent = c().getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(c());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class b extends a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public SplashScreenView f7057c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Activity activity) {
            super(activity);
            m9.t.e(activity, "activity");
        }

        @Override // c4.s.a
        public void a() {
        }

        @Override // c4.s.a
        public void e() {
            f().remove();
            Resources.Theme theme = b().getTheme();
            m9.t.d(theme, "activity.theme");
            View decorView = b().getWindow().getDecorView();
            m9.t.d(decorView, "activity.window.decorView");
            w.c(theme, decorView, null, 4, null);
        }

        public final SplashScreenView f() {
            SplashScreenView splashScreenView = this.f7057c;
            if (splashScreenView != null) {
                return splashScreenView;
            }
            m9.t.r("platformView");
            return null;
        }

        @Override // c4.s.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public SplashScreenView c() {
            return f();
        }

        public final void h(SplashScreenView splashScreenView) {
            m9.t.e(splashScreenView, "<set-?>");
            this.f7057c = splashScreenView;
        }
    }

    public s(Activity activity) {
        m9.t.e(activity, "ctx");
        a bVar = Build.VERSION.SDK_INT >= 31 ? new b(activity) : new a(activity);
        bVar.a();
        this.f7053a = bVar;
    }

    public final View a() {
        return this.f7053a.c();
    }

    public final void b() {
        this.f7053a.e();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s(SplashScreenView splashScreenView, Activity activity) {
        this(activity);
        m9.t.e(splashScreenView, "platformView");
        m9.t.e(activity, "ctx");
        ((b) this.f7053a).h(splashScreenView);
    }
}
