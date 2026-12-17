package ub;

import ca.b1;
import ca.f1;
import ca.g1;
import ca.k1;
import ca.s1;
import java.util.Spliterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f20483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f20484b;

    public l0(p pVar) {
        m9.t.e(pVar, "c");
        this.f20483a = pVar;
        this.f20484b = new g(pVar.c().q(), pVar.c().r());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final mb.g A(l0 l0Var, bb.o oVar, wb.n0 n0Var) {
        o0 o0VarJ = l0Var.j(l0Var.f20483a.e());
        m9.t.b(o0VarJ);
        e eVarD = l0Var.f20483a.c().d();
        yb.r0 r0VarG = n0Var.g();
        m9.t.d(r0VarG, "getReturnType(...)");
        return (mb.g) eVarD.c(o0VarJ, oVar, r0VarG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final xb.j B(l0 l0Var, bb.o oVar, wb.n0 n0Var) {
        return l0Var.f20483a.h().h(new k0(l0Var, oVar, n0Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final mb.g C(l0 l0Var, bb.o oVar, wb.n0 n0Var) {
        o0 o0VarJ = l0Var.j(l0Var.f20483a.e());
        m9.t.b(o0VarJ);
        e eVarD = l0Var.f20483a.c().d();
        yb.r0 r0VarG = n0Var.g();
        m9.t.d(r0VarG, "getReturnType(...)");
        return (mb.g) eVarD.g(o0VarJ, oVar, r0VarG);
    }

    private final List E(List list, ib.p pVar, d dVar) {
        ca.m mVarE = this.f20483a.e();
        m9.t.c(mVarE, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        ca.a aVar = (ca.a) mVarE;
        ca.m mVarB = aVar.b();
        m9.t.d(mVarB, "getContainingDeclaration(...)");
        o0 o0VarJ = j(mVarB);
        ArrayList arrayList = new ArrayList(z8.u.w(list, 10));
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                z8.u.v();
            }
            bb.v vVar = (bb.v) obj;
            int iR = vVar.Y() ? vVar.R() : 0;
            da.h hVarB = (o0VarJ == null || !db.b.f9414c.d(iR).booleanValue()) ? da.h.f9348e.b() : new wb.s0(this.f20483a.h(), new h0(this, o0VarJ, pVar, dVar, i10, vVar));
            gb.f fVarB = m0.b(this.f20483a.g(), vVar.S());
            yb.r0 r0VarU = this.f20483a.i().u(db.g.r(vVar, this.f20483a.j()));
            Boolean boolD = db.b.K.d(iR);
            m9.t.d(boolD, "get(...)");
            boolean zBooleanValue = boolD.booleanValue();
            Boolean boolD2 = db.b.L.d(iR);
            m9.t.d(boolD2, "get(...)");
            boolean zBooleanValue2 = boolD2.booleanValue();
            Boolean boolD3 = db.b.M.d(iR);
            m9.t.d(boolD3, "get(...)");
            boolean zBooleanValue3 = boolD3.booleanValue();
            bb.r rVarU = db.g.u(vVar, this.f20483a.j());
            yb.r0 r0VarU2 = rVarU != null ? this.f20483a.i().u(rVarU) : null;
            g1 g1Var = g1.f7161a;
            m9.t.d(g1Var, "NO_SOURCE");
            ca.a aVar2 = aVar;
            arrayList.add(new fa.u0(aVar2, null, i10, hVarB, fVarB, r0VarU, zBooleanValue, zBooleanValue2, zBooleanValue3, r0VarU2, g1Var));
            aVar = aVar2;
            i10 = i11;
        }
        return z8.u.J0(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List F(l0 l0Var, o0 o0Var, ib.p pVar, d dVar, int i10, bb.v vVar) {
        return z8.u.J0(l0Var.f20483a.c().d().d(o0Var, pVar, dVar, i10, vVar));
    }

    private final o0 j(ca.m mVar) {
        if (mVar instanceof ca.n0) {
            return new o0.b(((ca.n0) mVar).e(), this.f20483a.g(), this.f20483a.j(), this.f20483a.d());
        }
        if (mVar instanceof wb.m) {
            return ((wb.m) mVar).o1();
        }
        return null;
    }

    private final List k(List list, List list2, ib.p pVar, d dVar) {
        ca.m mVarE = this.f20483a.e();
        m9.t.c(mVarE, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        ca.a aVar = (ca.a) mVarE;
        ca.m mVarB = aVar.b();
        m9.t.d(mVarB, "getContainingDeclaration(...)");
        o0 o0VarJ = j(mVarB);
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                z8.u.v();
            }
            bb.r rVar = (bb.r) obj;
            bb.v vVar = (bb.v) z8.u.e0(list2, i10);
            b1 b1VarB = kb.h.b(aVar, this.f20483a.i().u(rVar), null, (o0VarJ == null || !db.b.f9414c.d((vVar == null || !vVar.Y()) ? 0 : vVar.R()).booleanValue()) ? da.h.f9348e.b() : new wb.s0(this.f20483a.h(), new i0(this, o0VarJ, pVar, dVar, i10, vVar)), i10);
            if (b1VarB != null) {
                arrayList.add(b1VarB);
            }
            i10 = i11;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List l(l0 l0Var, o0 o0Var, ib.p pVar, d dVar, int i10, bb.v vVar) {
        return z8.u.J0(l0Var.f20483a.c().d().b(o0Var, pVar, dVar, i10, vVar));
    }

    private final da.h m(ib.p pVar, int i10, d dVar) {
        return !db.b.f9414c.d(i10).booleanValue() ? da.h.f9348e.b() : new wb.s0(this.f20483a.h(), new e0(this, pVar, dVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List n(l0 l0Var, ib.p pVar, d dVar) {
        o0 o0VarJ = l0Var.j(l0Var.f20483a.e());
        List listJ0 = o0VarJ != null ? z8.u.J0(l0Var.f20483a.c().d().k(o0VarJ, pVar, dVar)) : null;
        return listJ0 == null ? z8.u.l() : listJ0;
    }

    private final b1 o() {
        ca.m mVarE = this.f20483a.e();
        ca.e eVar = mVarE instanceof ca.e ? (ca.e) mVarE : null;
        if (eVar != null) {
            return eVar.P0();
        }
        return null;
    }

    private final da.h p(bb.o oVar, boolean z10) {
        return !db.b.f9414c.d(oVar.H0()).booleanValue() ? da.h.f9348e.b() : new wb.s0(this.f20483a.h(), new f0(this, z10, oVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List q(l0 l0Var, boolean z10, bb.o oVar) {
        List listJ0;
        o0 o0VarJ = l0Var.j(l0Var.f20483a.e());
        if (o0VarJ != null) {
            listJ0 = z10 ? z8.u.J0(l0Var.f20483a.c().d().i(o0VarJ, oVar)) : z8.u.J0(l0Var.f20483a.c().d().j(o0VarJ, oVar));
        } else {
            listJ0 = null;
        }
        return listJ0 == null ? z8.u.l() : listJ0;
    }

    private final da.h r(ib.p pVar, d dVar) {
        return new wb.a(this.f20483a.h(), new g0(this, pVar, dVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List s(l0 l0Var, ib.p pVar, d dVar) {
        o0 o0VarJ = l0Var.j(l0Var.f20483a.e());
        List listF = o0VarJ != null ? l0Var.f20483a.c().d().f(o0VarJ, pVar, dVar) : null;
        return listF == null ? z8.u.l() : listF;
    }

    private final void t(wb.o0 o0Var, b1 b1Var, b1 b1Var2, List list, List list2, List list3, yb.r0 r0Var, ca.e0 e0Var, ca.u uVar, Map map) {
        o0Var.u1(b1Var, b1Var2, list, list2, list3, r0Var, e0Var, uVar, map);
    }

    private final int w(int i10) {
        return (i10 & 63) + ((i10 >> 8) << 6);
    }

    public static /* synthetic */ ca.y0 y(l0 l0Var, bb.o oVar, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return l0Var.x(oVar, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final xb.j z(l0 l0Var, bb.o oVar, wb.n0 n0Var) {
        return l0Var.f20483a.h().h(new j0(l0Var, oVar, n0Var));
    }

    public final k1 D(bb.s sVar) {
        m9.t.e(sVar, "proto");
        da.h.a aVar = da.h.f9348e;
        List<bb.b> listS = sVar.S();
        m9.t.d(listS, "getAnnotationList(...)");
        ArrayList arrayList = new ArrayList(z8.u.w(listS, 10));
        for (bb.b bVar : listS) {
            g gVar = this.f20484b;
            m9.t.b(bVar);
            arrayList.add(gVar.a(bVar, this.f20483a.g()));
        }
        wb.p0 p0Var = new wb.p0(this.f20483a.h(), this.f20483a.e(), aVar.a(arrayList), m0.b(this.f20483a.g(), sVar.a0()), q0.a(p0.f20533a, (bb.y) db.b.f9415d.d(sVar.Z())), sVar, this.f20483a.g(), this.f20483a.j(), this.f20483a.k(), this.f20483a.d());
        p pVar = this.f20483a;
        List listD0 = sVar.d0();
        m9.t.d(listD0, "getTypeParameterList(...)");
        p pVarB = p.b(pVar, p0Var, listD0, null, null, null, null, 60, null);
        p0Var.c1(pVarB.i().m(), pVarB.i().o(db.g.s(sVar, this.f20483a.j()), false), pVarB.i().o(db.g.e(sVar, this.f20483a.j()), false));
        return p0Var;
    }

    public final ca.d u(bb.e eVar, boolean z10) {
        m9.t.e(eVar, "proto");
        ca.m mVarE = this.f20483a.e();
        m9.t.c(mVarE, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        ca.e eVar2 = (ca.e) mVarE;
        int iS = eVar.S();
        d dVar = d.FUNCTION;
        wb.c cVar = new wb.c(eVar2, null, m(eVar, iS, dVar), z10, ca.b.a.DECLARATION, eVar, this.f20483a.g(), this.f20483a.j(), this.f20483a.k(), this.f20483a.d(), null, Spliterator.IMMUTABLE, null);
        l0 l0VarF = p.b(this.f20483a, cVar, z8.u.l(), null, null, null, null, 60, null).f();
        List listV = eVar.V();
        m9.t.d(listV, "getValueParameterList(...)");
        cVar.w1(l0VarF.E(listV, eVar, dVar), q0.a(p0.f20533a, (bb.y) db.b.f9415d.d(eVar.S())));
        cVar.m1(eVar2.w());
        cVar.c1(eVar2.O());
        cVar.e1(!db.b.f9426o.d(eVar.S()).booleanValue());
        return cVar;
    }

    public final f1 v(bb.j jVar) {
        yb.r0 r0VarU;
        m9.t.e(jVar, "proto");
        int iV0 = jVar.L0() ? jVar.v0() : w(jVar.x0());
        d dVar = d.FUNCTION;
        da.h hVarM = m(jVar, iV0, dVar);
        da.h hVarR = db.g.g(jVar) ? r(jVar, dVar) : da.h.f9348e.b();
        db.j jVarB = m9.t.a(ob.e.o(this.f20483a.e()).b(m0.b(this.f20483a.g(), jVar.w0())), r0.f20547a) ? db.j.f9462b.b() : this.f20483a.k();
        ca.m mVarE = this.f20483a.e();
        gb.f fVarB = m0.b(this.f20483a.g(), jVar.w0());
        p0 p0Var = p0.f20533a;
        da.h hVar = hVarR;
        wb.o0 o0Var = new wb.o0(mVarE, null, hVarM, fVarB, q0.b(p0Var, (bb.k) db.b.f9428q.d(iV0)), jVar, this.f20483a.g(), this.f20483a.j(), jVarB, this.f20483a.d(), null, Spliterator.IMMUTABLE, null);
        p pVar = this.f20483a;
        List listE0 = jVar.E0();
        m9.t.d(listE0, "getTypeParameterList(...)");
        p pVarB = p.b(pVar, o0Var, listE0, null, null, null, null, 60, null);
        bb.r rVarL = db.g.l(jVar, this.f20483a.j());
        b1 b1VarI = (rVarL == null || (r0VarU = pVarB.i().u(rVarL)) == null) ? null : kb.h.i(o0Var, r0VarU, hVar);
        b1 b1VarO = o();
        l0 l0VarF = pVarB.f();
        List listC = db.g.c(jVar, this.f20483a.j());
        List listK0 = jVar.k0();
        m9.t.d(listK0, "getContextParameterList(...)");
        List listK = l0VarF.k(listC, listK0, jVar, dVar);
        List listM = pVarB.i().m();
        l0 l0VarF2 = pVarB.f();
        List listI0 = jVar.I0();
        m9.t.d(listI0, "getValueParameterList(...)");
        t(o0Var, b1VarI, b1VarO, listK, listM, l0VarF2.E(listI0, jVar, dVar), pVarB.i().u(db.g.n(jVar, this.f20483a.j())), p0Var.b((bb.l) db.b.f9416e.d(iV0)), q0.a(p0Var, (bb.y) db.b.f9415d.d(iV0)), z8.p0.i());
        Boolean boolD = db.b.f9429r.d(iV0);
        m9.t.d(boolD, "get(...)");
        o0Var.l1(boolD.booleanValue());
        Boolean boolD2 = db.b.f9430s.d(iV0);
        m9.t.d(boolD2, "get(...)");
        o0Var.i1(boolD2.booleanValue());
        Boolean boolD3 = db.b.f9433v.d(iV0);
        m9.t.d(boolD3, "get(...)");
        o0Var.d1(boolD3.booleanValue());
        Boolean boolD4 = db.b.f9431t.d(iV0);
        m9.t.d(boolD4, "get(...)");
        o0Var.k1(boolD4.booleanValue());
        Boolean boolD5 = db.b.f9432u.d(iV0);
        m9.t.d(boolD5, "get(...)");
        o0Var.o1(boolD5.booleanValue());
        Boolean boolD6 = db.b.f9434w.d(iV0);
        m9.t.d(boolD6, "get(...)");
        o0Var.n1(boolD6.booleanValue());
        Boolean boolD7 = db.b.f9435x.d(iV0);
        m9.t.d(boolD7, "get(...)");
        o0Var.c1(boolD7.booleanValue());
        o0Var.e1(!db.b.f9436y.d(iV0).booleanValue());
        y8.v vVarA = this.f20483a.c().h().a(jVar, o0Var, this.f20483a.j(), pVarB.i());
        if (vVarA != null) {
            o0Var.a1((ca.a.InterfaceC0120a) vVarA.c(), vVarA.d());
        }
        return o0Var;
    }

    public final ca.y0 x(bb.o oVar, boolean z10) {
        da.h hVarM;
        db.b.d dVar;
        db.b.d dVar2;
        p0 p0Var;
        fa.l0 l0VarD;
        boolean z11;
        fa.m0 m0Var;
        yb.r0 r0VarU;
        m9.t.e(oVar, "proto");
        int iH0 = oVar.b1() ? oVar.H0() : w(oVar.N0());
        if (z10) {
            da.h.a aVar = da.h.f9348e;
            List<bb.b> listM0 = oVar.m0();
            m9.t.d(listM0, "getAnnotationList(...)");
            ArrayList arrayList = new ArrayList(z8.u.w(listM0, 10));
            for (bb.b bVar : listM0) {
                g gVar = this.f20484b;
                m9.t.b(bVar);
                arrayList.add(gVar.a(bVar, this.f20483a.g()));
            }
            hVarM = aVar.a(arrayList);
        } else {
            hVarM = null;
        }
        ca.m mVarE = this.f20483a.e();
        if (hVarM == null) {
            hVarM = m(oVar, iH0, d.PROPERTY);
        }
        p0 p0Var2 = p0.f20533a;
        db.b.d dVar3 = db.b.f9416e;
        ca.e0 e0VarB = p0Var2.b((bb.l) dVar3.d(iH0));
        db.b.d dVar4 = db.b.f9415d;
        ca.u uVarA = q0.a(p0Var2, (bb.y) dVar4.d(iH0));
        Boolean boolD = db.b.A.d(iH0);
        m9.t.d(boolD, "get(...)");
        boolean zBooleanValue = boolD.booleanValue();
        gb.f fVarB = m0.b(this.f20483a.g(), oVar.M0());
        ca.b.a aVarB = q0.b(p0Var2, (bb.k) db.b.f9428q.d(iH0));
        Boolean boolD2 = db.b.E.d(iH0);
        m9.t.d(boolD2, "get(...)");
        boolean zBooleanValue2 = boolD2.booleanValue();
        da.h hVar = hVarM;
        Boolean boolD3 = db.b.D.d(iH0);
        m9.t.d(boolD3, "get(...)");
        boolean zBooleanValue3 = boolD3.booleanValue();
        Boolean boolD4 = db.b.G.d(iH0);
        m9.t.d(boolD4, "get(...)");
        boolean zBooleanValue4 = boolD4.booleanValue();
        Boolean boolD5 = db.b.H.d(iH0);
        m9.t.d(boolD5, "get(...)");
        boolean zBooleanValue5 = boolD5.booleanValue();
        Boolean boolD6 = db.b.I.d(iH0);
        m9.t.d(boolD6, "get(...)");
        int i10 = iH0;
        wb.n0 n0Var = new wb.n0(mVarE, null, hVar, e0VarB, uVarA, zBooleanValue, fVarB, aVarB, zBooleanValue2, zBooleanValue3, zBooleanValue4, zBooleanValue5, boolD6.booleanValue(), oVar, this.f20483a.g(), this.f20483a.j(), this.f20483a.k(), this.f20483a.d());
        p pVar = this.f20483a;
        List listZ0 = oVar.Z0();
        m9.t.d(listZ0, "getTypeParameterList(...)");
        p pVarB = p.b(pVar, n0Var, listZ0, null, null, null, null, 60, null);
        Boolean boolD7 = db.b.B.d(i10);
        m9.t.d(boolD7, "get(...)");
        boolean zBooleanValue6 = boolD7.booleanValue();
        da.h hVarR = (zBooleanValue6 && db.g.h(oVar)) ? r(oVar, d.PROPERTY_GETTER) : da.h.f9348e.b();
        yb.r0 r0VarU2 = pVarB.i().u(db.g.o(oVar, this.f20483a.j()));
        List listM = pVarB.i().m();
        b1 b1VarO = o();
        bb.r rVarM = db.g.m(oVar, this.f20483a.j());
        b1 b1VarI = (rVarM == null || (r0VarU = pVarB.i().u(rVarM)) == null) ? null : kb.h.i(n0Var, r0VarU, hVarR);
        l0 l0VarF = pVarB.f();
        List listD = db.g.d(oVar, this.f20483a.j());
        List listU0 = oVar.u0();
        m9.t.d(listU0, "getContextParameterList(...)");
        d dVar5 = d.PROPERTY_GETTER;
        n0Var.h1(r0VarU2, listM, b1VarO, b1VarI, l0VarF.k(listD, listU0, oVar, dVar5));
        Boolean boolD8 = db.b.f9414c.d(i10);
        m9.t.d(boolD8, "get(...)");
        int iB = db.b.b(boolD8.booleanValue(), (bb.y) dVar4.d(i10), (bb.l) dVar3.d(i10), false, false, false);
        if (zBooleanValue6) {
            int iL0 = oVar.c1() ? oVar.L0() : iB;
            Boolean boolD9 = db.b.N.d(iL0);
            m9.t.d(boolD9, "get(...)");
            boolean zBooleanValue7 = boolD9.booleanValue();
            Boolean boolD10 = db.b.O.d(iL0);
            m9.t.d(boolD10, "get(...)");
            boolean zBooleanValue8 = boolD10.booleanValue();
            Boolean boolD11 = db.b.P.d(iL0);
            m9.t.d(boolD11, "get(...)");
            boolean zBooleanValue9 = boolD11.booleanValue();
            da.h hVarM2 = m(oVar, iL0, dVar5);
            if (zBooleanValue7) {
                p0Var = p0Var2;
                dVar = dVar4;
                dVar2 = dVar3;
                l0VarD = new fa.l0(n0Var, hVarM2, p0Var2.b((bb.l) dVar3.d(iL0)), q0.a(p0Var2, (bb.y) dVar4.d(iL0)), !zBooleanValue7, zBooleanValue8, zBooleanValue9, n0Var.k(), null, g1.f7161a);
            } else {
                dVar = dVar4;
                dVar2 = dVar3;
                p0Var = p0Var2;
                l0VarD = kb.h.d(n0Var, hVarM2);
                m9.t.b(l0VarD);
            }
            l0VarD.V0(n0Var.g());
        } else {
            dVar = dVar4;
            dVar2 = dVar3;
            p0Var = p0Var2;
            l0VarD = null;
        }
        if (db.b.C.d(i10).booleanValue()) {
            if (oVar.j1()) {
                iB = oVar.V0();
            }
            int i11 = iB;
            Boolean boolD12 = db.b.N.d(i11);
            m9.t.d(boolD12, "get(...)");
            boolean zBooleanValue10 = boolD12.booleanValue();
            Boolean boolD13 = db.b.O.d(i11);
            m9.t.d(boolD13, "get(...)");
            boolean zBooleanValue11 = boolD13.booleanValue();
            Boolean boolD14 = db.b.P.d(i11);
            m9.t.d(boolD14, "get(...)");
            boolean zBooleanValue12 = boolD14.booleanValue();
            d dVar6 = d.PROPERTY_SETTER;
            da.h hVarM3 = m(oVar, i11, dVar6);
            if (zBooleanValue10) {
                p0 p0Var3 = p0Var;
                z11 = true;
                fa.m0 m0Var2 = new fa.m0(n0Var, hVarM3, p0Var3.b((bb.l) dVar2.d(i11)), q0.a(p0Var3, (bb.y) dVar.d(i11)), !zBooleanValue10, zBooleanValue11, zBooleanValue12, n0Var.k(), null, g1.f7161a);
                m0Var = m0Var2;
                m0Var.W0((s1) z8.u.x0(p.b(pVarB, m0Var2, z8.u.l(), null, null, null, null, 60, null).f().E(z8.u.e(oVar.W0()), oVar, dVar6)));
            } else {
                z11 = true;
                fa.m0 m0VarE = kb.h.e(n0Var, hVarM3, da.h.f9348e.b());
                m9.t.b(m0VarE);
                m0Var = m0VarE;
            }
        } else {
            z11 = true;
            m0Var = null;
        }
        if (db.b.F.d(i10).booleanValue()) {
            n0Var.R0(new c0(this, oVar, n0Var));
        }
        ca.m mVarE2 = this.f20483a.e();
        ca.e eVar = mVarE2 instanceof ca.e ? (ca.e) mVarE2 : null;
        if ((eVar != null ? eVar.k() : null) == ca.f.ANNOTATION_CLASS) {
            n0Var.R0(new d0(this, oVar, n0Var));
        }
        n0Var.b1(l0VarD, m0Var, new fa.r(p(oVar, false), n0Var), new fa.r(p(oVar, z11), n0Var));
        return n0Var;
    }
}
