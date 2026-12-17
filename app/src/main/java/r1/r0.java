package r1;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class r0 implements j3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f17205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RectF f17206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float[] f17207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Matrix f17208e;

    public r0(Path path) {
        this.f17205b = path;
    }

    private final void s(q1.g gVar) {
        if (Float.isNaN(gVar.h()) || Float.isNaN(gVar.k()) || Float.isNaN(gVar.i()) || Float.isNaN(gVar.e())) {
            u0.d("Invalid rectangle, make sure no value is NaN");
        }
    }

    @Override // r1.j3
    public void a(j3 j3Var, long j10) {
        Path path = this.f17205b;
        if (!(j3Var instanceof r0)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        path.addPath(((r0) j3Var).r(), Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)));
    }

    @Override // r1.j3
    public void b(float f10, float f11, float f12, float f13) {
        this.f17205b.rQuadTo(f10, f11, f12, f13);
    }

    @Override // r1.j3
    public boolean c() {
        return this.f17205b.isConvex();
    }

    @Override // r1.j3
    public void close() {
        this.f17205b.close();
    }

    @Override // r1.j3
    public void d(float f10, float f11) {
        this.f17205b.rMoveTo(f10, f11);
    }

    @Override // r1.j3
    public void e(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f17205b.rCubicTo(f10, f11, f12, f13, f14, f15);
    }

    @Override // r1.j3
    public void f(int i10) {
        this.f17205b.setFillType(l3.d(i10, l3.f17169a.a()) ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
    }

    @Override // r1.j3
    public void g(float f10, float f11, float f12, float f13) {
        this.f17205b.quadTo(f10, f11, f12, f13);
    }

    @Override // r1.j3
    public q1.g getBounds() {
        if (this.f17206c == null) {
            this.f17206c = new RectF();
        }
        RectF rectF = this.f17206c;
        m9.t.b(rectF);
        this.f17205b.computeBounds(rectF, true);
        return new q1.g(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    @Override // r1.j3
    public int h() {
        return this.f17205b.getFillType() == Path.FillType.EVEN_ODD ? l3.f17169a.a() : l3.f17169a.b();
    }

    @Override // r1.j3
    public void i(q1.i iVar, j3.b bVar) {
        if (this.f17206c == null) {
            this.f17206c = new RectF();
        }
        RectF rectF = this.f17206c;
        m9.t.b(rectF);
        rectF.set(iVar.e(), iVar.g(), iVar.f(), iVar.a());
        if (this.f17207d == null) {
            this.f17207d = new float[8];
        }
        float[] fArr = this.f17207d;
        m9.t.b(fArr);
        fArr[0] = Float.intBitsToFloat((int) (iVar.h() >> 32));
        fArr[1] = Float.intBitsToFloat((int) (iVar.h() & 4294967295L));
        fArr[2] = Float.intBitsToFloat((int) (iVar.i() >> 32));
        fArr[3] = Float.intBitsToFloat((int) (iVar.i() & 4294967295L));
        fArr[4] = Float.intBitsToFloat((int) (iVar.c() >> 32));
        fArr[5] = Float.intBitsToFloat((int) (iVar.c() & 4294967295L));
        fArr[6] = Float.intBitsToFloat((int) (iVar.b() >> 32));
        fArr[7] = Float.intBitsToFloat((int) (iVar.b() & 4294967295L));
        Path path = this.f17205b;
        RectF rectF2 = this.f17206c;
        m9.t.b(rectF2);
        float[] fArr2 = this.f17207d;
        m9.t.b(fArr2);
        path.addRoundRect(rectF2, fArr2, u0.e(bVar));
    }

    @Override // r1.j3
    public boolean isEmpty() {
        return this.f17205b.isEmpty();
    }

    @Override // r1.j3
    public void j(float f10, float f11) {
        this.f17205b.moveTo(f10, f11);
    }

    @Override // r1.j3
    public void k(float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f17205b.cubicTo(f10, f11, f12, f13, f14, f15);
    }

    @Override // r1.j3
    public void l() {
        this.f17205b.rewind();
    }

    @Override // r1.j3
    public boolean m(j3 j3Var, j3 j3Var2, int i10) {
        Path.Op op;
        n3.a aVar = n3.f17176a;
        if (n3.f(i10, aVar.a())) {
            op = Path.Op.DIFFERENCE;
        } else if (n3.f(i10, aVar.b())) {
            op = Path.Op.INTERSECT;
        } else if (n3.f(i10, aVar.c())) {
            op = Path.Op.REVERSE_DIFFERENCE;
        } else {
            op = n3.f(i10, aVar.d()) ? Path.Op.UNION : Path.Op.XOR;
        }
        Path path = this.f17205b;
        if (!(j3Var instanceof r0)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path pathR = ((r0) j3Var).r();
        if (j3Var2 instanceof r0) {
            return path.op(pathR, ((r0) j3Var2).r(), op);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @Override // r1.j3
    public void n(long j10) {
        Matrix matrix = this.f17208e;
        if (matrix == null) {
            this.f17208e = new Matrix();
        } else {
            m9.t.b(matrix);
            matrix.reset();
        }
        Matrix matrix2 = this.f17208e;
        m9.t.b(matrix2);
        matrix2.setTranslate(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)));
        Path path = this.f17205b;
        Matrix matrix3 = this.f17208e;
        m9.t.b(matrix3);
        path.transform(matrix3);
    }

    @Override // r1.j3
    public void o(q1.g gVar, j3.b bVar) {
        s(gVar);
        if (this.f17206c == null) {
            this.f17206c = new RectF();
        }
        RectF rectF = this.f17206c;
        m9.t.b(rectF);
        rectF.set(gVar.h(), gVar.k(), gVar.i(), gVar.e());
        Path path = this.f17205b;
        RectF rectF2 = this.f17206c;
        m9.t.b(rectF2);
        path.addRect(rectF2, u0.e(bVar));
    }

    @Override // r1.j3
    public void p(float f10, float f11) {
        this.f17205b.rLineTo(f10, f11);
    }

    @Override // r1.j3
    public void q(float f10, float f11) {
        this.f17205b.lineTo(f10, f11);
    }

    public final Path r() {
        return this.f17205b;
    }

    @Override // r1.j3
    public void reset() {
        this.f17205b.reset();
    }

    public /* synthetic */ r0(Path path, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? new Path() : path);
    }
}
