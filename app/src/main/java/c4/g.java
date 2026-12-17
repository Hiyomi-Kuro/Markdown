package c4;

import android.R;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.ImageView;
import android.window.SplashScreen;
import android.window.SplashScreenView;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f7027b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f7028a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final g a(Activity activity) {
            m9.t.e(activity, "<this>");
            g gVar = new g(activity, null);
            gVar.b();
            return gVar;
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Activity f7029a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f7030b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f7031c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f7032d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Drawable f7033e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f7034f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private d f7035g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private e f7036h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private s f7037i;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a implements ViewTreeObserver.OnPreDrawListener {

            final b p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ View f7039q;

            a(b bVar, View view) {
                this.p = bVar;
                this.f7039q = view;
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (this.p.i().a()) {
                    return false;
                }
                this.f7039q.getViewTreeObserver().removeOnPreDrawListener(this);
                s sVar = this.p.f7037i;
                if (sVar == null) {
                    return true;
                }
                this.p.e(sVar);
                return true;
            }
        }

        /* JADX INFO: renamed from: c4.g$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class ViewOnLayoutChangeListenerC0114b implements View.OnLayoutChangeListener {

            final b a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ s f7041b;

            ViewOnLayoutChangeListenerC0114b(b bVar, s sVar) {
                this.a = bVar;
                this.f7041b = sVar;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                m9.t.e(view, "view");
                if (view.isAttachedToWindow()) {
                    view.removeOnLayoutChangeListener(this);
                    if (!this.a.i().a()) {
                        this.a.e(this.f7041b);
                    } else {
                        this.a.f7037i = this.f7041b;
                    }
                }
            }
        }

        public b(Activity activity) {
            m9.t.e(activity, "activity");
            this.f7029a = activity;
            this.f7035g = new d() { // from class: c4.h
                @Override // c4.g.d
                public final boolean a() {
                    return g.b.o();
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void f(s sVar, e eVar) {
            m9.t.e(sVar, "$splashScreenViewProvider");
            m9.t.e(eVar, "$finalListener");
            sVar.a().bringToFront();
            eVar.a(sVar);
        }

        private final void g(View view, Drawable drawable) {
            float dimension;
            ImageView imageView = (ImageView) view.findViewById(c4.e.f7025a);
            if (this.f7034f) {
                Drawable drawable2 = imageView.getContext().getDrawable(c4.d.f7024a);
                dimension = imageView.getResources().getDimension(c4.c.f7023b) * 0.6666667f;
                if (drawable2 != null) {
                    imageView.setBackground(new c4.a(drawable2, dimension));
                }
            } else {
                dimension = imageView.getResources().getDimension(c4.c.f7022a) * 0.6666667f;
            }
            imageView.setImageDrawable(new c4.a(drawable, dimension));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean o() {
            return false;
        }

        public final void e(final s sVar) {
            m9.t.e(sVar, "splashScreenViewProvider");
            final e eVar = this.f7036h;
            if (eVar == null) {
                return;
            }
            this.f7036h = null;
            sVar.a().postOnAnimation(new Runnable() { // from class: c4.i
                @Override // java.lang.Runnable
                public final void run() {
                    g.b.f(sVar, eVar);
                }
            });
        }

        public final Activity h() {
            return this.f7029a;
        }

        public final d i() {
            return this.f7035g;
        }

        public void j() {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = this.f7029a.getTheme();
            if (theme.resolveAttribute(c4.b.f7021d, typedValue, true)) {
                this.f7031c = Integer.valueOf(typedValue.resourceId);
                this.f7032d = Integer.valueOf(typedValue.data);
            }
            if (theme.resolveAttribute(c4.b.f7020c, typedValue, true)) {
                this.f7033e = theme.getDrawable(typedValue.resourceId);
            }
            if (theme.resolveAttribute(c4.b.f7019b, typedValue, true)) {
                this.f7034f = typedValue.resourceId == c4.c.f7023b;
            }
            m9.t.d(theme, "currentTheme");
            m(theme, typedValue);
        }

        public void k(d dVar) {
            m9.t.e(dVar, "keepOnScreenCondition");
            this.f7035g = dVar;
            View viewFindViewById = this.f7029a.findViewById(R.id.content);
            viewFindViewById.getViewTreeObserver().addOnPreDrawListener(new a(this, viewFindViewById));
        }

        public void l(e eVar) {
            m9.t.e(eVar, "exitAnimationListener");
            this.f7036h = eVar;
            s sVar = new s(this.f7029a);
            Integer num = this.f7031c;
            Integer num2 = this.f7032d;
            View viewA = sVar.a();
            if (num != null && num.intValue() != 0) {
                viewA.setBackgroundResource(num.intValue());
            } else if (num2 != null) {
                viewA.setBackgroundColor(num2.intValue());
            } else {
                viewA.setBackground(this.f7029a.getWindow().getDecorView().getBackground());
            }
            Drawable drawable = this.f7033e;
            if (drawable != null) {
                g(viewA, drawable);
            }
            viewA.addOnLayoutChangeListener(new ViewOnLayoutChangeListenerC0114b(this, sVar));
        }

        protected final void m(Resources.Theme theme, TypedValue typedValue) {
            m9.t.e(theme, "currentTheme");
            m9.t.e(typedValue, "typedValue");
            if (theme.resolveAttribute(c4.b.f7018a, typedValue, true)) {
                int i10 = typedValue.resourceId;
                this.f7030b = i10;
                if (i10 != 0) {
                    this.f7029a.setTheme(i10);
                }
            }
        }

        public final void n(d dVar) {
            m9.t.e(dVar, "<set-?>");
            this.f7035g = dVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends b {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private ViewTreeObserver.OnPreDrawListener f7042j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f7043k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final ViewGroup.OnHierarchyChangeListener f7044l;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a implements ViewGroup.OnHierarchyChangeListener {

            final c p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ Activity f7046q;

            a(c cVar, Activity activity) {
                this.p = cVar;
                this.f7046q = activity;
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewAdded(View view, View view2) {
                if (q.a(view2)) {
                    c cVar = this.p;
                    cVar.s(cVar.r(r.a(view2)));
                    ((ViewGroup) this.f7046q.getWindow().getDecorView()).setOnHierarchyChangeListener(null);
                }
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public void onChildViewRemoved(View view, View view2) {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class b implements ViewTreeObserver.OnPreDrawListener {

            final c p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ View f7048q;

            b(c cVar, View view) {
                this.p = cVar;
                this.f7048q = view;
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (this.p.i().a()) {
                    return false;
                }
                this.f7048q.getViewTreeObserver().removeOnPreDrawListener(this);
                return true;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Activity activity) {
            super(activity);
            m9.t.e(activity, "activity");
            this.f7043k = true;
            this.f7044l = new a(this, activity);
        }

        private final void q() {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = h().getTheme();
            Window window = h().getWindow();
            if (theme.resolveAttribute(R.attr.statusBarColor, typedValue, true)) {
                window.setStatusBarColor(typedValue.data);
            }
            if (theme.resolveAttribute(R.attr.navigationBarColor, typedValue, true)) {
                window.setNavigationBarColor(typedValue.data);
            }
            if (theme.resolveAttribute(R.attr.windowDrawsSystemBarBackgrounds, typedValue, true)) {
                if (typedValue.data != 0) {
                    window.addFlags(IntCompanionObject.MIN_VALUE);
                } else {
                    window.clearFlags(IntCompanionObject.MIN_VALUE);
                }
            }
            if (theme.resolveAttribute(R.attr.enforceNavigationBarContrast, typedValue, true)) {
                window.setNavigationBarContrastEnforced(typedValue.data != 0);
            }
            if (theme.resolveAttribute(R.attr.enforceStatusBarContrast, typedValue, true)) {
                window.setStatusBarContrastEnforced(typedValue.data != 0);
            }
            ViewGroup viewGroup = (ViewGroup) window.getDecorView();
            m9.t.d(theme, "theme");
            w.b(theme, viewGroup, typedValue);
            viewGroup.setOnHierarchyChangeListener(null);
            window.setDecorFitsSystemWindows(this.f7043k);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void t(c cVar, e eVar, SplashScreenView splashScreenView) {
            m9.t.e(cVar, "this$0");
            m9.t.e(eVar, "$exitAnimationListener");
            m9.t.e(splashScreenView, "splashScreenView");
            cVar.q();
            eVar.a(new s(splashScreenView, cVar.h()));
        }

        @Override // c4.g.b
        public void j() {
            Resources.Theme theme = h().getTheme();
            m9.t.d(theme, "activity.theme");
            m(theme, new TypedValue());
            ((ViewGroup) h().getWindow().getDecorView()).setOnHierarchyChangeListener(this.f7044l);
        }

        @Override // c4.g.b
        public void k(d dVar) {
            m9.t.e(dVar, "keepOnScreenCondition");
            n(dVar);
            View viewFindViewById = h().findViewById(R.id.content);
            ViewTreeObserver viewTreeObserver = viewFindViewById.getViewTreeObserver();
            if (this.f7042j != null && viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.f7042j);
            }
            b bVar = new b(this, viewFindViewById);
            this.f7042j = bVar;
            viewTreeObserver.addOnPreDrawListener(bVar);
        }

        @Override // c4.g.b
        public void l(final e eVar) {
            m9.t.e(eVar, "exitAnimationListener");
            h().getSplashScreen().setOnExitAnimationListener(new SplashScreen.OnExitAnimationListener() { // from class: c4.p
                public final void onSplashScreenExit(SplashScreenView splashScreenView) {
                    g.c.t(c.this, eVar, splashScreenView);
                }
            });
        }

        public final boolean r(SplashScreenView splashScreenView) {
            m9.t.e(splashScreenView, "child");
            WindowInsets windowInsetsBuild = j.a().build();
            m9.t.d(windowInsetsBuild, "Builder().build()");
            Rect rect = new Rect(IntCompanionObject.MIN_VALUE, IntCompanionObject.MIN_VALUE, IntCompanionObject.MAX_VALUE, IntCompanionObject.MAX_VALUE);
            return (windowInsetsBuild == splashScreenView.getRootView().computeSystemWindowInsets(windowInsetsBuild, rect) && rect.isEmpty()) ? false : true;
        }

        public final void s(boolean z10) {
            this.f7043k = z10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface d {
        boolean a();
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface e {
        void a(s sVar);
    }

    public /* synthetic */ g(Activity activity, m9.k kVar) {
        this(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        this.f7028a.j();
    }

    public static final g c(Activity activity) {
        return f7027b.a(activity);
    }

    public final void d(d dVar) {
        m9.t.e(dVar, "condition");
        this.f7028a.k(dVar);
    }

    public final void e(e eVar) {
        m9.t.e(eVar, "listener");
        this.f7028a.l(eVar);
    }

    private g(Activity activity) {
        this.f7028a = Build.VERSION.SDK_INT >= 31 ? new c(activity) : new b(activity);
    }
}
