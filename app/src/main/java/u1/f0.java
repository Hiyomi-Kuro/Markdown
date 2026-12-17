package u1;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import r1.g1;
import r1.h1;
import r1.o1;
import r1.p1;
import r1.r3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f0 implements e {
    public static final b K = new b(null);
    private static final boolean L = !s0.f20106a.a();
    private static final Canvas M;
    private float A;
    private float B;
    private float C;
    private float D;
    private long E;
    private long F;
    private float G;
    private float H;
    private float I;
    private final boolean J;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.compose.ui.graphics.layer.view.a f20047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f20048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final h1 f20049d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t0 f20050e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Resources f20051f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Rect f20052g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Paint f20053h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Picture f20054i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final t1.a f20055j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final h1 f20056k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f20057l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f20058m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f20059n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f20060o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f20061p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f20062q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f20063r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final long f20064s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f20065t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private androidx.compose.ui.graphics.d f20066u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f20067v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f20068w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f20069x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f20070y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f20071z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends Canvas {
        a() {
        }

        @Override // android.graphics.Canvas
        public boolean isHardwareAccelerated() {
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {
        public /* synthetic */ b(m9.k kVar) {
            this();
        }

        private b() {
        }
    }

    static {
        M = Build.VERSION.SDK_INT >= 23 ? new a() : (Canvas) new androidx.compose.ui.graphics.layer.view.b();
    }

    public f0(androidx.compose.ui.graphics.layer.view.a aVar, long j10, h1 h1Var, t1.a aVar2) {
        this.f20047b = aVar;
        this.f20048c = j10;
        this.f20049d = h1Var;
        t0 t0Var = new t0(aVar, h1Var, aVar2);
        this.f20050e = t0Var;
        this.f20051f = aVar.getResources();
        this.f20052g = new Rect();
        boolean z10 = L;
        this.f20054i = z10 ? new Picture() : null;
        this.f20055j = z10 ? new t1.a() : null;
        this.f20056k = z10 ? new h1() : null;
        aVar.addView(t0Var);
        t0Var.setClipBounds(null);
        this.f20059n = f3.t.f10015b.a();
        this.f20061p = true;
        this.f20064s = View.generateViewId();
        this.f20065t = androidx.compose.ui.graphics.c.f2426a.B();
        this.f20067v = u1.b.f19986a.a();
        this.f20068w = 1.0f;
        this.f20070y = q1.e.f16606b.c();
        this.f20071z = 1.0f;
        this.A = 1.0f;
        o1.a aVar3 = o1.f17182b;
        this.E = aVar3.a();
        this.F = aVar3.a();
        this.J = z10;
    }

    private final void R(int i10) {
        t0 t0Var = this.f20050e;
        u1.b.a aVar = u1.b.f19986a;
        boolean z10 = true;
        if (u1.b.e(i10, aVar.c())) {
            this.f20050e.setLayerType(2, this.f20053h);
        } else if (u1.b.e(i10, aVar.b())) {
            this.f20050e.setLayerType(0, this.f20053h);
            z10 = false;
        } else {
            this.f20050e.setLayerType(0, this.f20053h);
        }
        t0Var.setCanUseCompositingLayer$ui_graphics_release(z10);
    }

    private final Paint T() {
        Paint paint = this.f20053h;
        if (paint != null) {
            return paint;
        }
        Paint paint2 = new Paint();
        this.f20053h = paint2;
        return paint2;
    }

    private final void U() {
        try {
            h1 h1Var = this.f20049d;
            Canvas canvas = M;
            Canvas canvasA = h1Var.a().a();
            h1Var.a().v(canvas);
            r1.d0 d0VarA = h1Var.a();
            androidx.compose.ui.graphics.layer.view.a aVar = this.f20047b;
            t0 t0Var = this.f20050e;
            aVar.a(d0VarA, t0Var, t0Var.getDrawingTime());
            h1Var.a().v(canvasA);
        } catch (ClassCastException unused) {
        }
    }

    private final boolean V() {
        return u1.b.e(y(), u1.b.f19986a.c()) || W();
    }

    private final boolean W() {
        return (androidx.compose.ui.graphics.c.E(h(), androidx.compose.ui.graphics.c.f2426a.B()) && c() == null) ? false : true;
    }

    private final void X() {
        Rect rect;
        if (this.f20060o) {
            t0 t0Var = this.f20050e;
            if (!S() || this.f20062q) {
                rect = null;
            } else {
                rect = this.f20052g;
                rect.left = 0;
                rect.top = 0;
                rect.right = this.f20050e.getWidth();
                rect.bottom = this.f20050e.getHeight();
            }
            t0Var.setClipBounds(rect);
        }
    }

    private final void Y() {
        if (V()) {
            R(u1.b.f19986a.c());
        } else {
            R(y());
        }
    }

    @Override // u1.e
    public void A(long j10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.E = j10;
            x0.f20120a.b(this.f20050e, p1.i(j10));
        }
    }

    @Override // u1.e
    public void B(int i10, int i11, long j10) {
        if (f3.t.e(this.f20059n, j10)) {
            int i12 = this.f20057l;
            if (i12 != i10) {
                this.f20050e.offsetLeftAndRight(i10 - i12);
            }
            int i13 = this.f20058m;
            if (i13 != i11) {
                this.f20050e.offsetTopAndBottom(i11 - i13);
            }
        } else {
            if (S()) {
                this.f20060o = true;
            }
            int i14 = (int) (j10 >> 32);
            int i15 = (int) (4294967295L & j10);
            this.f20050e.layout(i10, i11, i10 + i14, i11 + i15);
            this.f20059n = j10;
            if (this.f20069x) {
                this.f20050e.setPivotX(i14 / 2.0f);
                this.f20050e.setPivotY(i15 / 2.0f);
            }
        }
        this.f20057l = i10;
        this.f20058m = i11;
    }

    @Override // u1.e
    public float C() {
        return this.f20050e.getCameraDistance() / this.f20051f.getDisplayMetrics().densityDpi;
    }

    @Override // u1.e
    public float D() {
        return this.B;
    }

    @Override // u1.e
    public void E(boolean z10) {
        boolean z11 = false;
        this.f20063r = z10 && !this.f20062q;
        this.f20060o = true;
        t0 t0Var = this.f20050e;
        if (z10 && this.f20062q) {
            z11 = true;
        }
        t0Var.setClipToOutline(z11);
    }

    @Override // u1.e
    public float F() {
        return this.G;
    }

    @Override // u1.e
    public void G(long j10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.F = j10;
            x0.f20120a.c(this.f20050e, p1.i(j10));
        }
    }

    @Override // u1.e
    public void H(long j10) {
        this.f20070y = j10;
        if ((9223372034707292159L & j10) != 9205357640488583168L) {
            this.f20069x = false;
            this.f20050e.setPivotX(Float.intBitsToFloat((int) (j10 >> 32)));
            this.f20050e.setPivotY(Float.intBitsToFloat((int) (j10 & 4294967295L)));
        } else {
            if (Build.VERSION.SDK_INT >= 28) {
                x0.f20120a.a(this.f20050e);
                return;
            }
            this.f20069x = true;
            this.f20050e.setPivotX(((int) (this.f20059n >> 32)) / 2.0f);
            this.f20050e.setPivotY(((int) (this.f20059n & 4294967295L)) / 2.0f);
        }
    }

    @Override // u1.e
    public float I() {
        return this.A;
    }

    @Override // u1.e
    public long J() {
        return this.E;
    }

    @Override // u1.e
    public void K(f3.e eVar, f3.v vVar, c cVar, l9.l lVar) {
        if (this.f20050e.getParent() == null) {
            this.f20047b.addView(this.f20050e);
        }
        this.f20050e.b(eVar, vVar, cVar, lVar);
        if (this.f20050e.isAttachedToWindow()) {
            this.f20050e.setVisibility(4);
            this.f20050e.setVisibility(0);
            U();
            Picture picture = this.f20054i;
            if (picture != null) {
                long j10 = this.f20059n;
                Canvas canvasBeginRecording = picture.beginRecording((int) (j10 >> 32), (int) (j10 & 4294967295L));
                try {
                    h1 h1Var = this.f20056k;
                    if (h1Var != null) {
                        Canvas canvasA = h1Var.a().a();
                        h1Var.a().v(canvasBeginRecording);
                        r1.d0 d0VarA = h1Var.a();
                        t1.a aVar = this.f20055j;
                        if (aVar != null) {
                            long jC = f3.u.c(this.f20059n);
                            f3.e density = aVar.U0().getDensity();
                            f3.v layoutDirection = aVar.U0().getLayoutDirection();
                            g1 g1VarI = aVar.U0().i();
                            long jC2 = aVar.U0().c();
                            c cVarH = aVar.U0().h();
                            t1.d dVarU0 = aVar.U0();
                            dVarU0.a(eVar);
                            dVarU0.b(vVar);
                            dVarU0.e(d0VarA);
                            dVarU0.g(jC);
                            dVarU0.d(cVar);
                            d0VarA.i();
                            try {
                                lVar.m(aVar);
                                d0VarA.q();
                                t1.d dVarU1 = aVar.U0();
                                dVarU1.a(density);
                                dVarU1.b(layoutDirection);
                                dVarU1.e(g1VarI);
                                dVarU1.g(jC2);
                                dVarU1.d(cVarH);
                            } catch (Throwable th) {
                                d0VarA.q();
                                t1.d dVarU2 = aVar.U0();
                                dVarU2.a(density);
                                dVarU2.b(layoutDirection);
                                dVarU2.e(g1VarI);
                                dVarU2.g(jC2);
                                dVarU2.d(cVarH);
                                throw th;
                            }
                        }
                        h1Var.a().v(canvasA);
                        y8.n0 n0Var = y8.n0.f23721a;
                    }
                    picture.endRecording();
                } catch (Throwable th2) {
                    picture.endRecording();
                    throw th2;
                }
            }
        }
    }

    @Override // u1.e
    public long L() {
        return this.F;
    }

    @Override // u1.e
    public void M(g1 g1Var) {
        X();
        Canvas canvasD = r1.e0.d(g1Var);
        if (canvasD.isHardwareAccelerated()) {
            androidx.compose.ui.graphics.layer.view.a aVar = this.f20047b;
            t0 t0Var = this.f20050e;
            aVar.a(g1Var, t0Var, t0Var.getDrawingTime());
        } else {
            Picture picture = this.f20054i;
            if (picture != null) {
                canvasD.drawPicture(picture);
            }
        }
    }

    @Override // u1.e
    public void N(int i10) {
        this.f20067v = i10;
        Y();
    }

    @Override // u1.e
    public Matrix O() {
        return this.f20050e.getMatrix();
    }

    @Override // u1.e
    public boolean P() {
        return this.J;
    }

    @Override // u1.e
    public float Q() {
        return this.D;
    }

    public boolean S() {
        return this.f20063r || this.f20050e.getClipToOutline();
    }

    @Override // u1.e
    public void a(boolean z10) {
        this.f20061p = z10;
    }

    @Override // u1.e
    public void b(int i10) {
        this.f20065t = i10;
        T().setXfermode(new PorterDuffXfermode(androidx.compose.ui.graphics.a.b(i10)));
        Y();
    }

    @Override // u1.e
    public androidx.compose.ui.graphics.d c() {
        return this.f20066u;
    }

    @Override // u1.e
    public void d(androidx.compose.ui.graphics.d dVar) {
        this.f20066u = dVar;
        T().setColorFilter(dVar != null ? r1.f0.b(dVar) : null);
        Y();
    }

    @Override // u1.e
    public void e(float f10) {
        this.f20068w = f10;
        this.f20050e.setAlpha(f10);
    }

    @Override // u1.e
    public float f() {
        return this.f20068w;
    }

    @Override // u1.e
    public void g(float f10) {
        this.H = f10;
        this.f20050e.setRotationY(f10);
    }

    @Override // u1.e
    public int h() {
        return this.f20065t;
    }

    @Override // u1.e
    public void i(float f10) {
        this.I = f10;
        this.f20050e.setRotation(f10);
    }

    @Override // u1.e
    public void j(float f10) {
        this.C = f10;
        this.f20050e.setTranslationY(f10);
    }

    @Override // u1.e
    public void k(float f10) {
        this.A = f10;
        this.f20050e.setScaleY(f10);
    }

    @Override // u1.e
    public void l(r3 r3Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            z0.f20121a.a(this.f20050e, r3Var);
        }
    }

    @Override // u1.e
    public void m(float f10) {
        this.f20071z = f10;
        this.f20050e.setScaleX(f10);
    }

    @Override // u1.e
    public void n(float f10) {
        this.B = f10;
        this.f20050e.setTranslationX(f10);
    }

    @Override // u1.e
    public r3 o() {
        return null;
    }

    @Override // u1.e
    public void p(float f10) {
        this.f20050e.setCameraDistance(f10 * this.f20051f.getDisplayMetrics().densityDpi);
    }

    @Override // u1.e
    public void q(float f10) {
        this.G = f10;
        this.f20050e.setRotationX(f10);
    }

    @Override // u1.e
    public float r() {
        return this.f20071z;
    }

    @Override // u1.e
    public void s(float f10) {
        this.D = f10;
        this.f20050e.setElevation(f10);
    }

    @Override // u1.e
    public void t() {
        this.f20047b.removeViewInLayout(this.f20050e);
    }

    @Override // u1.e
    public /* synthetic */ boolean u() {
        return d.a(this);
    }

    @Override // u1.e
    public void v(Outline outline, long j10) {
        boolean zC = this.f20050e.c(outline);
        if (S() && outline != null) {
            this.f20050e.setClipToOutline(true);
            if (this.f20063r) {
                this.f20063r = false;
                this.f20060o = true;
            }
        }
        this.f20062q = outline != null;
        if (zC) {
            return;
        }
        this.f20050e.invalidate();
        U();
    }

    @Override // u1.e
    public float w() {
        return this.H;
    }

    @Override // u1.e
    public float x() {
        return this.I;
    }

    @Override // u1.e
    public int y() {
        return this.f20067v;
    }

    @Override // u1.e
    public float z() {
        return this.C;
    }

    public /* synthetic */ f0(androidx.compose.ui.graphics.layer.view.a aVar, long j10, h1 h1Var, t1.a aVar2, int i10, m9.k kVar) {
        this(aVar, j10, (i10 & 4) != 0 ? new h1() : h1Var, (i10 & 8) != 0 ? new t1.a() : aVar2);
    }
}
