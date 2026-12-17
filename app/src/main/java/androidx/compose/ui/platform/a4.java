package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a4 implements __NativeAlias_f2_7ca6ee {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AndroidComposeView f2740a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private r1.g3 f2743d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private androidx.compose.ui.graphics.d f2745f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RenderNode f2741b = u.__NativeAlias_j2_51e698.a("Compose");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2742c = androidx.compose.ui.graphics.e.f2454a.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2744e = androidx.compose.ui.graphics.c.f2426a.B();

    public a4(AndroidComposeView androidComposeView) {
        this.f2740a = androidComposeView;
    }

    private final void O(RenderNode renderNode, int i10) {
        androidx.compose.ui.graphics.e.a aVar = androidx.compose.ui.graphics.e.f2454a;
        if (androidx.compose.ui.graphics.e.e(i10, aVar.c())) {
            r1.g3 g3Var = this.f2743d;
            renderNode.setUseCompositingLayer(true, g3Var != null ? g3Var.l() : null);
            renderNode.setHasOverlappingRendering(true);
        } else if (androidx.compose.ui.graphics.e.e(i10, aVar.b())) {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, null);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    private final r1.g3 S() {
        r1.g3 g3Var = this.f2743d;
        if (g3Var != null) {
            return g3Var;
        }
        r1.g3 g3VarA = r1.q0.a();
        this.f2743d = g3VarA;
        return g3VarA;
    }

    private final boolean T() {
        return androidx.compose.ui.graphics.e.e(R(), androidx.compose.ui.graphics.e.f2454a.c()) || U();
    }

    private final boolean U() {
        return (androidx.compose.ui.graphics.c.E(P(), androidx.compose.ui.graphics.c.f2426a.B()) && Q() == null) ? false : true;
    }

    private final void V() {
        if (T()) {
            O(this.f2741b, androidx.compose.ui.graphics.e.f2454a.c());
        } else {
            O(this.f2741b, this.f2742c);
        }
    }

    @Override // androidx.compose.ui.platform.f2
    public boolean A(int i10, int i11, int i12, int i13) {
        return this.f2741b.setPosition(i10, i11, i12, i13);
    }

    @Override // androidx.compose.ui.platform.f2
    public void B(float f10) {
        this.f2741b.setPivotY(f10);
    }

    @Override // androidx.compose.ui.platform.f2
    public void C(float f10) {
        this.f2741b.setElevation(f10);
    }

    @Override // androidx.compose.ui.platform.f2
    public void D(r1.h1 h1Var, r1.j3 j3Var, l9.l lVar) {
        RecordingCanvas recordingCanvasBeginRecording = this.f2741b.beginRecording();
        Canvas canvasA = h1Var.a().a();
        h1Var.a().v(recordingCanvasBeginRecording);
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
        this.f2741b.endRecording();
    }

    @Override // androidx.compose.ui.platform.f2
    public void E(int i10) {
        this.f2741b.offsetTopAndBottom(i10);
    }

    @Override // androidx.compose.ui.platform.f2
    public void F(Outline outline) {
        this.f2741b.setOutline(outline);
    }

    @Override // androidx.compose.ui.platform.f2
    public boolean G() {
        return this.f2741b.getClipToBounds();
    }

    @Override // androidx.compose.ui.platform.f2
    public void H(int i10) {
        this.f2741b.setAmbientShadowColor(i10);
    }

    @Override // androidx.compose.ui.platform.f2
    public boolean I() {
        return this.f2741b.getClipToOutline();
    }

    @Override // androidx.compose.ui.platform.f2
    public void J(boolean z10) {
        this.f2741b.setClipToOutline(z10);
    }

    @Override // androidx.compose.ui.platform.f2
    public boolean K(boolean z10) {
        return this.f2741b.setHasOverlappingRendering(z10);
    }

    @Override // androidx.compose.ui.platform.f2
    public void L(int i10) {
        this.f2741b.setSpotShadowColor(i10);
    }

    @Override // androidx.compose.ui.platform.f2
    public void M(Matrix matrix) {
        this.f2741b.getMatrix(matrix);
    }

    @Override // androidx.compose.ui.platform.f2
    public float N() {
        return this.f2741b.getElevation();
    }

    public int P() {
        return this.f2744e;
    }

    public androidx.compose.ui.graphics.d Q() {
        return this.f2745f;
    }

    public int R() {
        return this.f2742c;
    }

    @Override // androidx.compose.ui.platform.f2
    public int a() {
        return this.f2741b.getHeight();
    }

    @Override // androidx.compose.ui.platform.f2
    public void b(int i10) {
        this.f2744e = i10;
        S().b(i10);
        V();
    }

    @Override // androidx.compose.ui.platform.f2
    public int c() {
        return this.f2741b.getWidth();
    }

    @Override // androidx.compose.ui.platform.f2
    public void d(androidx.compose.ui.graphics.d dVar) {
        this.f2745f = dVar;
        S().d(dVar);
        V();
    }

    @Override // androidx.compose.ui.platform.f2
    public void e(float f10) {
        this.f2741b.setAlpha(f10);
    }

    @Override // androidx.compose.ui.platform.f2
    public float f() {
        return this.f2741b.getAlpha();
    }

    @Override // androidx.compose.ui.platform.f2
    public void g(float f10) {
        this.f2741b.setRotationY(f10);
    }

    @Override // androidx.compose.ui.platform.f2
    public int h() {
        return this.f2741b.getLeft();
    }

    @Override // androidx.compose.ui.platform.f2
    public void i(float f10) {
        this.f2741b.setRotationZ(f10);
    }

    @Override // androidx.compose.ui.platform.f2
    public void j(float f10) {
        this.f2741b.setTranslationY(f10);
    }

    @Override // androidx.compose.ui.platform.f2
    public void k(float f10) {
        this.f2741b.setScaleY(f10);
    }

    @Override // androidx.compose.ui.platform.f2
    public void l(r1.r3 r3Var) {
        if (Build.VERSION.SDK_INT >= 31) {
            b4.f2755a.a(this.f2741b, r3Var);
        }
    }

    @Override // androidx.compose.ui.platform.f2
    public void m(float f10) {
        this.f2741b.setScaleX(f10);
    }

    @Override // androidx.compose.ui.platform.f2
    public void n(float f10) {
        this.f2741b.setTranslationX(f10);
    }

    @Override // androidx.compose.ui.platform.f2
    public int o() {
        return this.f2741b.getRight();
    }

    @Override // androidx.compose.ui.platform.f2
    public void p(float f10) {
        this.f2741b.setCameraDistance(f10);
    }

    @Override // androidx.compose.ui.platform.f2
    public void q(float f10) {
        this.f2741b.setRotationX(f10);
    }

    @Override // androidx.compose.ui.platform.f2
    public int r() {
        return this.f2741b.getBottom();
    }

    @Override // androidx.compose.ui.platform.f2
    public int s() {
        return this.f2741b.getTop();
    }

    @Override // androidx.compose.ui.platform.f2
    public void t() {
        this.f2741b.discardDisplayList();
    }

    @Override // androidx.compose.ui.platform.f2
    public boolean u() {
        return this.f2741b.hasDisplayList();
    }

    @Override // androidx.compose.ui.platform.f2
    public void v(int i10) {
        this.f2742c = i10;
        V();
    }

    @Override // androidx.compose.ui.platform.f2
    public void w(int i10) {
        this.f2741b.offsetLeftAndRight(i10);
    }

    @Override // androidx.compose.ui.platform.f2
    public void x(Canvas canvas) {
        canvas.drawRenderNode(this.f2741b);
    }

    @Override // androidx.compose.ui.platform.f2
    public void y(float f10) {
        this.f2741b.setPivotX(f10);
    }

    @Override // androidx.compose.ui.platform.f2
    public void z(boolean z10) {
        this.f2741b.setClipToBounds(z10);
    }
}
