package rb;

import ca.d0;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import z8.x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f17335d = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f17336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k[] f17337c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final k a(String str, Iterable iterable) {
            m9.t.e(str, "debugName");
            m9.t.e(iterable, "scopes");
            ic.j jVar = new ic.j();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                k kVar = (k) it.next();
                if (kVar != k.b.f17382b) {
                    if (kVar instanceof b) {
                        z8.u.C(jVar, ((rb.b) kVar).f17337c);
                    } else {
                        jVar.add(kVar);
                    }
                }
            }
            return b(str, jVar);
        }

        public final k b(String str, List list) {
            m9.t.e(str, "debugName");
            m9.t.e(list, "scopes");
            int size = list.size();
            if (size != 0) {
                return size != 1 ? new rb.b(str, (k[]) list.toArray(new k[0]), null) : (k) list.get(0);
            }
            return k.b.f17382b;
        }

        private a() {
        }
    }

    public /* synthetic */ b(String str, k[] kVarArr, m9.k kVar) {
        this(str, kVarArr);
    }

    @Override // rb.k
    public Set a() {
        k[] kVarArr = this.f17337c;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (k kVar : kVarArr) {
            z8.u.B(linkedHashSet, kVar.a());
        }
        return linkedHashSet;
    }

    @Override // rb.k
    public Collection b(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        k[] kVarArr = this.f17337c;
        int length = kVarArr.length;
        if (length == 0) {
            return z8.u.l();
        }
        if (length == 1) {
            return kVarArr[0].b(fVar, bVar);
        }
        Collection collectionA = null;
        for (k kVar : kVarArr) {
            collectionA = hc.a.a(collectionA, kVar.b(fVar, bVar));
        }
        return collectionA == null ? x0.d() : collectionA;
    }

    @Override // rb.k
    public Set c() {
        k[] kVarArr = this.f17337c;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (k kVar : kVarArr) {
            z8.u.B(linkedHashSet, kVar.c());
        }
        return linkedHashSet;
    }

    @Override // rb.k
    public Collection d(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        k[] kVarArr = this.f17337c;
        int length = kVarArr.length;
        if (length == 0) {
            return z8.u.l();
        }
        if (length == 1) {
            return kVarArr[0].d(fVar, bVar);
        }
        Collection collectionA = null;
        for (k kVar : kVarArr) {
            collectionA = hc.a.a(collectionA, kVar.d(fVar, bVar));
        }
        return collectionA == null ? x0.d() : collectionA;
    }

    @Override // rb.n
    public ca.h e(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        ca.h hVar = null;
        for (k kVar : this.f17337c) {
            ca.h hVarE = kVar.e(fVar, bVar);
            if (hVarE != null) {
                if (!(hVarE instanceof ca.i) || !((d0) hVarE).O()) {
                    return hVarE;
                }
                if (hVar == null) {
                    hVar = hVarE;
                }
            }
        }
        return hVar;
    }

    @Override // rb.n
    public Collection f(d dVar, l9.l lVar) {
        m9.t.e(dVar, "kindFilter");
        m9.t.e(lVar, "nameFilter");
        k[] kVarArr = this.f17337c;
        int length = kVarArr.length;
        if (length == 0) {
            return z8.u.l();
        }
        if (length == 1) {
            return kVarArr[0].f(dVar, lVar);
        }
        Collection collectionA = null;
        for (k kVar : kVarArr) {
            collectionA = hc.a.a(collectionA, kVar.f(dVar, lVar));
        }
        return collectionA == null ? x0.d() : collectionA;
    }

    @Override // rb.k
    public Set g() {
        return m.a(z8.n.F(this.f17337c));
    }

    public String toString() {
        return this.f17336b;
    }

    private b(String str, k[] kVarArr) {
        this.f17336b = str;
        this.f17337c = kVarArr;
    }
}
