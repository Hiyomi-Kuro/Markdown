package u;

import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.widget.EdgeEffect;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class k2 extends j2.n implements j2.v {
    private final d F;
    private final h0 G;
    private RenderNode H;

    public k2(j2.k kVar, d dVar, h0 h0Var) {
        this.F = dVar;
        this.G = h0Var;
        e2(kVar);
    }

    private final boolean k2(EdgeEffect edgeEffect, Canvas canvas) {
        return o2(180.0f, edgeEffect, canvas);
    }

    private final boolean l2(EdgeEffect edgeEffect, Canvas canvas) {
        return o2(270.0f, edgeEffect, canvas);
    }

    private final boolean m2(EdgeEffect edgeEffect, Canvas canvas) {
        return o2(90.0f, edgeEffect, canvas);
    }

    private final boolean n2(EdgeEffect edgeEffect, Canvas canvas) {
        return o2(0.0f, edgeEffect, canvas);
    }

    private final boolean o2(float f10, EdgeEffect edgeEffect, Canvas canvas) {
        if (f10 == 0.0f) {
            return edgeEffect.draw(canvas);
        }
        int iSave = canvas.save();
        canvas.rotate(f10);
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    private final RenderNode p2() {
        RenderNode renderNode = this.H;
        if (renderNode != null) {
            return renderNode;
        }
        RenderNode renderNodeA = __NativeAlias_j2_51e698.a("AndroidEdgeEffectOverscrollEffect");
        this.H = renderNodeA;
        return renderNodeA;
    }

    private final boolean q2() {
        h0 h0Var = this.G;
        return h0Var.s() || h0Var.t() || h0Var.v() || h0Var.w();
    }

    private final boolean r2() {
        h0 h0Var = this.G;
        return h0Var.z() || h0Var.A() || h0Var.p() || h0Var.q();
    }

    @Override // j2.v
    public void h(t1.c cVar) {
        boolean zL2;
        this.F.p(cVar.c());
        Canvas canvasD = r1.e0.d(cVar.U0().i());
        this.F.i().getValue();
        if (q1.k.k(cVar.c())) {
            cVar.u1();
            return;
        }
        if (!canvasD.isHardwareAccelerated()) {
            this.G.f();
            cVar.u1();
            return;
        }
        float fR0 = cVar.R0(b0.b());
        h0 h0Var = this.G;
        boolean zR2 = r2();
        boolean zQ2 = q2();
        if (zR2 && zQ2) {
            p2().setPosition(0, 0, canvasD.getWidth(), canvasD.getHeight());
        } else if (zR2) {
            p2().setPosition(0, 0, canvasD.getWidth() + (o9.a.b(fR0) * 2), canvasD.getHeight());
        } else {
            if (!zQ2) {
                cVar.u1();
                return;
            }
            p2().setPosition(0, 0, canvasD.getWidth(), canvasD.getHeight() + (o9.a.b(fR0) * 2));
        }
        RecordingCanvas recordingCanvasBeginRecording = p2().beginRecording();
        if (h0Var.t()) {
            EdgeEffect edgeEffectJ = h0Var.j();
            m2(edgeEffectJ, recordingCanvasBeginRecording);
            edgeEffectJ.finish();
        }
        if (h0Var.s()) {
            EdgeEffect edgeEffectI = h0Var.i();
            zL2 = l2(edgeEffectI, recordingCanvasBeginRecording);
            if (h0Var.u()) {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (this.F.h() & 4294967295L));
                f0 f0Var = f0.f19783a;
                f0Var.e(h0Var.j(), f0Var.c(edgeEffectI), 1 - fIntBitsToFloat);
            }
        } else {
            zL2 = false;
        }
        if (h0Var.A()) {
            EdgeEffect edgeEffectN = h0Var.n();
            k2(edgeEffectN, recordingCanvasBeginRecording);
            edgeEffectN.finish();
        }
        if (h0Var.z()) {
            EdgeEffect edgeEffectM = h0Var.m();
            zL2 = n2(edgeEffectM, recordingCanvasBeginRecording) || zL2;
            if (h0Var.B()) {
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.F.h() >> 32));
                f0 f0Var2 = f0.f19783a;
                f0Var2.e(h0Var.n(), f0Var2.c(edgeEffectM), fIntBitsToFloat2);
            }
        }
        if (h0Var.w()) {
            EdgeEffect edgeEffectL = h0Var.l();
            l2(edgeEffectL, recordingCanvasBeginRecording);
            edgeEffectL.finish();
        }
        if (h0Var.v()) {
            EdgeEffect edgeEffectK = h0Var.k();
            zL2 = m2(edgeEffectK, recordingCanvasBeginRecording) || zL2;
            if (h0Var.x()) {
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (this.F.h() & 4294967295L));
                f0 f0Var3 = f0.f19783a;
                f0Var3.e(h0Var.l(), f0Var3.c(edgeEffectK), fIntBitsToFloat3);
            }
        }
        if (h0Var.q()) {
            EdgeEffect edgeEffectH = h0Var.h();
            n2(edgeEffectH, recordingCanvasBeginRecording);
            edgeEffectH.finish();
        }
        if (h0Var.p()) {
            EdgeEffect edgeEffectG = h0Var.g();
            boolean z10 = k2(edgeEffectG, recordingCanvasBeginRecording) || zL2;
            if (h0Var.r()) {
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (this.F.h() >> 32));
                f0 f0Var4 = f0.f19783a;
                f0Var4.e(h0Var.h(), f0Var4.c(edgeEffectG), 1 - fIntBitsToFloat4);
            }
            zL2 = z10;
        }
        if (zL2) {
            this.F.j();
        }
        float f10 = zQ2 ? 0.0f : fR0;
        if (zR2) {
            fR0 = 0.0f;
        }
        f3.v layoutDirection = cVar.getLayoutDirection();
        r1.g1 g1VarB = r1.e0.b(recordingCanvasBeginRecording);
        long jC = cVar.c();
        f3.e density = cVar.U0().getDensity();
        f3.v layoutDirection2 = cVar.U0().getLayoutDirection();
        r1.g1 g1VarI = cVar.U0().i();
        long jC2 = cVar.U0().c();
        u1.c cVarH = cVar.U0().h();
        t1.d dVarU0 = cVar.U0();
        dVarU0.a(cVar);
        dVarU0.b(layoutDirection);
        dVarU0.e(g1VarB);
        dVarU0.g(jC);
        dVarU0.d(null);
        g1VarB.i();
        try {
            cVar.U0().f().d(f10, fR0);
            try {
                cVar.u1();
                float f11 = -f10;
                float f12 = -fR0;
                cVar.U0().f().d(f11, f12);
                g1VarB.q();
                t1.d dVarU1 = cVar.U0();
                dVarU1.a(density);
                dVarU1.b(layoutDirection2);
                dVarU1.e(g1VarI);
                dVarU1.g(jC2);
                dVarU1.d(cVarH);
                p2().endRecording();
                int iSave = canvasD.save();
                canvasD.translate(f11, f12);
                canvasD.drawRenderNode(p2());
                canvasD.restoreToCount(iSave);
            } catch (Throwable th) {
                cVar.U0().f().d(-f10, -fR0);
                throw th;
            }
        } catch (Throwable th2) {
            g1VarB.q();
            t1.d dVarU2 = cVar.U0();
            dVarU2.a(density);
            dVarU2.b(layoutDirection2);
            dVarU2.e(g1VarI);
            dVarU2.g(jC2);
            dVarU2.d(cVarH);
            throw th2;
        }
    }

    @Override // j2.v
    public /* synthetic */ void w0() {
        j2.u.a(this);
    }
}
