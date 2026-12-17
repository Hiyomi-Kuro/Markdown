package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.android.material.internal.m;
import f4.u0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p7.i;
import p7.j;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class ClockHandView extends View {
    private final float A;
    private final Paint B;
    private final RectF C;
    private final int D;
    private float E;
    private boolean F;
    private double G;
    private int H;
    private int I;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f8480p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final TimeInterpolator f8481q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ValueAnimator f8482r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f8483s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f8484t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f8485u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f8486v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f8487w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f8488x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final List f8489y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final int f8490z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface b {
        void a(float f10, boolean z10);
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, p7.a.f16182u);
    }

    public static /* synthetic */ void a(ClockHandView clockHandView, ValueAnimator valueAnimator) {
        clockHandView.getClass();
        clockHandView.o(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
    }

    private void c(float f10, float f11) {
        this.I = z7.a.a((float) (getWidth() / 2), (float) (getHeight() / 2), f10, f11) > ((float) h(2)) + m.b(getContext(), 12) ? 1 : 2;
    }

    private void d(Canvas canvas) {
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int iH = h(this.I);
        float f10 = width;
        float f11 = iH;
        float fCos = (((float) Math.cos(this.G)) * f11) + f10;
        float f12 = height;
        float fSin = (f11 * ((float) Math.sin(this.G))) + f12;
        this.B.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.f8490z, this.B);
        double dSin = Math.sin(this.G);
        double dCos = Math.cos(this.G);
        double d10 = iH - this.f8490z;
        this.B.setStrokeWidth(this.D);
        canvas.drawLine(f10, f12, width + ((int) (dCos * d10)), height + ((int) (d10 * dSin)), this.B);
        canvas.drawCircle(f10, f12, this.A, this.B);
    }

    private int f(float f10, float f11) {
        int degrees = (int) Math.toDegrees(Math.atan2(f11 - (getHeight() / 2), f10 - (getWidth() / 2)));
        int i10 = degrees + 90;
        return i10 < 0 ? degrees + 450 : i10;
    }

    private int h(int i10) {
        return i10 == 2 ? Math.round(this.H * 0.66f) : this.H;
    }

    private Pair j(float f10) {
        float fG = g();
        if (Math.abs(fG - f10) > 180.0f) {
            if (fG > 180.0f && f10 < 180.0f) {
                f10 += 360.0f;
            }
            if (fG < 180.0f && f10 > 180.0f) {
                fG += 360.0f;
            }
        }
        return new Pair(Float.valueOf(fG), Float.valueOf(f10));
    }

    private boolean k(float f10, float f11, boolean z10, boolean z11, boolean z12) {
        float f12 = f(f10, f11);
        boolean z13 = false;
        boolean z14 = g() != f12;
        if (z11 && z14) {
            return true;
        }
        if (!z14 && !z10) {
            return false;
        }
        if (z12 && this.f8483s) {
            z13 = true;
        }
        n(f12, z13);
        return true;
    }

    private void o(float f10, boolean z10) {
        float f11 = f10 % 360.0f;
        this.E = f11;
        this.G = Math.toRadians(f11 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float fH = h(this.I);
        float fCos = width + (((float) Math.cos(this.G)) * fH);
        float fSin = height + (fH * ((float) Math.sin(this.G)));
        RectF rectF = this.C;
        int i10 = this.f8490z;
        rectF.set(fCos - i10, fSin - i10, fCos + i10, fSin + i10);
        Iterator it = this.f8489y.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(f11, z10);
        }
        invalidate();
    }

    public void b(b bVar) {
        this.f8489y.add(bVar);
    }

    public RectF e() {
        return this.C;
    }

    public float g() {
        return this.E;
    }

    public int i() {
        return this.f8490z;
    }

    public void l(int i10) {
        this.H = i10;
        invalidate();
    }

    public void m(float f10) {
        n(f10, false);
    }

    public void n(float f10, boolean z10) {
        ValueAnimator valueAnimator = this.f8482r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z10) {
            o(f10, false);
            return;
        }
        Pair pairJ = j(f10);
        this.f8482r.setFloatValues(((Float) pairJ.first).floatValue(), ((Float) pairJ.second).floatValue());
        this.f8482r.setDuration(this.f8480p);
        this.f8482r.setInterpolator(this.f8481q);
        this.f8482r.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ClockHandView.a(ClockHandView.this, valueAnimator2);
            }
        });
        this.f8482r.addListener(new a());
        this.f8482r.start();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d(canvas);
    }

    @Override // android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.f8482r.isRunning()) {
            return;
        }
        m(g());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        boolean z12;
        int actionMasked = motionEvent.getActionMasked();
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 2) {
                int i10 = (int) (x10 - this.f8484t);
                int i11 = (int) (y10 - this.f8485u);
                this.f8486v = (i10 * i10) + (i11 * i11) > this.f8487w;
                z10 = this.F;
                boolean z13 = actionMasked == 1;
                if (this.f8488x) {
                    c(x10, y10);
                }
                z12 = z13;
                z11 = false;
            } else {
                z10 = false;
                z11 = false;
                z12 = false;
            }
            this.F |= k(x10, y10, z10, z11, z12);
            return true;
        }
        this.f8484t = x10;
        this.f8485u = y10;
        this.f8486v = true;
        this.F = false;
        z10 = false;
        z11 = true;
        z12 = false;
        this.F |= k(x10, y10, z10, z11, z12);
        return true;
    }

    void p(boolean z10) {
        if (this.f8488x && !z10) {
            this.I = 1;
        }
        this.f8488x = z10;
        invalidate();
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f8482r = new ValueAnimator();
        this.f8489y = new ArrayList();
        Paint paint = new Paint();
        this.B = paint;
        this.C = new RectF();
        this.I = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.U0, i10, i.f16311n);
        this.f8480p = a8.a.f(context, p7.a.f16184w, 200);
        this.f8481q = a8.a.g(context, p7.a.C, q7.a.f16849b);
        this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.W0, 0);
        this.f8490z = typedArrayObtainStyledAttributes.getDimensionPixelSize(j.X0, 0);
        Resources resources = getResources();
        this.D = resources.getDimensionPixelSize(p7.c.f16206m);
        this.A = resources.getDimensionPixelSize(p7.c.f16204k);
        int color = typedArrayObtainStyledAttributes.getColor(j.V0, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        m(0.0f);
        this.f8487w = ViewConfiguration.get(context).getScaledTouchSlop();
        u0.y0(this, 2);
        typedArrayObtainStyledAttributes.recycle();
    }
}
