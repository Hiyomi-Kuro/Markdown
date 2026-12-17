package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f1521p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View f1522q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View f1523r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f1524s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    Drawable f1525t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    Drawable f1526u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    Drawable f1527v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    boolean f1528w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f1529x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f1530y;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class a {
        public static void a(ActionBarContainer actionBarContainer) {
            actionBarContainer.invalidateOutline();
        }
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        f4.u0.s0(this, new b(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.j.f11208a);
        this.f1525t = typedArrayObtainStyledAttributes.getDrawable(h.j.f11213b);
        this.f1526u = typedArrayObtainStyledAttributes.getDrawable(h.j.f11223d);
        this.f1530y = typedArrayObtainStyledAttributes.getDimensionPixelSize(h.j.f11253j, -1);
        boolean z10 = true;
        if (getId() == h.f.H) {
            this.f1528w = true;
            this.f1527v = typedArrayObtainStyledAttributes.getDrawable(h.j.f11218c);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f1528w ? this.f1525t != null || this.f1526u != null : this.f1527v != null) {
            z10 = false;
        }
        setWillNotDraw(z10);
    }

    private int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    private boolean b(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f1525t;
        if (drawable != null && drawable.isStateful()) {
            this.f1525t.setState(getDrawableState());
        }
        Drawable drawable2 = this.f1526u;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f1526u.setState(getDrawableState());
        }
        Drawable drawable3 = this.f1527v;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f1527v.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f1522q;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f1525t;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f1526u;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f1527v;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f1523r = findViewById(h.f.f11146a);
        this.f1524s = findViewById(h.f.f11151f);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f1521p || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        Drawable drawable;
        super.onLayout(z10, i10, i11, i12, i13);
        View view = this.f1522q;
        boolean z11 = true;
        boolean z12 = false;
        boolean z13 = (view == null || view.getVisibility() == 8) ? false : true;
        if (view != null && view.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            int measuredHeight2 = measuredHeight - view.getMeasuredHeight();
            int i14 = layoutParams.bottomMargin;
            view.layout(i10, measuredHeight2 - i14, i12, measuredHeight - i14);
        }
        if (this.f1528w) {
            Drawable drawable2 = this.f1527v;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z11 = false;
            }
        } else {
            if (this.f1525t != null) {
                if (this.f1523r.getVisibility() == 0) {
                    this.f1525t.setBounds(this.f1523r.getLeft(), this.f1523r.getTop(), this.f1523r.getRight(), this.f1523r.getBottom());
                } else {
                    View view2 = this.f1524s;
                    if (view2 == null || view2.getVisibility() != 0) {
                        this.f1525t.setBounds(0, 0, 0, 0);
                    } else {
                        this.f1525t.setBounds(this.f1524s.getLeft(), this.f1524s.getTop(), this.f1524s.getRight(), this.f1524s.getBottom());
                    }
                }
                z12 = true;
            }
            this.f1529x = z13;
            if (!z13 || (drawable = this.f1526u) == null) {
                z11 = z12;
            } else {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
        }
        if (z11) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int iA;
        int i12;
        if (this.f1523r == null && View.MeasureSpec.getMode(i11) == Integer.MIN_VALUE && (i12 = this.f1530y) >= 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.min(i12, View.MeasureSpec.getSize(i11)), IntCompanionObject.MIN_VALUE);
        }
        super.onMeasure(i10, i11);
        if (this.f1523r == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i11);
        View view = this.f1522q;
        if (view == null || view.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        if (b(this.f1523r)) {
            iA = !b(this.f1524s) ? a(this.f1524s) : 0;
        } else {
            iA = a(this.f1523r);
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min(iA + a(this.f1522q), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i11) : IntCompanionObject.MAX_VALUE));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f1525t;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f1525t);
        }
        this.f1525t = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f1523r;
            if (view != null) {
                this.f1525t.setBounds(view.getLeft(), this.f1523r.getTop(), this.f1523r.getRight(), this.f1523r.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.f1528w ? !(this.f1525t != null || this.f1526u != null) : this.f1527v == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        a.a(this);
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f1527v;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f1527v);
        }
        this.f1527v = drawable;
        boolean z10 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f1528w && (drawable2 = this.f1527v) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.f1528w ? !(this.f1525t != null || this.f1526u != null) : this.f1527v == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        a.a(this);
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f1526u;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f1526u);
        }
        this.f1526u = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f1529x && (drawable2 = this.f1526u) != null) {
                drawable2.setBounds(this.f1522q.getLeft(), this.f1522q.getTop(), this.f1522q.getRight(), this.f1522q.getBottom());
            }
        }
        boolean z10 = false;
        if (!this.f1528w ? !(this.f1525t != null || this.f1526u != null) : this.f1527v == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        a.a(this);
    }

    public void setTabContainer(y0 y0Var) {
        View view = this.f1522q;
        if (view != null) {
            removeView(view);
        }
        this.f1522q = y0Var;
    }

    public void setTransitioning(boolean z10) {
        this.f1521p = z10;
        setDescendantFocusability(z10 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.f1525t;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
        Drawable drawable2 = this.f1526u;
        if (drawable2 != null) {
            drawable2.setVisible(z10, false);
        }
        Drawable drawable3 = this.f1527v;
        if (drawable3 != null) {
            drawable3.setVisible(z10, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        if (drawable == this.f1525t && !this.f1528w) {
            return true;
        }
        if (drawable == this.f1526u && this.f1529x) {
            return true;
        }
        return (drawable == this.f1527v && this.f1528w) || super.verifyDrawable(drawable);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i10) {
        if (i10 != 0) {
            return super.startActionModeForChild(view, callback, i10);
        }
        return null;
    }
}
