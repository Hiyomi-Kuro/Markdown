package a3;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import m9.t;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class i implements Collection, n9.a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f23r = new a(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final i f24s = new i(u.l());

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List f25p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f26q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final i a() {
            return k.a().a();
        }

        public final i b() {
            return i.f24s;
        }

        private a() {
        }
    }

    public i(List list) {
        this.f25p = list;
        this.f26q = list.size();
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof h) {
            return h((h) obj);
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        return this.f25p.containsAll(collection);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && t.a(this.f25p, ((i) obj).f25p);
    }

    public boolean h(h hVar) {
        return this.f25p.contains(hVar);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return this.f25p.hashCode();
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.f25p.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.f25p.iterator();
    }

    public final h j(int i10) {
        return (h) this.f25p.get(i10);
    }

    public final List m() {
        return this.f25p;
    }

    public int p() {
        return this.f26q;
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return p();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return m9.j.a(this);
    }

    public String toString() {
        return "LocaleList(localeList=" + this.f25p + ')';
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return m9.j.b(this, objArr);
    }
}
