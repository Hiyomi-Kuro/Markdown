package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CheckedTextView f1799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f1800b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f1801c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1802d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1803e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1804f;

    i(CheckedTextView checkedTextView) {
        this.f1799a = checkedTextView;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.b.a(this.f1799a);
        if (drawableA != null) {
            if (this.f1802d || this.f1803e) {
                Drawable drawableMutate = v3.a.r(drawableA).mutate();
                if (this.f1802d) {
                    v3.a.o(drawableMutate, this.f1800b);
                }
                if (this.f1803e) {
                    v3.a.p(drawableMutate, this.f1801c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f1799a.getDrawableState());
                }
                this.f1799a.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    ColorStateList b() {
        return this.f1800b;
    }

    PorterDuff.Mode c() {
        return this.f1801c;
    }

    void d(AttributeSet attributeSet, int i10) {
        int iN;
        int iN2;
        e1 e1VarV = e1.v(this.f1799a.getContext(), attributeSet, h.j.P0, i10, 0);
        CheckedTextView checkedTextView = this.f1799a;
        f4.u0.m0(checkedTextView, checkedTextView.getContext(), h.j.P0, attributeSet, e1VarV.r(), i10, 0);
        try {
            if (e1VarV.s(h.j.R0) && (iN2 = e1VarV.n(h.j.R0, 0)) != 0) {
                try {
                    CheckedTextView checkedTextView2 = this.f1799a;
                    checkedTextView2.setCheckMarkDrawable(SpinnerResourceBridge.load(checkedTextView2.getContext(), iN2));
                } catch (Resources.NotFoundException unused) {
                    if (e1VarV.s(h.j.Q0) && (iN = e1VarV.n(h.j.Q0, 0)) != 0) {
                        CheckedTextView checkedTextView3 = this.f1799a;
                        checkedTextView3.setCheckMarkDrawable(SpinnerResourceBridge.load(checkedTextView3.getContext(), iN));
                    }
                }
            } else if (e1VarV.s(h.j.Q0) && (iN = e1VarV.n(h.j.Q0, 0)) != 0) {
                CheckedTextView checkedTextView4 = this.f1799a;
                checkedTextView4.setCheckMarkDrawable(SpinnerResourceBridge.load(checkedTextView4.getContext(), iN));
            }
            if (e1VarV.s(h.j.S0)) {
                androidx.core.widget.b.b(this.f1799a, e1VarV.c(h.j.S0));
            }
            if (e1VarV.s(h.j.T0)) {
                androidx.core.widget.b.c(this.f1799a, n0.d(e1VarV.k(h.j.T0, -1), null));
            }
        } finally {
            e1VarV.w();
        }
    }

    void e() {
        if (this.f1804f) {
            this.f1804f = false;
        } else {
            this.f1804f = true;
            a();
        }
    }

    void f(ColorStateList colorStateList) {
        this.f1800b = colorStateList;
        this.f1802d = true;
        a();
    }

    void g(PorterDuff.Mode mode) {
        this.f1801c = mode;
        this.f1803e = true;
        a();
    }
}
