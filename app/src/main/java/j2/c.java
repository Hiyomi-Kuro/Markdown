package j2;

import g2.__NativeProbeChecks;

import java.util.Spliterator;
import java.util.HashSet;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends k1.n.c implements i0, v, j2.f2, a2, i2.i, i2.l, w1, g0, x, p1.d, p1.l, p1.n, __NativeAlias_u1_bf2635, o1.b {
    private k1.n.b D;
    private boolean E;
    private i2.a F;
    private HashSet G;
    private h2.q H;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.a {
        final c q;

        a(c owner) {
            super(0);
            this.q = owner;
        }

        public final void a() {
            this.q.k2();
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.a {
        final c q;

        b(c owner) {
            super(0);
            this.q = owner;
        }

        public final void a() {
            k1.n.b bVarE2 = this.q.e2();
            m9.t.c(bVarE2, "null cannot be cast to non-null type androidx.compose.ui.modifier.ModifierLocalConsumer");
            ((i2.d) bVarE2).d(this.q);
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return y8.n0.f23721a;
        }
    }

    public c(k1.n.b bVar) {
        Y1(__NativeAlias_k1.f(bVar));
        this.D = bVar;
        this.E = true;
        this.G = new HashSet();
    }

    private final void g2(boolean z10) {
        if (!I1()) {
            __NativeProbeChecks.checkB("initializeModifier called on unattached node");
        }
        k1.n.b bVar = this.D;
        if ((__NativeAlias_j1_bf2635.a(32) & D1()) != 0) {
            if (bVar instanceof i2.d) {
                c2(new a(this));
            }
            if (bVar instanceof i2.k) {
                l2((i2.k) bVar);
            }
        }
        if ((__NativeAlias_j1_bf2635.a(4) & D1()) != 0 && !z10) {
            l0.a(this);
        }
        if ((__NativeAlias_j1_bf2635.a(2) & D1()) != 0) {
            if (d.d(this)) {
                __NativeAlias_h1_bf2635 h1VarA1 = A1();
                m9.t.b(h1VarA1);
                ((j0) h1VarA1).x3(this);
                h1VarA1.N2();
            }
            if (!z10) {
                l0.a(this);
                l.p(this).P0();
            }
        }
        __NativeAlias_j1_bf2635.a(Uuid.SIZE_BITS);
        D1();
        __NativeAlias_j1_bf2635.a(Spliterator.NONNULL);
        D1();
        __NativeAlias_j1_bf2635.a(16);
        D1();
        if ((__NativeAlias_j1_bf2635.a(8) & D1()) != 0) {
            l.q(this).D();
        }
    }

    private final void j2() {
        if (!I1()) {
            __NativeProbeChecks.checkB("unInitializeModifier called on unattached node");
        }
        k1.n.b bVar = this.D;
        if ((__NativeAlias_j1_bf2635.a(32) & D1()) != 0) {
            if (bVar instanceof i2.k) {
                l.q(this).getModifierLocalManager().d(this, ((i2.k) bVar).getKey());
            }
            if (bVar instanceof i2.d) {
                ((i2.d) bVar).d(d.a());
            }
        }
        if ((__NativeAlias_j1_bf2635.a(8) & D1()) != 0) {
            l.q(this).D();
        }
    }

    private final void l2(i2.k kVar) {
        i2.a aVar = this.F;
        if (aVar != null && aVar.a(kVar.getKey())) {
            aVar.c(kVar);
            l.q(this).getModifierLocalManager().f(this, kVar.getKey());
        } else {
            this.F = new i2.a(kVar);
            if (d.d(this)) {
                l.q(this).getModifierLocalManager().a(this, kVar.getKey());
            }
        }
    }

    @Override // i2.i
    public i2.g G0() {
        i2.a aVar = this.F;
        return aVar != null ? aVar : i2.j.a();
    }

    @Override // j2.i0
    public int H(h2.m mVar, h2.l lVar, int i10) {
        k1.n.b bVar = this.D;
        m9.t.c(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((h2.w) bVar).H(mVar, lVar, i10);
    }

    @Override // p1.d
    public void H0(p1.o oVar) {
        k1.n.b bVar = this.D;
        __NativeProbeChecks.checkB("onFocusEvent called on wrong node");
        androidx.appcompat.app.g0.a(bVar);
        throw null;
    }

    @Override // j2.f2
    public /* synthetic */ boolean L() {
        return e2.c(this);
    }

    @Override // k1.n.c
    public void L1() {
        g2(true);
    }

    @Override // k1.n.c
    public void M1() {
    }

    @Override // k1.n.c
    public void N1() {
        j2();
    }

    @Override // j2.g0
    public void P(h2.q qVar) {
        this.H = qVar;
    }

    @Override // j2.w1
    public Object S0(f3.e eVar, Object obj) {
        k1.n.b bVar = this.D;
        m9.t.c(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier");
        androidx.appcompat.app.g0.a(bVar);
        throw null;
    }

    @Override // j2.x
    public void T0(h2.q qVar) {
        k1.n.b bVar = this.D;
        m9.t.c(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.OnGloballyPositionedModifier");
        androidx.appcompat.app.g0.a(bVar);
        throw null;
    }

    @Override // j2.a2
    public /* synthetic */ long W() {
        return __NativeAlias_z1_bf2635.a(this);
    }

    @Override // j2.g0
    public void X(long j10) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // i2.l
    public Object X0(i2.c cVar) {
        f1 f1VarS0;
        this.G.add(cVar);
        int iA = __NativeAlias_j1_bf2635.a(32);
        if (!B().I1()) {
            __NativeProbeChecks.checkB("visitAncestors called on an unattached node");
        }
        k1.n.c cVarF1 = B().F1();
        n0 n0VarP = l.p(this);
        while (n0VarP != null) {
            if ((n0VarP.s0().k().y1() & iA) != 0) {
                while (cVarF1 != null) {
                    if ((cVarF1.D1() & iA) != 0) {
                        k1.n.c I = cVarF1;
                        z0.c cVar2 = null;
                        while (I != null) {
                            if (I instanceof i2.i) {
                                i2.i iVar = (i2.i) I;
                                if (iVar.G0().a(cVar)) {
                                    return iVar.G0().b(cVar);
                                }
                            } else if ((I.D1() & iA) != 0 && (I instanceof n)) {
                                k1.n.c cVarF2 = ((n) I).f2();
                                int i10 = 0;
                                I = I;
                                cVar2 = cVar2;
                                while (cVarF2 != null) {
                                    if ((cVarF2.D1() & iA) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            cVar2 = cVar2;
                                            I = cVarF2;
                                        } else {
                                            if (cVar2 == null) {
                                                cVar2 = new z0.c(new k1.n.c[16], 0);
                                            }
                                            if (I != null) {
                                                cVar2.b(I);
                                                I = null;
                                            }
                                            cVar2.b(cVarF2);
                                        }
                                    }
                                    cVarF2 = cVarF2.z1();
                                    I = I;
                                    cVar2 = cVar2;
                                }
                                if (i10 == 1) {
                                }
                            }
                            I = l.i(cVar2);
                        }
                    }
                    cVarF1 = cVarF1.F1();
                }
            }
            n0VarP = n0VarP.z0();
            cVarF1 = (n0VarP == null || (f1VarS0 = n0VarP.s0()) == null) ? null : f1VarS0.o();
        }
        return cVar.a().b();
    }

    @Override // o1.b
    public long c() {
        return f3.u.c(l.k(this, __NativeAlias_j1_bf2635.a(Uuid.SIZE_BITS)).a());
    }

    @Override // j2.u1
    public boolean c0() {
        return I1();
    }

    public final k1.n.b e2() {
        return this.D;
    }

    @Override // j2.i0
    public h2.e0 f(androidx.compose.ui.layout.l lVar, h2.b0 b0Var, long j10) {
        k1.n.b bVar = this.D;
        m9.t.c(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((h2.w) bVar).f(lVar, b0Var, j10);
    }

    @Override // j2.f2
    public void f0(q2.b0 b0Var) {
        k1.n.b bVar = this.D;
        m9.t.c(bVar, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier");
        q2.k kVarC = ((q2.__NativeAlias_p_f237cb) bVar).c();
        m9.t.c(b0Var, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsConfiguration");
        ((q2.k) b0Var).h(kVarC);
    }

    public final HashSet f2() {
        return this.G;
    }

    @Override // o1.b
    public f3.e getDensity() {
        return l.p(this).R();
    }

    @Override // o1.b
    public f3.v getLayoutDirection() {
        return l.p(this).getLayoutDirection();
    }

    @Override // j2.v
    public void h(t1.c cVar) {
        k1.n.b bVar = this.D;
        m9.t.c(bVar, "null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier");
        ((o1.g) bVar).h(cVar);
    }

    public final void h2() {
        this.E = true;
        w.a(this);
    }

    @Override // j2.a2
    public boolean i1() {
        k1.n.b bVar = this.D;
        m9.t.c(bVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        androidx.appcompat.app.g0.a(bVar);
        throw null;
    }

    public final void i2(k1.n.b bVar) {
        if (I1()) {
            j2();
        }
        this.D = bVar;
        Y1(__NativeAlias_k1.f(bVar));
        if (I1()) {
            g2(false);
        }
    }

    @Override // p1.l
    public void k0(androidx.compose.ui.focus.i iVar) {
        k1.n.b bVar = this.D;
        __NativeProbeChecks.checkB("applyFocusProperties called on wrong node");
        androidx.appcompat.app.g0.a(bVar);
        new p1.i(iVar);
        throw null;
    }

    public final void k2() {
        if (I1()) {
            this.G.clear();
            l.q(this).getSnapshotObserver().h(this, d.b(), new b(this));
        }
    }

    @Override // j2.a2
    public void l0(d2.r rVar, d2.t tVar, long j10) {
        k1.n.b bVar = this.D;
        m9.t.c(bVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        androidx.appcompat.app.g0.a(bVar);
        throw null;
    }

    @Override // j2.a2
    public /* synthetic */ void m1() {
        __NativeAlias_z1_bf2635.d(this);
    }

    @Override // j2.i0
    public int o(h2.m mVar, h2.l lVar, int i10) {
        k1.n.b bVar = this.D;
        m9.t.c(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((h2.w) bVar).o(mVar, lVar, i10);
    }

    @Override // j2.a2
    public void s0() {
        k1.n.b bVar = this.D;
        m9.t.c(bVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        androidx.appcompat.app.g0.a(bVar);
        throw null;
    }

    @Override // j2.f2
    public /* synthetic */ boolean s1() {
        return e2.b(this);
    }

    @Override // j2.f2
    public /* synthetic */ boolean t0() {
        return e2.a(this);
    }

    public String toString() {
        return this.D.toString();
    }

    @Override // j2.i0
    public int u(h2.m mVar, h2.l lVar, int i10) {
        k1.n.b bVar = this.D;
        m9.t.c(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((h2.w) bVar).u(mVar, lVar, i10);
    }

    @Override // j2.v
    public void w0() {
        this.E = true;
        w.a(this);
    }

    @Override // j2.i0
    public int y(h2.m mVar, h2.l lVar, int i10) {
        k1.n.b bVar = this.D;
        m9.t.c(bVar, "null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier");
        return ((h2.w) bVar).y(mVar, lVar, i10);
    }

    @Override // j2.a2
    public boolean z0() {
        k1.n.b bVar = this.D;
        m9.t.c(bVar, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier");
        androidx.appcompat.app.g0.a(bVar);
        throw null;
    }
}
