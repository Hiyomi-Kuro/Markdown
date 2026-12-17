package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class i1 implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Toolbar f1805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f1807c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f1808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f1809e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f1810f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f1811g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1812h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    CharSequence f1813i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CharSequence f1814j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CharSequence f1815k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Window.Callback f1816l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f1817m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private c f1818n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f1819o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f1820p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Drawable f1821q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final androidx.appcompat.view.menu.a f1822p;

        a() {
            this.f1822p = new androidx.appcompat.view.menu.a(i1.this.f1805a.getContext(), 0, R.id.home, 0, 0, i1.this.f1813i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            i1 i1Var = i1.this;
            Window.Callback callback = i1Var.f1816l;
            if (callback == null || !i1Var.f1817m) {
                return;
            }
            callback.onMenuItemSelected(0, this.f1822p);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b extends f4.e1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f1824a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1825b;

        b(int i10) {
            this.f1825b = i10;
        }

        @Override // f4.e1, f4.d1
        public void a(View view) {
            this.f1824a = true;
        }

        @Override // f4.d1
        public void b(View view) {
            if (this.f1824a) {
                return;
            }
            i1.this.f1805a.setVisibility(this.f1825b);
        }

        @Override // f4.e1, f4.d1
        public void c(View view) {
            i1.this.f1805a.setVisibility(0);
        }
    }

    public i1(Toolbar toolbar, boolean z10) {
        this(toolbar, z10, h.h.f11192a, h.e.f11133n);
    }

    private void D(CharSequence charSequence) {
        this.f1813i = charSequence;
        if ((this.f1806b & 8) != 0) {
            this.f1805a.setTitle(charSequence);
            if (this.f1812h) {
                f4.u0.r0(this.f1805a.getRootView(), charSequence);
            }
        }
    }

    private void E() {
        if ((this.f1806b & 4) != 0) {
            if (TextUtils.isEmpty(this.f1815k)) {
                this.f1805a.setNavigationContentDescription(this.f1820p);
            } else {
                this.f1805a.setNavigationContentDescription(this.f1815k);
            }
        }
    }

    private void F() {
        if ((this.f1806b & 4) == 0) {
            this.f1805a.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.f1805a;
        Drawable drawable = this.f1811g;
        if (drawable == null) {
            drawable = this.f1821q;
        }
        toolbar.setNavigationIcon(drawable);
    }

    private void G() {
        Drawable drawable;
        int i10 = this.f1806b;
        if ((i10 & 2) == 0) {
            drawable = null;
        } else if ((i10 & 1) == 0 || (drawable = this.f1810f) == null) {
            drawable = this.f1809e;
        }
        this.f1805a.setLogo(drawable);
    }

    private int u() {
        if (this.f1805a.getNavigationIcon() == null) {
            return 11;
        }
        this.f1821q = this.f1805a.getNavigationIcon();
        return 15;
    }

    public void A(Drawable drawable) {
        this.f1811g = drawable;
        F();
    }

    public void B(CharSequence charSequence) {
        this.f1814j = charSequence;
        if ((this.f1806b & 8) != 0) {
            this.f1805a.setSubtitle(charSequence);
        }
    }

    public void C(CharSequence charSequence) {
        this.f1812h = true;
        D(charSequence);
    }

    @Override // androidx.appcompat.widget.m0
    public void a(Menu menu, androidx.appcompat.view.menu.m.a aVar) {
        if (this.f1818n == null) {
            c cVar = new c(this.f1805a.getContext());
            this.f1818n = cVar;
            cVar.p(h.f.f11152g);
        }
        this.f1818n.h(aVar);
        this.f1805a.M((androidx.appcompat.view.menu.g) menu, this.f1818n);
    }

    @Override // androidx.appcompat.widget.m0
    public boolean b() {
        return this.f1805a.D();
    }

    @Override // androidx.appcompat.widget.m0
    public void c() {
        this.f1817m = true;
    }

    @Override // androidx.appcompat.widget.m0
    public void collapseActionView() {
        this.f1805a.f();
    }

    @Override // androidx.appcompat.widget.m0
    public boolean d() {
        return this.f1805a.e();
    }

    @Override // androidx.appcompat.widget.m0
    public boolean e() {
        return this.f1805a.C();
    }

    @Override // androidx.appcompat.widget.m0
    public boolean f() {
        return this.f1805a.y();
    }

    @Override // androidx.appcompat.widget.m0
    public boolean g() {
        return this.f1805a.R();
    }

    @Override // androidx.appcompat.widget.m0
    public Context getContext() {
        return this.f1805a.getContext();
    }

    @Override // androidx.appcompat.widget.m0
    public CharSequence getTitle() {
        return this.f1805a.getTitle();
    }

    @Override // androidx.appcompat.widget.m0
    public void h() {
        this.f1805a.g();
    }

    @Override // androidx.appcompat.widget.m0
    public void i(y0 y0Var) {
        View view = this.f1807c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f1805a;
            if (parent == toolbar) {
                toolbar.removeView(this.f1807c);
            }
        }
        this.f1807c = y0Var;
    }

    @Override // androidx.appcompat.widget.m0
    public boolean j() {
        return this.f1805a.x();
    }

    @Override // androidx.appcompat.widget.m0
    public void k(int i10) {
        View view;
        int i11 = this.f1806b ^ i10;
        this.f1806b = i10;
        if (i11 != 0) {
            if ((i11 & 4) != 0) {
                if ((i10 & 4) != 0) {
                    E();
                }
                F();
            }
            if ((i11 & 3) != 0) {
                G();
            }
            if ((i11 & 8) != 0) {
                if ((i10 & 8) != 0) {
                    this.f1805a.setTitle(this.f1813i);
                    this.f1805a.setSubtitle(this.f1814j);
                } else {
                    this.f1805a.setTitle((CharSequence) null);
                    this.f1805a.setSubtitle((CharSequence) null);
                }
            }
            if ((i11 & 16) == 0 || (view = this.f1808d) == null) {
                return;
            }
            if ((i10 & 16) != 0) {
                this.f1805a.addView(view);
            } else {
                this.f1805a.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.m0
    public void l(int i10) {
        x(i10 != 0 ? SpinnerResourceBridge.load(getContext(), i10) : null);
    }

    @Override // androidx.appcompat.widget.m0
    public int m() {
        return this.f1819o;
    }

    @Override // androidx.appcompat.widget.m0
    public f4.c1 n(int i10, long j10) {
        return f4.u0.e(this.f1805a).b(i10 == 0 ? 1.0f : 0.0f).e(j10).g(new b(i10));
    }

    @Override // androidx.appcompat.widget.m0
    public void o(int i10) {
        this.f1805a.setVisibility(i10);
    }

    @Override // androidx.appcompat.widget.m0
    public void p(boolean z10) {
    }

    @Override // androidx.appcompat.widget.m0
    public int q() {
        return this.f1806b;
    }

    @Override // androidx.appcompat.widget.m0
    public void r() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.m0
    public void s() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.m0
    public void setIcon(int i10) {
        setIcon(i10 != 0 ? SpinnerResourceBridge.load(getContext(), i10) : null);
    }

    @Override // androidx.appcompat.widget.m0
    public void setWindowCallback(Window.Callback callback) {
        this.f1816l = callback;
    }

    @Override // androidx.appcompat.widget.m0
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f1812h) {
            return;
        }
        D(charSequence);
    }

    @Override // androidx.appcompat.widget.m0
    public void t(boolean z10) {
        this.f1805a.setCollapsible(z10);
    }

    public void v(View view) {
        View view2 = this.f1808d;
        if (view2 != null && (this.f1806b & 16) != 0) {
            this.f1805a.removeView(view2);
        }
        this.f1808d = view;
        if (view == null || (this.f1806b & 16) == 0) {
            return;
        }
        this.f1805a.addView(view);
    }

    public void w(int i10) {
        if (i10 == this.f1820p) {
            return;
        }
        this.f1820p = i10;
        if (TextUtils.isEmpty(this.f1805a.getNavigationContentDescription())) {
            y(this.f1820p);
        }
    }

    public void x(Drawable drawable) {
        this.f1810f = drawable;
        G();
    }

    public void y(int i10) {
        z(i10 == 0 ? null : getContext().getString(i10));
    }

    public void z(CharSequence charSequence) {
        this.f1815k = charSequence;
        E();
    }

    public i1(Toolbar toolbar, boolean z10, int i10, int i11) {
        Drawable drawable;
        this.f1819o = 0;
        this.f1820p = 0;
        this.f1805a = toolbar;
        this.f1813i = toolbar.getTitle();
        this.f1814j = toolbar.getSubtitle();
        this.f1812h = this.f1813i != null;
        this.f1811g = toolbar.getNavigationIcon();
        e1 e1VarV = e1.v(toolbar.getContext(), null, h.j.f11208a, h.a.f11074c, 0);
        this.f1821q = e1VarV.g(h.j.f11263l);
        if (z10) {
            CharSequence charSequenceP = e1VarV.p(h.j.f11293r);
            if (!TextUtils.isEmpty(charSequenceP)) {
                C(charSequenceP);
            }
            CharSequence charSequenceP2 = e1VarV.p(h.j.f11283p);
            if (!TextUtils.isEmpty(charSequenceP2)) {
                B(charSequenceP2);
            }
            Drawable drawableG = e1VarV.g(h.j.f11273n);
            if (drawableG != null) {
                x(drawableG);
            }
            Drawable drawableG2 = e1VarV.g(h.j.f11268m);
            if (drawableG2 != null) {
                setIcon(drawableG2);
            }
            if (this.f1811g == null && (drawable = this.f1821q) != null) {
                A(drawable);
            }
            k(e1VarV.k(h.j.f11243h, 0));
            int iN = e1VarV.n(h.j.f11238g, 0);
            if (iN != 0) {
                v(LayoutInflater.from(this.f1805a.getContext()).inflate(iN, (ViewGroup) this.f1805a, false));
                k(this.f1806b | 16);
            }
            int iM = e1VarV.m(h.j.f11253j, 0);
            if (iM > 0) {
                ViewGroup.LayoutParams layoutParams = this.f1805a.getLayoutParams();
                layoutParams.height = iM;
                this.f1805a.setLayoutParams(layoutParams);
            }
            int iE = e1VarV.e(h.j.f11233f, -1);
            int iE2 = e1VarV.e(h.j.f11228e, -1);
            if (iE >= 0 || iE2 >= 0) {
                this.f1805a.L(Math.max(iE, 0), Math.max(iE2, 0));
            }
            int iN2 = e1VarV.n(h.j.f11298s, 0);
            if (iN2 != 0) {
                Toolbar toolbar2 = this.f1805a;
                toolbar2.O(toolbar2.getContext(), iN2);
            }
            int iN3 = e1VarV.n(h.j.f11288q, 0);
            if (iN3 != 0) {
                Toolbar toolbar3 = this.f1805a;
                toolbar3.N(toolbar3.getContext(), iN3);
            }
            int iN4 = e1VarV.n(h.j.f11278o, 0);
            if (iN4 != 0) {
                this.f1805a.setPopupTheme(iN4);
            }
        } else {
            this.f1806b = u();
        }
        e1VarV.w();
        w(i10);
        this.f1815k = this.f1805a.getNavigationContentDescription();
        this.f1805a.setNavigationOnClickListener(new a());
    }

    @Override // androidx.appcompat.widget.m0
    public void setIcon(Drawable drawable) {
        this.f1809e = drawable;
        G();
    }
}
