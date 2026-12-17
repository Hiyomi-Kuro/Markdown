package u1;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import r1.g1;
import r1.h1;
import r1.o1;
import r1.p1;
import r1.r3;
import u.__NativeAlias_j2_51e698;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e0 implements e {
    private boolean A;
    private int B;
    private boolean C;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f20022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h1 f20023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t1.a f20024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RenderNode f20025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f20026f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Paint f20027g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Matrix f20028h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f20029i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f20030j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f20031k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private androidx.compose.ui.graphics.d f20032l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f20033m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f20034n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f20035o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f20036p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f20037q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f20038r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f20039s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f20040t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f20041u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f20042v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f20043w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f20044x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f20045y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f20046z;

    public e0(long j10, h1 h1Var, t1.a aVar) {
        this.f20022b = j10;
        this.f20023c = h1Var;
        this.f20024d = aVar;
        RenderNode renderNodeA = __NativeAlias_j2_51e698.a("graphicsLayer");
        this.f20025e = renderNodeA;
        this.f20026f = q1.k.f16627b.b();
        renderNodeA.setClipToBounds(false);
        b.a aVar2 = b.f19986a;
        S(renderNodeA, aVar2.a());
        this.f20030j = 1.0f;
        this.f20031k = androidx.compose.ui.graphics.c.f2426a.B();
        this.f20033m = q1.e.f16606b.b();
        this.f20034n = 1.0f;
        this.f20035o = 1.0f;
        o1.a aVar3 = o1.f17182b;
        this.f20039s = aVar3.a();
        this.f20040t = aVar3.a();
        this.f20044x = 8.0f;
        this.B = aVar2.a();
        this.C = true;
    }

    private final void R() {
        boolean z10 = false;
        boolean z11 = T() && !this.f20029i;
        if (T() && this.f20029i) {
            z10 = true;
        }
        if (z11 != this.f20046z) {
            this.f20046z = z11;
            this.f20025e.setClipToBounds(z11);
        }
        if (z10 != this.A) {
            this.A = z10;
            this.f20025e.setClipToOutline(z10);
        }
    }

    private final void S(RenderNode renderNode, int i10) {
        b.a aVar = b.f19986a;
        if (b.e(i10, aVar.c())) {
            renderNode.setUseCompositingLayer(true, this.f20027g);
            renderNode.setHasOverlappingRendering(true);
        } else if (b.e(i10, aVar.b())) {
            renderNode.setUseCompositingLayer(false, this.f20027g);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, this.f20027g);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    private final Paint U() {
        Paint paint = this.f20027g;
        if (paint != null) {
            return paint;
        }
        Paint paint2 = new Paint();
        this.f20027g = paint2;
        return paint2;
    }

    private final boolean V() {
        if (b.e(y(), b.f19986a.c()) || W()) {
            return true;
        }
        o();
        return false;
    }

    private final boolean W() {
        return (androidx.compose.ui.graphics.c.E(h(), androidx.compose.ui.graphics.c.f2426a.B()) && c() == null) ? false : true;
    }

    private final void X() {
        if (V()) {
            S(this.f20025e, b.f19986a.c());
        } else {
            S(this.f20025e, y());
        }
    }

    @Override // u1.e
    public void A(long j10) {
        this.f20039s = j10;
        this.f20025e.setAmbientShadowColor(p1.i(j10));
    }

    @Override // u1.e
    public void B(int i10, int i11, long j10) {
        this.f20025e.setPosition(i10, i11, ((int) (j10 >> 32)) + i10, ((int) (4294967295L & j10)) + i11);
        this.f20026f = f3.u.c(j10);
    }

    @Override // u1.e
    public float C() {
        return this.f20044x;
    }

    @Override // u1.e
    public float D() {
        return this.f20036p;
    }

    @Override // u1.e
    public void E(boolean z10) {
        this.f20045y = z10;
        R();
    }

    @Override // u1.e
    public float F() {
        return this.f20041u;
    }

    @Override // u1.e
    public void G(long j10) {
        this.f20040t = j10;
        this.f20025e.setSpotShadowColor(p1.i(j10));
    }

    @Override // u1.e
    public void H(long j10) {
        this.f20033m = j10;
        if ((9223372034707292159L & j10) == 9205357640488583168L) {
            this.f20025e.resetPivot();
        } else {
            this.f20025e.setPivotX(Float.intBitsToFloat((int) (j10 >> 32)));
            this.f20025e.setPivotY(Float.intBitsToFloat((int) (j10 & 4294967295L)));
        }
    }

    @Override // u1.e
    public float I() {
        return this.f20035o;
    }

    @Override // u1.e
    public long J() {
        return this.f20039s;
    }

    @Override // u1.e
    public void K(f3.e eVar, f3.v vVar, c cVar, l9.l lVar) {
        RecordingCanvas recordingCanvasBeginRecording = this.f20025e.beginRecording();
        try {
            h1 h1Var = this.f20023c;
            Canvas canvasA = h1Var.a().a();
            h1Var.a().v(recordingCanvasBeginRecording);
            r1.d0 d0VarA = h1Var.a();
            t1.d dVarU0 = this.f20024d.U0();
            dVarU0.a(eVar);
            dVarU0.b(vVar);
            dVarU0.d(cVar);
            dVarU0.g(this.f20026f);
            dVarU0.e(d0VarA);
            lVar.m(this.f20024d);
            h1Var.a().v(canvasA);
            this.f20025e.endRecording();
            a(false);
        } catch (Throwable th) {
            this.f20025e.endRecording();
            throw th;
        }
    }

    @Override // u1.e
    public long L() {
        return this.f20040t;
    }

    @Override // u1.e
    public void M(g1 g1Var) {
        r1.e0.d(g1Var).drawRenderNode(this.f20025e);
    }

    @Override // u1.e
    public void N(int i10) {
        this.B = i10;
        X();
    }

    @Override // u1.e
    public Matrix O() {
        Matrix matrix = this.f20028h;
        if (matrix == null) {
            matrix = new Matrix();
            this.f20028h = matrix;
        }
        this.f20025e.getMatrix(matrix);
        return matrix;
    }

    @Override // u1.e
    public /* synthetic */ boolean P() {
        return d.b(this);
    }

    @Override // u1.e
    public float Q() {
        return this.f20038r;
    }

    public boolean T() {
        return this.f20045y;
    }

    @Override // u1.e
    public void a(boolean z10) {
        this.C = z10;
    }

    @Override // u1.e
    public void b(int i10) {
        this.f20031k = i10;
        U().setBlendMode(androidx.compose.ui.graphics.a.a(i10));
        X();
    }

    @Override // u1.e
    public androidx.compose.ui.graphics.d c() {
        return this.f20032l;
    }

    @Override // u1.e
    public void d(androidx.compose.ui.graphics.d dVar) {
        this.f20032l = dVar;
        U().setColorFilter(dVar != null ? r1.f0.b(dVar) : null);
        X();
    }

    @Override // u1.e
    public void e(float f10) {
        this.f20030j = f10;
        this.f20025e.setAlpha(f10);
    }

    @Override // u1.e
    public float f() {
        return this.f20030j;
    }

    @Override // u1.e
    public void g(float f10) {
        this.f20042v = f10;
        this.f20025e.setRotationY(f10);
    }

    @Override // u1.e
    public int h() {
        return this.f20031k;
    }

    @Override // u1.e
    public void i(float f10) {
        this.f20043w = f10;
        this.f20025e.setRotationZ(f10);
    }

    @Override // u1.e
    public void j(float f10) {
        this.f20037q = f10;
        this.f20025e.setTranslationY(f10);
    }

    @Override // u1.e
    public void k(float f10) {
        this.f20035o = f10;
        this.f20025e.setScaleY(f10);
    }

    @Override // u1.e
    public void l(r3 r3Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            r0.f20105a.a(this.f20025e, r3Var);
        }
    }

    @Override // u1.e
    public void m(float f10) {
        this.f20034n = f10;
        this.f20025e.setScaleX(f10);
    }

    @Override // u1.e
    public void n(float f10) {
        this.f20036p = f10;
        this.f20025e.setTranslationX(f10);
    }

    @Override // u1.e
    public r3 o() {
        return null;
    }

    @Override // u1.e
    public void p(float f10) {
        this.f20044x = f10;
        this.f20025e.setCameraDistance(f10);
    }

    @Override // u1.e
    public void q(float f10) {
        this.f20041u = f10;
        this.f20025e.setRotationX(f10);
    }

    @Override // u1.e
    public float r() {
        return this.f20034n;
    }

    @Override // u1.e
    public void s(float f10) {
        this.f20038r = f10;
        this.f20025e.setElevation(f10);
    }

    @Override // u1.e
    public void t() {
        this.f20025e.discardDisplayList();
    }

    @Override // u1.e
    public boolean u() {
        return this.f20025e.hasDisplayList();
    }

    @Override // u1.e
    public void v(Outline outline, long j10) {
        this.f20025e.setOutline(outline);
        this.f20029i = outline != null;
        R();
    }

    @Override // u1.e
    public float w() {
        return this.f20042v;
    }

    @Override // u1.e
    public float x() {
        return this.f20043w;
    }

    @Override // u1.e
    public int y() {
        return this.B;
    }

    @Override // u1.e
    public float z() {
        return this.f20037q;
    }

    public /* synthetic */ e0(long j10, h1 h1Var, t1.a aVar, int i10, m9.k kVar) {
        this(j10, (i10 & 2) != 0 ? new h1() : h1Var, (i10 & 4) != 0 ? new t1.a() : aVar);
    }
}
