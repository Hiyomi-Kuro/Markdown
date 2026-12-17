package d0;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q3 {
    public static final boolean a(t2.s2 s2Var, t2.e eVar, t2.__NativeAlias_x2_2a5bd0 x2Var, List list, int i10, boolean z10, int i11, f3.e eVar2, f3.v vVar, x2.h.b bVar, long j10) {
        t2.r2 r2VarL = s2Var.l();
        if (s2Var.w().m().a() || !m9.t.a(r2VarL.j(), eVar) || !r2VarL.i().G(x2Var) || !m9.t.a(r2VarL.g(), list) || r2VarL.e() != i10 || r2VarL.h() != z10 || !e3.w.g(r2VarL.f(), i11) || !m9.t.a(r2VarL.b(), eVar2) || r2VarL.d() != vVar || !m9.t.a(r2VarL.c(), bVar) || f3.b.n(j10) != f3.b.n(r2VarL.a())) {
            return false;
        }
        if (z10 || e3.w.g(i11, e3.w.f9661a.b())) {
            return f3.b.l(j10) == f3.b.l(r2VarL.a()) && f3.b.k(j10) == f3.b.k(r2VarL.a());
        }
        return true;
    }

    public static final float b(t2.s2 s2Var, int i10) {
        if (i10 < 0 || s2Var.l().j().length() == 0) {
            return 0.0f;
        }
        int iMin = Math.min(s2Var.w().s(i10), Math.min(s2Var.w().z() - 1, s2Var.w().p() - 1));
        if (i10 > t2.n.r(s2Var.w(), iMin, false, 2, null)) {
            return 0.0f;
        }
        return s2Var.w().u(iMin);
    }
}
