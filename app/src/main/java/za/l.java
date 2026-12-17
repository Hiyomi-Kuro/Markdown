package za;

import ca.j1;
import ca.m0;
import java.util.List;
import ya.m1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements qa.a0 {
        a() {
        }

        @Override // qa.a0
        public List a(gb.b bVar) {
            m9.t.e(bVar, "classId");
            return null;
        }
    }

    public static final k a(ca.h0 h0Var, xb.n nVar, m0 m0Var, ta.j jVar, v vVar, n nVar2, ub.w wVar, db.c cVar) {
        m9.t.e(h0Var, "module");
        m9.t.e(nVar, "storageManager");
        m9.t.e(m0Var, "notFoundClasses");
        m9.t.e(jVar, "lazyJavaPackageFragmentProvider");
        m9.t.e(vVar, "reflectKotlinClassFinder");
        m9.t.e(nVar2, "deserializedDescriptorResolver");
        m9.t.e(wVar, "errorReporter");
        m9.t.e(cVar, "metadataVersion");
        return new k(nVar, h0Var, ub.o.a.f20513a, new o(vVar, nVar2), i.a(h0Var, m0Var, nVar, vVar, cVar), jVar, m0Var, wVar, ka.c.a.f13373a, ub.m.f20485a.a(), zb.p.f24659b.a(), new bc.a(z8.u.e(yb.x.f24028a)));
    }

    public static final ta.j b(qa.u uVar, ca.h0 h0Var, xb.n nVar, m0 m0Var, v vVar, n nVar2, ub.w wVar, wa.b bVar, ta.n nVar3, d0 d0Var) {
        m9.t.e(uVar, "javaClassFinder");
        m9.t.e(h0Var, "module");
        m9.t.e(nVar, "storageManager");
        m9.t.e(m0Var, "notFoundClasses");
        m9.t.e(vVar, "reflectKotlinClassFinder");
        m9.t.e(nVar2, "deserializedDescriptorResolver");
        m9.t.e(wVar, "errorReporter");
        m9.t.e(bVar, "javaSourceElementFactory");
        m9.t.e(nVar3, "singleModuleClassResolver");
        m9.t.e(d0Var, "packagePartProvider");
        qa.e0 e0VarB = qa.e0.f16893d.b(new y8.m(1, 9));
        ra.o oVar = ra.o.f17328a;
        m9.t.d(oVar, "DO_NOTHING");
        ra.j jVar = ra.j.f17321a;
        m9.t.d(jVar, "EMPTY");
        ra.i.a aVar = ra.i.a.f17320a;
        qb.b bVar2 = new qb.b(nVar, z8.u.l());
        j1.a aVar2 = j1.a.f7166a;
        ka.c.a aVar3 = ka.c.a.f13373a;
        z9.n nVar4 = new z9.n(h0Var, m0Var);
        qa.d dVar = new qa.d(e0VarB);
        ta.e.a aVar4 = ta.e.a.f19513a;
        return new ta.j(new ta.d(nVar, uVar, vVar, nVar2, oVar, wVar, jVar, aVar, bVar2, bVar, nVar3, d0Var, aVar2, aVar3, h0Var, nVar4, dVar, new m1(new ya.h(aVar4)), qa.v.a.f17028a, aVar4, zb.p.f24659b.a(), e0VarB, new a(), null, 8388608, null));
    }
}
