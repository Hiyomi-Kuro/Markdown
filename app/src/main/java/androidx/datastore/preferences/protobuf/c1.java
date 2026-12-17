package androidx.datastore.preferences.protobuf;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class c1 extends AbstractMap {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private List f3933p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Map f3934q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f3935r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile f f3936s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Map f3937t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private volatile c f3938u;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends c1 {
        a() {
            super(null);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.s((Comparable) obj, obj2);
        }

        @Override // androidx.datastore.preferences.protobuf.c1
        public void q() {
            if (!p()) {
                if (k() > 0) {
                    androidx.appcompat.app.g0.a(j(0).getKey());
                    throw null;
                }
                Iterator it = n().iterator();
                if (it.hasNext()) {
                    androidx.appcompat.app.g0.a(((Map.Entry) it.next()).getKey());
                    throw null;
                }
            }
            super.q();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class c extends f {
        private c() {
            super(c1.this, null);
        }

        @Override // androidx.datastore.preferences.protobuf.c1.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new b(c1.this, null);
        }

        /* synthetic */ c(c1 c1Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class d implements Map.Entry, Comparable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final Comparable f3943p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private Object f3944q;

        d(c1 c1Var, Map.Entry entry) {
            this((Comparable) entry.getKey(), entry.getValue());
        }

        private boolean f(Object obj, Object obj2) {
            if (obj == null) {
                return obj2 == null;
            }
            return obj.equals(obj2);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int a(d dVar) {
            return getKey().compareTo(dVar.getKey());
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return a((d) obj);
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return f(this.f3943p, entry.getKey()) && f(this.f3944q, entry.getValue());
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Comparable getKey() {
            return this.f3943p;
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f3944q;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Comparable comparable = this.f3943p;
            int iHashCode = comparable == null ? 0 : comparable.hashCode();
            Object obj = this.f3944q;
            return iHashCode ^ (obj != null ? obj.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            c1.this.g();
            Object obj2 = this.f3944q;
            this.f3944q = obj;
            return obj2;
        }

        public String toString() {
            return this.f3943p + "=" + this.f3944q;
        }

        d(Comparable comparable, Object obj) {
            this.f3943p = comparable;
            this.f3944q = obj;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class f extends AbstractSet {
        private f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            c1.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = c1.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }


        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry entry) {
            if (contains(entry)) {
                return false;
            }
            c1.this.s((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new e(c1.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            c1.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return c1.this.size();
        }

        /* synthetic */ f(c1 c1Var, a aVar) {
            this();
        }
    }

    /* synthetic */ c1(a aVar) {
        this();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[SYNTHETIC] */
    private int f(Comparable comparable) {
        int i10;
        int i11;
        int i12;
        int iCompareTo;
        int size = this.f3933p.size();
        int i13 = size - 1;
        if (i13 < 0) {
            i10 = 0;
            while (i10 <= i13) {
                i12 = (i10 + i13) / 2;
                iCompareTo = comparable.compareTo(((d) this.f3933p.get(i12)).getKey());
                if (iCompareTo < 0) {
                    i13 = i12 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i12;
                    }
                    i10 = i12 + 1;
                }
            }
            i11 = i10 + 1;
        } else {
            int iCompareTo2 = comparable.compareTo(((d) this.f3933p.get(i13)).getKey());
            if (iCompareTo2 > 0) {
                i11 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i13;
                }
                i10 = 0;
                while (i10 <= i13) {
                    i12 = (i10 + i13) / 2;
                    iCompareTo = comparable.compareTo(((d) this.f3933p.get(i12)).getKey());
                    if (iCompareTo < 0) {
                        i13 = i12 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i12;
                        }
                        i10 = i12 + 1;
                    }
                }
                i11 = i10 + 1;
            }
        }
        return -i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.f3935r) {
            throw new UnsupportedOperationException();
        }
    }

    private void i() {
        g();
        if (!this.f3933p.isEmpty() || (this.f3933p instanceof ArrayList)) {
            return;
        }
        this.f3933p = new ArrayList(16);
    }

    private SortedMap o() {
        g();
        if (this.f3934q.isEmpty() && !(this.f3934q instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f3934q = treeMap;
            this.f3937t = treeMap.descendingMap();
        }
        return (SortedMap) this.f3934q;
    }

    static c1 r() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object t(int i10) {
        g();
        Object value = ((d) this.f3933p.remove(i10)).getValue();
        if (!this.f3934q.isEmpty()) {
            Iterator it = o().entrySet().iterator();
            this.f3933p.add(new d(this, (Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        g();
        if (!this.f3933p.isEmpty()) {
            this.f3933p.clear();
        }
        if (this.f3934q.isEmpty()) {
            return;
        }
        this.f3934q.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return f(comparable) >= 0 || this.f3934q.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.f3936s == null) {
            this.f3936s = new f(this, null);
        }
        return this.f3936s;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1)) {
            return super.equals(obj);
        }
        c1 c1Var = (c1) obj;
        int size = size();
        if (size != c1Var.size()) {
            return false;
        }
        int iK = k();
        if (iK != c1Var.k()) {
            return entrySet().equals(c1Var.entrySet());
        }
        for (int i10 = 0; i10 < iK; i10++) {
            if (!j(i10).equals(c1Var.j(i10))) {
                return false;
            }
        }
        if (iK != size) {
            return this.f3934q.equals(c1Var.f3934q);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iF = f(comparable);
        return iF >= 0 ? ((d) this.f3933p.get(iF)).getValue() : this.f3934q.get(comparable);
    }

    Set h() {
        if (this.f3938u == null) {
            this.f3938u = new c(this, null);
        }
        return this.f3938u;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iK = k();
        int iHashCode = 0;
        for (int i10 = 0; i10 < iK; i10++) {
            iHashCode += ((d) this.f3933p.get(i10)).hashCode();
        }
        return m() > 0 ? iHashCode + this.f3934q.hashCode() : iHashCode;
    }

    public Map.Entry j(int i10) {
        return (Map.Entry) this.f3933p.get(i10);
    }

    public int k() {
        return this.f3933p.size();
    }

    public int m() {
        return this.f3934q.size();
    }

    public Iterable n() {
        return this.f3934q.isEmpty() ? Collections.EMPTY_SET : this.f3934q.entrySet();
    }

    public boolean p() {
        return this.f3935r;
    }

    public void q() {
        if (this.f3935r) {
            return;
        }
        this.f3934q = this.f3934q.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f3934q);
        this.f3937t = this.f3937t.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f3937t);
        this.f3935r = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        g();
        Comparable comparable = (Comparable) obj;
        int iF = f(comparable);
        if (iF >= 0) {
            return t(iF);
        }
        if (this.f3934q.isEmpty()) {
            return null;
        }
        return this.f3934q.remove(comparable);
    }

    public Object s(Comparable comparable, Object obj) {
        g();
        int iF = f(comparable);
        if (iF >= 0) {
            return ((d) this.f3933p.get(iF)).setValue(obj);
        }
        i();
        int i10 = -(iF + 1);
        if (i10 >= 16) {
            return o().put(comparable, obj);
        }
        if (this.f3933p.size() == 16) {
            d dVar = (d) this.f3933p.remove(15);
            o().put(dVar.getKey(), dVar.getValue());
        }
        this.f3933p.add(i10, new d(comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f3933p.size() + this.f3934q.size();
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class b implements Iterator {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f3939p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private Iterator f3940q;

        private b() {
            this.f3939p = c1.this.f3933p.size();
        }

        private Iterator b() {
            if (this.f3940q == null) {
                this.f3940q = c1.this.f3937t.entrySet().iterator();
            }
            return this.f3940q;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (b().hasNext()) {
                return (Map.Entry) b().next();
            }
            List list = c1.this.f3933p;
            int i10 = this.f3939p - 1;
            this.f3939p = i10;
            return (Map.Entry) list.get(i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i10 = this.f3939p;
            return (i10 > 0 && i10 <= c1.this.f3933p.size()) || b().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        /* synthetic */ b(c1 c1Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class e implements Iterator {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f3946p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f3947q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Iterator f3948r;

        private e() {
            this.f3946p = -1;
        }

        private Iterator b() {
            if (this.f3948r == null) {
                this.f3948r = c1.this.f3934q.entrySet().iterator();
            }
            return this.f3948r;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            this.f3947q = true;
            int i10 = this.f3946p + 1;
            this.f3946p = i10;
            return i10 < c1.this.f3933p.size() ? (Map.Entry) c1.this.f3933p.get(this.f3946p) : (Map.Entry) b().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f3946p + 1 < c1.this.f3933p.size() || (!c1.this.f3934q.isEmpty() && b().hasNext());
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f3947q) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f3947q = false;
            c1.this.g();
            if (this.f3946p >= c1.this.f3933p.size()) {
                b().remove();
                return;
            }
            c1 c1Var = c1.this;
            int i10 = this.f3946p;
            this.f3946p = i10 - 1;
            c1Var.t(i10);
        }

        /* synthetic */ e(c1 c1Var, a aVar) {
            this();
        }
    }

    private c1() {
        this.f3933p = Collections.EMPTY_LIST;
        Map map = Collections.EMPTY_MAP;
        this.f3934q = map;
        this.f3937t = map;
    }
}
