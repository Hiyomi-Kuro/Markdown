package ba;

import java.util.Collection;
import z8.x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f6309a = new d();

    private d() {
    }

    public static /* synthetic */ ca.e f(d dVar, gb.c cVar, z9.i iVar, Integer num, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            num = null;
        }
        return dVar.e(cVar, iVar, num);
    }

    public final ca.e a(ca.e eVar) {
        m9.t.e(eVar, "mutable");
        gb.c cVarO = c.f6289a.o(kb.i.m(eVar));
        if (cVarO != null) {
            ca.e eVarP = ob.e.m(eVar).p(cVarO);
            m9.t.d(eVarP, "getBuiltInClassByFqName(...)");
            return eVarP;
        }
        throw new IllegalArgumentException("Given class " + eVar + " is not a mutable collection");
    }

    public final ca.e b(ca.e eVar) {
        m9.t.e(eVar, "readOnly");
        gb.c cVarP = c.f6289a.p(kb.i.m(eVar));
        if (cVarP != null) {
            ca.e eVarP = ob.e.m(eVar).p(cVarP);
            m9.t.d(eVarP, "getBuiltInClassByFqName(...)");
            return eVarP;
        }
        throw new IllegalArgumentException("Given class " + eVar + " is not a read-only collection");
    }

    public final boolean c(ca.e eVar) {
        m9.t.e(eVar, "mutable");
        return c.f6289a.k(kb.i.m(eVar));
    }

    public final boolean d(ca.e eVar) {
        m9.t.e(eVar, "readOnly");
        return c.f6289a.l(kb.i.m(eVar));
    }

    public final ca.e e(gb.c cVar, z9.i iVar, Integer num) {
        m9.t.e(cVar, "fqName");
        m9.t.e(iVar, "builtIns");
        gb.b bVarM = (num == null || !m9.t.a(cVar, c.f6289a.h())) ? c.f6289a.m(cVar) : z9.o.a(num.intValue());
        if (bVarM != null) {
            return iVar.p(bVarM.a());
        }
        return null;
    }

    public final Collection g(gb.c cVar, z9.i iVar) {
        m9.t.e(cVar, "fqName");
        m9.t.e(iVar, "builtIns");
        ca.e eVarF = f(this, cVar, iVar, null, 4, null);
        if (eVarF == null) {
            return x0.d();
        }
        gb.c cVarP = c.f6289a.p(ob.e.p(eVarF));
        if (cVarP == null) {
            return x0.c(eVarF);
        }
        ca.e eVarP = iVar.p(cVarP);
        m9.t.d(eVarP, "getBuiltInClassByFqName(...)");
        return z8.u.o(eVarF, eVarP);
    }
}
