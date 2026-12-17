package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class a extends ViewGroup {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected final C0022a f1658p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final Context f1659q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected ActionMenuView f1660r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected c f1661s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected int f1662t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected f4.c1 f1663u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f1664v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f1665w;

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    protected class C0022a implements f4.d1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f1666a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1667b;

        protected C0022a() {
        }

        @Override // f4.d1
        public void a(View view) {
            this.f1666a = true;
        }

        @Override // f4.d1
        public void b(View view) {
            if (this.f1666a) {
                return;
            }
            a aVar = a.this;
            aVar.f1663u = null;
            a.super.setVisibility(this.f1667b);
        }

        @Override // f4.d1
        public void c(View view) {
            a.super.setVisibility(0);
            this.f1666a = false;
        }

        public C0022a d(f4.c1 c1Var, int i10) {
            a.this.f1663u = c1Var;
            this.f1667b = i10;
            return this;
        }
    }

    a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1658p = new C0022a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(h.a.f11072a, typedValue, true) || typedValue.resourceId == 0) {
            this.f1659q = context;
        } else {
            this.f1659q = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    protected static int d(int i10, int i11, boolean z10) {
        return z10 ? i10 - i11 : i10 + i11;
    }

    protected int c(View view, int i10, int i11, int i12) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i10, IntCompanionObject.MIN_VALUE), i11);
        return Math.max(0, (i10 - view.getMeasuredWidth()) - i12);
    }

    protected int e(View view, int i10, int i11, int i12, boolean z10) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i13 = i11 + ((i12 - measuredHeight) / 2);
        if (z10) {
            view.layout(i10 - measuredWidth, i13, i10, measuredHeight + i13);
        } else {
            view.layout(i10, i13, i10 + measuredWidth, measuredHeight + i13);
        }
        return z10 ? -measuredWidth : measuredWidth;
    }

    public f4.c1 f(int i10, long j10) {
        f4.c1 c1Var = this.f1663u;
        if (c1Var != null) {
            c1Var.c();
        }
        if (i10 != 0) {
            f4.c1 c1VarB = f4.u0.e(this).b(0.0f);
            c1VarB.e(j10);
            c1VarB.g(this.f1658p.d(c1VarB, i10));
            return c1VarB;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        f4.c1 c1VarB2 = f4.u0.e(this).b(1.0f);
        c1VarB2.e(j10);
        c1VarB2.g(this.f1658p.d(c1VarB2, i10));
        return c1VarB2;
    }

    public int getAnimatedVisibility() {
        return this.f1663u != null ? this.f1658p.f1667b : getVisibility();
    }

    public int getContentHeight() {
        return this.f1662t;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, h.j.f11208a, h.a.f11074c, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(h.j.f11253j, 0));
        typedArrayObtainStyledAttributes.recycle();
        c cVar = this.f1661s;
        if (cVar != null) {
            cVar.F(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f1665w = false;
        }
        if (!this.f1665w) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f1665w = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f1665w = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1664v = false;
        }
        if (!this.f1664v) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f1664v = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f1664v = false;
        }
        return true;
    }

    public abstract void setContentHeight(int i10);

    @Override // android.view.View
    public void setVisibility(int i10) {
        if (i10 != getVisibility()) {
            f4.c1 c1Var = this.f1663u;
            if (c1Var != null) {
                c1Var.c();
            }
            super.setVisibility(i10);
        }
    }
}
