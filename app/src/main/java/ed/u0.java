package ed;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class u0 {
    public static final ad.f a(ad.f fVar, fd.b bVar) {
        ad.f fVarA;
        m9.t.e(fVar, "<this>");
        m9.t.e(bVar, "module");
        if (!m9.t.a(fVar.k(), ad.l.a.f1023a)) {
            return fVar.m() ? a(fVar.t(0), bVar) : fVar;
        }
        ad.f fVarB = ad.b.b(bVar, fVar);
        return (fVarB == null || (fVarA = a(fVarB, bVar)) == null) ? fVar : fVarA;
    }

    public static final t0 b(dd.b bVar, ad.f fVar) {
        m9.t.e(bVar, "<this>");
        m9.t.e(fVar, "desc");
        ad.l lVarK = fVar.k();
        if (lVarK instanceof ad.c) {
            return t0.POLY_OBJ;
        }
        if (m9.t.a(lVarK, ad.m.b.f1026a)) {
            return t0.LIST;
        }
        if (!m9.t.a(lVarK, ad.m.c.f1027a)) {
            return t0.OBJ;
        }
        ad.f fVarA = a(fVar.t(0), bVar.d());
        ad.l lVarK2 = fVarA.k();
        if ((lVarK2 instanceof ad.d) || m9.t.a(lVarK2, ad.l.b.f1024a)) {
            return t0.MAP;
        }
        if (bVar.c().c()) {
            return t0.LIST;
        }
        throw z.c(fVarA);
    }
}
