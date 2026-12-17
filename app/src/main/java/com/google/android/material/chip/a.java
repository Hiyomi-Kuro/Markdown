package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import c8.d;
import com.google.android.material.internal.k;
import com.google.android.material.internal.m;
import f8.g;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlin.KotlinVersion;
import kotlin.jvm.internal.IntCompanionObject;
import p7.j;
import v3.b;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class a extends g implements b, Drawable.Callback, com.google.android.material.internal.i.b {
    private static final int[] Y0 = {android.R.attr.state_enabled};
    private static final ShapeDrawable Z0 = new ShapeDrawable(new OvalShape());
    private final PointF A0;
    private final Path B0;
    private final com.google.android.material.internal.i C0;
    private int D0;
    private int E0;
    private int F0;
    private int G0;
    private int H0;
    private int I0;
    private boolean J0;
    private int K0;
    private int L0;
    private ColorFilter M0;
    private PorterDuffColorFilter N0;
    private ColorStateList O;
    private ColorStateList O0;
    private ColorStateList P;
    private PorterDuff.Mode P0;
    private float Q;
    private int[] Q0;
    private float R;
    private boolean R0;
    private ColorStateList S;
    private ColorStateList S0;
    private float T;
    private WeakReference T0;
    private ColorStateList U;
    private TextUtils.TruncateAt U0;
    private CharSequence V;
    private boolean V0;
    private boolean W;
    private int W0;
    private Drawable X;
    private boolean X0;
    private ColorStateList Y;
    private float Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f8006a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private boolean f8007b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private Drawable f8008c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private Drawable f8009d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private ColorStateList f8010e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private float f8011f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private CharSequence f8012g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private boolean f8013h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private boolean f8014i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private Drawable f8015j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private ColorStateList f8016k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private q7.c f8017l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private q7.c f8018m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private float f8019n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private float f8020o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private float f8021p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private float f8022q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private float f8023r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private float f8024s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private float f8025t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private float f8026u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private final Context f8027v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private final Paint f8028w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private final Paint f8029x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private final Paint.FontMetrics f8030y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private final RectF f8031z0;

    /* JADX INFO: renamed from: com.google.android.material.chip.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface InterfaceC0130a {
        void a();
    }

    private a(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.R = -1.0f;
        this.f8028w0 = new Paint(1);
        this.f8030y0 = new Paint.FontMetrics();
        this.f8031z0 = new RectF();
        this.A0 = new PointF();
        this.B0 = new Path();
        this.L0 = KotlinVersion.MAX_COMPONENT_VALUE;
        this.P0 = PorterDuff.Mode.SRC_IN;
        this.T0 = new WeakReference(null);
        H(context);
        this.f8027v0 = context;
        com.google.android.material.internal.i iVar = new com.google.android.material.internal.i(this);
        this.C0 = iVar;
        this.V = "";
        iVar.e().density = context.getResources().getDisplayMetrics().density;
        this.f8029x0 = null;
        int[] iArr = Y0;
        setState(iArr);
        d2(iArr);
        this.V0 = true;
        if (d8.b.f9304a) {
            Z0.setTint(-1);
        }
    }

    private boolean F2() {
        return this.f8014i0 && this.f8015j0 != null && this.J0;
    }

    private boolean G2() {
        return this.W && this.X != null;
    }

    private boolean H2() {
        return this.f8007b0 && this.f8008c0 != null;
    }

    private void I2(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    private void J2() {
        this.S0 = this.R0 ? d8.b.b(this.U) : null;
    }

    private void K2() {
        this.f8009d0 = new RippleDrawable(d8.b.b(X0()), this.f8008c0, Z0);
    }

    private float R0() {
        Drawable drawable = this.J0 ? this.f8015j0 : this.X;
        float fCeil = this.Z;
        if (fCeil <= 0.0f && drawable != null) {
            fCeil = (float) Math.ceil(m.b(this.f8027v0, 24));
            if (drawable.getIntrinsicHeight() <= fCeil) {
                return drawable.getIntrinsicHeight();
            }
        }
        return fCeil;
    }

    private float S0() {
        Drawable drawable = this.J0 ? this.f8015j0 : this.X;
        float f10 = this.Z;
        return (f10 > 0.0f || drawable == null) ? f10 : drawable.getIntrinsicWidth();
    }

    private void T1(ColorStateList colorStateList) {
        if (this.O != colorStateList) {
            this.O = colorStateList;
            onStateChange(getState());
        }
    }

    private void c0(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        v3.a.m(drawable, v3.a.f(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.f8008c0) {
            if (drawable.isStateful()) {
                drawable.setState(O0());
            }
            v3.a.o(drawable, this.f8010e0);
            return;
        }
        Drawable drawable2 = this.X;
        if (drawable == drawable2 && this.f8006a0) {
            v3.a.o(drawable2, this.Y);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    private void d0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (G2() || F2()) {
            float f10 = this.f8019n0 + this.f8020o0;
            float fS0 = S0();
            if (v3.a.f(this) == 0) {
                float f11 = rect.left + f10;
                rectF.left = f11;
                rectF.right = f11 + fS0;
            } else {
                float f12 = rect.right - f10;
                rectF.right = f12;
                rectF.left = f12 - fS0;
            }
            float fR0 = R0();
            float fExactCenterY = rect.exactCenterY() - (fR0 / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fR0;
        }
    }

    private ColorFilter d1() {
        ColorFilter colorFilter = this.M0;
        return colorFilter != null ? colorFilter : this.N0;
    }

    private void f0(Rect rect, RectF rectF) {
        rectF.set(rect);
        if (H2()) {
            float f10 = this.f8026u0 + this.f8025t0 + this.f8011f0 + this.f8024s0 + this.f8023r0;
            if (v3.a.f(this) == 0) {
                rectF.right = rect.right - f10;
            } else {
                rectF.left = rect.left + f10;
            }
        }
    }

    private static boolean f1(int[] iArr, int i10) {
        if (iArr == null) {
            return false;
        }
        for (int i11 : iArr) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    private void g0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (H2()) {
            float f10 = this.f8026u0 + this.f8025t0;
            if (v3.a.f(this) == 0) {
                float f11 = rect.right - f10;
                rectF.right = f11;
                rectF.left = f11 - this.f8011f0;
            } else {
                float f12 = rect.left + f10;
                rectF.left = f12;
                rectF.right = f12 + this.f8011f0;
            }
            float fExactCenterY = rect.exactCenterY();
            float f13 = this.f8011f0;
            float f14 = fExactCenterY - (f13 / 2.0f);
            rectF.top = f14;
            rectF.bottom = f14 + f13;
        }
    }

    private void h0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (H2()) {
            float f10 = this.f8026u0 + this.f8025t0 + this.f8011f0 + this.f8024s0 + this.f8023r0;
            if (v3.a.f(this) == 0) {
                float f11 = rect.right;
                rectF.right = f11;
                rectF.left = f11 - f10;
            } else {
                int i10 = rect.left;
                rectF.left = i10;
                rectF.right = i10 + f10;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private void j0(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (this.V != null) {
            float fE0 = this.f8019n0 + e0() + this.f8022q0;
            float fI0 = this.f8026u0 + i0() + this.f8023r0;
            if (v3.a.f(this) == 0) {
                rectF.left = rect.left + fE0;
                rectF.right = rect.right - fI0;
            } else {
                rectF.left = rect.left + fI0;
                rectF.right = rect.right - fE0;
            }
            rectF.top = rect.top;
            rectF.bottom = rect.bottom;
        }
    }

    private static boolean j1(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    private float k0() {
        this.C0.e().getFontMetrics(this.f8030y0);
        Paint.FontMetrics fontMetrics = this.f8030y0;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private static boolean k1(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    private static boolean l1(d dVar) {
        return (dVar == null || dVar.i() == null || !dVar.i().isStateful()) ? false : true;
    }

    private boolean m0() {
        return this.f8014i0 && this.f8015j0 != null && this.f8013h0;
    }

    private void m1(AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayI = k.i(this.f8027v0, attributeSet, j.Z, i10, i11, new int[0]);
        this.X0 = typedArrayI.hasValue(j.L0);
        T1(c8.c.a(this.f8027v0, typedArrayI, j.f16506y0));
        x1(c8.c.a(this.f8027v0, typedArrayI, j.f16402l0));
        L1(typedArrayI.getDimension(j.f16466t0, 0.0f));
        if (typedArrayI.hasValue(j.f16410m0)) {
            z1(typedArrayI.getDimension(j.f16410m0, 0.0f));
        }
        P1(c8.c.a(this.f8027v0, typedArrayI, j.f16490w0));
        R1(typedArrayI.getDimension(j.f16498x0, 0.0f));
        q2(c8.c.a(this.f8027v0, typedArrayI, j.K0));
        v2(typedArrayI.getText(j.f16354f0));
        d dVarF = c8.c.f(this.f8027v0, typedArrayI, j.f16314a0);
        dVarF.l(typedArrayI.getDimension(j.f16322b0, dVarF.j()));
        if (Build.VERSION.SDK_INT < 23) {
            dVarF.k(c8.c.a(this.f8027v0, typedArrayI, j.f16330c0));
        }
        w2(dVarF);
        int i12 = typedArrayI.getInt(j.f16338d0, 0);
        if (i12 == 1) {
            i2(TextUtils.TruncateAt.START);
        } else if (i12 == 2) {
            i2(TextUtils.TruncateAt.MIDDLE);
        } else if (i12 == 3) {
            i2(TextUtils.TruncateAt.END);
        }
        K1(typedArrayI.getBoolean(j.f16458s0, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            K1(typedArrayI.getBoolean(j.f16434p0, false));
        }
        D1(c8.c.d(this.f8027v0, typedArrayI, j.f16426o0));
        if (typedArrayI.hasValue(j.f16450r0)) {
            H1(c8.c.a(this.f8027v0, typedArrayI, j.f16450r0));
        }
        F1(typedArrayI.getDimension(j.f16442q0, -1.0f));
        g2(typedArrayI.getBoolean(j.F0, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            g2(typedArrayI.getBoolean(j.A0, false));
        }
        U1(c8.c.d(this.f8027v0, typedArrayI, j.f16514z0));
        e2(c8.c.a(this.f8027v0, typedArrayI, j.E0));
        Z1(typedArrayI.getDimension(j.C0, 0.0f));
        p1(typedArrayI.getBoolean(j.f16362g0, false));
        w1(typedArrayI.getBoolean(j.f16394k0, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            w1(typedArrayI.getBoolean(j.f16378i0, false));
        }
        r1(c8.c.d(this.f8027v0, typedArrayI, j.f16370h0));
        if (typedArrayI.hasValue(j.f16386j0)) {
            t1(c8.c.a(this.f8027v0, typedArrayI, j.f16386j0));
        }
        t2(q7.c.b(this.f8027v0, typedArrayI, j.M0));
        j2(q7.c.b(this.f8027v0, typedArrayI, j.H0));
        N1(typedArrayI.getDimension(j.f16482v0, 0.0f));
        n2(typedArrayI.getDimension(j.J0, 0.0f));
        l2(typedArrayI.getDimension(j.I0, 0.0f));
        B2(typedArrayI.getDimension(j.O0, 0.0f));
        y2(typedArrayI.getDimension(j.N0, 0.0f));
        b2(typedArrayI.getDimension(j.D0, 0.0f));
        W1(typedArrayI.getDimension(j.B0, 0.0f));
        B1(typedArrayI.getDimension(j.f16418n0, 0.0f));
        p2(typedArrayI.getDimensionPixelSize(j.f16346e0, IntCompanionObject.MAX_VALUE));
        typedArrayI.recycle();
    }

    public static a n0(Context context, AttributeSet attributeSet, int i10, int i11) {
        a aVar = new a(context, attributeSet, i10, i11);
        aVar.m1(attributeSet, i10, i11);
        return aVar;
    }

    private void o0(Canvas canvas, Rect rect) {
        if (F2()) {
            d0(rect, this.f8031z0);
            RectF rectF = this.f8031z0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.f8015j0.setBounds(0, 0, (int) this.f8031z0.width(), (int) this.f8031z0.height());
            this.f8015j0.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    private boolean o1(int[] iArr, int[] iArr2) {
        boolean z10;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.O;
        int iL = l(colorStateList != null ? colorStateList.getColorForState(iArr, this.D0) : 0);
        boolean state = true;
        if (this.D0 != iL) {
            this.D0 = iL;
            zOnStateChange = true;
        }
        ColorStateList colorStateList2 = this.P;
        int iL2 = l(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.E0) : 0);
        if (this.E0 != iL2) {
            this.E0 = iL2;
            zOnStateChange = true;
        }
        int i10 = u7.a.i(iL, iL2);
        if ((this.F0 != i10) | (v() == null)) {
            this.F0 = i10;
            R(ColorStateList.valueOf(i10));
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.S;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.G0) : 0;
        if (this.G0 != colorForState) {
            this.G0 = colorForState;
            zOnStateChange = true;
        }
        int colorForState2 = (this.S0 == null || !d8.b.c(iArr)) ? 0 : this.S0.getColorForState(iArr, this.H0);
        if (this.H0 != colorForState2) {
            this.H0 = colorForState2;
            if (this.R0) {
                zOnStateChange = true;
            }
        }
        int colorForState3 = (this.C0.d() == null || this.C0.d().i() == null) ? 0 : this.C0.d().i().getColorForState(iArr, this.I0);
        if (this.I0 != colorForState3) {
            this.I0 = colorForState3;
            zOnStateChange = true;
        }
        boolean z11 = f1(getState(), android.R.attr.state_checked) && this.f8013h0;
        if (this.J0 == z11 || this.f8015j0 == null) {
            z10 = false;
        } else {
            float fE0 = e0();
            this.J0 = z11;
            if (fE0 != e0()) {
                zOnStateChange = true;
                z10 = true;
            } else {
                zOnStateChange = true;
                z10 = false;
            }
        }
        ColorStateList colorStateList4 = this.O0;
        int colorForState4 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.K0) : 0;
        if (this.K0 != colorForState4) {
            this.K0 = colorForState4;
            this.N0 = w7.c.f(this, this.O0, this.P0);
        } else {
            state = zOnStateChange;
        }
        if (k1(this.X)) {
            state |= this.X.setState(iArr);
        }
        if (k1(this.f8015j0)) {
            state |= this.f8015j0.setState(iArr);
        }
        if (k1(this.f8008c0)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.f8008c0.setState(iArr3);
        }
        if (d8.b.f9304a && k1(this.f8009d0)) {
            state |= this.f8009d0.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z10) {
            n1();
        }
        return state;
    }

    private void p0(Canvas canvas, Rect rect) {
        if (this.X0) {
            return;
        }
        this.f8028w0.setColor(this.E0);
        this.f8028w0.setStyle(Paint.Style.FILL);
        this.f8028w0.setColorFilter(d1());
        this.f8031z0.set(rect);
        canvas.drawRoundRect(this.f8031z0, A0(), A0(), this.f8028w0);
    }

    private void q0(Canvas canvas, Rect rect) {
        if (G2()) {
            d0(rect, this.f8031z0);
            RectF rectF = this.f8031z0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.X.setBounds(0, 0, (int) this.f8031z0.width(), (int) this.f8031z0.height());
            this.X.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    private void r0(Canvas canvas, Rect rect) {
        if (this.T <= 0.0f || this.X0) {
            return;
        }
        this.f8028w0.setColor(this.G0);
        this.f8028w0.setStyle(Paint.Style.STROKE);
        if (!this.X0) {
            this.f8028w0.setColorFilter(d1());
        }
        RectF rectF = this.f8031z0;
        float f10 = rect.left;
        float f11 = this.T;
        rectF.set(f10 + (f11 / 2.0f), rect.top + (f11 / 2.0f), rect.right - (f11 / 2.0f), rect.bottom - (f11 / 2.0f));
        float f12 = this.R - (this.T / 2.0f);
        canvas.drawRoundRect(this.f8031z0, f12, f12, this.f8028w0);
    }

    private void s0(Canvas canvas, Rect rect) {
        if (this.X0) {
            return;
        }
        this.f8028w0.setColor(this.D0);
        this.f8028w0.setStyle(Paint.Style.FILL);
        this.f8031z0.set(rect);
        canvas.drawRoundRect(this.f8031z0, A0(), A0(), this.f8028w0);
    }

    private void t0(Canvas canvas, Rect rect) {
        if (H2()) {
            g0(rect, this.f8031z0);
            RectF rectF = this.f8031z0;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.f8008c0.setBounds(0, 0, (int) this.f8031z0.width(), (int) this.f8031z0.height());
            if (d8.b.f9304a) {
                this.f8009d0.setBounds(this.f8008c0.getBounds());
                this.f8009d0.jumpToCurrentState();
                this.f8009d0.draw(canvas);
            } else {
                this.f8008c0.draw(canvas);
            }
            canvas.translate(-f10, -f11);
        }
    }

    private void u0(Canvas canvas, Rect rect) {
        this.f8028w0.setColor(this.H0);
        this.f8028w0.setStyle(Paint.Style.FILL);
        this.f8031z0.set(rect);
        if (!this.X0) {
            canvas.drawRoundRect(this.f8031z0, A0(), A0(), this.f8028w0);
        } else {
            h(new RectF(rect), this.B0);
            super.p(canvas, this.f8028w0, this.B0, s());
        }
    }

    private void v0(Canvas canvas, Rect rect) {
        Canvas canvas2;
        Paint paint = this.f8029x0;
        if (paint != null) {
            paint.setColor(u3.a.k(-16777216, 127));
            canvas.drawRect(rect, this.f8029x0);
            if (G2() || F2()) {
                d0(rect, this.f8031z0);
                canvas.drawRect(this.f8031z0, this.f8029x0);
            }
            if (this.V != null) {
                canvas2 = canvas;
                canvas2.drawLine(rect.left, rect.exactCenterY(), rect.right, rect.exactCenterY(), this.f8029x0);
            } else {
                canvas2 = canvas;
            }
            if (H2()) {
                g0(rect, this.f8031z0);
                canvas2.drawRect(this.f8031z0, this.f8029x0);
            }
            this.f8029x0.setColor(u3.a.k(-65536, 127));
            f0(rect, this.f8031z0);
            canvas2.drawRect(this.f8031z0, this.f8029x0);
            this.f8029x0.setColor(u3.a.k(-16711936, 127));
            h0(rect, this.f8031z0);
            canvas2.drawRect(this.f8031z0, this.f8029x0);
        }
    }

    private void w0(Canvas canvas, Rect rect) {
        if (this.V != null) {
            Paint.Align alignL0 = l0(rect, this.A0);
            j0(rect, this.f8031z0);
            if (this.C0.d() != null) {
                this.C0.e().drawableState = getState();
                this.C0.j(this.f8027v0);
            }
            this.C0.e().setTextAlign(alignL0);
            int iSave = 0;
            boolean z10 = Math.round(this.C0.f(Z0().toString())) > Math.round(this.f8031z0.width());
            if (z10) {
                iSave = canvas.save();
                canvas.clipRect(this.f8031z0);
            }
            CharSequence charSequenceEllipsize = this.V;
            if (z10 && this.U0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.C0.e(), this.f8031z0.width(), this.U0);
            }
            CharSequence charSequence = charSequenceEllipsize;
            int length = charSequence.length();
            PointF pointF = this.A0;
            canvas.drawText(charSequence, 0, length, pointF.x, pointF.y, this.C0.e());
            if (z10) {
                canvas.restoreToCount(iSave);
            }
        }
    }

    public float A0() {
        return this.X0 ? B() : this.R;
    }

    public void A1(int i10) {
        z1(this.f8027v0.getResources().getDimension(i10));
    }

    public void A2(float f10) {
        d dVarA1 = a1();
        if (dVarA1 != null) {
            dVarA1.l(f10);
            this.C0.e().setTextSize(f10);
            a();
        }
    }

    public float B0() {
        return this.f8026u0;
    }

    public void B1(float f10) {
        if (this.f8026u0 != f10) {
            this.f8026u0 = f10;
            invalidateSelf();
            n1();
        }
    }

    public void B2(float f10) {
        if (this.f8022q0 != f10) {
            this.f8022q0 = f10;
            invalidateSelf();
            n1();
        }
    }

    public Drawable C0() {
        Drawable drawable = this.X;
        if (drawable != null) {
            return v3.a.q(drawable);
        }
        return null;
    }

    public void C1(int i10) {
        B1(this.f8027v0.getResources().getDimension(i10));
    }

    public void C2(int i10) {
        B2(this.f8027v0.getResources().getDimension(i10));
    }

    public float D0() {
        return this.Z;
    }

    public void D1(Drawable drawable) {
        Drawable drawableC0 = C0();
        if (drawableC0 != drawable) {
            float fE0 = e0();
            this.X = drawable != null ? v3.a.r(drawable).mutate() : null;
            float fE1 = e0();
            I2(drawableC0);
            if (G2()) {
                c0(this.X);
            }
            invalidateSelf();
            if (fE0 != fE1) {
                n1();
            }
        }
    }

    public void D2(boolean z10) {
        if (this.R0 != z10) {
            this.R0 = z10;
            J2();
            onStateChange(getState());
        }
    }

    public ColorStateList E0() {
        return this.Y;
    }

    public void E1(int i10) {
        D1(i.a.b(this.f8027v0, i10));
    }

    boolean E2() {
        return this.V0;
    }

    public float F0() {
        return this.Q;
    }

    public void F1(float f10) {
        if (this.Z != f10) {
            float fE0 = e0();
            this.Z = f10;
            float fE1 = e0();
            invalidateSelf();
            if (fE0 != fE1) {
                n1();
            }
        }
    }

    public float G0() {
        return this.f8019n0;
    }

    public void G1(int i10) {
        F1(this.f8027v0.getResources().getDimension(i10));
    }

    public ColorStateList H0() {
        return this.S;
    }

    public void H1(ColorStateList colorStateList) {
        this.f8006a0 = true;
        if (this.Y != colorStateList) {
            this.Y = colorStateList;
            if (G2()) {
                v3.a.o(this.X, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public float I0() {
        return this.T;
    }

    public void I1(int i10) {
        H1(i.a.a(this.f8027v0, i10));
    }

    public Drawable J0() {
        Drawable drawable = this.f8008c0;
        if (drawable != null) {
            return v3.a.q(drawable);
        }
        return null;
    }

    public void J1(int i10) {
        K1(this.f8027v0.getResources().getBoolean(i10));
    }

    public CharSequence K0() {
        return this.f8012g0;
    }

    public void K1(boolean z10) {
        if (this.W != z10) {
            boolean zG2 = G2();
            this.W = z10;
            boolean zG3 = G2();
            if (zG2 != zG3) {
                if (zG3) {
                    c0(this.X);
                } else {
                    I2(this.X);
                }
                invalidateSelf();
                n1();
            }
        }
    }

    public float L0() {
        return this.f8025t0;
    }

    public void L1(float f10) {
        if (this.Q != f10) {
            this.Q = f10;
            invalidateSelf();
            n1();
        }
    }

    public float M0() {
        return this.f8011f0;
    }

    public void M1(int i10) {
        L1(this.f8027v0.getResources().getDimension(i10));
    }

    public float N0() {
        return this.f8024s0;
    }

    public void N1(float f10) {
        if (this.f8019n0 != f10) {
            this.f8019n0 = f10;
            invalidateSelf();
            n1();
        }
    }

    public int[] O0() {
        return this.Q0;
    }

    public void O1(int i10) {
        N1(this.f8027v0.getResources().getDimension(i10));
    }

    public ColorStateList P0() {
        return this.f8010e0;
    }

    public void P1(ColorStateList colorStateList) {
        if (this.S != colorStateList) {
            this.S = colorStateList;
            if (this.X0) {
                X(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void Q0(RectF rectF) {
        h0(getBounds(), rectF);
    }

    public void Q1(int i10) {
        P1(i.a.a(this.f8027v0, i10));
    }

    public void R1(float f10) {
        if (this.T != f10) {
            this.T = f10;
            this.f8028w0.setStrokeWidth(f10);
            if (this.X0) {
                super.Y(f10);
            }
            invalidateSelf();
        }
    }

    public void S1(int i10) {
        R1(this.f8027v0.getResources().getDimension(i10));
    }

    public TextUtils.TruncateAt T0() {
        return this.U0;
    }

    public q7.c U0() {
        return this.f8018m0;
    }

    public void U1(Drawable drawable) {
        Drawable drawableJ0 = J0();
        if (drawableJ0 != drawable) {
            float fI0 = i0();
            this.f8008c0 = drawable != null ? v3.a.r(drawable).mutate() : null;
            if (d8.b.f9304a) {
                K2();
            }
            float fI1 = i0();
            I2(drawableJ0);
            if (H2()) {
                c0(this.f8008c0);
            }
            invalidateSelf();
            if (fI0 != fI1) {
                n1();
            }
        }
    }

    public float V0() {
        return this.f8021p0;
    }

    public void V1(CharSequence charSequence) {
        if (this.f8012g0 != charSequence) {
            this.f8012g0 = d4.a.c().h(charSequence);
            invalidateSelf();
        }
    }

    public float W0() {
        return this.f8020o0;
    }

    public void W1(float f10) {
        if (this.f8025t0 != f10) {
            this.f8025t0 = f10;
            invalidateSelf();
            if (H2()) {
                n1();
            }
        }
    }

    public ColorStateList X0() {
        return this.U;
    }

    public void X1(int i10) {
        W1(this.f8027v0.getResources().getDimension(i10));
    }

    public q7.c Y0() {
        return this.f8017l0;
    }

    public void Y1(int i10) {
        U1(i.a.b(this.f8027v0, i10));
    }

    public CharSequence Z0() {
        return this.V;
    }

    public void Z1(float f10) {
        if (this.f8011f0 != f10) {
            this.f8011f0 = f10;
            invalidateSelf();
            if (H2()) {
                n1();
            }
        }
    }

    @Override // com.google.android.material.internal.i.b
    public void a() {
        n1();
        invalidateSelf();
    }

    public d a1() {
        return this.C0.d();
    }

    public void a2(int i10) {
        Z1(this.f8027v0.getResources().getDimension(i10));
    }

    public float b1() {
        return this.f8023r0;
    }

    public void b2(float f10) {
        if (this.f8024s0 != f10) {
            this.f8024s0 = f10;
            invalidateSelf();
            if (H2()) {
                n1();
            }
        }
    }

    public float c1() {
        return this.f8022q0;
    }

    public void c2(int i10) {
        b2(this.f8027v0.getResources().getDimension(i10));
    }

    public boolean d2(int[] iArr) {
        if (Arrays.equals(this.Q0, iArr)) {
            return false;
        }
        this.Q0 = iArr;
        if (H2()) {
            return o1(getState(), iArr);
        }
        return false;
    }

    @Override // f8.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Canvas canvas2;
        int iA;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || getAlpha() == 0) {
            return;
        }
        int i10 = this.L0;
        if (i10 < 255) {
            canvas2 = canvas;
            iA = r7.a.a(canvas2, bounds.left, bounds.top, bounds.right, bounds.bottom, i10);
        } else {
            canvas2 = canvas;
            iA = 0;
        }
        s0(canvas2, bounds);
        p0(canvas2, bounds);
        if (this.X0) {
            super.draw(canvas2);
        }
        r0(canvas2, bounds);
        u0(canvas2, bounds);
        q0(canvas2, bounds);
        o0(canvas2, bounds);
        if (this.V0) {
            w0(canvas2, bounds);
        }
        t0(canvas2, bounds);
        v0(canvas2, bounds);
        if (this.L0 < 255) {
            canvas2.restoreToCount(iA);
        }
    }

    float e0() {
        if (G2() || F2()) {
            return this.f8020o0 + S0() + this.f8021p0;
        }
        return 0.0f;
    }

    public boolean e1() {
        return this.R0;
    }

    public void e2(ColorStateList colorStateList) {
        if (this.f8010e0 != colorStateList) {
            this.f8010e0 = colorStateList;
            if (H2()) {
                v3.a.o(this.f8008c0, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void f2(int i10) {
        e2(i.a.a(this.f8027v0, i10));
    }

    public boolean g1() {
        return this.f8013h0;
    }

    public void g2(boolean z10) {
        if (this.f8007b0 != z10) {
            boolean zH2 = H2();
            this.f8007b0 = z10;
            boolean zH3 = H2();
            if (zH2 != zH3) {
                if (zH3) {
                    c0(this.f8008c0);
                } else {
                    I2(this.f8008c0);
                }
                invalidateSelf();
                n1();
            }
        }
    }

    @Override // f8.g, android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.L0;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.M0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) this.Q;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.f8019n0 + e0() + this.f8022q0 + this.C0.f(Z0().toString()) + this.f8023r0 + i0() + this.f8026u0), this.W0);
    }

    @Override // f8.g, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // f8.g, android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Outline outline2;
        if (this.X0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.R);
        } else {
            outline.setRoundRect(bounds, this.R);
            outline2 = outline;
        }
        outline2.setAlpha(getAlpha() / 255.0f);
    }

    public boolean h1() {
        return k1(this.f8008c0);
    }

    public void h2(InterfaceC0130a interfaceC0130a) {
        this.T0 = new WeakReference(interfaceC0130a);
    }

    float i0() {
        if (H2()) {
            return this.f8024s0 + this.f8011f0 + this.f8025t0;
        }
        return 0.0f;
    }

    public boolean i1() {
        return this.f8007b0;
    }

    public void i2(TextUtils.TruncateAt truncateAt) {
        this.U0 = truncateAt;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // f8.g, android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (j1(this.O) || j1(this.P) || j1(this.S)) {
            return true;
        }
        return (this.R0 && j1(this.S0)) || l1(this.C0.d()) || m0() || k1(this.X) || k1(this.f8015j0) || j1(this.O0);
    }

    public void j2(q7.c cVar) {
        this.f8018m0 = cVar;
    }

    public void k2(int i10) {
        j2(q7.c.c(this.f8027v0, i10));
    }

    Paint.Align l0(Rect rect, PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.V != null) {
            float fE0 = this.f8019n0 + e0() + this.f8022q0;
            if (v3.a.f(this) == 0) {
                pointF.x = rect.left + fE0;
            } else {
                pointF.x = rect.right - fE0;
                align = Paint.Align.RIGHT;
            }
            pointF.y = rect.centerY() - k0();
        }
        return align;
    }

    public void l2(float f10) {
        if (this.f8021p0 != f10) {
            float fE0 = e0();
            this.f8021p0 = f10;
            float fE1 = e0();
            invalidateSelf();
            if (fE0 != fE1) {
                n1();
            }
        }
    }

    public void m2(int i10) {
        l2(this.f8027v0.getResources().getDimension(i10));
    }

    protected void n1() {
        InterfaceC0130a interfaceC0130a = (InterfaceC0130a) this.T0.get();
        if (interfaceC0130a != null) {
            interfaceC0130a.a();
        }
    }

    public void n2(float f10) {
        if (this.f8020o0 != f10) {
            float fE0 = e0();
            this.f8020o0 = f10;
            float fE1 = e0();
            invalidateSelf();
            if (fE0 != fE1) {
                n1();
            }
        }
    }

    public void o2(int i10) {
        n2(this.f8027v0.getResources().getDimension(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i10) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i10);
        if (G2()) {
            zOnLayoutDirectionChanged |= v3.a.m(this.X, i10);
        }
        if (F2()) {
            zOnLayoutDirectionChanged |= v3.a.m(this.f8015j0, i10);
        }
        if (H2()) {
            zOnLayoutDirectionChanged |= v3.a.m(this.f8008c0, i10);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        boolean zOnLevelChange = super.onLevelChange(i10);
        if (G2()) {
            zOnLevelChange |= this.X.setLevel(i10);
        }
        if (F2()) {
            zOnLevelChange |= this.f8015j0.setLevel(i10);
        }
        if (H2()) {
            zOnLevelChange |= this.f8008c0.setLevel(i10);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // f8.g, android.graphics.drawable.Drawable, com.google.android.material.internal.i.b
    public boolean onStateChange(int[] iArr) {
        if (this.X0) {
            super.onStateChange(iArr);
        }
        return o1(iArr, O0());
    }

    public void p1(boolean z10) {
        if (this.f8013h0 != z10) {
            this.f8013h0 = z10;
            float fE0 = e0();
            if (!z10 && this.J0) {
                this.J0 = false;
            }
            float fE1 = e0();
            invalidateSelf();
            if (fE0 != fE1) {
                n1();
            }
        }
    }

    public void p2(int i10) {
        this.W0 = i10;
    }

    public void q1(int i10) {
        p1(this.f8027v0.getResources().getBoolean(i10));
    }

    public void q2(ColorStateList colorStateList) {
        if (this.U != colorStateList) {
            this.U = colorStateList;
            J2();
            onStateChange(getState());
        }
    }

    public void r1(Drawable drawable) {
        if (this.f8015j0 != drawable) {
            float fE0 = e0();
            this.f8015j0 = drawable;
            float fE1 = e0();
            I2(this.f8015j0);
            c0(this.f8015j0);
            invalidateSelf();
            if (fE0 != fE1) {
                n1();
            }
        }
    }

    public void r2(int i10) {
        q2(i.a.a(this.f8027v0, i10));
    }

    public void s1(int i10) {
        r1(i.a.b(this.f8027v0, i10));
    }

    void s2(boolean z10) {
        this.V0 = z10;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j10);
        }
    }

    @Override // f8.g, android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.L0 != i10) {
            this.L0 = i10;
            invalidateSelf();
        }
    }

    @Override // f8.g, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.M0 != colorFilter) {
            this.M0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // f8.g, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (this.O0 != colorStateList) {
            this.O0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // f8.g, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (this.P0 != mode) {
            this.P0 = mode;
            this.N0 = w7.c.f(this, this.O0, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        if (G2()) {
            visible |= this.X.setVisible(z10, z11);
        }
        if (F2()) {
            visible |= this.f8015j0.setVisible(z10, z11);
        }
        if (H2()) {
            visible |= this.f8008c0.setVisible(z10, z11);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public void t1(ColorStateList colorStateList) {
        if (this.f8016k0 != colorStateList) {
            this.f8016k0 = colorStateList;
            if (m0()) {
                v3.a.o(this.f8015j0, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void t2(q7.c cVar) {
        this.f8017l0 = cVar;
    }

    public void u1(int i10) {
        t1(i.a.a(this.f8027v0, i10));
    }

    public void u2(int i10) {
        t2(q7.c.c(this.f8027v0, i10));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public void v1(int i10) {
        w1(this.f8027v0.getResources().getBoolean(i10));
    }

    public void v2(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.V, charSequence)) {
            return;
        }
        this.V = charSequence;
        this.C0.i(true);
        invalidateSelf();
        n1();
    }

    public void w1(boolean z10) {
        if (this.f8014i0 != z10) {
            boolean zF2 = F2();
            this.f8014i0 = z10;
            boolean zF3 = F2();
            if (zF2 != zF3) {
                if (zF3) {
                    c0(this.f8015j0);
                } else {
                    I2(this.f8015j0);
                }
                invalidateSelf();
                n1();
            }
        }
    }

    public void w2(d dVar) {
        this.C0.h(dVar, this.f8027v0);
    }

    public Drawable x0() {
        return this.f8015j0;
    }

    public void x1(ColorStateList colorStateList) {
        if (this.P != colorStateList) {
            this.P = colorStateList;
            onStateChange(getState());
        }
    }

    public void x2(int i10) {
        w2(new d(this.f8027v0, i10));
    }

    public ColorStateList y0() {
        return this.f8016k0;
    }

    public void y1(int i10) {
        x1(i.a.a(this.f8027v0, i10));
    }

    public void y2(float f10) {
        if (this.f8023r0 != f10) {
            this.f8023r0 = f10;
            invalidateSelf();
            n1();
        }
    }

    public ColorStateList z0() {
        return this.P;
    }

    public void z1(float f10) {
        if (this.R != f10) {
            this.R = f10;
            setShapeAppearanceModel(z().w(f10));
        }
    }

    public void z2(int i10) {
        y2(this.f8027v0.getResources().getDimension(i10));
    }
}
