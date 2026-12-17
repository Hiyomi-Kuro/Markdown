package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.l0;
import androidx.appcompat.widget.o1;
import androidx.appcompat.widget.p1;
import f4.c1;
import f4.u0;
import f4.u1;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import kotlin.io.ConstantsKt;
import kotlin.time.DurationKt;
import kotlin.uuid.Uuid;
import org.xmlpull.v1.XmlPullParser;
import p.e1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class g extends androidx.appcompat.app.f implements androidx.appcompat.view.menu.g.a, LayoutInflater.Factory2 {
    Window A;
    private m B;
    final androidx.appcompat.app.d C;
    androidx.appcompat.app.a D;
    MenuInflater E;
    private CharSequence F;
    private l0 G;
    private f H;
    private t I;
    androidx.appcompat.view.b J;
    ActionBarContextView K;
    PopupWindow L;
    Runnable M;
    c1 N;
    private boolean O;
    private boolean P;
    ViewGroup Q;
    private TextView R;
    private View S;
    private boolean T;
    private boolean U;
    boolean V;
    boolean W;
    boolean X;
    boolean Y;
    boolean Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f1150a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private s[] f1151b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private s f1152c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f1153d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private boolean f1154e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f1155f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    boolean f1156g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private Configuration f1157h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private int f1158i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private int f1159j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private int f1160k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f1161l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private o f1162m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private o f1163n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    boolean f1164o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    int f1165p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private final Runnable f1166q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private boolean f1167r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private Rect f1168s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private Rect f1169t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private x f1170u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private b0 f1171v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private OnBackInvokedDispatcher f1172w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private OnBackInvokedCallback f1173x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final Object f1174y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final Context f1175z;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private static final e1 f1148y0 = new e1();

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private static final boolean f1149z0 = false;
    private static final int[] A0 = {android.R.attr.windowBackground};
    private static final boolean B0 = !"robolectric".equals(Build.FINGERPRINT);
    private static final boolean C0 = true;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g gVar = g.this;
            if ((gVar.f1165p0 & 1) != 0) {
                gVar.e0(0);
            }
            g gVar2 = g.this;
            if ((gVar2.f1165p0 & 4096) != 0) {
                gVar2.e0(108);
            }
            g gVar3 = g.this;
            gVar3.f1164o0 = false;
            gVar3.f1165p0 = 0;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements f4.f0 {
        b() {
        }

        @Override // f4.f0
        public u1 a(View view, u1 u1Var) {
            int iL = u1Var.l();
            int iB1 = g.this.b1(u1Var, null);
            if (iL != iB1) {
                u1Var = u1Var.r(u1Var.j(), iB1, u1Var.k(), u1Var.i());
            }
            return u0.a0(view, u1Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class c implements ContentFrameLayout.a {
        c() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void a() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void onDetachedFromWindow() {
            g.this.c0();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class d implements Runnable {

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class a extends f4.e1 {
            a() {
            }

            @Override // f4.d1
            public void b(View view) {
                g.this.K.setAlpha(1.0f);
                g.this.N.g(null);
                g.this.N = null;
            }

            @Override // f4.e1, f4.d1
            public void c(View view) {
                g.this.K.setVisibility(0);
            }
        }

        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            g gVar = g.this;
            gVar.L.showAtLocation(gVar.K, 55, 0, 0);
            g.this.f0();
            if (!g.this.Q0()) {
                g.this.K.setAlpha(1.0f);
                g.this.K.setVisibility(0);
            } else {
                g.this.K.setAlpha(0.0f);
                g gVar2 = g.this;
                gVar2.N = u0.e(gVar2.K).b(1.0f);
                g.this.N.g(new a());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class e extends f4.e1 {
        e() {
        }

        @Override // f4.d1
        public void b(View view) {
            g.this.K.setAlpha(1.0f);
            g.this.N.g(null);
            g.this.N = null;
        }

        @Override // f4.e1, f4.d1
        public void c(View view) {
            g.this.K.setVisibility(0);
            if (g.this.K.getParent() instanceof View) {
                u0.l0((View) g.this.K.getParent());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private final class f implements androidx.appcompat.view.menu.m.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void c(androidx.appcompat.view.menu.g gVar, boolean z10) {
            g.this.V(gVar);
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean d(androidx.appcompat.view.menu.g gVar) {
            Window.Callback callbackR0 = g.this.r0();
            if (callbackR0 == null) {
                return true;
            }
            callbackR0.onMenuOpened(108, gVar);
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class C0020g implements androidx.appcompat.view.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private androidx.appcompat.view.b.a f1183a;

        /* JADX INFO: renamed from: androidx.appcompat.app.g$g$a */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class a extends f4.e1 {
            a() {
            }

            @Override // f4.d1
            public void b(View view) {
                g.this.K.setVisibility(8);
                g gVar = g.this;
                PopupWindow popupWindow = gVar.L;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (gVar.K.getParent() instanceof View) {
                    u0.l0((View) g.this.K.getParent());
                }
                g.this.K.k();
                g.this.N.g(null);
                g gVar2 = g.this;
                gVar2.N = null;
                u0.l0(gVar2.Q);
            }
        }

        public C0020g(androidx.appcompat.view.b.a aVar) {
            this.f1183a = aVar;
        }

        @Override // androidx.appcompat.view.b.a
        public void a(androidx.appcompat.view.b bVar) {
            this.f1183a.a(bVar);
            g gVar = g.this;
            if (gVar.L != null) {
                gVar.A.getDecorView().removeCallbacks(g.this.M);
            }
            g gVar2 = g.this;
            if (gVar2.K != null) {
                gVar2.f0();
                g gVar3 = g.this;
                gVar3.N = u0.e(gVar3.K).b(0.0f);
                g.this.N.g(new a());
            }
            g gVar4 = g.this;
            androidx.appcompat.app.d dVar = gVar4.C;
            if (dVar != null) {
                dVar.g(gVar4.J);
            }
            g gVar5 = g.this;
            gVar5.J = null;
            u0.l0(gVar5.Q);
            g.this.Z0();
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(androidx.appcompat.view.b bVar, Menu menu) {
            return this.f1183a.b(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(androidx.appcompat.view.b bVar, Menu menu) {
            u0.l0(g.this.Q);
            return this.f1183a.c(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean d(androidx.appcompat.view.b bVar, MenuItem menuItem) {
            return this.f1183a.d(bVar, menuItem);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class h {
        static Context a(Context context, Configuration configuration) {
            return context.createConfigurationContext(configuration);
        }

        static void b(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            int i10 = configuration.densityDpi;
            int i11 = configuration2.densityDpi;
            if (i10 != i11) {
                configuration3.densityDpi = i11;
            }
        }

        static void c(Configuration configuration, Locale locale) {
            configuration.setLayoutDirection(locale);
        }

        static void d(Configuration configuration, Locale locale) {
            configuration.setLocale(locale);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class i {
        static boolean a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        static String b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class j {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        static z3.g b(Configuration configuration) {
            return z3.g.c(configuration.getLocales().toLanguageTags());
        }

        public static void c(z3.g gVar) {
            LocaleList.setDefault(LocaleList.forLanguageTags(gVar.h()));
        }

        static void d(Configuration configuration, z3.g gVar) {
            configuration.setLocales(LocaleList.forLanguageTags(gVar.h()));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class k {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            if ((configuration.colorMode & 3) != (configuration2.colorMode & 3)) {
                configuration3.colorMode |= configuration2.colorMode & 3;
            }
            if ((configuration.colorMode & 12) != (configuration2.colorMode & 12)) {
                configuration3.colorMode |= configuration2.colorMode & 12;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class l {
        static OnBackInvokedDispatcher a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        static OnBackInvokedCallback b(Object obj, final g gVar) {
            Objects.requireNonNull(gVar);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: androidx.appcompat.app.u
                public final void onBackInvoked() {
                    gVar.z0();
                }
            };
            androidx.appcompat.app.q.a(obj).registerOnBackInvokedCallback(DurationKt.NANOS_IN_MILLIS, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        static void c(Object obj, Object obj2) {
            androidx.appcompat.app.q.a(obj).unregisterOnBackInvokedCallback(androidx.appcompat.app.__NativeAlias_p_2a0125.a(obj2));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class n extends o {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final PowerManager f1190c;

        n(Context context) {
            super();
            this.f1190c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.g.o
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.g.o
        public int c() {
            return i.a(this.f1190c) ? 2 : 1;
        }

        @Override // androidx.appcompat.app.g.o
        public void d() {
            g.this.P();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    abstract class o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private BroadcastReceiver f1192a;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                o.this.d();
            }
        }

        o() {
        }

        void a() {
            BroadcastReceiver broadcastReceiver = this.f1192a;
            if (broadcastReceiver != null) {
                try {
                    g.this.f1175z.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f1192a = null;
            }
        }

        abstract IntentFilter b();

        abstract int c();

        abstract void d();

        void e() {
            a();
            IntentFilter intentFilterB = b();
            if (intentFilterB == null || intentFilterB.countActions() == 0) {
                return;
            }
            if (this.f1192a == null) {
                this.f1192a = new a();
            }
            g.this.f1175z.registerReceiver(this.f1192a, intentFilterB);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class p extends o {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final f0 f1195c;

        p(f0 f0Var) {
            super();
            this.f1195c = f0Var;
        }

        @Override // androidx.appcompat.app.g.o
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.g.o
        public int c() {
            return this.f1195c.d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.g.o
        public void d() {
            g.this.P();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class q {
        static void a(ContextThemeWrapper contextThemeWrapper, Configuration configuration) {
            contextThemeWrapper.applyOverrideConfiguration(configuration);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class r extends ContentFrameLayout {
        public r(Context context) {
            super(context);
        }

        private boolean b(int i10, int i11) {
            return i10 < -5 || i11 < -5 || i10 > getWidth() + 5 || i11 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return g.this.d0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !b((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            g.this.X(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i10) {
            setBackgroundDrawable(androidx.appcompat.widget.SpinnerResourceBridge.load(getContext(), i10));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    protected static final class s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1198a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1199b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f1200c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f1201d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f1202e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f1203f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ViewGroup f1204g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        View f1205h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        View f1206i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        androidx.appcompat.view.menu.g f1207j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        androidx.appcompat.view.menu.e f1208k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        Context f1209l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f1210m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        boolean f1211n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        boolean f1212o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f1213p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f1214q = false;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f1215r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Bundle f1216s;

        s(int i10) {
            this.f1198a = i10;
        }

        androidx.appcompat.view.menu.n a(androidx.appcompat.view.menu.m.a aVar) {
            if (this.f1207j == null) {
                return null;
            }
            if (this.f1208k == null) {
                androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(this.f1209l, com.android.markdown.migration.ProbeResourceOwners.get_h_g_f11181j());
                this.f1208k = eVar;
                eVar.h(aVar);
                this.f1207j.b(this.f1208k);
            }
            return this.f1208k.b(this.f1204g);
        }

        public boolean b() {
            if (this.f1205h == null) {
                return false;
            }
            return this.f1206i != null || this.f1208k.a().getCount() > 0;
        }

        void c(androidx.appcompat.view.menu.g gVar) {
            androidx.appcompat.view.menu.e eVar;
            androidx.appcompat.view.menu.g gVar2 = this.f1207j;
            if (gVar == gVar2) {
                return;
            }
            if (gVar2 != null) {
                gVar2.O(this.f1208k);
            }
            this.f1207j = gVar;
            if (gVar == null || (eVar = this.f1208k) == null) {
                return;
            }
            gVar.b(eVar);
        }

        void d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(com.android.markdown.migration.ProbeResourceOwners.get_h_a_f11072a(), typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                themeNewTheme.applyStyle(i10, true);
            }
            themeNewTheme.resolveAttribute(com.android.markdown.migration.ProbeResourceOwners.get_h_a_C(), typedValue, true);
            int i11 = typedValue.resourceId;
            if (i11 != 0) {
                themeNewTheme.applyStyle(i11, true);
            } else {
                themeNewTheme.applyStyle(com.android.markdown.migration.ProbeResourceOwners.get_h_i_f11205b(), true);
            }
            androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
            dVar.getTheme().setTo(themeNewTheme);
            this.f1209l = dVar;
            TypedArray typedArrayObtainStyledAttributes = dVar.obtainStyledAttributes(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11329y0());
            this.f1199b = typedArrayObtainStyledAttributes.getResourceId(com.android.markdown.migration.ProbeResourceOwners.get_h_j_B0(), 0);
            this.f1203f = typedArrayObtainStyledAttributes.getResourceId(com.android.markdown.migration.ProbeResourceOwners.get_h_j_A0(), 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private final class t implements androidx.appcompat.view.menu.m.a {
        t() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void c(androidx.appcompat.view.menu.g gVar, boolean z10) {
            androidx.appcompat.view.menu.g gVarD = gVar.D();
            boolean z11 = gVarD != gVar;
            g gVar2 = g.this;
            if (z11) {
                gVar = gVarD;
            }
            s sVarI0 = gVar2.i0(gVar);
            if (sVarI0 != null) {
                if (!z11) {
                    g.this.Y(sVarI0, z10);
                } else {
                    g.this.U(sVarI0.f1198a, sVarI0, gVarD);
                    g.this.Y(sVarI0, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean d(androidx.appcompat.view.menu.g gVar) {
            Window.Callback callbackR0;
            if (gVar != gVar.D()) {
                return true;
            }
            g gVar2 = g.this;
            if (!gVar2.V || (callbackR0 = gVar2.r0()) == null || g.this.f1156g0) {
                return true;
            }
            callbackR0.onMenuOpened(108, gVar);
            return true;
        }
    }

    g(Activity activity, androidx.appcompat.app.d dVar) {
        this(activity, null, dVar, activity);
    }

    private boolean B0(int i10, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        s sVarP0 = p0(i10, true);
        if (sVarP0.f1212o) {
            return false;
        }
        return L0(sVarP0, keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    private boolean E0(int i10, KeyEvent keyEvent) {
        boolean zL0;
        l0 l0Var;
        if (this.J != null) {
            return false;
        }
        boolean zF = true;
        s sVarP0 = p0(i10, true);
        if (i10 != 0 || (l0Var = this.G) == null || !l0Var.d() || ViewConfiguration.get(this.f1175z).hasPermanentMenuKey()) {
            boolean z10 = sVarP0.f1212o;
            if (z10 || sVarP0.f1211n) {
                Y(sVarP0, true);
                zF = z10;
            } else if (sVarP0.f1210m) {
                if (sVarP0.f1215r) {
                    sVarP0.f1210m = false;
                    zL0 = L0(sVarP0, keyEvent);
                } else {
                    zL0 = true;
                }
                if (zL0) {
                    I0(sVarP0, keyEvent);
                } else {
                    zF = false;
                }
            } else {
                zF = false;
            }
        } else if (this.G.b()) {
            zF = this.G.f();
        } else if (this.f1156g0 || !L0(sVarP0, keyEvent)) {
            zF = false;
        } else {
            zF = this.G.g();
        }
        if (zF) {
            AudioManager audioManager = (AudioManager) this.f1175z.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
                return zF;
            }
            Log.w("AppCompatDelegate", "Couldn't get audio manager");
        }
        return zF;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    private void I0(s sVar, KeyEvent keyEvent) {
        int i10;
        ViewGroup.LayoutParams layoutParams;
        if (sVar.f1212o || this.f1156g0) {
            return;
        }
        if (sVar.f1198a == 0 && (this.f1175z.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callbackR0 = r0();
        if (callbackR0 != null && !callbackR0.onMenuOpened(sVar.f1198a, sVar.f1207j)) {
            Y(sVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f1175z.getSystemService("window");
        if (windowManager != null && L0(sVar, keyEvent)) {
            ViewGroup viewGroup = sVar.f1204g;
            if (viewGroup != null && !sVar.f1214q) {
                View view = sVar.f1206i;
                i10 = -2;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i10 = -1;
                }
                sVar.f1211n = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i10, -2, sVar.f1201d, sVar.f1202e, 1002, 8519680, -3);
                layoutParams2.gravity = sVar.f1200c;
                layoutParams2.windowAnimations = sVar.f1203f;
                windowManager.addView(sVar.f1204g, layoutParams2);
                sVar.f1212o = true;
                if (sVar.f1198a == 0) {
                    Z0();
                }
            }
            if (viewGroup == null) {
                if (!u0(sVar) || sVar.f1204g == null) {
                    return;
                }
            } else if (sVar.f1214q && viewGroup.getChildCount() > 0) {
                sVar.f1204g.removeAllViews();
            }
            if (!t0(sVar) || !sVar.b()) {
                sVar.f1214q = true;
                return;
            }
            ViewGroup.LayoutParams layoutParams3 = sVar.f1205h.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
            }
            sVar.f1204g.setBackgroundResource(sVar.f1199b);
            ViewParent parent = sVar.f1205h.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(sVar.f1205h);
            }
            sVar.f1204g.addView(sVar.f1205h, layoutParams3);
            if (!sVar.f1205h.hasFocus()) {
                sVar.f1205h.requestFocus();
            }
            i10 = -2;
            sVar.f1211n = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i10, -2, sVar.f1201d, sVar.f1202e, 1002, 8519680, -3);
            layoutParams4.gravity = sVar.f1200c;
            layoutParams4.windowAnimations = sVar.f1203f;
            windowManager.addView(sVar.f1204g, layoutParams4);
            sVar.f1212o = true;
            if (sVar.f1198a == 0) {
                Z0();
            }
        }
    }

    private boolean K0(s sVar, int i10, KeyEvent keyEvent, int i11) {
        androidx.appcompat.view.menu.g gVar;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((sVar.f1210m || L0(sVar, keyEvent)) && (gVar = sVar.f1207j) != null) {
            zPerformShortcut = gVar.performShortcut(i10, keyEvent, i11);
        }
        if (zPerformShortcut && (i11 & 1) == 0 && this.G == null) {
            Y(sVar, true);
        }
        return zPerformShortcut;
    }

    private boolean L0(s sVar, KeyEvent keyEvent) {
        l0 l0Var;
        l0 l0Var2;
        l0 l0Var3;
        if (this.f1156g0) {
            return false;
        }
        if (sVar.f1210m) {
            return true;
        }
        s sVar2 = this.f1152c0;
        if (sVar2 != null && sVar2 != sVar) {
            Y(sVar2, false);
        }
        Window.Callback callbackR0 = r0();
        if (callbackR0 != null) {
            sVar.f1206i = callbackR0.onCreatePanelView(sVar.f1198a);
        }
        int i10 = sVar.f1198a;
        boolean z10 = i10 == 0 || i10 == 108;
        if (z10 && (l0Var3 = this.G) != null) {
            l0Var3.c();
        }
        if (sVar.f1206i == null) {
            if (z10) {
                J0();
            }
            androidx.appcompat.view.menu.g gVar = sVar.f1207j;
            if (gVar == null || sVar.f1215r) {
                if (gVar == null && (!v0(sVar) || sVar.f1207j == null)) {
                    return false;
                }
                if (z10 && this.G != null) {
                    if (this.H == null) {
                        this.H = new f();
                    }
                    this.G.a(sVar.f1207j, this.H);
                }
                sVar.f1207j.d0();
                if (!callbackR0.onCreatePanelMenu(sVar.f1198a, sVar.f1207j)) {
                    sVar.c(null);
                    if (z10 && (l0Var = this.G) != null) {
                        l0Var.a(null, this.H);
                    }
                    return false;
                }
                sVar.f1215r = false;
            }
            sVar.f1207j.d0();
            Bundle bundle = sVar.f1216s;
            if (bundle != null) {
                sVar.f1207j.P(bundle);
                sVar.f1216s = null;
            }
            if (!callbackR0.onPreparePanel(0, sVar.f1206i, sVar.f1207j)) {
                if (z10 && (l0Var2 = this.G) != null) {
                    l0Var2.a(null, this.H);
                }
                sVar.f1207j.c0();
                return false;
            }
            boolean z11 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            sVar.f1213p = z11;
            sVar.f1207j.setQwertyMode(z11);
            sVar.f1207j.c0();
        }
        sVar.f1210m = true;
        sVar.f1211n = false;
        this.f1152c0 = sVar;
        return true;
    }

    private void M0(boolean z10) {
        l0 l0Var = this.G;
        if (l0Var == null || !l0Var.d() || (ViewConfiguration.get(this.f1175z).hasPermanentMenuKey() && !this.G.e())) {
            s sVarP0 = p0(0, true);
            sVarP0.f1214q = true;
            Y(sVarP0, false);
            I0(sVarP0, null);
            return;
        }
        Window.Callback callbackR0 = r0();
        if (this.G.b() && z10) {
            this.G.f();
            if (this.f1156g0) {
                return;
            }
            callbackR0.onPanelClosed(108, p0(0, true).f1207j);
            return;
        }
        if (callbackR0 == null || this.f1156g0) {
            return;
        }
        if (this.f1164o0 && (this.f1165p0 & 1) != 0) {
            this.A.getDecorView().removeCallbacks(this.f1166q0);
            this.f1166q0.run();
        }
        s sVarP1 = p0(0, true);
        androidx.appcompat.view.menu.g gVar = sVarP1.f1207j;
        if (gVar == null || sVarP1.f1215r || !callbackR0.onPreparePanel(0, sVarP1.f1206i, gVar)) {
            return;
        }
        callbackR0.onMenuOpened(108, sVarP1.f1207j);
        this.G.g();
    }

    private boolean N(boolean z10) {
        return O(z10, true);
    }

    private int N0(int i10) {
        if (i10 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        }
        if (i10 != 9) {
            return i10;
        }
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return 109;
    }

    private boolean O(boolean z10, boolean z11) {
        if (this.f1156g0) {
            return false;
        }
        int iT = T();
        int iY0 = y0(this.f1175z, iT);
        z3.g gVarS = Build.VERSION.SDK_INT < 33 ? S(this.f1175z) : null;
        if (!z11 && gVarS != null) {
            gVarS = o0(this.f1175z.getResources().getConfiguration());
        }
        boolean zY0 = Y0(iY0, gVarS, z10);
        if (iT == 0) {
            n0(this.f1175z).e();
        } else {
            o oVar = this.f1162m0;
            if (oVar != null) {
                oVar.a();
            }
        }
        if (iT == 3) {
            m0(this.f1175z).e();
            return zY0;
        }
        o oVar2 = this.f1163n0;
        if (oVar2 != null) {
            oVar2.a();
        }
        return zY0;
    }

    private void Q() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.Q.findViewById(android.R.id.content);
        View decorView = this.A.getDecorView();
        contentFrameLayout.a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.f1175z.obtainStyledAttributes(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11329y0());
        typedArrayObtainStyledAttributes.getValue(com.android.markdown.migration.ProbeResourceOwners.get_h_j_K0(), contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(com.android.markdown.migration.ProbeResourceOwners.get_h_j_L0(), contentFrameLayout.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes.hasValue(com.android.markdown.migration.ProbeResourceOwners.get_h_j_I0())) {
            typedArrayObtainStyledAttributes.getValue(com.android.markdown.migration.ProbeResourceOwners.get_h_j_I0(), contentFrameLayout.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(com.android.markdown.migration.ProbeResourceOwners.get_h_j_J0())) {
            typedArrayObtainStyledAttributes.getValue(com.android.markdown.migration.ProbeResourceOwners.get_h_j_J0(), contentFrameLayout.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(com.android.markdown.migration.ProbeResourceOwners.get_h_j_G0())) {
            typedArrayObtainStyledAttributes.getValue(com.android.markdown.migration.ProbeResourceOwners.get_h_j_G0(), contentFrameLayout.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(com.android.markdown.migration.ProbeResourceOwners.get_h_j_H0())) {
            typedArrayObtainStyledAttributes.getValue(com.android.markdown.migration.ProbeResourceOwners.get_h_j_H0(), contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private void R(Window window) {
        if (this.A != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof m) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        m mVar = new m(callback);
        this.B = mVar;
        window.setCallback(mVar);
        androidx.appcompat.widget.e1 e1VarU = androidx.appcompat.widget.e1.u(this.f1175z, null, A0);
        Drawable drawableH = e1VarU.h(0);
        if (drawableH != null) {
            window.setBackgroundDrawable(drawableH);
        }
        e1VarU.w();
        this.A = window;
        if (Build.VERSION.SDK_INT < 33 || this.f1172w0 != null) {
            return;
        }
        J(null);
    }

    private boolean R0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.A.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || u0.S((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private int T() {
        int i10 = this.f1158i0;
        return i10 != -100 ? i10 : androidx.appcompat.app.f.m();
    }

    private void V0() {
        if (this.P) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    private void W() {
        o oVar = this.f1162m0;
        if (oVar != null) {
            oVar.a();
        }
        o oVar2 = this.f1163n0;
        if (oVar2 != null) {
            oVar2.a();
        }
    }

    private androidx.appcompat.app.c W0() {
        for (Context baseContext = this.f1175z; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof androidx.appcompat.app.c) {
                return (androidx.appcompat.app.c) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void X0(Configuration configuration) {
        Activity activity = (Activity) this.f1174y;
        if (activity instanceof androidx.lifecycle.p) {
            if (((androidx.lifecycle.p) activity).w().b().f(androidx.lifecycle.l.b.CREATED)) {
                activity.onConfigurationChanged(configuration);
            }
        } else {
            if (!this.f1155f0 || this.f1156g0) {
                return;
            }
            activity.onConfigurationChanged(configuration);
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    private boolean Y0(int i10, z3.g gVar, boolean z10) {
        boolean z11;
        Configuration configurationZ = Z(this.f1175z, i10, gVar, null, false);
        int iL0 = l0(this.f1175z);
        Configuration configuration = this.f1157h0;
        if (configuration == null) {
            configuration = this.f1175z.getResources().getConfiguration();
        }
        int i11 = configuration.uiMode & 48;
        int i12 = configurationZ.uiMode & 48;
        z3.g gVarO0 = o0(configuration);
        z3.g gVarO1 = gVar == null ? null : o0(configurationZ);
        int i13 = i11 != i12 ? ConstantsKt.MINIMUM_BLOCK_SIZE : 0;
        if (gVarO1 != null && !gVarO0.equals(gVarO1)) {
            i13 |= 8196;
        }
        boolean z12 = true;
        if (((~iL0) & i13) != 0 && z10 && this.f1154e0 && (B0 || this.f1155f0)) {
            Object obj = this.f1174y;
            if (!(obj instanceof Activity) || ((Activity) obj).isChild()) {
                z11 = false;
            } else {
                q3.b.l((Activity) this.f1174y);
                z11 = true;
            }
        } else {
            z11 = false;
        }
        if (z11 || i13 == 0) {
            z12 = z11;
        } else {
            a1(i12, gVarO1, (iL0 & i13) == i13, null);
        }
        if (z12) {
            Object obj2 = this.f1174y;
            if (obj2 instanceof androidx.appcompat.app.c) {
                if ((i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    ((androidx.appcompat.app.c) obj2).s0(i10);
                }
                if ((i13 & 4) != 0) {
                    ((androidx.appcompat.app.c) this.f1174y).r0(gVar);
                }
            }
        }
        if (z12 && gVarO1 != null) {
            P0(o0(this.f1175z.getResources().getConfiguration()));
        }
        return z12;
    }

    private Configuration Z(Context context, int i10, z3.g gVar, Configuration configuration, boolean z10) {
        int i11;
        if (i10 == 1) {
            i11 = 16;
        } else if (i10 != 2) {
            i11 = z10 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i11 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i11 | (configuration2.uiMode & (-49));
        if (gVar != null) {
            O0(configuration2, gVar);
        }
        return configuration2;
    }

    private ViewGroup a0() {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.f1175z.obtainStyledAttributes(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11329y0());
        if (!typedArrayObtainStyledAttributes.hasValue(com.android.markdown.migration.ProbeResourceOwners.get_h_j_D0())) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(com.android.markdown.migration.ProbeResourceOwners.get_h_j_M0(), false)) {
            F(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(com.android.markdown.migration.ProbeResourceOwners.get_h_j_D0(), false)) {
            F(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(com.android.markdown.migration.ProbeResourceOwners.get_h_j_E0(), false)) {
            F(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(com.android.markdown.migration.ProbeResourceOwners.get_h_j_F0(), false)) {
            F(10);
        }
        this.Y = typedArrayObtainStyledAttributes.getBoolean(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11334z0(), false);
        typedArrayObtainStyledAttributes.recycle();
        h0();
        this.A.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f1175z);
        if (this.Z) {
            viewGroup = this.X ? (ViewGroup) layoutInflaterFrom.inflate(com.android.markdown.migration.ProbeResourceOwners.get_h_g_f11186o(), (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(com.android.markdown.migration.ProbeResourceOwners.get_h_g_f11185n(), (ViewGroup) null);
        } else if (this.Y) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.android.markdown.migration.ProbeResourceOwners.get_h_g_f11177f(), (ViewGroup) null);
            this.W = false;
            this.V = false;
        } else if (this.V) {
            TypedValue typedValue = new TypedValue();
            this.f1175z.getTheme().resolveAttribute(com.android.markdown.migration.ProbeResourceOwners.get_h_a_f11075d(), typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new androidx.appcompat.view.d(this.f1175z, typedValue.resourceId) : this.f1175z).inflate(com.android.markdown.migration.ProbeResourceOwners.get_h_g_f11187p(), (ViewGroup) null);
            l0 l0Var = (l0) viewGroup.findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_f11161p());
            this.G = l0Var;
            l0Var.setWindowCallback(r0());
            if (this.W) {
                this.G.h(109);
            }
            if (this.T) {
                this.G.h(2);
            }
            if (this.U) {
                this.G.h(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.V + ", windowActionBarOverlay: " + this.W + ", android:windowIsFloating: " + this.Y + ", windowActionModeOverlay: " + this.X + ", windowNoTitle: " + this.Z + " }");
        }
        u0.C0(viewGroup, new b());
        if (this.G == null) {
            this.R = (TextView) viewGroup.findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_M());
        }
        p1.c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_f11147b());
        ViewGroup viewGroup2 = (ViewGroup) this.A.findViewById(android.R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(android.R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.A.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new c());
        return viewGroup;
    }

    private void a1(int i10, z3.g gVar, boolean z10, Configuration configuration) {
        Resources resources = this.f1175z.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i10 | (resources.getConfiguration().uiMode & (-49));
        if (gVar != null) {
            O0(configuration2, gVar);
        }
        resources.updateConfiguration(configuration2, null);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 26) {
            d0.a(resources);
        }
        int i12 = this.f1159j0;
        if (i12 != 0) {
            this.f1175z.setTheme(i12);
            if (i11 >= 23) {
                this.f1175z.getTheme().applyStyle(this.f1159j0, true);
            }
        }
        if (z10 && (this.f1174y instanceof Activity)) {
            X0(configuration2);
        }
    }

    private void c1(View view) {
        view.setBackgroundColor((u0.M(view) & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0 ? r3.a.b(this.f1175z, com.android.markdown.migration.ProbeResourceOwners.get_h_c_f11100b()) : r3.a.b(this.f1175z, com.android.markdown.migration.ProbeResourceOwners.get_h_c_f11099a()));
    }

    private void g0() {
        if (this.P) {
            return;
        }
        this.Q = a0();
        CharSequence charSequenceQ0 = q0();
        if (!TextUtils.isEmpty(charSequenceQ0)) {
            l0 l0Var = this.G;
            if (l0Var != null) {
                l0Var.setWindowTitle(charSequenceQ0);
            } else if (J0() != null) {
                J0().s(charSequenceQ0);
            } else {
                TextView textView = this.R;
                if (textView != null) {
                    textView.setText(charSequenceQ0);
                }
            }
        }
        Q();
        H0(this.Q);
        this.P = true;
        s sVarP0 = p0(0, false);
        if (this.f1156g0) {
            return;
        }
        if (sVarP0 == null || sVarP0.f1207j == null) {
            w0(108);
        }
    }

    private void h0() {
        if (this.A == null) {
            Object obj = this.f1174y;
            if (obj instanceof Activity) {
                R(((Activity) obj).getWindow());
            }
        }
        if (this.A == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    private static Configuration j0(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f10 = configuration.fontScale;
            float f11 = configuration2.fontScale;
            if (f10 != f11) {
                configuration3.fontScale = f11;
            }
            int i10 = configuration.mcc;
            int i11 = configuration2.mcc;
            if (i10 != i11) {
                configuration3.mcc = i11;
            }
            int i12 = configuration.mnc;
            int i13 = configuration2.mnc;
            if (i12 != i13) {
                configuration3.mnc = i13;
            }
            int i14 = Build.VERSION.SDK_INT;
            if (i14 >= 24) {
                j.a(configuration, configuration2, configuration3);
            } else if (!e4.c.a(configuration.locale, configuration2.locale)) {
                configuration3.locale = configuration2.locale;
            }
            int i15 = configuration.touchscreen;
            int i16 = configuration2.touchscreen;
            if (i15 != i16) {
                configuration3.touchscreen = i16;
            }
            int i17 = configuration.keyboard;
            int i18 = configuration2.keyboard;
            if (i17 != i18) {
                configuration3.keyboard = i18;
            }
            int i19 = configuration.keyboardHidden;
            int i20 = configuration2.keyboardHidden;
            if (i19 != i20) {
                configuration3.keyboardHidden = i20;
            }
            int i21 = configuration.navigation;
            int i22 = configuration2.navigation;
            if (i21 != i22) {
                configuration3.navigation = i22;
            }
            int i23 = configuration.navigationHidden;
            int i24 = configuration2.navigationHidden;
            if (i23 != i24) {
                configuration3.navigationHidden = i24;
            }
            int i25 = configuration.orientation;
            int i26 = configuration2.orientation;
            if (i25 != i26) {
                configuration3.orientation = i26;
            }
            int i27 = configuration.screenLayout & 15;
            int i28 = configuration2.screenLayout;
            if (i27 != (i28 & 15)) {
                configuration3.screenLayout |= i28 & 15;
            }
            int i29 = configuration.screenLayout & 192;
            int i30 = configuration2.screenLayout;
            if (i29 != (i30 & 192)) {
                configuration3.screenLayout |= i30 & 192;
            }
            int i31 = configuration.screenLayout & 48;
            int i32 = configuration2.screenLayout;
            if (i31 != (i32 & 48)) {
                configuration3.screenLayout |= i32 & 48;
            }
            int i33 = configuration.screenLayout & 768;
            int i34 = configuration2.screenLayout;
            if (i33 != (i34 & 768)) {
                configuration3.screenLayout |= i34 & 768;
            }
            if (i14 >= 26) {
                k.a(configuration, configuration2, configuration3);
            }
            int i35 = configuration.uiMode & 15;
            int i36 = configuration2.uiMode;
            if (i35 != (i36 & 15)) {
                configuration3.uiMode |= i36 & 15;
            }
            int i37 = configuration.uiMode & 48;
            int i38 = configuration2.uiMode;
            if (i37 != (i38 & 48)) {
                configuration3.uiMode |= i38 & 48;
            }
            int i39 = configuration.screenWidthDp;
            int i40 = configuration2.screenWidthDp;
            if (i39 != i40) {
                configuration3.screenWidthDp = i40;
            }
            int i41 = configuration.screenHeightDp;
            int i42 = configuration2.screenHeightDp;
            if (i41 != i42) {
                configuration3.screenHeightDp = i42;
            }
            int i43 = configuration.smallestScreenWidthDp;
            int i44 = configuration2.smallestScreenWidthDp;
            if (i43 != i44) {
                configuration3.smallestScreenWidthDp = i44;
            }
            h.b(configuration, configuration2, configuration3);
        }
        return configuration3;
    }

    private int l0(Context context) {
        int i10;
        if (!this.f1161l0 && (this.f1174y instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                int i11 = Build.VERSION.SDK_INT;
                if (i11 >= 29) {
                    i10 = 269221888;
                } else {
                    i10 = i11 >= 24 ? 786432 : 0;
                }
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.f1174y.getClass()), i10);
                if (activityInfo != null) {
                    this.f1160k0 = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException e10) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e10);
                this.f1160k0 = 0;
            }
        }
        this.f1161l0 = true;
        return this.f1160k0;
    }

    private o m0(Context context) {
        if (this.f1163n0 == null) {
            this.f1163n0 = new n(context);
        }
        return this.f1163n0;
    }

    private o n0(Context context) {
        if (this.f1162m0 == null) {
            this.f1162m0 = new p(f0.a(context));
        }
        return this.f1162m0;
    }

    private void s0() {
        g0();
        if (this.V && this.D == null) {
            Object obj = this.f1174y;
            if (obj instanceof Activity) {
                this.D = new h0((Activity) this.f1174y, this.W);
            } else if (obj instanceof Dialog) {
                this.D = new h0((Dialog) this.f1174y);
            }
            androidx.appcompat.app.a aVar = this.D;
            if (aVar != null) {
                aVar.q(this.f1167r0);
            }
        }
    }

    private boolean t0(s sVar) {
        View view = sVar.f1206i;
        if (view != null) {
            sVar.f1205h = view;
            return true;
        }
        if (sVar.f1207j == null) {
            return false;
        }
        if (this.I == null) {
            this.I = new t();
        }
        View view2 = (View) sVar.a(this.I);
        sVar.f1205h = view2;
        return view2 != null;
    }

    private boolean u0(s sVar) {
        sVar.d(k0());
        sVar.f1204g = new r(sVar.f1209l);
        sVar.f1200c = 81;
        return true;
    }

    private boolean v0(s sVar) {
        Resources.Theme themeNewTheme;
        Context context = this.f1175z;
        int i10 = sVar.f1198a;
        if ((i10 == 0 || i10 == 108) && this.G != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(com.android.markdown.migration.ProbeResourceOwners.get_h_a_f11075d(), typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(com.android.markdown.migration.ProbeResourceOwners.get_h_a_f11076e(), typedValue, true);
            } else {
                theme.resolveAttribute(com.android.markdown.migration.ProbeResourceOwners.get_h_a_f11076e(), typedValue, true);
                themeNewTheme = null;
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
                dVar.getTheme().setTo(themeNewTheme);
                context = dVar;
            }
        }
        androidx.appcompat.view.menu.g gVar = new androidx.appcompat.view.menu.g(context);
        gVar.R(this);
        sVar.c(gVar);
        return true;
    }

    private void w0(int i10) {
        this.f1165p0 = (1 << i10) | this.f1165p0;
        if (this.f1164o0) {
            return;
        }
        u0.g0(this.A.getDecorView(), this.f1166q0);
        this.f1164o0 = true;
    }

    @Override // androidx.appcompat.app.f
    public void A(Bundle bundle) {
    }

    boolean A0(int i10, KeyEvent keyEvent) {
        if (i10 == 4) {
            this.f1153d0 = (keyEvent.getFlags() & Uuid.SIZE_BITS) != 0;
        } else if (i10 == 82) {
            B0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.f
    public void B() {
        O(true, false);
    }

    @Override // androidx.appcompat.app.f
    public void C() {
        androidx.appcompat.app.a aVarR = r();
        if (aVarR != null) {
            aVarR.r(false);
        }
    }

    boolean C0(int i10, KeyEvent keyEvent) {
        androidx.appcompat.app.a aVarR = r();
        if (aVarR != null && aVarR.n(i10, keyEvent)) {
            return true;
        }
        s sVar = this.f1152c0;
        if (sVar != null && K0(sVar, keyEvent.getKeyCode(), keyEvent, 1)) {
            s sVar2 = this.f1152c0;
            if (sVar2 != null) {
                sVar2.f1211n = true;
            }
            return true;
        }
        if (this.f1152c0 == null) {
            s sVarP0 = p0(0, true);
            L0(sVarP0, keyEvent);
            boolean zK0 = K0(sVarP0, keyEvent.getKeyCode(), keyEvent, 1);
            sVarP0.f1210m = false;
            if (zK0) {
                return true;
            }
        }
        return false;
    }

    boolean D0(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            if (i10 == 82) {
                E0(0, keyEvent);
                return true;
            }
        } else if (z0()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.f
    public boolean F(int i10) {
        int iN0 = N0(i10);
        if (this.Z && iN0 == 108) {
            return false;
        }
        if (this.V && iN0 == 1) {
            this.V = false;
        }
        if (iN0 == 1) {
            V0();
            this.Z = true;
            return true;
        }
        if (iN0 == 2) {
            V0();
            this.T = true;
            return true;
        }
        if (iN0 == 5) {
            V0();
            this.U = true;
            return true;
        }
        if (iN0 == 10) {
            V0();
            this.X = true;
            return true;
        }
        if (iN0 == 108) {
            V0();
            this.V = true;
            return true;
        }
        if (iN0 != 109) {
            return this.A.requestFeature(iN0);
        }
        V0();
        this.W = true;
        return true;
    }

    void F0(int i10) {
        androidx.appcompat.app.a aVarR;
        if (i10 != 108 || (aVarR = r()) == null) {
            return;
        }
        aVarR.h(true);
    }

    @Override // androidx.appcompat.app.f
    public void G(int i10) {
        g0();
        ViewGroup viewGroup = (ViewGroup) this.Q.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f1175z).inflate(i10, viewGroup);
        this.B.c(this.A.getCallback());
    }

    void G0(int i10) {
        if (i10 == 108) {
            androidx.appcompat.app.a aVarR = r();
            if (aVarR != null) {
                aVarR.h(false);
                return;
            }
            return;
        }
        if (i10 == 0) {
            s sVarP0 = p0(i10, true);
            if (sVarP0.f1212o) {
                Y(sVarP0, false);
            }
        }
    }

    @Override // androidx.appcompat.app.f
    public void H(View view) {
        g0();
        ViewGroup viewGroup = (ViewGroup) this.Q.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.B.c(this.A.getCallback());
    }

    void H0(ViewGroup viewGroup) {
    }

    @Override // androidx.appcompat.app.f
    public void I(View view, ViewGroup.LayoutParams layoutParams) {
        g0();
        ViewGroup viewGroup = (ViewGroup) this.Q.findViewById(android.R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.B.c(this.A.getCallback());
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    @Override // androidx.appcompat.app.f
    public void J(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.J(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.f1172w0;
        if (onBackInvokedDispatcher2 != null && (onBackInvokedCallback = this.f1173x0) != null) {
            l.c(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.f1173x0 = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.f1174y;
            if (!(obj instanceof Activity) || ((Activity) obj).getWindow() == null) {
                this.f1172w0 = onBackInvokedDispatcher;
            } else {
                this.f1172w0 = l.a((Activity) this.f1174y);
            }
        } else {
            this.f1172w0 = onBackInvokedDispatcher;
        }
        Z0();
    }

    final androidx.appcompat.app.a J0() {
        return this.D;
    }

    @Override // androidx.appcompat.app.f
    public void K(int i10) {
        this.f1159j0 = i10;
    }

    @Override // androidx.appcompat.app.f
    public final void L(CharSequence charSequence) {
        this.F = charSequence;
        l0 l0Var = this.G;
        if (l0Var != null) {
            l0Var.setWindowTitle(charSequence);
            return;
        }
        if (J0() != null) {
            J0().s(charSequence);
            return;
        }
        TextView textView = this.R;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    void O0(Configuration configuration, z3.g gVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            j.d(configuration, gVar);
        } else {
            h.d(configuration, gVar.d(0));
            h.c(configuration, gVar.d(0));
        }
    }

    public boolean P() {
        return N(true);
    }

    void P0(z3.g gVar) {
        if (Build.VERSION.SDK_INT >= 24) {
            j.c(gVar);
        } else {
            Locale.setDefault(gVar.d(0));
        }
    }

    final boolean Q0() {
        ViewGroup viewGroup;
        return this.P && (viewGroup = this.Q) != null && u0.T(viewGroup);
    }

    z3.g S(Context context) {
        z3.g gVarQ;
        z3.g gVarE;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33 || (gVarQ = androidx.appcompat.app.f.q()) == null) {
            return null;
        }
        z3.g gVarO0 = o0(context.getApplicationContext().getResources().getConfiguration());
        if (i10 >= 24) {
            gVarE = c0.b(gVarQ, gVarO0);
        } else {
            gVarE = gVarQ.f() ? z3.g.e() : z3.g.c(gVarQ.d(0).toString());
        }
        return gVarE.f() ? gVarO0 : gVarE;
    }

    boolean S0() {
        if (this.f1172w0 == null) {
            return false;
        }
        s sVarP0 = p0(0, false);
        return (sVarP0 != null && sVarP0.f1212o) || this.J != null;
    }

    public androidx.appcompat.view.b T0(androidx.appcompat.view.b.a aVar) {
        androidx.appcompat.app.d dVar;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        androidx.appcompat.view.b bVar = this.J;
        if (bVar != null) {
            bVar.c();
        }
        C0020g c0020g = new C0020g(aVar);
        androidx.appcompat.app.a aVarR = r();
        if (aVarR != null) {
            androidx.appcompat.view.b bVarT = aVarR.t(c0020g);
            this.J = bVarT;
            if (bVarT != null && (dVar = this.C) != null) {
                dVar.f(bVarT);
            }
        }
        if (this.J == null) {
            this.J = U0(c0020g);
        }
        Z0();
        return this.J;
    }

    void U(int i10, s sVar, Menu menu) {
        if (menu == null) {
            if (sVar == null && i10 >= 0) {
                s[] sVarArr = this.f1151b0;
                if (i10 < sVarArr.length) {
                    sVar = sVarArr[i10];
                }
            }
            if (sVar != null) {
                menu = sVar.f1207j;
            }
        }
        if ((sVar == null || sVar.f1212o) && !this.f1156g0) {
            this.B.d(this.A.getCallback(), i10, menu);
        }
    }

    androidx.appcompat.view.b U0(androidx.appcompat.view.b.a aVar) {
        androidx.appcompat.view.b bVarP;
        Context dVar;
        androidx.appcompat.app.d dVar2;
        f0();
        androidx.appcompat.view.b bVar = this.J;
        if (bVar != null) {
            bVar.c();
        }
        if (!(aVar instanceof C0020g)) {
            aVar = new C0020g(aVar);
        }
        androidx.appcompat.app.d dVar3 = this.C;
        if (dVar3 == null || this.f1156g0) {
            bVarP = null;
        } else {
            try {
                bVarP = dVar3.p(aVar);
            } catch (AbstractMethodError unused) {
                bVarP = null;
            }
        }
        if (bVarP != null) {
            this.J = bVarP;
        } else {
            if (this.K == null) {
                if (this.Y) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.f1175z.getTheme();
                    theme.resolveAttribute(com.android.markdown.migration.ProbeResourceOwners.get_h_a_f11075d(), typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.f1175z.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        dVar = new androidx.appcompat.view.d(this.f1175z, 0);
                        dVar.getTheme().setTo(themeNewTheme);
                    } else {
                        dVar = this.f1175z;
                    }
                    this.K = new ActionBarContextView(dVar);
                    PopupWindow popupWindow = new PopupWindow(dVar, (AttributeSet) null, com.android.markdown.migration.ProbeResourceOwners.get_h_a_f11077f());
                    this.L = popupWindow;
                    androidx.core.widget.g.b(popupWindow, 2);
                    this.L.setContentView(this.K);
                    this.L.setWidth(-1);
                    dVar.getTheme().resolveAttribute(com.android.markdown.migration.ProbeResourceOwners.get_h_a_f11073b(), typedValue, true);
                    this.K.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, dVar.getResources().getDisplayMetrics()));
                    this.L.setHeight(-2);
                    this.M = new d();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.Q.findViewById(com.android.markdown.migration.ProbeResourceOwners.get_h_f_f11153h());
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(k0()));
                        this.K = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (this.K != null) {
                f0();
                this.K.k();
                androidx.appcompat.view.e eVar = new androidx.appcompat.view.e(this.K.getContext(), this.K, aVar, this.L == null);
                if (aVar.b(eVar, eVar.e())) {
                    eVar.k();
                    this.K.h(eVar);
                    this.J = eVar;
                    if (Q0()) {
                        this.K.setAlpha(0.0f);
                        c1 c1VarB = u0.e(this.K).b(1.0f);
                        this.N = c1VarB;
                        c1VarB.g(new e());
                    } else {
                        this.K.setAlpha(1.0f);
                        this.K.setVisibility(0);
                        if (this.K.getParent() instanceof View) {
                            u0.l0((View) this.K.getParent());
                        }
                    }
                    if (this.L != null) {
                        this.A.getDecorView().post(this.M);
                    }
                } else {
                    this.J = null;
                }
            }
        }
        androidx.appcompat.view.b bVar2 = this.J;
        if (bVar2 != null && (dVar2 = this.C) != null) {
            dVar2.f(bVar2);
        }
        Z0();
        return this.J;
    }

    void V(androidx.appcompat.view.menu.g gVar) {
        if (this.f1150a0) {
            return;
        }
        this.f1150a0 = true;
        this.G.i();
        Window.Callback callbackR0 = r0();
        if (callbackR0 != null && !this.f1156g0) {
            callbackR0.onPanelClosed(108, gVar);
        }
        this.f1150a0 = false;
    }

    void X(int i10) {
        Y(p0(i10, true), true);
    }

    void Y(s sVar, boolean z10) {
        ViewGroup viewGroup;
        l0 l0Var;
        if (z10 && sVar.f1198a == 0 && (l0Var = this.G) != null && l0Var.b()) {
            V(sVar.f1207j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f1175z.getSystemService("window");
        if (windowManager != null && sVar.f1212o && (viewGroup = sVar.f1204g) != null) {
            windowManager.removeView(viewGroup);
            if (z10) {
                U(sVar.f1198a, sVar, null);
            }
        }
        sVar.f1210m = false;
        sVar.f1211n = false;
        sVar.f1212o = false;
        sVar.f1205h = null;
        sVar.f1214q = true;
        if (this.f1152c0 == sVar) {
            this.f1152c0 = null;
        }
        if (sVar.f1198a == 0) {
            Z0();
        }
    }

    void Z0() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean zS0 = S0();
            if (zS0 && this.f1173x0 == null) {
                this.f1173x0 = l.b(this.f1172w0, this);
            } else {
                if (zS0 || (onBackInvokedCallback = this.f1173x0) == null) {
                    return;
                }
                l.c(this.f1172w0, onBackInvokedCallback);
            }
        }
    }

    @Override // androidx.appcompat.view.menu.g.a
    public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
        s sVarI0;
        Window.Callback callbackR0 = r0();
        if (callbackR0 == null || this.f1156g0 || (sVarI0 = i0(gVar.D())) == null) {
            return false;
        }
        return callbackR0.onMenuItemSelected(sVarI0.f1198a, menuItem);
    }

    @Override // androidx.appcompat.view.menu.g.a
    public void b(androidx.appcompat.view.menu.g gVar) {
        M0(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View b0(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z10;
        if (this.f1170u0 == null) {
            String string = this.f1175z.obtainStyledAttributes(com.android.markdown.migration.ProbeResourceOwners.get_h_j_f11329y0()).getString(com.android.markdown.migration.ProbeResourceOwners.get_h_j_C0());
            if (string == null) {
                this.f1170u0 = new x();
            } else {
                try {
                    this.f1170u0 = (x) this.f1175z.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f1170u0 = new x();
                }
            }
        }
        boolean z11 = f1149z0;
        boolean zR0 = false;
        if (z11) {
            if (this.f1171v0 == null) {
                this.f1171v0 = new b0();
            }
            if (this.f1171v0.a(attributeSet)) {
                z10 = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    zR0 = R0((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zR0 = true;
                }
                z10 = zR0;
            }
        } else {
            z10 = false;
        }
        return this.f1170u0.r(view, str, context, attributeSet, z10, z11, true, o1.c());
    }

    final int b1(u1 u1Var, Rect rect) {
        int iL;
        boolean z10;
        boolean z11;
        if (u1Var != null) {
            iL = u1Var.l();
        } else {
            iL = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.K;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z10 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.K.getLayoutParams();
            boolean z12 = true;
            if (this.K.isShown()) {
                if (this.f1168s0 == null) {
                    this.f1168s0 = new Rect();
                    this.f1169t0 = new Rect();
                }
                Rect rect2 = this.f1168s0;
                Rect rect3 = this.f1169t0;
                if (u1Var == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(u1Var.j(), u1Var.l(), u1Var.k(), u1Var.i());
                }
                p1.a(this.Q, rect2, rect3);
                int i10 = rect2.top;
                int i11 = rect2.left;
                int i12 = rect2.right;
                u1 u1VarJ = u0.J(this.Q);
                int iJ = u1VarJ == null ? 0 : u1VarJ.j();
                int iK = u1VarJ == null ? 0 : u1VarJ.k();
                if (marginLayoutParams.topMargin == i10 && marginLayoutParams.leftMargin == i11 && marginLayoutParams.rightMargin == i12) {
                    z11 = false;
                } else {
                    marginLayoutParams.topMargin = i10;
                    marginLayoutParams.leftMargin = i11;
                    marginLayoutParams.rightMargin = i12;
                    z11 = true;
                }
                if (i10 <= 0 || this.S != null) {
                    View view = this.S;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i13 = marginLayoutParams2.height;
                        int i14 = marginLayoutParams.topMargin;
                        if (i13 != i14 || marginLayoutParams2.leftMargin != iJ || marginLayoutParams2.rightMargin != iK) {
                            marginLayoutParams2.height = i14;
                            marginLayoutParams2.leftMargin = iJ;
                            marginLayoutParams2.rightMargin = iK;
                            this.S.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f1175z);
                    this.S = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iJ;
                    layoutParams.rightMargin = iK;
                    this.Q.addView(this.S, -1, layoutParams);
                }
                View view3 = this.S;
                z12 = view3 != null;
                if (z12 && view3.getVisibility() != 0) {
                    c1(this.S);
                }
                if (!this.X && z12) {
                    iL = 0;
                }
                z10 = z12;
                z12 = z11;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z10 = false;
            } else {
                z10 = false;
                z12 = false;
            }
            if (z12) {
                this.K.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.S;
        if (view4 != null) {
            view4.setVisibility(z10 ? 0 : 8);
        }
        return iL;
    }

    void c0() {
        androidx.appcompat.view.menu.g gVar;
        l0 l0Var = this.G;
        if (l0Var != null) {
            l0Var.i();
        }
        if (this.L != null) {
            this.A.getDecorView().removeCallbacks(this.M);
            if (this.L.isShowing()) {
                try {
                    this.L.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.L = null;
        }
        f0();
        s sVarP0 = p0(0, false);
        if (sVarP0 == null || (gVar = sVarP0.f1207j) == null) {
            return;
        }
        gVar.close();
    }

    boolean d0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f1174y;
        if (((obj instanceof f4.t.a) || (obj instanceof w)) && (decorView = this.A.getDecorView()) != null && f4.t.d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.B.b(this.A.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? A0(keyCode, keyEvent) : D0(keyCode, keyEvent);
    }

    @Override // androidx.appcompat.app.f
    public void e(View view, ViewGroup.LayoutParams layoutParams) {
        g0();
        ((ViewGroup) this.Q.findViewById(android.R.id.content)).addView(view, layoutParams);
        this.B.c(this.A.getCallback());
    }

    void e0(int i10) {
        s sVarP0;
        s sVarP1 = p0(i10, true);
        if (sVarP1.f1207j != null) {
            Bundle bundle = new Bundle();
            sVarP1.f1207j.Q(bundle);
            if (bundle.size() > 0) {
                sVarP1.f1216s = bundle;
            }
            sVarP1.f1207j.d0();
            sVarP1.f1207j.clear();
        }
        sVarP1.f1215r = true;
        sVarP1.f1214q = true;
        if ((i10 != 108 && i10 != 0) || this.G == null || (sVarP0 = p0(0, false)) == null) {
            return;
        }
        sVarP0.f1210m = false;
        L0(sVarP0, null);
    }

    void f0() {
        c1 c1Var = this.N;
        if (c1Var != null) {
            c1Var.c();
        }
    }

    @Override // androidx.appcompat.app.f
    public Context g(Context context) {
        Context context2;
        this.f1154e0 = true;
        int iY0 = y0(context, T());
        if (androidx.appcompat.app.f.u(context)) {
            androidx.appcompat.app.f.M(context);
        }
        z3.g gVarS = S(context);
        if (C0 && (context instanceof ContextThemeWrapper)) {
            context2 = context;
            try {
                q.a((ContextThemeWrapper) context2, Z(context2, iY0, gVarS, null, false));
                return context2;
            } catch (IllegalStateException unused) {
            }
        } else {
            context2 = context;
        }
        if (context2 instanceof androidx.appcompat.view.d) {
            try {
                ((androidx.appcompat.view.d) context2).a(Z(context2, iY0, gVarS, null, false));
                return context2;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!B0) {
            return super.g(context2);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = h.a(context2, configuration).getResources().getConfiguration();
        Configuration configuration3 = context2.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration configurationZ = Z(context2, iY0, gVarS, !configuration2.equals(configuration3) ? j0(configuration2, configuration3) : null, true);
        androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context2, com.android.markdown.migration.ProbeResourceOwners.get_h_i_f11206c());
        dVar.a(configurationZ);
        try {
            if (context2.getTheme() != null) {
                t3.h.f.a(dVar.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.g(dVar);
    }

    s i0(Menu menu) {
        s[] sVarArr = this.f1151b0;
        int length = sVarArr != null ? sVarArr.length : 0;
        for (int i10 = 0; i10 < length; i10++) {
            s sVar = sVarArr[i10];
            if (sVar != null && sVar.f1207j == menu) {
                return sVar;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.app.f
    public View j(int i10) {
        g0();
        return this.A.findViewById(i10);
    }

    final Context k0() {
        androidx.appcompat.app.a aVarR = r();
        Context contextJ = aVarR != null ? aVarR.j() : null;
        return contextJ == null ? this.f1175z : contextJ;
    }

    @Override // androidx.appcompat.app.f
    public Context l() {
        return this.f1175z;
    }

    @Override // androidx.appcompat.app.f
    public int n() {
        return this.f1158i0;
    }

    z3.g o0(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? j.b(configuration) : z3.g.c(i.b(configuration.locale));
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return b0(view, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.f
    public MenuInflater p() {
        if (this.E == null) {
            s0();
            androidx.appcompat.app.a aVar = this.D;
            this.E = new androidx.appcompat.view.g(aVar != null ? aVar.j() : this.f1175z);
        }
        return this.E;
    }

    protected s p0(int i10, boolean z10) {
        s[] sVarArr = this.f1151b0;
        if (sVarArr == null || sVarArr.length <= i10) {
            s[] sVarArr2 = new s[i10 + 1];
            if (sVarArr != null) {
                System.arraycopy(sVarArr, 0, sVarArr2, 0, sVarArr.length);
            }
            this.f1151b0 = sVarArr2;
            sVarArr = sVarArr2;
        }
        s sVar = sVarArr[i10];
        if (sVar != null) {
            return sVar;
        }
        s sVar2 = new s(i10);
        sVarArr[i10] = sVar2;
        return sVar2;
    }

    final CharSequence q0() {
        Object obj = this.f1174y;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.F;
    }

    @Override // androidx.appcompat.app.f
    public androidx.appcompat.app.a r() {
        s0();
        return this.D;
    }

    final Window.Callback r0() {
        return this.A.getCallback();
    }

    @Override // androidx.appcompat.app.f
    public void s() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f1175z);
        if (layoutInflaterFrom.getFactory() == null) {
            f4.u.a(layoutInflaterFrom, this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof g) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // androidx.appcompat.app.f
    public void t() {
        if (J0() == null || r().k()) {
            return;
        }
        w0(0);
    }

    @Override // androidx.appcompat.app.f
    public void v(Configuration configuration) {
        androidx.appcompat.app.a aVarR;
        if (this.V && this.P && (aVarR = r()) != null) {
            aVarR.l(configuration);
        }
        androidx.appcompat.widget.k.b().g(this.f1175z);
        this.f1157h0 = new Configuration(this.f1175z.getResources().getConfiguration());
        O(false, false);
    }

    @Override // androidx.appcompat.app.f
    public void w(Bundle bundle) {
        String strC;
        this.f1154e0 = true;
        N(false);
        h0();
        Object obj = this.f1174y;
        if (obj instanceof Activity) {
            try {
                strC = q3.i.c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                strC = null;
            }
            if (strC != null) {
                androidx.appcompat.app.a aVarJ0 = J0();
                if (aVarJ0 == null) {
                    this.f1167r0 = true;
                } else {
                    aVarJ0.q(true);
                }
            }
            androidx.appcompat.app.f.d(this);
        }
        this.f1157h0 = new Configuration(this.f1175z.getResources().getConfiguration());
        this.f1155f0 = true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    @Override // androidx.appcompat.app.f
    public void x() {
        if (this.f1174y instanceof Activity) {
            androidx.appcompat.app.f.D(this);
        }
        if (this.f1164o0) {
            this.A.getDecorView().removeCallbacks(this.f1166q0);
        }
        this.f1156g0 = true;
        if (this.f1158i0 != -100) {
            Object obj = this.f1174y;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f1148y0.put(this.f1174y.getClass().getName(), Integer.valueOf(this.f1158i0));
            } else {
                f1148y0.remove(this.f1174y.getClass().getName());
            }
        } else {
            f1148y0.remove(this.f1174y.getClass().getName());
        }
        androidx.appcompat.app.a aVar = this.D;
        if (aVar != null) {
            aVar.m();
        }
        W();
    }

    public boolean x0() {
        return this.O;
    }

    @Override // androidx.appcompat.app.f
    public void y(Bundle bundle) {
        g0();
    }

    int y0(Context context, int i10) {
        if (i10 == -100) {
            return -1;
        }
        if (i10 != -1) {
            if (i10 == 0) {
                if (Build.VERSION.SDK_INT < 23 || ((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return n0(context).c();
                }
                return -1;
            }
            if (i10 != 1 && i10 != 2) {
                if (i10 == 3) {
                    return m0(context).c();
                }
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
        }
        return i10;
    }

    @Override // androidx.appcompat.app.f
    public void z() {
        androidx.appcompat.app.a aVarR = r();
        if (aVarR != null) {
            aVarR.r(true);
        }
    }

    boolean z0() {
        boolean z10 = this.f1153d0;
        this.f1153d0 = false;
        s sVarP0 = p0(0, false);
        if (sVarP0 != null && sVarP0.f1212o) {
            if (!z10) {
                Y(sVarP0, true);
            }
            return true;
        }
        androidx.appcompat.view.b bVar = this.J;
        if (bVar != null) {
            bVar.c();
            return true;
        }
        androidx.appcompat.app.a aVarR = r();
        return aVarR != null && aVarR.g();
    }

    g(Dialog dialog, androidx.appcompat.app.d dVar) {
        this(dialog.getContext(), dialog.getWindow(), dVar, dialog);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    private g(Context context, Window window, androidx.appcompat.app.d dVar, Object obj) {
        androidx.appcompat.app.c cVarW0;
        this.N = null;
        this.O = true;
        this.f1158i0 = -100;
        this.f1166q0 = new a();
        this.f1175z = context;
        this.C = dVar;
        this.f1174y = obj;
        if (this.f1158i0 == -100 && (obj instanceof Dialog) && (cVarW0 = W0()) != null) {
            this.f1158i0 = cVarW0.m0().n();
        }
        if (this.f1158i0 == -100) {
            e1 e1Var = f1148y0;
            Integer num = (Integer) e1Var.get(obj.getClass().getName());
            if (num != null) {
                this.f1158i0 = num.intValue();
                e1Var.remove(obj.getClass().getName());
            }
        }
        if (window != null) {
            R(window);
        }
        androidx.appcompat.widget.k.h();
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class m extends androidx.appcompat.view.i {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f1186q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f1187r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private boolean f1188s;

        m(Window.Callback callback) {
            super(callback);
        }

        public boolean b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.f1187r = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.f1187r = false;
            }
        }

        public void c(Window.Callback callback) {
            try {
                this.f1186q = true;
                callback.onContentChanged();
            } finally {
                this.f1186q = false;
            }
        }

        public void d(Window.Callback callback, int i10, Menu menu) {
            try {
                this.f1188s = true;
                callback.onPanelClosed(i10, menu);
            } finally {
                this.f1188s = false;
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            if (this.f1187r) {
                return a().dispatchKeyEvent(keyEvent);
            }
            return g.this.d0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || g.this.C0(keyEvent.getKeyCode(), keyEvent);
        }

        final ActionMode e(ActionMode.Callback callback) {
            androidx.appcompat.view.f.a aVar = new androidx.appcompat.view.f.a(g.this.f1175z, callback);
            androidx.appcompat.view.b bVarT0 = g.this.T0(aVar);
            if (bVarT0 != null) {
                return aVar.e(bVarT0);
            }
            return null;
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
            if (this.f1186q) {
                a().onContentChanged();
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i10, Menu menu) {
            if (i10 != 0 || (menu instanceof androidx.appcompat.view.menu.g)) {
                return super.onCreatePanelMenu(i10, menu);
            }
            return false;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public View onCreatePanelView(int i10) {
            return super.onCreatePanelView(i10);
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onMenuOpened(int i10, Menu menu) {
            super.onMenuOpened(i10, menu);
            g.this.F0(i10);
            return true;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public void onPanelClosed(int i10, Menu menu) {
            if (this.f1188s) {
                a().onPanelClosed(i10, menu);
            } else {
                super.onPanelClosed(i10, menu);
                g.this.G0(i10);
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onPreparePanel(int i10, View view, Menu menu) {
            androidx.appcompat.view.menu.g gVar = menu instanceof androidx.appcompat.view.menu.g ? (androidx.appcompat.view.menu.g) menu : null;
            if (i10 == 0 && gVar == null) {
                return false;
            }
            if (gVar != null) {
                gVar.a0(true);
            }
            boolean zOnPreparePanel = super.onPreparePanel(i10, view, menu);
            if (gVar != null) {
                gVar.a0(false);
            }
            return zOnPreparePanel;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List list, Menu menu, int i10) {
            androidx.appcompat.view.menu.g gVar;
            s sVarP0 = g.this.p0(0, true);
            if (sVarP0 == null || (gVar = sVarP0.f1207j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i10);
            } else {
                super.onProvideKeyboardShortcuts(list, gVar, i10);
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            return g.this.x0() ? e(callback) : super.onWindowStartingActionMode(callback);
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i10) {
            if (g.this.x0() && i10 == 0) {
                return e(callback);
            }
            return super.onWindowStartingActionMode(callback, i10);
        }
    }
}
