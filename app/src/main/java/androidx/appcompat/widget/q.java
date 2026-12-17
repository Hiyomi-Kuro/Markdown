package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImageView f1904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c1 f1905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c1 f1906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c1 f1907d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1908e = 0;

    public q(ImageView imageView) {
        this.f1904a = imageView;
    }

    private boolean a(Drawable drawable) {
        if (this.f1907d == null) {
            this.f1907d = new c1();
        }
        c1 c1Var = this.f1907d;
        c1Var.a();
        ColorStateList colorStateListA = androidx.core.widget.e.a(this.f1904a);
        if (colorStateListA != null) {
            c1Var.f1724d = true;
            c1Var.f1721a = colorStateListA;
        }
        PorterDuff.Mode modeB = androidx.core.widget.e.b(this.f1904a);
        if (modeB != null) {
            c1Var.f1723c = true;
            c1Var.f1722b = modeB;
        }
        if (!c1Var.f1724d && !c1Var.f1723c) {
            return false;
        }
        k.i(drawable, c1Var, this.f1904a.getDrawableState());
        return true;
    }

    private boolean l() {
        return this.f1905b != null;
    }

    void b() {
        if (this.f1904a.getDrawable() != null) {
            this.f1904a.getDrawable().setLevel(this.f1908e);
        }
    }

    void c() {
        Drawable drawable = this.f1904a.getDrawable();
        if (drawable != null) {
            n0.b(drawable);
        }
        if (drawable != null) {
            if (l() && a(drawable)) {
                return;
            }
            c1 c1Var = this.f1906c;
            if (c1Var != null) {
                k.i(drawable, c1Var, this.f1904a.getDrawableState());
                return;
            }
            c1 c1Var2 = this.f1905b;
            if (c1Var2 != null) {
                k.i(drawable, c1Var2, this.f1904a.getDrawableState());
            }
        }
    }

    ColorStateList d() {
        c1 c1Var = this.f1906c;
        if (c1Var != null) {
            return c1Var.f1721a;
        }
        return null;
    }

    PorterDuff.Mode e() {
        c1 c1Var = this.f1906c;
        if (c1Var != null) {
            return c1Var.f1722b;
        }
        return null;
    }

    boolean f() {
        return !(this.f1904a.getBackground() instanceof RippleDrawable);
    }

    public void g(AttributeSet attributeSet, int i10) {
        int iN;
        e1 e1VarV = e1.v(this.f1904a.getContext(), attributeSet, h.j.P, i10, 0);
        ImageView imageView = this.f1904a;
        f4.u0.m0(imageView, imageView.getContext(), h.j.P, attributeSet, e1VarV.r(), i10, 0);
        try {
            Drawable drawable = this.f1904a.getDrawable();
            if (drawable == null && (iN = e1VarV.n(h.j.Q, -1)) != -1 && (drawable = SpinnerResourceBridge.load(this.f1904a.getContext(), iN)) != null) {
                this.f1904a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                n0.b(drawable);
            }
            if (e1VarV.s(h.j.R)) {
                androidx.core.widget.e.c(this.f1904a, e1VarV.c(h.j.R));
            }
            if (e1VarV.s(h.j.S)) {
                androidx.core.widget.e.d(this.f1904a, n0.d(e1VarV.k(h.j.S, -1), null));
            }
        } finally {
            e1VarV.w();
        }
    }

    void h(Drawable drawable) {
        this.f1908e = drawable.getLevel();
    }

    public void i(int i10) {
        if (i10 != 0) {
            Drawable drawableB = SpinnerResourceBridge.load(this.f1904a.getContext(), i10);
            if (drawableB != null) {
                n0.b(drawableB);
            }
            this.f1904a.setImageDrawable(drawableB);
        } else {
            this.f1904a.setImageDrawable(null);
        }
        c();
    }

    void j(ColorStateList colorStateList) {
        if (this.f1906c == null) {
            this.f1906c = new c1();
        }
        c1 c1Var = this.f1906c;
        c1Var.f1721a = colorStateList;
        c1Var.f1724d = true;
        c();
    }

    void k(PorterDuff.Mode mode) {
        if (this.f1906c == null) {
            this.f1906c = new c1();
        }
        c1 c1Var = this.f1906c;
        c1Var.f1722b = mode;
        c1Var.f1723c = true;
        c();
    }
}
