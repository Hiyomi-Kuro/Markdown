package h1;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import x0.a3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class p0 implements List, n9.c {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final b0 f11430p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f11431q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f11432r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f11433s;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements ListIterator<Object>, n9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ m9.m0 f11434p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p0 f11435q;

        a(m9.m0 m0Var, p0 p0Var) {
            this.f11434p = m0Var;
            this.f11435q = p0Var;
        }

        @Override
        public void add(Object obj) {
            c(obj);
        }

        public Void c(Object obj) {
            c0.j();
            throw new y8.k();
        }

        @Override
        public void remove() {
            d();
        }

        public Void d() {
            c0.j();
            throw new y8.k();
        }

        @Override
        public void set(Object obj) {
            e(obj);
        }

        public Void e(Object obj) {
            c0.j();
            throw new y8.k();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f11434p.f14420p < this.f11435q.size() - 1;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f11434p.f14420p >= 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            int i10 = this.f11434p.f14420p + 1;
            c0.m(i10, this.f11435q.size());
            this.f11434p.f14420p = i10;
            return this.f11435q.get(i10);
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f11434p.f14420p + 1;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            int i10 = this.f11434p.f14420p;
            c0.m(i10, this.f11435q.size());
            this.f11434p.f14420p = i10 - 1;
            return this.f11435q.get(i10);
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f11434p.f14420p;
        }
    }

    public p0(b0 b0Var, int i10, int i11) {
        this.f11430p = b0Var;
        this.f11431q = i10;
        this.f11432r = c0.h(b0Var);
        this.f11433s = i11 - i10;
    }

    private final void j() {
        if (c0.h(this.f11430p) != this.f11432r) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(Object obj) {
        j();
        this.f11430p.add(this.f11431q + size(), obj);
        this.f11433s = size() + 1;
        this.f11432r = c0.h(this.f11430p);
        return true;
    }

    @Override // java.util.List
    public boolean addAll(int i10, Collection collection) {
        j();
        boolean zAddAll = this.f11430p.addAll(i10 + this.f11431q, collection);
        if (zAddAll) {
            this.f11433s = size() + collection.size();
            this.f11432r = c0.h(this.f11430p);
        }
        return zAddAll;
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        if (size() > 0) {
            j();
            b0 b0Var = this.f11430p;
            int i10 = this.f11431q;
            b0Var.w(i10, size() + i10);
            this.f11433s = 0;
            this.f11432r = c0.h(this.f11430p);
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public int e() {
        return this.f11433s;
    }

    @Override // java.util.List
    public Object get(int i10) {
        j();
        c0.m(i10, size());
        return this.f11430p.get(this.f11431q + i10);
    }

    public Object h(int i10) {
        j();
        Object objRemove = this.f11430p.remove(this.f11431q + i10);
        this.f11433s = size() - 1;
        this.f11432r = c0.h(this.f11430p);
        return objRemove;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        j();
        int i10 = this.f11431q;
        Iterator it = s9.g.p(i10, size() + i10).iterator();
        while (it.hasNext()) {
            int iNextInt = ((z8.o0) it).nextInt();
            if (m9.t.a(obj, this.f11430p.get(iNextInt))) {
                return iNextInt - this.f11431q;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        j();
        int size = this.f11431q + size();
        do {
            size--;
            if (size < this.f11431q) {
                return -1;
            }
        } while (!m9.t.a(obj, this.f11430p.get(size)));
        return size - this.f11431q;
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final /* bridge */ Object remove(int i10) {
        return h(i10);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z10 = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z10) {
                    z10 = true;
                }
            }
            return z10;
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection collection) {
        j();
        b0 b0Var = this.f11430p;
        int i10 = this.f11431q;
        int iY = b0Var.y(collection, i10, size() + i10);
        if (iY > 0) {
            this.f11432r = c0.h(this.f11430p);
            this.f11433s = size() - iY;
        }
        return iY > 0;
    }

    @Override // java.util.List
    public Object set(int i10, Object obj) {
        c0.m(i10, size());
        j();
        Object obj2 = this.f11430p.set(i10 + this.f11431q, obj);
        this.f11432r = c0.h(this.f11430p);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return e();
    }

    @Override // java.util.List
    public List subList(int i10, int i11) {
        if (!(i10 >= 0 && i10 <= i11 && i11 <= size())) {
            a3.a("fromIndex or toIndex are out of bounds");
        }
        j();
        b0 b0Var = this.f11430p;
        int i12 = this.f11431q;
        return new p0(b0Var, i10 + i12, i11 + i12);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return m9.j.a(this);
    }

    @Override // java.util.List
    public ListIterator listIterator(int i10) {
        j();
        m9.m0 m0Var = new m9.m0();
        m0Var.f14420p = i10 - 1;
        return new a(m0Var, this);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return m9.j.b(this, objArr);
    }

    @Override // java.util.List
    public void add(int i10, Object obj) {
        j();
        this.f11430p.add(this.f11431q + i10, obj);
        this.f11433s = size() + 1;
        this.f11432r = c0.h(this.f11430p);
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }
}
