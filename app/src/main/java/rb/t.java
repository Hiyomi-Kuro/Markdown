package rb;

import ca.i1;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import yb.d2;
import yb.f2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class t implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f17392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y8.o f17393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f2 f17394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map f17395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final y8.o f17396f;

    public t(k kVar, f2 f2Var) {
        m9.t.e(kVar, "workerScope");
        m9.t.e(f2Var, "givenSubstitutor");
        this.f17392b = kVar;
        this.f17393c = y8.p.a(new r(f2Var));
        d2 d2VarK = f2Var.k();
        m9.t.d(d2VarK, "getSubstitution(...)");
        this.f17394d = lb.e.h(d2VarK, false, 1, null).c();
        this.f17396f = y8.p.a(new s(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection h(t tVar) {
        return tVar.m(n.a.a(tVar.f17392b, null, null, 3, null));
    }

    private final Collection k() {
        return (Collection) this.f17396f.getValue();
    }

    private final ca.m l(ca.m mVar) {
        if (this.f17394d.l()) {
            return mVar;
        }
        if (this.f17395e == null) {
            this.f17395e = new HashMap();
        }
        Map map = this.f17395e;
        m9.t.b(map);
        Object objC = map.get(mVar);
        if (objC == null) {
            if (!(mVar instanceof i1)) {
                throw new IllegalStateException(("Unknown descriptor in scope: " + mVar).toString());
            }
            objC = ((i1) mVar).c(this.f17394d);
            if (objC == null) {
                throw new AssertionError("We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but " + mVar + " substitution fails");
            }
            map.put(mVar, objC);
        }
        ca.m mVar2 = (ca.m) objC;
        m9.t.c(mVar2, "null cannot be cast to non-null type D of org.jetbrains.kotlin.resolve.scopes.SubstitutingScope.substitute");
        return mVar2;
    }

    private final Collection m(Collection collection) {
        if (this.f17394d.l() || collection.isEmpty()) {
            return collection;
        }
        LinkedHashSet linkedHashSetG = ic.a.g(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            linkedHashSetG.add(l((ca.m) it.next()));
        }
        return linkedHashSetG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f2 n(f2 f2Var) {
        return f2Var.k().c();
    }

    @Override // rb.k
    public Set a() {
        return this.f17392b.a();
    }

    @Override // rb.k
    public Collection b(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        return m(this.f17392b.b(fVar, bVar));
    }

    @Override // rb.k
    public Set c() {
        return this.f17392b.c();
    }

    @Override // rb.k
    public Collection d(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        return m(this.f17392b.d(fVar, bVar));
    }

    @Override // rb.n
    public ca.h e(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        ca.h hVarE = this.f17392b.e(fVar, bVar);
        if (hVarE != null) {
            return (ca.h) l(hVarE);
        }
        return null;
    }

    @Override // rb.n
    public Collection f(d dVar, l9.l lVar) {
        m9.t.e(dVar, "kindFilter");
        m9.t.e(lVar, "nameFilter");
        return k();
    }

    @Override // rb.k
    public Set g() {
        return this.f17392b.g();
    }
}
