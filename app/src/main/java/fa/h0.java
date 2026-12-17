package fa;

import ca.g1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h0 extends n implements ca.n0 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final gb.c f10371t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final String f10372u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(ca.h0 h0Var, gb.c cVar) {
        super(h0Var, da.h.f9348e.b(), cVar.g(), g1.f7161a);
        m9.t.e(h0Var, "module");
        m9.t.e(cVar, "fqName");
        this.f10371t = cVar;
        this.f10372u = "package " + cVar + " of " + h0Var;
    }

    @Override // ca.n0
    public final gb.c e() {
        return this.f10371t;
    }

    @Override // fa.n, ca.p
    public g1 n() {
        g1 g1Var = g1.f7161a;
        m9.t.d(g1Var, "NO_SOURCE");
        return g1Var;
    }

    @Override // ca.m
    public Object s0(ca.o oVar, Object obj) {
        m9.t.e(oVar, "visitor");
        return oVar.d(this, obj);
    }

    @Override // fa.m
    public String toString() {
        return this.f10372u;
    }

    @Override // fa.n, ca.m
    public ca.h0 b() {
        ca.m mVarB = super.b();
        m9.t.c(mVarB, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ModuleDescriptor");
        return (ca.h0) mVarB;
    }
}
