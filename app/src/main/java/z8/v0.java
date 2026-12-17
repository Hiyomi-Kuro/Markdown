package z8;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class v0 extends h {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List f24351p;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements ListIterator, n9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final ListIterator f24352p;

        final v0 q;

        a(v0 owner, int i10) {
            this.q = owner;
            this.f24352p = this.q.f24351p.listIterator(c0.M(this.q, i10));
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            this.f24352p.add(obj);
            this.f24352p.previous();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f24352p.hasPrevious();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f24352p.hasNext();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            return this.f24352p.previous();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return c0.L(this.q, this.f24352p.previousIndex());
        }

        @Override // java.util.ListIterator
        public Object previous() {
            return this.f24352p.next();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return c0.L(this.q, this.f24352p.nextIndex());
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            this.f24352p.remove();
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            this.f24352p.set(obj);
        }
    }

    public v0(List list) {
        m9.t.e(list, "delegate");
        this.f24351p = list;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        this.f24351p.add(c0.M(this, i10), obj);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f24351p.clear();
    }

    @Override // z8.h
    public int e() {
        return this.f24351p.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        return this.f24351p.get(c0.K(this, i10));
    }

    @Override // z8.h
    public Object h(int i10) {
        return this.f24351p.remove(c0.K(this, i10));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        return this.f24351p.set(c0.K(this, i10), obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i10) {
        return new a(this, i10);
    }
}
