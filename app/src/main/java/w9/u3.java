package w9;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class u3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u3 f22340a = new u3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final gb.b f22341b = gb.b.f10911d.c(new gb.c("java.lang.Void"));

    private u3() {
    }

    private final z9.l a(Class cls) {
        if (cls.isPrimitive()) {
            return pb.e.f(cls.getSimpleName()).l();
        }
        return null;
    }

    private final boolean b(ca.z zVar) {
        if (kb.h.p(zVar) || kb.h.q(zVar)) {
            return true;
        }
        return m9.t.a(zVar.getName(), ba.a.f6285e.a()) && zVar.l().isEmpty();
    }

    private final n.e d(ca.z zVar) {
        return new n.e(new fb.d.b(e(zVar), za.c0.c(zVar, false, false, 1, null)));
    }

    private final String e(ca.b bVar) {
        String strE = qa.t0.e(bVar);
        if (strE != null) {
            return strE;
        }
        if (bVar instanceof ca.z0) {
            String strF = ob.e.w(bVar).getName().f();
            m9.t.d(strF, "asString(...)");
            return qa.i0.b(strF);
        }
        if (bVar instanceof ca.a1) {
            String strF2 = ob.e.w(bVar).getName().f();
            m9.t.d(strF2, "asString(...)");
            return qa.i0.e(strF2);
        }
        String strF3 = bVar.getName().f();
        m9.t.d(strF3, "asString(...)");
        return strF3;
    }

    public final gb.b c(Class cls) {
        gb.b bVarM;
        m9.t.e(cls, "klass");
        if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            m9.t.d(componentType, "getComponentType(...)");
            z9.l lVarA = a(componentType);
            return lVarA != null ? new gb.b(z9.o.B, lVarA.l()) : gb.b.f10911d.c(z9.o.a.f24450i.m());
        }
        if (m9.t.a(cls, Void.TYPE)) {
            return f22341b;
        }
        z9.l lVarA2 = a(cls);
        if (lVarA2 != null) {
            return new gb.b(z9.o.B, lVarA2.n());
        }
        gb.b bVarE = ia.f.e(cls);
        return (bVarE.i() || (bVarM = ba.c.f6289a.m(bVarE.a())) == null) ? bVarE : bVarM;
    }

    public final p f(ca.y0 y0Var) {
        m9.t.e(y0Var, "possiblyOverriddenProperty");
        ca.y0 y0VarA = ((ca.y0) kb.i.L(y0Var)).a();
        m9.t.d(y0VarA, "getOriginal(...)");
        if (y0VarA instanceof wb.n0) {
            wb.n0 n0Var = (wb.n0) y0VarA;
            bb.o oVarL1 = n0Var.J();
            ib.i.f fVar = eb.a.f9710d;
            m9.t.d(fVar, "propertySignature");
            eb.a.d dVar = (eb.a.d) db.f.a(oVarL1, fVar);
            if (dVar != null) {
                return new p.c(y0VarA, oVarL1, dVar, n0Var.c0(), n0Var.W());
            }
        } else if (y0VarA instanceof sa.f) {
            sa.f fVar2 = (sa.f) y0VarA;
            ca.g1 g1VarN = fVar2.n();
            wa.a aVar = g1VarN instanceof wa.a ? (wa.a) g1VarN : null;
            xa.l lVarB = aVar != null ? aVar.b() : null;
            if (lVarB instanceof ia.w) {
                return new p.a(((ia.w) lVarB).U());
            }
            if (lVarB instanceof ia.z) {
                Method methodU = ((ia.z) lVarB).U();
                ca.a1 a1VarJ = fVar2.j();
                ca.g1 g1VarN2 = a1VarJ != null ? a1VarJ.n() : null;
                wa.a aVar2 = g1VarN2 instanceof wa.a ? (wa.a) g1VarN2 : null;
                xa.l lVarB2 = aVar2 != null ? aVar2.b() : null;
                ia.z zVar = lVarB2 instanceof ia.z ? (ia.z) lVarB2 : null;
                return new p.b(methodU, zVar != null ? zVar.U() : null);
            }
            throw new i3("Incorrect resolution sequence for Java field " + y0VarA + " (source = " + lVarB + ')');
        }
        ca.z0 z0VarD = y0VarA.d();
        m9.t.b(z0VarD);
        n.e eVarD = d(z0VarD);
        ca.a1 a1VarJ2 = y0VarA.j();
        return new p.d(eVarD, a1VarJ2 != null ? d(a1VarJ2) : null);
    }

    public final n g(ca.z zVar) {
        Method methodU;
        fb.d.b bVarB;
        fb.d.b bVarE;
        m9.t.e(zVar, "possiblySubstitutedFunction");
        ca.z zVarA = ((ca.z) kb.i.L(zVar)).a();
        m9.t.d(zVarA, "getOriginal(...)");
        if (!(zVarA instanceof wb.b)) {
            if (zVarA instanceof sa.e) {
                ca.g1 g1VarN = ((sa.e) zVarA).n();
                wa.a aVar = g1VarN instanceof wa.a ? (wa.a) g1VarN : null;
                xa.l lVarB = aVar != null ? aVar.b() : null;
                ia.z zVar2 = lVarB instanceof ia.z ? (ia.z) lVarB : null;
                if (zVar2 != null && (methodU = zVar2.U()) != null) {
                    return new n.c(methodU);
                }
                throw new i3("Incorrect resolution sequence for Java method " + zVarA);
            }
            if (!(zVarA instanceof sa.b)) {
                if (b(zVarA)) {
                    return d(zVarA);
                }
                throw new i3("Unknown origin of " + zVarA + " (" + zVarA.getClass() + ')');
            }
            ca.g1 g1VarN2 = ((sa.b) zVarA).n();
            wa.a aVar2 = g1VarN2 instanceof wa.a ? (wa.a) g1VarN2 : null;
            xa.l lVarB2 = aVar2 != null ? aVar2.b() : null;
            if (lVarB2 instanceof ia.t) {
                return new n.b(((ia.t) lVarB2).U());
            }
            if (lVarB2 instanceof ia.q) {
                ia.q qVar = (ia.q) lVarB2;
                if (qVar.s()) {
                    return new n.a(qVar.y());
                }
            }
            throw new i3("Incorrect resolution sequence for Java constructor " + zVarA + " (" + lVarB2 + ')');
        }
        wb.t tVar = (wb.t) zVarA;
        ib.p pVarJ = tVar.J();
        if ((pVarJ instanceof bb.j) && (bVarE = fb.h.f10520a.e((bb.j) pVarJ, tVar.c0(), tVar.W())) != null) {
            return new n.e(bVarE);
        }
        if (!(pVarJ instanceof bb.e) || (bVarB = fb.h.f10520a.b((bb.e) pVarJ, tVar.c0(), tVar.W())) == null) {
            return d(zVarA);
        }
        ca.m mVarB = zVar.b();
        m9.t.d(mVarB, "getContainingDeclaration(...)");
        if (kb.k.b(mVarB)) {
            return new n.e(bVarB);
        }
        ca.m mVarB2 = zVar.b();
        m9.t.d(mVarB2, "getContainingDeclaration(...)");
        if (!kb.k.d(mVarB2)) {
            return new n.d(bVarB);
        }
        ca.l lVar = (ca.l) zVar;
        if (lVar.G()) {
            if (!m9.t.a(bVarB.e(), "constructor-impl") || !lc.p.A(bVarB.d(), ")V", false, 2, null)) {
                throw new IllegalArgumentException(("Invalid signature: " + bVarB).toString());
            }
        } else {
            if (!m9.t.a(bVarB.e(), "constructor-impl")) {
                throw new IllegalArgumentException(("Invalid signature: " + bVarB).toString());
            }
            ca.e eVarH = lVar.H();
            m9.t.d(eVarH, "getConstructedClass(...)");
            String strU = x9.o.u(eVarH);
            if (lc.p.A(bVarB.d(), ")V", false, 2, null)) {
                bVarB = fb.d.b.c(bVarB, null, lc.p.s0(bVarB.d(), "V") + strU, 1, null);
            } else if (!lc.p.A(bVarB.d(), strU, false, 2, null)) {
                throw new IllegalArgumentException(("Invalid signature: " + bVarB).toString());
            }
        }
        return new n.e(bVarB);
    }
}
