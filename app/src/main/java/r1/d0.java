package r1;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Region;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d0 implements g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Canvas f17133a = e0.c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Rect f17134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Rect f17135c;

    public final Canvas a() {
        return this.f17133a;
    }

    @Override // r1.g1
    public void b(j3 j3Var, int i10) {
        Canvas canvas = this.f17133a;
        if (!(j3Var instanceof r0)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((r0) j3Var).r(), w(i10));
    }

    @Override // r1.g1
    public void c(float f10, float f11, float f12, float f13, int i10) {
        this.f17133a.clipRect(f10, f11, f12, f13, w(i10));
    }

    @Override // r1.g1
    public void d(float f10, float f11) {
        this.f17133a.translate(f10, f11);
    }

    @Override // r1.g1
    public void e(float f10, float f11) {
        this.f17133a.scale(f10, f11);
    }

    @Override // r1.g1
    public void f(float f10) {
        this.f17133a.rotate(f10);
    }

    @Override // r1.g1
    public void g(float f10, float f11, float f12, float f13, float f14, float f15, g3 g3Var) {
        this.f17133a.drawRoundRect(f10, f11, f12, f13, f14, f15, g3Var.l());
    }

    @Override // r1.g1
    public void h(long j10, long j11, g3 g3Var) {
        this.f17133a.drawLine(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat((int) (j11 & 4294967295L)), g3Var.l());
    }

    @Override // r1.g1
    public void i() {
        this.f17133a.save();
    }

    @Override // r1.g1
    public void j(j3 j3Var, g3 g3Var) {
        Canvas canvas = this.f17133a;
        if (!(j3Var instanceof r0)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((r0) j3Var).r(), g3Var.l());
    }

    @Override // r1.g1
    public void k(q1.g gVar, g3 g3Var) {
        this.f17133a.saveLayer(gVar.h(), gVar.k(), gVar.i(), gVar.e(), g3Var.l(), 31);
    }

    @Override // r1.g1
    public void l() {
        j1.f17158a.a(this.f17133a, false);
    }

    @Override // r1.g1
    public void m(float[] fArr) {
        if (d3.a(fArr)) {
            return;
        }
        Matrix matrix = new Matrix();
        p0.a(matrix, fArr);
        this.f17133a.concat(matrix);
    }

    @Override // r1.g1
    public void n(long j10, float f10, g3 g3Var) {
        this.f17133a.drawCircle(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), f10, g3Var.l());
    }

    @Override // r1.g1
    public /* synthetic */ void o(q1.g gVar, int i10) {
        f1.a(this, gVar, i10);
    }

    @Override // r1.g1
    public void p(float f10, float f11, float f12, float f13, float f14, float f15, boolean z10, g3 g3Var) {
        this.f17133a.drawArc(f10, f11, f12, f13, f14, f15, z10, g3Var.l());
    }

    @Override // r1.g1
    public void q() {
        this.f17133a.restore();
    }

    @Override // r1.g1
    public void r(y2 y2Var, long j10, g3 g3Var) {
        this.f17133a.drawBitmap(o0.b(y2Var), Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), g3Var.l());
    }

    @Override // r1.g1
    public void s() {
        j1.f17158a.a(this.f17133a, true);
    }

    @Override // r1.g1
    public void t(y2 y2Var, long j10, long j11, long j12, long j13, g3 g3Var) {
        if (this.f17134b == null) {
            this.f17134b = new Rect();
            this.f17135c = new Rect();
        }
        Canvas canvas = this.f17133a;
        Bitmap bitmapB = o0.b(y2Var);
        Rect rect = this.f17134b;
        m9.t.b(rect);
        rect.left = f3.p.g(j10);
        rect.top = f3.p.h(j10);
        rect.right = f3.p.g(j10) + ((int) (j11 >> 32));
        rect.bottom = f3.p.h(j10) + ((int) (j11 & 4294967295L));
        y8.n0 n0Var = y8.n0.f23721a;
        Rect rect2 = this.f17135c;
        m9.t.b(rect2);
        rect2.left = f3.p.g(j12);
        rect2.top = f3.p.h(j12);
        rect2.right = f3.p.g(j12) + ((int) (j13 >> 32));
        rect2.bottom = f3.p.h(j12) + ((int) (j13 & 4294967295L));
        canvas.drawBitmap(bitmapB, rect, rect2, g3Var.l());
    }

    @Override // r1.g1
    public void u(float f10, float f11, float f12, float f13, g3 g3Var) {
        this.f17133a.drawRect(f10, f11, f12, f13, g3Var.l());
    }

    public final void v(Canvas canvas) {
        this.f17133a = canvas;
    }

    public final Region.Op w(int i10) {
        return n1.d(i10, n1.f17173a.a()) ? Region.Op.DIFFERENCE : Region.Op.INTERSECT;
    }
}
