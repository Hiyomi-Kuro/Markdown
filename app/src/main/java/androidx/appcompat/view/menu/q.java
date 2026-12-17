package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.u0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class q extends k implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, m, View.OnKeyListener {
    private static final int K = h.g.f11184m;
    private PopupWindow.OnDismissListener A;
    private View B;
    View C;
    private m.a D;
    ViewTreeObserver E;
    private boolean F;
    private boolean G;
    private int H;
    private boolean J;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Context f1509q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final g f1510r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final f f1511s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f1512t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f1513u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f1514v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f1515w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final u0 f1516x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f1517y = new a();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f1518z = new b();
    private int I = 0;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!q.this.a() || q.this.f1516x.B()) {
                return;
            }
            View view = q.this.C;
            if (view == null || !view.isShown()) {
                q.this.dismiss();
            } else {
                q.this.f1516x.b();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = q.this.E;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    q.this.E = view.getViewTreeObserver();
                }
                q qVar = q.this;
                qVar.E.removeGlobalOnLayoutListener(qVar.f1517y);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public q(Context context, g gVar, View view, int i10, int i11, boolean z10) {
        this.f1509q = context;
        this.f1510r = gVar;
        this.f1512t = z10;
        this.f1511s = new f(gVar, LayoutInflater.from(context), z10, K);
        this.f1514v = i10;
        this.f1515w = i11;
        Resources resources = context.getResources();
        this.f1513u = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(h.d.f11108b));
        this.B = view;
        this.f1516x = new u0(context, null, i10, i11);
        gVar.c(this, context);
    }

    private boolean z() {
        View view;
        if (a()) {
            return true;
        }
        if (this.F || (view = this.B) == null) {
            return false;
        }
        this.C = view;
        this.f1516x.K(this);
        this.f1516x.L(this);
        this.f1516x.J(true);
        View view2 = this.C;
        boolean z10 = this.E == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.E = viewTreeObserver;
        if (z10) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f1517y);
        }
        view2.addOnAttachStateChangeListener(this.f1518z);
        this.f1516x.D(view2);
        this.f1516x.G(this.I);
        if (!this.G) {
            this.H = k.o(this.f1511s, null, this.f1509q, this.f1513u);
            this.G = true;
        }
        this.f1516x.F(this.H);
        this.f1516x.I(2);
        this.f1516x.H(n());
        this.f1516x.b();
        ListView listViewJ = this.f1516x.j();
        listViewJ.setOnKeyListener(this);
        if (this.J && this.f1510r.x() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f1509q).inflate(h.g.f11183l, (ViewGroup) listViewJ, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.f1510r.x());
            }
            frameLayout.setEnabled(false);
            listViewJ.addHeaderView(frameLayout, null, false);
        }
        this.f1516x.p(this.f1511s);
        this.f1516x.b();
        return true;
    }

    @Override // androidx.appcompat.view.menu.p
    public boolean a() {
        return !this.F && this.f1516x.a();
    }

    @Override // androidx.appcompat.view.menu.p
    public void b() {
        if (!z()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void c(g gVar, boolean z10) {
        if (gVar != this.f1510r) {
            return;
        }
        dismiss();
        m.a aVar = this.D;
        if (aVar != null) {
            aVar.c(gVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void d(boolean z10) {
        this.G = false;
        f fVar = this.f1511s;
        if (fVar != null) {
            fVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.p
    public void dismiss() {
        if (a()) {
            this.f1516x.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void h(m.a aVar) {
        this.D = aVar;
    }

    @Override // androidx.appcompat.view.menu.p
    public ListView j() {
        return this.f1516x.j();
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean k(r rVar) {
        if (rVar.hasVisibleItems()) {
            l lVar = new l(this.f1509q, rVar, this.C, this.f1512t, this.f1514v, this.f1515w);
            lVar.j(this.D);
            lVar.g(k.x(rVar));
            lVar.i(this.A);
            this.A = null;
            this.f1510r.e(false);
            int iC = this.f1516x.c();
            int iO = this.f1516x.o();
            if ((Gravity.getAbsoluteGravity(this.I, f4.u0.D(this.B)) & 7) == 5) {
                iC += this.B.getWidth();
            }
            if (lVar.n(iC, iO)) {
                m.a aVar = this.D;
                if (aVar == null) {
                    return true;
                }
                aVar.d(rVar);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.k
    public void l(g gVar) {
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.F = true;
        this.f1510r.close();
        ViewTreeObserver viewTreeObserver = this.E;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.E = this.C.getViewTreeObserver();
            }
            this.E.removeGlobalOnLayoutListener(this.f1517y);
            this.E = null;
        }
        this.C.removeOnAttachStateChangeListener(this.f1518z);
        PopupWindow.OnDismissListener onDismissListener = this.A;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i10 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.k
    public void p(View view) {
        this.B = view;
    }

    @Override // androidx.appcompat.view.menu.k
    public void r(boolean z10) {
        this.f1511s.d(z10);
    }

    @Override // androidx.appcompat.view.menu.k
    public void s(int i10) {
        this.I = i10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void t(int i10) {
        this.f1516x.e(i10);
    }

    @Override // androidx.appcompat.view.menu.k
    public void u(PopupWindow.OnDismissListener onDismissListener) {
        this.A = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.k
    public void v(boolean z10) {
        this.J = z10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void w(int i10) {
        this.f1516x.l(i10);
    }
}
