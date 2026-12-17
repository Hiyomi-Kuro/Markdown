package com.google.android.material.snackbar;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.g0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.internal.m;
import f4.u0;
import f8.g;
import f8.k;
import p7.j;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class BaseTransientBottomBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final TimeInterpolator f8272a = q7.a.f16849b;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final TimeInterpolator f8273b = q7.a.f16848a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final TimeInterpolator f8274c = q7.a.f16851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final boolean f8276e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int[] f8277f = {p7.a.G};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f8278g = BaseTransientBottomBar.class.getSimpleName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final Handler f8275d = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class Behavior extends SwipeDismissBehavior<View> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final b f8279k = new b(this);

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public boolean F(View view) {
            return this.f8279k.a(view);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.b
        public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            this.f8279k.b(coordinatorLayout, view, motionEvent);
            return super.k(coordinatorLayout, view, motionEvent);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                g0.a(message.obj);
                throw null;
            }
            if (i10 != 1) {
                return false;
            }
            g0.a(message.obj);
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class b {
        public b(SwipeDismissBehavior swipeDismissBehavior) {
            swipeDismissBehavior.L(0.1f);
            swipeDismissBehavior.K(0.6f);
            swipeDismissBehavior.M(0);
        }

        public boolean a(View view) {
            return view instanceof c;
        }

        public void b(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (coordinatorLayout.A(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    com.google.android.material.snackbar.a.b().e(null);
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                com.google.android.material.snackbar.a.b().f(null);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    protected static class c extends FrameLayout {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private static final View.OnTouchListener f8280z = new a();

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        k f8281p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f8282q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final float f8283r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final float f8284s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final int f8285t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final int f8286u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private ColorStateList f8287v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private PorterDuff.Mode f8288w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private Rect f8289x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private boolean f8290y;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class a implements View.OnTouchListener {
            a() {
            }

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        protected c(Context context, AttributeSet attributeSet) {
            super(i8.a.c(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, j.f16510y4);
            if (typedArrayObtainStyledAttributes.hasValue(j.F4)) {
                u0.w0(this, typedArrayObtainStyledAttributes.getDimensionPixelSize(j.F4, 0));
            }
            this.f8282q = typedArrayObtainStyledAttributes.getInt(j.B4, 0);
            if (typedArrayObtainStyledAttributes.hasValue(j.H4) || typedArrayObtainStyledAttributes.hasValue(j.I4)) {
                this.f8281p = k.e(context2, attributeSet, 0, 0).m();
            }
            this.f8283r = typedArrayObtainStyledAttributes.getFloat(j.C4, 1.0f);
            setBackgroundTintList(c8.c.a(context2, typedArrayObtainStyledAttributes, j.D4));
            setBackgroundTintMode(m.f(typedArrayObtainStyledAttributes.getInt(j.E4, -1), PorterDuff.Mode.SRC_IN));
            this.f8284s = typedArrayObtainStyledAttributes.getFloat(j.A4, 1.0f);
            this.f8285t = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.f16518z4, -1);
            this.f8286u = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.G4, -1);
            typedArrayObtainStyledAttributes.recycle();
            setOnTouchListener(f8280z);
            setFocusable(true);
            if (getBackground() == null) {
                u0.s0(this, a());
            }
        }

        private Drawable a() {
            int iK = u7.a.k(this, p7.a.f16172k, p7.a.f16169h, getBackgroundOverlayColorAlpha());
            k kVar = this.f8281p;
            Drawable drawableD = kVar != null ? BaseTransientBottomBar.d(iK, kVar) : BaseTransientBottomBar.c(iK, getResources());
            if (this.f8287v == null) {
                return v3.a.r(drawableD);
            }
            Drawable drawableR = v3.a.r(drawableD);
            v3.a.o(drawableR, this.f8287v);
            return drawableR;
        }

        private void b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.f8289x = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }

        private void setBaseTransientBottomBar(BaseTransientBottomBar baseTransientBottomBar) {
        }

        float getActionTextColorAlpha() {
            return this.f8284s;
        }

        int getAnimationMode() {
            return this.f8282q;
        }

        float getBackgroundOverlayColorAlpha() {
            return this.f8283r;
        }

        int getMaxInlineActionWidth() {
            return this.f8286u;
        }

        int getMaxWidth() {
            return this.f8285t;
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            u0.l0(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void onDetachedFromWindow() {
            super.onDetachedFromWindow();
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            super.onLayout(z10, i10, i11, i12, i13);
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (this.f8285t > 0) {
                int measuredWidth = getMeasuredWidth();
                int i12 = this.f8285t;
                if (measuredWidth > i12) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i11);
                }
            }
        }

        void setAnimationMode(int i10) {
            this.f8282q = i10;
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.f8287v != null) {
                drawable = v3.a.r(drawable.mutate());
                v3.a.o(drawable, this.f8287v);
                v3.a.p(drawable, this.f8288w);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.f8287v = colorStateList;
            if (getBackground() != null) {
                Drawable drawableR = v3.a.r(getBackground().mutate());
                v3.a.o(drawableR, colorStateList);
                v3.a.p(drawableR, this.f8288w);
                if (drawableR != getBackground()) {
                    super.setBackgroundDrawable(drawableR);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.f8288w = mode;
            if (getBackground() != null) {
                Drawable drawableR = v3.a.r(getBackground().mutate());
                v3.a.p(drawableR, mode);
                if (drawableR != getBackground()) {
                    super.setBackgroundDrawable(drawableR);
                }
            }
        }

        @Override // android.view.View
        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (this.f8290y || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            b((ViewGroup.MarginLayoutParams) layoutParams);
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f8280z);
            super.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static GradientDrawable c(int i10, Resources resources) {
        float dimension = resources.getDimension(p7.c.P);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(i10);
        return gradientDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g d(int i10, k kVar) {
        g gVar = new g(kVar);
        gVar.R(ColorStateList.valueOf(i10));
        return gVar;
    }
}
