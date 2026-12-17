package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.s;
import h2.b0;
import h2.e0;
import h2.f0;
import j2.h0;
import j2.i0;
import y8.n0;
import z.x;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class b extends k1.n.c implements i0 {
    private x D;
    private float E;

    public b(x xVar, float f10) {
        this.D = xVar;
        this.E = f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 f2(s sVar, s.a aVar) {
        s.a.P(aVar, sVar, 0, 0, 0.0f, 4, null);
        return n0.f23721a;
    }

    @Override // j2.i0
    public /* synthetic */ int H(h2.m mVar, h2.l lVar, int i10) {
        return h0.d(this, mVar, lVar, i10);
    }

    @Override // j2.i0
    public e0 f(androidx.compose.ui.layout.l lVar, b0 b0Var, long j10) {
        int iN;
        int iL;
        int iK;
        int iK2;
        if (!f3.b.h(j10) || this.D == x.Vertical) {
            iN = f3.b.n(j10);
            iL = f3.b.l(j10);
        } else {
            int iRound = Math.round(f3.b.l(j10) * this.E);
            int iN2 = f3.b.n(j10);
            iN = f3.b.l(j10);
            if (iRound < iN2) {
                iRound = iN2;
            }
            if (iRound <= iN) {
                iN = iRound;
            }
            iL = iN;
        }
        if (!f3.b.g(j10) || this.D == x.Horizontal) {
            int iM = f3.b.m(j10);
            iK = f3.b.k(j10);
            iK2 = iM;
        } else {
            int iRound2 = Math.round(f3.b.k(j10) * this.E);
            int iM2 = f3.b.m(j10);
            iK2 = f3.b.k(j10);
            if (iRound2 < iM2) {
                iRound2 = iM2;
            }
            if (iRound2 <= iK2) {
                iK2 = iRound2;
            }
            iK = iK2;
        }
        final s sVarT = b0Var.T(f3.c.a(iN, iL, iK2, iK));
        return f0.b(lVar, sVarT.E0(), sVarT.w0(), null, new l9.l() { // from class: androidx.compose.foundation.layout.a
            @Override // l9.l
            public final Object m(Object obj) {
                return b.f2(sVarT, (s.a) obj);
            }
        }, 4, null);
    }

    public final void g2(x xVar) {
        this.D = xVar;
    }

    public final void h2(float f10) {
        this.E = f10;
    }

    @Override // j2.i0
    public /* synthetic */ int o(h2.m mVar, h2.l lVar, int i10) {
        return h0.a(this, mVar, lVar, i10);
    }

    @Override // j2.i0
    public /* synthetic */ int u(h2.m mVar, h2.l lVar, int i10) {
        return h0.c(this, mVar, lVar, i10);
    }

    @Override // j2.i0
    public /* synthetic */ int y(h2.m mVar, h2.l lVar, int i10) {
        return h0.b(this, mVar, lVar, i10);
    }
}
