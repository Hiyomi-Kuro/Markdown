package u;

import android.graphics.Canvas;
import android.widget.EdgeEffect;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class n0 extends j2.n implements j2.v {
    private final d F;
    private final h0 G;
    private final z.p0 H;

    public n0(j2.k kVar, d dVar, h0 h0Var, z.p0 p0Var) {
        this.F = dVar;
        this.G = h0Var;
        this.H = p0Var;
        e2(kVar);
    }

    private final boolean k2(t1.g gVar, EdgeEffect edgeEffect, Canvas canvas) {
        float fR0 = gVar.R0(this.H.a());
        float f10 = -Float.intBitsToFloat((int) (gVar.c() >> 32));
        float f11 = (-Float.intBitsToFloat((int) (gVar.c() & 4294967295L))) + fR0;
        return o2(180.0f, q1.e.e((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L)), edgeEffect, canvas);
    }

    private final boolean l2(t1.g gVar, EdgeEffect edgeEffect, Canvas canvas) {
        float f10 = -Float.intBitsToFloat((int) (gVar.c() & 4294967295L));
        float fR0 = gVar.R0(this.H.b(gVar.getLayoutDirection()));
        return o2(270.0f, q1.e.e((((long) Float.floatToRawIntBits(f10)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fR0)))), edgeEffect, canvas);
    }

    private final boolean m2(t1.g gVar, EdgeEffect edgeEffect, Canvas canvas) {
        return o2(90.0f, q1.e.e((((long) Float.floatToRawIntBits((-o9.a.b(Float.intBitsToFloat((int) (gVar.c() >> 32)))) + gVar.R0(this.H.d(gVar.getLayoutDirection())))) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32)), edgeEffect, canvas);
    }

    private final boolean n2(t1.g gVar, EdgeEffect edgeEffect, Canvas canvas) {
        float fR0 = gVar.R0(this.H.c());
        return o2(0.0f, q1.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fR0)) & 4294967295L)), edgeEffect, canvas);
    }

    private final boolean o2(float f10, long j10, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(f10);
        canvas.translate(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    @Override // j2.v
    public void h(t1.c cVar) {
        this.F.p(cVar.c());
        if (q1.k.k(cVar.c())) {
            cVar.u1();
            return;
        }
        cVar.u1();
        this.F.i().getValue();
        Canvas canvasD = r1.e0.d(cVar.U0().i());
        h0 h0Var = this.G;
        boolean zL2 = h0Var.s() ? l2(cVar, h0Var.i(), canvasD) : false;
        if (h0Var.z()) {
            zL2 = n2(cVar, h0Var.m(), canvasD) || zL2;
        }
        if (h0Var.v()) {
            zL2 = m2(cVar, h0Var.k(), canvasD) || zL2;
        }
        if (h0Var.p()) {
            zL2 = k2(cVar, h0Var.g(), canvasD) || zL2;
        }
        if (zL2) {
            this.F.j();
        }
    }

    @Override // j2.v
    public /* synthetic */ void w0() {
        j2.u.a(this);
    }
}
