package j2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n0 f12571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f12572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f12573c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f12575e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f12576f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f12577g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f12578h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f12579i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f12580j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f12581k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f12582l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f12583m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f12584n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f12585o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private y0 f12587q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private n0.e f12574d = n0.e.Idle;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final a1 f12586p = new a1(this);

    public s0(n0 n0Var) {
        this.f12571a = n0Var;
    }

    public final int A() {
        return this.f12586p.E0();
    }

    public final void B() {
        this.f12586p.F1();
        y0 y0Var = this.f12587q;
        if (y0Var != null) {
            y0Var.D1();
        }
    }

    public final void C() {
        this.f12586p.W1(true);
        y0 y0Var = this.f12587q;
        if (y0Var != null) {
            y0Var.R1(true);
        }
    }

    public final void D() {
        this.f12586p.I1();
    }

    public final void E() {
        this.f12576f = true;
        this.f12577g = true;
    }

    public final void F() {
        this.f12575e = true;
    }

    public final void G() {
        this.f12586p.J1();
    }

    public final void H() {
        n0.e eVarF0 = this.f12571a.f0();
        if (eVarF0 == n0.e.LayingOut || eVarF0 == n0.e.LookaheadLayingOut) {
            if (this.f12586p.n1()) {
                O(true);
            } else {
                N(true);
            }
        }
        if (eVarF0 == n0.e.LookaheadLayingOut) {
            y0 y0Var = this.f12587q;
            if (y0Var == null || !y0Var.m1()) {
                S(true);
            } else {
                T(true);
            }
        }
    }

    public final void I() {
        this.f12587q = null;
        this.f12576f = false;
        this.f12575e = false;
    }

    public final void J(long j10) {
        y0 y0Var = this.f12587q;
        if (y0Var != null) {
            y0Var.N1(j10);
        }
    }

    public final void K() {
        a aVarH;
        this.f12586p.h().p();
        y0 y0Var = this.f12587q;
        if (y0Var == null || (aVarH = y0Var.h()) == null) {
            return;
        }
        aVarH.p();
    }

    public final void L(int i10) {
        int i11 = this.f12582l;
        this.f12582l = i10;
        if ((i11 == 0) != (i10 == 0)) {
            n0 n0VarZ0 = this.f12571a.z0();
            s0 s0VarD0 = n0VarZ0 != null ? n0VarZ0.d0() : null;
            if (s0VarD0 != null) {
                if (i10 == 0) {
                    s0VarD0.L(s0VarD0.f12582l - 1);
                } else {
                    s0VarD0.L(s0VarD0.f12582l + 1);
                }
            }
        }
    }

    public final void M(int i10) {
        int i11 = this.f12585o;
        this.f12585o = i10;
        if ((i11 == 0) != (i10 == 0)) {
            n0 n0VarZ0 = this.f12571a.z0();
            s0 s0VarD0 = n0VarZ0 != null ? n0VarZ0.d0() : null;
            if (s0VarD0 != null) {
                if (i10 == 0) {
                    s0VarD0.M(s0VarD0.f12585o - 1);
                } else {
                    s0VarD0.M(s0VarD0.f12585o + 1);
                }
            }
        }
    }

    public final void N(boolean z10) {
        if (this.f12581k != z10) {
            this.f12581k = z10;
            if (z10 && !this.f12580j) {
                L(this.f12582l + 1);
            } else {
                if (z10 || this.f12580j) {
                    return;
                }
                L(this.f12582l - 1);
            }
        }
    }

    public final void O(boolean z10) {
        if (this.f12580j != z10) {
            this.f12580j = z10;
            if (z10 && !this.f12581k) {
                L(this.f12582l + 1);
            } else {
                if (z10 || this.f12581k) {
                    return;
                }
                L(this.f12582l - 1);
            }
        }
    }

    public final void P(boolean z10) {
        this.f12572b = z10;
    }

    public final void Q(boolean z10) {
        this.f12573c = z10;
    }

    public final void R(n0.e eVar) {
        this.f12574d = eVar;
    }

    public final void S(boolean z10) {
        if (this.f12584n != z10) {
            this.f12584n = z10;
            if (z10 && !this.f12583m) {
                M(this.f12585o + 1);
            } else {
                if (z10 || this.f12583m) {
                    return;
                }
                M(this.f12585o - 1);
            }
        }
    }

    public final void T(boolean z10) {
        if (this.f12583m != z10) {
            this.f12583m = z10;
            if (z10 && !this.f12584n) {
                M(this.f12585o + 1);
            } else {
                if (z10 || this.f12584n) {
                    return;
                }
                M(this.f12585o - 1);
            }
        }
    }

    public final void U(boolean z10) {
        this.f12576f = z10;
    }

    public final void V(boolean z10) {
        this.f12577g = z10;
    }

    public final void W(boolean z10) {
        this.f12575e = z10;
    }

    public final void X(int i10) {
        this.f12578h = i10;
    }

    public final void Y(int i10) {
        this.f12579i = i10;
    }

    public final void Z() {
        n0 n0VarZ0;
        if (this.f12586p.c2() && (n0VarZ0 = this.f12571a.z0()) != null) {
            n0.H1(n0VarZ0, false, false, false, 7, null);
        }
        y0 y0Var = this.f12587q;
        if (y0Var == null || !y0Var.a2()) {
            return;
        }
        if (t0.a(this.f12571a)) {
            n0 n0VarZ1 = this.f12571a.z0();
            if (n0VarZ1 != null) {
                n0.H1(n0VarZ1, false, false, false, 7, null);
                return;
            }
            return;
        }
        n0 n0VarZ2 = this.f12571a.z0();
        if (n0VarZ2 != null) {
            n0.D1(n0VarZ2, false, false, false, 7, null);
        }
    }

    public final void a() {
        if (this.f12587q == null) {
            this.f12587q = new y0(this);
        }
    }

    public final b b() {
        return this.f12586p;
    }

    public final int c() {
        return this.f12582l;
    }

    public final int d() {
        return this.f12585o;
    }

    public final boolean e() {
        return this.f12581k;
    }

    public final boolean f() {
        return this.f12580j;
    }

    public final boolean g() {
        return this.f12572b;
    }

    public final boolean h() {
        return this.f12573c;
    }

    public final int i() {
        return this.f12586p.w0();
    }

    public final f3.b j() {
        return this.f12586p.m1();
    }

    public final f3.b k() {
        y0 y0Var = this.f12587q;
        if (y0Var != null) {
            return y0Var.l1();
        }
        return null;
    }

    public final n0 l() {
        return this.f12571a;
    }

    public final boolean m() {
        return this.f12586p.r1();
    }

    public final n0.e n() {
        return this.f12574d;
    }

    public final b o() {
        return this.f12587q;
    }

    public final boolean p() {
        return this.f12584n;
    }

    public final boolean q() {
        return this.f12583m;
    }

    public final boolean r() {
        return this.f12576f;
    }

    public final boolean s() {
        return this.f12577g;
    }

    public final boolean t() {
        return this.f12575e;
    }

    public final y0 u() {
        return this.f12587q;
    }

    public final a1 v() {
        return this.f12586p;
    }

    public final boolean w() {
        return this.f12586p.y1();
    }

    public final int x() {
        return this.f12578h;
    }

    public final int y() {
        return this.f12579i;
    }

    public final __NativeAlias_h1_bf2635 z() {
        return this.f12571a.s0().n();
    }
}
