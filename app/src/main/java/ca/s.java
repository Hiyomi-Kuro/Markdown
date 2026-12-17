package ca;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class s {
    public static final h a(m mVar) {
        m9.t.e(mVar, "<this>");
        m mVarB = mVar.b();
        if (mVarB != null && !(mVar instanceof n0)) {
            if (!b(mVarB)) {
                return a(mVarB);
            }
            if (mVarB instanceof h) {
                return (h) mVarB;
            }
        }
        return null;
    }

    public static final boolean b(m mVar) {
        m9.t.e(mVar, "<this>");
        return mVar.b() instanceof n0;
    }

    public static final boolean c(z zVar) {
        yb.c1 c1VarW;
        yb.r0 r0VarD;
        yb.r0 r0VarG;
        m9.t.e(zVar, "<this>");
        m mVarB = zVar.b();
        e eVar = mVarB instanceof e ? (e) mVarB : null;
        if (eVar != null) {
            e eVar2 = kb.k.g(eVar) ? eVar : null;
            if (eVar2 != null && (c1VarW = eVar2.w()) != null && (r0VarD = dc.d.D(c1VarW)) != null && (r0VarG = zVar.g()) != null && m9.t.a(zVar.getName(), fc.t.f10572e) && ((dc.d.s(r0VarG) || dc.d.t(r0VarG)) && zVar.l().size() == 1)) {
                yb.r0 type = ((s1) zVar.l().get(0)).getType();
                m9.t.d(type, "getType(...)");
                if (m9.t.a(dc.d.D(type), r0VarD) && zVar.v0().isEmpty() && zVar.n0() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final e d(h0 h0Var, gb.c cVar, ka.b bVar) {
        rb.k kVarE0;
        m9.t.e(h0Var, "<this>");
        m9.t.e(cVar, "fqName");
        m9.t.e(bVar, "lookupLocation");
        if (cVar.c()) {
            return null;
        }
        h hVarE = h0Var.z0(cVar.d()).u().e(cVar.f(), bVar);
        e eVar = hVarE instanceof e ? (e) hVarE : null;
        if (eVar != null) {
            return eVar;
        }
        e eVarD = d(h0Var, cVar.d(), bVar);
        h hVarE2 = (eVarD == null || (kVarE0 = eVarD.E0()) == null) ? null : kVarE0.e(cVar.f(), bVar);
        if (hVarE2 instanceof e) {
            return (e) hVarE2;
        }
        return null;
    }
}
