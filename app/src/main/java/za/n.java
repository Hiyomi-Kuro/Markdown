package za;

import ca.n0;
import java.util.Collection;
import java.util.Set;
import wb.m0;
import wb.t0;
import z8.x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f24598b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set f24599c = x0.c(ab.a.EnumC0013a.CLASS);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Set f24600d = x0.g(ab.a.EnumC0013a.FILE_FACADE, ab.a.EnumC0013a.MULTIFILE_CLASS_PART);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final db.c f24601e = new db.c(1, 1, 2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final db.c f24602f = new db.c(1, 1, 11);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final db.c f24603g = new db.c(1, 1, 13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ub.n f24604a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final db.c a() {
            return n.f24603g;
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection d() {
        return z8.u.l();
    }

    private final wb.r e(x xVar) {
        if (f().g().b()) {
            return wb.r.STABLE;
        }
        return xVar.b().j() ? wb.r.UNSTABLE : wb.r.STABLE;
    }

    private final ub.y g(x xVar) {
        if (i() || xVar.b().d().h(h())) {
            return null;
        }
        return new ub.y(xVar.b().d(), db.c.f9442i, h(), h().k(xVar.b().d().j()), xVar.a());
    }

    private final db.c h() {
        return f().g().g();
    }

    private final boolean i() {
        return f().g().d();
    }

    private final boolean j(x xVar) {
        return !f().g().c() && xVar.b().i() && m9.t.a(xVar.b().d(), f24602f);
    }

    private final boolean k(x xVar) {
        return (f().g().e() && (xVar.b().i() || m9.t.a(xVar.b().d(), f24601e))) || j(xVar);
    }

    private final String[] m(x xVar, Set set) {
        ab.a aVarB = xVar.b();
        String[] strArrA = aVarB.a();
        if (strArrA == null) {
            strArrA = aVarB.b();
        }
        if (strArrA == null || !set.contains(aVarB.c())) {
            return null;
        }
        return strArrA;
    }

    public final rb.k c(n0 n0Var, x xVar) {
        y8.v vVarM;
        m9.t.e(n0Var, "descriptor");
        m9.t.e(xVar, "kotlinClass");
        String[] strArrM = m(xVar, f24600d);
        if (strArrM == null) {
            return null;
        }
        String[] strArrG = xVar.b().g();
        try {
            if (strArrG == null) {
                return null;
            }
            try {
                vVarM = fb.h.m(strArrM, strArrG);
            } catch (Throwable e10) {
                if (e10 instanceof ib.k) {
                    throw new IllegalStateException("Could not read data from " + xVar.a(), e10);
                }
                throw e10;
            }
        } catch (Throwable th) {
            if (i() || xVar.b().d().h(h())) {
                throw th;
            }
            vVarM = null;
        }
        if (vVarM == null) {
            return null;
        }
        fb.e eVar = (fb.e) vVarM.a();
        bb.m mVar = (bb.m) vVarM.b();
        r rVar = new r(xVar, mVar, eVar, g(xVar), k(xVar), e(xVar));
        return new m0(n0Var, mVar, eVar, xVar.b().d(), rVar, f(), "scope for " + rVar + " in " + n0Var, m.f24597p);
    }

    public final ub.n f() {
        ub.n nVar = this.f24604a;
        if (nVar != null) {
            return nVar;
        }
        m9.t.r("components");
        return null;
    }

    public final ub.i l(x xVar) {
        String[] strArrG;
        y8.v vVarI;
        m9.t.e(xVar, "kotlinClass");
        String[] strArrM = m(xVar, f24599c);
        if (strArrM == null || (strArrG = xVar.b().g()) == null) {
            return null;
        }
        try {
            try {
                vVarI = fb.h.i(strArrM, strArrG);
            } catch (Throwable e10) {
                if (e10 instanceof ib.k) {
                    throw new IllegalStateException("Could not read data from " + xVar.a(), e10);
                }
                throw e10;
            }
        } catch (Throwable th) {
            if (i() || xVar.b().d().h(h())) {
                throw th;
            }
            vVarI = null;
        }
        if (vVarI == null) {
            return null;
        }
        return new ub.i((fb.e) vVarI.a(), (bb.c) vVarI.b(), xVar.b().d(), new z(xVar, g(xVar), new t0(k(xVar), null, 2, null), e(xVar)));
    }

    public final ca.e n(x xVar) {
        m9.t.e(xVar, "kotlinClass");
        ub.i iVarL = l(xVar);
        if (iVarL == null) {
            return null;
        }
        return f().f().e(xVar.i(), iVarL);
    }

    public final void o(ub.n nVar) {
        m9.t.e(nVar, "<set-?>");
        this.f24604a = nVar;
    }

    public final void p(k kVar) {
        m9.t.e(kVar, "components");
        o(kVar.a());
    }
}
