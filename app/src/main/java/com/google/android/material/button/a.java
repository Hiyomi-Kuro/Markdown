package com.google.android.material.button;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import c8.c;
import com.google.android.material.internal.m;
import d8.b;
import f4.u0;
import f8.g;
import f8.k;
import f8.n;
import p7.j;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final boolean f7924u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final boolean f7925v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaterialButton f7926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k f7927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f7929d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f7930e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f7931f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f7932g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f7933h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private PorterDuff.Mode f7934i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ColorStateList f7935j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ColorStateList f7936k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ColorStateList f7937l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Drawable f7938m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f7942q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private LayerDrawable f7944s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f7945t;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f7939n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f7940o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f7941p = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f7943r = true;

    static {
        int i10 = Build.VERSION.SDK_INT;
        f7924u = true;
        f7925v = i10 <= 22;
    }

    a(MaterialButton materialButton, k kVar) {
        this.f7926a = materialButton;
        this.f7927b = kVar;
    }

    private void G(int i10, int i11) {
        int I = u0.I(this.f7926a);
        int paddingTop = this.f7926a.getPaddingTop();
        int iH = u0.H(this.f7926a);
        int paddingBottom = this.f7926a.getPaddingBottom();
        int i12 = this.f7930e;
        int i13 = this.f7931f;
        this.f7931f = i11;
        this.f7930e = i10;
        if (!this.f7940o) {
            H();
        }
        u0.D0(this.f7926a, I, (paddingTop + i10) - i12, iH, (paddingBottom + i11) - i13);
    }

    private void H() {
        this.f7926a.setInternalBackground(a());
        g gVarF = f();
        if (gVarF != null) {
            gVarF.Q(this.f7945t);
            gVarF.setState(this.f7926a.getDrawableState());
        }
    }

    private void I(k kVar) {
        if (f7925v && !this.f7940o) {
            int I = u0.I(this.f7926a);
            int paddingTop = this.f7926a.getPaddingTop();
            int iH = u0.H(this.f7926a);
            int paddingBottom = this.f7926a.getPaddingBottom();
            H();
            u0.D0(this.f7926a, I, paddingTop, iH, paddingBottom);
            return;
        }
        if (f() != null) {
            f().setShapeAppearanceModel(kVar);
        }
        if (n() != null) {
            n().setShapeAppearanceModel(kVar);
        }
        if (e() != null) {
            e().setShapeAppearanceModel(kVar);
        }
    }

    private void J() {
        g gVarF = f();
        g gVarN = n();
        if (gVarF != null) {
            gVarF.W(this.f7933h, this.f7936k);
            if (gVarN != null) {
                gVarN.V(this.f7933h, this.f7939n ? u7.a.d(this.f7926a, p7.a.f16172k) : 0);
            }
        }
    }

    private InsetDrawable K(Drawable drawable) {
        return new InsetDrawable(drawable, this.f7928c, this.f7930e, this.f7929d, this.f7931f);
    }

    private Drawable a() {
        g gVar = new g(this.f7927b);
        gVar.H(this.f7926a.getContext());
        v3.a.o(gVar, this.f7935j);
        PorterDuff.Mode mode = this.f7934i;
        if (mode != null) {
            v3.a.p(gVar, mode);
        }
        gVar.W(this.f7933h, this.f7936k);
        g gVar2 = new g(this.f7927b);
        gVar2.setTint(0);
        gVar2.V(this.f7933h, this.f7939n ? u7.a.d(this.f7926a, p7.a.f16172k) : 0);
        if (f7924u) {
            g gVar3 = new g(this.f7927b);
            this.f7938m = gVar3;
            v3.a.n(gVar3, -1);
            RippleDrawable rippleDrawable = new RippleDrawable(b.b(this.f7937l), K(new LayerDrawable(new Drawable[]{gVar2, gVar})), this.f7938m);
            this.f7944s = rippleDrawable;
            return rippleDrawable;
        }
        d8.a aVar = new d8.a(this.f7927b);
        this.f7938m = aVar;
        v3.a.o(aVar, b.b(this.f7937l));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gVar2, gVar, this.f7938m});
        this.f7944s = layerDrawable;
        return K(layerDrawable);
    }

    private g g(boolean z10) {
        LayerDrawable layerDrawable = this.f7944s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return f7924u ? (g) ((LayerDrawable) ((InsetDrawable) this.f7944s.getDrawable(0)).getDrawable()).getDrawable(!z10 ? 1 : 0) : (g) this.f7944s.getDrawable(!z10 ? 1 : 0);
    }

    private g n() {
        return g(true);
    }

    void A(boolean z10) {
        this.f7939n = z10;
        J();
    }

    void B(ColorStateList colorStateList) {
        if (this.f7936k != colorStateList) {
            this.f7936k = colorStateList;
            J();
        }
    }

    void C(int i10) {
        if (this.f7933h != i10) {
            this.f7933h = i10;
            J();
        }
    }

    void D(ColorStateList colorStateList) {
        if (this.f7935j != colorStateList) {
            this.f7935j = colorStateList;
            if (f() != null) {
                v3.a.o(f(), this.f7935j);
            }
        }
    }

    void E(PorterDuff.Mode mode) {
        if (this.f7934i != mode) {
            this.f7934i = mode;
            if (f() == null || this.f7934i == null) {
                return;
            }
            v3.a.p(f(), this.f7934i);
        }
    }

    void F(boolean z10) {
        this.f7943r = z10;
    }

    int b() {
        return this.f7932g;
    }

    public int c() {
        return this.f7931f;
    }

    public int d() {
        return this.f7930e;
    }

    public n e() {
        LayerDrawable layerDrawable = this.f7944s;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return this.f7944s.getNumberOfLayers() > 2 ? (n) this.f7944s.getDrawable(2) : (n) this.f7944s.getDrawable(1);
    }

    g f() {
        return g(false);
    }

    ColorStateList h() {
        return this.f7937l;
    }

    k i() {
        return this.f7927b;
    }

    ColorStateList j() {
        return this.f7936k;
    }

    int k() {
        return this.f7933h;
    }

    ColorStateList l() {
        return this.f7935j;
    }

    PorterDuff.Mode m() {
        return this.f7934i;
    }

    boolean o() {
        return this.f7940o;
    }

    boolean p() {
        return this.f7942q;
    }

    boolean q() {
        return this.f7943r;
    }

    void r(TypedArray typedArray) {
        this.f7928c = typedArray.getDimensionPixelOffset(j.f16316a2, 0);
        this.f7929d = typedArray.getDimensionPixelOffset(j.f16324b2, 0);
        this.f7930e = typedArray.getDimensionPixelOffset(j.f16332c2, 0);
        this.f7931f = typedArray.getDimensionPixelOffset(j.f16340d2, 0);
        if (typedArray.hasValue(j.f16372h2)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(j.f16372h2, -1);
            this.f7932g = dimensionPixelSize;
            z(this.f7927b.w(dimensionPixelSize));
            this.f7941p = true;
        }
        this.f7933h = typedArray.getDimensionPixelSize(j.f16452r2, 0);
        this.f7934i = m.f(typedArray.getInt(j.f16364g2, -1), PorterDuff.Mode.SRC_IN);
        this.f7935j = c.a(this.f7926a.getContext(), typedArray, j.f16356f2);
        this.f7936k = c.a(this.f7926a.getContext(), typedArray, j.f16444q2);
        this.f7937l = c.a(this.f7926a.getContext(), typedArray, j.f16436p2);
        this.f7942q = typedArray.getBoolean(j.f16348e2, false);
        this.f7945t = typedArray.getDimensionPixelSize(j.f16380i2, 0);
        this.f7943r = typedArray.getBoolean(j.f16460s2, true);
        int I = u0.I(this.f7926a);
        int paddingTop = this.f7926a.getPaddingTop();
        int iH = u0.H(this.f7926a);
        int paddingBottom = this.f7926a.getPaddingBottom();
        if (typedArray.hasValue(j.Z1)) {
            t();
        } else {
            H();
        }
        u0.D0(this.f7926a, I + this.f7928c, paddingTop + this.f7930e, iH + this.f7929d, paddingBottom + this.f7931f);
    }

    void s(int i10) {
        if (f() != null) {
            f().setTint(i10);
        }
    }

    void t() {
        this.f7940o = true;
        this.f7926a.setSupportBackgroundTintList(this.f7935j);
        this.f7926a.setSupportBackgroundTintMode(this.f7934i);
    }

    void u(boolean z10) {
        this.f7942q = z10;
    }

    void v(int i10) {
        if (this.f7941p && this.f7932g == i10) {
            return;
        }
        this.f7932g = i10;
        this.f7941p = true;
        z(this.f7927b.w(i10));
    }

    public void w(int i10) {
        G(this.f7930e, i10);
    }

    public void x(int i10) {
        G(i10, this.f7931f);
    }

    void y(ColorStateList colorStateList) {
        if (this.f7937l != colorStateList) {
            this.f7937l = colorStateList;
            boolean z10 = f7924u;
            if (z10 && (this.f7926a.getBackground() instanceof RippleDrawable)) {
                ((RippleDrawable) this.f7926a.getBackground()).setColor(b.b(colorStateList));
            } else {
                if (z10 || !(this.f7926a.getBackground() instanceof d8.a)) {
                    return;
                }
                ((d8.a) this.f7926a.getBackground()).setTintList(b.b(colorStateList));
            }
        }
    }

    void z(k kVar) {
        this.f7927b = kVar;
        I(kVar);
    }
}
