package zb;

import ca.f0;
import ca.k1;
import ca.l1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import m9.p0;
import y8.c0;
import yb.a2;
import yb.b1;
import yb.c1;
import yb.f1;
import yb.f2;
import yb.g2;
import yb.i0;
import yb.i2;
import yb.l2;
import yb.m2;
import yb.q0;
import yb.r0;
import yb.t1;
import yb.u0;
import yb.u1;
import yb.v0;
import yb.v1;
import yb.z0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public interface b extends g2, cc.v {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: zb.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0424a extends t1.c.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ zb.b f24637a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f2 f24638b;

            C0424a(zb.b bVar, f2 f2Var) {
                this.f24637a = bVar;
                this.f24638b = f2Var;
            }

            @Override // yb.t1.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public cc.k a(t1 t1Var, cc.i iVar) {
                m9.t.e(t1Var, "state");
                m9.t.e(iVar, "type");
                zb.b bVar = this.f24637a;
                f2 f2Var = this.f24638b;
                cc.i iVarL0 = bVar.l0(iVar);
                m9.t.c(iVarL0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.KotlinType");
                r0 r0VarO = f2Var.o((r0) iVarL0, m2.INVARIANT);
                m9.t.d(r0VarO, "safeSubstitute(...)");
                cc.k kVarH = bVar.h((cc.i) r0VarO);
                m9.t.b(kVarH);
                return kVarH;
            }
        }

        public static List A(b bVar, cc.q qVar) {
            m9.t.e(qVar, "$receiver");
            if (qVar instanceof l1) {
                List upperBounds = ((l1) qVar).getUpperBounds();
                m9.t.d(upperBounds, "getUpperBounds(...)");
                return upperBounds;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + qVar + ", " + p0.b(qVar.getClass())).toString());
        }

        public static cc.x B(b bVar, cc.m mVar) {
            m9.t.e(mVar, "$receiver");
            if (mVar instanceof a2) {
                m2 m2VarA = ((a2) mVar).a();
                m9.t.d(m2VarA, "getProjectionKind(...)");
                return cc.u.a(m2VarA);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + mVar + ", " + p0.b(mVar.getClass())).toString());
        }

        public static cc.x C(b bVar, cc.q qVar) {
            m9.t.e(qVar, "$receiver");
            if (qVar instanceof l1) {
                m2 m2VarT = ((l1) qVar).t();
                m9.t.d(m2VarT, "getVariance(...)");
                return cc.u.a(m2VarT);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + qVar + ", " + p0.b(qVar.getClass())).toString());
        }

        public static boolean D(b bVar, cc.i iVar, gb.c cVar) {
            m9.t.e(iVar, "$receiver");
            m9.t.e(cVar, "fqName");
            if (iVar instanceof r0) {
                return ((r0) iVar).getAnnotations().i(cVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + p0.b(iVar.getClass())).toString());
        }

        public static boolean E(b bVar, cc.q qVar, cc.p pVar) {
            m9.t.e(qVar, "$receiver");
            if (!(qVar instanceof l1)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + qVar + ", " + p0.b(qVar.getClass())).toString());
            }
            l1 l1Var = (l1) qVar;
            if (pVar == null ? true : pVar instanceof u1) {
                return dc.d.r(l1Var, (u1) pVar, null, 4, null);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + l1Var + ", " + p0.b(l1Var.getClass())).toString());
        }

        public static boolean F(b bVar, cc.j jVar, cc.j jVar2) {
            m9.t.e(jVar, "a");
            m9.t.e(jVar2, "b");
            if (!(jVar instanceof c1)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + jVar + ", " + p0.b(jVar.getClass())).toString());
            }
            if (jVar2 instanceof c1) {
                return ((c1) jVar).R0() == ((c1) jVar2).R0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + jVar2 + ", " + p0.b(jVar2.getClass())).toString());
        }

        public static cc.i G(b bVar, Collection collection) {
            m9.t.e(collection, "types");
            return d.a(collection);
        }

        public static boolean H(b bVar, cc.p pVar) {
            m9.t.e(pVar, "$receiver");
            if (pVar instanceof u1) {
                return z9.i.x0((u1) pVar, z9.o.a.f24436b);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + p0.b(pVar.getClass())).toString());
        }

        public static boolean I(b bVar, cc.i iVar) {
            m9.t.e(iVar, "$receiver");
            if (iVar instanceof r0) {
                return z9.i.d0((r0) iVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + p0.b(iVar.getClass())).toString());
        }

        public static boolean J(b bVar, cc.p pVar) {
            m9.t.e(pVar, "$receiver");
            if (pVar instanceof u1) {
                return ((u1) pVar).d() instanceof ca.e;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + p0.b(pVar.getClass())).toString());
        }

        public static boolean K(b bVar, cc.p pVar) {
            m9.t.e(pVar, "$receiver");
            if (pVar instanceof u1) {
                ca.h hVarD = ((u1) pVar).d();
                ca.e eVar = hVarD instanceof ca.e ? (ca.e) hVarD : null;
                return (eVar == null || !f0.a(eVar) || eVar.k() == ca.f.ENUM_ENTRY || eVar.k() == ca.f.ANNOTATION_CLASS) ? false : true;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + p0.b(pVar.getClass())).toString());
        }

        public static boolean L(b bVar, cc.p pVar) {
            m9.t.e(pVar, "$receiver");
            if (pVar instanceof u1) {
                return ((u1) pVar).e();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + p0.b(pVar.getClass())).toString());
        }

        public static boolean M(b bVar, cc.i iVar) {
            m9.t.e(iVar, "$receiver");
            if (iVar instanceof r0) {
                return v0.a((r0) iVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + p0.b(iVar.getClass())).toString());
        }

        public static boolean N(b bVar, cc.p pVar) {
            m9.t.e(pVar, "$receiver");
            if (pVar instanceof u1) {
                ca.h hVarD = ((u1) pVar).d();
                ca.e eVar = hVarD instanceof ca.e ? (ca.e) hVarD : null;
                return (eVar != null ? eVar.F0() : null) instanceof ca.a0;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + p0.b(pVar.getClass())).toString());
        }

        public static boolean O(b bVar, cc.p pVar) {
            m9.t.e(pVar, "$receiver");
            if (pVar instanceof u1) {
                return pVar instanceof mb.q;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + p0.b(pVar.getClass())).toString());
        }

        public static boolean P(b bVar, cc.p pVar) {
            m9.t.e(pVar, "$receiver");
            if (pVar instanceof u1) {
                return pVar instanceof q0;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + p0.b(pVar.getClass())).toString());
        }

        public static boolean Q(b bVar) {
            return false;
        }

        public static boolean R(b bVar, cc.i iVar) {
            m9.t.e(iVar, "$receiver");
            return (iVar instanceof c1) && ((c1) iVar).U0();
        }

        public static boolean S(b bVar, cc.i iVar) {
            m9.t.e(iVar, "$receiver");
            return iVar instanceof z0;
        }

        public static boolean T(b bVar, cc.p pVar) {
            m9.t.e(pVar, "$receiver");
            if (pVar instanceof u1) {
                return z9.i.x0((u1) pVar, z9.o.a.f24438c);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + p0.b(pVar.getClass())).toString());
        }

        public static boolean U(b bVar, cc.i iVar) {
            m9.t.e(iVar, "$receiver");
            if (iVar instanceof r0) {
                return i2.l((r0) iVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + p0.b(iVar.getClass())).toString());
        }

        public static boolean V(b bVar, cc.d dVar) {
            m9.t.e(dVar, "$receiver");
            return dVar instanceof lb.a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static boolean W(b bVar, cc.k kVar) {
            m9.t.e(kVar, "$receiver");
            if (kVar instanceof r0) {
                return z9.i.t0((r0) kVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + kVar + ", " + p0.b(kVar.getClass())).toString());
        }

        public static boolean X(b bVar, cc.d dVar) {
            m9.t.e(dVar, "$receiver");
            if (dVar instanceof i) {
                return ((i) dVar).f1();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + dVar + ", " + p0.b(dVar.getClass())).toString());
        }

        public static boolean Y(b bVar, cc.i iVar) {
            m9.t.e(iVar, "$receiver");
            if (iVar instanceof r0) {
                return iVar instanceof b1;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + p0.b(iVar.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static boolean Z(b bVar, cc.j jVar) {
            m9.t.e(jVar, "$receiver");
            if (jVar instanceof c1) {
                if (v0.a((r0) jVar)) {
                    return false;
                }
                c1 c1Var = (c1) jVar;
                if (c1Var.T0().d() instanceof k1) {
                    return false;
                }
                return c1Var.T0().d() != null || (jVar instanceof lb.a) || (jVar instanceof i) || (jVar instanceof yb.y) || (c1Var.T0() instanceof mb.q) || a0(bVar, (cc.k) jVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + jVar + ", " + p0.b(jVar.getClass())).toString());
        }

        public static boolean a(b bVar, cc.p pVar, cc.p pVar2) {
            m9.t.e(pVar, "c1");
            m9.t.e(pVar2, "c2");
            if (!(pVar instanceof u1)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + p0.b(pVar.getClass())).toString());
            }
            if (pVar2 instanceof u1) {
                return m9.t.a(pVar, pVar2);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar2 + ", " + p0.b(pVar2.getClass())).toString());
        }

        private static boolean a0(b bVar, cc.k kVar) {
            return (kVar instanceof f1) && bVar.a(((f1) kVar).L0());
        }

        public static int b(b bVar, cc.i iVar) {
            m9.t.e(iVar, "$receiver");
            if (iVar instanceof r0) {
                return ((r0) iVar).R0().size();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + p0.b(iVar.getClass())).toString());
        }

        public static boolean b0(b bVar, cc.m mVar) {
            m9.t.e(mVar, "$receiver");
            if (mVar instanceof a2) {
                return ((a2) mVar).c();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + mVar + ", " + p0.b(mVar.getClass())).toString());
        }

        public static cc.k c(b bVar, cc.i iVar) {
            m9.t.e(iVar, "componentType");
            if (iVar instanceof r0) {
                c1 c1VarM = bVar.i().m(m2.INVARIANT, (r0) iVar);
                m9.t.d(c1VarM, "getArrayType(...)");
                return c1VarM;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + bVar + ", " + p0.b(bVar.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static boolean c0(b bVar, cc.j jVar) {
            m9.t.e(jVar, "$receiver");
            if (jVar instanceof c1) {
                return dc.d.u((r0) jVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + jVar + ", " + p0.b(jVar.getClass())).toString());
        }

        public static cc.l d(b bVar, cc.j jVar) {
            m9.t.e(jVar, "$receiver");
            if (jVar instanceof c1) {
                return (cc.l) jVar;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + jVar + ", " + p0.b(jVar.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static boolean d0(b bVar, cc.j jVar) {
            m9.t.e(jVar, "$receiver");
            if (jVar instanceof c1) {
                return dc.d.v((r0) jVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + jVar + ", " + p0.b(jVar.getClass())).toString());
        }

        public static cc.d e(b bVar, cc.k kVar) {
            m9.t.e(kVar, "$receiver");
            if (kVar instanceof c1) {
                if (kVar instanceof f1) {
                    return bVar.e(((f1) kVar).L0());
                }
                if (kVar instanceof i) {
                    return (i) kVar;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + kVar + ", " + p0.b(kVar.getClass())).toString());
        }

        public static boolean e0(b bVar, cc.i iVar) {
            m9.t.e(iVar, "$receiver");
            if (!(iVar instanceof l2)) {
                return false;
            }
            ((l2) iVar).T0();
            return false;
        }

        public static cc.e f(b bVar, cc.j jVar) {
            m9.t.e(jVar, "$receiver");
            if (jVar instanceof c1) {
                if (jVar instanceof yb.y) {
                    return (yb.y) jVar;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + jVar + ", " + p0.b(jVar.getClass())).toString());
        }

        public static boolean f0(b bVar, cc.p pVar) {
            m9.t.e(pVar, "$receiver");
            if (pVar instanceof u1) {
                ca.h hVarD = ((u1) pVar).d();
                return hVarD != null && z9.i.C0(hVarD);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + p0.b(pVar.getClass())).toString());
        }

        public static cc.f g(b bVar, cc.g gVar) {
            m9.t.e(gVar, "$receiver");
            if (gVar instanceof i0) {
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + gVar + ", " + p0.b(gVar.getClass())).toString());
        }

        public static cc.k g0(b bVar, cc.g gVar) {
            m9.t.e(gVar, "$receiver");
            if (gVar instanceof i0) {
                return ((i0) gVar).b1();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + gVar + ", " + p0.b(gVar.getClass())).toString());
        }

        public static cc.g h(b bVar, cc.i iVar) {
            m9.t.e(iVar, "$receiver");
            if (iVar instanceof r0) {
                l2 l2VarW0 = ((r0) iVar).W0();
                if (l2VarW0 instanceof i0) {
                    return (i0) l2VarW0;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + p0.b(iVar.getClass())).toString());
        }

        public static cc.i h0(b bVar, cc.d dVar) {
            m9.t.e(dVar, "$receiver");
            if (dVar instanceof i) {
                return ((i) dVar).e1();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + dVar + ", " + p0.b(dVar.getClass())).toString());
        }

        public static cc.k i(b bVar, cc.i iVar) {
            m9.t.e(iVar, "$receiver");
            if (iVar instanceof r0) {
                l2 l2VarW0 = ((r0) iVar).W0();
                if (l2VarW0 instanceof c1) {
                    return (c1) l2VarW0;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + p0.b(iVar.getClass())).toString());
        }

        public static cc.i i0(b bVar, cc.i iVar, boolean z10) {
            m9.t.e(iVar, "$receiver");
            if (iVar instanceof l2) {
                return c.b((l2) iVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + p0.b(iVar.getClass())).toString());
        }

        public static cc.m j(b bVar, cc.i iVar) {
            m9.t.e(iVar, "$receiver");
            if (iVar instanceof r0) {
                return dc.d.d((r0) iVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + p0.b(iVar.getClass())).toString());
        }

        public static t1 j0(b bVar, boolean z10, boolean z11, boolean z12) {
            return zb.a.b(z10, z11, bVar, null, null, 24, null);
        }

        public static c1 k(b bVar, cc.j jVar, cc.b bVar2) {
            m9.t.e(jVar, "type");
            m9.t.e(bVar2, "status");
            if (jVar instanceof c1) {
                return o.b((c1) jVar, bVar2);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + jVar + ", " + p0.b(jVar.getClass())).toString());
        }

        public static cc.k k0(b bVar) {
            c1 c1VarJ = bVar.i().J();
            m9.t.d(c1VarJ, "getNullableAnyType(...)");
            return c1VarJ;
        }

        public static cc.b l(b bVar, cc.d dVar) {
            m9.t.e(dVar, "$receiver");
            if (dVar instanceof i) {
                return ((i) dVar).c1();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + dVar + ", " + p0.b(dVar.getClass())).toString());
        }

        public static cc.k l0(b bVar, cc.e eVar) {
            m9.t.e(eVar, "$receiver");
            if (eVar instanceof yb.y) {
                return ((yb.y) eVar).f1();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + eVar + ", " + p0.b(eVar.getClass())).toString());
        }

        public static cc.i m(b bVar, cc.j jVar, cc.j jVar2) {
            m9.t.e(jVar, "lowerBound");
            m9.t.e(jVar2, "upperBound");
            if (!(jVar instanceof c1)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + bVar + ", " + p0.b(bVar.getClass())).toString());
            }
            if (jVar2 instanceof c1) {
                return u0.e((c1) jVar, (c1) jVar2);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + bVar + ", " + p0.b(bVar.getClass())).toString());
        }

        public static int m0(b bVar, cc.p pVar) {
            m9.t.e(pVar, "$receiver");
            if (pVar instanceof u1) {
                return ((u1) pVar).a().size();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + p0.b(pVar.getClass())).toString());
        }

        public static cc.m n(b bVar, cc.i iVar, int i10) {
            m9.t.e(iVar, "$receiver");
            if (iVar instanceof r0) {
                return (cc.m) ((r0) iVar).R0().get(i10);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + p0.b(iVar.getClass())).toString());
        }

        public static Collection n0(b bVar, cc.j jVar) {
            m9.t.e(jVar, "$receiver");
            cc.p pVarG = bVar.g(jVar);
            if (pVarG instanceof mb.q) {
                return ((mb.q) pVarG).l();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + jVar + ", " + p0.b(jVar.getClass())).toString());
        }

        public static List o(b bVar, cc.i iVar) {
            m9.t.e(iVar, "$receiver");
            if (iVar instanceof r0) {
                return ((r0) iVar).R0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + p0.b(iVar.getClass())).toString());
        }

        public static cc.m o0(b bVar, cc.c cVar) {
            m9.t.e(cVar, "$receiver");
            if (cVar instanceof n) {
                return ((n) cVar).f();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + cVar + ", " + p0.b(cVar.getClass())).toString());
        }

        public static z9.i p(b bVar) {
            throw new UnsupportedOperationException("Not supported");
        }

        public static cc.i p0(b bVar, cc.r rVar, cc.i iVar) {
            m9.t.e(rVar, "$receiver");
            m9.t.e(iVar, "type");
            if (!(iVar instanceof l2)) {
                throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + p0.b(iVar.getClass())).toString());
            }
            if (rVar instanceof f2) {
                r0 r0VarO = ((f2) rVar).o((r0) iVar, m2.INVARIANT);
                m9.t.d(r0VarO, "safeSubstitute(...)");
                return r0VarO;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + rVar + ", " + p0.b(rVar.getClass())).toString());
        }

        public static gb.d q(b bVar, cc.p pVar) {
            m9.t.e(pVar, "$receiver");
            if (pVar instanceof u1) {
                ca.h hVarD = ((u1) pVar).d();
                m9.t.c(hVarD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                return ob.e.p((ca.e) hVarD);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + p0.b(pVar.getClass())).toString());
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static t1.c q0(b bVar, cc.j jVar) {
            m9.t.e(jVar, "type");
            if (jVar instanceof c1) {
                return new C0424a(bVar, v1.f24021c.a((r0) jVar).c());
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + jVar + ", " + p0.b(jVar.getClass())).toString());
        }

        public static cc.q r(b bVar, cc.p pVar, int i10) {
            m9.t.e(pVar, "$receiver");
            if (pVar instanceof u1) {
                Object obj = ((u1) pVar).a().get(i10);
                m9.t.d(obj, "get(...)");
                return (cc.q) obj;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + p0.b(pVar.getClass())).toString());
        }

        public static Collection r0(b bVar, cc.p pVar) {
            m9.t.e(pVar, "$receiver");
            if (pVar instanceof u1) {
                Collection collectionC = ((u1) pVar).c();
                m9.t.d(collectionC, "getSupertypes(...)");
                return collectionC;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + p0.b(pVar.getClass())).toString());
        }

        public static List s(b bVar, cc.p pVar) {
            m9.t.e(pVar, "$receiver");
            if (pVar instanceof u1) {
                List listA = ((u1) pVar).a();
                m9.t.d(listA, "getParameters(...)");
                return listA;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + p0.b(pVar.getClass())).toString());
        }

        public static cc.c s0(b bVar, cc.d dVar) {
            m9.t.e(dVar, "$receiver");
            if (dVar instanceof i) {
                return ((i) dVar).T0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + dVar + ", " + p0.b(dVar.getClass())).toString());
        }

        public static z9.l t(b bVar, cc.p pVar) {
            m9.t.e(pVar, "$receiver");
            if (pVar instanceof u1) {
                ca.h hVarD = ((u1) pVar).d();
                m9.t.c(hVarD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                return z9.i.Q((ca.e) hVarD);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + p0.b(pVar.getClass())).toString());
        }

        public static cc.p t0(b bVar, cc.j jVar) {
            m9.t.e(jVar, "$receiver");
            if (jVar instanceof c1) {
                return ((c1) jVar).T0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + jVar + ", " + p0.b(jVar.getClass())).toString());
        }

        public static z9.l u(b bVar, cc.p pVar) {
            m9.t.e(pVar, "$receiver");
            if (pVar instanceof u1) {
                ca.h hVarD = ((u1) pVar).d();
                m9.t.c(hVarD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                return z9.i.T((ca.e) hVarD);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + p0.b(pVar.getClass())).toString());
        }

        public static cc.r u0(b bVar, Map map) {
            m9.t.e(map, "map");
            ArrayList arrayList = new ArrayList(map.size());
            for (Object entryObject : map.entrySet()) {
                Map.Entry entry = (Map.Entry) entryObject;
                cc.p pVar = (cc.p) entry.getKey();
                cc.i iVar = (cc.i) entry.getValue();
                m9.t.c(pVar, "null cannot be cast to non-null type org.jetbrains.kotlin.types.TypeConstructor");
                m9.t.c(iVar, "null cannot be cast to non-null type org.jetbrains.kotlin.types.KotlinType");
                arrayList.add(c0.a((u1) pVar, dc.d.d((r0) iVar)));
            }
            f2 f2VarF = f2.f(z8.p0.r(arrayList));
            m9.t.d(f2VarF, "let(...)");
            return f2VarF;
        }

        public static cc.i v(b bVar, cc.q qVar) {
            m9.t.e(qVar, "$receiver");
            if (qVar instanceof l1) {
                return dc.d.o((l1) qVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + qVar + ", " + p0.b(qVar.getClass())).toString());
        }

        public static cc.k v0(b bVar, cc.g gVar) {
            m9.t.e(gVar, "$receiver");
            if (gVar instanceof i0) {
                return ((i0) gVar).c1();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + gVar + ", " + p0.b(gVar.getClass())).toString());
        }

        public static cc.i w(b bVar, cc.m mVar) {
            m9.t.e(mVar, "$receiver");
            if (bVar.b(mVar)) {
                return null;
            }
            if (mVar instanceof a2) {
                return ((a2) mVar).getType().W0();
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + mVar + ", " + p0.b(mVar.getClass())).toString());
        }

        public static cc.i w0(b bVar, cc.i iVar, boolean z10) {
            m9.t.e(iVar, "$receiver");
            if (iVar instanceof cc.j) {
                return bVar.f((cc.j) iVar, z10);
            }
            if (!(iVar instanceof cc.g)) {
                throw new IllegalStateException("sealed");
            }
            cc.g gVar = (cc.g) iVar;
            return bVar.e0(bVar.f((cc.j) bVar.d(gVar), z10), bVar.f((cc.j) bVar.c(gVar), z10));
        }

        public static cc.p x(b bVar, cc.q qVar) {
            m9.t.e(qVar, "$receiver");
            if (qVar instanceof l1) {
                u1 u1VarO = ((l1) qVar).o();
                m9.t.d(u1VarO, "getTypeConstructor(...)");
                return u1VarO;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + qVar + ", " + p0.b(qVar.getClass())).toString());
        }

        public static cc.k x0(b bVar, cc.j jVar, boolean z10) {
            m9.t.e(jVar, "$receiver");
            if (jVar instanceof c1) {
                return (cc.k) ((c1) jVar).X0(z10);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + jVar + ", " + p0.b(jVar.getClass())).toString());
        }

        public static cc.q y(b bVar, cc.p pVar) {
            m9.t.e(pVar, "$receiver");
            if (pVar instanceof u1) {
                ca.h hVarD = ((u1) pVar).d();
                if (hVarD instanceof l1) {
                    return (l1) hVarD;
                }
                return null;
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + pVar + ", " + p0.b(pVar.getClass())).toString());
        }

        public static cc.i z(b bVar, cc.i iVar) {
            m9.t.e(iVar, "$receiver");
            if (iVar instanceof r0) {
                return kb.k.j((r0) iVar);
            }
            throw new IllegalArgumentException(("ClassicTypeSystemContext couldn't handle: " + iVar + ", " + p0.b(iVar.getClass())).toString());
        }
    }

    @Override // cc.s
    boolean a(cc.j jVar);

    @Override // cc.s
    boolean b(cc.m mVar);

    @Override // cc.s
    cc.k c(cc.g gVar);

    @Override // cc.s
    cc.k d(cc.g gVar);

    @Override // cc.s
    cc.d e(cc.k kVar);

    cc.i e0(cc.j jVar, cc.j jVar2);

    @Override // cc.s
    cc.k f(cc.j jVar, boolean z10);

    @Override // cc.s
    cc.p g(cc.j jVar);

    @Override // cc.s
    cc.k h(cc.i iVar);

    z9.i i();
}
