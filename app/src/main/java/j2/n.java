package j2;

import g2.__NativeProbeChecks;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n extends k1.n.c {
    private final int D = __NativeAlias_k1.g(this);
    private k1.n.c E;

    private final void i2(int i10, boolean z10) {
        k1.n.c cVarZ1;
        int iD1 = D1();
        Y1(i10);
        if (iD1 != i10) {
            if (l.h(this)) {
                T1(i10);
            }
            if (I1()) {
                k1.n.c cVarB = B();
                k1.n.c cVarF1 = this;
                while (cVarF1 != null) {
                    i10 |= cVarF1.D1();
                    cVarF1.Y1(i10);
                    if (cVarF1 == cVarB) {
                        break;
                    } else {
                        cVarF1 = cVarF1.F1();
                    }
                }
                if (z10 && cVarF1 == cVarB) {
                    i10 = __NativeAlias_k1.h(cVarB);
                    cVarB.Y1(i10);
                }
                int iY1 = i10 | ((cVarF1 == null || (cVarZ1 = cVarF1.z1()) == null) ? 0 : cVarZ1.y1());
                while (cVarF1 != null) {
                    iY1 |= cVarF1.D1();
                    cVarF1.T1(iY1);
                    cVarF1 = cVarF1.F1();
                }
            }
        }
    }

    private final void j2(int i10, k1.n.c cVar) {
        int iD1 = D1();
        if ((i10 & __NativeAlias_j1_bf2635.a(2)) == 0 || (__NativeAlias_j1_bf2635.a(2) & iD1) == 0 || (this instanceof i0)) {
            return;
        }
        __NativeProbeChecks.checkB("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + cVar);
    }

    @Override // k1.n.c
    public void J1() {
        super.J1();
        for (k1.n.c cVarF2 = f2(); cVarF2 != null; cVarF2 = cVarF2.z1()) {
            cVarF2.d2(A1());
            if (!cVarF2.I1()) {
                cVarF2.J1();
            }
        }
    }

    @Override // k1.n.c
    public void K1() {
        for (k1.n.c cVarF2 = f2(); cVarF2 != null; cVarF2 = cVarF2.z1()) {
            cVarF2.K1();
        }
        super.K1();
    }

    @Override // k1.n.c
    public void Q1() {
        super.Q1();
        for (k1.n.c cVarF2 = f2(); cVarF2 != null; cVarF2 = cVarF2.z1()) {
            cVarF2.Q1();
        }
    }

    @Override // k1.n.c
    public void R1() {
        for (k1.n.c cVarF2 = f2(); cVarF2 != null; cVarF2 = cVarF2.z1()) {
            cVarF2.R1();
        }
        super.R1();
    }

    @Override // k1.n.c
    public void S1() {
        super.S1();
        for (k1.n.c cVarF2 = f2(); cVarF2 != null; cVarF2 = cVarF2.z1()) {
            cVarF2.S1();
        }
    }

    @Override // k1.n.c
    public void U1(k1.n.c cVar) {
        super.U1(cVar);
        for (k1.n.c cVarF2 = f2(); cVarF2 != null; cVarF2 = cVarF2.z1()) {
            cVarF2.U1(cVar);
        }
    }

    @Override // k1.n.c
    public void d2(__NativeAlias_h1_bf2635 h1Var) {
        super.d2(h1Var);
        for (k1.n.c cVarF2 = f2(); cVarF2 != null; cVarF2 = cVarF2.z1()) {
            cVarF2.d2(h1Var);
        }
    }

    protected final k e2(k kVar) {
        k1.n.c cVarB = kVar.B();
        if (cVarB != kVar) {
            k1.n.c cVar = kVar instanceof k1.n.c ? (k1.n.c) kVar : null;
            k1.n.c cVarF1 = cVar != null ? cVar.F1() : null;
            if (cVarB == B() && m9.t.a(cVarF1, this)) {
                return kVar;
            }
            throw new IllegalStateException("Cannot delegate to an already delegated node");
        }
        if (cVarB.I1()) {
            __NativeProbeChecks.checkB("Cannot delegate to an already attached node");
        }
        cVarB.U1(B());
        int iD1 = D1();
        int iH = __NativeAlias_k1.h(cVarB);
        cVarB.Y1(iH);
        j2(iH, cVarB);
        cVarB.V1(this.E);
        this.E = cVarB;
        cVarB.a2(this);
        i2(D1() | iH, false);
        if (I1()) {
            if ((iH & __NativeAlias_j1_bf2635.a(2)) == 0 || (iD1 & __NativeAlias_j1_bf2635.a(2)) != 0) {
                d2(A1());
            } else {
                f1 f1VarS0 = l.p(this).s0();
                B().d2(null);
                f1VarS0.C();
            }
            cVarB.J1();
            cVarB.R1();
            __NativeAlias_k1.a(cVarB);
        }
        return kVar;
    }

    public final k1.n.c f2() {
        return this.E;
    }

    public final int g2() {
        return this.D;
    }

    protected final void h2(k kVar) {
        k1.n.c cVar = null;
        for (k1.n.c cVarZ1 = this.E; cVarZ1 != null; cVarZ1 = cVarZ1.z1()) {
            if (cVarZ1 == kVar) {
                if (cVarZ1.I1()) {
                    __NativeAlias_k1.d(cVarZ1);
                    cVarZ1.S1();
                    cVarZ1.K1();
                }
                cVarZ1.U1(cVarZ1);
                cVarZ1.T1(0);
                if (cVar == null) {
                    this.E = cVarZ1.z1();
                } else {
                    cVar.V1(cVarZ1.z1());
                }
                cVarZ1.V1(null);
                cVarZ1.a2(null);
                int iD1 = D1();
                int iH = __NativeAlias_k1.h(this);
                i2(iH, true);
                if (I1() && (iD1 & __NativeAlias_j1_bf2635.a(2)) != 0 && (__NativeAlias_j1_bf2635.a(2) & iH) == 0) {
                    f1 f1VarS0 = l.p(this).s0();
                    B().d2(null);
                    f1VarS0.C();
                    return;
                }
                return;
            }
            cVar = cVarZ1;
        }
        throw new IllegalStateException(("Could not find delegate: " + kVar).toString());
    }
}
