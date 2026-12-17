package j;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.SparseArray;
import kotlin.KotlinVersion;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends Drawable implements Drawable.Callback {
    private c A;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private d f12256p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Rect f12257q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Drawable f12258r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Drawable f12259s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f12261u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f12263w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Runnable f12264x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f12265y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f12266z;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f12260t = KotlinVersion.MAX_COMPONENT_VALUE;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f12262v = -1;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a(true);
            b.this.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: j.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class C0227b {
        public static boolean a(Drawable.ConstantState constantState) {
            return constantState.canApplyTheme();
        }

        public static void b(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }

        public static Resources c(Resources.Theme theme) {
            return theme.getResources();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class c implements Drawable.Callback {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private Drawable.Callback f12268p;

        c() {
        }

        public Drawable.Callback a() {
            Drawable.Callback callback = this.f12268p;
            this.f12268p = null;
            return callback;
        }

        public c b(Drawable.Callback callback) {
            this.f12268p = callback;
            return this;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
            Drawable.Callback callback = this.f12268p;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j10);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            Drawable.Callback callback = this.f12268p;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static abstract class d extends Drawable.ConstantState {
        int A;
        int B;
        boolean C;
        ColorFilter D;
        boolean E;
        ColorStateList F;
        PorterDuff.Mode G;
        boolean H;
        boolean I;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b f12269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Resources f12270b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f12271c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f12272d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f12273e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        SparseArray f12274f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Drawable[] f12275g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f12276h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f12277i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f12278j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Rect f12279k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f12280l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f12281m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f12282n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f12283o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        int f12284p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f12285q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f12286r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f12287s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        boolean f12288t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        boolean f12289u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        boolean f12290v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        boolean f12291w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        boolean f12292x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        boolean f12293y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int f12294z;

        d(d dVar, b bVar, Resources resources) {
            this.f12277i = false;
            this.f12280l = false;
            this.f12292x = true;
            this.A = 0;
            this.B = 0;
            this.f12269a = bVar;
            this.f12270b = resources != null ? resources : dVar != null ? dVar.f12270b : null;
            int iF = b.f(resources, dVar != null ? dVar.f12271c : 0);
            this.f12271c = iF;
            if (dVar == null) {
                this.f12275g = new Drawable[10];
                this.f12276h = 0;
                return;
            }
            this.f12272d = dVar.f12272d;
            this.f12273e = dVar.f12273e;
            this.f12290v = true;
            this.f12291w = true;
            this.f12277i = dVar.f12277i;
            this.f12280l = dVar.f12280l;
            this.f12292x = dVar.f12292x;
            this.f12293y = dVar.f12293y;
            this.f12294z = dVar.f12294z;
            this.A = dVar.A;
            this.B = dVar.B;
            this.C = dVar.C;
            this.D = dVar.D;
            this.E = dVar.E;
            this.F = dVar.F;
            this.G = dVar.G;
            this.H = dVar.H;
            this.I = dVar.I;
            if (dVar.f12271c == iF) {
                if (dVar.f12278j) {
                    this.f12279k = dVar.f12279k != null ? new Rect(dVar.f12279k) : null;
                    this.f12278j = true;
                }
                if (dVar.f12281m) {
                    this.f12282n = dVar.f12282n;
                    this.f12283o = dVar.f12283o;
                    this.f12284p = dVar.f12284p;
                    this.f12285q = dVar.f12285q;
                    this.f12281m = true;
                }
            }
            if (dVar.f12286r) {
                this.f12287s = dVar.f12287s;
                this.f12286r = true;
            }
            if (dVar.f12288t) {
                this.f12289u = dVar.f12289u;
                this.f12288t = true;
            }
            Drawable[] drawableArr = dVar.f12275g;
            this.f12275g = new Drawable[drawableArr.length];
            this.f12276h = dVar.f12276h;
            SparseArray sparseArray = dVar.f12274f;
            if (sparseArray != null) {
                this.f12274f = sparseArray.clone();
            } else {
                this.f12274f = new SparseArray(this.f12276h);
            }
            int i10 = this.f12276h;
            for (int i11 = 0; i11 < i10; i11++) {
                Drawable drawable = drawableArr[i11];
                if (drawable != null) {
                    Drawable.ConstantState constantState = drawable.getConstantState();
                    if (constantState != null) {
                        this.f12274f.put(i11, constantState);
                    } else {
                        this.f12275g[i11] = drawableArr[i11];
                    }
                }
            }
        }

        private void e() {
            SparseArray sparseArray = this.f12274f;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i10 = 0; i10 < size; i10++) {
                    this.f12275g[this.f12274f.keyAt(i10)] = s(((Drawable.ConstantState) this.f12274f.valueAt(i10)).newDrawable(this.f12270b));
                }
                this.f12274f = null;
            }
        }

        private Drawable s(Drawable drawable) {
            if (Build.VERSION.SDK_INT >= 23) {
                v3.a.m(drawable, this.f12294z);
            }
            Drawable drawableMutate = drawable.mutate();
            drawableMutate.setCallback(this.f12269a);
            return drawableMutate;
        }

        public final int a(Drawable drawable) {
            int i10 = this.f12276h;
            if (i10 >= this.f12275g.length) {
                o(i10, i10 + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f12269a);
            this.f12275g[i10] = drawable;
            this.f12276h++;
            this.f12273e = drawable.getChangingConfigurations() | this.f12273e;
            p();
            this.f12279k = null;
            this.f12278j = false;
            this.f12281m = false;
            this.f12290v = false;
            return i10;
        }

        final void b(Resources.Theme theme) {
            if (theme != null) {
                e();
                int i10 = this.f12276h;
                Drawable[] drawableArr = this.f12275g;
                for (int i11 = 0; i11 < i10; i11++) {
                    Drawable drawable = drawableArr[i11];
                    if (drawable != null && v3.a.b(drawable)) {
                        v3.a.a(drawableArr[i11], theme);
                        this.f12273e |= drawableArr[i11].getChangingConfigurations();
                    }
                }
                y(C0227b.c(theme));
            }
        }

        public boolean c() {
            if (this.f12290v) {
                return this.f12291w;
            }
            e();
            this.f12290v = true;
            int i10 = this.f12276h;
            Drawable[] drawableArr = this.f12275g;
            for (int i11 = 0; i11 < i10; i11++) {
                if (drawableArr[i11].getConstantState() == null) {
                    this.f12291w = false;
                    return false;
                }
            }
            this.f12291w = true;
            return true;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            int i10 = this.f12276h;
            Drawable[] drawableArr = this.f12275g;
            for (int i11 = 0; i11 < i10; i11++) {
                Drawable drawable = drawableArr[i11];
                if (drawable == null) {
                    Drawable.ConstantState constantState = (Drawable.ConstantState) this.f12274f.get(i11);
                    if (constantState != null && C0227b.a(constantState)) {
                        return true;
                    }
                } else if (v3.a.b(drawable)) {
                    return true;
                }
            }
            return false;
        }

        protected void d() {
            this.f12281m = true;
            e();
            int i10 = this.f12276h;
            Drawable[] drawableArr = this.f12275g;
            this.f12283o = -1;
            this.f12282n = -1;
            this.f12285q = 0;
            this.f12284p = 0;
            for (int i11 = 0; i11 < i10; i11++) {
                Drawable drawable = drawableArr[i11];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f12282n) {
                    this.f12282n = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.f12283o) {
                    this.f12283o = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f12284p) {
                    this.f12284p = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f12285q) {
                    this.f12285q = minimumHeight;
                }
            }
        }

        final int f() {
            return this.f12275g.length;
        }

        public final Drawable g(int i10) {
            int iIndexOfKey;
            Drawable drawable = this.f12275g[i10];
            if (drawable != null) {
                return drawable;
            }
            SparseArray sparseArray = this.f12274f;
            if (sparseArray == null || (iIndexOfKey = sparseArray.indexOfKey(i10)) < 0) {
                return null;
            }
            Drawable drawableS = s(((Drawable.ConstantState) this.f12274f.valueAt(iIndexOfKey)).newDrawable(this.f12270b));
            this.f12275g[i10] = drawableS;
            this.f12274f.removeAt(iIndexOfKey);
            if (this.f12274f.size() == 0) {
                this.f12274f = null;
            }
            return drawableS;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f12272d | this.f12273e;
        }

        public final int h() {
            return this.f12276h;
        }

        public final int i() {
            if (!this.f12281m) {
                d();
            }
            return this.f12283o;
        }

        public final int j() {
            if (!this.f12281m) {
                d();
            }
            return this.f12285q;
        }

        public final int k() {
            if (!this.f12281m) {
                d();
            }
            return this.f12284p;
        }

        public final Rect l() {
            Rect rect = null;
            if (this.f12277i) {
                return null;
            }
            Rect rect2 = this.f12279k;
            if (rect2 != null || this.f12278j) {
                return rect2;
            }
            e();
            Rect rect3 = new Rect();
            int i10 = this.f12276h;
            Drawable[] drawableArr = this.f12275g;
            for (int i11 = 0; i11 < i10; i11++) {
                if (drawableArr[i11].getPadding(rect3)) {
                    if (rect == null) {
                        rect = new Rect(0, 0, 0, 0);
                    }
                    int i12 = rect3.left;
                    if (i12 > rect.left) {
                        rect.left = i12;
                    }
                    int i13 = rect3.top;
                    if (i13 > rect.top) {
                        rect.top = i13;
                    }
                    int i14 = rect3.right;
                    if (i14 > rect.right) {
                        rect.right = i14;
                    }
                    int i15 = rect3.bottom;
                    if (i15 > rect.bottom) {
                        rect.bottom = i15;
                    }
                }
            }
            this.f12278j = true;
            this.f12279k = rect;
            return rect;
        }

        public final int m() {
            if (!this.f12281m) {
                d();
            }
            return this.f12282n;
        }

        public final int n() {
            if (this.f12286r) {
                return this.f12287s;
            }
            e();
            int i10 = this.f12276h;
            Drawable[] drawableArr = this.f12275g;
            int opacity = i10 > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i11 = 1; i11 < i10; i11++) {
                opacity = Drawable.resolveOpacity(opacity, drawableArr[i11].getOpacity());
            }
            this.f12287s = opacity;
            this.f12286r = true;
            return opacity;
        }

        public void o(int i10, int i11) {
            Drawable[] drawableArr = new Drawable[i11];
            Drawable[] drawableArr2 = this.f12275g;
            if (drawableArr2 != null) {
                System.arraycopy(drawableArr2, 0, drawableArr, 0, i10);
            }
            this.f12275g = drawableArr;
        }

        void p() {
            this.f12286r = false;
            this.f12288t = false;
        }

        public final boolean q() {
            return this.f12280l;
        }

        abstract void r();

        public final void t(boolean z10) {
            this.f12280l = z10;
        }

        public final void u(int i10) {
            this.A = i10;
        }

        public final void v(int i10) {
            this.B = i10;
        }

        final boolean w(int i10, int i11) {
            int i12 = this.f12276h;
            Drawable[] drawableArr = this.f12275g;
            boolean z10 = false;
            for (int i13 = 0; i13 < i12; i13++) {
                Drawable drawable = drawableArr[i13];
                if (drawable != null) {
                    boolean zM = Build.VERSION.SDK_INT >= 23 ? v3.a.m(drawable, i10) : false;
                    if (i13 == i11) {
                        z10 = zM;
                    }
                }
            }
            this.f12294z = i10;
            return z10;
        }

        public final void x(boolean z10) {
            this.f12277i = z10;
        }

        final void y(Resources resources) {
            if (resources != null) {
                this.f12270b = resources;
                int iF = b.f(resources, this.f12271c);
                int i10 = this.f12271c;
                this.f12271c = iF;
                if (i10 != iF) {
                    this.f12281m = false;
                    this.f12278j = false;
                }
            }
        }
    }

    private void d(Drawable drawable) {
        if (this.A == null) {
            this.A = new c();
        }
        drawable.setCallback(this.A.b(drawable.getCallback()));
        try {
            if (this.f12256p.A <= 0 && this.f12261u) {
                drawable.setAlpha(this.f12260t);
            }
            d dVar = this.f12256p;
            if (dVar.E) {
                drawable.setColorFilter(dVar.D);
            } else {
                if (dVar.H) {
                    v3.a.o(drawable, dVar.F);
                }
                d dVar2 = this.f12256p;
                if (dVar2.I) {
                    v3.a.p(drawable, dVar2.G);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f12256p.f12292x);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            if (Build.VERSION.SDK_INT >= 23) {
                v3.a.m(drawable, v3.a.f(this));
            }
            v3.a.j(drawable, this.f12256p.C);
            Rect rect = this.f12257q;
            if (rect != null) {
                v3.a.l(drawable, rect.left, rect.top, rect.right, rect.bottom);
            }
        } finally {
            drawable.setCallback(this.A.a());
        }
    }

    private boolean e() {
        return isAutoMirrored() && v3.a.f(this) == 1;
    }

    static int f(Resources resources, int i10) {
        if (resources != null) {
            i10 = resources.getDisplayMetrics().densityDpi;
        }
        if (i10 == 0) {
            return 160;
        }
        return i10;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    /* JADX WARN: Code duplicated, block: B:19:0x0052  */
    /* JADX WARN: Code duplicated, block: B:20:0x0065  */
    /* JADX WARN: Code duplicated, block: B:23:0x006a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:26:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    void a(boolean z10) {
        boolean z11 = false;
        Drawable drawable;
        long j10;
        boolean z12 = true;
        this.f12261u = true;
        long jUptimeMillis = SystemClock.uptimeMillis();
        Drawable drawable2 = this.f12258r;
        if (drawable2 != null) {
            long j11 = this.f12265y;
            if (j11 != 0) {
                if (j11 <= jUptimeMillis) {
                    drawable2.setAlpha(this.f12260t);
                    this.f12265y = 0L;
                } else {
                    drawable2.setAlpha(((255 - (((int) ((j11 - jUptimeMillis) * 255)) / this.f12256p.A)) * this.f12260t) / KotlinVersion.MAX_COMPONENT_VALUE);
                    z11 = true;
                }
            }
            drawable = this.f12259s;
            if (drawable != null) {
                j10 = this.f12266z;
                if (j10 == 0) {
                    if (j10 <= jUptimeMillis) {
                        drawable.setVisible(false, false);
                        this.f12259s = null;
                        this.f12266z = 0L;
                    } else {
                        drawable.setAlpha(((((int) ((j10 - jUptimeMillis) * 255)) / this.f12256p.B) * this.f12260t) / KotlinVersion.MAX_COMPONENT_VALUE);
                    }
                }
                if (z10 || !z12) {
                }
                scheduleSelf(this.f12264x, jUptimeMillis + 16);
                return;
            }
            this.f12266z = 0L;
            z12 = z11;
            if (z10) {
            }
        }
        this.f12265y = 0L;
        z11 = false;
        drawable = this.f12259s;
        if (drawable != null) {
            j10 = this.f12266z;
            if (j10 == 0) {
                if (j10 <= jUptimeMillis) {
                    drawable.setVisible(false, false);
                    this.f12259s = null;
                    this.f12266z = 0L;
                } else {
                    drawable.setAlpha(((((int) ((j10 - jUptimeMillis) * 255)) / this.f12256p.B) * this.f12260t) / KotlinVersion.MAX_COMPONENT_VALUE);
                }
            }
            if (z10) {
            }
        }
        this.f12266z = 0L;
        z12 = z11;
        if (z10) {
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        this.f12256p.b(theme);
    }

    abstract d b();

    int c() {
        return this.f12262v;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return this.f12256p.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f12258r;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f12259s;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    boolean g(int i10) {
        if (i10 == this.f12262v) {
            return false;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (this.f12256p.B > 0) {
            Drawable drawable = this.f12259s;
            if (drawable != null) {
                drawable.setVisible(false, false);
            }
            Drawable drawable2 = this.f12258r;
            if (drawable2 != null) {
                this.f12259s = drawable2;
                this.f12266z = ((long) this.f12256p.B) + jUptimeMillis;
            } else {
                this.f12259s = null;
                this.f12266z = 0L;
            }
        } else {
            Drawable drawable3 = this.f12258r;
            if (drawable3 != null) {
                drawable3.setVisible(false, false);
            }
        }
        if (i10 >= 0) {
            d dVar = this.f12256p;
            if (i10 < dVar.f12276h) {
                Drawable drawableG = dVar.g(i10);
                this.f12258r = drawableG;
                this.f12262v = i10;
                if (drawableG != null) {
                    int i11 = this.f12256p.A;
                    if (i11 > 0) {
                        this.f12265y = jUptimeMillis + ((long) i11);
                    }
                    d(drawableG);
                }
            } else {
                this.f12258r = null;
                this.f12262v = -1;
            }
        } else {
            this.f12258r = null;
            this.f12262v = -1;
        }
        if (this.f12265y != 0 || this.f12266z != 0) {
            Runnable runnable = this.f12264x;
            if (runnable == null) {
                this.f12264x = new a();
            } else {
                unscheduleSelf(runnable);
            }
            a(true);
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f12260t;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f12256p.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (!this.f12256p.c()) {
            return null;
        }
        this.f12256p.f12272d = getChangingConfigurations();
        return this.f12256p;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f12258r;
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f12257q;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f12256p.q()) {
            return this.f12256p.i();
        }
        Drawable drawable = this.f12258r;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f12256p.q()) {
            return this.f12256p.m();
        }
        Drawable drawable = this.f12258r;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.f12256p.q()) {
            return this.f12256p.j();
        }
        Drawable drawable = this.f12258r;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.f12256p.q()) {
            return this.f12256p.k();
        }
        Drawable drawable = this.f12258r;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f12258r;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.f12256p.n();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Drawable drawable = this.f12258r;
        if (drawable != null) {
            C0227b.b(drawable, outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        boolean padding;
        Rect rectL = this.f12256p.l();
        if (rectL != null) {
            rect.set(rectL);
            padding = (rectL.right | ((rectL.left | rectL.top) | rectL.bottom)) != 0;
        } else {
            Drawable drawable = this.f12258r;
            padding = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (e()) {
            int i10 = rect.left;
            rect.left = rect.right;
            rect.right = i10;
        }
        return padding;
    }

    void h(d dVar) {
        this.f12256p = dVar;
        int i10 = this.f12262v;
        if (i10 >= 0) {
            Drawable drawableG = dVar.g(i10);
            this.f12258r = drawableG;
            if (drawableG != null) {
                d(drawableG);
            }
        }
        this.f12259s = null;
    }

    final void i(Resources resources) {
        this.f12256p.y(resources);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        d dVar = this.f12256p;
        if (dVar != null) {
            dVar.p();
        }
        if (drawable != this.f12258r || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f12256p.C;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z10;
        Drawable drawable = this.f12259s;
        boolean z11 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f12259s = null;
            z10 = true;
        } else {
            z10 = false;
        }
        Drawable drawable2 = this.f12258r;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f12261u) {
                this.f12258r.setAlpha(this.f12260t);
            }
        }
        if (this.f12266z != 0) {
            this.f12266z = 0L;
            z10 = true;
        }
        if (this.f12265y != 0) {
            this.f12265y = 0L;
        } else {
            z11 = z10;
        }
        if (z11) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f12263w && super.mutate() == this) {
            d dVarB = b();
            dVarB.r();
            h(dVarB);
            this.f12263w = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f12259s;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f12258r;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i10) {
        return this.f12256p.w(i10, c());
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        Drawable drawable = this.f12259s;
        if (drawable != null) {
            return drawable.setLevel(i10);
        }
        Drawable drawable2 = this.f12258r;
        if (drawable2 != null) {
            return drawable2.setLevel(i10);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        if (drawable != this.f12258r || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.f12261u && this.f12260t == i10) {
            return;
        }
        this.f12261u = true;
        this.f12260t = i10;
        Drawable drawable = this.f12258r;
        if (drawable != null) {
            if (this.f12265y == 0) {
                drawable.setAlpha(i10);
            } else {
                a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z10) {
        d dVar = this.f12256p;
        if (dVar.C != z10) {
            dVar.C = z10;
            Drawable drawable = this.f12258r;
            if (drawable != null) {
                v3.a.j(drawable, z10);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        d dVar = this.f12256p;
        dVar.E = true;
        if (dVar.D != colorFilter) {
            dVar.D = colorFilter;
            Drawable drawable = this.f12258r;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z10) {
        d dVar = this.f12256p;
        if (dVar.f12292x != z10) {
            dVar.f12292x = z10;
            Drawable drawable = this.f12258r;
            if (drawable != null) {
                drawable.setDither(z10);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f10, float f11) {
        Drawable drawable = this.f12258r;
        if (drawable != null) {
            v3.a.k(drawable, f10, f11);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i10, int i11, int i12, int i13) {
        Rect rect = this.f12257q;
        if (rect == null) {
            this.f12257q = new Rect(i10, i11, i12, i13);
        } else {
            rect.set(i10, i11, i12, i13);
        }
        Drawable drawable = this.f12258r;
        if (drawable != null) {
            v3.a.l(drawable, i10, i11, i12, i13);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        d dVar = this.f12256p;
        dVar.H = true;
        if (dVar.F != colorStateList) {
            dVar.F = colorStateList;
            v3.a.o(this.f12258r, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        d dVar = this.f12256p;
        dVar.I = true;
        if (dVar.G != mode) {
            dVar.G = mode;
            v3.a.p(this.f12258r, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        Drawable drawable = this.f12259s;
        if (drawable != null) {
            drawable.setVisible(z10, z11);
        }
        Drawable drawable2 = this.f12258r;
        if (drawable2 != null) {
            drawable2.setVisible(z10, z11);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable != this.f12258r || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }
}
