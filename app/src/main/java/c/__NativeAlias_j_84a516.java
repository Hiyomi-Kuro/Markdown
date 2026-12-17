package c;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.t0;
import androidx.lifecycle.v0;
import androidx.lifecycle.w0;
import androidx.lifecycle.x0;
import androidx.lifecycle.y0;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class __NativeAlias_j_84a516 extends q3.g implements androidx.lifecycle.p, w0, androidx.lifecycle.j, z5.i, m0, f.__NativeAlias_f_4a0a19, r3.c, r3.d, q3.k, q3.l, f4.w, g0 {
    private static final c K = new c(null);
    private final CopyOnWriteArrayList A;
    private final CopyOnWriteArrayList B;
    private final CopyOnWriteArrayList C;
    private final CopyOnWriteArrayList D;
    private final CopyOnWriteArrayList E;
    private final CopyOnWriteArrayList F;
    private boolean G;
    private boolean H;
    private final y8.o I;
    private final y8.o J;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final e.a f6860r = new e.a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final f4.x f6861s = new f4.x(new Runnable() { // from class: c.d
        @Override // java.lang.Runnable
        public final void run() {
            __NativeAlias_j_84a516.X(__NativeAlias_j_84a516.this);
        }
    });

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final z5.h f6862t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private v0 f6863u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final j$e f6864v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final y8.o f6865w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f6866x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final AtomicInteger f6867y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final f.e f6868z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public final class a implements androidx.lifecycle.n {
        a() {
        }

        @Override // androidx.lifecycle.n
        public void i(androidx.lifecycle.p pVar, androidx.lifecycle.l.a aVar) {
            m9.t.e(pVar, "source");
            m9.t.e(aVar, "event");
            __NativeAlias_j_84a516.this.T();
            __NativeAlias_j_84a516.this.w().c(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f6870a = new b();

        private b() {
        }

        public final OnBackInvokedDispatcher a(Activity activity) {
            m9.t.e(activity, "activity");
            OnBackInvokedDispatcher onBackInvokedDispatcher = activity.getOnBackInvokedDispatcher();
            m9.t.d(onBackInvokedDispatcher, "activity.getOnBackInvokedDispatcher()");
            return onBackInvokedDispatcher;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class c {
        public /* synthetic */ c(m9.k kVar) {
            this();
        }

        private c() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f6871a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private v0 f6872b;

        public final v0 a() {
            return this.f6872b;
        }

        public final void b(Object obj) {
            this.f6871a = obj;
        }

        public final void c(v0 v0Var) {
            this.f6872b = v0Var;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class h extends m9.v implements l9.a {
        h() {
            super(0);
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final androidx.lifecycle.m0 b() {
            Application application = __NativeAlias_j_84a516.this.getApplication();
            __NativeAlias_j_84a516 jVar = __NativeAlias_j_84a516.this;
            return new androidx.lifecycle.m0(application, jVar, jVar.getIntent() != null ? __NativeAlias_j_84a516.this.getIntent().getExtras() : null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class i extends m9.v implements l9.a {

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends m9.v implements l9.a {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ __NativeAlias_j_84a516 f6880q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(__NativeAlias_j_84a516 jVar) {
                super(0);
                this.f6880q = jVar;
            }

            public final void a() {
                this.f6880q.reportFullyDrawn();
            }

            @Override // l9.a
            public /* bridge */ /* synthetic */ Object b() {
                a();
                return y8.n0.f23721a;
            }
        }

        i() {
            super(0);
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final f0 b() {
            return new f0(__NativeAlias_j_84a516.this.f6864v, new a(__NativeAlias_j_84a516.this));
        }
    }

    /* JADX INFO: renamed from: c.j$j, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class C0111j extends m9.v implements l9.a {
        C0111j() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        private final void g() {
            try {
                __NativeAlias_j_84a516.super.onBackPressed();
            } catch (IllegalStateException e10) {
                if (!m9.t.a(e10.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                    throw e10;
                }
            } catch (NullPointerException e11) {
                if (!m9.t.a(e11.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                    throw e11;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void h(__NativeAlias_j_84a516 jVar, k0 k0Var) {
            jVar.O(k0Var);
        }

        @Override // l9.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final k0 b() {
            final __NativeAlias_j_84a516 jVar = __NativeAlias_j_84a516.this;
            final k0 k0Var = new k0(new Runnable() { // from class: c.n
                @Override // java.lang.Runnable
                public final void run() {
                    C0111j.this.g();
                }
            });
            final __NativeAlias_j_84a516 jVar2 = __NativeAlias_j_84a516.this;
            if (Build.VERSION.SDK_INT >= 33) {
                if (!m9.t.a(Looper.myLooper(), Looper.getMainLooper())) {
                    new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: c.o
                        @Override // java.lang.Runnable
                        public final void run() {
                            __NativeAlias_j_84a516.C0111j.h(jVar2, k0Var);
                        }
                    });
                    return k0Var;
                }
                jVar2.O(k0Var);
            }
            return k0Var;
        }
    }

    public __NativeAlias_j_84a516() {
        z5.h hVarB = z5.h.f24313c.b(this);
        this.f6862t = hVarB;
        this.f6864v = S();
        this.f6865w = y8.p.a(new i());
        this.f6867y = new AtomicInteger();
        this.f6868z = new j$g(this);
        this.A = new CopyOnWriteArrayList();
        this.B = new CopyOnWriteArrayList();
        this.C = new CopyOnWriteArrayList();
        this.D = new CopyOnWriteArrayList();
        this.E = new CopyOnWriteArrayList();
        this.F = new CopyOnWriteArrayList();
        if (w() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        w().a(new androidx.lifecycle.n() { // from class: c.e
            @Override // androidx.lifecycle.n
            public final void i(androidx.lifecycle.p pVar, androidx.lifecycle.l.a aVar) {
                __NativeAlias_j_84a516.G(__NativeAlias_j_84a516.this, pVar, aVar);
            }
        });
        w().a(new androidx.lifecycle.n() { // from class: c.f
            @Override // androidx.lifecycle.n
            public final void i(androidx.lifecycle.p pVar, androidx.lifecycle.l.a aVar) {
                __NativeAlias_j_84a516.H(__NativeAlias_j_84a516.this, pVar, aVar);
            }
        });
        w().a(new a());
        hVarB.c();
        androidx.lifecycle.i0.c(this);
        if (Build.VERSION.SDK_INT <= 23) {
            w().a(new h0(this));
        }
        q().c("android:support:activity-result", new z5.f.b() { // from class: c.g
            @Override // z5.f.b
            public final Bundle a() {
                return __NativeAlias_j_84a516.I(__NativeAlias_j_84a516.this);
            }
        });
        Q(new e.b() { // from class: c.h
            @Override // e.b
            public final void a(Context context) {
                __NativeAlias_j_84a516.J(__NativeAlias_j_84a516.this, context);
            }
        });
        this.I = y8.p.a(new h());
        this.J = y8.p.a(new C0111j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(__NativeAlias_j_84a516 jVar, androidx.lifecycle.p pVar, androidx.lifecycle.l.a aVar) {
        Window window;
        View viewPeekDecorView;
        m9.t.e(pVar, "<anonymous parameter 0>");
        m9.t.e(aVar, "event");
        if (aVar != androidx.lifecycle.l.a.ON_STOP || (window = jVar.getWindow()) == null || (viewPeekDecorView = window.peekDecorView()) == null) {
            return;
        }
        viewPeekDecorView.cancelPendingInputEvents();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(__NativeAlias_j_84a516 jVar, androidx.lifecycle.p pVar, androidx.lifecycle.l.a aVar) {
        m9.t.e(pVar, "<anonymous parameter 0>");
        m9.t.e(aVar, "event");
        if (aVar == androidx.lifecycle.l.a.ON_DESTROY) {
            jVar.f6860r.b();
            if (!jVar.isChangingConfigurations()) {
                jVar.n().a();
            }
            jVar.f6864v.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle I(__NativeAlias_j_84a516 jVar) {
        Bundle bundle = new Bundle();
        jVar.f6868z.k(bundle);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(__NativeAlias_j_84a516 jVar, Context context) {
        m9.t.e(context, "it");
        Bundle bundleA = jVar.q().a("android:support:activity-result");
        if (bundleA != null) {
            jVar.f6868z.j(bundleA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O(final k0 k0Var) {
        w().a(new androidx.lifecycle.n() { // from class: c.i
            @Override // androidx.lifecycle.n
            public final void i(androidx.lifecycle.p pVar, androidx.lifecycle.l.a aVar) {
                __NativeAlias_j_84a516.P(k0Var, __NativeAlias_j_84a516.this, pVar, aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P(k0 k0Var, __NativeAlias_j_84a516 jVar, androidx.lifecycle.p pVar, androidx.lifecycle.l.a aVar) {
        m9.t.e(pVar, "<anonymous parameter 0>");
        m9.t.e(aVar, "event");
        if (aVar == androidx.lifecycle.l.a.ON_CREATE) {
            k0Var.n(b.f6870a.a(jVar));
        }
    }

    private final j$e S() {
        return new j$f(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T() {
        if (this.f6863u == null) {
            d dVar = (d) getLastNonConfigurationInstance();
            if (dVar != null) {
                this.f6863u = dVar.a();
            }
            if (this.f6863u == null) {
                this.f6863u = new v0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X(__NativeAlias_j_84a516 jVar) {
        jVar.W();
    }

    public final void Q(e.b bVar) {
        m9.t.e(bVar, "listener");
        this.f6860r.a(bVar);
    }

    public final void R(e4.a aVar) {
        m9.t.e(aVar, "listener");
        this.C.add(aVar);
    }

    public f0 U() {
        return (f0) this.f6865w.getValue();
    }

    public void V() {
        View decorView = getWindow().getDecorView();
        m9.t.d(decorView, "window.decorView");
        x0.b(decorView, this);
        View decorView2 = getWindow().getDecorView();
        m9.t.d(decorView2, "window.decorView");
        y0.b(decorView2, this);
        View decorView3 = getWindow().getDecorView();
        m9.t.d(decorView3, "window.decorView");
        z5.m.b(decorView3, this);
        View decorView4 = getWindow().getDecorView();
        m9.t.d(decorView4, "window.decorView");
        q0.a(decorView4, this);
        View decorView5 = getWindow().getDecorView();
        m9.t.d(decorView5, "window.decorView");
        p0.a(decorView5, this);
    }

    public void W() {
        invalidateOptionsMenu();
    }

    public Object Y() {
        return null;
    }

    public final f.c Z(g.a aVar, f.b bVar) {
        m9.t.e(aVar, "contract");
        m9.t.e(bVar, "callback");
        return a0(aVar, this.f6868z, bVar);
    }

    public final f.c a0(g.a aVar, f.e eVar, f.b bVar) {
        m9.t.e(aVar, "contract");
        m9.t.e(eVar, "registry");
        m9.t.e(bVar, "callback");
        return eVar.l("activity_rq#" + this.f6867y.getAndIncrement(), this, aVar, bVar);
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        V();
        j$e eVar = this.f6864v;
        View decorView = getWindow().getDecorView();
        m9.t.d(decorView, "window.decorView");
        eVar.E(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // c.m0
    public final k0 b() {
        return (k0) this.J.getValue();
    }

    @Override // f4.w
    public void c(f4.z zVar) {
        m9.t.e(zVar, "provider");
        this.f6861s.f(zVar);
    }

    @Override // q3.k
    public final void e(e4.a aVar) {
        m9.t.e(aVar, "listener");
        this.D.add(aVar);
    }

    @Override // q3.k
    public final void h(e4.a aVar) {
        m9.t.e(aVar, "listener");
        this.D.remove(aVar);
    }

    @Override // androidx.lifecycle.j
    public t0.c i() {
        return (t0.c) this.I.getValue();
    }

    @Override // androidx.lifecycle.j
    public s5.a j() {
        s5.b bVar = new s5.b(null, 1, null);
        if (getApplication() != null) {
            s5.a.c cVar = t0.a.f5045g;
            Application application = getApplication();
            m9.t.d(application, "application");
            bVar.c(cVar, application);
        }
        bVar.c(androidx.lifecycle.i0.f4983a, this);
        bVar.c(androidx.lifecycle.i0.f4984b, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            bVar.c(androidx.lifecycle.i0.f4985c, extras);
        }
        return bVar;
    }

    @Override // r3.c
    public final void k(e4.a aVar) {
        m9.t.e(aVar, "listener");
        this.A.remove(aVar);
    }

    @Override // f.f
    public final f.e l() {
        return this.f6868z;
    }

    @Override // androidx.lifecycle.w0
    public v0 n() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        T();
        v0 v0Var = this.f6863u;
        m9.t.b(v0Var);
        return v0Var;
    }

    @Override // q3.l
    public final void o(e4.a aVar) {
        m9.t.e(aVar, "listener");
        this.E.remove(aVar);
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i10, int i11, Intent intent) {
        if (this.f6868z.e(i10, i11, intent)) {
            return;
        }
        super.onActivityResult(i10, i11, intent);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        b().k();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        m9.t.e(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        Iterator it = this.A.iterator();
        while (it.hasNext()) {
            ((e4.a) it.next()).accept(configuration);
        }
    }

    @Override // q3.g, android.app.Activity
    protected void onCreate(Bundle bundle) {
        this.f6862t.d(bundle);
        this.f6860r.c(this);
        super.onCreate(bundle);
        androidx.lifecycle.d0.INSTANCE.c(this);
        int i10 = this.f6866x;
        if (i10 != 0) {
            setContentView(i10);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i10, Menu menu) {
        m9.t.e(menu, "menu");
        if (i10 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i10, menu);
        this.f6861s.b(menu, getMenuInflater());
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i10, MenuItem menuItem) {
        m9.t.e(menuItem, "item");
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        if (i10 == 0) {
            return this.f6861s.d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z10) {
        if (this.G) {
            return;
        }
        Iterator it = this.D.iterator();
        while (it.hasNext()) {
            ((e4.a) it.next()).accept(new q3.h(z10));
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        m9.t.e(intent, "intent");
        super.onNewIntent(intent);
        Iterator it = this.C.iterator();
        while (it.hasNext()) {
            ((e4.a) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i10, Menu menu) {
        m9.t.e(menu, "menu");
        this.f6861s.c(menu);
        super.onPanelClosed(i10, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z10) {
        if (this.H) {
            return;
        }
        Iterator it = this.E.iterator();
        while (it.hasNext()) {
            ((e4.a) it.next()).accept(new q3.n(z10));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i10, View view, Menu menu) {
        m9.t.e(menu, "menu");
        if (i10 != 0) {
            return true;
        }
        super.onPreparePanel(i10, view, menu);
        this.f6861s.e(menu);
        return true;
    }

    @Override // android.app.Activity, q3.b.e
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        m9.t.e(strArr, "permissions");
        m9.t.e(iArr, "grantResults");
        if (this.f6868z.e(i10, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr)) || Build.VERSION.SDK_INT < 23) {
            return;
        }
        super.onRequestPermissionsResult(i10, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        d dVar;
        Object objY = Y();
        v0 v0VarA = this.f6863u;
        if (v0VarA == null && (dVar = (d) getLastNonConfigurationInstance()) != null) {
            v0VarA = dVar.a();
        }
        if (v0VarA == null && objY == null) {
            return null;
        }
        d dVar2 = new d();
        dVar2.b(objY);
        dVar2.c(v0VarA);
        return dVar2;
    }

    @Override // q3.g, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        m9.t.e(bundle, "outState");
        if (w() instanceof androidx.lifecycle.q) {
            androidx.lifecycle.l lVarW = w();
            m9.t.c(lVarW, "null cannot be cast to non-null type androidx.lifecycle.LifecycleRegistry");
            ((androidx.lifecycle.q) lVarW).m(androidx.lifecycle.l.b.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.f6862t.e(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        super.onTrimMemory(i10);
        Iterator it = this.B.iterator();
        while (it.hasNext()) {
            ((e4.a) it.next()).accept(Integer.valueOf(i10));
        }
    }

    @Override // android.app.Activity
    protected void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.F.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // z5.i
    public final z5.f q() {
        return this.f6862t.b();
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (f6.a.d()) {
                f6.a.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            U().b();
        } finally {
            f6.a.b();
        }
    }

    @Override // r3.c
    public final void s(e4.a aVar) {
        m9.t.e(aVar, "listener");
        this.A.add(aVar);
    }

    @Override // android.app.Activity
    public void setContentView(int i10) {
        V();
        j$e eVar = this.f6864v;
        View decorView = getWindow().getDecorView();
        m9.t.d(decorView, "window.decorView");
        eVar.E(decorView);
        super.setContentView(i10);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i10) {
        m9.t.e(intent, "intent");
        super.startActivityForResult(intent, i10);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13) throws IntentSender.SendIntentException {
        m9.t.e(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13);
    }

    @Override // f4.w
    public void t(f4.z zVar) {
        m9.t.e(zVar, "provider");
        this.f6861s.a(zVar);
    }

    @Override // q3.l
    public final void u(e4.a aVar) {
        m9.t.e(aVar, "listener");
        this.E.add(aVar);
    }

    @Override // r3.d
    public final void v(e4.a aVar) {
        m9.t.e(aVar, "listener");
        this.B.add(aVar);
    }

    @Override // q3.g, androidx.lifecycle.p
    public androidx.lifecycle.l w() {
        return super.w();
    }

    @Override // r3.d
    public final void x(e4.a aVar) {
        m9.t.e(aVar, "listener");
        this.B.remove(aVar);
    }

    @Override // android.app.Activity
    public void startActivityForResult(Intent intent, int i10, Bundle bundle) {
        m9.t.e(intent, "intent");
        super.startActivityForResult(intent, i10, bundle);
    }

    @Override // android.app.Activity
    public void startIntentSenderForResult(IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
        m9.t.e(intentSender, "intent");
        super.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13, bundle);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z10, Configuration configuration) {
        m9.t.e(configuration, "newConfig");
        this.G = true;
        try {
            super.onMultiWindowModeChanged(z10, configuration);
            this.G = false;
            Iterator it = this.D.iterator();
            while (it.hasNext()) {
                ((e4.a) it.next()).accept(new q3.h(z10, configuration));
            }
        } catch (Throwable th) {
            this.G = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z10, Configuration configuration) {
        m9.t.e(configuration, "newConfig");
        this.H = true;
        try {
            super.onPictureInPictureModeChanged(z10, configuration);
            this.H = false;
            Iterator it = this.E.iterator();
            while (it.hasNext()) {
                ((e4.a) it.next()).accept(new q3.n(z10, configuration));
            }
        } catch (Throwable th) {
            this.H = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        V();
        j$e eVar = this.f6864v;
        View decorView = getWindow().getDecorView();
        m9.t.d(decorView, "window.decorView");
        eVar.E(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        V();
        j$e eVar = this.f6864v;
        View decorView = getWindow().getDecorView();
        m9.t.d(decorView, "window.decorView");
        eVar.E(decorView);
        super.setContentView(view, layoutParams);
    }
}
