package ub;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class q implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ca.o0 f20542a;

    public q(ca.o0 o0Var) {
        m9.t.e(o0Var, "packageFragmentProvider");
        this.f20542a = o0Var;
    }

    @Override // ub.j
    public i a(gb.b bVar) {
        i iVarA;
        m9.t.e(bVar, "classId");
        for (ca.n0 n0Var : (java.lang.Iterable<ca.n0>) ca.s0.c(this.f20542a, bVar.f())) {
            if ((n0Var instanceof r) && (iVarA = ((r) n0Var).L0().a(bVar)) != null) {
                return iVarA;
            }
        }
        return null;
    }
}
