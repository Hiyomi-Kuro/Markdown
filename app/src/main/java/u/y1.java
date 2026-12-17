package u;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class y1 extends k1.n.c implements j2.i0, j2.f2 {
    private e2 D;
    private boolean E;
    private boolean F;

    public y1(e2 e2Var, boolean z10, boolean z11) {
        this.D = e2Var;
        this.E = z10;
        this.F = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float i2(y1 y1Var) {
        return y1Var.D.r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float j2(y1 y1Var) {
        return y1Var.D.q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 k2(y1 y1Var, int i10, final androidx.compose.ui.layout.s sVar, androidx.compose.ui.layout.s.a aVar) {
        int iR = y1Var.D.r();
        if (iR < 0) {
            iR = 0;
        }
        if (iR > i10) {
            iR = i10;
        }
        int i11 = y1Var.E ? iR - i10 : -iR;
        boolean z10 = y1Var.F;
        final int i12 = z10 ? 0 : i11;
        final int i13 = z10 ? i11 : 0;
        aVar.c0(new l9.l() { // from class: u.x1
            @Override // l9.l
            public final Object m(Object obj) {
                return y1.l2(sVar, i12, i13, (androidx.compose.ui.layout.s.a) obj);
            }
        });
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 l2(androidx.compose.ui.layout.s sVar, int i10, int i11, androidx.compose.ui.layout.s.a aVar) {
        androidx.compose.ui.layout.s.a.T(aVar, sVar, i10, i11, 0.0f, null, 12, null);
        return y8.n0.f23721a;
    }

    @Override // j2.i0
    public int H(h2.m mVar, h2.l lVar, int i10) {
        if (this.F) {
            i10 = IntCompanionObject.MAX_VALUE;
        }
        return lVar.R(i10);
    }

    @Override // j2.f2
    public /* synthetic */ boolean L() {
        return j2.e2.c(this);
    }

    @Override // j2.i0
    public h2.e0 f(androidx.compose.ui.layout.l lVar, h2.b0 b0Var, long j10) {
        v.a(j10, this.F ? w.o0.Vertical : w.o0.Horizontal);
        final androidx.compose.ui.layout.s sVarT = b0Var.T(f3.b.d(j10, 0, this.F ? f3.b.l(j10) : IntCompanionObject.MAX_VALUE, 0, this.F ? IntCompanionObject.MAX_VALUE : f3.b.k(j10), 5, null));
        int iH = s9.g.h(sVarT.E0(), f3.b.l(j10));
        int iH2 = s9.g.h(sVarT.w0(), f3.b.k(j10));
        int iW0 = sVarT.w0() - iH2;
        int iE0 = sVarT.E0() - iH;
        if (!this.F) {
            iW0 = iE0;
        }
        final int resolvedWidth = iW0;
        this.D.t(iW0);
        this.D.v(this.F ? iH2 : iH);
        return h2.f0.b(lVar, iH, iH2, null, new l9.l() { // from class: u.u1
            @Override // l9.l
            public final Object m(Object obj) {
                return y1.k2(y1.this, resolvedWidth, sVarT, (androidx.compose.ui.layout.s.a) obj);
            }
        }, 4, null);
    }

    @Override // j2.f2
    public void f0(q2.b0 b0Var) {
        q2.z.X(b0Var, true);
        q2.h hVar = new q2.h(new l9.a() { // from class: u.v1
            @Override // l9.a
            public final Object b() {
                return Float.valueOf(y1.i2(y1.this));
            }
        }, new l9.a() { // from class: u.w1
            @Override // l9.a
            public final Object b() {
                return Float.valueOf(y1.j2(y1.this));
            }
        }, this.E);
        if (this.F) {
            q2.z.Y(b0Var, hVar);
        } else {
            q2.z.J(b0Var, hVar);
        }
    }

    public final void m2(boolean z10) {
        this.E = z10;
    }

    public final void n2(e2 e2Var) {
        this.D = e2Var;
    }

    @Override // j2.i0
    public int o(h2.m mVar, h2.l lVar, int i10) {
        if (!this.F) {
            i10 = IntCompanionObject.MAX_VALUE;
        }
        return lVar.B(i10);
    }

    public final void o2(boolean z10) {
        this.F = z10;
    }

    @Override // j2.f2
    public /* synthetic */ boolean s1() {
        return j2.e2.b(this);
    }

    @Override // j2.f2
    public /* synthetic */ boolean t0() {
        return j2.e2.a(this);
    }

    @Override // j2.i0
    public int u(h2.m mVar, h2.l lVar, int i10) {
        if (!this.F) {
            i10 = IntCompanionObject.MAX_VALUE;
        }
        return lVar.m0(i10);
    }

    @Override // j2.i0
    public int y(h2.m mVar, h2.l lVar, int i10) {
        if (this.F) {
            i10 = IntCompanionObject.MAX_VALUE;
        }
        return lVar.S(i10);
    }
}
