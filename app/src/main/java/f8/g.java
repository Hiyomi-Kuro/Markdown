package f8;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import java.util.BitSet;
import kotlin.KotlinVersion;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class g extends Drawable implements v3.b, n {
    private static final String M = "g";
    private static final Paint N;
    private final Region A;
    private k B;
    private final Paint C;
    private final Paint D;
    private final e8.a E;
    private final l.b F;
    private final l G;
    private PorterDuffColorFilter H;
    private PorterDuffColorFilter I;
    private int J;
    private final RectF K;
    private boolean L;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private c f10211p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final m.g[] f10212q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final m.g[] f10213r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final BitSet f10214s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f10215t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Matrix f10216u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Path f10217v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Path f10218w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final RectF f10219x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final RectF f10220y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Region f10221z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements l.b {
        a() {
        }

        @Override // f8.l.b
        public void a(m mVar, Matrix matrix, int i10) {
            g.this.f10214s.set(i10, mVar.e());
            g.this.f10212q[i10] = mVar.f(matrix);
        }

        @Override // f8.l.b
        public void b(m mVar, Matrix matrix, int i10) {
            g.this.f10214s.set(i10 + 4, mVar.e());
            g.this.f10213r[i10] = mVar.f(matrix);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements k.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f10223a;

        b(float f10) {
            this.f10223a = f10;
        }

        @Override // f8.k.c
        public f8.c a(f8.c cVar) {
            return cVar instanceof i ? cVar : new f8.b(this.f10223a, cVar);
        }
    }

    static {
        Paint paint = new Paint(1);
        N = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public g() {
        this(new k());
    }

    private float A() {
        if (G()) {
            return this.D.getStrokeWidth() / 2.0f;
        }
        return 0.0f;
    }

    private boolean E() {
        c cVar = this.f10211p;
        int i10 = cVar.f10241q;
        if (i10 == 1 || cVar.f10242r <= 0) {
            return false;
        }
        return i10 == 2 || O();
    }

    private boolean F() {
        Paint.Style style = this.f10211p.f10246v;
        return style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL;
    }

    private boolean G() {
        Paint.Style style = this.f10211p.f10246v;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.D.getStrokeWidth() > 0.0f;
    }

    private void I() {
        super.invalidateSelf();
    }

    private void L(Canvas canvas) {
        if (E()) {
            canvas.save();
            N(canvas);
            if (!this.L) {
                n(canvas);
                canvas.restore();
                return;
            }
            int iWidth = (int) (this.K.width() - getBounds().width());
            int iHeight = (int) (this.K.height() - getBounds().height());
            if (iWidth < 0 || iHeight < 0) {
                throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((int) this.K.width()) + (this.f10211p.f10242r * 2) + iWidth, ((int) this.K.height()) + (this.f10211p.f10242r * 2) + iHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap);
            float f10 = (getBounds().left - this.f10211p.f10242r) - iWidth;
            float f11 = (getBounds().top - this.f10211p.f10242r) - iHeight;
            canvas2.translate(-f10, -f11);
            n(canvas2);
            canvas.drawBitmap(bitmapCreateBitmap, f10, f11, (Paint) null);
            bitmapCreateBitmap.recycle();
            canvas.restore();
        }
    }

    private static int M(int i10, int i11) {
        return (i10 * (i11 + (i11 >>> 7))) >>> 8;
    }

    private void N(Canvas canvas) {
        canvas.translate(x(), y());
    }

    private boolean Z(int[] states) {
        boolean changed = false;
        if (this.f10211p.f10228d != null) {
            int oldColor = this.C.getColor();
            int newColor = this.f10211p.f10228d.getColorForState(states, oldColor);
            if (oldColor != newColor) {
                this.C.setColor(newColor);
                changed = true;
            }
        }
        if (this.f10211p.f10229e != null) {
            int oldColor = this.D.getColor();
            int newColor = this.f10211p.f10229e.getColorForState(states, oldColor);
            if (oldColor != newColor) {
                this.D.setColor(newColor);
                return true;
            }
        }
        return changed;
    }

    private boolean a0() {
        PorterDuffColorFilter porterDuffColorFilter = this.H;
        PorterDuffColorFilter porterDuffColorFilter2 = this.I;
        c cVar = this.f10211p;
        this.H = k(cVar.f10231g, cVar.f10232h, this.C, true);
        c cVar2 = this.f10211p;
        this.I = k(cVar2.f10230f, cVar2.f10232h, this.D, false);
        c cVar3 = this.f10211p;
        if (cVar3.f10245u) {
            this.E.d(cVar3.f10231g.getColorForState(getState(), 0));
        }
        return (e4.c.a(porterDuffColorFilter, this.H) && e4.c.a(porterDuffColorFilter2, this.I)) ? false : true;
    }

    private void b0() {
        float fD = D();
        this.f10211p.f10242r = (int) Math.ceil(0.75f * fD);
        this.f10211p.f10243s = (int) Math.ceil(fD * 0.25f);
        a0();
        I();
    }

    private PorterDuffColorFilter f(Paint paint, boolean z10) {
        if (!z10) {
            return null;
        }
        int color = paint.getColor();
        int iL = l(color);
        this.J = iL;
        if (iL != color) {
            return new PorterDuffColorFilter(iL, PorterDuff.Mode.SRC_IN);
        }
        return null;
    }

    private void g(RectF rectF, Path path) {
        h(rectF, path);
        if (this.f10211p.f10234j != 1.0f) {
            this.f10216u.reset();
            Matrix matrix = this.f10216u;
            float f10 = this.f10211p.f10234j;
            matrix.setScale(f10, f10, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(this.f10216u);
        }
        path.computeBounds(this.K, true);
    }

    private void i() {
        k kVarY = z().y(new b(-A()));
        this.B = kVarY;
        this.G.d(kVarY, this.f10211p.f10235k, t(), this.f10218w);
    }

    private PorterDuffColorFilter j(ColorStateList colorStateList, PorterDuff.Mode mode, boolean z10) {
        int colorForState = colorStateList.getColorForState(getState(), 0);
        if (z10) {
            colorForState = l(colorForState);
        }
        this.J = colorForState;
        return new PorterDuffColorFilter(colorForState, mode);
    }

    private PorterDuffColorFilter k(ColorStateList colorStateList, PorterDuff.Mode mode, Paint paint, boolean z10) {
        return (colorStateList == null || mode == null) ? f(paint, z10) : j(colorStateList, mode, z10);
    }

    public static g m(Context context, float f10) {
        int iC = u7.a.c(context, p7.a.f16172k, g.class.getSimpleName());
        g gVar = new g();
        gVar.H(context);
        gVar.R(ColorStateList.valueOf(iC));
        gVar.Q(f10);
        return gVar;
    }

    private void n(Canvas canvas) {
        if (this.f10214s.cardinality() > 0) {
            Log.w(M, "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        if (this.f10211p.f10243s != 0) {
            canvas.drawPath(this.f10217v, this.E.c());
        }
        for (int i10 = 0; i10 < 4; i10++) {
            this.f10212q[i10].b(this.E, this.f10211p.f10242r, canvas);
            this.f10213r[i10].b(this.E, this.f10211p.f10242r, canvas);
        }
        if (this.L) {
            int iX = x();
            int iY = y();
            canvas.translate(-iX, -iY);
            canvas.drawPath(this.f10217v, N);
            canvas.translate(iX, iY);
        }
    }

    private void o(Canvas canvas) {
        q(canvas, this.C, this.f10217v, this.f10211p.f10225a, s());
    }

    private void q(Canvas canvas, Paint paint, Path path, k kVar, RectF rectF) {
        if (!kVar.u(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = kVar.t().a(rectF) * this.f10211p.f10235k;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    private RectF t() {
        this.f10220y.set(s());
        float fA = A();
        this.f10220y.inset(fA, fA);
        return this.f10220y;
    }

    public float B() {
        return this.f10211p.f10225a.r().a(s());
    }

    public float C() {
        return this.f10211p.f10240p;
    }

    public float D() {
        return u() + C();
    }

    public void H(Context context) {
        this.f10211p.f10226b = new x7.a(context);
        b0();
    }

    public boolean J() {
        x7.a aVar = this.f10211p.f10226b;
        return aVar != null && aVar.d();
    }

    public boolean K() {
        return this.f10211p.f10225a.u(s());
    }

    public boolean O() {
        return (K() || this.f10217v.isConvex() || Build.VERSION.SDK_INT >= 29) ? false : true;
    }

    public void P(f8.c cVar) {
        setShapeAppearanceModel(this.f10211p.f10225a.x(cVar));
    }

    public void Q(float f10) {
        c cVar = this.f10211p;
        if (cVar.f10239o != f10) {
            cVar.f10239o = f10;
            b0();
        }
    }

    public void R(ColorStateList colorStateList) {
        c cVar = this.f10211p;
        if (cVar.f10228d != colorStateList) {
            cVar.f10228d = colorStateList;
            onStateChange(getState());
        }
    }

    public void S(float f10) {
        c cVar = this.f10211p;
        if (cVar.f10235k != f10) {
            cVar.f10235k = f10;
            this.f10215t = true;
            invalidateSelf();
        }
    }

    public void T(int i10, int i11, int i12, int i13) {
        c cVar = this.f10211p;
        if (cVar.f10233i == null) {
            cVar.f10233i = new Rect();
        }
        this.f10211p.f10233i.set(i10, i11, i12, i13);
        invalidateSelf();
    }

    public void U(float f10) {
        c cVar = this.f10211p;
        if (cVar.f10238n != f10) {
            cVar.f10238n = f10;
            b0();
        }
    }

    public void V(float f10, int i10) {
        Y(f10);
        X(ColorStateList.valueOf(i10));
    }

    public void W(float f10, ColorStateList colorStateList) {
        Y(f10);
        X(colorStateList);
    }

    public void X(ColorStateList colorStateList) {
        c cVar = this.f10211p;
        if (cVar.f10229e != colorStateList) {
            cVar.f10229e = colorStateList;
            onStateChange(getState());
        }
    }

    public void Y(float f10) {
        this.f10211p.f10236l = f10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.C.setColorFilter(this.H);
        int alpha = this.C.getAlpha();
        this.C.setAlpha(M(alpha, this.f10211p.f10237m));
        this.D.setColorFilter(this.I);
        this.D.setStrokeWidth(this.f10211p.f10236l);
        int alpha2 = this.D.getAlpha();
        this.D.setAlpha(M(alpha2, this.f10211p.f10237m));
        if (this.f10215t) {
            i();
            g(s(), this.f10217v);
            this.f10215t = false;
        }
        L(canvas);
        if (F()) {
            o(canvas);
        }
        if (G()) {
            r(canvas);
        }
        this.C.setAlpha(alpha);
        this.D.setAlpha(alpha2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f10211p.f10237m;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f10211p;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.f10211p.f10241q == 2) {
            return;
        }
        if (K()) {
            outline.setRoundRect(getBounds(), B() * this.f10211p.f10235k);
        } else {
            g(s(), this.f10217v);
            w7.c.e(outline, this.f10217v);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        Rect rect2 = this.f10211p.f10233i;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        this.f10221z.set(getBounds());
        g(s(), this.f10217v);
        this.A.setPath(this.f10217v, this.f10221z);
        this.f10221z.op(this.A, Region.Op.DIFFERENCE);
        return this.f10221z;
    }

    protected final void h(RectF rectF, Path path) {
        l lVar = this.G;
        c cVar = this.f10211p;
        lVar.e(cVar.f10225a, cVar.f10235k, rectF, this.F, path);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        this.f10215t = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f10211p.f10231g;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f10211p.f10230f;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f10211p.f10229e;
        if (colorStateList3 != null && colorStateList3.isStateful()) {
            return true;
        }
        ColorStateList colorStateList4 = this.f10211p.f10228d;
        return colorStateList4 != null && colorStateList4.isStateful();
    }

    protected int l(int i10) {
        float fD = D() + w();
        x7.a aVar = this.f10211p.f10226b;
        return aVar != null ? aVar.c(i10, fD) : i10;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f10211p = new c(this.f10211p);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.f10215t = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.i.b
    protected boolean onStateChange(int[] iArr) {
        boolean z10 = Z(iArr) || a0();
        if (z10) {
            invalidateSelf();
        }
        return z10;
    }

    protected void p(Canvas canvas, Paint paint, Path path, RectF rectF) {
        q(canvas, paint, path, this.f10211p.f10225a, rectF);
    }

    protected void r(Canvas canvas) {
        q(canvas, this.D, this.f10218w, this.B, t());
    }

    protected RectF s() {
        this.f10219x.set(getBounds());
        return this.f10219x;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        c cVar = this.f10211p;
        if (cVar.f10237m != i10) {
            cVar.f10237m = i10;
            I();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f10211p.f10227c = colorFilter;
        I();
    }

    @Override // f8.n
    public void setShapeAppearanceModel(k kVar) {
        this.f10211p.f10225a = kVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f10211p.f10231g = colorStateList;
        a0();
        I();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        c cVar = this.f10211p;
        if (cVar.f10232h != mode) {
            cVar.f10232h = mode;
            a0();
            I();
        }
    }

    public float u() {
        return this.f10211p.f10239o;
    }

    public ColorStateList v() {
        return this.f10211p.f10228d;
    }

    public float w() {
        return this.f10211p.f10238n;
    }

    public int x() {
        c cVar = this.f10211p;
        return (int) (((double) cVar.f10243s) * Math.sin(Math.toRadians(cVar.f10244t)));
    }

    public int y() {
        c cVar = this.f10211p;
        return (int) (((double) cVar.f10243s) * Math.cos(Math.toRadians(cVar.f10244t)));
    }

    public k z() {
        return this.f10211p.f10225a;
    }

    public g(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(k.e(context, attributeSet, i10, i11).m());
    }

    public g(k kVar) {
        this(new c(kVar, null));
    }

    protected g(c cVar) {
        l lVar;
        this.f10212q = new m.g[4];
        this.f10213r = new m.g[4];
        this.f10214s = new BitSet(8);
        this.f10216u = new Matrix();
        this.f10217v = new Path();
        this.f10218w = new Path();
        this.f10219x = new RectF();
        this.f10220y = new RectF();
        this.f10221z = new Region();
        this.A = new Region();
        Paint paint = new Paint(1);
        this.C = paint;
        Paint paint2 = new Paint(1);
        this.D = paint2;
        this.E = new e8.a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            lVar = l.k();
        } else {
            lVar = new l();
        }
        this.G = lVar;
        this.K = new RectF();
        this.L = true;
        this.f10211p = cVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        a0();
        Z(getState());
        this.F = new a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        k f10225a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        x7.a f10226b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        ColorFilter f10227c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        ColorStateList f10228d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        ColorStateList f10229e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        ColorStateList f10230f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        ColorStateList f10231g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        PorterDuff.Mode f10232h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Rect f10233i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        float f10234j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        float f10235k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        float f10236l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f10237m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        float f10238n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        float f10239o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        float f10240p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        int f10241q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f10242r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f10243s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f10244t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        boolean f10245u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Paint.Style f10246v;

        public c(k kVar, x7.a aVar) {
            this.f10228d = null;
            this.f10229e = null;
            this.f10230f = null;
            this.f10231g = null;
            this.f10232h = PorterDuff.Mode.SRC_IN;
            this.f10233i = null;
            this.f10234j = 1.0f;
            this.f10235k = 1.0f;
            this.f10237m = KotlinVersion.MAX_COMPONENT_VALUE;
            this.f10238n = 0.0f;
            this.f10239o = 0.0f;
            this.f10240p = 0.0f;
            this.f10241q = 0;
            this.f10242r = 0;
            this.f10243s = 0;
            this.f10244t = 0;
            this.f10245u = false;
            this.f10246v = Paint.Style.FILL_AND_STROKE;
            this.f10225a = kVar;
            this.f10226b = aVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            g gVar = new g(this);
            gVar.f10215t = true;
            return gVar;
        }

        public c(c cVar) {
            this.f10228d = null;
            this.f10229e = null;
            this.f10230f = null;
            this.f10231g = null;
            this.f10232h = PorterDuff.Mode.SRC_IN;
            this.f10233i = null;
            this.f10234j = 1.0f;
            this.f10235k = 1.0f;
            this.f10237m = KotlinVersion.MAX_COMPONENT_VALUE;
            this.f10238n = 0.0f;
            this.f10239o = 0.0f;
            this.f10240p = 0.0f;
            this.f10241q = 0;
            this.f10242r = 0;
            this.f10243s = 0;
            this.f10244t = 0;
            this.f10245u = false;
            this.f10246v = Paint.Style.FILL_AND_STROKE;
            this.f10225a = cVar.f10225a;
            this.f10226b = cVar.f10226b;
            this.f10236l = cVar.f10236l;
            this.f10227c = cVar.f10227c;
            this.f10228d = cVar.f10228d;
            this.f10229e = cVar.f10229e;
            this.f10232h = cVar.f10232h;
            this.f10231g = cVar.f10231g;
            this.f10237m = cVar.f10237m;
            this.f10234j = cVar.f10234j;
            this.f10243s = cVar.f10243s;
            this.f10241q = cVar.f10241q;
            this.f10245u = cVar.f10245u;
            this.f10235k = cVar.f10235k;
            this.f10238n = cVar.f10238n;
            this.f10239o = cVar.f10239o;
            this.f10240p = cVar.f10240p;
            this.f10242r = cVar.f10242r;
            this.f10244t = cVar.f10244t;
            this.f10230f = cVar.f10230f;
            this.f10246v = cVar.f10246v;
            if (cVar.f10233i != null) {
                this.f10233i = new Rect(cVar.f10233i);
            }
        }
    }
}
