package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.os.Build;
import android.graphics.RenderNode;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class n3 implements __NativeAlias_f2_7ca6ee {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static boolean f3001n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AndroidComposeView f3003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RenderNode f3004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3005c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private r1.g3 f3006d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3007e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f3008f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f3009g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f3010h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3011i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f3012j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private androidx.compose.ui.graphics.d f3013k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f2999l = new a(null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f3000m = 8;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static boolean f3002o = true;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    public n3(AndroidComposeView androidComposeView) {
        this.f3003a = androidComposeView;
        RenderNode renderNodeCreate = new RenderNode("Compose");
        this.f3004b = renderNodeCreate;
        this.f3005c = androidx.compose.ui.graphics.e.f2454a.a();
        if (f3002o) {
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
            b0(renderNodeCreate);
            P();
            renderNodeCreate.setUseCompositingLayer(false, null);
            renderNodeCreate.setHasOverlappingRendering(renderNodeCreate.hasOverlappingRendering());
            f3002o = false;
        }
        if (f3001n) {
            throw new NoClassDefFoundError();
        }
        this.f3012j = androidx.compose.ui.graphics.c.f2426a.B();
    }

    private final void O(RenderNode renderNode, int i10) {
        androidx.compose.ui.graphics.e.a aVar = androidx.compose.ui.graphics.e.f2454a;
        if (androidx.compose.ui.graphics.e.e(i10, aVar.c())) {
            r1.g3 g3Var = this.f3006d;
            renderNode.setUseCompositingLayer(true, g3Var != null ? g3Var.l() : null);
            renderNode.setHasOverlappingRendering(true);
            return;
        }
        if (androidx.compose.ui.graphics.e.e(i10, aVar.b())) {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    private final void P() {
        if (Build.VERSION.SDK_INT >= 24) {
            e4.f2862a.a(this.f3004b);
        } else {
            d4.f2848a.a(this.f3004b);
        }
    }

    private final r1.g3 T() {
        r1.g3 g3Var = this.f3006d;
        if (g3Var != null) {
            return g3Var;
        }
        r1.g3 g3VarA = r1.q0.a();
        this.f3006d = g3VarA;
        return g3VarA;
    }

    private final boolean U() {
        return androidx.compose.ui.graphics.e.e(S(), androidx.compose.ui.graphics.e.f2454a.c()) || V();
    }

    private final boolean V() {
        return (androidx.compose.ui.graphics.c.E(Q(), androidx.compose.ui.graphics.c.f2426a.B()) && R() == null) ? false : true;
    }

    private final void a0() {
        if (U()) {
            O(this.f3004b, androidx.compose.ui.graphics.e.f2454a.c());
        } else {
            O(this.f3004b, this.f3005c);
        }
    }

    private final void b0(RenderNode renderNode) {
        if (Build.VERSION.SDK_INT >= 28) {
            __NativeAlias_f4_7ca6ee f4Var = __NativeAlias_f4_7ca6ee.f2867a;
            f4Var.c(renderNode, f4Var.a(renderNode));
            f4Var.d(renderNode, f4Var.b(renderNode));
        }
    }

    @Override // androidx.compose.ui.platform.f2
    public boolean A(int i10, int i11, int i12, int i13) {
        X(i10);
        Z(i11);
        Y(i12);
        W(i13);
        return this.f3004b.setPosition(i10, i11, i12, i13);
    }

    @Override // androidx.compose.ui.platform.f2
    public void B(float f10) {
        this.f3004b.setPivotY(f10);
    }

    @Override // androidx.compose.ui.platform.f2
    public void C(float f10) {
        this.f3004b.setElevation(f10);
    }

    @Override // androidx.compose.ui.platform.f2
    public void D(r1.h1 h1Var, r1.j3 j3Var, l9.l lVar) {
        Canvas canvasStart = this.f3004b.beginRecording(c(), a());
        Canvas canvasA = h1Var.a().a();
        h1Var.a().v(canvasStart);
        r1.d0 d0VarA = h1Var.a();
        if (j3Var != null) {
            d0VarA.i();
            r1.f1.b(d0VarA, j3Var, 0, 2, null);
        }
        lVar.m(d0VarA);
        if (j3Var != null) {
            d0VarA.q();
        }
        h1Var.a().v(canvasA);
        this.f3004b.endRecording();
    }

    @Override // androidx.compose.ui.platform.f2
    public void E(int i10) {
        Z(s() + i10);
        W(r() + i10);
        this.f3004b.offsetTopAndBottom(i10);
    }

    @Override // androidx.compose.ui.platform.f2
    public void F(Outline outline) {
        this.f3004b.setOutline(outline);
    }

    @Override // androidx.compose.ui.platform.f2
    public boolean G() {
        return this.f3011i;
    }

    @Override // androidx.compose.ui.platform.f2
    public void H(int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            __NativeAlias_f4_7ca6ee.f2867a.c(this.f3004b, i10);
        }
    }

    @Override // androidx.compose.ui.platform.f2
    public boolean I() {
        return this.f3004b.getClipToOutline();
    }

    @Override // androidx.compose.ui.platform.f2
    public void J(boolean z10) {
        this.f3004b.setClipToOutline(z10);
    }

    @Override // androidx.compose.ui.platform.f2
    public boolean K(boolean z10) {
        return this.f3004b.setHasOverlappingRendering(z10);
    }

    @Override // androidx.compose.ui.platform.f2
    public void L(int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            __NativeAlias_f4_7ca6ee.f2867a.d(this.f3004b, i10);
        }
    }

    @Override // androidx.compose.ui.platform.f2
    public void M(Matrix matrix) {
        this.f3004b.getMatrix(matrix);
    }

    @Override // androidx.compose.ui.platform.f2
    public float N() {
        return this.f3004b.getElevation();
    }

    public int Q() {
        return this.f3012j;
    }

    public androidx.compose.ui.graphics.d R() {
        return this.f3013k;
    }

    public int S() {
        return this.f3005c;
    }

    public void W(int i10) {
        this.f3010h = i10;
    }

    public void X(int i10) {
        this.f3007e = i10;
    }

    public void Y(int i10) {
        this.f3009g = i10;
    }

    public void Z(int i10) {
        this.f3008f = i10;
    }

    @Override // androidx.compose.ui.platform.f2
    public int a() {
        return r() - s();
    }

    @Override // androidx.compose.ui.platform.f2
    public void b(int i10) {
        this.f3012j = i10;
        T().b(i10);
        a0();
    }

    @Override // androidx.compose.ui.platform.f2
    public int c() {
        return o() - h();
    }

    @Override // androidx.compose.ui.platform.f2
    public void d(androidx.compose.ui.graphics.d dVar) {
        this.f3013k = dVar;
        T().d(dVar);
        a0();
    }

    @Override // androidx.compose.ui.platform.f2
    public void e(float f10) {
        this.f3004b.setAlpha(f10);
    }

    @Override // androidx.compose.ui.platform.f2
    public float f() {
        return this.f3004b.getAlpha();
    }

    @Override // androidx.compose.ui.platform.f2
    public void g(float f10) {
        this.f3004b.setRotationY(f10);
    }

    @Override // androidx.compose.ui.platform.f2
    public int h() {
        return this.f3007e;
    }

    @Override // androidx.compose.ui.platform.f2
    public void i(float f10) {
        this.f3004b.setRotationZ(f10);
    }

    @Override // androidx.compose.ui.platform.f2
    public void j(float f10) {
        this.f3004b.setTranslationY(f10);
    }

    @Override // androidx.compose.ui.platform.f2
    public void k(float f10) {
        this.f3004b.setScaleY(f10);
    }

    @Override // androidx.compose.ui.platform.f2
    public void l(r1.r3 r3Var) {
    }

    @Override // androidx.compose.ui.platform.f2
    public void m(float f10) {
        this.f3004b.setScaleX(f10);
    }

    @Override // androidx.compose.ui.platform.f2
    public void n(float f10) {
        this.f3004b.setTranslationX(f10);
    }

    @Override // androidx.compose.ui.platform.f2
    public int o() {
        return this.f3009g;
    }

    @Override // androidx.compose.ui.platform.f2
    public void p(float f10) {
        this.f3004b.setCameraDistance(-f10);
    }

    @Override // androidx.compose.ui.platform.f2
    public void q(float f10) {
        this.f3004b.setRotationX(f10);
    }

    @Override // androidx.compose.ui.platform.f2
    public int r() {
        return this.f3010h;
    }

    @Override // androidx.compose.ui.platform.f2
    public int s() {
        return this.f3008f;
    }

    @Override // androidx.compose.ui.platform.f2
    public void t() {
        P();
    }

    @Override // androidx.compose.ui.platform.f2
    public boolean u() {
        return this.f3004b.hasDisplayList();
    }

    @Override // androidx.compose.ui.platform.f2
    public void v(int i10) {
        this.f3005c = i10;
        a0();
    }

    @Override // androidx.compose.ui.platform.f2
    public void w(int i10) {
        X(h() + i10);
        Y(o() + i10);
        this.f3004b.offsetLeftAndRight(i10);
    }

    @Override // androidx.compose.ui.platform.f2
    public void x(Canvas canvas) {
        m9.t.c(canvas, "null cannot be cast to non-null type android.view.DisplayListCanvas");
        canvas.drawRenderNode(this.f3004b);
    }

    @Override // androidx.compose.ui.platform.f2
    public void y(float f10) {
        this.f3004b.setPivotX(f10);
    }

    @Override // androidx.compose.ui.platform.f2
    public void z(boolean z10) {
        this.f3011i = z10;
        this.f3004b.setClipToBounds(z10);
    }
}
