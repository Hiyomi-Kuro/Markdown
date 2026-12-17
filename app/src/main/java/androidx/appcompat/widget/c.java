package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class c extends androidx.appcompat.view.menu.b implements f4.b.a {
    private Drawable A;
    private boolean B;
    private boolean C;
    private boolean D;
    private int E;
    private int F;
    private int G;
    private boolean H;
    private boolean I;
    private boolean J;
    private boolean K;
    private int L;
    private final SparseBooleanArray M;
    e N;
    a O;
    RunnableC0023c P;
    private b Q;
    final f R;
    int S;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    d f1711z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class a extends androidx.appcompat.view.menu.l {
        public a(Context context, androidx.appcompat.view.menu.r rVar, View view) {
            super(context, rVar, view, false, h.a.f11080i);
            if (!((androidx.appcompat.view.menu.i) rVar.getItem()).l()) {
                View view2 = c.this.f1711z;
                f(view2 == null ? (View) c.this.f1384x : view2);
            }
            j(c.this.R);
        }

        @Override // androidx.appcompat.view.menu.l
        protected void e() {
            c cVar = c.this;
            cVar.O = null;
            cVar.S = 0;
            super.e();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class b extends ActionMenuItemView.b {
        b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.b
        public androidx.appcompat.view.menu.p a() {
            a aVar = c.this.O;
            if (aVar != null) {
                return aVar.c();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class RunnableC0023c implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private e f1714p;

        public RunnableC0023c(e eVar) {
            this.f1714p = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.f1378r != null) {
                c.this.f1378r.d();
            }
            View view = (View) c.this.f1384x;
            if (view != null && view.getWindowToken() != null && this.f1714p.m()) {
                c.this.N = this.f1714p;
            }
            c.this.P = null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class d extends r implements ActionMenuView.a {

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class a extends q0 {

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            final /* synthetic */ c f1717y;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(View view, c cVar) {
                super(view);
                this.f1717y = cVar;
            }

            @Override // androidx.appcompat.widget.q0
            public androidx.appcompat.view.menu.p b() {
                e eVar = c.this.N;
                if (eVar == null) {
                    return null;
                }
                return eVar.c();
            }

            @Override // androidx.appcompat.widget.q0
            public boolean c() {
                c.this.K();
                return true;
            }

            @Override // androidx.appcompat.widget.q0
            public boolean d() {
                c cVar = c.this;
                if (cVar.P != null) {
                    return false;
                }
                cVar.B();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, h.a.f11079h);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            j1.a(this, getContentDescription());
            setOnTouchListener(new a(this, c.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean b() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            c.this.K();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i10, int i11, int i12, int i13) {
            boolean frame = super.setFrame(i10, i11, i12, i13);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                v3.a.l(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class e extends androidx.appcompat.view.menu.l {
        public e(Context context, androidx.appcompat.view.menu.g gVar, View view, boolean z10) {
            super(context, gVar, view, z10, h.a.f11080i);
            h(8388613);
            j(c.this.R);
        }

        @Override // androidx.appcompat.view.menu.l
        protected void e() {
            if (c.this.f1378r != null) {
                c.this.f1378r.close();
            }
            c.this.N = null;
            super.e();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class f implements androidx.appcompat.view.menu.m.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void c(androidx.appcompat.view.menu.g gVar, boolean z10) {
            if (gVar instanceof androidx.appcompat.view.menu.r) {
                gVar.D().e(false);
            }
            androidx.appcompat.view.menu.m.a aVarM = c.this.m();
            if (aVarM != null) {
                aVarM.c(gVar, z10);
            }
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean d(androidx.appcompat.view.menu.g gVar) {
            if (gVar == c.this.f1378r) {
                return false;
            }
            c.this.S = ((androidx.appcompat.view.menu.r) gVar).getItem().getItemId();
            androidx.appcompat.view.menu.m.a aVarM = c.this.m();
            if (aVarM != null) {
                return aVarM.d(gVar);
            }
            return false;
        }
    }

    public c(Context context) {
        super(context, h.g.f11174c, h.g.f11173b);
        this.M = new SparseBooleanArray();
        this.R = new f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View z(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f1384x;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if ((childAt instanceof androidx.appcompat.view.menu.n.a) && ((androidx.appcompat.view.menu.n.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public Drawable A() {
        d dVar = this.f1711z;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.B) {
            return this.A;
        }
        return null;
    }

    public boolean B() {
        Object obj;
        RunnableC0023c runnableC0023c = this.P;
        if (runnableC0023c != null && (obj = this.f1384x) != null) {
            ((View) obj).removeCallbacks(runnableC0023c);
            this.P = null;
            return true;
        }
        e eVar = this.N;
        if (eVar == null) {
            return false;
        }
        eVar.b();
        return true;
    }

    public boolean C() {
        a aVar = this.O;
        if (aVar == null) {
            return false;
        }
        aVar.b();
        return true;
    }

    public boolean D() {
        return this.P != null || E();
    }

    public boolean E() {
        e eVar = this.N;
        return eVar != null && eVar.d();
    }

    public void F(Configuration configuration) {
        if (!this.H) {
            this.G = androidx.appcompat.view.a.b(this.f1377q).d();
        }
        androidx.appcompat.view.menu.g gVar = this.f1378r;
        if (gVar != null) {
            gVar.K(true);
        }
    }

    public void G(boolean z10) {
        this.K = z10;
    }

    public void H(ActionMenuView actionMenuView) {
        this.f1384x = actionMenuView;
        actionMenuView.b(this.f1378r);
    }

    public void I(Drawable drawable) {
        d dVar = this.f1711z;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            this.B = true;
            this.A = drawable;
        }
    }

    public void J(boolean z10) {
        this.C = z10;
        this.D = true;
    }

    public boolean K() {
        androidx.appcompat.view.menu.g gVar;
        if (!this.C || E() || (gVar = this.f1378r) == null || this.f1384x == null || this.P != null || gVar.z().isEmpty()) {
            return false;
        }
        RunnableC0023c runnableC0023c = new RunnableC0023c(new e(this.f1377q, this.f1378r, this.f1711z, true));
        this.P = runnableC0023c;
        ((View) this.f1384x).post(runnableC0023c);
        return true;
    }

    @Override // androidx.appcompat.view.menu.b
    public void b(androidx.appcompat.view.menu.i iVar, androidx.appcompat.view.menu.n.a aVar) {
        aVar.d(iVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f1384x);
        if (this.Q == null) {
            this.Q = new b();
        }
        actionMenuItemView.setPopupCallback(this.Q);
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public void c(androidx.appcompat.view.menu.g gVar, boolean z10) {
        y();
        super.c(gVar, z10);
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public void d(boolean z10) {
        super.d(z10);
        ((View) this.f1384x).requestLayout();
        androidx.appcompat.view.menu.g gVar = this.f1378r;
        boolean z11 = false;
        if (gVar != null) {
            ArrayList arrayListS = gVar.s();
            int size = arrayListS.size();
            for (int i10 = 0; i10 < size; i10++) {
                f4.b bVarB = ((androidx.appcompat.view.menu.i) arrayListS.get(i10)).b();
                if (bVarB != null) {
                    bVarB.h(this);
                }
            }
        }
        androidx.appcompat.view.menu.g gVar2 = this.f1378r;
        ArrayList arrayListZ = gVar2 != null ? gVar2.z() : null;
        if (this.C && arrayListZ != null) {
            int size2 = arrayListZ.size();
            if (size2 == 1) {
                z11 = !((androidx.appcompat.view.menu.i) arrayListZ.get(0)).isActionViewExpanded();
            } else if (size2 > 0) {
                z11 = true;
            }
        }
        if (z11) {
            if (this.f1711z == null) {
                this.f1711z = new d(this.f1376p);
            }
            ViewGroup viewGroup = (ViewGroup) this.f1711z.getParent();
            if (viewGroup != this.f1384x) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f1711z);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f1384x;
                actionMenuView.addView(this.f1711z, actionMenuView.D());
            }
        } else {
            d dVar = this.f1711z;
            if (dVar != null) {
                Object parent = dVar.getParent();
                Object obj = this.f1384x;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f1711z);
                }
            }
        }
        ((ActionMenuView) this.f1384x).setOverflowReserved(this.C);
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean e() {
        ArrayList arrayListE;
        int size;
        int i10;
        int iJ;
        c cVar = this;
        androidx.appcompat.view.menu.g gVar = cVar.f1378r;
        View view = null;
        int i11 = 0;
        if (gVar != null) {
            arrayListE = gVar.E();
            size = arrayListE.size();
        } else {
            arrayListE = null;
            size = 0;
        }
        int i12 = cVar.G;
        int i13 = cVar.F;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) cVar.f1384x;
        boolean z10 = false;
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < size; i16++) {
            androidx.appcompat.view.menu.i iVar = (androidx.appcompat.view.menu.i) arrayListE.get(i16);
            if (iVar.o()) {
                i14++;
            } else if (iVar.n()) {
                i15++;
            } else {
                z10 = true;
            }
            if (cVar.K && iVar.isActionViewExpanded()) {
                i12 = 0;
            }
        }
        if (cVar.C && (z10 || i15 + i14 > i12)) {
            i12--;
        }
        int i17 = i12 - i14;
        SparseBooleanArray sparseBooleanArray = cVar.M;
        sparseBooleanArray.clear();
        if (cVar.I) {
            int i18 = cVar.L;
            iJ = i13 / i18;
            i10 = i18 + ((i13 % i18) / iJ);
        } else {
            i10 = 0;
            iJ = 0;
        }
        int i19 = 0;
        int i20 = 0;
        while (i19 < size) {
            androidx.appcompat.view.menu.i iVar2 = (androidx.appcompat.view.menu.i) arrayListE.get(i19);
            if (iVar2.o()) {
                View viewN = cVar.n(iVar2, view, viewGroup);
                if (cVar.I) {
                    iJ -= ActionMenuView.J(viewN, i10, iJ, iMakeMeasureSpec, i11);
                } else {
                    viewN.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewN.getMeasuredWidth();
                i13 -= measuredWidth;
                if (i20 == 0) {
                    i20 = measuredWidth;
                }
                int groupId = iVar2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                iVar2.u(true);
            } else {
                if (iVar2.n()) {
                    int groupId2 = iVar2.getGroupId();
                    boolean z11 = sparseBooleanArray.get(groupId2);
                    boolean z12 = (i17 > 0 || z11) && i13 > 0 && (!cVar.I || iJ > 0);
                    boolean z13 = z12;
                    if (z12) {
                        View viewN2 = cVar.n(iVar2, null, viewGroup);
                        if (cVar.I) {
                            int iJ2 = ActionMenuView.J(viewN2, i10, iJ, iMakeMeasureSpec, 0);
                            iJ -= iJ2;
                            if (iJ2 == 0) {
                                z13 = false;
                            }
                        } else {
                            viewN2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        }
                        boolean z14 = z13;
                        int measuredWidth2 = viewN2.getMeasuredWidth();
                        i13 -= measuredWidth2;
                        if (i20 == 0) {
                            i20 = measuredWidth2;
                        }
                        z12 = z14 & (!cVar.I ? i13 + i20 <= 0 : i13 < 0);
                    }
                    if (z12 && groupId2 != 0) {
                        sparseBooleanArray.put(groupId2, true);
                    } else if (z11) {
                        sparseBooleanArray.put(groupId2, false);
                        for (int i21 = 0; i21 < i19; i21++) {
                            androidx.appcompat.view.menu.i iVar3 = (androidx.appcompat.view.menu.i) arrayListE.get(i21);
                            if (iVar3.getGroupId() == groupId2) {
                                if (iVar3.l()) {
                                    i17++;
                                }
                                iVar3.u(false);
                            }
                        }
                    }
                    if (z12) {
                        i17--;
                    }
                    iVar2.u(z12);
                } else {
                    size = size;
                    iVar2.u(false);
                }
                i19++;
                view = null;
                cVar = this;
                size = size;
                i11 = 0;
            }
            i19++;
            view = null;
            cVar = this;
            size = size;
            i11 = 0;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public void i(Context context, androidx.appcompat.view.menu.g gVar) {
        super.i(context, gVar);
        Resources resources = context.getResources();
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(context);
        if (!this.D) {
            this.C = aVarB.f();
        }
        if (!this.J) {
            this.E = aVarB.c();
        }
        if (!this.H) {
            this.G = aVarB.d();
        }
        int measuredWidth = this.E;
        if (this.C) {
            if (this.f1711z == null) {
                d dVar = new d(this.f1376p);
                this.f1711z = dVar;
                if (this.B) {
                    dVar.setImageDrawable(this.A);
                    this.A = null;
                    this.B = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f1711z.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f1711z.getMeasuredWidth();
        } else {
            this.f1711z = null;
        }
        this.F = measuredWidth;
        this.L = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public boolean k(androidx.appcompat.view.menu.r rVar) {
        boolean z10 = false;
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        androidx.appcompat.view.menu.r rVar2 = rVar;
        while (rVar2.e0() != this.f1378r) {
            rVar2 = (androidx.appcompat.view.menu.r) rVar2.e0();
        }
        View viewZ = z(rVar2.getItem());
        if (viewZ == null) {
            return false;
        }
        this.S = rVar.getItem().getItemId();
        int size = rVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = rVar.getItem(i10);
            if (item.isVisible() && item.getIcon() != null) {
                z10 = true;
                break;
            }
        }
        a aVar = new a(this.f1377q, rVar, viewZ);
        this.O = aVar;
        aVar.g(z10);
        this.O.k();
        super.k(rVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.b
    public boolean l(ViewGroup viewGroup, int i10) {
        if (viewGroup.getChildAt(i10) == this.f1711z) {
            return false;
        }
        return super.l(viewGroup, i10);
    }

    @Override // androidx.appcompat.view.menu.b
    public View n(androidx.appcompat.view.menu.i iVar, View view, ViewGroup viewGroup) {
        View actionView = iVar.getActionView();
        if (actionView == null || iVar.j()) {
            actionView = super.n(iVar, view, viewGroup);
        }
        actionView.setVisibility(iVar.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.b
    public androidx.appcompat.view.menu.n o(ViewGroup viewGroup) {
        androidx.appcompat.view.menu.n nVar = this.f1384x;
        androidx.appcompat.view.menu.n nVarO = super.o(viewGroup);
        if (nVar != nVarO) {
            ((ActionMenuView) nVarO).setPresenter(this);
        }
        return nVarO;
    }

    @Override // androidx.appcompat.view.menu.b
    public boolean q(int i10, androidx.appcompat.view.menu.i iVar) {
        return iVar.l();
    }

    public boolean y() {
        return B() | C();
    }
}
