package androidx.compose.ui.platform;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final x0.g3 f3052a = x0.j0.h(null, a.f3058q, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x0.g3 f3053b = x0.j0.j(b.f3059q);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final x0.g3 f3054c = x0.j0.i(e.f3062q);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final x0.g3 f3055d = x0.j0.j(c.f3060q);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final x0.g3 f3056e = x0.j0.j(d.f3061q);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final x0.g3 f3057f = x0.j0.j(f.f3063q);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f3058q = new a();

        a() {
            super(0);
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Configuration b() {
            r0.l("LocalConfiguration");
            throw new y8.k();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f3059q = new b();

        b() {
            super(0);
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Context b() {
            r0.l("LocalContext");
            throw new y8.k();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends m9.v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final c f3060q = new c();

        c() {
            super(0);
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final o2.b b() {
            r0.l("LocalImageVectorCache");
            throw new y8.k();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends m9.v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final d f3061q = new d();

        d() {
            super(0);
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final o2.d b() {
            r0.l("LocalResourceIdCache");
            throw new y8.k();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final e f3062q = new e();

        e() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Resources m(x0.g0 g0Var) {
            g0Var.a(r0.f());
            return ((Context) g0Var.a(r0.g())).getResources();
        }

        @Override
        public Object m(Object codexArg1) {
            return m((x0.g0) codexArg1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class f extends m9.v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final f f3063q = new f();

        f() {
            super(0);
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View b() {
            r0.l("LocalView");
            throw new y8.k();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class g extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ x0.g2 f3064q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(x0.g2 g2Var) {
            super(1);
            this.f3064q = g2Var;
        }

        public final void a(Configuration configuration) {
            r0.c(this.f3064q, new Configuration(configuration));
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((Configuration) obj);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class h extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ __NativeAlias_g2_7ca6ee f3065q;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a implements x0.__NativeAlias_x0_2c7c1a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ __NativeAlias_g2_7ca6ee f3066a;

            public a(__NativeAlias_g2_7ca6ee g2Var) {
                this.f3066a = g2Var;
            }


            public void a() {
                this.f3066a.e();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(__NativeAlias_g2_7ca6ee g2Var) {
            super(1);
            this.f3065q = g2Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final x0.__NativeAlias_x0_2c7c1a m(x0.__NativeAlias_y0_2c7c1a y0Var) {
            return new a(this.f3065q);
        }

        @Override
        public Object m(Object codexArg1) {
            return m((x0.__NativeAlias_y0_2c7c1a) codexArg1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class i extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ AndroidComposeView f3067q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ y0 f3068r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ l9.p f3069s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(AndroidComposeView androidComposeView, y0 y0Var, l9.p pVar) {
            super(2);
            this.f3067q = androidComposeView;
            this.f3068r = y0Var;
            this.f3069s = pVar;
        }

        public final void a(x0.o oVar, int i10) {
            if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(1059770793, i10, -1, "androidx.compose.ui.platform.ProvideAndroidCompositionLocals.<anonymous> (AndroidCompositionLocals.android.kt:144)");
            }
            c2.a(this.f3067q, this.f3068r, this.f3069s, oVar, 0);
            if (x0.y.L()) {
                x0.y.T();
            }
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((x0.o) obj, ((Number) obj2).intValue());
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class j extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ AndroidComposeView f3070q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ l9.p f3071r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ int f3072s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(AndroidComposeView androidComposeView, l9.p pVar, int i10) {
            super(2);
            this.f3070q = androidComposeView;
            this.f3071r = pVar;
            this.f3072s = i10;
        }

        public final void a(x0.o oVar, int i10) {
            r0.a(this.f3070q, this.f3071r, oVar, x0.l3.a(this.f3072s | 1));
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((x0.o) obj, ((Number) obj2).intValue());
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class k extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Context f3073q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ l f3074r;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a implements x0.__NativeAlias_x0_2c7c1a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Context f3075a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l f3076b;

            public a(Context context, l lVar) {
                this.f3075a = context;
                this.f3076b = lVar;
            }


            public void a() {
                this.f3075a.getApplicationContext().unregisterComponentCallbacks(this.f3076b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(Context context, l lVar) {
            super(1);
            this.f3073q = context;
            this.f3074r = lVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final x0.__NativeAlias_x0_2c7c1a m(x0.__NativeAlias_y0_2c7c1a y0Var) {
            this.f3073q.getApplicationContext().registerComponentCallbacks(this.f3074r);
            return new a(this.f3073q, this.f3074r);
        }

        @Override
        public Object m(Object codexArg1) {
            return m((x0.__NativeAlias_y0_2c7c1a) codexArg1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class l implements ComponentCallbacks2 {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Configuration f3077p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ o2.b f3078q;

        l(Configuration configuration, o2.b bVar) {
            this.f3077p = configuration;
            this.f3078q = bVar;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
            this.f3078q.c(this.f3077p.updateFrom(configuration));
            this.f3077p.setTo(configuration);
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
            this.f3078q.a();
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i10) {
            this.f3078q.a();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class m extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Context f3079q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ n f3080r;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a implements x0.__NativeAlias_x0_2c7c1a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Context f3081a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ n f3082b;

            public a(Context context, n nVar) {
                this.f3081a = context;
                this.f3082b = nVar;
            }


            public void a() {
                this.f3081a.getApplicationContext().unregisterComponentCallbacks(this.f3082b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(Context context, n nVar) {
            super(1);
            this.f3079q = context;
            this.f3080r = nVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final x0.__NativeAlias_x0_2c7c1a m(x0.__NativeAlias_y0_2c7c1a y0Var) {
            this.f3079q.getApplicationContext().registerComponentCallbacks(this.f3080r);
            return new a(this.f3079q, this.f3080r);
        }

        @Override
        public Object m(Object codexArg1) {
            return m((x0.__NativeAlias_y0_2c7c1a) codexArg1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class n implements ComponentCallbacks2 {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ o2.d f3083p;

        n(o2.d dVar) {
            this.f3083p = dVar;
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
            this.f3083p.a();
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
            this.f3083p.a();
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i10) {
            this.f3083p.a();
        }
    }

    public static final void a(AndroidComposeView androidComposeView, l9.p pVar, x0.o oVar, int i10) {
        int i11;
        x0.o oVarP = oVar.p(-520299287);
        if ((i10 & 6) == 0) {
            i11 = (oVarP.l(androidComposeView) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= oVarP.l(pVar) ? 32 : 16;
        }
        if (oVarP.C((i11 & 19) != 18, i11 & 1)) {
            if (x0.y.L()) {
                x0.y.U(-520299287, i11, -1, "androidx.compose.ui.platform.ProvideAndroidCompositionLocals (AndroidCompositionLocals.android.kt:99)");
            }
            Context context = androidComposeView.getContext();
            Object objG = oVarP.g();
            x0.o.a aVar = x0.o.f22761a;
            if (objG == aVar.a()) {
                objG = x0.a5.f(new Configuration(context.getResources().getConfiguration()), x0.a5.n());
                oVarP.L(objG);
            }
            x0.g2 g2Var = (x0.g2) objG;
            Object objG2 = oVarP.g();
            if (objG2 == aVar.a()) {
                objG2 = new g(g2Var);
                oVarP.L(objG2);
            }
            androidComposeView.setConfigurationChangeObserver((l9.l) objG2);
            Object objG3 = oVarP.g();
            if (objG3 == aVar.a()) {
                objG3 = new y0(context);
                oVarP.L(objG3);
            }
            y0 y0Var = (y0) objG3;
            AndroidComposeView.b viewTreeOwners = androidComposeView.getViewTreeOwners();
            if (viewTreeOwners == null) {
                throw new IllegalStateException("Called when the ViewTreeOwnersAvailability is not yet in Available state");
            }
            Object objG4 = oVarP.g();
            if (objG4 == aVar.a()) {
                objG4 = __NativeAlias_i2_7ca6ee.b(androidComposeView, viewTreeOwners.b());
                oVarP.L(objG4);
            }
            __NativeAlias_g2_7ca6ee g2Var2 = (__NativeAlias_g2_7ca6ee) objG4;
            y8.n0 n0Var = y8.n0.f23721a;
            boolean zL = oVarP.l(g2Var2);
            Object objG5 = oVarP.g();
            if (zL || objG5 == aVar.a()) {
                objG5 = new h(g2Var2);
                oVarP.L(objG5);
            }
            x0.b1.b(n0Var, (l9.l) objG5, oVarP, 6);
            Object objG6 = oVarP.g();
            if (objG6 == aVar.a()) {
                objG6 = __NativeAlias_t2_7ca6ee.f3117a.a(context) ? new __NativeAlias_d2_7ca6ee(androidComposeView.getView()) : new g3();
                oVarP.L(objG6);
            }
            x0.j0.d(new x0.h3[]{f3052a.d(b(g2Var)), f3053b.d(context), p5.b.c().d(viewTreeOwners.a()), a6.b.c().d(viewTreeOwners.b()), g1.j.g().d(g2Var2), f3057f.d(androidComposeView.getView()), f3055d.d(m(context, b(g2Var), oVarP, 0)), f3056e.d(n(context, oVarP, 0)), c2.l().d(Boolean.valueOf(((Boolean) oVarP.A(c2.m())).booleanValue() | androidComposeView.getScrollCaptureInProgress$ui_release())), c2.h().d((y1.a) objG6)}, migration.probe.alias.__NativeAliasF1G.e(1059770793, true, new i(androidComposeView, y0Var, pVar), oVarP, 54), oVarP, x0.h3.f22623i | 48);
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVarP.z();
        }
        x0.g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new j(androidComposeView, pVar, i10));
        }
    }

    private static final Configuration b(x0.g2 g2Var) {
        return (Configuration) g2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(x0.g2 g2Var, Configuration configuration) {
        g2Var.setValue(configuration);
    }

    public static final x0.g3 f() {
        return f3052a;
    }

    public static final x0.g3 g() {
        return f3053b;
    }

    public static final x0.g3 h() {
        return f3055d;
    }

    public static final x0.g3 i() {
        return f3056e;
    }

    public static final x0.g3 j() {
        return f3054c;
    }

    public static final x0.g3 k() {
        return f3057f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void l(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }

    private static final o2.b m(Context context, Configuration configuration, x0.o oVar, int i10) {
        if (x0.y.L()) {
            x0.y.U(-485908294, i10, -1, "androidx.compose.ui.platform.obtainImageVectorCache (AndroidCompositionLocals.android.kt:180)");
        }
        Object objG = oVar.g();
        x0.o.a aVar = x0.o.f22761a;
        if (objG == aVar.a()) {
            objG = new o2.b();
            oVar.L(objG);
        }
        o2.b bVar = (o2.b) objG;
        Object objG2 = oVar.g();
        Object obj = objG2;
        if (objG2 == aVar.a()) {
            Configuration configuration2 = new Configuration();
            if (configuration != null) {
                configuration2.setTo(configuration);
            }
            oVar.L(configuration2);
            obj = configuration2;
        }
        Configuration configuration3 = (Configuration) obj;
        Object objG3 = oVar.g();
        if (objG3 == aVar.a()) {
            objG3 = new l(configuration3, bVar);
            oVar.L(objG3);
        }
        l lVar = (l) objG3;
        boolean zL = oVar.l(context);
        Object objG4 = oVar.g();
        if (zL || objG4 == aVar.a()) {
            objG4 = new k(context, lVar);
            oVar.L(objG4);
        }
        x0.b1.b(bVar, (l9.l) objG4, oVar, 0);
        if (x0.y.L()) {
            x0.y.T();
        }
        return bVar;
    }

    private static final o2.d n(Context context, x0.o oVar, int i10) {
        if (x0.y.L()) {
            x0.y.U(-1348507246, i10, -1, "androidx.compose.ui.platform.obtainResourceIdCache (AndroidCompositionLocals.android.kt:150)");
        }
        Object objG = oVar.g();
        x0.o.a aVar = x0.o.f22761a;
        if (objG == aVar.a()) {
            objG = new o2.d();
            oVar.L(objG);
        }
        o2.d dVar = (o2.d) objG;
        Object objG2 = oVar.g();
        if (objG2 == aVar.a()) {
            objG2 = new n(dVar);
            oVar.L(objG2);
        }
        n nVar = (n) objG2;
        boolean zL = oVar.l(context);
        Object objG3 = oVar.g();
        if (zL || objG3 == aVar.a()) {
            objG3 = new m(context, nVar);
            oVar.L(objG3);
        }
        x0.b1.b(dVar, (l9.l) objG3, oVar, 0);
        if (x0.y.L()) {
            x0.y.T();
        }
        return dVar;
    }
}
