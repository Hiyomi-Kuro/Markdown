package rb;

import ca.k1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f17375b;

    public g(k kVar) {
        m9.t.e(kVar, "workerScope");
        this.f17375b = kVar;
    }

    @Override // rb.l, rb.k
    public Set a() {
        return this.f17375b.a();
    }

    @Override // rb.l, rb.k
    public Set c() {
        return this.f17375b.c();
    }

    @Override // rb.l, rb.n
    public ca.h e(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        ca.h hVarE = this.f17375b.e(fVar, bVar);
        if (hVarE != null) {
            ca.e eVar = hVarE instanceof ca.e ? (ca.e) hVarE : null;
            if (eVar != null) {
                return eVar;
            }
            if (hVarE instanceof k1) {
                return (k1) hVarE;
            }
        }
        return null;
    }

    @Override // rb.l, rb.k
    public Set g() {
        return this.f17375b.g();
    }

    @Override // rb.l, rb.n
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public List f(d dVar, l9.l lVar) {
        m9.t.e(dVar, "kindFilter");
        m9.t.e(lVar, "nameFilter");
        d dVarN = dVar.n(d.f17341c.c());
        if (dVarN == null) {
            return z8.u.l();
        }
        Collection collectionF = this.f17375b.f(dVarN, lVar);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionF) {
            if (obj instanceof ca.i) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public String toString() {
        return "Classes from " + this.f17375b;
    }
}
