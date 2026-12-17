package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.t0;
import androidx.appcompat.widget.u0;
import f4.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class d extends k implements m, View.OnKeyListener, PopupWindow.OnDismissListener {
    private static final int Q = h.g.f11176e;
    private View D;
    View E;
    private boolean G;
    private boolean H;
    private int I;
    private int J;
    private boolean L;
    private m.a M;
    ViewTreeObserver N;
    private PopupWindow.OnDismissListener O;
    boolean P;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Context f1389q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f1390r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f1391s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f1392t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f1393u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final Handler f1394v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final List f1395w = new ArrayList();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final List f1396x = new ArrayList();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f1397y = new a();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f1398z = new b();
    private final t0 A = new c();
    private int B = 0;
    private int C = 0;
    private boolean K = false;
    private int F;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!d.this.a() || d.this.f1396x.size() <= 0 || ((C0021d) d.this.f1396x.get(0)).f1406a.B()) {
                return;
            }
            View view = d.this.E;
            if (view == null || !view.isShown()) {
                d.this.dismiss();
                return;
            }
            Iterator it = d.this.f1396x.iterator();
            while (it.hasNext()) {
                ((C0021d) it.next()).f1406a.b();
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
            ViewTreeObserver viewTreeObserver = d.this.N;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    d.this.N = view.getViewTreeObserver();
                }
                d dVar = d.this;
                dVar.N.removeGlobalOnLayoutListener(dVar.f1397y);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class c implements t0 {

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class a implements Runnable {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ C0021d f1402p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ MenuItem f1403q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ g f1404r;

            a(C0021d c0021d, MenuItem menuItem, g gVar) {
                this.f1402p = c0021d;
                this.f1403q = menuItem;
                this.f1404r = gVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0021d c0021d = this.f1402p;
                if (c0021d != null) {
                    d.this.P = true;
                    c0021d.f1407b.e(false);
                    d.this.P = false;
                }
                if (this.f1403q.isEnabled() && this.f1403q.hasSubMenu()) {
                    this.f1404r.L(this.f1403q, 4);
                }
            }
        }

        c() {
        }

        @Override // androidx.appcompat.widget.t0
        public void d(g gVar, MenuItem menuItem) {
            d.this.f1394v.removeCallbacksAndMessages(null);
            int size = d.this.f1396x.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    i10 = -1;
                    break;
                } else if (gVar == ((C0021d) d.this.f1396x.get(i10)).f1407b) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 == -1) {
                return;
            }
            int i11 = i10 + 1;
            d.this.f1394v.postAtTime(new a(i11 < d.this.f1396x.size() ? (C0021d) d.this.f1396x.get(i11) : null, menuItem, gVar), gVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.t0
        public void g(g gVar, MenuItem menuItem) {
            d.this.f1394v.removeCallbacksAndMessages(gVar);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class C0021d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final u0 f1406a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g f1407b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f1408c;

        public C0021d(u0 u0Var, g gVar, int i10) {
            this.f1406a = u0Var;
            this.f1407b = gVar;
            this.f1408c = i10;
        }

        public ListView a() {
            return this.f1406a.j();
        }
    }

    public d(Context context, View view, int i10, int i11, boolean z10) {
        this.f1389q = context;
        this.D = view;
        this.f1391s = i10;
        this.f1392t = i11;
        this.f1393u = z10;
        Resources resources = context.getResources();
        this.f1390r = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(h.d.f11108b));
        this.f1394v = new Handler();
        this.F = D();
    }

    private int A(g gVar) {
        int size = this.f1396x.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (gVar == ((C0021d) this.f1396x.get(i10)).f1407b) {
                return i10;
            }
        }
        return -1;
    }

    private MenuItem B(g gVar, g gVar2) {
        int size = gVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = gVar.getItem(i10);
            if (item.hasSubMenu() && gVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    private View C(C0021d c0021d, g gVar) {
        f fVar;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemB = B(c0021d.f1407b, gVar);
        if (menuItemB == null) {
            return null;
        }
        ListView listViewA = c0021d.a();
        ListAdapter adapter = listViewA.getAdapter();
        int i10 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            fVar = (f) headerViewListAdapter.getWrappedAdapter();
        } else {
            fVar = (f) adapter;
            headersCount = 0;
        }
        int count = fVar.getCount();
        while (true) {
            if (i10 >= count) {
                i10 = -1;
                break;
            }
            if (menuItemB == fVar.getItem(i10)) {
                break;
            }
            i10++;
        }
        if (i10 != -1 && (firstVisiblePosition = (i10 + headersCount) - listViewA.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewA.getChildCount()) {
            return listViewA.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    private int D() {
        return f4.u0.D(this.D) == 1 ? 0 : 1;
    }

    private int E(int i10) {
        List list = this.f1396x;
        ListView listViewA = ((C0021d) list.get(list.size() - 1)).a();
        int[] iArr = new int[2];
        listViewA.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.E.getWindowVisibleDisplayFrame(rect);
        if (this.F == 1) {
            return (iArr[0] + listViewA.getWidth()) + i10 > rect.right ? 0 : 1;
        }
        return iArr[0] - i10 < 0 ? 1 : 0;
    }

    private void F(g gVar) {
        C0021d c0021d;
        View viewC;
        int i10;
        int i11;
        int i12;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f1389q);
        f fVar = new f(gVar, layoutInflaterFrom, this.f1393u, Q);
        if (!a() && this.K) {
            fVar.d(true);
        } else if (a()) {
            fVar.d(k.x(gVar));
        }
        int iO = k.o(fVar, null, this.f1389q, this.f1390r);
        u0 u0VarZ = z();
        u0VarZ.p(fVar);
        u0VarZ.F(iO);
        u0VarZ.G(this.C);
        if (this.f1396x.size() > 0) {
            List list = this.f1396x;
            c0021d = (C0021d) list.get(list.size() - 1);
            viewC = C(c0021d, gVar);
        } else {
            c0021d = null;
            viewC = null;
        }
        if (viewC != null) {
            u0VarZ.V(false);
            u0VarZ.S(null);
            int iE = E(iO);
            boolean z10 = iE == 1;
            this.F = iE;
            if (Build.VERSION.SDK_INT >= 26) {
                u0VarZ.D(viewC);
                i11 = 0;
                i10 = 0;
            } else {
                int[] iArr = new int[2];
                this.D.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                viewC.getLocationOnScreen(iArr2);
                if ((this.C & 7) == 5) {
                    iArr[0] = iArr[0] + this.D.getWidth();
                    iArr2[0] = iArr2[0] + viewC.getWidth();
                }
                i10 = iArr2[0] - iArr[0];
                i11 = iArr2[1] - iArr[1];
            }
            if ((this.C & 5) == 5) {
                if (z10) {
                    i12 = i10 + iO;
                } else {
                    iO = viewC.getWidth();
                    i12 = i10 - iO;
                }
            } else if (z10) {
                iO = viewC.getWidth();
                i12 = i10 + iO;
            } else {
                i12 = i10 - iO;
            }
            u0VarZ.e(i12);
            u0VarZ.N(true);
            u0VarZ.l(i11);
        } else {
            if (this.G) {
                u0VarZ.e(this.I);
            }
            if (this.H) {
                u0VarZ.l(this.J);
            }
            u0VarZ.H(n());
        }
        this.f1396x.add(new C0021d(u0VarZ, gVar, this.F));
        u0VarZ.b();
        ListView listViewJ = u0VarZ.j();
        listViewJ.setOnKeyListener(this);
        if (c0021d == null && this.L && gVar.x() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(h.g.f11183l, (ViewGroup) listViewJ, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(gVar.x());
            listViewJ.addHeaderView(frameLayout, null, false);
            u0VarZ.b();
        }
    }

    private u0 z() {
        u0 u0Var = new u0(this.f1389q, null, this.f1391s, this.f1392t);
        u0Var.U(this.A);
        u0Var.L(this);
        u0Var.K(this);
        u0Var.D(this.D);
        u0Var.G(this.C);
        u0Var.J(true);
        u0Var.I(2);
        return u0Var;
    }

    @Override // androidx.appcompat.view.menu.p
    public boolean a() {
        return this.f1396x.size() > 0 && ((C0021d) this.f1396x.get(0)).f1406a.a();
    }

    @Override // androidx.appcompat.view.menu.p
    public void b() {
        if (a()) {
            return;
        }
        Iterator it = this.f1395w.iterator();
        while (it.hasNext()) {
            F((g) it.next());
        }
        this.f1395w.clear();
        View view = this.D;
        this.E = view;
        if (view != null) {
            boolean z10 = this.N == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.N = viewTreeObserver;
            if (z10) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f1397y);
            }
            this.E.addOnAttachStateChangeListener(this.f1398z);
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void c(g gVar, boolean z10) {
        int iA = A(gVar);
        if (iA < 0) {
            return;
        }
        int i10 = iA + 1;
        if (i10 < this.f1396x.size()) {
            ((C0021d) this.f1396x.get(i10)).f1407b.e(false);
        }
        C0021d c0021d = (C0021d) this.f1396x.remove(iA);
        c0021d.f1407b.O(this);
        if (this.P) {
            c0021d.f1406a.T(null);
            c0021d.f1406a.E(0);
        }
        c0021d.f1406a.dismiss();
        int size = this.f1396x.size();
        if (size > 0) {
            this.F = ((C0021d) this.f1396x.get(size - 1)).f1408c;
        } else {
            this.F = D();
        }
        if (size != 0) {
            if (z10) {
                ((C0021d) this.f1396x.get(0)).f1407b.e(false);
                return;
            }
            return;
        }
        dismiss();
        m.a aVar = this.M;
        if (aVar != null) {
            aVar.c(gVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.N;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.N.removeGlobalOnLayoutListener(this.f1397y);
            }
            this.N = null;
        }
        this.E.removeOnAttachStateChangeListener(this.f1398z);
        this.O.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.m
    public void d(boolean z10) {
        Iterator it = this.f1396x.iterator();
        while (it.hasNext()) {
            k.y(((C0021d) it.next()).a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.p
    public void dismiss() {
        int size = this.f1396x.size();
        if (size > 0) {
            C0021d[] c0021dArr = (C0021d[]) this.f1396x.toArray(new C0021d[size]);
            for (int i10 = size - 1; i10 >= 0; i10--) {
                C0021d c0021d = c0021dArr[i10];
                if (c0021d.f1406a.a()) {
                    c0021d.f1406a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean e() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public void h(m.a aVar) {
        this.M = aVar;
    }

    @Override // androidx.appcompat.view.menu.p
    public ListView j() {
        if (this.f1396x.isEmpty()) {
            return null;
        }
        List list = this.f1396x;
        return ((C0021d) list.get(list.size() - 1)).a();
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean k(r rVar) {
        for (C0021d c0021d : (java.lang.Iterable<C0021d>) this.f1396x) {
            if (rVar == c0021d.f1407b) {
                c0021d.a().requestFocus();
                return true;
            }
        }
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        l(rVar);
        m.a aVar = this.M;
        if (aVar != null) {
            aVar.d(rVar);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.k
    public void l(g gVar) {
        gVar.c(this, this.f1389q);
        if (a()) {
            F(gVar);
        } else {
            this.f1395w.add(gVar);
        }
    }

    @Override // androidx.appcompat.view.menu.k
    protected boolean m() {
        return false;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        C0021d c0021d;
        int size = this.f1396x.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                c0021d = null;
                break;
            }
            c0021d = (C0021d) this.f1396x.get(i10);
            if (!c0021d.f1406a.a()) {
                break;
            } else {
                i10++;
            }
        }
        if (c0021d != null) {
            c0021d.f1407b.e(false);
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
        if (this.D != view) {
            this.D = view;
            this.C = s.b(this.B, f4.u0.D(view));
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void r(boolean z10) {
        this.K = z10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void s(int i10) {
        if (this.B != i10) {
            this.B = i10;
            this.C = s.b(i10, f4.u0.D(this.D));
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void t(int i10) {
        this.G = true;
        this.I = i10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void u(PopupWindow.OnDismissListener onDismissListener) {
        this.O = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.k
    public void v(boolean z10) {
        this.L = z10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void w(int i10) {
        this.H = true;
        this.J = i10;
    }
}
