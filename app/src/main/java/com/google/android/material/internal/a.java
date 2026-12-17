package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import d4.o;
import f4.s;
import f4.u0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private static final boolean f8154t0 = false;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private static final Paint f8155u0 = null;
    private Typeface A;
    private Typeface B;
    private Typeface C;
    private c8.a D;
    private c8.a E;
    private CharSequence G;
    private CharSequence H;
    private boolean I;
    private boolean K;
    private Bitmap L;
    private Paint M;
    private float N;
    private float O;
    private float P;
    private float Q;
    private float R;
    private int S;
    private int[] T;
    private boolean U;
    private final TextPaint V;
    private final TextPaint W;
    private TimeInterpolator X;
    private TimeInterpolator Y;
    private float Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f8156a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private float f8157a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f8158b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private float f8159b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f8160c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private ColorStateList f8161c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f8162d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private float f8163d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f8164e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private float f8165e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f8166f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private float f8167f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Rect f8168g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private ColorStateList f8169g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Rect f8170h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private float f8171h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final RectF f8172i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private float f8173i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private float f8175j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private StaticLayout f8177k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private float f8179l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private float f8181m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ColorStateList f8182n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private float f8183n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ColorStateList f8184o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private CharSequence f8185o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f8186p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f8188q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f8190r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f8192s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f8194t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f8195u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f8196v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Typeface f8197w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Typeface f8198x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Typeface f8199y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private Typeface f8200z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f8174j = 16;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f8176k = 16;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f8178l = 15.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f8180m = 15.0f;
    private TextUtils.TruncateAt F = TextUtils.TruncateAt.END;
    private boolean J = true;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f8187p0 = 1;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private float f8189q0 = 0.0f;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private float f8191r0 = 1.0f;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private int f8193s0 = g.f8204n;

    /* JADX INFO: renamed from: com.google.android.material.internal.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class C0133a implements c8.a.InterfaceC0119a {
        C0133a() {
        }

        @Override // c8.a.InterfaceC0119a
        public void a(Typeface typeface) {
            a.this.T(typeface);
        }
    }

    public a(View view) {
        this.f8156a = view;
        TextPaint textPaint = new TextPaint(129);
        this.V = textPaint;
        this.W = new TextPaint(textPaint);
        this.f8170h = new Rect();
        this.f8168g = new Rect();
        this.f8172i = new RectF();
        this.f8164e = e();
        H(view.getContext().getResources().getConfiguration());
    }

    private void A(TextPaint textPaint) {
        textPaint.setTextSize(this.f8178l);
        textPaint.setTypeface(this.f8200z);
        textPaint.setLetterSpacing(this.f8173i0);
    }

    private void B(float f10) {
        if (this.f8160c) {
            this.f8172i.set(f10 < this.f8164e ? this.f8168g : this.f8170h);
            return;
        }
        this.f8172i.left = G(this.f8168g.left, this.f8170h.left, f10, this.X);
        this.f8172i.top = G(this.f8188q, this.f8190r, f10, this.X);
        this.f8172i.right = G(this.f8168g.right, this.f8170h.right, f10, this.X);
        this.f8172i.bottom = G(this.f8168g.bottom, this.f8170h.bottom, f10, this.X);
    }

    private static boolean C(float f10, float f11) {
        return Math.abs(f10 - f11) < 1.0E-5f;
    }

    private boolean D() {
        return u0.D(this.f8156a) == 1;
    }

    private boolean F(CharSequence charSequence, boolean z10) {
        return (z10 ? o.f9218d : o.f9217c).isRtl(charSequence, 0, charSequence.length());
    }

    private static float G(float f10, float f11, float f12, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f12 = timeInterpolator.getInterpolation(f12);
        }
        return q7.a.a(f10, f11, f12);
    }

    private float I(TextPaint textPaint, CharSequence charSequence) {
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    private static boolean L(Rect rect, int i10, int i11, int i12, int i13) {
        return rect.left == i10 && rect.top == i11 && rect.right == i12 && rect.bottom == i13;
    }

    private void Q(float f10) {
        this.f8181m0 = f10;
        u0.f0(this.f8156a);
    }

    private boolean U(Typeface typeface) {
        c8.a aVar = this.E;
        if (aVar != null) {
            aVar.c();
        }
        if (this.f8199y == typeface) {
            return false;
        }
        this.f8199y = typeface;
        Typeface typefaceB = c8.h.b(this.f8156a.getContext().getResources().getConfiguration(), typeface);
        this.f8198x = typefaceB;
        if (typefaceB == null) {
            typefaceB = this.f8199y;
        }
        this.f8197w = typefaceB;
        return true;
    }

    private void Y(float f10) {
        this.f8183n0 = f10;
        u0.f0(this.f8156a);
    }

    private static int a(int i10, int i11, float f10) {
        float f11 = 1.0f - f10;
        return Color.argb(Math.round((Color.alpha(i10) * f11) + (Color.alpha(i11) * f10)), Math.round((Color.red(i10) * f11) + (Color.red(i11) * f10)), Math.round((Color.green(i10) * f11) + (Color.green(i11) * f10)), Math.round((Color.blue(i10) * f11) + (Color.blue(i11) * f10)));
    }

    private void b(boolean z10) {
        StaticLayout staticLayout;
        i(1.0f, z10);
        CharSequence charSequence = this.H;
        if (charSequence != null && (staticLayout = this.f8177k0) != null) {
            this.f8185o0 = TextUtils.ellipsize(charSequence, this.V, staticLayout.getWidth(), this.F);
        }
        CharSequence charSequence2 = this.f8185o0;
        float fI = 0.0f;
        if (charSequence2 != null) {
            this.f8179l0 = I(this.V, charSequence2);
        } else {
            this.f8179l0 = 0.0f;
        }
        int iB = s.b(this.f8176k, this.I ? 1 : 0);
        int i10 = iB & 112;
        if (i10 == 48) {
            this.f8190r = this.f8170h.top;
        } else if (i10 != 80) {
            this.f8190r = this.f8170h.centerY() - ((this.V.descent() - this.V.ascent()) / 2.0f);
        } else {
            this.f8190r = this.f8170h.bottom + this.V.ascent();
        }
        int i11 = iB & 8388615;
        if (i11 == 1) {
            this.f8194t = this.f8170h.centerX() - (this.f8179l0 / 2.0f);
        } else if (i11 != 5) {
            this.f8194t = this.f8170h.left;
        } else {
            this.f8194t = this.f8170h.right - this.f8179l0;
        }
        i(0.0f, z10);
        StaticLayout staticLayout2 = this.f8177k0;
        float height = staticLayout2 != null ? staticLayout2.getHeight() : 0.0f;
        StaticLayout staticLayout3 = this.f8177k0;
        if (staticLayout3 == null || this.f8187p0 <= 1) {
            CharSequence charSequence3 = this.H;
            if (charSequence3 != null) {
                fI = I(this.V, charSequence3);
            }
        } else {
            fI = staticLayout3.getWidth();
        }
        StaticLayout staticLayout4 = this.f8177k0;
        this.f8186p = staticLayout4 != null ? staticLayout4.getLineCount() : 0;
        int iB2 = s.b(this.f8174j, this.I ? 1 : 0);
        int i12 = iB2 & 112;
        if (i12 == 48) {
            this.f8188q = this.f8168g.top;
        } else if (i12 != 80) {
            this.f8188q = this.f8168g.centerY() - (height / 2.0f);
        } else {
            this.f8188q = (this.f8168g.bottom - height) + this.V.descent();
        }
        int i13 = iB2 & 8388615;
        if (i13 == 1) {
            this.f8192s = this.f8168g.centerX() - (fI / 2.0f);
        } else if (i13 != 5) {
            this.f8192s = this.f8168g.left;
        } else {
            this.f8192s = this.f8168g.right - fI;
        }
        j();
        d0(this.f8158b);
    }

    private boolean b0(Typeface typeface) {
        c8.a aVar = this.D;
        if (aVar != null) {
            aVar.c();
        }
        if (this.B == typeface) {
            return false;
        }
        this.B = typeface;
        Typeface typefaceB = c8.h.b(this.f8156a.getContext().getResources().getConfiguration(), typeface);
        this.A = typefaceB;
        if (typefaceB == null) {
            typefaceB = this.B;
        }
        this.f8200z = typefaceB;
        return true;
    }

    private void c() {
        g(this.f8158b);
    }

    private float d(float f10) {
        float f11 = this.f8164e;
        return f10 <= f11 ? q7.a.b(1.0f, 0.0f, this.f8162d, f11, f10) : q7.a.b(0.0f, 1.0f, f11, 1.0f, f10);
    }

    private void d0(float f10) {
        h(f10);
        boolean z10 = f8154t0 && this.N != 1.0f;
        this.K = z10;
        if (z10) {
            n();
        }
        u0.f0(this.f8156a);
    }

    private float e() {
        float f10 = this.f8162d;
        return f10 + ((1.0f - f10) * 0.5f);
    }

    private boolean f(CharSequence charSequence) {
        boolean zD = D();
        return this.J ? F(charSequence, zD) : zD;
    }

    private void g(float f10) {
        float f11;
        B(f10);
        if (!this.f8160c) {
            this.f8195u = G(this.f8192s, this.f8194t, f10, this.X);
            this.f8196v = G(this.f8188q, this.f8190r, f10, this.X);
            d0(f10);
            f11 = f10;
        } else if (f10 < this.f8164e) {
            this.f8195u = this.f8192s;
            this.f8196v = this.f8188q;
            d0(0.0f);
            f11 = 0.0f;
        } else {
            this.f8195u = this.f8194t;
            this.f8196v = this.f8190r - Math.max(0, this.f8166f);
            d0(1.0f);
            f11 = 1.0f;
        }
        TimeInterpolator timeInterpolator = q7.a.f16849b;
        Q(1.0f - G(0.0f, 1.0f, 1.0f - f10, timeInterpolator));
        Y(G(1.0f, 0.0f, f10, timeInterpolator));
        if (this.f8184o != this.f8182n) {
            this.V.setColor(a(v(), t(), f11));
        } else {
            this.V.setColor(t());
        }
        float f12 = this.f8171h0;
        float f13 = this.f8173i0;
        if (f12 != f13) {
            this.V.setLetterSpacing(G(f13, f12, f10, timeInterpolator));
        } else {
            this.V.setLetterSpacing(f12);
        }
        this.P = G(this.f8163d0, this.Z, f10, null);
        this.Q = G(this.f8165e0, this.f8157a0, f10, null);
        this.R = G(this.f8167f0, this.f8159b0, f10, null);
        int iA = a(u(this.f8169g0), u(this.f8161c0), f10);
        this.S = iA;
        this.V.setShadowLayer(this.P, this.Q, this.R, iA);
        if (this.f8160c) {
            this.V.setAlpha((int) (d(f10) * this.V.getAlpha()));
        }
        u0.f0(this.f8156a);
    }

    private void h(float f10) {
        i(f10, false);
    }

    private void i(float f10, boolean z10) {
        float f11;
        float f12;
        Typeface typeface;
        if (this.G == null) {
            return;
        }
        float fWidth = this.f8170h.width();
        float fWidth2 = this.f8168g.width();
        if (C(f10, 1.0f)) {
            f11 = this.f8180m;
            f12 = this.f8171h0;
            this.N = 1.0f;
            typeface = this.f8197w;
        } else {
            float f13 = this.f8178l;
            float f14 = this.f8173i0;
            Typeface typeface2 = this.f8200z;
            if (C(f10, 0.0f)) {
                this.N = 1.0f;
            } else {
                this.N = G(this.f8178l, this.f8180m, f10, this.Y) / this.f8178l;
            }
            float f15 = this.f8180m / this.f8178l;
            fWidth = (!z10 && fWidth2 * f15 > fWidth) ? Math.min(fWidth / f15, fWidth2) : fWidth2;
            f11 = f13;
            f12 = f14;
            typeface = typeface2;
        }
        boolean z11 = false;
        if (fWidth > 0.0f) {
            boolean z12 = this.O != f11;
            boolean z13 = this.f8175j0 != f12;
            boolean z14 = this.C != typeface;
            StaticLayout staticLayout = this.f8177k0;
            boolean z15 = z12 || z13 || (staticLayout != null && (fWidth > ((float) staticLayout.getWidth()) ? 1 : (fWidth == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z14 || this.U;
            this.O = f11;
            this.f8175j0 = f12;
            this.C = typeface;
            this.U = false;
            this.V.setLinearText(this.N != 1.0f);
            z11 = z15;
        }
        if (this.H == null || z11) {
            this.V.setTextSize(this.O);
            this.V.setTypeface(this.C);
            this.V.setLetterSpacing(this.f8175j0);
            this.I = f(this.G);
            StaticLayout staticLayoutK = k(j0() ? this.f8187p0 : 1, fWidth, this.I);
            this.f8177k0 = staticLayoutK;
            this.H = staticLayoutK.getText();
        }
    }

    private void j() {
        Bitmap bitmap = this.L;
        if (bitmap != null) {
            bitmap.recycle();
            this.L = null;
        }
    }

    private boolean j0() {
        if (this.f8187p0 > 1) {
            return (!this.I || this.f8160c) && !this.K;
        }
        return false;
    }

    private StaticLayout k(int i10, float f10, boolean z10) {
        StaticLayout staticLayoutA = null;
        try {
            staticLayoutA = g.c(this.G, this.V, (int) f10).e(this.F).h(z10).d(i10 == 1 ? Layout.Alignment.ALIGN_NORMAL : y()).g(false).j(i10).i(this.f8189q0, this.f8191r0).f(this.f8193s0).k(null).a();
        } catch (g.a e10) {
            Log.e("CollapsingTextHelper", e10.getCause().getMessage(), e10);
        }
        return (StaticLayout) e4.h.g(staticLayoutA);
    }

    private void m(Canvas canvas, float f10, float f11) {
        int alpha = this.V.getAlpha();
        canvas.translate(f10, f11);
        if (!this.f8160c) {
            this.V.setAlpha((int) (this.f8183n0 * alpha));
            if (Build.VERSION.SDK_INT >= 31) {
                TextPaint textPaint = this.V;
                textPaint.setShadowLayer(this.P, this.Q, this.R, u7.a.a(this.S, textPaint.getAlpha()));
            }
            this.f8177k0.draw(canvas);
        }
        if (!this.f8160c) {
            this.V.setAlpha((int) (this.f8181m0 * alpha));
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            TextPaint textPaint2 = this.V;
            textPaint2.setShadowLayer(this.P, this.Q, this.R, u7.a.a(this.S, textPaint2.getAlpha()));
        }
        int lineBaseline = this.f8177k0.getLineBaseline(0);
        CharSequence charSequence = this.f8185o0;
        float f12 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f12, this.V);
        if (i10 >= 31) {
            this.V.setShadowLayer(this.P, this.Q, this.R, this.S);
        }
        if (this.f8160c) {
            return;
        }
        String strTrim = this.f8185o0.toString().trim();
        if (strTrim.endsWith("…")) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        String str = strTrim;
        this.V.setAlpha(alpha);
        canvas.drawText(str, 0, Math.min(this.f8177k0.getLineEnd(0), str.length()), 0.0f, f12, (Paint) this.V);
    }

    private void n() {
        if (this.L != null || this.f8168g.isEmpty() || TextUtils.isEmpty(this.H)) {
            return;
        }
        g(0.0f);
        int width = this.f8177k0.getWidth();
        int height = this.f8177k0.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        this.L = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        this.f8177k0.draw(new Canvas(this.L));
        if (this.M == null) {
            this.M = new Paint(3);
        }
    }

    private float r(int i10, int i11) {
        if (i11 == 17 || (i11 & 7) == 1) {
            return (i10 / 2.0f) - (this.f8179l0 / 2.0f);
        }
        if ((i11 & 8388613) == 8388613 || (i11 & 5) == 5) {
            return this.I ? this.f8170h.left : this.f8170h.right - this.f8179l0;
        }
        return this.I ? this.f8170h.right - this.f8179l0 : this.f8170h.left;
    }

    private float s(RectF rectF, int i10, int i11) {
        if (i11 == 17 || (i11 & 7) == 1) {
            return (i10 / 2.0f) + (this.f8179l0 / 2.0f);
        }
        if ((i11 & 8388613) == 8388613 || (i11 & 5) == 5) {
            return this.I ? rectF.left + this.f8179l0 : this.f8170h.right;
        }
        return this.I ? this.f8170h.right : rectF.left + this.f8179l0;
    }

    private int u(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.T;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    private int v() {
        return u(this.f8182n);
    }

    private Layout.Alignment y() {
        int iB = s.b(this.f8174j, this.I ? 1 : 0) & 7;
        if (iB == 1) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (iB != 5) {
            return this.I ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return this.I ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
    }

    private void z(TextPaint textPaint) {
        textPaint.setTextSize(this.f8180m);
        textPaint.setTypeface(this.f8197w);
        textPaint.setLetterSpacing(this.f8171h0);
    }

    public final boolean E() {
        ColorStateList colorStateList = this.f8184o;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f8182n;
        return colorStateList2 != null && colorStateList2.isStateful();
    }

    public void H(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f8199y;
            if (typeface != null) {
                this.f8198x = c8.h.b(configuration, typeface);
            }
            Typeface typeface2 = this.B;
            if (typeface2 != null) {
                this.A = c8.h.b(configuration, typeface2);
            }
            Typeface typeface3 = this.f8198x;
            if (typeface3 == null) {
                typeface3 = this.f8199y;
            }
            this.f8197w = typeface3;
            Typeface typeface4 = this.A;
            if (typeface4 == null) {
                typeface4 = this.B;
            }
            this.f8200z = typeface4;
            K(true);
        }
    }

    public void J() {
        K(false);
    }

    public void K(boolean z10) {
        if ((this.f8156a.getHeight() <= 0 || this.f8156a.getWidth() <= 0) && !z10) {
            return;
        }
        b(z10);
        c();
    }

    public void M(ColorStateList colorStateList) {
        if (this.f8184o == colorStateList && this.f8182n == colorStateList) {
            return;
        }
        this.f8184o = colorStateList;
        this.f8182n = colorStateList;
        J();
    }

    public void N(int i10, int i11, int i12, int i13) {
        if (L(this.f8170h, i10, i11, i12, i13)) {
            return;
        }
        this.f8170h.set(i10, i11, i12, i13);
        this.U = true;
    }

    public void O(Rect rect) {
        N(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void P(int i10) {
        c8.d dVar = new c8.d(this.f8156a.getContext(), i10);
        if (dVar.i() != null) {
            this.f8184o = dVar.i();
        }
        if (dVar.j() != 0.0f) {
            this.f8180m = dVar.j();
        }
        ColorStateList colorStateList = dVar.f7091c;
        if (colorStateList != null) {
            this.f8161c0 = colorStateList;
        }
        this.f8157a0 = dVar.f7096h;
        this.f8159b0 = dVar.f7097i;
        this.Z = dVar.f7098j;
        this.f8171h0 = dVar.f7100l;
        c8.a aVar = this.E;
        if (aVar != null) {
            aVar.c();
        }
        this.E = new c8.a(new C0133a(), dVar.e());
        dVar.h(this.f8156a.getContext(), this.E);
        J();
    }

    public void R(ColorStateList colorStateList) {
        if (this.f8184o != colorStateList) {
            this.f8184o = colorStateList;
            J();
        }
    }

    public void S(int i10) {
        if (this.f8176k != i10) {
            this.f8176k = i10;
            J();
        }
    }

    public void T(Typeface typeface) {
        if (U(typeface)) {
            J();
        }
    }

    public void V(int i10, int i11, int i12, int i13) {
        if (L(this.f8168g, i10, i11, i12, i13)) {
            return;
        }
        this.f8168g.set(i10, i11, i12, i13);
        this.U = true;
    }

    public void W(Rect rect) {
        V(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void X(float f10) {
        if (this.f8173i0 != f10) {
            this.f8173i0 = f10;
            J();
        }
    }

    public void Z(int i10) {
        if (this.f8174j != i10) {
            this.f8174j = i10;
            J();
        }
    }

    public void a0(float f10) {
        if (this.f8178l != f10) {
            this.f8178l = f10;
            J();
        }
    }

    public void c0(float f10) {
        float fA = x3.a.a(f10, 0.0f, 1.0f);
        if (fA != this.f8158b) {
            this.f8158b = fA;
            c();
        }
    }

    public void e0(TimeInterpolator timeInterpolator) {
        this.X = timeInterpolator;
        J();
    }

    public final boolean f0(int[] iArr) {
        this.T = iArr;
        if (!E()) {
            return false;
        }
        J();
        return true;
    }

    public void g0(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.G, charSequence)) {
            this.G = charSequence;
            this.H = null;
            j();
            J();
        }
    }

    public void h0(TimeInterpolator timeInterpolator) {
        this.Y = timeInterpolator;
        J();
    }

    public void i0(Typeface typeface) {
        boolean zU = U(typeface);
        boolean zB0 = b0(typeface);
        if (zU || zB0) {
            J();
        }
    }

    public void l(Canvas canvas) {
        int iSave = canvas.save();
        if (this.H == null || this.f8172i.width() <= 0.0f || this.f8172i.height() <= 0.0f) {
            return;
        }
        this.V.setTextSize(this.O);
        float f10 = this.f8195u;
        float f11 = this.f8196v;
        boolean z10 = this.K && this.L != null;
        float f12 = this.N;
        if (f12 != 1.0f && !this.f8160c) {
            canvas.scale(f12, f12, f10, f11);
        }
        if (z10) {
            canvas.drawBitmap(this.L, f10, f11, this.M);
            canvas.restoreToCount(iSave);
            return;
        }
        if (!j0() || (this.f8160c && this.f8158b <= this.f8164e)) {
            canvas.translate(f10, f11);
            this.f8177k0.draw(canvas);
        } else {
            m(canvas, this.f8195u - this.f8177k0.getLineStart(0), f11);
        }
        canvas.restoreToCount(iSave);
    }

    public void o(RectF rectF, int i10, int i11) {
        this.I = f(this.G);
        rectF.left = Math.max(r(i10, i11), this.f8170h.left);
        rectF.top = this.f8170h.top;
        rectF.right = Math.min(s(rectF, i10, i11), this.f8170h.right);
        rectF.bottom = this.f8170h.top + q();
    }

    public ColorStateList p() {
        return this.f8184o;
    }

    public float q() {
        z(this.W);
        return -this.W.ascent();
    }

    public int t() {
        return u(this.f8184o);
    }

    public float w() {
        A(this.W);
        return -this.W.ascent();
    }

    public float x() {
        return this.f8158b;
    }
}
