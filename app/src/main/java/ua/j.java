package ua;

import ca.s1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import yb.c1;
import yb.h2;
import yb.m2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class j implements sa.g {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final /* synthetic */ t9.k[] f20339i = {m9.p0.g(new m9.g0(j.class, "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;", 0)), m9.p0.g(new m9.g0(j.class, "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;", 0)), m9.p0.g(new m9.g0(j.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ta.k f20340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final xa.a f20341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final xb.j f20342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final xb.i f20343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final wa.a f20344e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final xb.i f20345f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f20346g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f20347h;

    public j(ta.k kVar, xa.a aVar, boolean z10) {
        m9.t.e(kVar, "c");
        m9.t.e(aVar, "javaAnnotation");
        this.f20340a = kVar;
        this.f20341b = aVar;
        this.f20342c = kVar.e().h(new g(this));
        this.f20343d = kVar.e().f(new h(this));
        this.f20344e = kVar.a().t().a(aVar);
        this.f20345f = kVar.e().f(new i(this));
        this.f20346g = aVar.j();
        this.f20347h = aVar.x() || z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map f(j jVar) {
        Collection<xa.b> collectionD = jVar.f20341b.d();
        ArrayList arrayList = new ArrayList();
        for (xa.b bVar : collectionD) {
            gb.f name = bVar.getName();
            if (name == null) {
                name = qa.j0.f16921c;
            }
            mb.g gVarM = jVar.m(bVar);
            y8.v vVarA = gVarM != null ? y8.c0.a(name, gVarM) : null;
            if (vVarA != null) {
                arrayList.add(vVarA);
            }
        }
        return z8.p0.r(arrayList);
    }

    private final ca.e g(gb.c cVar) {
        return ca.y.d(this.f20340a.d(), gb.b.f10911d.c(cVar), this.f20340a.a().b().f().r());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final gb.c h(j jVar) {
        gb.b bVarI = jVar.f20341b.i();
        if (bVarI != null) {
            return bVarI.a();
        }
        return null;
    }

    private final mb.g m(xa.b bVar) {
        if (bVar instanceof xa.o) {
            return mb.i.f(mb.i.f14474a, ((xa.o) bVar).getValue(), null, 2, null);
        }
        if (bVar instanceof xa.m) {
            xa.m mVar = (xa.m) bVar;
            return q(mVar.b(), mVar.d());
        }
        if (!(bVar instanceof xa.e)) {
            if (bVar instanceof xa.c) {
                return o(((xa.c) bVar).a());
            }
            if (bVar instanceof xa.h) {
                return r(((xa.h) bVar).c());
            }
            return null;
        }
        xa.e eVar = (xa.e) bVar;
        gb.f name = eVar.getName();
        if (name == null) {
            name = qa.j0.f16921c;
        }
        m9.t.b(name);
        return p(name, eVar.e());
    }

    private final mb.g o(xa.a aVar) {
        return new mb.a(new j(this.f20340a, aVar, false, 4, null));
    }

    private final mb.g p(gb.f fVar, List list) {
        yb.r0 r0VarM;
        if (yb.v0.a(getType())) {
            return null;
        }
        ca.e eVarL = ob.e.l(this);
        m9.t.b(eVarL);
        s1 s1VarB = ra.a.b(fVar, eVarL);
        if (s1VarB == null || (r0VarM = s1VarB.getType()) == null) {
            r0VarM = this.f20340a.a().m().i().m(m2.INVARIANT, ac.l.d(ac.k.S0, new String[0]));
            m9.t.d(r0VarM, "getArrayType(...)");
        }
        ArrayList arrayList = new ArrayList(z8.u.w(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            mb.g gVarM = m((xa.b) it.next());
            if (gVarM == null) {
                gVarM = new mb.u();
            }
            arrayList.add(gVarM);
        }
        return mb.i.f14474a.c(arrayList, r0VarM);
    }

    private final mb.g q(gb.b bVar, gb.f fVar) {
        if (bVar == null || fVar == null) {
            return null;
        }
        return new mb.k(bVar, fVar);
    }

    private final mb.g r(xa.x xVar) {
        return mb.s.f14492b.a(this.f20340a.g().p(xVar, va.b.b(h2.COMMON, false, false, null, 7, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c1 s(j jVar) {
        gb.c cVarE = jVar.e();
        if (cVarE == null) {
            return ac.l.d(ac.k.T0, jVar.f20341b.toString());
        }
        ca.e eVarF = ba.d.f(ba.d.f6309a, cVarE, jVar.f20340a.d().i(), null, 4, null);
        if (eVarF == null) {
            xa.g gVarB = jVar.f20341b.B();
            eVarF = gVarB != null ? jVar.f20340a.a().n().a(gVarB) : null;
            if (eVarF == null) {
                eVarF = jVar.g(cVarE);
            }
        }
        return eVarF.w();
    }

    @Override // da.c
    public Map a() {
        return (Map) xb.m.a(this.f20345f, this, f20339i[2]);
    }

    @Override // da.c
    public gb.c e() {
        return (gb.c) xb.m.b(this.f20342c, this, f20339i[0]);
    }

    @Override // da.c
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public wa.a n() {
        return this.f20344e;
    }

    @Override // sa.g
    public boolean j() {
        return this.f20346g;
    }

    @Override // da.c
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public c1 getType() {
        return (c1) xb.m.a(this.f20343d, this, f20339i[1]);
    }

    public final boolean l() {
        return this.f20347h;
    }

    public String toString() {
        return jb.n.O(jb.n.f12994h, this, null, 2, null);
    }

    public /* synthetic */ j(ta.k kVar, xa.a aVar, boolean z10, int i10, m9.k kVar2) {
        this(kVar, aVar, (i10 & 4) != 0 ? false : z10);
    }
}
