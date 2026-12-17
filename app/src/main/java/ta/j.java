package ta;

import ca.t0;
import java.util.Collection;
import java.util.List;
import m9.t;
import ua.d0;
import xa.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class j implements t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f19521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final xb.a f19522b;

    public j(d dVar) {
        t.e(dVar, "components");
        k kVar = new k(dVar, p.a.f19534a, y8.p.c(null));
        this.f19521a = kVar;
        this.f19522b = kVar.e().d();
    }

    private final d0 e(gb.c cVar) {
        u uVarA = qa.t.a(this.f19521a.a().d(), cVar, false, 2, null);
        if (uVarA == null) {
            return null;
        }
        return (d0) this.f19522b.a(cVar, new i(this, uVarA));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final d0 f(j jVar, u uVar) {
        return new d0(jVar.f19521a, uVar);
    }

    @Override // ca.t0
    public void a(gb.c cVar, Collection collection) {
        t.e(cVar, "fqName");
        t.e(collection, "packageFragments");
        ic.a.a(collection, e(cVar));
    }

    @Override // ca.o0
    public List b(gb.c cVar) {
        t.e(cVar, "fqName");
        return z8.u.p(e(cVar));
    }

    @Override // ca.t0
    public boolean c(gb.c cVar) {
        t.e(cVar, "fqName");
        return qa.t.a(this.f19521a.a().d(), cVar, false, 2, null) == null;
    }

    @Override // ca.o0
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public List p(gb.c cVar, l9.l lVar) {
        t.e(cVar, "fqName");
        t.e(lVar, "nameFilter");
        d0 d0VarE = e(cVar);
        List listW0 = d0VarE != null ? d0VarE.W0() : null;
        return listW0 == null ? z8.u.l() : listW0;
    }

    public String toString() {
        return "LazyJavaPackageFragmentProvider of module " + this.f19521a.a().m();
    }
}
