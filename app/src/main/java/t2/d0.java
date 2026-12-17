package t2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f19155a = f3.x.f10023b.a();

    public static final c0 a(c0 c0Var, int i10, int i11, long j10, e3.t tVar, f0 f0Var, e3.h hVar, int i12, int i13, e3.v vVar) {
        long j11;
        long j12;
        int iH = i10;
        e3.t tVarJ = tVar;
        e3.j.a aVar = e3.j.f9616b;
        if (e3.j.k(iH, aVar.g()) || e3.j.k(iH, c0Var.h())) {
            if (f3.x.f(j10) == 0) {
                j11 = 0;
                j12 = j10;
            } else {
                j11 = 0;
                j12 = j10;
                if (f3.x.e(j12, c0Var.e())) {
                }
            }
            if ((tVarJ == null || m9.t.a(tVarJ, c0Var.j())) && ((e3.l.j(i11, e3.l.f9630b.f()) || e3.l.j(i11, c0Var.i())) && ((f0Var == null || m9.t.a(f0Var, c0Var.g())) && ((hVar == null || m9.t.a(hVar, c0Var.f())) && ((e3.f.f(i12, e3.f.f9570b.b()) || e3.f.f(i12, c0Var.d())) && ((e3.e.g(i13, e3.e.f9565b.c()) || e3.e.g(i13, c0Var.c())) && (vVar == null || m9.t.a(vVar, c0Var.k())))))))) {
                return c0Var;
            }
        } else {
            j11 = 0;
            j12 = j10;
        }
        long jE = f3.x.f(j12) == j11 ? c0Var.e() : j12;
        if (tVarJ == null) {
            tVarJ = c0Var.j();
        }
        e3.t tVar2 = tVarJ;
        if (e3.j.k(iH, aVar.g())) {
            iH = c0Var.h();
        }
        return new c0(iH, !e3.l.j(i11, e3.l.f9630b.f()) ? i11 : c0Var.i(), jE, tVar2, d(c0Var, f0Var), hVar == null ? c0Var.f() : hVar, !e3.f.f(i12, e3.f.f9570b.b()) ? i12 : c0Var.d(), !e3.e.g(i13, e3.e.f9565b.c()) ? i13 : c0Var.c(), vVar == null ? c0Var.k() : vVar, null);
    }

    public static final c0 b(c0 c0Var, c0 c0Var2, float f10) {
        int iN = ((e3.j) k2.d(e3.j.h(c0Var.h()), e3.j.h(c0Var2.h()), f10)).n();
        int iM = ((e3.l) k2.d(e3.l.g(c0Var.i()), e3.l.g(c0Var2.i()), f10)).m();
        long jF = k2.f(c0Var.e(), c0Var2.e(), f10);
        e3.t tVarJ = c0Var.j();
        if (tVarJ == null) {
            tVarJ = e3.t.f9647c.a();
        }
        e3.t tVarJ2 = c0Var2.j();
        if (tVarJ2 == null) {
            tVarJ2 = e3.t.f9647c.a();
        }
        return new c0(iN, iM, jF, e3.u.a(tVarJ, tVarJ2, f10), c(c0Var.g(), c0Var2.g(), f10), (e3.h) k2.d(c0Var.f(), c0Var2.f(), f10), ((e3.f) k2.d(e3.f.c(c0Var.d()), e3.f.c(c0Var2.d()), f10)).l(), ((e3.e) k2.d(e3.e.d(c0Var.c()), e3.e.d(c0Var2.c()), f10)).j(), (e3.v) k2.d(c0Var.k(), c0Var2.k(), f10), null);
    }

    private static final f0 c(f0 f0Var, f0 f0Var2, float f10) {
        if (f0Var == null && f0Var2 == null) {
            return null;
        }
        if (f0Var == null) {
            f0Var = f0.f19177c.a();
        }
        if (f0Var2 == null) {
            f0Var2 = f0.f19177c.a();
        }
        return d.b(f0Var, f0Var2, f10);
    }

    private static final f0 d(c0 c0Var, f0 f0Var) {
        if (c0Var.g() == null) {
            return f0Var;
        }
        return f0Var == null ? c0Var.g() : c0Var.g().d(f0Var);
    }

    public static final c0 e(c0 c0Var, f3.v vVar) {
        int iH = c0Var.h();
        e3.j.a aVar = e3.j.f9616b;
        int iF = e3.j.k(iH, aVar.g()) ? aVar.f() : c0Var.h();
        int iE = y2.e(vVar, c0Var.i());
        long jE = f3.x.f(c0Var.e()) == 0 ? f19155a : c0Var.e();
        e3.t tVarJ = c0Var.j();
        if (tVarJ == null) {
            tVarJ = e3.t.f9647c.a();
        }
        e3.t tVar = tVarJ;
        f0 f0VarG = c0Var.g();
        e3.h hVarF = c0Var.f();
        int iD = c0Var.d();
        e3.f.a aVar2 = e3.f.f9570b;
        int iA = e3.f.f(iD, aVar2.b()) ? aVar2.a() : c0Var.d();
        int iC = c0Var.c();
        e3.e.a aVar3 = e3.e.f9565b;
        int iB = e3.e.g(iC, aVar3.c()) ? aVar3.b() : c0Var.c();
        e3.v vVarK = c0Var.k();
        if (vVarK == null) {
            vVarK = e3.v.f9651c.a();
        }
        return new c0(iF, iE, jE, tVar, f0VarG, hVarF, iA, iB, vVarK, null);
    }
}
