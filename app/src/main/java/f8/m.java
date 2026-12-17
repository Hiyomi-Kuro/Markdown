package f8;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f10292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f10293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f10294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f10295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f10296e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f10297f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f10298g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f10299h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f10300i;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f10301c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Matrix f10302d;

        a(List list, Matrix matrix) {
            this.f10301c = list;
            this.f10302d = matrix;
        }

        @Override // f8.m.g
        public void a(Matrix matrix, e8.a aVar, int i10, Canvas canvas) {
            Iterator it = this.f10301c.iterator();
            while (it.hasNext()) {
                ((g) it.next()).a(this.f10302d, aVar, i10, canvas);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final d f10304c;

        public b(d dVar) {
            this.f10304c = dVar;
        }

        @Override // f8.m.g
        public void a(Matrix matrix, e8.a aVar, int i10, Canvas canvas) {
            aVar.a(canvas, matrix, new RectF(this.f10304c.k(), this.f10304c.o(), this.f10304c.l(), this.f10304c.j()), i10, this.f10304c.m(), this.f10304c.n());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class c extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e f10305c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f10306d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f10307e;

        public c(e eVar, float f10, float f11) {
            this.f10305c = eVar;
            this.f10306d = f10;
            this.f10307e = f11;
        }

        @Override // f8.m.g
        public void a(Matrix matrix, e8.a aVar, int i10, Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f10305c.f10316c - this.f10307e, this.f10305c.f10315b - this.f10306d), 0.0f);
            this.f10319a.set(matrix);
            this.f10319a.preTranslate(this.f10306d, this.f10307e);
            this.f10319a.preRotate(c());
            aVar.b(canvas, this.f10319a, rectF, i10);
        }

        float c() {
            return (float) Math.toDegrees(Math.atan((this.f10305c.f10316c - this.f10307e) / (this.f10305c.f10315b - this.f10306d)));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class d extends f {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final RectF f10308h = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f10309b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f10310c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f10311d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f10312e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f10313f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f10314g;

        public d(float f10, float f11, float f12, float f13) {
            q(f10);
            u(f11);
            r(f12);
            p(f13);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float j() {
            return this.f10312e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float k() {
            return this.f10309b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float l() {
            return this.f10311d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float m() {
            return this.f10313f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float n() {
            return this.f10314g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float o() {
            return this.f10310c;
        }

        private void p(float f10) {
            this.f10312e = f10;
        }

        private void q(float f10) {
            this.f10309b = f10;
        }

        private void r(float f10) {
            this.f10311d = f10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(float f10) {
            this.f10313f = f10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t(float f10) {
            this.f10314g = f10;
        }

        private void u(float f10) {
            this.f10310c = f10;
        }

        @Override // f8.m.f
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f10317a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f10308h;
            rectF.set(k(), o(), l(), j());
            path.arcTo(rectF, m(), n(), false);
            path.transform(matrix);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class e extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f10315b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f10316c;

        @Override // f8.m.f
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f10317a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f10315b, this.f10316c);
            path.transform(matrix);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Matrix f10317a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static abstract class g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final Matrix f10318b = new Matrix();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Matrix f10319a = new Matrix();

        g() {
        }

        public abstract void a(Matrix matrix, e8.a aVar, int i10, Canvas canvas);

        public final void b(e8.a aVar, int i10, Canvas canvas) {
            a(f10318b, aVar, i10, canvas);
        }
    }

    public m() {
        n(0.0f, 0.0f);
    }

    private void b(float f10) {
        if (g() == f10) {
            return;
        }
        float fG = ((f10 - g()) + 360.0f) % 360.0f;
        if (fG > 180.0f) {
            return;
        }
        d dVar = new d(i(), j(), i(), j());
        dVar.s(g());
        dVar.t(fG);
        this.f10299h.add(new b(dVar));
        p(f10);
    }

    private void c(g gVar, float f10, float f11) {
        b(f10);
        this.f10299h.add(gVar);
        p(f11);
    }

    private float g() {
        return this.f10296e;
    }

    private float h() {
        return this.f10297f;
    }

    private void p(float f10) {
        this.f10296e = f10;
    }

    private void q(float f10) {
        this.f10297f = f10;
    }

    private void r(float f10) {
        this.f10294c = f10;
    }

    private void s(float f10) {
        this.f10295d = f10;
    }

    private void t(float f10) {
        this.f10292a = f10;
    }

    private void u(float f10) {
        this.f10293b = f10;
    }

    public void a(float f10, float f11, float f12, float f13, float f14, float f15) {
        d dVar = new d(f10, f11, f12, f13);
        dVar.s(f14);
        dVar.t(f15);
        this.f10298g.add(dVar);
        b bVar = new b(dVar);
        float f16 = f14 + f15;
        boolean z10 = f15 < 0.0f;
        if (z10) {
            f14 = (f14 + 180.0f) % 360.0f;
        }
        c(bVar, f14, z10 ? (180.0f + f16) % 360.0f : f16);
        double d10 = f16;
        r(((f10 + f12) * 0.5f) + (((f12 - f10) / 2.0f) * ((float) Math.cos(Math.toRadians(d10)))));
        s(((f11 + f13) * 0.5f) + (((f13 - f11) / 2.0f) * ((float) Math.sin(Math.toRadians(d10)))));
    }

    public void d(Matrix matrix, Path path) {
        int size = this.f10298g.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((f) this.f10298g.get(i10)).a(matrix, path);
        }
    }

    boolean e() {
        return this.f10300i;
    }

    g f(Matrix matrix) {
        b(h());
        return new a(new ArrayList(this.f10299h), new Matrix(matrix));
    }

    float i() {
        return this.f10294c;
    }

    float j() {
        return this.f10295d;
    }

    float k() {
        return this.f10292a;
    }

    float l() {
        return this.f10293b;
    }

    public void m(float f10, float f11) {
        e eVar = new e();
        eVar.f10315b = f10;
        eVar.f10316c = f11;
        this.f10298g.add(eVar);
        c cVar = new c(eVar, i(), j());
        c(cVar, cVar.c() + 270.0f, cVar.c() + 270.0f);
        r(f10);
        s(f11);
    }

    public void n(float f10, float f11) {
        o(f10, f11, 270.0f, 0.0f);
    }

    public void o(float f10, float f11, float f12, float f13) {
        t(f10);
        u(f11);
        r(f10);
        s(f11);
        p(f12);
        q((f12 + f13) % 360.0f);
        this.f10298g.clear();
        this.f10299h.clear();
        this.f10300i = false;
    }
}
