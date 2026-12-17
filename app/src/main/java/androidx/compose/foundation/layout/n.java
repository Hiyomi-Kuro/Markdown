package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.s;
import h2.b0;
import h2.e0;
import h2.f0;
import j2.i0;
import kotlin.jvm.internal.IntCompanionObject;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class n extends k1.n.c implements i0 {
    private float D;
    private float E;
    private float F;
    private float G;
    private boolean H;

    public /* synthetic */ n(float f10, float f11, float f12, float f13, boolean z10, m9.k kVar) {
        this(f10, f11, f12, f13, z10);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0045  */
    private final long f2(f3.e eVar) {
        int iB1;
        int iB2;
        int iB3;
        int i10 = 0;
        if (Float.isNaN(this.F)) {
            iB1 = IntCompanionObject.MAX_VALUE;
        } else {
            iB1 = eVar.b1(this.F);
            if (iB1 < 0) {
                iB1 = 0;
            }
        }
        if (Float.isNaN(this.G)) {
            iB2 = IntCompanionObject.MAX_VALUE;
        } else {
            iB2 = eVar.b1(this.G);
            if (iB2 < 0) {
                iB2 = 0;
            }
        }
        if (Float.isNaN(this.D)) {
            iB3 = 0;
        } else {
            iB3 = eVar.b1(this.D);
            if (iB3 < 0) {
                iB3 = 0;
            }
            if (iB3 > iB1) {
                iB3 = iB1;
            }
            if (iB3 == Integer.MAX_VALUE) {
                iB3 = 0;
            }
        }
        if (!Float.isNaN(this.E)) {
            int iB4 = eVar.b1(this.E);
            if (iB4 < 0) {
                iB4 = 0;
            }
            if (iB4 > iB2) {
                iB4 = iB2;
            }
            if (iB4 != Integer.MAX_VALUE) {
                i10 = iB4;
            }
        }
        return f3.c.a(iB3, iB1, i10, iB2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 g2(s sVar, s.a aVar) {
        s.a.P(aVar, sVar, 0, 0, 0.0f, 4, null);
        return n0.f23721a;
    }

    @Override // j2.i0
    public int H(h2.m mVar, h2.l lVar, int i10) {
        long jF2 = f2(mVar);
        if (f3.b.j(jF2)) {
            return f3.b.l(jF2);
        }
        if (!this.H) {
            i10 = f3.c.f(jF2, i10);
        }
        return f3.c.g(jF2, lVar.R(i10));
    }

    @Override // j2.i0
    public e0 f(androidx.compose.ui.layout.l lVar, b0 b0Var, long j10) {
        int iN;
        int iL;
        int iM;
        int iK;
        long jA;
        long jF2 = f2(lVar);
        if (this.H) {
            jA = f3.c.e(j10, jF2);
        } else {
            if (Float.isNaN(this.D)) {
                iN = f3.b.n(j10);
                int iL2 = f3.b.l(jF2);
                if (iN > iL2) {
                    iN = iL2;
                }
            } else {
                iN = f3.b.n(jF2);
            }
            if (Float.isNaN(this.F)) {
                iL = f3.b.l(j10);
                int iN2 = f3.b.n(jF2);
                if (iL < iN2) {
                    iL = iN2;
                }
            } else {
                iL = f3.b.l(jF2);
            }
            if (Float.isNaN(this.E)) {
                iM = f3.b.m(j10);
                int iK2 = f3.b.k(jF2);
                if (iM > iK2) {
                    iM = iK2;
                }
            } else {
                iM = f3.b.m(jF2);
            }
            if (Float.isNaN(this.G)) {
                iK = f3.b.k(j10);
                int iM2 = f3.b.m(jF2);
                if (iK < iM2) {
                    iK = iM2;
                }
            } else {
                iK = f3.b.k(jF2);
            }
            jA = f3.c.a(iN, iL, iM, iK);
        }
        final s sVarT = b0Var.T(jA);
        return f0.b(lVar, sVarT.E0(), sVarT.w0(), null, new l9.l() { // from class: androidx.compose.foundation.layout.m
            @Override // l9.l
            public final Object m(Object obj) {
                return n.g2(sVarT, (s.a) obj);
            }
        }, 4, null);
    }

    public final void h2(boolean z10) {
        this.H = z10;
    }

    public final void i2(float f10) {
        this.G = f10;
    }

    public final void j2(float f10) {
        this.F = f10;
    }

    public final void k2(float f10) {
        this.E = f10;
    }

    public final void l2(float f10) {
        this.D = f10;
    }

    @Override // j2.i0
    public int o(h2.m mVar, h2.l lVar, int i10) {
        long jF2 = f2(mVar);
        if (f3.b.i(jF2)) {
            return f3.b.k(jF2);
        }
        if (!this.H) {
            i10 = f3.c.g(jF2, i10);
        }
        return f3.c.f(jF2, lVar.B(i10));
    }

    @Override // j2.i0
    public int u(h2.m mVar, h2.l lVar, int i10) {
        long jF2 = f2(mVar);
        if (f3.b.i(jF2)) {
            return f3.b.k(jF2);
        }
        if (!this.H) {
            i10 = f3.c.g(jF2, i10);
        }
        return f3.c.f(jF2, lVar.m0(i10));
    }

    @Override // j2.i0
    public int y(h2.m mVar, h2.l lVar, int i10) {
        long jF2 = f2(mVar);
        if (f3.b.j(jF2)) {
            return f3.b.l(jF2);
        }
        if (!this.H) {
            i10 = f3.c.f(jF2, i10);
        }
        return f3.c.g(jF2, lVar.S(i10));
    }

    private n(float f10, float f11, float f12, float f13, boolean z10) {
        this.D = f10;
        this.E = f11;
        this.F = f12;
        this.G = f13;
        this.H = z10;
    }
}
