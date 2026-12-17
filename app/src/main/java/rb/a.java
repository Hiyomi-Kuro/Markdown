package rb;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements k {
    @Override // rb.k
    public Set a() {
        return i().a();
    }

    @Override // rb.k
    public Collection b(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        return i().b(fVar, bVar);
    }

    @Override // rb.k
    public Set c() {
        return i().c();
    }

    @Override // rb.k
    public Collection d(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        return i().d(fVar, bVar);
    }

    @Override // rb.n
    public ca.h e(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        return i().e(fVar, bVar);
    }

    @Override // rb.n
    public Collection f(d dVar, l9.l lVar) {
        m9.t.e(dVar, "kindFilter");
        m9.t.e(lVar, "nameFilter");
        return i().f(dVar, lVar);
    }

    @Override // rb.k
    public Set g() {
        return i().g();
    }

    public final k h() {
        if (!(i() instanceof rb.a)) {
            return i();
        }
        k kVarI = i();
        m9.t.c(kVarI, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.AbstractScopeAdapter");
        return ((rb.a) kVarI).h();
    }

    protected abstract k i();
}
