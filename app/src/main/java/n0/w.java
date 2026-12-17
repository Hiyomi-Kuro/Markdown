package n0;

import d0.r3;
import java.util.List;
import l1.z0;
import t2.v2;
import t2.w2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class w extends j2.n implements j2.f2 {
    private y2.f1 F;
    private y2.w0 G;
    private d0.__NativeAlias_p1_98c4c2 H;
    private boolean I;
    private boolean J;
    private boolean K;
    private y2.m0 L;
    private p0.n2 M;
    private y2.t N;
    private androidx.compose.ui.focus.k O;

    public w(y2.f1 f1Var, y2.w0 w0Var, d0.__NativeAlias_p1_98c4c2 p1Var, boolean z10, boolean z11, boolean z12, y2.m0 m0Var, p0.n2 n2Var, y2.t tVar, androidx.compose.ui.focus.k kVar) {
        this.F = f1Var;
        this.G = w0Var;
        this.H = p1Var;
        this.I = z10;
        this.J = z11;
        this.K = z12;
        this.L = m0Var;
        this.M = n2Var;
        this.N = tVar;
        this.O = kVar;
        n2Var.J0(new n(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A2(w wVar) {
        p0.n2.B(wVar.M, false, 1, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean B2(w wVar) {
        wVar.M.E();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean C2(w wVar) {
        wVar.M.s0();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean D2(w wVar, List list) {
        if (wVar.H.n() == null) {
            return false;
        }
        r3 r3VarN = wVar.H.n();
        m9.t.b(r3VarN);
        list.add(r3VarN.f());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean E2(w wVar, t2.e eVar) {
        wVar.J2(wVar.H, eVar.h(), wVar.I, wVar.J);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean F2(w wVar, q2.b0 b0Var, t2.e eVar) {
        if (wVar.I || !wVar.J) {
            return false;
        }
        y2.e1 e1VarJ = wVar.H.j();
        if (e1VarJ != null) {
            d0.k2.f8728a.j(z8.u.o(new y2.o(), new y2.a(eVar, 1)), wVar.H.s(), wVar.H.r(), e1VarJ);
        } else {
            wVar.H.r().m(new y2.w0(lc.p.t0(wVar.G.l(), v2.n(wVar.G.k()), v2.i(wVar.G.k()), eVar).toString(), w2.a(v2.n(wVar.G.k()) + eVar.length()), (v2) null, 4, (m9.k) null));
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean G2(w wVar, int i10, int i11, boolean z10) {
        if (!z10) {
            i10 = wVar.L.a(i10);
        }
        if (!z10) {
            i11 = wVar.L.a(i11);
        }
        if (!wVar.J) {
            return false;
        }
        if (i10 == v2.n(wVar.G.k()) && i11 == v2.i(wVar.G.k())) {
            return false;
        }
        if (Math.min(i10, i11) < 0 || Math.max(i10, i11) > wVar.G.i().length()) {
            wVar.M.J();
            return false;
        }
        if (z10 || i10 == i11) {
            wVar.M.J();
        } else {
            p0.n2.I(wVar.M, false, 1, null);
        }
        wVar.H.r().m(new y2.w0(wVar.G.i(), w2.b(i10, i11), (v2) null, 4, (m9.k) null));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean H2(w wVar) {
        wVar.H.p().m(y2.s.j(wVar.N.e()));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean I2(w wVar) {
        d0.r0.W(wVar.H, wVar.O, !wVar.I);
        return true;
    }

    private final void J2(d0.__NativeAlias_p1_98c4c2 p1Var, String str, boolean z10, boolean z11) {
        if (z10 || !z11) {
            return;
        }
        y2.e1 e1VarJ = p1Var.j();
        if (e1VarJ != null) {
            d0.k2.f8728a.j(z8.u.o(new y2.f(), new y2.a(str, 1)), p1Var.s(), p1Var.r(), e1VarJ);
        } else {
            p1Var.r().m(new y2.w0(str, w2.a(str.length()), (v2) null, 4, (m9.k) null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 L2(w wVar) {
        j2.l.j(wVar);
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 x2(w wVar) {
        j2.l.j(wVar);
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean y2(w wVar, t2.e eVar) {
        wVar.H.O(true);
        wVar.H.I(true);
        wVar.J2(wVar.H, eVar.h(), wVar.I, wVar.J);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z2(w wVar) {
        p0.n2.I(wVar.M, false, 1, null);
        return true;
    }

    public final void K2(y2.f1 f1Var, y2.w0 w0Var, d0.__NativeAlias_p1_98c4c2 p1Var, boolean z10, boolean z11, boolean z12, y2.m0 m0Var, p0.n2 n2Var, y2.t tVar, androidx.compose.ui.focus.k kVar) {
        boolean z13 = this.J;
        boolean z14 = false;
        boolean z15 = z13 && !this.I;
        boolean z16 = this.K;
        y2.t tVar2 = this.N;
        p0.n2 n2Var2 = this.M;
        if (z11 && !z10) {
            z14 = true;
        }
        this.F = f1Var;
        this.G = w0Var;
        this.H = p1Var;
        this.I = z10;
        this.J = z11;
        this.L = m0Var;
        this.M = n2Var;
        this.N = tVar;
        this.O = kVar;
        if (z11 != z13 || z14 != z15 || !m9.t.a(tVar, tVar2) || z12 != z16 || !v2.h(w0Var.k())) {
            j2.g2.b(this);
        }
        if (m9.t.a(n2Var, n2Var2)) {
            return;
        }
        n2Var.J0(new j(this));
    }

    @Override // j2.f2
    public /* synthetic */ boolean L() {
        return j2.e2.c(this);
    }

    @Override // j2.f2
    public void f0(final q2.b0 b0Var) {
        q2.z.K(b0Var, this.G.i());
        q2.z.H(b0Var, this.F.b());
        q2.z.T(b0Var, this.G.k());
        q2.z.E(b0Var, z0.f13606a.a());
        q2.z.n(b0Var, null, new o(this), 1, null);
        if (!this.J) {
            q2.z.g(b0Var);
        }
        if (this.K) {
            q2.z.u(b0Var);
        }
        boolean z10 = this.J && !this.I;
        q2.z.G(b0Var, z10);
        q2.z.j(b0Var, null, new q(this), 1, null);
        if (z10) {
            q2.z.S(b0Var, null, new r(this), 1, null);
            q2.z.l(b0Var, null, new s(this, b0Var), 1, null);
        }
        q2.z.O(b0Var, null, new t(this), 1, null);
        q2.z.r(b0Var, this.N.e(), null, new u(this), 2, null);
        q2.z.p(b0Var, null, new v(this), 1, null);
        q2.z.t(b0Var, null, new k(this), 1, null);
        if (!v2.h(this.G.k()) && !this.K) {
            q2.z.d(b0Var, null, new l(this), 1, null);
            if (this.J && !this.I) {
                q2.z.f(b0Var, null, new m(this), 1, null);
            }
        }
        if (!this.J || this.I) {
            return;
        }
        q2.z.w(b0Var, null, new p(this), 1, null);
    }

    @Override // j2.f2
    public boolean s1() {
        return true;
    }

    @Override // j2.f2
    public /* synthetic */ boolean t0() {
        return j2.e2.a(this);
    }

    public static boolean k2(w p) { return w.H2(p); }
    public static boolean l2(w p, t2.e value) { return w.E2(p, value); }
    public static boolean m2(w p) { return w.z2(p); }
    public static boolean n2(w p, q2.b0 state, t2.e value) { return w.F2(p, state, value); }
    public static boolean o2(w p) { return w.A2(p); }
    public static boolean p2(w p) { return w.B2(p); }
    public static boolean q2(w p) { return w.I2(p); }
    public static boolean r2(w p, t2.e value) { return w.y2(p, value); }
    public static boolean s2(w p, int start, int end, boolean fromUser) { return w.G2(p, start, end, fromUser); }
    public static boolean t2(w p, java.util.List values) { return w.D2(p, values); }
    public static y8.n0 u2(w p) { return w.L2(p); }
    public static boolean v2(w p) { return w.C2(p); }
    public static y8.n0 w2(w p) { return w.x2(p); }
}
