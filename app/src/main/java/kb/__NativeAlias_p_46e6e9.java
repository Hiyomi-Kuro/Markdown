package kb;

import cc.x;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import m9.p0;
import yb.c1;
import yb.r0;
import yb.t1;
import yb.u1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class __NativeAlias_p_46e6e9 implements zb.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f13429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zb.e.a f13430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zb.g f13431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final zb.f f13432d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l9.p f13433e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends t1 {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ __NativeAlias_p_46e6e9 f13434l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(boolean z10, boolean z11, boolean z12, __NativeAlias_p_46e6e9 pVar, zb.f fVar, zb.g gVar) {
            super(z10, z11, z12, true, pVar, fVar, gVar);
            this.f13434l = pVar;
        }

        @Override // yb.t1
        public boolean f(cc.i iVar, cc.i iVar2) {
            m9.t.e(iVar, "subType");
            m9.t.e(iVar2, "superType");
            if (!(iVar instanceof r0)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (iVar2 instanceof r0) {
                return ((Boolean) this.f13434l.f13433e.u(iVar, iVar2)).booleanValue();
            }
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public __NativeAlias_p_46e6e9(Map map, zb.e.a aVar, zb.g gVar, zb.f fVar, l9.p pVar) {
        m9.t.e(aVar, "equalityAxioms");
        m9.t.e(gVar, "kotlinTypeRefiner");
        m9.t.e(fVar, "kotlinTypePreparator");
        this.f13429a = map;
        this.f13430b = aVar;
        this.f13431c = gVar;
        this.f13432d = fVar;
        this.f13433e = pVar;
    }

    private final boolean T0(u1 u1Var, u1 u1Var2) {
        if (this.f13430b.a(u1Var, u1Var2)) {
            return true;
        }
        Map map = this.f13429a;
        if (map == null) {
            return false;
        }
        u1 u1Var3 = (u1) map.get(u1Var);
        u1 u1Var4 = (u1) this.f13429a.get(u1Var2);
        return (u1Var3 != null && m9.t.a(u1Var3, u1Var2)) || (u1Var4 != null && m9.t.a(u1Var4, u1Var));
    }

    @Override // cc.s
    public /* bridge */ boolean A(cc.p pVar) {
        return zb.b.a.K(this, pVar);
    }

    @Override // cc.s
    public boolean B(cc.p pVar, cc.p pVar2) {
        m9.t.e(pVar, "c1");
        m9.t.e(pVar2, "c2");
        if (!(pVar instanceof u1)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (pVar2 instanceof u1) {
            return zb.b.a.a(this, pVar, pVar2) || T0((u1) pVar, (u1) pVar2);
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    @Override // yb.g2
    public /* bridge */ boolean B0(cc.i iVar) {
        return zb.b.a.I(this, iVar);
    }

    @Override // yb.g2
    public /* bridge */ cc.i C(cc.q qVar) {
        return zb.b.a.v(this, qVar);
    }

    @Override // cc.s
    public /* bridge */ cc.e C0(cc.j jVar) {
        return zb.b.a.f(this, jVar);
    }

    @Override // cc.s
    public /* bridge */ boolean D(cc.j jVar) {
        return b1(jVar);
    }

    @Override // cc.s
    public /* bridge */ cc.m D0(cc.c cVar) {
        return zb.b.a.o0(this, cVar);
    }

    @Override // cc.s
    public /* bridge */ cc.i E(cc.i iVar) {
        return k1(iVar);
    }

    @Override // yb.g2
    public /* bridge */ boolean E0(cc.p pVar) {
        return zb.b.a.f0(this, pVar);
    }

    @Override // cc.s
    public /* bridge */ boolean F(cc.j jVar) {
        return h1(jVar);
    }

    @Override // cc.s
    public /* bridge */ int F0(cc.p pVar) {
        return zb.b.a.m0(this, pVar);
    }

    @Override // cc.s
    public /* bridge */ cc.p G(cc.q qVar) {
        return zb.b.a.x(this, qVar);
    }

    @Override // cc.s
    public /* bridge */ cc.b G0(cc.d dVar) {
        return zb.b.a.l(this, dVar);
    }

    @Override // cc.s
    public /* bridge */ cc.i H(cc.i iVar, boolean z10) {
        return zb.b.a.w0(this, iVar, z10);
    }

    @Override // cc.o
    public t1 H0(boolean z10, boolean z11, boolean z12) {
        if (this.f13433e != null) {
            return new a(z10, z11, z12, this, this.f13432d, this.f13431c);
        }
        return zb.a.a(z10, z11, this, this.f13432d, this.f13431c);
    }

    @Override // cc.s
    public /* bridge */ boolean I(cc.j jVar) {
        return zb.b.a.d0(this, jVar);
    }

    @Override // cc.s
    public /* bridge */ cc.q I0(cc.p pVar, int i10) {
        return zb.b.a.r(this, pVar, i10);
    }

    @Override // yb.g2
    public /* bridge */ cc.i J(cc.i iVar) {
        return l1(iVar);
    }

    @Override // cc.s
    public /* bridge */ x J0(cc.q qVar) {
        return zb.b.a.C(this, qVar);
    }

    @Override // cc.s
    public /* bridge */ boolean K(cc.p pVar) {
        return zb.b.a.J(this, pVar);
    }

    @Override // cc.s
    public /* bridge */ cc.i K0(cc.d dVar) {
        return zb.b.a.h0(this, dVar);
    }

    @Override // cc.s
    public /* bridge */ boolean L(cc.d dVar) {
        return zb.b.a.V(this, dVar);
    }

    @Override // yb.g2
    public /* bridge */ cc.k L0(cc.i iVar) {
        return zb.b.a.c(this, iVar);
    }

    @Override // cc.s
    public /* bridge */ boolean M(cc.i iVar) {
        return f1(iVar);
    }

    @Override // cc.s
    public /* bridge */ Collection M0(cc.p pVar) {
        return zb.b.a.r0(this, pVar);
    }

    @Override // cc.s
    public /* bridge */ List N(cc.j jVar, cc.p pVar) {
        return W0(jVar, pVar);
    }

    @Override // cc.s
    public /* bridge */ boolean N0(cc.i iVar) {
        return zb.b.a.S(this, iVar);
    }

    @Override // cc.s
    public /* bridge */ cc.k O(cc.e eVar) {
        return zb.b.a.l0(this, eVar);
    }

    @Override // cc.s
    public /* bridge */ cc.g O0(cc.i iVar) {
        return zb.b.a.h(this, iVar);
    }

    @Override // cc.s
    public /* bridge */ boolean P(cc.i iVar) {
        return e1(iVar);
    }

    @Override // cc.s
    public /* bridge */ cc.l P0(cc.j jVar) {
        return zb.b.a.d(this, jVar);
    }

    @Override // cc.s
    public /* bridge */ boolean Q(cc.k kVar) {
        return zb.b.a.W(this, kVar);
    }

    @Override // yb.g2
    public /* bridge */ boolean Q0(cc.i iVar, gb.c cVar) {
        return zb.b.a.D(this, iVar, cVar);
    }

    @Override // cc.s
    public /* bridge */ boolean R(cc.i iVar) {
        return zb.b.a.e0(this, iVar);
    }

    @Override // yb.g2
    public /* bridge */ z9.l R0(cc.p pVar) {
        return zb.b.a.t(this, pVar);
    }

    @Override // cc.s
    public /* bridge */ boolean S(cc.j jVar) {
        return d1(jVar);
    }

    @Override // cc.s
    public /* bridge */ cc.j T(cc.i iVar) {
        return p1(iVar);
    }

    @Override // cc.s
    public /* bridge */ cc.m U(cc.i iVar) {
        return zb.b.a.j(this, iVar);
    }

    @Override // cc.s
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public /* bridge */ c1 A0(cc.j jVar, cc.b bVar) {
        return zb.b.a.k(this, jVar, bVar);
    }

    @Override // cc.s
    public /* bridge */ cc.m V(cc.j jVar, int i10) {
        return Y0(jVar, i10);
    }

    public cc.d V0(cc.j jVar) {
        m9.t.e(jVar, "<this>");
        return e(k(jVar));
    }

    @Override // cc.s
    public /* bridge */ boolean W(cc.j jVar) {
        return zb.b.a.c0(this, jVar);
    }

    public List W0(cc.j jVar, cc.p pVar) {
        m9.t.e(jVar, "<this>");
        m9.t.e(pVar, "constructor");
        return null;
    }

    @Override // cc.s
    public /* bridge */ boolean X(cc.p pVar) {
        return zb.b.a.H(this, pVar);
    }

    public cc.m X0(cc.l lVar, int i10) {
        m9.t.e(lVar, "<this>");
        if (lVar instanceof cc.k) {
            return x((cc.i) lVar, i10);
        }
        if (lVar instanceof cc.a) {
            Object e10 = ((cc.a) lVar).get(i10);
            m9.t.d(e10, "get(...)");
            return (cc.m) e10;
        }
        throw new IllegalStateException(("unknown type argument list type: " + lVar + ", " + p0.b(lVar.getClass())).toString());
    }

    @Override // cc.s
    public /* bridge */ cc.i Y(cc.m mVar) {
        return zb.b.a.w(this, mVar);
    }

    public cc.m Y0(cc.j jVar, int i10) {
        m9.t.e(jVar, "<this>");
        if (i10 < 0 || i10 >= z0(jVar)) {
            return null;
        }
        return x(jVar, i10);
    }

    @Override // cc.s
    public /* bridge */ t1.c Z(cc.j jVar) {
        return zb.b.a.q0(this, jVar);
    }

    public boolean Z0(cc.i iVar) {
        m9.t.e(iVar, "<this>");
        return v0(l0(iVar)) != v0(T(iVar));
    }

    @Override // zb.b, cc.s
    public /* bridge */ boolean a(cc.j jVar) {
        return zb.b.a.Z(this, jVar);
    }

    @Override // cc.s
    public /* bridge */ List a0(cc.q qVar) {
        return zb.b.a.A(this, qVar);
    }

    public boolean a1(cc.i iVar) {
        m9.t.e(iVar, "<this>");
        cc.j jVarH = h(iVar);
        return (jVarH != null ? q(jVarH) : null) != null;
    }

    @Override // zb.b, cc.s
    public /* bridge */ boolean b(cc.m mVar) {
        return zb.b.a.b0(this, mVar);
    }

    @Override // cc.s
    public /* bridge */ cc.f b0(cc.g gVar) {
        zb.b.a.g(this, gVar);
        return null;
    }

    public boolean b1(cc.j jVar) {
        m9.t.e(jVar, "<this>");
        return K(g(jVar));
    }

    @Override // cc.s
    public /* bridge */ x c0(cc.m mVar) {
        return zb.b.a.B(this, mVar);
    }

    public boolean c1(cc.i iVar) {
        m9.t.e(iVar, "<this>");
        cc.j jVarH = h(iVar);
        return (jVarH != null ? C0(jVarH) : null) != null;
    }

    @Override // cc.s
    public /* bridge */ Collection d0(cc.j jVar) {
        return zb.b.a.n0(this, jVar);
    }

    public boolean d1(cc.j jVar) {
        m9.t.e(jVar, "<this>");
        return C0(jVar) != null;
    }

    @Override // zb.b, cc.s
    public /* bridge */ cc.d e(cc.k kVar) {
        return zb.b.a.e(this, kVar);
    }

    @Override // zb.b
    public /* bridge */ cc.i e0(cc.j jVar, cc.j jVar2) {
        return zb.b.a.m(this, jVar, jVar2);
    }

    public boolean e1(cc.i iVar) {
        m9.t.e(iVar, "<this>");
        cc.g gVarO0 = O0(iVar);
        if (gVarO0 == null) {
            return false;
        }
        b0(gVarO0);
        return false;
    }

    @Override // cc.s
    public /* bridge */ boolean f0(cc.i iVar) {
        return a1(iVar);
    }

    public boolean f1(cc.i iVar) {
        m9.t.e(iVar, "<this>");
        return O0(iVar) != null;
    }

    @Override // zb.b, cc.s
    public /* bridge */ cc.p g(cc.j jVar) {
        return zb.b.a.t0(this, jVar);
    }

    @Override // cc.s
    public /* bridge */ cc.p g0(cc.i iVar) {
        return o1(iVar);
    }

    public boolean g1(cc.i iVar) {
        m9.t.e(iVar, "<this>");
        return !m9.t.a(g(l0(iVar)), g(T(iVar)));
    }

    @Override // cc.s
    public /* bridge */ cc.i h0(Collection collection) {
        return zb.b.a.G(this, collection);
    }

    public boolean h1(cc.j jVar) {
        m9.t.e(jVar, "<this>");
        return j(g(jVar));
    }

    @Override // zb.b
    public /* bridge */ z9.i i() {
        return zb.b.a.p(this);
    }

    @Override // cc.s
    public /* bridge */ cc.m i0(cc.l lVar, int i10) {
        return X0(lVar, i10);
    }

    public boolean i1(cc.i iVar) {
        m9.t.e(iVar, "<this>");
        return o(g0(iVar)) && !v(iVar);
    }

    @Override // cc.s
    public /* bridge */ boolean j(cc.p pVar) {
        return zb.b.a.O(this, pVar);
    }

    @Override // cc.w
    public /* bridge */ boolean j0(cc.j jVar, cc.j jVar2) {
        return zb.b.a.F(this, jVar, jVar2);
    }

    public cc.j j1(cc.i iVar) {
        cc.j jVarD;
        m9.t.e(iVar, "<this>");
        cc.g gVarO0 = O0(iVar);
        if (gVarO0 != null && (jVarD = d(gVarO0)) != null) {
            return jVarD;
        }
        cc.j jVarH = h(iVar);
        m9.t.b(jVarH);
        return jVarH;
    }

    @Override // cc.s
    public /* bridge */ cc.k k(cc.j jVar) {
        return m1(jVar);
    }

    @Override // cc.s
    public /* bridge */ boolean k0(cc.i iVar) {
        return zb.b.a.Y(this, iVar);
    }

    public cc.i k1(cc.i iVar) {
        m9.t.e(iVar, "<this>");
        return t0(iVar, false);
    }

    @Override // cc.s
    public /* bridge */ cc.c l(cc.d dVar) {
        return zb.b.a.s0(this, dVar);
    }

    @Override // cc.s
    public /* bridge */ cc.j l0(cc.i iVar) {
        return j1(iVar);
    }

    public cc.i l1(cc.i iVar) {
        cc.j jVarF;
        m9.t.e(iVar, "<this>");
        cc.j jVarH = h(iVar);
        return (jVarH == null || (jVarF = f(jVarH, true)) == null) ? iVar : jVarF;
    }

    @Override // yb.g2
    public /* bridge */ gb.d m(cc.p pVar) {
        return zb.b.a.q(this, pVar);
    }

    @Override // cc.s
    public /* bridge */ boolean m0(cc.i iVar) {
        return i1(iVar);
    }

    public cc.k m1(cc.j jVar) {
        cc.k kVarO;
        m9.t.e(jVar, "<this>");
        cc.e eVarC0 = C0(jVar);
        return (eVarC0 == null || (kVarO = O(eVarC0)) == null) ? (cc.k) jVar : kVarO;
    }

    @Override // cc.s
    public /* bridge */ boolean n(cc.i iVar) {
        return c1(iVar);
    }

    @Override // cc.v
    public /* bridge */ boolean n0() {
        return zb.b.a.Q(this);
    }

    public int n1(cc.l lVar) {
        m9.t.e(lVar, "<this>");
        if (lVar instanceof cc.j) {
            return z0((cc.i) lVar);
        }
        if (lVar instanceof cc.a) {
            return ((cc.a) lVar).size();
        }
        throw new IllegalStateException(("unknown type argument list type: " + lVar + ", " + p0.b(lVar.getClass())).toString());
    }

    @Override // cc.s
    public /* bridge */ boolean o(cc.p pVar) {
        return zb.b.a.T(this, pVar);
    }

    @Override // yb.g2
    public /* bridge */ boolean o0(cc.p pVar) {
        return zb.b.a.N(this, pVar);
    }

    public cc.p o1(cc.i iVar) {
        m9.t.e(iVar, "<this>");
        cc.j jVarH = h(iVar);
        if (jVarH == null) {
            jVarH = l0(iVar);
        }
        return g(jVarH);
    }

    @Override // cc.s
    public /* bridge */ boolean p(cc.q qVar, cc.p pVar) {
        return zb.b.a.E(this, qVar, pVar);
    }

    @Override // cc.s
    public /* bridge */ List p0(cc.p pVar) {
        return zb.b.a.s(this, pVar);
    }

    public cc.j p1(cc.i iVar) {
        cc.j jVarC;
        m9.t.e(iVar, "<this>");
        cc.g gVarO0 = O0(iVar);
        if (gVarO0 != null && (jVarC = c(gVarO0)) != null) {
            return jVarC;
        }
        cc.j jVarH = h(iVar);
        m9.t.b(jVarH);
        return jVarH;
    }

    @Override // cc.s
    public /* bridge */ cc.d q(cc.j jVar) {
        return V0(jVar);
    }

    @Override // cc.s
    public /* bridge */ cc.i q0(cc.r rVar, cc.i iVar) {
        return zb.b.a.p0(this, rVar, iVar);
    }

    @Override // cc.s
    public /* bridge */ boolean r(cc.i iVar) {
        return Z0(iVar);
    }

    @Override // cc.s
    public /* bridge */ boolean r0(cc.d dVar) {
        return zb.b.a.X(this, dVar);
    }

    @Override // yb.g2
    public /* bridge */ cc.i s(cc.i iVar) {
        return zb.b.a.z(this, iVar);
    }

    @Override // yb.g2
    public /* bridge */ z9.l s0(cc.p pVar) {
        return zb.b.a.u(this, pVar);
    }

    @Override // yb.g2
    public /* bridge */ cc.k t() {
        return zb.b.a.k0(this);
    }

    @Override // cc.s
    public /* bridge */ cc.i t0(cc.i iVar, boolean z10) {
        return zb.b.a.i0(this, iVar, z10);
    }

    @Override // cc.s
    public /* bridge */ boolean u(cc.p pVar) {
        return zb.b.a.L(this, pVar);
    }

    @Override // cc.s
    public /* bridge */ List u0(cc.i iVar) {
        return zb.b.a.o(this, iVar);
    }

    @Override // cc.s
    public /* bridge */ boolean v(cc.i iVar) {
        return zb.b.a.U(this, iVar);
    }

    @Override // cc.s
    public /* bridge */ boolean v0(cc.i iVar) {
        return zb.b.a.R(this, iVar);
    }

    @Override // cc.s
    public /* bridge */ cc.q w(cc.p pVar) {
        return zb.b.a.y(this, pVar);
    }

    @Override // cc.s
    public /* bridge */ boolean w0(cc.i iVar) {
        return zb.b.a.M(this, iVar);
    }

    @Override // cc.s
    public /* bridge */ cc.m x(cc.i iVar, int i10) {
        return zb.b.a.n(this, iVar, i10);
    }

    @Override // cc.s
    public /* bridge */ int x0(cc.l lVar) {
        return n1(lVar);
    }

    @Override // cc.s
    public /* bridge */ boolean y(cc.p pVar) {
        return zb.b.a.P(this, pVar);
    }

    @Override // yb.g2
    public /* bridge */ cc.r y0(Map map) {
        return zb.b.a.u0(this, map);
    }

    @Override // cc.s
    public /* bridge */ boolean z(cc.i iVar) {
        return g1(iVar);
    }

    @Override // cc.s
    public /* bridge */ int z0(cc.i iVar) {
        return zb.b.a.b(this, iVar);
    }

    @Override // cc.s
    public /* bridge */ cc.k c(cc.g gVar) {
        return zb.b.a.v0(this, gVar);
    }

    @Override // cc.s
    public /* bridge */ cc.k d(cc.g gVar) {
        return zb.b.a.g0(this, gVar);
    }

    @Override // cc.s
    public /* bridge */ cc.k f(cc.j jVar, boolean z10) {
        return zb.b.a.x0(this, jVar, z10);
    }

    @Override // cc.s
    public /* bridge */ cc.k h(cc.i iVar) {
        return zb.b.a.i(this, iVar);
    }
}
