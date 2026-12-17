package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f1732a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c1 f1735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private c1 f1736e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c1 f1737f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f1734c = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f1733b = k.b();

    e(View view) {
        this.f1732a = view;
    }

    private boolean a(Drawable drawable) {
        if (this.f1737f == null) {
            this.f1737f = new c1();
        }
        c1 c1Var = this.f1737f;
        c1Var.a();
        ColorStateList colorStateListT = f4.u0.t(this.f1732a);
        if (colorStateListT != null) {
            c1Var.f1724d = true;
            c1Var.f1721a = colorStateListT;
        }
        PorterDuff.Mode modeU = f4.u0.u(this.f1732a);
        if (modeU != null) {
            c1Var.f1723c = true;
            c1Var.f1722b = modeU;
        }
        if (!c1Var.f1724d && !c1Var.f1723c) {
            return false;
        }
        k.i(drawable, c1Var, this.f1732a.getDrawableState());
        return true;
    }

    private boolean k() {
        return this.f1735d != null;
    }

    void b() {
        Drawable background = this.f1732a.getBackground();
        if (background != null) {
            if (k() && a(background)) {
                return;
            }
            c1 c1Var = this.f1736e;
            if (c1Var != null) {
                k.i(background, c1Var, this.f1732a.getDrawableState());
                return;
            }
            c1 c1Var2 = this.f1735d;
            if (c1Var2 != null) {
                k.i(background, c1Var2, this.f1732a.getDrawableState());
            }
        }
    }

    ColorStateList c() {
        c1 c1Var = this.f1736e;
        if (c1Var != null) {
            return c1Var.f1721a;
        }
        return null;
    }

    PorterDuff.Mode d() {
        c1 c1Var = this.f1736e;
        if (c1Var != null) {
            return c1Var.f1722b;
        }
        return null;
    }

    void e(AttributeSet attributeSet, int i10) {
        e1 e1VarV = e1.v(this.f1732a.getContext(), attributeSet, h.j.f11332y3, i10, 0);
        View view = this.f1732a;
        f4.u0.m0(view, view.getContext(), h.j.f11332y3, attributeSet, e1VarV.r(), i10, 0);
        try {
            if (e1VarV.s(h.j.f11337z3)) {
                this.f1734c = e1VarV.n(h.j.f11337z3, -1);
                ColorStateList colorStateListF = this.f1733b.f(this.f1732a.getContext(), this.f1734c);
                if (colorStateListF != null) {
                    h(colorStateListF);
                }
            }
            if (e1VarV.s(h.j.A3)) {
                f4.u0.t0(this.f1732a, e1VarV.c(h.j.A3));
            }
            if (e1VarV.s(h.j.B3)) {
                f4.u0.u0(this.f1732a, n0.d(e1VarV.k(h.j.B3, -1), null));
            }
        } finally {
            e1VarV.w();
        }
    }

    void f(Drawable drawable) {
        this.f1734c = -1;
        h(null);
        b();
    }

    void g(int i10) {
        this.f1734c = i10;
        k kVar = this.f1733b;
        h(kVar != null ? kVar.f(this.f1732a.getContext(), i10) : null);
        b();
    }

    void h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f1735d == null) {
                this.f1735d = new c1();
            }
            c1 c1Var = this.f1735d;
            c1Var.f1721a = colorStateList;
            c1Var.f1724d = true;
        } else {
            this.f1735d = null;
        }
        b();
    }

    void i(ColorStateList colorStateList) {
        if (this.f1736e == null) {
            this.f1736e = new c1();
        }
        c1 c1Var = this.f1736e;
        c1Var.f1721a = colorStateList;
        c1Var.f1724d = true;
        b();
    }

    void j(PorterDuff.Mode mode) {
        if (this.f1736e == null) {
            this.f1736e = new c1();
        }
        c1 c1Var = this.f1736e;
        c1Var.f1722b = mode;
        c1Var.f1723c = true;
        b();
    }
}
