package com.google.android.material.textfield;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class h extends f8.g {
    b O;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class c extends h {
        c(b bVar) {
            super(bVar);
        }

        @Override // f8.g
        protected void r(Canvas canvas) {
            if (this.O.f8361w.isEmpty()) {
                super.r(canvas);
                return;
            }
            canvas.save();
            if (Build.VERSION.SDK_INT >= 26) {
                canvas.clipOutRect(this.O.f8361w);
            } else {
                canvas.clipRect(this.O.f8361w, Region.Op.DIFFERENCE);
            }
            super.r(canvas);
            canvas.restore();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static h d0(b bVar) {
        return new c(bVar);
    }

    static h e0(f8.k kVar) {
        if (kVar == null) {
            kVar = new f8.k();
        }
        return d0(new b(kVar, new RectF()));
    }

    boolean f0() {
        return !this.O.f8361w.isEmpty();
    }

    void g0() {
        h0(0.0f, 0.0f, 0.0f, 0.0f);
    }

    void h0(float f10, float f11, float f12, float f13) {
        if (f10 == this.O.f8361w.left && f11 == this.O.f8361w.top && f12 == this.O.f8361w.right && f13 == this.O.f8361w.bottom) {
            return;
        }
        this.O.f8361w.set(f10, f11, f12, f13);
        invalidateSelf();
    }

    void i0(RectF rectF) {
        h0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    @Override // f8.g, android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.O = new b(this.O);
        return this;
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class b extends f8.g.c {

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final RectF f8361w;

        @Override // f8.g.c, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            h hVarD0 = h.d0(this);
            hVarD0.invalidateSelf();
            return hVarD0;
        }

        private b(f8.k kVar, RectF rectF) {
            super(kVar, null);
            this.f8361w = rectF;
        }

        private b(b bVar) {
            super(bVar);
            this.f8361w = bVar.f8361w;
        }
    }

    private h(b bVar) {
        super(bVar);
        this.O = bVar;
    }
}
