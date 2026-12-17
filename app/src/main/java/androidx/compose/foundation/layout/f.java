package androidx.compose.foundation.layout;

import h2.b0;
import z.i0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class f extends e {
    private i0 D;
    private boolean E;

    public f(i0 i0Var, boolean z10) {
        this.D = i0Var;
        this.E = z10;
    }

    @Override // j2.i0
    public int H(h2.m mVar, h2.l lVar, int i10) {
        return this.D == i0.Min ? lVar.R(i10) : lVar.S(i10);
    }

    @Override // androidx.compose.foundation.layout.e
    public long f2(androidx.compose.ui.layout.l lVar, b0 b0Var, long j10) {
        int iR = this.D == i0.Min ? b0Var.R(f3.b.k(j10)) : b0Var.S(f3.b.k(j10));
        if (iR < 0) {
            iR = 0;
        }
        return f3.b.f9985b.d(iR);
    }

    @Override // androidx.compose.foundation.layout.e
    public boolean g2() {
        return this.E;
    }

    public void i2(boolean z10) {
        this.E = z10;
    }

    public final void j2(i0 i0Var) {
        this.D = i0Var;
    }

    @Override // j2.i0
    public int y(h2.m mVar, h2.l lVar, int i10) {
        return this.D == i0.Min ? lVar.R(i10) : lVar.S(i10);
    }
}
