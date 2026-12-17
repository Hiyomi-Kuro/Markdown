package m;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class b implements Iterable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    c f14213p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private c f14214q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final WeakHashMap f14215r = new WeakHashMap();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f14216s = 0;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends e {
        a(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // m.b.e
        c c(c cVar) {
            return cVar.f14220s;
        }

        @Override // m.b.e
        c d(c cVar) {
            return cVar.f14219r;
        }
    }

    /* JADX INFO: renamed from: m.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class C0263b extends e {
        C0263b(c cVar, c cVar2) {
            super(cVar, cVar2);
        }

        @Override // m.b.e
        c c(c cVar) {
            return cVar.f14219r;
        }

        @Override // m.b.e
        c d(c cVar) {
            return cVar.f14220s;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class c implements Map.Entry {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final Object f14217p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final Object f14218q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        c f14219r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        c f14220s;

        c(Object obj, Object obj2) {
            this.f14217p = obj;
            this.f14218q = obj2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f14217p.equals(cVar.f14217p) && this.f14218q.equals(cVar.f14218q);
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            return this.f14217p;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f14218q;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.f14217p.hashCode() ^ this.f14218q.hashCode();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.f14217p + "=" + this.f14218q;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public class d extends f implements Iterator {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private c f14221p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f14222q = true;

        d() {
        }

        @Override // m.b.f
        void b(c cVar) {
            c cVar2 = this.f14221p;
            if (cVar == cVar2) {
                c cVar3 = cVar2.f14220s;
                this.f14221p = cVar3;
                this.f14222q = cVar3 == null;
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (this.f14222q) {
                this.f14222q = false;
                this.f14221p = b.this.f14213p;
            } else {
                c cVar = this.f14221p;
                this.f14221p = cVar != null ? cVar.f14219r : null;
            }
            return this.f14221p;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f14222q) {
                return b.this.f14213p != null;
            }
            c cVar = this.f14221p;
            return (cVar == null || cVar.f14219r == null) ? false : true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static abstract class e extends f implements Iterator {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        c f14224p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        c f14225q;

        e(c cVar, c cVar2) {
            this.f14224p = cVar2;
            this.f14225q = cVar;
        }

        private c f() {
            c cVar = this.f14225q;
            c cVar2 = this.f14224p;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return d(cVar);
        }

        @Override // m.b.f
        public void b(c cVar) {
            if (this.f14224p == cVar && cVar == this.f14225q) {
                this.f14225q = null;
                this.f14224p = null;
            }
            c cVar2 = this.f14224p;
            if (cVar2 == cVar) {
                this.f14224p = c(cVar2);
            }
            if (this.f14225q == cVar) {
                this.f14225q = f();
            }
        }

        abstract c c(c cVar);

        abstract c d(c cVar);

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            c cVar = this.f14225q;
            this.f14225q = f();
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f14225q != null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class f {
        abstract void b(c cVar);
    }

    public Iterator descendingIterator() {
        C0263b c0263b = new C0263b(this.f14214q, this.f14213p);
        this.f14215r.put(c0263b, Boolean.FALSE);
        return c0263b;
    }

    public Map.Entry e() {
        return this.f14213p;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (size() != bVar.size()) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = bVar.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object next = it2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    protected c h(Object obj) {
        c cVar = this.f14213p;
        while (cVar != null && !cVar.f14217p.equals(obj)) {
            cVar = cVar.f14219r;
        }
        return cVar;
    }

    public int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            iHashCode += ((Map.Entry) it.next()).hashCode();
        }
        return iHashCode;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        a aVar = new a(this.f14213p, this.f14214q);
        this.f14215r.put(aVar, Boolean.FALSE);
        return aVar;
    }

    public d j() {
        d dVar = new d();
        this.f14215r.put(dVar, Boolean.FALSE);
        return dVar;
    }

    public Map.Entry l() {
        return this.f14214q;
    }

    c m(Object obj, Object obj2) {
        c cVar = new c(obj, obj2);
        this.f14216s++;
        c cVar2 = this.f14214q;
        if (cVar2 == null) {
            this.f14213p = cVar;
            this.f14214q = cVar;
            return cVar;
        }
        cVar2.f14219r = cVar;
        cVar.f14220s = cVar2;
        this.f14214q = cVar;
        return cVar;
    }

    public Object p(Object obj, Object obj2) {
        c cVarH = h(obj);
        if (cVarH != null) {
            return cVarH.f14218q;
        }
        m(obj, obj2);
        return null;
    }

    public Object r(Object obj) {
        c cVarH = h(obj);
        if (cVarH == null) {
            return null;
        }
        this.f14216s--;
        if (!this.f14215r.isEmpty()) {
            Iterator it = this.f14215r.keySet().iterator();
            while (it.hasNext()) {
                ((f) it.next()).b(cVarH);
            }
        }
        c cVar = cVarH.f14220s;
        if (cVar != null) {
            cVar.f14219r = cVarH.f14219r;
        } else {
            this.f14213p = cVarH.f14219r;
        }
        c cVar2 = cVarH.f14219r;
        if (cVar2 != null) {
            cVar2.f14220s = cVar;
        } else {
            this.f14214q = cVar;
        }
        cVarH.f14219r = null;
        cVarH.f14220s = null;
        return cVarH.f14218q;
    }

    public int size() {
        return this.f14216s;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        Iterator it = iterator();
        while (it.hasNext()) {
            sb2.append(((Map.Entry) it.next()).toString());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
