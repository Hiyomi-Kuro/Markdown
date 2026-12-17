package z8;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class w0 extends d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f24354q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements ListIterator, n9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final ListIterator f24355p;

        final w0 q;

        a(w0 owner, int i10) {
            this.q = owner;
            this.f24355p = this.q.f24354q.listIterator(c0.M(this.q, i10));
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f24355p.hasPrevious();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f24355p.hasNext();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            return this.f24355p.previous();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return c0.L(this.q, this.f24355p.previousIndex());
        }

        @Override // java.util.ListIterator
        public Object previous() {
            return this.f24355p.next();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return c0.L(this.q, this.f24355p.nextIndex());
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public w0(List list) {
        m9.t.e(list, "delegate");
        this.f24354q = list;
    }

    @Override // z8.d, java.util.List
    public Object get(int i10) {
        return this.f24354q.get(c0.K(this, i10));
    }

    @Override // z8.b
    public int h() {
        return this.f24354q.size();
    }

    @Override // z8.d, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // z8.d, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // z8.d, java.util.List
    public ListIterator listIterator(int i10) {
        return new a(this, i10);
    }
}
