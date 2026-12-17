package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class z extends u {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SeekBar f1986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f1987e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ColorStateList f1988f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PorterDuff.Mode f1989g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1990h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1991i;

    z(SeekBar seekBar) {
        super(seekBar);
        this.f1988f = null;
        this.f1989g = null;
        this.f1990h = false;
        this.f1991i = false;
        this.f1986d = seekBar;
    }

    private void f() {
        Drawable drawable = this.f1987e;
        if (drawable != null) {
            if (this.f1990h || this.f1991i) {
                Drawable drawableR = v3.a.r(drawable.mutate());
                this.f1987e = drawableR;
                if (this.f1990h) {
                    v3.a.o(drawableR, this.f1988f);
                }
                if (this.f1991i) {
                    v3.a.p(this.f1987e, this.f1989g);
                }
                if (this.f1987e.isStateful()) {
                    this.f1987e.setState(this.f1986d.getDrawableState());
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.u
    void c(AttributeSet attributeSet, int i10) {
        super.c(attributeSet, i10);
        e1 e1VarV = e1.v(this.f1986d.getContext(), attributeSet, h.j.T, i10, 0);
        SeekBar seekBar = this.f1986d;
        f4.u0.m0(seekBar, seekBar.getContext(), h.j.T, attributeSet, e1VarV.r(), i10, 0);
        Drawable drawableH = e1VarV.h(h.j.U);
        if (drawableH != null) {
            this.f1986d.setThumb(drawableH);
        }
        j(e1VarV.g(h.j.V));
        if (e1VarV.s(h.j.X)) {
            this.f1989g = n0.d(e1VarV.k(h.j.X, -1), this.f1989g);
            this.f1991i = true;
        }
        if (e1VarV.s(h.j.W)) {
            this.f1988f = e1VarV.c(h.j.W);
            this.f1990h = true;
        }
        e1VarV.w();
        f();
    }

    void g(Canvas canvas) {
        if (this.f1987e != null) {
            int max = this.f1986d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f1987e.getIntrinsicWidth();
                int intrinsicHeight = this.f1987e.getIntrinsicHeight();
                int i10 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i11 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f1987e.setBounds(-i10, -i11, i10, i11);
                float width = ((this.f1986d.getWidth() - this.f1986d.getPaddingLeft()) - this.f1986d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f1986d.getPaddingLeft(), this.f1986d.getHeight() / 2);
                for (int i12 = 0; i12 <= max; i12++) {
                    this.f1987e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    void h() {
        Drawable drawable = this.f1987e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f1986d.getDrawableState())) {
            this.f1986d.invalidateDrawable(drawable);
        }
    }

    void i() {
        Drawable drawable = this.f1987e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    void j(Drawable drawable) {
        Drawable drawable2 = this.f1987e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1987e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f1986d);
            v3.a.m(drawable, f4.u0.D(this.f1986d));
            if (drawable.isStateful()) {
                drawable.setState(this.f1986d.getDrawableState());
            }
            f();
        }
        this.f1986d.invalidate();
    }
}
