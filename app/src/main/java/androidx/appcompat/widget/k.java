package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final PorterDuff.Mode f1833b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static k f1834c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private v0 f1835a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a implements v0.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int[] f1836a = {h.e.R, h.e.P, h.e.f11120a};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f1837b = {h.e.f11134o, h.e.B, h.e.f11139t, h.e.f11135p, h.e.f11136q, h.e.f11138s, h.e.f11137r};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int[] f1838c = {h.e.O, h.e.Q, h.e.f11130k, h.e.K, h.e.L, h.e.M, h.e.N};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int[] f1839d = {h.e.f11142w, h.e.f11128i, h.e.f11141v};

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f1840e = {h.e.J, h.e.S};

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int[] f1841f = {h.e.f11122c, h.e.f11126g, h.e.f11123d, h.e.f11127h};

        a() {
        }

        private boolean f(int[] iArr, int i10) {
            for (int i11 : iArr) {
                if (i11 == i10) {
                    return true;
                }
            }
            return false;
        }

        private ColorStateList g(Context context) {
            return h(context, 0);
        }

        private ColorStateList h(Context context, int i10) {
            int iC = a1.c(context, h.a.f11091t);
            return new ColorStateList(new int[][]{a1.f1697b, a1.f1700e, a1.f1698c, a1.f1704i}, new int[]{a1.b(context, h.a.f11089r), u3.a.g(iC, i10), u3.a.g(iC, i10), i10});
        }

        private ColorStateList i(Context context) {
            return h(context, a1.c(context, h.a.f11088q));
        }

        private ColorStateList j(Context context) {
            return h(context, a1.c(context, h.a.f11089r));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList colorStateListE = a1.e(context, h.a.f11093v);
            if (colorStateListE == null || !colorStateListE.isStateful()) {
                iArr[0] = a1.f1697b;
                iArr2[0] = a1.b(context, h.a.f11093v);
                iArr[1] = a1.f1701f;
                iArr2[1] = a1.c(context, h.a.f11090s);
                iArr[2] = a1.f1704i;
                iArr2[2] = a1.c(context, h.a.f11093v);
            } else {
                int[] iArr3 = a1.f1697b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListE.getColorForState(iArr3, 0);
                iArr[1] = a1.f1701f;
                iArr2[1] = a1.c(context, h.a.f11090s);
                iArr[2] = a1.f1704i;
                iArr2[2] = colorStateListE.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        private LayerDrawable l(v0 v0Var, Context context, int i10) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i10);
            Drawable drawableJ = v0Var.j(context, h.e.F);
            Drawable drawableJ2 = v0Var.j(context, h.e.G);
            if ((drawableJ instanceof BitmapDrawable) && drawableJ.getIntrinsicWidth() == dimensionPixelSize && drawableJ.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableJ;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableJ.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableJ.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableJ2 instanceof BitmapDrawable) && drawableJ2.getIntrinsicWidth() == dimensionPixelSize && drawableJ2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableJ2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableJ2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableJ2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        private void m(Drawable drawable, int i10, PorterDuff.Mode mode) {
            if (n0.a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = k.f1833b;
            }
            drawable.setColorFilter(k.e(i10, mode));
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0052  */
        /* JADX WARN: Code duplicated, block: B:24:0x0058  */
        /* JADX WARN: Code duplicated, block: B:27:0x0069  */
        /* JADX WARN: Code duplicated, block: B:29:0x006d A[RETURN] */
        @Override // androidx.appcompat.widget.v0.f
        public boolean a(Context context, int i10, Drawable drawable) {
            PorterDuff.Mode mode = k.f1833b;
            int color;
            int alpha = -1;
            if (f(this.f1836a, i10)) {
                color = h.a.f11092u;
            } else if (f(this.f1838c, i10)) {
                color = h.a.f11090s;
            } else if (f(this.f1839d, i10)) {
                mode = PorterDuff.Mode.MULTIPLY;
                color = R.attr.colorBackground;
            } else if (i10 == h.e.f11140u) {
                color = R.attr.colorForeground;
                alpha = Math.round(40.8f);
            } else if (i10 == h.e.f11131l) {
                color = R.attr.colorBackground;
            } else {
                return false;
            }
            if (n0.a(drawable)) {
                drawable = drawable.mutate();
            }
            drawable.setColorFilter(k.e(a1.c(context, color), mode));
            if (alpha != -1) {
                drawable.setAlpha(alpha);
            }
            return true;
        }

        @Override // androidx.appcompat.widget.v0.f
        public PorterDuff.Mode b(int i10) {
            if (i10 == h.e.H) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.v0.f
        public Drawable c(v0 v0Var, Context context, int i10) {
            if (i10 == h.e.f11129j) {
                return new LayerDrawable(new Drawable[]{v0Var.j(context, h.e.f11128i), v0Var.j(context, h.e.f11130k)});
            }
            if (i10 == h.e.f11144y) {
                return l(v0Var, context, h.d.f11113g);
            }
            if (i10 == h.e.f11143x) {
                return l(v0Var, context, h.d.f11114h);
            }
            if (i10 == h.e.f11145z) {
                return l(v0Var, context, h.d.f11115i);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.v0.f
        public ColorStateList d(Context context, int i10) {
            if (i10 == h.e.f11132m) {
                return migration.probe.alias.__NativeAliasRootI.a(context, h.c.f11103e);
            }
            if (i10 == h.e.I) {
                return migration.probe.alias.__NativeAliasRootI.a(context, h.c.f11106h);
            }
            if (i10 == h.e.H) {
                return k(context);
            }
            if (i10 == h.e.f11125f) {
                return j(context);
            }
            if (i10 == h.e.f11121b) {
                return g(context);
            }
            if (i10 == h.e.f11124e) {
                return i(context);
            }
            if (i10 == h.e.D || i10 == h.e.E) {
                return migration.probe.alias.__NativeAliasRootI.a(context, h.c.f11105g);
            }
            if (f(this.f1837b, i10)) {
                return a1.e(context, h.a.f11092u);
            }
            if (f(this.f1840e, i10)) {
                return migration.probe.alias.__NativeAliasRootI.a(context, h.c.f11102d);
            }
            if (f(this.f1841f, i10)) {
                return migration.probe.alias.__NativeAliasRootI.a(context, h.c.f11101c);
            }
            if (i10 == h.e.A) {
                return migration.probe.alias.__NativeAliasRootI.a(context, h.c.f11104f);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.v0.f
        public boolean e(Context context, int i10, Drawable drawable) {
            if (i10 == h.e.C) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                m(layerDrawable.findDrawableByLayerId(R.id.background), a1.c(context, h.a.f11092u), k.f1833b);
                m(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), a1.c(context, h.a.f11092u), k.f1833b);
                m(layerDrawable.findDrawableByLayerId(R.id.progress), a1.c(context, h.a.f11090s), k.f1833b);
                return true;
            }
            if (i10 != h.e.f11144y && i10 != h.e.f11143x && i10 != h.e.f11145z) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m(layerDrawable2.findDrawableByLayerId(R.id.background), a1.b(context, h.a.f11092u), k.f1833b);
            m(layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress), a1.c(context, h.a.f11090s), k.f1833b);
            m(layerDrawable2.findDrawableByLayerId(R.id.progress), a1.c(context, h.a.f11090s), k.f1833b);
            return true;
        }
    }

    public static synchronized k b() {
        try {
            if (f1834c == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f1834c;
    }

    public static synchronized PorterDuffColorFilter e(int i10, PorterDuff.Mode mode) {
        return v0.l(i10, mode);
    }

    public static synchronized void h() {
        if (f1834c == null) {
            k kVar = new k();
            f1834c = kVar;
            kVar.f1835a = v0.h();
            f1834c.f1835a.u(new a());
        }
    }

    static void i(Drawable drawable, c1 c1Var, int[] iArr) {
        v0.w(drawable, c1Var, iArr);
    }

    public synchronized Drawable c(Context context, int i10) {
        return this.f1835a.j(context, i10);
    }

    synchronized Drawable d(Context context, int i10, boolean z10) {
        return this.f1835a.k(context, i10, z10);
    }

    synchronized ColorStateList f(Context context, int i10) {
        return this.f1835a.m(context, i10);
    }

    public synchronized void g(Context context) {
        this.f1835a.s(context);
    }
}
