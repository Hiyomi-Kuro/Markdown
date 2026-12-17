package ib;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
abstract class u extends AbstractMap {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f12103p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List f12104q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Map f12105r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f12106s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private volatile e f12107t;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends u {
        a(int i10) {
            super(i10, null);
        }

        @Override // ib.u
        public void n() {
            if (!m()) {
                for (int i10 = 0; i10 < i(); i10++) {
                    Map.Entry entryH = h(i10);
                    if (((h.b) entryH.getKey()).c()) {
                        entryH.setValue(Collections.unmodifiableList((List) entryH.getValue()));
                    }
                }
                for (Object value : j()) {
                    Map.Entry entry = (Map.Entry) value;
                    if (((h.b) entry.getKey()).c()) {
                        entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                    }
                }
            }
            super.n();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
            return super.p((h.b) obj, obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Iterator f12108a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Iterable f12109b = new C0215b();

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class a implements Iterator {
            a() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        /* JADX INFO: renamed from: ib.u$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class C0215b implements Iterable {
            C0215b() {
            }

            @Override // java.lang.Iterable
            public Iterator iterator() {
                return b.f12108a;
            }
        }

        static Iterable b() {
            return f12109b;
        }

        static Iterator a() {
            return f12108a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class c implements Comparable, Map.Entry {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final Comparable f12110p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private Object f12111q;

        c(Map.Entry entry) {
            this((Comparable) entry.getKey(), entry.getValue());
        }

        private boolean f(Object obj, Object obj2) {
            if (obj == null) {
                return obj2 == null;
            }
            return obj.equals(obj2);
        }

        public int a(c cVar) {
            return g().compareTo(cVar.g());
        }

        @Override
        public int compareTo(Object value) { return a((c) value); }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return f(this.f12110p, entry.getKey()) && f(this.f12111q, entry.getValue());
        }

        public Comparable g() {
            return this.f12110p;
        }

        @Override
        public Object getKey() { return g(); }

        @Override // java.util.Map.Entry
        public Object getValue() {
            return this.f12111q;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Comparable comparable = this.f12110p;
            int iHashCode = comparable == null ? 0 : comparable.hashCode();
            Object obj = this.f12111q;
            return iHashCode ^ (obj != null ? obj.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            u.this.f();
            Object obj2 = this.f12111q;
            this.f12111q = obj;
            return obj2;
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f12110p);
            String strValueOf2 = String.valueOf(this.f12111q);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length());
            sb2.append(strValueOf);
            sb2.append("=");
            sb2.append(strValueOf2);
            return sb2.toString();
        }

        c(Comparable comparable, Object obj) {
            this.f12110p = comparable;
            this.f12111q = obj;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class e extends AbstractSet {
        private e() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            u.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = u.this.get(entry.getKey());
            Object value = entry.getValue();
            if (obj2 != value) {
                return obj2 != null && obj2.equals(value);
            }
            return true;
        }

        public boolean e(Map.Entry entry) {
            if (contains(entry)) {
                return false;
            }
            u.this.p((Comparable) entry.getKey(), entry.getValue());
            return true;
        }

        @Override
        public boolean add(Object value) { return e((Map.Entry) value); }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new d(null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            u.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return u.this.size();
        }

        /* synthetic */ e(a aVar) {
            this();
        }
    }

    /* synthetic */ u(int i10, a aVar) {
        this(i10);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003c A[SYNTHETIC] */
    private int e(Comparable comparable) {
        int i10;
        int i11;
        int i12;
        int iCompareTo;
        int size = this.f12104q.size();
        int i13 = size - 1;
        if (i13 < 0) {
            i10 = 0;
            while (i10 <= i13) {
                i12 = (i10 + i13) / 2;
                iCompareTo = comparable.compareTo(((c) this.f12104q.get(i12)).getKey());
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
            int iCompareTo2 = comparable.compareTo(((c) this.f12104q.get(i13)).getKey());
            if (iCompareTo2 > 0) {
                i11 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i13;
                }
                i10 = 0;
                while (i10 <= i13) {
                    i12 = (i10 + i13) / 2;
                    iCompareTo = comparable.compareTo(((c) this.f12104q.get(i12)).getKey());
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
    private void f() {
        if (this.f12106s) {
            throw new UnsupportedOperationException();
        }
    }

    private void g() {
        f();
        if (!this.f12104q.isEmpty() || (this.f12104q instanceof ArrayList)) {
            return;
        }
        this.f12104q = new ArrayList(this.f12103p);
    }

    private SortedMap k() {
        f();
        if (this.f12105r.isEmpty() && !(this.f12105r instanceof TreeMap)) {
            this.f12105r = new TreeMap();
        }
        return (SortedMap) this.f12105r;
    }

    static u o(int i10) {
        return new a(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    private Object q(int i10) {
        f();
        Object value = ((c) this.f12104q.remove(i10)).getValue();
        if (!this.f12105r.isEmpty()) {
            Iterator it = k().entrySet().iterator();
            this.f12104q.add(new c((Map.Entry) it.next()));
            it.remove();
        }
        return value;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        f();
        if (!this.f12104q.isEmpty()) {
            this.f12104q.clear();
        }
        if (this.f12105r.isEmpty()) {
            return;
        }
        this.f12105r.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return e(comparable) >= 0 || this.f12105r.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        if (this.f12107t == null) {
            this.f12107t = new e(null);
        }
        return this.f12107t;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iE = e(comparable);
        return iE >= 0 ? ((c) this.f12104q.get(iE)).getValue() : this.f12105r.get(comparable);
    }

    public Map.Entry h(int i10) {
        return (Map.Entry) this.f12104q.get(i10);
    }

    public int i() {
        return this.f12104q.size();
    }

    public Iterable j() {
        return this.f12105r.isEmpty() ? b.b() : this.f12105r.entrySet();
    }

    public boolean m() {
        return this.f12106s;
    }

    public void n() {
        if (this.f12106s) {
            return;
        }
        this.f12105r = this.f12105r.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f12105r);
        this.f12106s = true;
    }

    public Object p(Comparable comparable, Object obj) {
        f();
        int iE = e(comparable);
        if (iE >= 0) {
            return ((c) this.f12104q.get(iE)).setValue(obj);
        }
        g();
        int i10 = -(iE + 1);
        if (i10 >= this.f12103p) {
            return k().put(comparable, obj);
        }
        int size = this.f12104q.size();
        int i11 = this.f12103p;
        if (size == i11) {
            c cVar = (c) this.f12104q.remove(i11 - 1);
            k().put(cVar.getKey(), cVar.getValue());
        }
        this.f12104q.add(i10, new c(comparable, obj));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        f();
        Comparable comparable = (Comparable) obj;
        int iE = e(comparable);
        if (iE >= 0) {
            return q(iE);
        }
        if (this.f12105r.isEmpty()) {
            return null;
        }
        return this.f12105r.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f12104q.size() + this.f12105r.size();
    }

    static void a(u value) { value.f(); }

    static List b(u value) { return value.f12104q; }

    static Object c(u value, int index) { return value.q(index); }

    static Map d(u value) { return value.f12105r; }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class d implements Iterator {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f12113p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f12114q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Iterator f12115r;

        private d() {
            this.f12113p = -1;
        }

        private Iterator b() {
            if (this.f12115r == null) {
                this.f12115r = u.this.f12105r.entrySet().iterator();
            }
            return this.f12115r;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            this.f12114q = true;
            int i10 = this.f12113p + 1;
            this.f12113p = i10;
            return i10 < u.this.f12104q.size() ? (Map.Entry) u.this.f12104q.get(this.f12113p) : (Map.Entry) b().next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f12113p + 1 < u.this.f12104q.size() || b().hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f12114q) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f12114q = false;
            u.this.f();
            if (this.f12113p >= u.this.f12104q.size()) {
                b().remove();
                return;
            }
            u uVar = u.this;
            int i10 = this.f12113p;
            this.f12113p = i10 - 1;
            uVar.q(i10);
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    private u(int i10) {
        this.f12103p = i10;
        this.f12104q = Collections.EMPTY_LIST;
        this.f12105r = Collections.EMPTY_MAP;
    }
}
