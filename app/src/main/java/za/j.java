package za;

import ca.k1;
import ca.l1;
import ca.n0;
import ca.z0;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.text.Typography;
import m9.p0;
import yb.a2;
import yb.c1;
import yb.i2;
import yb.m2;
import yb.q0;
import yb.r0;
import yb.t1;
import yb.u1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements zb.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g0 f24592a;

        a(g0 g0Var) {
            this.f24592a = g0Var;
        }

        @Override // cc.s
        public /* bridge */ boolean A(cc.p pVar) {
            return zb.b.a.K(this, pVar);
        }

        @Override // cc.s
        public /* bridge */ boolean B(cc.p pVar, cc.p pVar2) {
            return zb.b.a.a(this, pVar, pVar2);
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
        public boolean D(cc.j jVar) {
            m9.t.e(jVar, "<this>");
            return K(g(jVar));
        }

        @Override // cc.s
        public /* bridge */ cc.m D0(cc.c cVar) {
            return zb.b.a.o0(this, cVar);
        }

        @Override // cc.s
        public cc.i E(cc.i iVar) {
            m9.t.e(iVar, "<this>");
            return t0(iVar, false);
        }

        @Override // yb.g2
        public /* bridge */ boolean E0(cc.p pVar) {
            return zb.b.a.f0(this, pVar);
        }

        @Override // cc.s
        public boolean F(cc.j jVar) {
            m9.t.e(jVar, "<this>");
            return j(g(jVar));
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
        public /* bridge */ t1 H0(boolean z10, boolean z11, boolean z12) {
            return zb.b.a.j0(this, z10, z11, z12);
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
        public cc.i J(cc.i iVar) {
            cc.j jVarF;
            m9.t.e(iVar, "<this>");
            cc.j jVarH = h(iVar);
            return (jVarH == null || (jVarF = f(jVarH, true)) == null) ? iVar : jVarF;
        }

        @Override // cc.s
        public /* bridge */ cc.x J0(cc.q qVar) {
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
        public boolean M(cc.i iVar) {
            m9.t.e(iVar, "<this>");
            return O0(iVar) != null;
        }

        @Override // cc.s
        public /* bridge */ Collection M0(cc.p pVar) {
            return zb.b.a.r0(this, pVar);
        }

        @Override // cc.s
        public List N(cc.j jVar, cc.p pVar) {
            m9.t.e(jVar, "<this>");
            m9.t.e(pVar, "constructor");
            return null;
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
        public boolean P(cc.i iVar) {
            m9.t.e(iVar, "<this>");
            cc.g gVarO0 = O0(iVar);
            if (gVarO0 == null) {
                return false;
            }
            b0(gVarO0);
            return false;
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
        public boolean S(cc.j jVar) {
            m9.t.e(jVar, "<this>");
            return C0(jVar) != null;
        }

        @Override // cc.s
        /* JADX INFO: renamed from: S0, reason: merged with bridge method [inline-methods] */
        public /* bridge */ c1 A0(cc.j jVar, cc.b bVar) {
            return zb.b.a.k(this, jVar, bVar);
        }

        @Override // cc.s
        public cc.j T(cc.i iVar) {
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
        public /* bridge */ cc.m U(cc.i iVar) {
            return zb.b.a.j(this, iVar);
        }

        @Override // cc.s
        public cc.m V(cc.j jVar, int i10) {
            m9.t.e(jVar, "<this>");
            if (i10 < 0 || i10 >= z0(jVar)) {
                return null;
            }
            return x(jVar, i10);
        }

        @Override // cc.s
        public /* bridge */ boolean W(cc.j jVar) {
            return zb.b.a.c0(this, jVar);
        }

        @Override // cc.s
        public /* bridge */ boolean X(cc.p pVar) {
            return zb.b.a.H(this, pVar);
        }

        @Override // cc.s
        public /* bridge */ cc.i Y(cc.m mVar) {
            return zb.b.a.w(this, mVar);
        }

        @Override // cc.s
        public /* bridge */ t1.c Z(cc.j jVar) {
            return zb.b.a.q0(this, jVar);
        }

        @Override // zb.b, cc.s
        public /* bridge */ boolean a(cc.j jVar) {
            return zb.b.a.Z(this, jVar);
        }

        @Override // cc.s
        public /* bridge */ List a0(cc.q qVar) {
            return zb.b.a.A(this, qVar);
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

        @Override // cc.s
        public /* bridge */ cc.x c0(cc.m mVar) {
            return zb.b.a.B(this, mVar);
        }

        @Override // cc.s
        public /* bridge */ Collection d0(cc.j jVar) {
            return zb.b.a.n0(this, jVar);
        }

        @Override // zb.b, cc.s
        public /* bridge */ cc.d e(cc.k kVar) {
            return zb.b.a.e(this, kVar);
        }

        @Override // zb.b
        public /* bridge */ cc.i e0(cc.j jVar, cc.j jVar2) {
            return zb.b.a.m(this, jVar, jVar2);
        }

        @Override // cc.s
        public boolean f0(cc.i iVar) {
            m9.t.e(iVar, "<this>");
            cc.j jVarH = h(iVar);
            return (jVarH != null ? q(jVarH) : null) != null;
        }

        @Override // zb.b, cc.s
        public /* bridge */ cc.p g(cc.j jVar) {
            return zb.b.a.t0(this, jVar);
        }

        @Override // cc.s
        public cc.p g0(cc.i iVar) {
            m9.t.e(iVar, "<this>");
            cc.j jVarH = h(iVar);
            if (jVarH == null) {
                jVarH = l0(iVar);
            }
            return g(jVarH);
        }

        @Override // cc.s
        public /* bridge */ cc.i h0(Collection collection) {
            return zb.b.a.G(this, collection);
        }

        @Override // zb.b
        public z9.i i() {
            z9.i iVarI = this.f24592a.i();
            return iVarI == null ? zb.b.a.p(this) : iVarI;
        }

        @Override // cc.s
        public cc.m i0(cc.l lVar, int i10) {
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
        public /* bridge */ boolean j(cc.p pVar) {
            return zb.b.a.O(this, pVar);
        }

        @Override // cc.w
        public /* bridge */ boolean j0(cc.j jVar, cc.j jVar2) {
            return zb.b.a.F(this, jVar, jVar2);
        }

        @Override // cc.s
        public cc.k k(cc.j jVar) {
            cc.k kVarO;
            m9.t.e(jVar, "<this>");
            cc.e eVarC0 = C0(jVar);
            return (eVarC0 == null || (kVarO = O(eVarC0)) == null) ? (cc.k) jVar : kVarO;
        }

        @Override // cc.s
        public /* bridge */ boolean k0(cc.i iVar) {
            return zb.b.a.Y(this, iVar);
        }

        @Override // cc.s
        public /* bridge */ cc.c l(cc.d dVar) {
            return zb.b.a.s0(this, dVar);
        }

        @Override // cc.s
        public cc.j l0(cc.i iVar) {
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

        @Override // yb.g2
        public /* bridge */ gb.d m(cc.p pVar) {
            return zb.b.a.q(this, pVar);
        }

        @Override // cc.s
        public boolean m0(cc.i iVar) {
            m9.t.e(iVar, "<this>");
            return o(g0(iVar)) && !v(iVar);
        }

        @Override // cc.s
        public boolean n(cc.i iVar) {
            m9.t.e(iVar, "<this>");
            cc.j jVarH = h(iVar);
            return (jVarH != null ? C0(jVarH) : null) != null;
        }

        @Override // cc.v
        public /* bridge */ boolean n0() {
            return zb.b.a.Q(this);
        }

        @Override // cc.s
        public /* bridge */ boolean o(cc.p pVar) {
            return zb.b.a.T(this, pVar);
        }

        @Override // yb.g2
        public /* bridge */ boolean o0(cc.p pVar) {
            return zb.b.a.N(this, pVar);
        }

        @Override // cc.s
        public /* bridge */ boolean p(cc.q qVar, cc.p pVar) {
            return zb.b.a.E(this, qVar, pVar);
        }

        @Override // cc.s
        public /* bridge */ List p0(cc.p pVar) {
            return zb.b.a.s(this, pVar);
        }

        @Override // cc.s
        public cc.d q(cc.j jVar) {
            m9.t.e(jVar, "<this>");
            return e(k(jVar));
        }

        @Override // cc.s
        public /* bridge */ cc.i q0(cc.r rVar, cc.i iVar) {
            return zb.b.a.p0(this, rVar, iVar);
        }

        @Override // cc.s
        public boolean r(cc.i iVar) {
            m9.t.e(iVar, "<this>");
            return v0(l0(iVar)) != v0(T(iVar));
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
        public int x0(cc.l lVar) {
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
        public /* bridge */ boolean y(cc.p pVar) {
            return zb.b.a.P(this, pVar);
        }

        @Override // yb.g2
        public /* bridge */ cc.r y0(Map map) {
            return zb.b.a.u0(this, map);
        }

        @Override // cc.s
        public boolean z(cc.i iVar) {
            m9.t.e(iVar, "<this>");
            return !m9.t.a(g(l0(iVar)), g(T(iVar)));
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

    public static final String a(ca.e eVar, g0 g0Var) {
        m9.t.e(eVar, "klass");
        m9.t.e(g0Var, "typeMappingConfiguration");
        String strF = g0Var.f(eVar);
        if (strF != null) {
            return strF;
        }
        ca.m mVarB = eVar.b();
        m9.t.d(mVarB, "getContainingDeclaration(...)");
        String strI = gb.h.b(eVar.getName()).i();
        m9.t.d(strI, "getIdentifier(...)");
        if (mVarB instanceof n0) {
            gb.c cVarE = ((n0) mVarB).e();
            if (cVarE.c()) {
                return strI;
            }
            return lc.p.H(cVarE.a(), '.', '/', false, 4, null) + '/' + strI;
        }
        ca.e eVar2 = mVarB instanceof ca.e ? (ca.e) mVarB : null;
        if (eVar2 == null) {
            throw new IllegalArgumentException("Unexpected container: " + mVarB + " for " + eVar);
        }
        String strA = g0Var.a(eVar2);
        if (strA == null) {
            strA = a(eVar2, g0Var);
        }
        return strA + Typography.dollar + strI;
    }

    public static /* synthetic */ String b(ca.e eVar, g0 g0Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            g0Var = h0.f24566a;
        }
        return a(eVar, g0Var);
    }

    public static final boolean c(ca.a aVar) {
        m9.t.e(aVar, "descriptor");
        if (aVar instanceof ca.l) {
            return true;
        }
        r0 r0VarG = aVar.g();
        m9.t.b(r0VarG);
        if (!z9.i.D0(r0VarG)) {
            return false;
        }
        r0 r0VarG2 = aVar.g();
        m9.t.b(r0VarG2);
        return (i2.l(r0VarG2) || (aVar instanceof z0)) ? false : true;
    }

    public static final Object d(r0 r0Var, t tVar, i0 i0Var, g0 g0Var, q qVar, l9.q qVar2) {
        Object objC;
        r0 r0Var2;
        Object objD;
        m9.t.e(r0Var, "kotlinType");
        m9.t.e(tVar, "factory");
        m9.t.e(i0Var, "mode");
        m9.t.e(g0Var, "typeMappingConfiguration");
        m9.t.e(qVar2, "writeGenericType");
        r0 r0VarE = g0Var.e(r0Var);
        if (r0VarE != null) {
            return d(r0VarE, tVar, i0Var, g0Var, qVar, qVar2);
        }
        if (z9.h.s(r0Var)) {
            return d(z9.p.a(r0Var), tVar, i0Var, g0Var, qVar, qVar2);
        }
        Object objB = j0.b(zb.__NativeAlias_s_c65d8a.f24666a, r0Var, tVar, i0Var);
        if (objB != null) {
            Object objA = j0.a(tVar, objB, i0Var.d());
            qVar2.l(r0Var, objA, i0Var);
            return objA;
        }
        u1 u1VarT0 = r0Var.T0();
        if (u1VarT0 instanceof q0) {
            q0 q0Var = (q0) u1VarT0;
            r0 r0VarN = q0Var.n();
            if (r0VarN == null) {
                r0VarN = g0Var.d(q0Var.c());
            }
            return d(dc.d.D(r0VarN), tVar, i0Var, g0Var, qVar, qVar2);
        }
        ca.h hVarD = u1VarT0.d();
        if (hVarD == null) {
            throw new UnsupportedOperationException("no descriptor for type constructor of " + r0Var);
        }
        if (ac.l.m(hVarD)) {
            Object objC2 = tVar.c("error/NonExistentClass");
            g0Var.b(r0Var, (ca.e) hVarD);
            return objC2;
        }
        boolean z10 = hVarD instanceof ca.e;
        if (z10 && z9.i.d0(r0Var)) {
            if (r0Var.R0().size() != 1) {
                throw new UnsupportedOperationException("arrays must have one type argument");
            }
            a2 a2Var = (a2) r0Var.R0().get(0);
            r0 type = a2Var.getType();
            m9.t.d(type, "getType(...)");
            if (a2Var.a() == m2.IN_VARIANCE) {
                objD = tVar.c("java/lang/Object");
            } else {
                m2 m2VarA = a2Var.a();
                m9.t.d(m2VarA, "getProjectionKind(...)");
                objD = d(type, tVar, i0Var.f(m2VarA, true), g0Var, qVar, qVar2);
            }
            return tVar.b('[' + tVar.a(objD));
        }
        if (!z10) {
            if (hVarD instanceof l1) {
                r0 r0VarO = dc.d.o((l1) hVarD);
                if (r0Var.U0()) {
                    r0VarO = dc.d.B(r0VarO);
                }
                return d(r0VarO, tVar, i0Var, g0Var, null, ic.i.l());
            }
            if ((hVarD instanceof k1) && i0Var.b()) {
                return d(((k1) hVarD).Z(), tVar, i0Var, g0Var, qVar, qVar2);
            }
            throw new UnsupportedOperationException("Unknown type " + r0Var);
        }
        if (kb.k.b(hVarD) && !i0Var.c() && (r0Var2 = (r0) yb.h0.c(new a(g0Var), r0Var)) != null) {
            return d(r0Var2, tVar, i0Var.g(), g0Var, qVar, qVar2);
        }
        if (i0Var.e() && z9.i.m0((ca.e) hVarD)) {
            objC = tVar.f();
        } else {
            ca.e eVar = (ca.e) hVarD;
            ca.e eVarA = eVar.a();
            m9.t.d(eVarA, "getOriginal(...)");
            Object objC3 = g0Var.c(eVarA);
            if (objC3 == null) {
                if (eVar.k() == ca.f.ENUM_ENTRY) {
                    ca.m mVarB = eVar.b();
                    m9.t.c(mVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    eVar = (ca.e) mVarB;
                }
                ca.e eVarA2 = eVar.a();
                m9.t.d(eVarA2, "getOriginal(...)");
                objC = tVar.c(a(eVarA2, g0Var));
            } else {
                objC = objC3;
            }
        }
        qVar2.l(r0Var, objC, i0Var);
        return objC;
    }

    public static /* synthetic */ Object e(r0 r0Var, t tVar, i0 i0Var, g0 g0Var, q qVar, l9.q qVar2, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            qVar2 = ic.i.l();
        }
        return d(r0Var, tVar, i0Var, g0Var, qVar, qVar2);
    }
}
