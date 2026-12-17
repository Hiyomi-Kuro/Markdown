package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.s;
import h2.b0;
import h2.e0;
import h2.f0;
import j2.h0;
import j2.i0;
import y8.n0;
import z.p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class k extends k1.n.c implements i0 {
    private p0 D;

    public k(p0 p0Var) {
        this.D = p0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 f2(s sVar, int i10, int i11, s.a aVar) {
        s.a.K(aVar, sVar, i10, i11, 0.0f, 4, null);
        return n0.f23721a;
    }

    @Override // j2.i0
    public /* synthetic */ int H(h2.m mVar, h2.l lVar, int i10) {
        return h0.d(this, mVar, lVar, i10);
    }

    @Override // j2.i0
    public e0 f(androidx.compose.ui.layout.l lVar, b0 b0Var, long j10) {
        float fB = this.D.b(lVar.getLayoutDirection());
        float fC = this.D.c();
        float fD = this.D.d(lVar.getLayoutDirection());
        float fA = this.D.a();
        float f10 = 0;
        if (!((f3.i.l(fA, f3.i.m(f10)) >= 0) & (f3.i.l(fB, f3.i.m(f10)) >= 0) & (f3.i.l(fC, f3.i.m(f10)) >= 0) & (f3.i.l(fD, f3.i.m(f10)) >= 0))) {
            a0.a.a("Padding must be non-negative");
        }
        final int iB1 = lVar.b1(fB);
        int iB2 = lVar.b1(fD) + iB1;
        final int iB3 = lVar.b1(fC);
        int iB4 = lVar.b1(fA) + iB3;
        final s sVarT = b0Var.T(f3.c.i(j10, -iB2, -iB4));
        return f0.b(lVar, f3.c.g(j10, sVarT.E0() + iB2), f3.c.f(j10, sVarT.w0() + iB4), null, new l9.l() { // from class: androidx.compose.foundation.layout.j
            @Override // l9.l
            public final Object m(Object obj) {
                return k.f2(sVarT, iB1, iB3, (s.a) obj);
            }
        }, 4, null);
    }

    public final void g2(p0 p0Var) {
        this.D = p0Var;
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
