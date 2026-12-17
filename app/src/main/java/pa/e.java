package pa;

import bb.o;
import bb.r;
import bb.s;
import java.util.List;
import la.j;
import la.q;
import la.u;
import la.v;
import la.w;
import la.x;
import la.z;
import m9.t;
import na.i;
import na.k;
import na.l;
import na.n;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements n {
    @Override // na.n
    public void a(j jVar, bb.e eVar, ma.e eVar2) {
        t.e(jVar, "kmConstructor");
        t.e(eVar, "proto");
        t.e(eVar2, "c");
        b bVarB = c.b(jVar);
        List<bb.b> listN = eVar.N();
        t.d(listN, "getAnnotationList(...)");
        List listA = jVar.a();
        for (bb.b bVar : listN) {
            t.b(bVar);
            listA.add(ma.f.b(bVar, eVar2.e()));
        }
        fb.d.b bVarB2 = fb.h.f10520a.b(eVar, eVar2.e(), eVar2.g());
        bVarB.a(bVarB2 != null ? oa.c.b(bVarB2) : null);
    }

    @Override // na.n
    public i b() {
        return null;
    }

    @Override // na.n
    public na.h c() {
        return new f();
    }

    @Override // na.n
    public na.d d() {
        return null;
    }

    @Override // na.n
    public na.j e() {
        return new g();
    }

    @Override // na.n
    public void f(la.g gVar, bb.c cVar, ma.e eVar) {
        String strB;
        t.e(gVar, "kmClass");
        t.e(cVar, "proto");
        t.e(eVar, "c");
        pa.a aVarA = c.a(gVar);
        List<bb.b> listQ0 = cVar.q0();
        t.d(listQ0, "getAnnotationList(...)");
        List listD = gVar.d();
        for (bb.b bVar : listQ0) {
            t.b(bVar);
            listD.add(ma.f.b(bVar, eVar.e()));
        }
        ib.i.f fVar = eb.a.f9717k;
        t.d(fVar, "anonymousObjectOriginName");
        Integer num = (Integer) db.f.a(cVar, fVar);
        if (num != null) {
            aVarA.c(eVar.b(num.intValue()));
        }
        for (o oVar : (java.lang.Iterable<o>) cVar.u(eb.a.f9716j)) {
            List listB = aVarA.b();
            t.b(oVar);
            listB.add(ma.g.q(oVar, eVar));
        }
        ib.i.f fVar2 = eb.a.f9715i;
        t.d(fVar2, "classModuleName");
        Integer num2 = (Integer) db.f.a(cVar, fVar2);
        if (num2 == null || (strB = eVar.b(num2.intValue())) == null) {
            strB = "main";
        }
        aVarA.e(strB);
        ib.i.f fVar3 = eb.a.f9718l;
        t.d(fVar3, "jvmClassFlags");
        Integer num3 = (Integer) db.f.a(cVar, fVar3);
        if (num3 != null) {
            aVarA.d(num3.intValue());
        }
    }

    @Override // na.n
    public void g(w wVar, s sVar, ma.e eVar) {
        t.e(wVar, "kmTypeAlias");
        t.e(sVar, "proto");
        t.e(eVar, "c");
    }

    @Override // na.n
    public void h(v vVar, r rVar, ma.e eVar) {
        t.e(vVar, "kmType");
        t.e(rVar, "proto");
        t.e(eVar, "c");
        g gVarE = c.e(vVar);
        Object objU = rVar.u(eb.a.f9713g);
        t.d(objU, "getExtension(...)");
        gVarE.b(((Boolean) objU).booleanValue());
        for (bb.b bVar : (List<bb.b>) rVar.u(eb.a.f9712f)) {
            List listA = gVarE.a();
            t.b(bVar);
            listA.add(ma.f.b(bVar, eVar.e()));
        }
    }

    @Override // na.n
    public void i(q qVar, bb.h hVar, ma.e eVar) {
        t.e(qVar, "kmEnumEntry");
        t.e(hVar, "proto");
        t.e(eVar, "c");
        for (bb.b bVar : (java.lang.Iterable<bb.b>) hVar.H()) {
            List listA = qVar.a();
            t.b(bVar);
            listA.add(ma.f.b(bVar, eVar.e()));
        }
    }

    @Override // na.n
    public na.b j() {
        return new pa.a();
    }

    @Override // na.n
    public na.g k() {
        return new d();
    }

    @Override // na.n
    public void l(la.s sVar, bb.j jVar, ma.e eVar) {
        t.e(sVar, "kmFunction");
        t.e(jVar, "proto");
        t.e(eVar, "c");
        d dVarC = c.c(sVar);
        List<bb.b> listF0 = jVar.f0();
        t.d(listF0, "getAnnotationList(...)");
        List listA = sVar.a();
        for (bb.b bVar : listF0) {
            t.b(bVar);
            listA.add(ma.f.b(bVar, eVar.e()));
        }
        List<bb.b> listU0 = jVar.u0();
        t.d(listU0, "getExtensionReceiverAnnotationList(...)");
        List listC = sVar.c();
        for (bb.b bVar2 : listU0) {
            t.b(bVar2);
            listC.add(ma.f.b(bVar2, eVar.e()));
        }
        fb.d.b bVarE = fb.h.f10520a.e(jVar, eVar.e(), eVar.g());
        dVarC.b(bVarE != null ? oa.c.b(bVarE) : null);
        ib.i.f fVar = eb.a.f9709c;
        t.d(fVar, "lambdaClassOriginName");
        Integer num = (Integer) db.f.a(jVar, fVar);
        if (num != null) {
            dVarC.a(eVar.b(num.intValue()));
        }
    }

    @Override // na.n
    public void m(z zVar, bb.v vVar, ma.e eVar) {
        t.e(zVar, "kmValueParameter");
        t.e(vVar, "proto");
        t.e(eVar, "c");
        List<bb.b> listN = vVar.N();
        t.d(listN, "getAnnotationList(...)");
        List listA = zVar.a();
        for (bb.b bVar : listN) {
            t.b(bVar);
            listA.add(ma.f.b(bVar, eVar.e()));
        }
    }

    @Override // na.n
    public k n() {
        return new h();
    }

    @Override // na.n
    public void o(la.t tVar, o oVar, ma.e eVar) {
        t.e(tVar, "kmProperty");
        t.e(oVar, "proto");
        t.e(eVar, "c");
        f fVarD = c.d(tVar);
        List<bb.b> listM0 = oVar.m0();
        t.d(listM0, "getAnnotationList(...)");
        List listA = tVar.a();
        for (bb.b bVar : listM0) {
            t.b(bVar);
            listA.add(ma.f.b(bVar, eVar.e()));
        }
        List<bb.b> listK0 = oVar.K0();
        t.d(listK0, "getGetterAnnotationList(...)");
        List listA2 = tVar.h().a();
        for (bb.b bVar2 : listK0) {
            t.b(bVar2);
            listA2.add(ma.f.b(bVar2, eVar.e()));
        }
        u uVarI = tVar.i();
        if (uVarI != null) {
            List<bb.b> listU0 = oVar.U0();
            t.d(listU0, "getSetterAnnotationList(...)");
            List listA3 = uVarI.a();
            for (bb.b bVar3 : listU0) {
                t.b(bVar3);
                listA3.add(ma.f.b(bVar3, eVar.e()));
            }
        }
        List<bb.b> listG0 = oVar.G0();
        t.d(listG0, "getExtensionReceiverAnnotationList(...)");
        List listE = tVar.e();
        for (bb.b bVar4 : listG0) {
            t.b(bVar4);
            listE.add(ma.f.b(bVar4, eVar.e()));
        }
        List<bb.b> listP0 = oVar.p0();
        t.d(listP0, "getBackingFieldAnnotationList(...)");
        List listB = tVar.b();
        for (bb.b bVar5 : listP0) {
            t.b(bVar5);
            listB.add(ma.f.b(bVar5, eVar.e()));
        }
        List<bb.b> listD0 = oVar.D0();
        t.d(listD0, "getDelegateFieldAnnotationList(...)");
        List listD = tVar.d();
        for (bb.b bVar6 : listD0) {
            t.b(bVar6);
            listD.add(ma.f.b(bVar6, eVar.e()));
        }
        fb.d.a aVarD = fb.h.d(fb.h.f10520a, oVar, eVar.e(), eVar.g(), false, 8, null);
        ib.i.f fVar = eb.a.f9710d;
        t.d(fVar, "propertySignature");
        eb.a.d dVar = (eb.a.d) db.f.a(oVar, fVar);
        eb.a.c cVarB = (dVar == null || !dVar.G()) ? null : dVar.B();
        eb.a.c cVarC = (dVar == null || !dVar.H()) ? null : dVar.C();
        Object objU = oVar.u(eb.a.f9711e);
        t.d(objU, "getExtension(...)");
        fVarD.c(((Number) objU).intValue());
        fVarD.a(aVarD != null ? oa.c.a(aVarD) : null);
        fVarD.b(cVarB != null ? new oa.d(eVar.b(cVarB.x()), eVar.b(cVarB.w())) : null);
        fVarD.d(cVarC != null ? new oa.d(eVar.b(cVarC.x()), eVar.b(cVarC.w())) : null);
        eb.a.c cVarD = (dVar == null || !dVar.I()) ? null : dVar.D();
        fVarD.e(cVarD != null ? new oa.d(eVar.b(cVarD.x()), eVar.b(cVarD.w())) : null);
        eb.a.c cVarZ = (dVar == null || !dVar.E()) ? null : dVar.z();
        fVarD.f(cVarZ != null ? new oa.d(eVar.b(cVarZ.x()), eVar.b(cVarZ.w())) : null);
    }

    @Override // na.n
    public l p() {
        return null;
    }

    @Override // na.n
    public void q(x xVar, bb.t tVar, ma.e eVar) {
        t.e(xVar, "kmTypeParameter");
        t.e(tVar, "proto");
        t.e(eVar, "c");
        h hVarF = c.f(xVar);
        for (bb.b bVar : (List<bb.b>) tVar.u(eb.a.f9714h)) {
            List listA = hVarF.a();
            t.b(bVar);
            listA.add(ma.f.b(bVar, eVar.e()));
        }
    }

    @Override // na.n
    public na.c r() {
        return new b();
    }
}
