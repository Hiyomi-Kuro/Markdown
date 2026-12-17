package com.google.android.material.timepicker;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import f4.u0;
import g4.k0;
import java.util.Arrays;
import p7.i;
import p7.j;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class ClockFaceView extends e implements ClockHandView.b {
    private final ClockHandView Q;
    private final Rect R;
    private final RectF S;
    private final Rect T;
    private final SparseArray U;
    private final f4.a V;
    private final int[] W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final float[] f8470a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private final int f8471b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private final int f8472c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private final int f8473d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private final int f8474e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private String[] f8475f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private float f8476g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final ColorStateList f8477h0;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.F(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.Q.i()) - ClockFaceView.this.f8471b0);
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b extends f4.a {
        b() {
        }

        @Override // f4.a
        public void g(View view, k0 k0Var) {
            super.g(view, k0Var);
            int iIntValue = ((Integer) view.getTag(p7.e.f16245p)).intValue();
            if (iIntValue > 0) {
                k0Var.U0((View) ClockFaceView.this.U.get(iIntValue - 1));
            }
            k0Var.p0(k0.f.a(0, 1, iIntValue, 1, false, view.isSelected()));
            k0Var.n0(true);
            k0Var.b(k0.a.f10688i);
        }

        @Override // f4.a
        public boolean j(View view, int i10, Bundle bundle) {
            if (i10 != 16) {
                return super.j(view, i10, bundle);
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            view.getHitRect(ClockFaceView.this.R);
            float fCenterX = ClockFaceView.this.R.centerX();
            float fCenterY = ClockFaceView.this.R.centerY();
            ClockFaceView.this.Q.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
            ClockFaceView.this.Q.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
            return true;
        }
    }

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p7.a.f16182u);
    }

    private void N() {
        RectF rectFE = this.Q.e();
        TextView textViewP = P(rectFE);
        for (int i10 = 0; i10 < this.U.size(); i10++) {
            TextView textView = (TextView) this.U.get(i10);
            if (textView != null) {
                textView.setSelected(textView == textViewP);
                textView.getPaint().setShader(O(rectFE, textView));
                textView.invalidate();
            }
        }
    }

    private RadialGradient O(RectF rectF, TextView textView) {
        textView.getHitRect(this.R);
        this.S.set(this.R);
        textView.getLineBounds(0, this.T);
        RectF rectF2 = this.S;
        Rect rect = this.T;
        rectF2.inset(rect.left, rect.top);
        if (RectF.intersects(rectF, this.S)) {
            return new RadialGradient(rectF.centerX() - this.S.left, rectF.centerY() - this.S.top, rectF.width() * 0.5f, this.W, this.f8470a0, Shader.TileMode.CLAMP);
        }
        return null;
    }

    private TextView P(RectF rectF) {
        float f10 = Float.MAX_VALUE;
        TextView textView = null;
        for (int i10 = 0; i10 < this.U.size(); i10++) {
            TextView textView2 = (TextView) this.U.get(i10);
            if (textView2 != null) {
                textView2.getHitRect(this.R);
                this.S.set(this.R);
                this.S.union(rectF);
                float fWidth = this.S.width() * this.S.height();
                if (fWidth < f10) {
                    textView = textView2;
                    f10 = fWidth;
                }
            }
        }
        return textView;
    }

    private static float Q(float f10, float f11, float f12) {
        return Math.max(Math.max(f10, f11), f12);
    }

    private void S(int i10) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = this.U.size();
        boolean z10 = false;
        for (int i11 = 0; i11 < Math.max(this.f8475f0.length, size); i11++) {
            TextView textView = (TextView) this.U.get(i11);
            if (i11 >= this.f8475f0.length) {
                removeView(textView);
                this.U.remove(i11);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(p7.g.f16260d, (ViewGroup) this, false);
                    this.U.put(i11, textView);
                    addView(textView);
                }
                textView.setText(this.f8475f0[i11]);
                textView.setTag(p7.e.f16245p, Integer.valueOf(i11));
                int i12 = (i11 / 12) + 1;
                textView.setTag(p7.e.f16240k, Integer.valueOf(i12));
                if (i12 > 1) {
                    z10 = true;
                }
                u0.o0(textView, this.V);
                textView.setTextColor(this.f8477h0);
                if (i10 != 0) {
                    textView.setContentDescription(getResources().getString(i10, this.f8475f0[i11]));
                }
            }
        }
        this.Q.p(z10);
    }

    @Override // com.google.android.material.timepicker.e
    public void F(int i10) {
        if (i10 != E()) {
            super.F(i10);
            this.Q.l(E());
        }
    }

    @Override // com.google.android.material.timepicker.e
    protected void H() {
        super.H();
        for (int i10 = 0; i10 < this.U.size(); i10++) {
            ((TextView) this.U.get(i10)).setVisibility(0);
        }
    }

    public void R(String[] strArr, int i10) {
        this.f8475f0 = strArr;
        S(i10);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.b
    public void a(float f10, boolean z10) {
        if (Math.abs(this.f8476g0 - f10) > 0.001f) {
            this.f8476g0 = f10;
            N();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        k0.a1(accessibilityNodeInfo).o0(k0.e.a(1, this.f8475f0.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        N();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iQ = (int) (this.f8474e0 / Q(this.f8472c0 / displayMetrics.heightPixels, this.f8473d0 / displayMetrics.widthPixels, 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iQ, 1073741824);
        setMeasuredDimension(iQ, iQ);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    public ClockFaceView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.R = new Rect();
        this.S = new RectF();
        this.T = new Rect();
        this.U = new SparseArray();
        this.f8470a0 = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.R0, i10, i.f16311n);
        Resources resources = getResources();
        ColorStateList colorStateListA = c8.c.a(context, typedArrayObtainStyledAttributes, j.T0);
        this.f8477h0 = colorStateListA;
        LayoutInflater.from(context).inflate(p7.g.f16261e, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(p7.e.f16239j);
        this.Q = clockHandView;
        this.f8471b0 = resources.getDimensionPixelSize(p7.c.f16205l);
        int colorForState = colorStateListA.getColorForState(new int[]{android.R.attr.state_selected}, colorStateListA.getDefaultColor());
        this.W = new int[]{colorForState, colorForState, colorStateListA.getDefaultColor()};
        clockHandView.b(this);
        int defaultColor = migration.probe.alias.__NativeAliasRootI.a(context, p7.b.f16189b).getDefaultColor();
        ColorStateList colorStateListA2 = c8.c.a(context, typedArrayObtainStyledAttributes, j.S0);
        setBackgroundColor(colorStateListA2 != null ? colorStateListA2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new a());
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.V = new b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        R(strArr, 0);
        this.f8472c0 = resources.getDimensionPixelSize(p7.c.f16218y);
        this.f8473d0 = resources.getDimensionPixelSize(p7.c.f16219z);
        this.f8474e0 = resources.getDimensionPixelSize(p7.c.f16207n);
    }
}
