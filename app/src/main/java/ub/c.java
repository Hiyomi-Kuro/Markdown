package ub;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c implements ca.t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final xb.n f20425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0 f20426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ca.h0 f20427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected n f20428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final xb.h f20429e;

    public c(xb.n nVar, a0 a0Var, ca.h0 h0Var) {
        m9.t.e(nVar, "storageManager");
        m9.t.e(a0Var, "finder");
        m9.t.e(h0Var, "moduleDescriptor");
        this.f20425a = nVar;
        this.f20426b = a0Var;
        this.f20427c = h0Var;
        this.f20429e = nVar.a(new b(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ca.n0 f(c cVar, gb.c cVar2) {
        m9.t.e(cVar2, "fqName");
        r rVarE = cVar.e(cVar2);
        if (rVarE == null) {
            return null;
        }
        rVarE.R0(cVar.g());
        return rVarE;
    }

    @Override // ca.t0
    public void a(gb.c cVar, Collection collection) {
        m9.t.e(cVar, "fqName");
        m9.t.e(collection, "packageFragments");
        ic.a.a(collection, this.f20429e.m(cVar));
    }

    @Override // ca.o0
    public List b(gb.c cVar) {
        m9.t.e(cVar, "fqName");
        return z8.u.p(this.f20429e.m(cVar));
    }

    @Override // ca.t0
    public boolean c(gb.c cVar) {
        m9.t.e(cVar, "fqName");
        return (this.f20429e.s(cVar) ? (ca.n0) this.f20429e.m(cVar) : e(cVar)) == null;
    }

    protected abstract r e(gb.c cVar);

    protected final n g() {
        n nVar = this.f20428d;
        if (nVar != null) {
            return nVar;
        }
        m9.t.r("components");
        return null;
    }

    protected final a0 h() {
        return this.f20426b;
    }

    protected final ca.h0 i() {
        return this.f20427c;
    }

    protected final xb.n j() {
        return this.f20425a;
    }

    protected final void k(n nVar) {
        m9.t.e(nVar, "<set-?>");
        this.f20428d = nVar;
    }

    @Override // ca.o0
    public Collection p(gb.c cVar, l9.l lVar) {
        m9.t.e(cVar, "fqName");
        m9.t.e(lVar, "nameFilter");
        return z8.x0.d();
    }
}
