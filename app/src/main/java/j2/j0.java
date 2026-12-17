package j2;

import kotlin.io.ConstantsKt;
import r1.g3;
import r1.h3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class j0 extends __NativeAlias_h1_bf2635 {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final a f12482p0 = new a(null);

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private static final g3 f12483q0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private i0 f12484l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private f3.b f12485m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private __NativeAlias_x0_bf2635 f12486n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private androidx.compose.ui.layout.b f12487o0;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private final class b extends __NativeAlias_x0_bf2635 {
        public b() {
            super(j0.this);
        }

        @Override // j2.x0, h2.l
        public int B(int i10) {
            i0 i0VarU3 = j0.this.u3();
            __NativeAlias_x0_bf2635 x0VarR2 = j0.this.v3().r2();
            m9.t.b(x0VarR2);
            return i0VarU3.o(this, x0VarR2, i10);
        }

        @Override // j2.x0, h2.l
        public int R(int i10) {
            i0 i0VarU3 = j0.this.u3();
            __NativeAlias_x0_bf2635 x0VarR2 = j0.this.v3().r2();
            m9.t.b(x0VarR2);
            return i0VarU3.H(this, x0VarR2, i10);
        }

        @Override // j2.x0, h2.l
        public int S(int i10) {
            i0 i0VarU3 = j0.this.u3();
            __NativeAlias_x0_bf2635 x0VarR2 = j0.this.v3().r2();
            m9.t.b(x0VarR2);
            return i0VarU3.y(this, x0VarR2, i10);
        }

        @Override // h2.b0
        public androidx.compose.ui.layout.s T(long j10) {
            j0 j0Var = j0.this;
            M0(j10);
            j0Var.y3(f3.b.a(j10));
            i0 i0VarU3 = j0Var.u3();
            __NativeAlias_x0_bf2635 x0VarR2 = j0Var.v3().r2();
            m9.t.b(x0VarR2);
            Y1(i0VarU3.f(this, x0VarR2, j10));
            return this;
        }

        @Override // j2.w0
        public int W0(h2.a aVar) {
            int iB = k0.b(this, aVar);
            P1().u(aVar, iB);
            return iB;
        }

        @Override // j2.x0, h2.l
        public int m0(int i10) {
            i0 i0VarU3 = j0.this.u3();
            __NativeAlias_x0_bf2635 x0VarR2 = j0.this.v3().r2();
            m9.t.b(x0VarR2);
            return i0VarU3.u(this, x0VarR2, i10);
        }
    }

    static {
        g3 g3VarA = r1.q0.a();
        g3VarA.v(r1.o1.f17182b.b());
        g3VarA.x(1.0f);
        g3VarA.u(h3.f17145a.b());
        f12483q0 = g3VarA;
    }

    public j0(n0 n0Var, i0 i0Var) {
        super(n0Var);
        this.f12484l0 = i0Var;
        androidx.compose.ui.layout.b bVar = null;
        this.f12486n0 = n0Var.j0() != null ? new b() : null;
        if ((i0Var.B().D1() & __NativeAlias_j1_bf2635.a(ConstantsKt.MINIMUM_BLOCK_SIZE)) != 0) {
            m9.t.c(i0Var, "null cannot be cast to non-null type androidx.compose.ui.layout.ApproachLayoutModifierNode");
            androidx.appcompat.app.g0.a(i0Var);
            bVar = new androidx.compose.ui.layout.b(this, null);
        }
        this.f12487o0 = bVar;
    }

    public static final androidx.compose.ui.layout.b t3(j0 j) { return j.f12487o0; }

    private final void w3() {
        if (E1()) {
            return;
        }
        R2();
        androidx.compose.ui.layout.b bVar = this.f12487o0;
        if (bVar == null) {
            r1().i();
            v3().b3(false);
            return;
        }
        bVar.f();
        x1();
        __NativeAlias_x0_bf2635 x0VarR2 = r2();
        m9.t.b(x0VarR2);
        x0VarR2.S1();
        throw null;
    }

    @Override // h2.l
    public int B(int i10) {
        androidx.compose.ui.layout.b bVar = this.f12487o0;
        if (bVar == null) {
            return this.f12484l0.o(this, v3(), i10);
        }
        bVar.f();
        v3();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j2.h1, androidx.compose.ui.layout.s
    public void H0(long j10, float f10, l9.l lVar) {
        super.H0(j10, f10, lVar);
        w3();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j2.h1, androidx.compose.ui.layout.s
    public void I0(long j10, float f10, u1.c cVar) {
        super.I0(j10, f10, cVar);
        w3();
    }

    @Override // h2.l
    public int R(int i10) {
        androidx.compose.ui.layout.b bVar = this.f12487o0;
        if (bVar == null) {
            return this.f12484l0.H(this, v3(), i10);
        }
        bVar.f();
        v3();
        throw null;
    }

    @Override // h2.l
    public int S(int i10) {
        androidx.compose.ui.layout.b bVar = this.f12487o0;
        if (bVar == null) {
            return this.f12484l0.y(this, v3(), i10);
        }
        bVar.f();
        v3();
        throw null;
    }

    @Override // h2.b0
    public androidx.compose.ui.layout.s T(long j10) {
        if (n2()) {
            f3.b bVar = this.f12485m0;
            if (bVar == null) {
                throw new IllegalArgumentException("Lookahead constraints cannot be null in approach pass.");
            }
            j10 = bVar.q();
        }
        M0(j10);
        androidx.compose.ui.layout.b bVar2 = this.f12487o0;
        if (bVar2 == null) {
            c3(u3().f(this, v3(), j10));
            Q2();
            return this;
        }
        bVar2.f();
        bVar2.o();
        throw null;
    }

    @Override // j2.h1
    public void V2(r1.g1 g1Var, u1.c cVar) {
        __NativeAlias_h1_bf2635 h1VarX2;
        v3().d2(g1Var, cVar);
        if (!r0.b(q1()).getShowLayoutBounds() || (h1VarX2 = x2()) == null) {
            return;
        }
        if (f3.t.e(a(), h1VarX2.a()) && f3.p.f(h1VarX2.y1(), f3.p.f10005b.b())) {
            return;
        }
        e2(g1Var, f12483q0);
    }

    @Override // j2.w0
    public int W0(h2.a aVar) {
        __NativeAlias_x0_bf2635 x0VarR2 = r2();
        return x0VarR2 != null ? x0VarR2.O1(aVar) : k0.b(this, aVar);
    }

    @Override // j2.h1
    public void g2() {
        if (r2() == null) {
            z3(new b());
        }
    }

    @Override // h2.l
    public int m0(int i10) {
        androidx.compose.ui.layout.b bVar = this.f12487o0;
        if (bVar == null) {
            return this.f12484l0.u(this, v3(), i10);
        }
        bVar.f();
        v3();
        throw null;
    }

    @Override // j2.h1
    public __NativeAlias_x0_bf2635 r2() {
        return this.f12486n0;
    }

    public final i0 u3() {
        return this.f12484l0;
    }

    public final __NativeAlias_h1_bf2635 v3() {
        __NativeAlias_h1_bf2635 h1VarX2 = x2();
        m9.t.b(h1VarX2);
        return h1VarX2;
    }

    @Override // j2.h1
    public k1.n.c w2() {
        return this.f12484l0.B();
    }

    public final void x3(i0 i0Var) {
        if (!m9.t.a(i0Var, this.f12484l0)) {
            k1.n.c cVarB = i0Var.B();
            if ((cVarB.D1() & __NativeAlias_j1_bf2635.a(ConstantsKt.MINIMUM_BLOCK_SIZE)) != 0) {
                m9.t.c(i0Var, "null cannot be cast to non-null type androidx.compose.ui.layout.ApproachLayoutModifierNode");
                androidx.appcompat.app.g0.a(i0Var);
                androidx.compose.ui.layout.b bVar = this.f12487o0;
                if (bVar != null) {
                    androidx.appcompat.app.g0.a(i0Var);
                    bVar.u(null);
                } else {
                    androidx.appcompat.app.g0.a(i0Var);
                    bVar = new androidx.compose.ui.layout.b(this, null);
                }
                this.f12487o0 = bVar;
            } else {
                this.f12487o0 = null;
            }
        }
        this.f12484l0 = i0Var;
    }

    public final void y3(f3.b bVar) {
        this.f12485m0 = bVar;
    }

    protected void z3(__NativeAlias_x0_bf2635 x0Var) {
        this.f12486n0 = x0Var;
    }
}
