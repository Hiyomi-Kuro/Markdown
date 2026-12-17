package kb;

import ca.a0;
import ca.i0;
import ca.q1;
import ca.t1;
import ca.y0;
import ca.z0;
import yb.c1;
import yb.r0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final gb.c f13404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final gb.b f13405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final gb.c f13406c;

    static {
        gb.c cVar = new gb.c("kotlin.jvm.JvmInline");
        f13404a = cVar;
        f13405b = gb.b.f10911d.c(cVar);
        f13406c = new gb.c("kotlin.jvm.JvmName");
    }

    public static final boolean a(ca.a aVar) {
        m9.t.e(aVar, "<this>");
        if (!(aVar instanceof z0)) {
            return false;
        }
        y0 y0VarH0 = ((z0) aVar).H0();
        m9.t.d(y0VarH0, "getCorrespondingProperty(...)");
        return f(y0VarH0);
    }

    public static final boolean b(ca.m mVar) {
        m9.t.e(mVar, "<this>");
        return (mVar instanceof ca.e) && (((ca.e) mVar).F0() instanceof a0);
    }

    public static final boolean c(r0 r0Var) {
        m9.t.e(r0Var, "<this>");
        ca.h hVarD = r0Var.T0().d();
        if (hVarD != null) {
            return b(hVarD);
        }
        return false;
    }

    public static final boolean d(ca.m mVar) {
        m9.t.e(mVar, "<this>");
        return (mVar instanceof ca.e) && (((ca.e) mVar).F0() instanceof i0);
    }

    public static final boolean e(t1 t1Var) {
        a0 a0VarQ;
        m9.t.e(t1Var, "<this>");
        if (t1Var.n0() != null) {
            return false;
        }
        ca.m mVarB = t1Var.b();
        gb.f fVarC = null;
        ca.e eVar = mVarB instanceof ca.e ? (ca.e) mVarB : null;
        if (eVar != null && (a0VarQ = ob.e.q(eVar)) != null) {
            fVarC = a0VarQ.c();
        }
        return m9.t.a(fVarC, t1Var.getName());
    }

    public static final boolean f(t1 t1Var) {
        q1 q1VarF0;
        m9.t.e(t1Var, "<this>");
        if (t1Var.n0() != null) {
            return false;
        }
        ca.m mVarB = t1Var.b();
        ca.e eVar = mVarB instanceof ca.e ? (ca.e) mVarB : null;
        if (eVar == null || (q1VarF0 = eVar.F0()) == null) {
            return false;
        }
        gb.f name = t1Var.getName();
        m9.t.d(name, "getName(...)");
        return q1VarF0.a(name);
    }

    public static final boolean g(ca.m mVar) {
        m9.t.e(mVar, "<this>");
        return b(mVar) || d(mVar);
    }

    public static final boolean h(r0 r0Var) {
        m9.t.e(r0Var, "<this>");
        ca.h hVarD = r0Var.T0().d();
        if (hVarD != null) {
            return g(hVarD);
        }
        return false;
    }

    public static final boolean i(r0 r0Var) {
        m9.t.e(r0Var, "<this>");
        ca.h hVarD = r0Var.T0().d();
        return (hVarD == null || !d(hVarD) || zb.__NativeAlias_s_c65d8a.f24666a.v(r0Var)) ? false : true;
    }

    public static final r0 j(r0 r0Var) {
        a0 a0VarQ;
        m9.t.e(r0Var, "<this>");
        ca.h hVarD = r0Var.T0().d();
        ca.e eVar = hVarD instanceof ca.e ? (ca.e) hVarD : null;
        if (eVar == null || (a0VarQ = ob.e.q(eVar)) == null) {
            return null;
        }
        return (c1) a0VarQ.d();
    }
}
