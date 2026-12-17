package w1;

import androidx.compose.ui.platform.c2;
import x0.y;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r {
    public static final q a(q qVar, long j10, long j11, String str, androidx.compose.ui.graphics.d dVar, boolean z10) {
        qVar.u(j10);
        qVar.q(z10);
        qVar.r(dVar);
        qVar.v(j11);
        qVar.t(str);
        return qVar;
    }

    private static final androidx.compose.ui.graphics.d b(long j10, int i10) {
        if (j10 != 16) {
            return androidx.compose.ui.graphics.d.f2452b.a(j10, i10);
        }
        return null;
    }

    public static final c c(c cVar, n nVar) {
        int iV = nVar.v();
        for (int i10 = 0; i10 < iV; i10++) {
            p pVarH = nVar.h(i10);
            if (pVarH instanceof s) {
                g gVar = new g();
                s sVar = (s) pVarH;
                gVar.k(sVar.m());
                gVar.l(sVar.p());
                gVar.j(sVar.j());
                gVar.h(sVar.e());
                gVar.i(sVar.h());
                gVar.m(sVar.r());
                gVar.n(sVar.s());
                gVar.r(sVar.w());
                gVar.o(sVar.t());
                gVar.p(sVar.u());
                gVar.q(sVar.v());
                gVar.u(sVar.z());
                gVar.s(sVar.x());
                gVar.t(sVar.y());
                cVar.i(i10, gVar);
            } else if (pVarH instanceof n) {
                c cVar2 = new c();
                n nVar2 = (n) pVarH;
                cVar2.p(nVar2.m());
                cVar2.s(nVar2.s());
                cVar2.t(nVar2.t());
                cVar2.u(nVar2.u());
                cVar2.v(nVar2.w());
                cVar2.w(nVar2.x());
                cVar2.q(nVar2.p());
                cVar2.r(nVar2.r());
                cVar2.o(nVar2.j());
                c(cVar2, nVar2);
                cVar.i(i10, cVar2);
            }
        }
        return cVar;
    }

    public static final q d(f3.e eVar, d dVar, c cVar) {
        long jE = e(eVar, dVar.f(), dVar.e());
        return a(new q(cVar), jE, f(jE, dVar.m(), dVar.l()), dVar.h(), b(dVar.k(), dVar.j()), dVar.d());
    }

    private static final long e(f3.e eVar, float f10, float f11) {
        float fR0 = eVar.R0(f10);
        float fR1 = eVar.R0(f11);
        return q1.k.d((((long) Float.floatToRawIntBits(fR0)) << 32) | (((long) Float.floatToRawIntBits(fR1)) & 4294967295L));
    }

    private static final long f(long j10, float f10, float f11) {
        if (Float.isNaN(f10)) {
            f10 = Float.intBitsToFloat((int) (j10 >> 32));
        }
        if (Float.isNaN(f11)) {
            f11 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        }
        return q1.k.d((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L));
    }

    public static final q g(d dVar, x0.o oVar, int i10) {
        if (y.L()) {
            y.U(1413834416, i10, -1, "androidx.compose.ui.graphics.vector.rememberVectorPainter (VectorPainter.kt:169)");
        }
        f3.e eVar = (f3.e) oVar.A(c2.e());
        float fG = dVar.g();
        boolean zJ = oVar.j((((long) Float.floatToRawIntBits(eVar.getDensity())) & 4294967295L) | (Float.floatToRawIntBits(fG) << 32));
        Object objG = oVar.g();
        if (zJ || objG == x0.o.f22761a.a()) {
            c cVar = new c();
            c(cVar, dVar.i());
            n0 n0Var = n0.f23721a;
            objG = d(eVar, dVar, cVar);
            oVar.L(objG);
        }
        q qVar = (q) objG;
        if (y.L()) {
            y.T();
        }
        return qVar;
    }
}
