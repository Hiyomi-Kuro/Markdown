package fa;

import c.j0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class l implements ca.t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f10406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10407b;

    public l(List list, String str) {
        m9.t.e(list, "providers");
        m9.t.e(str, "debugName");
        this.f10406a = list;
        this.f10407b = str;
        list.size();
        z8.u.N0(list).size();
    }

    @Override // ca.t0
    public void a(gb.c cVar, Collection collection) {
        m9.t.e(cVar, "fqName");
        m9.t.e(collection, "packageFragments");
        Iterator it = this.f10406a.iterator();
        while (it.hasNext()) {
            ca.s0.a((ca.o0) it.next(), cVar, collection);
        }
    }

    @Override // ca.o0
    public List b(gb.c cVar) {
        m9.t.e(cVar, "fqName");
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f10406a.iterator();
        while (it.hasNext()) {
            ca.s0.a((ca.o0) it.next(), cVar, arrayList);
        }
        return z8.u.J0(arrayList);
    }

    @Override // ca.t0
    public boolean c(gb.c cVar) {
        m9.t.e(cVar, "fqName");
        List list = this.f10406a;
        if (j0.a(list) && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!ca.s0.b((ca.o0) it.next(), cVar)) {
                return false;
            }
        }
        return true;
    }

    @Override // ca.o0
    public Collection p(gb.c cVar, l9.l lVar) {
        m9.t.e(cVar, "fqName");
        m9.t.e(lVar, "nameFilter");
        HashSet hashSet = new HashSet();
        Iterator it = this.f10406a.iterator();
        while (it.hasNext()) {
            hashSet.addAll(((ca.o0) it.next()).p(cVar, lVar));
        }
        return hashSet;
    }

    public String toString() {
        return this.f10407b;
    }
}
