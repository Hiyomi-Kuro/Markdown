package u1;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.graphics.RenderNode;
import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;
import r1.g1;
import r1.h1;
import r1.o1;
import r1.p1;
import r1.r3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements e {
    private static boolean G;
    private float A;
    private boolean B;
    private boolean C;
    private boolean D;
    private boolean E;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f20072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h1 f20073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t1.a f20074d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RenderNode f20075e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f20076f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Paint f20077g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Matrix f20078h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f20079i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f20080j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f20081k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f20082l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private androidx.compose.ui.graphics.d f20083m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f20084n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f20085o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f20086p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f20087q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f20088r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f20089s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f20090t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f20091u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f20092v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f20093w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f20094x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f20095y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f20096z;
    public static final a F = new a(null);
    private static final AtomicBoolean H = new AtomicBoolean(true);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    public g(View view, long j10, h1 h1Var, t1.a aVar) {
        this.f20072b = j10;
        this.f20073c = h1Var;
        this.f20074d = aVar;
        RenderNode renderNodeCreate = new RenderNode("Compose");
        this.f20075e = renderNodeCreate;
        f3.t.a aVar2 = f3.t.f10015b;
        this.f20076f = aVar2.a();
        this.f20080j = aVar2.a();
        if (H.getAndSet(false)) {
            renderNodeCreate.setScaleX(renderNodeCreate.getScaleX());
            renderNodeCreate.setScaleY(renderNodeCreate.getScaleY());
            renderNodeCreate.setTranslationX(renderNodeCreate.getTranslationX());
            renderNodeCreate.setTranslationY(renderNodeCreate.getTranslationY());
            renderNodeCreate.setElevation(renderNodeCreate.getElevation());
            renderNodeCreate.setRotationZ(renderNodeCreate.getRotationZ());
            renderNodeCreate.setRotationX(renderNodeCreate.getRotationX());
            renderNodeCreate.setRotationY(renderNodeCreate.getRotationY());
            renderNodeCreate.setCameraDistance(renderNodeCreate.getCameraDistance());
            renderNodeCreate.setPivotX(renderNodeCreate.getPivotX());
            renderNodeCreate.setPivotY(renderNodeCreate.getPivotY());
            renderNodeCreate.setClipToOutline(renderNodeCreate.getClipToOutline());
            renderNodeCreate.setClipToBounds(false);
            renderNodeCreate.setAlpha(renderNodeCreate.getAlpha());
            renderNodeCreate.hasDisplayList();
            renderNodeCreate.setPosition(0, 0, 0, 0);
            renderNodeCreate.offsetLeftAndRight(0);
            renderNodeCreate.offsetTopAndBottom(0);
            Y(renderNodeCreate);
            T();
            renderNodeCreate.setUseCompositingLayer(false, null);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
        }
        if (G) {
            throw new NoClassDefFoundError();
        }
        renderNodeCreate.setClipToBounds(false);
        b.a aVar3 = b.f19986a;
        S(aVar3.a());
        this.f20081k = aVar3.a();
        this.f20082l = androidx.compose.ui.graphics.c.f2426a.B();
        this.f20084n = 1.0f;
        this.f20086p = q1.e.f16606b.b();
        this.f20087q = 1.0f;
        this.f20088r = 1.0f;
        o1.a aVar4 = o1.f17182b;
        this.f20092v = aVar4.a();
        this.f20093w = aVar4.a();
        this.A = 8.0f;
        this.E = true;
    }

    private final void R() {
        boolean z10 = false;
        boolean z11 = U() && !this.f20079i;
        if (U() && this.f20079i) {
            z10 = true;
        }
        if (z11 != this.C) {
            this.C = z11;
            this.f20075e.setClipToBounds(z11);
        }
        if (z10 != this.D) {
            this.D = z10;
            this.f20075e.setClipToOutline(z10);
        }
    }

    private final void S(int i10) {
        RenderNode renderNode = this.f20075e;
        b.a aVar = b.f19986a;
        if (b.e(i10, aVar.c())) {
            renderNode.setUseCompositingLayer(true, this.f20077g);
            renderNode.setHasOverlappingRendering(true);
        } else if (b.e(i10, aVar.b())) {
            renderNode.setUseCompositingLayer(false, this.f20077g);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, this.f20077g);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    private final Paint V() {
        Paint paint = this.f20077g;
        if (paint != null) {
            return paint;
        }
        Paint paint2 = new Paint();
        this.f20077g = paint2;
        return paint2;
    }

    private final boolean W() {
        return (!b.e(y(), b.f19986a.c()) && androidx.compose.ui.graphics.c.E(h(), androidx.compose.ui.graphics.c.f2426a.B()) && c() == null) ? false : true;
    }

    private final void X() {
        if (W()) {
            S(b.f19986a.c());
        } else {
            S(y());
        }
    }

    private final void Y(RenderNode renderNode) {
        if (Build.VERSION.SDK_INT >= 28) {
            q0 q0Var = q0.f20104a;
            q0Var.c(renderNode, q0Var.a(renderNode));
            q0Var.d(renderNode, q0Var.b(renderNode));
        }
    }

    @Override // u1.e
    public void A(long j10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f20092v = j10;
            q0.f20104a.c(this.f20075e, p1.i(j10));
        }
    }

    @Override // u1.e
    public void B(int i10, int i11, long j10) {
        int i12 = (int) (j10 >> 32);
        int i13 = (int) (4294967295L & j10);
        this.f20075e.setPosition(i10, i11, i10 + i12, i11 + i13);
        if (f3.t.e(this.f20076f, j10)) {
            return;
        }
        if (this.f20085o) {
            this.f20075e.setPivotX(i12 / 2.0f);
            this.f20075e.setPivotY(i13 / 2.0f);
        }
        this.f20076f = j10;
    }

    @Override // u1.e
    public float C() {
        return this.A;
    }

    @Override // u1.e
    public float D() {
        return this.f20089s;
    }

    @Override // u1.e
    public void E(boolean z10) {
        this.B = z10;
        R();
    }

    @Override // u1.e
    public float F() {
        return this.f20094x;
    }

    @Override // u1.e
    public void G(long j10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f20093w = j10;
            q0.f20104a.d(this.f20075e, p1.i(j10));
        }
    }

    @Override // u1.e
    public void H(long j10) {
        this.f20086p = j10;
        if ((9223372034707292159L & j10) == 9205357640488583168L) {
            this.f20085o = true;
            this.f20075e.setPivotX(((int) (this.f20076f >> 32)) / 2.0f);
            this.f20075e.setPivotY(((int) (this.f20076f & 4294967295L)) / 2.0f);
        } else {
            this.f20085o = false;
            this.f20075e.setPivotX(Float.intBitsToFloat((int) (j10 >> 32)));
            this.f20075e.setPivotY(Float.intBitsToFloat((int) (j10 & 4294967295L)));
        }
    }

    @Override // u1.e
    public float I() {
        return this.f20088r;
    }

    @Override // u1.e
    public long J() {
        return this.f20092v;
    }

    @Override // u1.e
    public void K(f3.e eVar, f3.v vVar, c cVar, l9.l lVar) {
        Canvas canvasStart = this.f20075e.beginRecording(Math.max((int) (this.f20076f >> 32), (int) (this.f20080j >> 32)), Math.max((int) (this.f20076f & 4294967295L), (int) (4294967295L & this.f20080j)));
        try {
            h1 h1Var = this.f20073c;
            Canvas canvasA = h1Var.a().a();
            h1Var.a().v(canvasStart);
            r1.d0 d0VarA = h1Var.a();
            t1.a aVar = this.f20074d;
            long jC = f3.u.c(this.f20076f);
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
                h1Var.a().v(canvasA);
                this.f20075e.endRecording();
                a(false);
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
        } catch (Throwable th2) {
            this.f20075e.endRecording();
            throw th2;
        }
    }

    @Override // u1.e
    public long L() {
        return this.f20093w;
    }

    @Override // u1.e
    public void M(g1 g1Var) {
        Canvas displayListCanvasD = r1.e0.d(g1Var);
        m9.t.c(displayListCanvasD, "null cannot be cast to non-null type android.view.DisplayListCanvas");
        displayListCanvasD.drawRenderNode(this.f20075e);
    }

    @Override // u1.e
    public void N(int i10) {
        this.f20081k = i10;
        X();
    }

    @Override // u1.e
    public Matrix O() {
        Matrix matrix = this.f20078h;
        if (matrix == null) {
            matrix = new Matrix();
            this.f20078h = matrix;
        }
        this.f20075e.getMatrix(matrix);
        return matrix;
    }

    @Override // u1.e
    public /* synthetic */ boolean P() {
        return d.b(this);
    }

    @Override // u1.e
    public float Q() {
        return this.f20091u;
    }

    public final void T() {
        if (Build.VERSION.SDK_INT >= 24) {
            p0.f20103a.a(this.f20075e);
        } else {
            o0.f20102a.a(this.f20075e);
        }
    }

    public boolean U() {
        return this.B;
    }

    @Override // u1.e
    public void a(boolean z10) {
        this.E = z10;
    }

    @Override // u1.e
    public void b(int i10) {
        if (androidx.compose.ui.graphics.c.E(this.f20082l, i10)) {
            return;
        }
        this.f20082l = i10;
        V().setXfermode(new PorterDuffXfermode(androidx.compose.ui.graphics.a.b(i10)));
        X();
    }

    @Override // u1.e
    public androidx.compose.ui.graphics.d c() {
        return this.f20083m;
    }

    @Override // u1.e
    public void d(androidx.compose.ui.graphics.d dVar) {
        this.f20083m = dVar;
        if (dVar == null) {
            X();
            return;
        }
        S(b.f19986a.c());
        RenderNode renderNode = this.f20075e;
        Paint paintV = V();
        paintV.setColorFilter(r1.f0.b(dVar));
        renderNode.setUseCompositingLayer(renderNode.getUseCompositingLayer(), paintV);
    }

    @Override // u1.e
    public void e(float f10) {
        this.f20084n = f10;
        this.f20075e.setAlpha(f10);
    }

    @Override // u1.e
    public float f() {
        return this.f20084n;
    }

    @Override // u1.e
    public void g(float f10) {
        this.f20095y = f10;
        this.f20075e.setRotationY(f10);
    }

    @Override // u1.e
    public int h() {
        return this.f20082l;
    }

    @Override // u1.e
    public void i(float f10) {
        this.f20096z = f10;
        this.f20075e.setRotationZ(f10);
    }

    @Override // u1.e
    public void j(float f10) {
        this.f20090t = f10;
        this.f20075e.setTranslationY(f10);
    }

    @Override // u1.e
    public void k(float f10) {
        this.f20088r = f10;
        this.f20075e.setScaleY(f10);
    }

    @Override // u1.e
    public void l(r3 r3Var) {
    }

    @Override // u1.e
    public void m(float f10) {
        this.f20087q = f10;
        this.f20075e.setScaleX(f10);
    }

    @Override // u1.e
    public void n(float f10) {
        this.f20089s = f10;
        this.f20075e.setTranslationX(f10);
    }

    @Override // u1.e
    public r3 o() {
        return null;
    }

    @Override // u1.e
    public void p(float f10) {
        this.A = f10;
        this.f20075e.setCameraDistance(-f10);
    }

    @Override // u1.e
    public void q(float f10) {
        this.f20094x = f10;
        this.f20075e.setRotationX(f10);
    }

    @Override // u1.e
    public float r() {
        return this.f20087q;
    }

    @Override // u1.e
    public void s(float f10) {
        this.f20091u = f10;
        this.f20075e.setElevation(f10);
    }

    @Override // u1.e
    public void t() {
        T();
    }

    @Override // u1.e
    public boolean u() {
        return this.f20075e.hasDisplayList();
    }

    @Override // u1.e
    public void v(Outline outline, long j10) {
        this.f20080j = j10;
        this.f20075e.setOutline(outline);
        this.f20079i = outline != null;
        R();
    }

    @Override // u1.e
    public float w() {
        return this.f20095y;
    }

    @Override // u1.e
    public float x() {
        return this.f20096z;
    }

    @Override // u1.e
    public int y() {
        return this.f20081k;
    }

    @Override // u1.e
    public float z() {
        return this.f20090t;
    }

    public /* synthetic */ g(View view, long j10, h1 h1Var, t1.a aVar, int i10, m9.k kVar) {
        this(view, j10, (i10 & 4) != 0 ? new h1() : h1Var, (i10 & 8) != 0 ? new t1.a() : aVar);
    }
}
