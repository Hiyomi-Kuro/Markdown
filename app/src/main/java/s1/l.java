package s1;

import r1.o1;
import r1.p1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f18089g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f18090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f18091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f18092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f18093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f18094e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float[] f18095f;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: s1.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0335a extends l {
            C0335a(c cVar, int i10) {
                super(cVar, cVar, i10, null);
            }

            @Override // s1.l
            public long a(long j10) {
                return j10;
            }
        }

        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final float[] b(c cVar, c cVar2, int i10) {
            if (!r.e(i10, r.f18117a.a())) {
                return null;
            }
            long jE = cVar.e();
            s1.b.a aVar = s1.b.f18022a;
            boolean zE = s1.b.e(jE, aVar.b());
            boolean zE2 = s1.b.e(cVar2.e(), aVar.b());
            if (zE && zE2) {
                return null;
            }
            if (!zE && !zE2) {
                return null;
            }
            if (!zE) {
                cVar = cVar2;
            }
            m9.t.c(cVar, "null cannot be cast to non-null type androidx.compose.ui.graphics.colorspace.Rgb");
            f0 f0Var = (f0) cVar;
            float[] fArrC = zE ? f0Var.F().c() : o.f18100a.c();
            float[] fArrC2 = zE2 ? f0Var.F().c() : o.f18100a.c();
            return new float[]{fArrC[0] / fArrC2[0], fArrC[1] / fArrC2[1], fArrC[2] / fArrC2[2]};
        }

        public final l c(c cVar) {
            return new C0335a(cVar, r.f18117a.c());
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends l {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final f0 f18096h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final f0 f18097i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final float[] f18098j;

        public /* synthetic */ b(f0 f0Var, f0 f0Var2, int i10, m9.k kVar) {
            this(f0Var, f0Var2, i10);
        }

        private final float[] b(f0 f0Var, f0 f0Var2, int i10) {
            if (d.f(f0Var.F(), f0Var2.F())) {
                return d.l(f0Var2.y(), f0Var.E());
            }
            float[] fArrE = f0Var.E();
            float[] fArrY = f0Var2.y();
            float[] fArrC = f0Var.F().c();
            float[] fArrC2 = f0Var2.F().c();
            j0 j0VarF = f0Var.F();
            o oVar = o.f18100a;
            if (!d.f(j0VarF, oVar.b())) {
                fArrE = d.l(d.e(s1.a.f18016b.a().b(), fArrC, oVar.f()), f0Var.E());
            }
            if (!d.f(f0Var2.F(), oVar.b())) {
                fArrY = d.k(d.l(d.e(s1.a.f18016b.a().b(), fArrC2, oVar.f()), f0Var2.E()));
            }
            if (r.e(i10, r.f18117a.a())) {
                fArrE = d.m(new float[]{fArrC[0] / fArrC2[0], fArrC[1] / fArrC2[1], fArrC[2] / fArrC2[2]}, fArrE);
            }
            return d.l(fArrY, fArrE);
        }

        @Override // s1.l
        public long a(long j10) {
            float fR = o1.r(j10);
            float fQ = o1.q(j10);
            float fO = o1.o(j10);
            float fN = o1.n(j10);
            float fA = (float) this.f18096h.w().a(fR);
            float fA2 = (float) this.f18096h.w().a(fQ);
            float fA3 = (float) this.f18096h.w().a(fO);
            float[] fArr = this.f18098j;
            return p1.a((float) this.f18097i.A().a((fArr[0] * fA) + (fArr[3] * fA2) + (fArr[6] * fA3)), (float) this.f18097i.A().a((fArr[1] * fA) + (fArr[4] * fA2) + (fArr[7] * fA3)), (float) this.f18097i.A().a((fArr[2] * fA) + (fArr[5] * fA2) + (fArr[8] * fA3)), fN, this.f18097i);
        }

        private b(f0 f0Var, f0 f0Var2, int i10) {
            super(f0Var, f0Var2, f0Var, f0Var2, i10, null, null);
            this.f18096h = f0Var;
            this.f18097i = f0Var2;
            this.f18098j = b(f0Var, f0Var2, i10);
        }
    }

    public /* synthetic */ l(c cVar, c cVar2, int i10, m9.k kVar) {
        this(cVar, cVar2, i10);
    }

    public long a(long j10) {
        float fR = o1.r(j10);
        float fQ = o1.q(j10);
        float fO = o1.o(j10);
        float fN = o1.n(j10);
        long jH = this.f18092c.h(fR, fQ, fO);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jH >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jH & 4294967295L));
        float fI = this.f18092c.i(fR, fQ, fO);
        float[] fArr = this.f18095f;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fI *= fArr[2];
        }
        float f10 = fIntBitsToFloat;
        return this.f18093d.j(f10, fIntBitsToFloat2, fI, fN, this.f18091b);
    }

    public /* synthetic */ l(c cVar, c cVar2, c cVar3, c cVar4, int i10, float[] fArr, m9.k kVar) {
        this(cVar, cVar2, cVar3, cVar4, i10, fArr);
    }

    private l(c cVar, c cVar2, c cVar3, c cVar4, int i10, float[] fArr) {
        this.f18090a = cVar;
        this.f18091b = cVar2;
        this.f18092c = cVar3;
        this.f18093d = cVar4;
        this.f18094e = i10;
        this.f18095f = fArr;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private static c __r808AdjustedSpace(c value) {
        return s1.b.e(value.e(), s1.b.f18022a.b())
                ? d.d(value, o.f18100a.b(), null, 2, null)
                : value;
    }

    private l(c cVar, c cVar2, int i10) {
        this(cVar, cVar2, __r808AdjustedSpace(cVar), __r808AdjustedSpace(cVar2),
                i10, f18089g.b(cVar, cVar2, i10), null);
    }
}
