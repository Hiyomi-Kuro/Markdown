package ub;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class r extends fa.h0 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final xb.n f20546v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(gb.c cVar, xb.n nVar, ca.h0 h0Var) {
        super(h0Var, cVar);
        m9.t.e(cVar, "fqName");
        m9.t.e(nVar, "storageManager");
        m9.t.e(h0Var, "module");
        this.f20546v = nVar;
    }

    public abstract j L0();

    public boolean Q0(gb.f fVar) {
        m9.t.e(fVar, "name");
        rb.k kVarU = u();
        return (kVarU instanceof wb.w) && ((wb.w) kVarU).t().contains(fVar);
    }

    public abstract void R0(n nVar);
}
