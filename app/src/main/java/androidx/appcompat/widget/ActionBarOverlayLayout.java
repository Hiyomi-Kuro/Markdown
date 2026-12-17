package androidx.appcompat.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import f4.u1;
import java.util.Spliterator;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements l0, f4.c0, f4.d0 {
    static final int[] U = {h.a.f11073b, android.R.attr.windowContentOverlay};
    private int A;
    private int B;
    private final Rect C;
    private final Rect D;
    private final Rect E;
    private final Rect F;
    private final Rect G;
    private final Rect H;
    private final Rect I;
    private u1 J;
    private u1 K;
    private u1 L;
    private u1 M;
    private d N;
    private OverScroller O;
    ViewPropertyAnimator P;
    final AnimatorListenerAdapter Q;
    private final Runnable R;
    private final Runnable S;
    private final f4.e0 T;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f1536p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1537q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ContentFrameLayout f1538r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    ActionBarContainer f1539s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private m0 f1540t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Drawable f1541u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f1542v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f1543w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f1544x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f1545y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    boolean f1546z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.P = null;
            actionBarOverlayLayout.f1546z = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.P = null;
            actionBarOverlayLayout.f1546z = false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.u();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.P = actionBarOverlayLayout.f1539s.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.Q);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.u();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.P = actionBarOverlayLayout.f1539s.animate().translationY(-ActionBarOverlayLayout.this.f1539s.getHeight()).setListener(ActionBarOverlayLayout.this.Q);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface d {
        void a();

        void b();

        void c(boolean z10);

        void d();

        void e();

        void onWindowVisibilityChanged(int i10);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class e extends ViewGroup.MarginLayoutParams {
        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public e(int i10, int i11) {
            super(i10, i11);
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1537q = 0;
        this.C = new Rect();
        this.D = new Rect();
        this.E = new Rect();
        this.F = new Rect();
        this.G = new Rect();
        this.H = new Rect();
        this.I = new Rect();
        u1 u1Var = u1.f10157b;
        this.J = u1Var;
        this.K = u1Var;
        this.L = u1Var;
        this.M = u1Var;
        this.Q = new a();
        this.R = new b();
        this.S = new c();
        v(context);
        this.T = new f4.e0(this);
    }

    private void A() {
        u();
        this.R.run();
    }

    private boolean B(float f10) {
        this.O.fling(0, 0, 0, (int) f10, 0, 0, IntCompanionObject.MIN_VALUE, IntCompanionObject.MAX_VALUE);
        return this.O.getFinalY() > this.f1539s.getHeight();
    }

    private void p() {
        u();
        this.S.run();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private boolean q(View view, Rect rect, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14;
        e eVar = (e) view.getLayoutParams();
        if (z10) {
            int i10 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
            int i11 = rect.left;
            if (i10 != i11) {
                ((ViewGroup.MarginLayoutParams) eVar).leftMargin = i11;
                z14 = true;
            } else {
                z14 = false;
            }
        } else {
            z14 = false;
        }
        if (z11) {
            int i12 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
            int i13 = rect.top;
            if (i12 != i13) {
                ((ViewGroup.MarginLayoutParams) eVar).topMargin = i13;
                z14 = true;
            }
        }
        if (z13) {
            int i14 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
            int i15 = rect.right;
            if (i14 != i15) {
                ((ViewGroup.MarginLayoutParams) eVar).rightMargin = i15;
                z14 = true;
            }
        }
        if (z12) {
            int i16 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            int i17 = rect.bottom;
            if (i16 != i17) {
                ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = i17;
                return true;
            }
        }
        return z14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private m0 t(View view) {
        if (view instanceof m0) {
            return (m0) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    private void v(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(U);
        this.f1536p = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f1541u = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f1542v = context.getApplicationInfo().targetSdkVersion < 19;
        this.O = new OverScroller(context);
    }

    private void x() {
        u();
        postDelayed(this.S, 600L);
    }

    private void y() {
        u();
        postDelayed(this.R, 600L);
    }

    @Override // androidx.appcompat.widget.l0
    public void a(Menu menu, androidx.appcompat.view.menu.m.a aVar) {
        z();
        this.f1540t.a(menu, aVar);
    }

    @Override // androidx.appcompat.widget.l0
    public boolean b() {
        z();
        return this.f1540t.b();
    }

    @Override // androidx.appcompat.widget.l0
    public void c() {
        z();
        this.f1540t.c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // androidx.appcompat.widget.l0
    public boolean d() {
        z();
        return this.f1540t.d();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f1541u == null || this.f1542v) {
            return;
        }
        int bottom = this.f1539s.getVisibility() == 0 ? (int) (this.f1539s.getBottom() + this.f1539s.getTranslationY() + 0.5f) : 0;
        this.f1541u.setBounds(0, bottom, getWidth(), this.f1541u.getIntrinsicHeight() + bottom);
        this.f1541u.draw(canvas);
    }

    @Override // androidx.appcompat.widget.l0
    public boolean e() {
        z();
        return this.f1540t.e();
    }

    @Override // androidx.appcompat.widget.l0
    public boolean f() {
        z();
        return this.f1540t.f();
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.l0
    public boolean g() {
        z();
        return this.f1540t.g();
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f1539s;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.T.a();
    }

    public CharSequence getTitle() {
        z();
        return this.f1540t.getTitle();
    }

    @Override // androidx.appcompat.widget.l0
    public void h(int i10) {
        z();
        if (i10 == 2) {
            this.f1540t.r();
        } else if (i10 == 5) {
            this.f1540t.s();
        } else {
            if (i10 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // androidx.appcompat.widget.l0
    public void i() {
        z();
        this.f1540t.h();
    }

    @Override // f4.d0
    public void j(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        k(view, i10, i11, i12, i13, i14);
    }

    @Override // f4.c0
    public void k(View view, int i10, int i11, int i12, int i13, int i14) {
        if (i14 == 0) {
            onNestedScroll(view, i10, i11, i12, i13);
        }
    }

    @Override // f4.c0
    public boolean l(View view, View view2, int i10, int i11) {
        return i11 == 0 && onStartNestedScroll(view, view2, i10);
    }

    @Override // f4.c0
    public void m(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
    }

    @Override // f4.c0
    public void n(View view, int i10) {
        if (i10 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // f4.c0
    public void o(View view, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 0) {
            onNestedPreScroll(view, i10, i11, iArr);
        }
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        z();
        u1 u1VarY = u1.y(windowInsets, this);
        boolean zQ = q(this.f1539s, new Rect(u1VarY.j(), u1VarY.l(), u1VarY.k(), u1VarY.i()), true, true, false, true);
        f4.u0.h(this, u1VarY, this.C);
        Rect rect = this.C;
        u1 u1VarM = u1VarY.m(rect.left, rect.top, rect.right, rect.bottom);
        this.J = u1VarM;
        boolean z10 = true;
        if (!this.K.equals(u1VarM)) {
            this.K = this.J;
            zQ = true;
        }
        if (this.D.equals(this.C)) {
            z10 = zQ;
        } else {
            this.D.set(this.C);
        }
        if (z10) {
            requestLayout();
        }
        return u1VarY.a().c().b().w();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        v(getContext());
        f4.u0.l0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i15 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + paddingLeft;
                int i16 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + paddingTop;
                childAt.layout(i15, i16, measuredWidth + i15, measuredHeight + i16);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int measuredHeight;
        z();
        measureChildWithMargins(this.f1539s, i10, 0, i11, 0);
        e eVar = (e) this.f1539s.getLayoutParams();
        int iMax = Math.max(0, this.f1539s.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int iMax2 = Math.max(0, this.f1539s.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f1539s.getMeasuredState());
        boolean z10 = (f4.u0.M(this) & Spliterator.NONNULL) != 0;
        if (z10) {
            measuredHeight = this.f1536p;
            if (this.f1544x && this.f1539s.getTabContainer() != null) {
                measuredHeight += this.f1536p;
            }
        } else {
            measuredHeight = this.f1539s.getVisibility() != 8 ? this.f1539s.getMeasuredHeight() : 0;
        }
        this.E.set(this.C);
        u1 u1Var = this.J;
        this.L = u1Var;
        if (this.f1543w || z10) {
            this.L = new u1.b(this.L).d(u3.f.b(u1Var.j(), this.L.l() + measuredHeight, this.L.k(), this.L.i())).a();
        } else {
            Rect rect = this.E;
            rect.top += measuredHeight;
            rect.bottom = rect.bottom;
            this.L = u1Var.m(0, measuredHeight, 0, 0);
        }
        q(this.f1538r, this.E, true, true, true, true);
        if (!this.M.equals(this.L)) {
            u1 u1Var2 = this.L;
            this.M = u1Var2;
            f4.u0.i(this.f1538r, u1Var2);
        }
        measureChildWithMargins(this.f1538r, i10, 0, i11, 0);
        e eVar2 = (e) this.f1538r.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f1538r.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f1538r.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f1538r.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i10, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(iMax4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i11, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (!this.f1545y || !z10) {
            return false;
        }
        if (B(f11)) {
            p();
        } else {
            A();
        }
        this.f1546z = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        int i14 = this.A + i11;
        this.A = i14;
        setActionBarHideOffset(i14);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        this.T.b(view, view2, i10);
        this.A = getActionBarHideOffset();
        u();
        d dVar = this.N;
        if (dVar != null) {
            dVar.e();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        if ((i10 & 2) == 0 || this.f1539s.getVisibility() != 0) {
            return false;
        }
        return this.f1545y;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        if (this.f1545y && !this.f1546z) {
            if (this.A <= this.f1539s.getHeight()) {
                y();
            } else {
                x();
            }
        }
        d dVar = this.N;
        if (dVar != null) {
            dVar.b();
        }
    }

    @Override // android.view.View
    public void onWindowSystemUiVisibilityChanged(int i10) {
        super.onWindowSystemUiVisibilityChanged(i10);
        z();
        int i11 = this.B ^ i10;
        this.B = i10;
        boolean z10 = (i10 & 4) == 0;
        boolean z11 = (i10 & Spliterator.NONNULL) != 0;
        d dVar = this.N;
        if (dVar != null) {
            dVar.c(!z11);
            if (z10 || !z11) {
                this.N.a();
            } else {
                this.N.d();
            }
        }
        if ((i11 & Spliterator.NONNULL) == 0 || this.N == null) {
            return;
        }
        f4.u0.l0(this);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        this.f1537q = i10;
        d dVar = this.N;
        if (dVar != null) {
            dVar.onWindowVisibilityChanged(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public e generateDefaultLayoutParams() {
        return new e(-1, -1);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public e generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    public void setActionBarHideOffset(int i10) {
        u();
        this.f1539s.setTranslationY(-Math.max(0, Math.min(i10, this.f1539s.getHeight())));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.N = dVar;
        if (getWindowToken() != null) {
            this.N.onWindowVisibilityChanged(this.f1537q);
            int i10 = this.B;
            if (i10 != 0) {
                onWindowSystemUiVisibilityChanged(i10);
                f4.u0.l0(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z10) {
        this.f1544x = z10;
    }

    public void setHideOnContentScrollEnabled(boolean z10) {
        if (z10 != this.f1545y) {
            this.f1545y = z10;
            if (z10) {
                return;
            }
            u();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i10) {
        z();
        this.f1540t.setIcon(i10);
    }

    public void setLogo(int i10) {
        z();
        this.f1540t.l(i10);
    }

    public void setOverlayMode(boolean z10) {
        this.f1543w = z10;
        this.f1542v = z10 && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z10) {
    }

    public void setUiOptions(int i10) {
    }

    @Override // androidx.appcompat.widget.l0
    public void setWindowCallback(Window.Callback callback) {
        z();
        this.f1540t.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.l0
    public void setWindowTitle(CharSequence charSequence) {
        z();
        this.f1540t.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    void u() {
        removeCallbacks(this.R);
        removeCallbacks(this.S);
        ViewPropertyAnimator viewPropertyAnimator = this.P;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public boolean w() {
        return this.f1543w;
    }

    void z() {
        if (this.f1538r == null) {
            this.f1538r = (ContentFrameLayout) findViewById(h.f.f11147b);
            this.f1539s = (ActionBarContainer) findViewById(h.f.f11148c);
            this.f1540t = t(findViewById(h.f.f11146a));
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        z();
        this.f1540t.setIcon(drawable);
    }
}
