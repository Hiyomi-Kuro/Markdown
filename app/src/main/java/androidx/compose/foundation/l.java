package androidx.compose.foundation;

import f3.v;
import j2.m1;
import j2.n;
import j2.__NativeAlias_n1_bf2635;
import m9.t;
import u.__NativeAlias_h1_51e698;
import u.i1;
import u.__NativeAlias_k1_51e698;
import w.__NativeAlias_b0_aff024;
import w.e1;
import w.g1;
import w.o0;
import w.__NativeAlias_x0_aff024;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class l extends n implements j2.h, m1 {
    private g1 F;
    private o0 G;
    private boolean H;
    private boolean I;
    private __NativeAlias_b0_aff024 J;
    private x.l K;
    private w.f L;
    private boolean M;
    private __NativeAlias_h1_51e698 N;
    private final boolean O;
    private e1 P;
    private j2.k Q;
    private i1 R;
    private __NativeAlias_h1_51e698 S;
    private boolean T;

    public l(g1 g1Var, o0 o0Var, boolean z10, boolean z11, __NativeAlias_b0_aff024 b0Var, x.l lVar, w.f fVar, boolean z12, __NativeAlias_h1_51e698 h1Var) {
        this.O = false;
        this.F = g1Var;
        this.G = o0Var;
        this.H = z10;
        this.I = z11;
        this.J = b0Var;
        this.K = lVar;
        this.L = fVar;
        this.M = z12;
        this.N = h1Var;
    }

    private final void l2() {
        j2.k kVar = this.Q;
        if (kVar != null) {
            if (kVar == null || kVar.B().I1()) {
                return;
            }
            e2(kVar);
            return;
        }
        if (this.M) {
            __NativeAlias_n1_bf2635.a(this, new l9.a() { // from class: androidx.compose.foundation.k
                @Override // l9.a
                public final Object b() {
                    return l.m2(l.this);
                }
            });
        }
        __NativeAlias_h1_51e698 h1VarN2 = n2();
        if (h1VarN2 != null) {
            j2.k kVarB = h1VarN2.B();
            if (kVarB.B().I1()) {
                return;
            }
            this.Q = e2(kVarB);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 m2(l lVar) {
        i1 i1Var = (i1) j2.i.a(lVar, __NativeAlias_k1_51e698.c());
        lVar.R = i1Var;
        lVar.S = i1Var != null ? i1Var.a() : null;
        return n0.f23721a;
    }

    @Override // k1.n.c
    public boolean G1() {
        return this.O;
    }

    @Override // k1.n.c
    public void L1() {
        this.T = o2();
        l2();
        if (this.P == null) {
            this.P = (e1) e2(new e1(this.F, n2(), this.J, this.G, this.H, this.T, this.K, this.L));
        }
    }

    @Override // k1.n.c
    public void N1() {
        j2.k kVar = this.Q;
        if (kVar != null) {
            h2(kVar);
        }
    }

    @Override // k1.n.c
    public void O1() {
        boolean zO2 = o2();
        if (this.T != zO2) {
            this.T = zO2;
            p2(this.F, this.G, this.M, n2(), this.H, this.I, this.J, this.K, this.L);
        }
    }

    @Override // j2.m1
    public void Y0() {
        i1 i1Var = (i1) j2.i.a(this, __NativeAlias_k1_51e698.c());
        if (t.a(i1Var, this.R)) {
            return;
        }
        this.R = i1Var;
        this.S = null;
        j2.k kVar = this.Q;
        if (kVar != null) {
            h2(kVar);
        }
        this.Q = null;
        l2();
        e1 e1Var = this.P;
        if (e1Var != null) {
            e1Var.W2(this.F, this.G, n2(), this.H, this.T, this.J, this.K, this.L);
        }
    }

    public final __NativeAlias_h1_51e698 n2() {
        return this.M ? this.S : this.N;
    }

    public final boolean o2() {
        v vVarO = v.Ltr;
        if (I1()) {
            vVarO = j2.l.o(this);
        }
        return __NativeAlias_x0_aff024.f21349a.a(vVarO, this.G, this.I);
    }

    public final void p2(g1 g1Var, o0 o0Var, boolean z10, __NativeAlias_h1_51e698 h1Var, boolean z11, boolean z12, __NativeAlias_b0_aff024 b0Var, x.l lVar, w.f fVar) {
        boolean z13;
        this.F = g1Var;
        this.G = o0Var;
        boolean z14 = true;
        if (this.M != z10) {
            this.M = z10;
            z13 = true;
        } else {
            z13 = false;
        }
        if (t.a(this.N, h1Var)) {
            z14 = false;
        } else {
            this.N = h1Var;
        }
        if (z13 || (z14 && !z10)) {
            j2.k kVar = this.Q;
            if (kVar != null) {
                h2(kVar);
            }
            this.Q = null;
            l2();
        }
        this.H = z11;
        this.I = z12;
        this.J = b0Var;
        this.K = lVar;
        this.L = fVar;
        this.T = o2();
        e1 e1Var = this.P;
        if (e1Var != null) {
            e1Var.W2(g1Var, o0Var, n2(), z11, this.T, b0Var, lVar, fVar);
        }
    }
}
