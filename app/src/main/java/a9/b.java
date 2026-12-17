package a9;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import m9.k;
import m9.t;
import z8.n;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends z8.h implements List, RandomAccess, Serializable, n9.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final C0010b f790s = new C0010b(null);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final b f791t;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Object[] f792p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f793q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f794r;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends z8.h implements List, RandomAccess, Serializable, n9.c {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private Object[] f795p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f796q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f797r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final a f798s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final b f799t;

        /* JADX INFO: renamed from: a9.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        private static final class C0009a implements ListIterator, n9.a {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private final a f800p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            private int f801q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            private int f802r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private int f803s;

            public C0009a(a aVar, int i10) {
                t.e(aVar, "list");
                this.f800p = aVar;
                this.f801q = i10;
                this.f802r = -1;
                this.f803s = a.p(aVar);
            }

            private final void c() {
                if (b.s(this.f800p.f799t) != this.f803s) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.ListIterator
            public void add(Object obj) {
                c();
                a aVar = this.f800p;
                int i10 = this.f801q;
                this.f801q = i10 + 1;
                aVar.add(i10, obj);
                this.f802r = -1;
                this.f803s = a.p(this.f800p);
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                return this.f801q < this.f800p.f797r;
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return this.f801q > 0;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public Object next() {
                c();
                if (this.f801q >= this.f800p.f797r) {
                    throw new NoSuchElementException();
                }
                int i10 = this.f801q;
                this.f801q = i10 + 1;
                this.f802r = i10;
                return this.f800p.f795p[this.f800p.f796q + this.f802r];
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return this.f801q;
            }

            @Override // java.util.ListIterator
            public Object previous() {
                c();
                int i10 = this.f801q;
                if (i10 <= 0) {
                    throw new NoSuchElementException();
                }
                int i11 = i10 - 1;
                this.f801q = i11;
                this.f802r = i11;
                return this.f800p.f795p[this.f800p.f796q + this.f802r];
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return this.f801q - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                c();
                int i10 = this.f802r;
                if (i10 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                this.f800p.h(i10);
                this.f801q = this.f802r;
                this.f802r = -1;
                this.f803s = a.p(this.f800p);
            }

            @Override // java.util.ListIterator
            public void set(Object obj) {
                c();
                int i10 = this.f802r;
                if (i10 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                this.f800p.set(i10, obj);
            }
        }

        public a(Object[] objArr, int i10, int i11, a aVar, b bVar) {
            t.e(objArr, "backing");
            t.e(bVar, "root");
            this.f795p = objArr;
            this.f796q = i10;
            this.f797r = i11;
            this.f798s = aVar;
            this.f799t = bVar;
            this.modCount = b.s(bVar);
        }

        private final Object A(int i10) {
            z();
            a aVar = this.f798s;
            Object objA = aVar != null ? aVar.A(i10) : this.f799t.G(i10);
            this.f797r--;
            return objA;
        }

        private final void B(int i10, int i11) {
            if (i11 > 0) {
                z();
            }
            a aVar = this.f798s;
            if (aVar != null) {
                aVar.B(i10, i11);
            } else {
                this.f799t.H(i10, i11);
            }
            this.f797r -= i11;
        }

        private final int C(int i10, int i11, Collection collection, boolean z10) {
            a aVar = this.f798s;
            int iC = aVar != null ? aVar.C(i10, i11, collection, z10) : this.f799t.I(i10, i11, collection, z10);
            if (iC > 0) {
                z();
            }
            this.f797r -= iC;
            return iC;
        }

        private final void t(int i10, Collection collection, int i11) {
            z();
            a aVar = this.f798s;
            if (aVar != null) {
                aVar.t(i10, collection, i11);
            } else {
                this.f799t.x(i10, collection, i11);
            }
            this.f795p = this.f799t.f792p;
            this.f797r += i11;
        }

        private final void u(int i10, Object obj) {
            z();
            a aVar = this.f798s;
            if (aVar != null) {
                aVar.u(i10, obj);
            } else {
                this.f799t.y(i10, obj);
            }
            this.f795p = this.f799t.f792p;
            this.f797r++;
        }

        private final void v() {
            if (b.s(this.f799t) != this.modCount) {
                throw new ConcurrentModificationException();
            }
        }

        private final void w() {
            if (y()) {
                throw new UnsupportedOperationException();
            }
        }

        private final boolean x(List list) {
            return a9.c.h(this.f795p, this.f796q, this.f797r, list);
        }

        private final boolean y() {
            return this.f799t.f794r;
        }

        // Original Smali p(La9/b$a;)I; synthetic flag is audited separately.
        public static final int p(a list) {
            return list.modCount;
        }

        // Original R8 synthetic accessors retained for the nested list iterator.
        public static final Object[] j(a list) { return list.f795p; }
        public static final int m(a list) { return list.f797r; }
        public static final int r(a list) { return list.f796q; }
        public static final b s(a list) { return list.f799t; }

        private final void z() {
            this.modCount++;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(Object obj) {
            w();
            v();
            u(this.f796q + this.f797r, obj);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean addAll(Collection collection) {
            t.e(collection, "elements");
            w();
            v();
            int size = collection.size();
            t(this.f796q + this.f797r, collection, size);
            return size > 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            w();
            v();
            B(this.f796q, this.f797r);
        }

        @Override // z8.h
        public int e() {
            v();
            return this.f797r;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            v();
            if (obj != this) {
                return (obj instanceof List) && x((List) obj);
            }
            return true;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int i10) {
            v();
            z8.d.f24319p.b(i10, this.f797r);
            return this.f795p[this.f796q + i10];
        }

        @Override // z8.h
        public Object h(int i10) {
            w();
            v();
            z8.d.f24319p.b(i10, this.f797r);
            return A(this.f796q + i10);
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            v();
            return a9.c.i(this.f795p, this.f796q, this.f797r);
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object obj) {
            v();
            for (int i10 = 0; i10 < this.f797r; i10++) {
                if (t.a(this.f795p[this.f796q + i10], obj)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean isEmpty() {
            v();
            return this.f797r == 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator iterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object obj) {
            v();
            for (int i10 = this.f797r - 1; i10 >= 0; i10--) {
                if (t.a(this.f795p[this.f796q + i10], obj)) {
                    return i10;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean remove(Object obj) {
            w();
            v();
            int iIndexOf = indexOf(obj);
            if (iIndexOf >= 0) {
                h(iIndexOf);
            }
            return iIndexOf >= 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean removeAll(Collection collection) {
            t.e(collection, "elements");
            w();
            v();
            return C(this.f796q, this.f797r, collection, false) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean retainAll(Collection collection) {
            t.e(collection, "elements");
            w();
            v();
            return C(this.f796q, this.f797r, collection, true) > 0;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object set(int i10, Object obj) {
            w();
            v();
            z8.d.f24319p.b(i10, this.f797r);
            Object[] objArr = this.f795p;
            int i11 = this.f796q;
            Object obj2 = objArr[i11 + i10];
            objArr[i11 + i10] = obj;
            return obj2;
        }

        @Override // java.util.AbstractList, java.util.List
        public List subList(int i10, int i11) {
            z8.d.f24319p.d(i10, i11, this.f797r);
            return new a(this.f795p, this.f796q + i10, i11 - i10, this, this.f799t);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray(Object[] objArr) {
            t.e(objArr, "array");
            v();
            int length = objArr.length;
            int i10 = this.f797r;
            if (length >= i10) {
                Object[] objArr2 = this.f795p;
                int i11 = this.f796q;
                n.k(objArr2, objArr, 0, i11, i10 + i11);
                return u.f(this.f797r, objArr);
            }
            Object[] objArr3 = this.f795p;
            int i12 = this.f796q;
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr3, i12, i10 + i12, objArr.getClass());
            t.d(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            v();
            return a9.c.j(this.f795p, this.f796q, this.f797r, this);
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i10) {
            v();
            z8.d.f24319p.c(i10, this.f797r);
            return new C0009a(this, i10);
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int i10, Object obj) {
            w();
            v();
            z8.d.f24319p.c(i10, this.f797r);
            u(this.f796q + i10, obj);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int i10, Collection collection) {
            t.e(collection, "elements");
            w();
            v();
            z8.d.f24319p.c(i10, this.f797r);
            int size = collection.size();
            t(this.f796q + i10, collection, size);
            return size > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public Object[] toArray() {
            v();
            Object[] objArr = this.f795p;
            int i10 = this.f796q;
            return n.p(objArr, i10, this.f797r + i10);
        }
    }

    /* JADX INFO: renamed from: a9.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class C0010b {
        public /* synthetic */ C0010b(k kVar) {
            this();
        }

        private C0010b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class c implements ListIterator, n9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final b f804p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f805q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f806r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f807s;

        public c(b bVar, int i10) {
            t.e(bVar, "list");
            this.f804p = bVar;
            this.f805q = i10;
            this.f806r = -1;
            this.f807s = b.s(bVar);
        }

        private final void c() {
            if (b.s(this.f804p) != this.f807s) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            c();
            b bVar = this.f804p;
            int i10 = this.f805q;
            this.f805q = i10 + 1;
            bVar.add(i10, obj);
            this.f806r = -1;
            this.f807s = b.s(this.f804p);
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f805q < this.f804p.f793q;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f805q > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            c();
            if (this.f805q >= this.f804p.f793q) {
                throw new NoSuchElementException();
            }
            int i10 = this.f805q;
            this.f805q = i10 + 1;
            this.f806r = i10;
            return this.f804p.f792p[this.f806r];
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f805q;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            c();
            int i10 = this.f805q;
            if (i10 <= 0) {
                throw new NoSuchElementException();
            }
            int i11 = i10 - 1;
            this.f805q = i11;
            this.f806r = i11;
            return this.f804p.f792p[this.f806r];
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f805q - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            c();
            int i10 = this.f806r;
            if (i10 == -1) {
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
            }
            this.f804p.h(i10);
            this.f805q = this.f806r;
            this.f806r = -1;
            this.f807s = b.s(this.f804p);
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            c();
            int i10 = this.f806r;
            if (i10 == -1) {
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
            }
            this.f804p.set(i10, obj);
        }
    }

    static {
        b bVar = new b(0);
        bVar.f794r = true;
        f791t = bVar;
    }

    public b(int i10) {
        this.f792p = a9.c.d(i10);
    }

    private final void A() {
        if (this.f794r) {
            throw new UnsupportedOperationException();
        }
    }

    private final boolean B(List list) {
        return a9.c.h(this.f792p, 0, this.f793q, list);
    }

    private final void C(int i10) {
        if (i10 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f792p;
        if (i10 > objArr.length) {
            this.f792p = a9.c.e(this.f792p, z8.d.f24319p.e(objArr.length, i10));
        }
    }

    private final void D(int i10) {
        C(this.f793q + i10);
    }

    private final void E(int i10, int i11) {
        D(i11);
        Object[] objArr = this.f792p;
        n.k(objArr, objArr, i10 + i11, i10, this.f793q);
        this.f793q += i11;
    }

    // Original Smali s(La9/b;)I; synthetic flag is audited separately.
    public static final int s(b list) {
        return list.modCount;
    }

    private final void F() {
        this.modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    private final Object G(int i10) {
        F();
        Object[] objArr = this.f792p;
        Object obj = objArr[i10];
        n.k(objArr, objArr, i10, i10 + 1, this.f793q);
        a9.c.f(this.f792p, this.f793q - 1);
        this.f793q--;
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    private final void H(int i10, int i11) {
        if (i11 > 0) {
            F();
        }
        Object[] objArr = this.f792p;
        n.k(objArr, objArr, i10, i10 + i11, this.f793q);
        Object[] objArr2 = this.f792p;
        int i12 = this.f793q;
        a9.c.g(objArr2, i12 - i11, i12);
        this.f793q -= i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    private final int I(int i10, int i11, Collection collection, boolean z10) {
        int i12 = 0;
        int i13 = 0;
        while (i12 < i11) {
            int i14 = i10 + i12;
            if (collection.contains(this.f792p[i14]) == z10) {
                Object[] objArr = this.f792p;
                i12++;
                objArr[i13 + i10] = objArr[i14];
                i13++;
            } else {
                i12++;
            }
        }
        int i15 = i11 - i13;
        Object[] objArr2 = this.f792p;
        n.k(objArr2, objArr2, i10 + i13, i11 + i10, this.f793q);
        Object[] objArr3 = this.f792p;
        int i16 = this.f793q;
        a9.c.g(objArr3, i16 - i15, i16);
        if (i15 > 0) {
            F();
        }
        this.f793q -= i15;
        return i15;
    }

    /* JADX INFO: Access modifiers changed from: private */
    private final void x(int i10, Collection collection, int i11) {
        F();
        E(i10, i11);
        Iterator it = collection.iterator();
        for (int i12 = 0; i12 < i11; i12++) {
            this.f792p[i10 + i12] = it.next();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    private final void y(int i10, Object obj) {
        F();
        E(i10, 1);
        this.f792p[i10] = obj;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        A();
        y(this.f793q, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        t.e(collection, "elements");
        A();
        int size = collection.size();
        x(this.f793q, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        A();
        H(0, this.f793q);
    }

    @Override // z8.h
    public int e() {
        return this.f793q;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof List) && B((List) obj);
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        z8.d.f24319p.b(i10, this.f793q);
        return this.f792p[i10];
    }

    @Override // z8.h
    public Object h(int i10) {
        A();
        z8.d.f24319p.b(i10, this.f793q);
        return G(i10);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        return a9.c.i(this.f792p, 0, this.f793q);
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        for (int i10 = 0; i10 < this.f793q; i10++) {
            if (t.a(this.f792p[i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return this.f793q == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        for (int i10 = this.f793q - 1; i10 >= 0; i10--) {
            if (t.a(this.f792p[i10], obj)) {
                return i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        A();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            h(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        t.e(collection, "elements");
        A();
        return I(0, this.f793q, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        t.e(collection, "elements");
        A();
        return I(0, this.f793q, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        A();
        z8.d.f24319p.b(i10, this.f793q);
        Object[] objArr = this.f792p;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public List subList(int i10, int i11) {
        z8.d.f24319p.d(i10, i11, this.f793q);
        return new a(this.f792p, i10, i11 - i10, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        t.e(objArr, "array");
        int length = objArr.length;
        int i10 = this.f793q;
        if (length >= i10) {
            n.k(this.f792p, objArr, 0, 0, i10);
            return u.f(this.f793q, objArr);
        }
        Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f792p, 0, i10, objArr.getClass());
        t.d(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return a9.c.j(this.f792p, 0, this.f793q, this);
    }

    public final List z() {
        A();
        this.f794r = true;
        return this.f793q > 0 ? this : f791t;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i10) {
        z8.d.f24319p.c(i10, this.f793q);
        return new c(this, i10);
    }

    public /* synthetic */ b(int i10, int i11, k kVar) {
        this((i11 & 1) != 0 ? 10 : i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        A();
        z8.d.f24319p.c(i10, this.f793q);
        y(i10, obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection collection) {
        t.e(collection, "elements");
        A();
        z8.d.f24319p.c(i10, this.f793q);
        int size = collection.size();
        x(i10, collection, size);
        return size > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return n.p(this.f792p, 0, this.f793q);
    }
    // Original R8 synthetic accessors; bodies are direct field reads or delegations.
    public static final void j(b list, int index, Collection values, int count) { list.x(index, values, count); }
    public static final void m(b list, int index, Object value) { list.y(index, value); }
    public static final Object[] p(b list) { return list.f792p; }
    public static final int r(b list) { return list.f793q; }
    public static final boolean t(b list) { return list.f794r; }
    public static final Object u(b list, int index) { return list.G(index); }
    public static final void v(b list, int index, int count) { list.H(index, count); }
    public static final int w(b list, int index, int count, Collection values, boolean retain) {
        return list.I(index, count, values, retain);
    }

}
