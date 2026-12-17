package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class __NativeAlias_j_2dccf3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CompoundButton f1827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ColorStateList f1828b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PorterDuff.Mode f1829c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1830d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1831e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f1832f;

    __NativeAlias_j_2dccf3(CompoundButton compoundButton) {
        this.f1827a = compoundButton;
    }

    void a() {
        Drawable drawableA = androidx.core.widget.c.a(this.f1827a);
        if (drawableA != null) {
            if (this.f1830d || this.f1831e) {
                Drawable drawableMutate = v3.a.r(drawableA).mutate();
                if (this.f1830d) {
                    v3.a.o(drawableMutate, this.f1828b);
                }
                if (this.f1831e) {
                    v3.a.p(drawableMutate, this.f1829c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f1827a.getDrawableState());
                }
                this.f1827a.setButtonDrawable(drawableMutate);
            }
        }
    }

    int b(int i10) {
        return i10;
    }

    ColorStateList c() {
        return this.f1828b;
    }

    PorterDuff.Mode d() {
        return this.f1829c;
    }

    void e(AttributeSet attributeSet, int i10) {
        int iN;
        int iN2;
        e1 e1VarV = e1.v(this.f1827a.getContext(), attributeSet, h.j.U0, i10, 0);
        CompoundButton compoundButton = this.f1827a;
        f4.u0.m0(compoundButton, compoundButton.getContext(), h.j.U0, attributeSet, e1VarV.r(), i10, 0);
        try {
            if (e1VarV.s(h.j.W0) && (iN2 = e1VarV.n(h.j.W0, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.f1827a;
                    compoundButton2.setButtonDrawable(SpinnerResourceBridge.load(compoundButton2.getContext(), iN2));
                } catch (Resources.NotFoundException unused) {
                    if (e1VarV.s(h.j.V0) && (iN = e1VarV.n(h.j.V0, 0)) != 0) {
                        CompoundButton compoundButton3 = this.f1827a;
                        compoundButton3.setButtonDrawable(SpinnerResourceBridge.load(compoundButton3.getContext(), iN));
                    }
                }
            } else if (e1VarV.s(h.j.V0) && (iN = e1VarV.n(h.j.V0, 0)) != 0) {
                CompoundButton compoundButton4 = this.f1827a;
                compoundButton4.setButtonDrawable(SpinnerResourceBridge.load(compoundButton4.getContext(), iN));
            }
            if (e1VarV.s(h.j.X0)) {
                androidx.core.widget.c.d(this.f1827a, e1VarV.c(h.j.X0));
            }
            if (e1VarV.s(h.j.Y0)) {
                androidx.core.widget.c.e(this.f1827a, n0.d(e1VarV.k(h.j.Y0, -1), null));
            }
        } finally {
            e1VarV.w();
        }
    }

    void f() {
        if (this.f1832f) {
            this.f1832f = false;
        } else {
            this.f1832f = true;
            a();
        }
    }

    void g(ColorStateList colorStateList) {
        this.f1828b = colorStateList;
        this.f1830d = true;
        a();
    }

    void h(PorterDuff.Mode mode) {
        this.f1829c = mode;
        this.f1831e = true;
        a();
    }
}
