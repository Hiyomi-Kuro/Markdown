package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.m0;
import f4.c1;
import f4.d1;
import f4.e1;
import f4.f1;
import f4.u0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class h0 extends androidx.appcompat.app.a implements ActionBarOverlayLayout.d {
    private static final Interpolator D = new AccelerateInterpolator();
    private static final Interpolator E = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f1218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f1219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Activity f1220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ActionBarOverlayLayout f1221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ActionBarContainer f1222e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    m0 f1223f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ActionBarContextView f1224g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    View f1225h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f1228k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    d f1229l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    androidx.appcompat.view.b f1230m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    androidx.appcompat.view.b.a f1231n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f1232o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f1234q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f1237t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f1238u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f1239v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    androidx.appcompat.view.__NativeAlias_h_1bc17e f1241x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f1242y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    boolean f1243z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList f1226i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f1227j = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ArrayList f1233p = new ArrayList();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f1235r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    boolean f1236s = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f1240w = true;
    final d1 A = new a();
    final d1 B = new b();
    final f1 C = new c();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends e1 {
        a() {
        }

        @Override // f4.d1
        public void b(View view) {
            View view2;
            h0 h0Var = h0.this;
            if (h0Var.f1236s && (view2 = h0Var.f1225h) != null) {
                view2.setTranslationY(0.0f);
                h0.this.f1222e.setTranslationY(0.0f);
            }
            h0.this.f1222e.setVisibility(8);
            h0.this.f1222e.setTransitioning(false);
            h0 h0Var2 = h0.this;
            h0Var2.f1241x = null;
            h0Var2.w();
            ActionBarOverlayLayout actionBarOverlayLayout = h0.this.f1221d;
            if (actionBarOverlayLayout != null) {
                u0.l0(actionBarOverlayLayout);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b extends e1 {
        b() {
        }

        @Override // f4.d1
        public void b(View view) {
            h0 h0Var = h0.this;
            h0Var.f1241x = null;
            h0Var.f1222e.requestLayout();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class c implements f1 {
        c() {
        }

        @Override // f4.f1
        public void a(View view) {
            ((View) h0.this.f1222e.getParent()).invalidate();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public class d extends androidx.appcompat.view.b implements androidx.appcompat.view.menu.g.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final Context f1247r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final androidx.appcompat.view.menu.g f1248s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private androidx.appcompat.view.b.a f1249t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private WeakReference f1250u;

        public d(Context context, androidx.appcompat.view.b.a aVar) {
            this.f1247r = context;
            this.f1249t = aVar;
            androidx.appcompat.view.menu.g gVarS = new androidx.appcompat.view.menu.g(context).S(1);
            this.f1248s = gVarS;
            gVarS.R(this);
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            androidx.appcompat.view.b.a aVar = this.f1249t;
            if (aVar != null) {
                return aVar.d(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void b(androidx.appcompat.view.menu.g gVar) {
            if (this.f1249t == null) {
                return;
            }
            k();
            h0.this.f1224g.l();
        }

        @Override // androidx.appcompat.view.b
        public void c() {
            h0 h0Var = h0.this;
            if (h0Var.f1229l != this) {
                return;
            }
            if (h0.v(h0Var.f1237t, h0Var.f1238u, false)) {
                this.f1249t.a(this);
            } else {
                h0 h0Var2 = h0.this;
                h0Var2.f1230m = this;
                h0Var2.f1231n = this.f1249t;
            }
            this.f1249t = null;
            h0.this.u(false);
            h0.this.f1224g.g();
            h0 h0Var3 = h0.this;
            h0Var3.f1221d.setHideOnContentScrollEnabled(h0Var3.f1243z);
            h0.this.f1229l = null;
        }

        @Override // androidx.appcompat.view.b
        public View d() {
            WeakReference weakReference = this.f1250u;
            if (weakReference != null) {
                return (View) weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.view.b
        public Menu e() {
            return this.f1248s;
        }

        @Override // androidx.appcompat.view.b
        public MenuInflater f() {
            return new androidx.appcompat.view.g(this.f1247r);
        }

        @Override // androidx.appcompat.view.b
        public CharSequence g() {
            return h0.this.f1224g.getSubtitle();
        }

        @Override // androidx.appcompat.view.b
        public CharSequence i() {
            return h0.this.f1224g.getTitle();
        }

        @Override // androidx.appcompat.view.b
        public void k() {
            if (h0.this.f1229l != this) {
                return;
            }
            this.f1248s.d0();
            try {
                this.f1249t.c(this, this.f1248s);
            } finally {
                this.f1248s.c0();
            }
        }

        @Override // androidx.appcompat.view.b
        public boolean l() {
            return h0.this.f1224g.j();
        }

        @Override // androidx.appcompat.view.b
        public void m(View view) {
            h0.this.f1224g.setCustomView(view);
            this.f1250u = new WeakReference(view);
        }

        @Override // androidx.appcompat.view.b
        public void n(int i10) {
            o(h0.this.f1218a.getResources().getString(i10));
        }

        @Override // androidx.appcompat.view.b
        public void o(CharSequence charSequence) {
            h0.this.f1224g.setSubtitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void q(int i10) {
            r(h0.this.f1218a.getResources().getString(i10));
        }

        @Override // androidx.appcompat.view.b
        public void r(CharSequence charSequence) {
            h0.this.f1224g.setTitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void s(boolean z10) {
            super.s(z10);
            h0.this.f1224g.setTitleOptional(z10);
        }

        public boolean t() {
            this.f1248s.d0();
            try {
                return this.f1249t.b(this, this.f1248s);
            } finally {
                this.f1248s.c0();
            }
        }
    }

    public h0(Activity activity, boolean z10) {
        this.f1220c = activity;
        View decorView = activity.getWindow().getDecorView();
        C(decorView);
        if (z10) {
            return;
        }
        this.f1225h = decorView.findViewById(R.id.content);
    }

    private void B() {
        if (this.f1239v) {
            this.f1239v = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f1221d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            L(false);
        }
    }

    private void C(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(h.f.f11161p);
        this.f1221d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f1223f = z(view.findViewById(h.f.f11146a));
        this.f1224g = (ActionBarContextView) view.findViewById(h.f.f11151f);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(h.f.f11148c);
        this.f1222e = actionBarContainer;
        m0 m0Var = this.f1223f;
        if (m0Var == null || this.f1224g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f1218a = m0Var.getContext();
        boolean z10 = (this.f1223f.q() & 4) != 0;
        if (z10) {
            this.f1228k = true;
        }
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(this.f1218a);
        I(aVarB.a() || z10);
        G(aVarB.e());
        TypedArray typedArrayObtainStyledAttributes = this.f1218a.obtainStyledAttributes(null, h.j.f11208a, h.a.f11074c, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(h.j.f11258k, false)) {
            H(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(h.j.f11248i, 0);
        if (dimensionPixelSize != 0) {
            F(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void G(boolean z10) {
        this.f1234q = z10;
        if (z10) {
            this.f1222e.setTabContainer(null);
            this.f1223f.i(null);
        } else {
            this.f1223f.i(null);
            this.f1222e.setTabContainer(null);
        }
        boolean z11 = false;
        boolean z12 = A() == 2;
        this.f1223f.t(!this.f1234q && z12);
        ActionBarOverlayLayout actionBarOverlayLayout = this.f1221d;
        if (!this.f1234q && z12) {
            z11 = true;
        }
        actionBarOverlayLayout.setHasNonEmbeddedTabs(z11);
    }

    private boolean J() {
        return u0.T(this.f1222e);
    }

    private void K() {
        if (this.f1239v) {
            return;
        }
        this.f1239v = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f1221d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        L(false);
    }

    private void L(boolean z10) {
        if (v(this.f1237t, this.f1238u, this.f1239v)) {
            if (this.f1240w) {
                return;
            }
            this.f1240w = true;
            y(z10);
            return;
        }
        if (this.f1240w) {
            this.f1240w = false;
            x(z10);
        }
    }

    static boolean v(boolean z10, boolean z11, boolean z12) {
        if (z12) {
            return true;
        }
        return (z10 || z11) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private m0 z(View view) {
        if (view instanceof m0) {
            return (m0) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Can't make a decor toolbar out of ");
        sb2.append(view != null ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb2.toString());
    }

    public int A() {
        return this.f1223f.m();
    }

    public void D(boolean z10) {
        E(z10 ? 4 : 0, 4);
    }

    public void E(int i10, int i11) {
        int iQ = this.f1223f.q();
        if ((i11 & 4) != 0) {
            this.f1228k = true;
        }
        this.f1223f.k((i10 & i11) | ((~i11) & iQ));
    }

    public void F(float f10) {
        u0.w0(this.f1222e, f10);
    }

    public void H(boolean z10) {
        if (z10 && !this.f1221d.w()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.f1243z = z10;
        this.f1221d.setHideOnContentScrollEnabled(z10);
    }

    public void I(boolean z10) {
        this.f1223f.p(z10);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a() {
        if (this.f1238u) {
            this.f1238u = false;
            L(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void b() {
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void c(boolean z10) {
        this.f1236s = z10;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void d() {
        if (this.f1238u) {
            return;
        }
        this.f1238u = true;
        L(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void e() {
        androidx.appcompat.view.__NativeAlias_h_1bc17e hVar = this.f1241x;
        if (hVar != null) {
            hVar.a();
            this.f1241x = null;
        }
    }

    @Override // androidx.appcompat.app.a
    public boolean g() {
        m0 m0Var = this.f1223f;
        if (m0Var == null || !m0Var.j()) {
            return false;
        }
        this.f1223f.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public void h(boolean z10) {
        if (z10 == this.f1232o) {
            return;
        }
        this.f1232o = z10;
        if (this.f1233p.size() <= 0) {
            return;
        }
        g0.a(this.f1233p.get(0));
        throw null;
    }

    @Override // androidx.appcompat.app.a
    public int i() {
        return this.f1223f.q();
    }

    @Override // androidx.appcompat.app.a
    public Context j() {
        if (this.f1219b == null) {
            TypedValue typedValue = new TypedValue();
            this.f1218a.getTheme().resolveAttribute(h.a.f11076e, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                this.f1219b = new ContextThemeWrapper(this.f1218a, i10);
            } else {
                this.f1219b = this.f1218a;
            }
        }
        return this.f1219b;
    }

    @Override // androidx.appcompat.app.a
    public void l(Configuration configuration) {
        G(androidx.appcompat.view.a.b(this.f1218a).e());
    }

    @Override // androidx.appcompat.app.a
    public boolean n(int i10, KeyEvent keyEvent) {
        Menu menuE;
        d dVar = this.f1229l;
        if (dVar == null || (menuE = dVar.e()) == null) {
            return false;
        }
        menuE.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuE.performShortcut(i10, keyEvent, 0);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void onWindowVisibilityChanged(int i10) {
        this.f1235r = i10;
    }

    @Override // androidx.appcompat.app.a
    public void q(boolean z10) {
        if (this.f1228k) {
            return;
        }
        D(z10);
    }

    @Override // androidx.appcompat.app.a
    public void r(boolean z10) {
        androidx.appcompat.view.__NativeAlias_h_1bc17e hVar;
        this.f1242y = z10;
        if (z10 || (hVar = this.f1241x) == null) {
            return;
        }
        hVar.a();
    }

    @Override // androidx.appcompat.app.a
    public void s(CharSequence charSequence) {
        this.f1223f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.a
    public androidx.appcompat.view.b t(androidx.appcompat.view.b.a aVar) {
        d dVar = this.f1229l;
        if (dVar != null) {
            dVar.c();
        }
        this.f1221d.setHideOnContentScrollEnabled(false);
        this.f1224g.k();
        d dVar2 = new d(this.f1224g.getContext(), aVar);
        if (!dVar2.t()) {
            return null;
        }
        this.f1229l = dVar2;
        dVar2.k();
        this.f1224g.h(dVar2);
        u(true);
        return dVar2;
    }

    public void u(boolean z10) {
        c1 c1VarN;
        c1 c1VarF;
        if (z10) {
            K();
        } else {
            B();
        }
        if (!J()) {
            if (z10) {
                this.f1223f.o(4);
                this.f1224g.setVisibility(0);
                return;
            } else {
                this.f1223f.o(0);
                this.f1224g.setVisibility(8);
                return;
            }
        }
        if (z10) {
            c1VarF = this.f1223f.n(4, 100L);
            c1VarN = this.f1224g.f(0, 200L);
        } else {
            c1VarN = this.f1223f.n(0, 200L);
            c1VarF = this.f1224g.f(8, 100L);
        }
        androidx.appcompat.view.__NativeAlias_h_1bc17e hVar = new androidx.appcompat.view.__NativeAlias_h_1bc17e();
        hVar.d(c1VarF, c1VarN);
        hVar.h();
    }

    void w() {
        androidx.appcompat.view.b.a aVar = this.f1231n;
        if (aVar != null) {
            aVar.a(this.f1230m);
            this.f1230m = null;
            this.f1231n = null;
        }
    }

    public void x(boolean z10) {
        View view;
        androidx.appcompat.view.__NativeAlias_h_1bc17e hVar = this.f1241x;
        if (hVar != null) {
            hVar.a();
        }
        if (this.f1235r != 0 || (!this.f1242y && !z10)) {
            this.A.b(null);
            return;
        }
        this.f1222e.setAlpha(1.0f);
        this.f1222e.setTransitioning(true);
        androidx.appcompat.view.__NativeAlias_h_1bc17e hVar2 = new androidx.appcompat.view.__NativeAlias_h_1bc17e();
        float f10 = -this.f1222e.getHeight();
        if (z10) {
            int[] iArr = {0, 0};
            this.f1222e.getLocationInWindow(iArr);
            f10 -= iArr[1];
        }
        c1 c1VarL = u0.e(this.f1222e).l(f10);
        c1VarL.j(this.C);
        hVar2.c(c1VarL);
        if (this.f1236s && (view = this.f1225h) != null) {
            hVar2.c(u0.e(view).l(f10));
        }
        hVar2.f(D);
        hVar2.e(250L);
        hVar2.g(this.A);
        this.f1241x = hVar2;
        hVar2.h();
    }

    public void y(boolean z10) {
        View view;
        View view2;
        androidx.appcompat.view.__NativeAlias_h_1bc17e hVar = this.f1241x;
        if (hVar != null) {
            hVar.a();
        }
        this.f1222e.setVisibility(0);
        if (this.f1235r == 0 && (this.f1242y || z10)) {
            this.f1222e.setTranslationY(0.0f);
            float f10 = -this.f1222e.getHeight();
            if (z10) {
                int[] iArr = {0, 0};
                this.f1222e.getLocationInWindow(iArr);
                f10 -= iArr[1];
            }
            this.f1222e.setTranslationY(f10);
            androidx.appcompat.view.__NativeAlias_h_1bc17e hVar2 = new androidx.appcompat.view.__NativeAlias_h_1bc17e();
            c1 c1VarL = u0.e(this.f1222e).l(0.0f);
            c1VarL.j(this.C);
            hVar2.c(c1VarL);
            if (this.f1236s && (view2 = this.f1225h) != null) {
                view2.setTranslationY(f10);
                hVar2.c(u0.e(this.f1225h).l(0.0f));
            }
            hVar2.f(E);
            hVar2.e(250L);
            hVar2.g(this.B);
            this.f1241x = hVar2;
            hVar2.h();
        } else {
            this.f1222e.setAlpha(1.0f);
            this.f1222e.setTranslationY(0.0f);
            if (this.f1236s && (view = this.f1225h) != null) {
                view.setTranslationY(0.0f);
            }
            this.B.b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f1221d;
        if (actionBarOverlayLayout != null) {
            u0.l0(actionBarOverlayLayout);
        }
    }

    public h0(Dialog dialog) {
        C(dialog.getWindow().getDecorView());
    }
}
