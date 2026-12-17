package rb;

import ca.f1;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l implements k {
    @Override // rb.k
    public Set a() {
        Collection collectionF = f(d.f17360v, ic.i.k());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionF) {
            if (obj instanceof f1) {
                gb.f name = ((f1) obj).getName();
                m9.t.d(name, "getName(...)");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // rb.k
    public Collection b(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        return z8.u.l();
    }

    @Override // rb.k
    public Set c() {
        Collection collectionF = f(d.f17361w, ic.i.k());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionF) {
            if (obj instanceof f1) {
                gb.f name = ((f1) obj).getName();
                m9.t.d(name, "getName(...)");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // rb.k
    public Collection d(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        return z8.u.l();
    }

    @Override // rb.n
    public ca.h e(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        return null;
    }

    @Override // rb.n
    public Collection f(d dVar, l9.l lVar) {
        m9.t.e(dVar, "kindFilter");
        m9.t.e(lVar, "nameFilter");
        return z8.u.l();
    }

    @Override // rb.k
    public Set g() {
        return null;
    }
}
