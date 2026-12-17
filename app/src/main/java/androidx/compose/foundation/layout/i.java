package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.s;
import h2.b0;
import h2.e0;
import h2.f0;
import j2.h0;
import j2.i0;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class i extends k1.n.c implements i0 {
    private float D;
    private float E;
    private float F;
    private float G;
    private boolean H;

    public /* synthetic */ i(float f10, float f11, float f12, float f13, boolean z10, m9.k kVar) {
        this(f10, f11, f12, f13, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 f2(i iVar, s sVar, s.a aVar) {
        if (iVar.H) {
            s.a.P(aVar, sVar, aVar.b1(iVar.D), aVar.b1(iVar.E), 0.0f, 4, null);
        } else {
            s.a.K(aVar, sVar, aVar.b1(iVar.D), aVar.b1(iVar.E), 0.0f, 4, null);
        }
        return n0.f23721a;
    }

    @Override // j2.i0
    public /* synthetic */ int H(h2.m mVar, h2.l lVar, int i10) {
        return h0.d(this, mVar, lVar, i10);
    }

    @Override // j2.i0
    public e0 f(androidx.compose.ui.layout.l lVar, b0 b0Var, long j10) {
        int iB1 = lVar.b1(this.D) + lVar.b1(this.F);
        int iB2 = lVar.b1(this.E) + lVar.b1(this.G);
        final s sVarT = b0Var.T(f3.c.i(j10, -iB1, -iB2));
        return f0.b(lVar, f3.c.g(j10, sVarT.E0() + iB1), f3.c.f(j10, sVarT.w0() + iB2), null, new l9.l() { // from class: androidx.compose.foundation.layout.h
            @Override // l9.l
            public final Object m(Object obj) {
                return i.f2(i.this, sVarT, (s.a) obj);
            }
        }, 4, null);
    }

    public final void g2(float f10) {
        this.G = f10;
    }

    public final void h2(float f10) {
        this.F = f10;
    }

    public final void i2(boolean z10) {
        this.H = z10;
    }

    public final void j2(float f10) {
        this.D = f10;
    }

    public final void k2(float f10) {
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

    private i(float f10, float f11, float f12, float f13, boolean z10) {
        this.D = f10;
        this.E = f11;
        this.F = f12;
        this.G = f13;
        this.H = z10;
    }
}
