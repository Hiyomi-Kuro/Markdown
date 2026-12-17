package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.e1;
import com.google.android.material.internal.CheckableImageButton;
import f4.u0;
import g4.k0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class z extends LinearLayout {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final TextInputLayout f8454p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final TextView f8455q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CharSequence f8456r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final CheckableImageButton f8457s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ColorStateList f8458t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private PorterDuff.Mode f8459u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f8460v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ImageView.ScaleType f8461w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View.OnLongClickListener f8462x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f8463y;

    z(TextInputLayout textInputLayout, e1 e1Var) {
        super(textInputLayout.getContext());
        this.f8454p = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(p7.g.f16259c, (ViewGroup) this, false);
        this.f8457s = checkableImageButton;
        t.e(checkableImageButton);
        androidx.appcompat.widget.f0 f0Var = new androidx.appcompat.widget.f0(getContext());
        this.f8455q = f0Var;
        i(e1Var);
        h(e1Var);
        addView(checkableImageButton);
        addView(f0Var);
    }

    private void B() {
        int i10 = (this.f8456r == null || this.f8463y) ? 8 : 0;
        setVisibility((this.f8457s.getVisibility() == 0 || i10 == 0) ? 0 : 8);
        this.f8455q.setVisibility(i10);
        this.f8454p.k0();
    }

    private void h(e1 e1Var) {
        this.f8455q.setVisibility(8);
        this.f8455q.setId(p7.e.N);
        this.f8455q.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        u0.q0(this.f8455q, 1);
        n(e1Var.n(p7.j.f16440p6, 0));
        if (e1Var.s(p7.j.f16448q6)) {
            o(e1Var.c(p7.j.f16448q6));
        }
        m(e1Var.p(p7.j.f16432o6));
    }

    private void i(e1 e1Var) {
        if (c8.c.g(getContext())) {
            f4.v.c((ViewGroup.MarginLayoutParams) this.f8457s.getLayoutParams(), 0);
        }
        t(null);
        u(null);
        if (e1Var.s(p7.j.f16496w6)) {
            this.f8458t = c8.c.b(getContext(), e1Var, p7.j.f16496w6);
        }
        if (e1Var.s(p7.j.f16504x6)) {
            this.f8459u = com.google.android.material.internal.m.f(e1Var.k(p7.j.f16504x6, -1), null);
        }
        if (e1Var.s(p7.j.f16472t6)) {
            r(e1Var.g(p7.j.f16472t6));
            if (e1Var.s(p7.j.f16464s6)) {
                q(e1Var.p(p7.j.f16464s6));
            }
            p(e1Var.a(p7.j.f16456r6, true));
        }
        s(e1Var.f(p7.j.f16480u6, getResources().getDimensionPixelSize(p7.c.N)));
        if (e1Var.s(p7.j.f16488v6)) {
            v(t.b(e1Var.k(p7.j.f16488v6, -1)));
        }
    }

    void A() {
        EditText editText = this.f8454p.f8322s;
        if (editText == null) {
            return;
        }
        u0.D0(this.f8455q, j() ? 0 : u0.I(editText), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(p7.c.f16217x), editText.getCompoundPaddingBottom());
    }

    CharSequence a() {
        return this.f8456r;
    }

    ColorStateList b() {
        return this.f8455q.getTextColors();
    }

    TextView c() {
        return this.f8455q;
    }

    CharSequence d() {
        return this.f8457s.getContentDescription();
    }

    Drawable e() {
        return this.f8457s.getDrawable();
    }

    int f() {
        return this.f8460v;
    }

    ImageView.ScaleType g() {
        return this.f8461w;
    }

    boolean j() {
        return this.f8457s.getVisibility() == 0;
    }

    void k(boolean z10) {
        this.f8463y = z10;
        B();
    }

    void l() {
        t.d(this.f8454p, this.f8457s, this.f8458t);
    }

    void m(CharSequence charSequence) {
        this.f8456r = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f8455q.setText(charSequence);
        B();
    }

    void n(int i10) {
        androidx.core.widget.j.n(this.f8455q, i10);
    }

    void o(ColorStateList colorStateList) {
        this.f8455q.setTextColor(colorStateList);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        A();
    }

    void p(boolean z10) {
        this.f8457s.setCheckable(z10);
    }

    void q(CharSequence charSequence) {
        if (d() != charSequence) {
            this.f8457s.setContentDescription(charSequence);
        }
    }

    void r(Drawable drawable) {
        this.f8457s.setImageDrawable(drawable);
        if (drawable != null) {
            t.a(this.f8454p, this.f8457s, this.f8458t, this.f8459u);
            y(true);
            l();
        } else {
            y(false);
            t(null);
            u(null);
            q(null);
        }
    }

    void s(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i10 != this.f8460v) {
            this.f8460v = i10;
            t.g(this.f8457s, i10);
        }
    }

    void t(View.OnClickListener onClickListener) {
        t.h(this.f8457s, onClickListener, this.f8462x);
    }

    void u(View.OnLongClickListener onLongClickListener) {
        this.f8462x = onLongClickListener;
        t.i(this.f8457s, onLongClickListener);
    }

    void v(ImageView.ScaleType scaleType) {
        this.f8461w = scaleType;
        t.j(this.f8457s, scaleType);
    }

    void w(ColorStateList colorStateList) {
        if (this.f8458t != colorStateList) {
            this.f8458t = colorStateList;
            t.a(this.f8454p, this.f8457s, colorStateList, this.f8459u);
        }
    }

    void x(PorterDuff.Mode mode) {
        if (this.f8459u != mode) {
            this.f8459u = mode;
            t.a(this.f8454p, this.f8457s, this.f8458t, mode);
        }
    }

    void y(boolean z10) {
        if (j() != z10) {
            this.f8457s.setVisibility(z10 ? 0 : 8);
            A();
            B();
        }
    }

    void z(k0 k0Var) {
        if (this.f8455q.getVisibility() != 0) {
            k0Var.U0(this.f8457s);
        } else {
            k0Var.B0(this.f8455q);
            k0Var.U0(this.f8455q);
        }
    }
}
