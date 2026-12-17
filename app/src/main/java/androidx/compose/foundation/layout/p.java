package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.s;
import h2.b0;
import h2.e0;
import h2.f0;
import j2.i0;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class p extends k1.n.c implements i0 {
    private float D;
    private float E;

    public /* synthetic */ p(float f10, float f11, m9.k kVar) {
        this(f10, f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 f2(s sVar, s.a aVar) {
        s.a.P(aVar, sVar, 0, 0, 0.0f, 4, null);
        return n0.f23721a;
    }

    @Override // j2.i0
    public int H(h2.m mVar, h2.l lVar, int i10) {
        int iR = lVar.R(i10);
        int iB1 = !Float.isNaN(this.D) ? mVar.b1(this.D) : 0;
        return iR < iB1 ? iB1 : iR;
    }

    @Override // j2.i0
    public e0 f(androidx.compose.ui.layout.l lVar, b0 b0Var, long j10) {
        int iN;
        int iM;
        if (Float.isNaN(this.D) || f3.b.n(j10) != 0) {
            iN = f3.b.n(j10);
        } else {
            int iB1 = lVar.b1(this.D);
            iN = f3.b.l(j10);
            if (iB1 < 0) {
                iB1 = 0;
            }
            if (iB1 <= iN) {
                iN = iB1;
            }
        }
        int iL = f3.b.l(j10);
        if (Float.isNaN(this.E) || f3.b.m(j10) != 0) {
            iM = f3.b.m(j10);
        } else {
            int iB2 = lVar.b1(this.E);
            iM = f3.b.k(j10);
            int i10 = iB2 >= 0 ? iB2 : 0;
            if (i10 <= iM) {
                iM = i10;
            }
        }
        final s sVarT = b0Var.T(f3.c.a(iN, iL, iM, f3.b.k(j10)));
        return f0.b(lVar, sVarT.E0(), sVarT.w0(), null, new l9.l() { // from class: androidx.compose.foundation.layout.o
            @Override // l9.l
            public final Object m(Object obj) {
                return p.f2(sVarT, (s.a) obj);
            }
        }, 4, null);
    }

    public final void g2(float f10) {
        this.E = f10;
    }

    public final void h2(float f10) {
        this.D = f10;
    }

    @Override // j2.i0
    public int o(h2.m mVar, h2.l lVar, int i10) {
        int iB = lVar.B(i10);
        int iB1 = !Float.isNaN(this.E) ? mVar.b1(this.E) : 0;
        return iB < iB1 ? iB1 : iB;
    }

    @Override // j2.i0
    public int u(h2.m mVar, h2.l lVar, int i10) {
        int iM0 = lVar.m0(i10);
        int iB1 = !Float.isNaN(this.E) ? mVar.b1(this.E) : 0;
        return iM0 < iB1 ? iB1 : iM0;
    }

    @Override // j2.i0
    public int y(h2.m mVar, h2.l lVar, int i10) {
        int iS = lVar.S(i10);
        int iB1 = !Float.isNaN(this.D) ? mVar.b1(this.D) : 0;
        return iS < iB1 ? iB1 : iS;
    }

    private p(float f10, float f11) {
        this.D = f10;
        this.E = f11;
    }
}
