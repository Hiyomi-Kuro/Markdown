package ca;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class r0 implements t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Collection f7184a;

    public r0(Collection collection) {
        m9.t.e(collection, "packageFragments");
        this.f7184a = collection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final gb.c f(n0 n0Var) {
        m9.t.e(n0Var, "it");
        return n0Var.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(gb.c cVar, gb.c cVar2) {
        m9.t.e(cVar2, "it");
        return !cVar2.c() && m9.t.a(cVar2.d(), cVar);
    }

    @Override // ca.t0
    public void a(gb.c cVar, Collection collection) {
        m9.t.e(cVar, "fqName");
        m9.t.e(collection, "packageFragments");
        for (Object obj : this.f7184a) {
            if (m9.t.a(((n0) obj).e(), cVar)) {
                collection.add(obj);
            }
        }
    }

    @Override // ca.o0
    public List b(gb.c cVar) {
        m9.t.e(cVar, "fqName");
        Collection collection = this.f7184a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (m9.t.a(((n0) obj).e(), cVar)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // ca.t0
    public boolean c(gb.c cVar) {
        m9.t.e(cVar, "fqName");
        Collection collection = this.f7184a;
        if ((collection instanceof Collection) && collection.isEmpty()) {
            return true;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (m9.t.a(((n0) it.next()).e(), cVar)) {
                return false;
            }
        }
        return true;
    }

    @Override // ca.o0
    public Collection p(gb.c cVar, l9.l lVar) {
        m9.t.e(cVar, "fqName");
        m9.t.e(lVar, "nameFilter");
        return kc.k.O(kc.k.x(kc.k.H(z8.u.U(this.f7184a), p0.f7181p), new q0(cVar)));
    }
}
