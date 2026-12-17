package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.s;
import f3.t;
import h2.b0;
import h2.e0;
import h2.f0;
import j2.h0;
import j2.i0;
import kotlin.jvm.internal.IntCompanionObject;
import y8.n0;
import z.x;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class r extends k1.n.c implements i0 {
    private x D;
    private boolean E;
    private l9.p F;

    public r(x xVar, boolean z10, l9.p pVar) {
        this.D = xVar;
        this.E = z10;
        this.F = pVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 f2(r rVar, int i10, s sVar, int i11, androidx.compose.ui.layout.l lVar, s.a aVar) {
        s.a.M(aVar, sVar, ((f3.p) rVar.F.u(t.b(t.c((((long) (i10 - sVar.E0())) << 32) | (((long) (i11 - sVar.w0())) & 4294967295L))), lVar.getLayoutDirection())).m(), 0.0f, 2, null);
        return n0.f23721a;
    }

    @Override // j2.i0
    public /* synthetic */ int H(h2.m mVar, h2.l lVar, int i10) {
        return h0.d(this, mVar, lVar, i10);
    }

    @Override // j2.i0
    public e0 f(final androidx.compose.ui.layout.l lVar, b0 b0Var, long j10) {
        x xVar = this.D;
        x xVar2 = x.Vertical;
        int iN = xVar != xVar2 ? 0 : f3.b.n(j10);
        x xVar3 = this.D;
        x xVar4 = x.Horizontal;
        int iM = xVar3 == xVar4 ? f3.b.m(j10) : 0;
        x xVar5 = this.D;
        int iK = IntCompanionObject.MAX_VALUE;
        int iL = (xVar5 == xVar2 || !this.E) ? f3.b.l(j10) : IntCompanionObject.MAX_VALUE;
        if (this.D == xVar4 || !this.E) {
            iK = f3.b.k(j10);
        }
        final s sVarT = b0Var.T(f3.c.a(iN, iL, iM, iK));
        final int iL2 = s9.g.l(sVarT.E0(), f3.b.n(j10), f3.b.l(j10));
        final int iL3 = s9.g.l(sVarT.w0(), f3.b.m(j10), f3.b.k(j10));
        return f0.b(lVar, iL2, iL3, null, new l9.l() { // from class: androidx.compose.foundation.layout.q
            @Override // l9.l
            public final Object m(Object obj) {
                return r.f2(r.this, iL2, sVarT, iL3, lVar, (s.a) obj);
            }
        }, 4, null);
    }

    public final void g2(l9.p pVar) {
        this.F = pVar;
    }

    public final void h2(x xVar) {
        this.D = xVar;
    }

    public final void i2(boolean z10) {
        this.E = z10;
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
