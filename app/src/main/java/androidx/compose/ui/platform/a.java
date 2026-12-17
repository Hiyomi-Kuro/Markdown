package androidx.compose.ui.platform;

import android.content.Context;
import android.os.IBinder;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a extends ViewGroup {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private WeakReference f2727p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private IBinder f2728q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private x0.z f2729r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private x0.a0 f2730s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private l9.a f2731t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f2732u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f2733v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f2734w;

    /* JADX INFO: renamed from: androidx.compose.ui.platform.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class C0036a extends m9.v implements l9.p {
        final a owner;

        C0036a(a owner) {
            super(2);
            this.owner = owner;
        }

        public final void a(x0.o oVar, int i10) {
            if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(-656146368, i10, -1, "androidx.compose.ui.platform.AbstractComposeView.ensureCompositionCreated.<anonymous> (ComposeView.android.kt:249)");
            }
            this.owner.a(oVar, 0);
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

    public /* synthetic */ a(Context context, AttributeSet attributeSet, int i10, int i11, m9.k kVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final x0.a0 b(x0.a0 a0Var) {
        x0.a0 a0Var2 = i(a0Var) ? a0Var : null;
        if (a0Var2 != null) {
            this.f2727p = new WeakReference(a0Var2);
        }
        return a0Var;
    }

    private final void c() {
        if (this.f2733v) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    private final void f() {
        if (this.f2729r == null) {
            try {
                this.f2733v = true;
                this.f2729r = l5.c(this, j(), migration.probe.alias.__NativeAliasF1G.c(-656146368, true, new C0036a(this)));
            } finally {
                this.f2733v = false;
            }
        }
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    private final boolean i(x0.a0 a0Var) {
        return !(a0Var instanceof x0.t3) || ((x0.t3.d) ((x0.t3) a0Var).n0().getValue()).compareTo(x0.t3.d.ShuttingDown) > 0;
    }

    private final x0.a0 j() {
        x0.a0 a0Var;
        x0.a0 a0VarB = this.f2730s;
        if (a0VarB == null) {
            x0.a0 a0VarD = h5.d(this);
            x0.a0 a0Var2 = null;
            a0VarB = a0VarD != null ? b(a0VarD) : null;
            if (a0VarB == null) {
                WeakReference weakReference = this.f2727p;
                if (weakReference != null && (a0Var = (x0.a0) weakReference.get()) != null && i(a0Var)) {
                    a0Var2 = a0Var;
                }
                return a0Var2 == null ? b(h5.h(this)) : a0Var2;
            }
        }
        return a0VarB;
    }

    private final void setParentContext(x0.a0 a0Var) {
        if (this.f2730s != a0Var) {
            this.f2730s = a0Var;
            if (a0Var != null) {
                this.f2727p = null;
            }
            x0.z zVar = this.f2729r;
            if (zVar != null) {
                zVar.a();
                this.f2729r = null;
                if (isAttachedToWindow()) {
                    f();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.f2728q != iBinder) {
            this.f2728q = iBinder;
            this.f2727p = null;
        }
    }

    public abstract void a(x0.o oVar, int i10);

    @Override // android.view.ViewGroup
    public void addView(View view) {
        c();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    protected boolean addViewInLayout(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        c();
        return super.addViewInLayout(view, i10, layoutParams);
    }

    public final void d() {
        if (this.f2730s == null && !isAttachedToWindow()) {
            throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
        }
        f();
    }

    public final void e() {
        x0.z zVar = this.f2729r;
        if (zVar != null) {
            zVar.a();
        }
        this.f2729r = null;
        requestLayout();
    }

    public void g(boolean z10, int i10, int i11, int i12, int i13) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i12 - i10) - getPaddingRight(), (i13 - i11) - getPaddingBottom());
        }
    }

    public final boolean getHasComposition() {
        return this.f2729r != null;
    }

    protected boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.f2732u;
    }

    public void h(int i10, int i11) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i10, i11);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i10)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i11) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i11)));
        setMeasuredDimension(childAt.getMeasuredWidth() + getPaddingLeft() + getPaddingRight(), childAt.getMeasuredHeight() + getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.ViewGroup
    public boolean isTransitionGroup() {
        return !this.f2734w || super.isTransitionGroup();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            f();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        g(z10, i10, i11, i12, i13);
    }

    @Override // android.view.View
    protected final void onMeasure(int i10, int i11) {
        f();
        h(i10, i11);
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i10) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setLayoutDirection(i10);
        }
    }

    public final void setParentCompositionContext(x0.a0 a0Var) {
        setParentContext(a0Var);
    }

    public final void setShowLayoutBounds(boolean z10) {
        this.f2732u = z10;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((j2.__NativeAlias_t1_bf2635) childAt).setShowLayoutBounds(z10);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z10) {
        super.setTransitionGroup(z10);
        this.f2734w = true;
    }

    public final void setViewCompositionStrategy(q4 q4Var) {
        l9.a aVar = this.f2731t;
        if (aVar != null) {
            aVar.b();
        }
        this.f2731t = q4Var.a(this);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setClipChildren(false);
        setClipToPadding(false);
        setImportantForAccessibility(1);
        this.f2731t = q4.f3044a.a().a(this);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10) {
        c();
        super.addView(view, i10);
    }

    @Override // android.view.ViewGroup
    protected boolean addViewInLayout(View view, int i10, ViewGroup.LayoutParams layoutParams, boolean z10) {
        c();
        return super.addViewInLayout(view, i10, layoutParams, z10);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, int i11) {
        c();
        super.addView(view, i10, i11);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        c();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        c();
        super.addView(view, i10, layoutParams);
    }
}
