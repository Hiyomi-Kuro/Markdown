package z8;

import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class m extends h {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final a f24339s = new a(null);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Object[] f24340t = new Object[0];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f24341p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Object[] f24342q = f24340t;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f24343r;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    private final void A(int i10, int i11) {
        int iW = w(this.f24341p + (i10 - 1));
        int iW2 = w(this.f24341p + (i11 - 1));
        while (i10 > 0) {
            int i12 = iW + 1;
            int iMin = Math.min(i10, Math.min(i12, iW2 + 1));
            Object[] objArr = this.f24342q;
            int i13 = iW2 - iMin;
            int i14 = iW - iMin;
            q.k(objArr, objArr, i13 + 1, i14 + 1, i12);
            iW = u(i14);
            iW2 = u(i13);
            i10 -= iMin;
        }
    }

    private final void B(int i10, int i11) {
        int iW = w(this.f24341p + i11);
        int iW2 = w(this.f24341p + i10);
        int size = size();
        while (true) {
            size -= i11;
            if (size <= 0) {
                return;
            }
            Object[] objArr = this.f24342q;
            i11 = Math.min(size, Math.min(objArr.length - iW, objArr.length - iW2));
            Object[] objArr2 = this.f24342q;
            int i12 = iW + i11;
            q.k(objArr2, objArr2, iW2, iW, i12);
            iW = w(i12);
            iW2 = w(iW2 + i11);
        }
    }

    private final void j(int i10, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f24342q.length;
        while (i10 < length && it.hasNext()) {
            this.f24342q[i10] = it.next();
            i10++;
        }
        int i11 = this.f24341p;
        for (int i12 = 0; i12 < i11 && it.hasNext(); i12++) {
            this.f24342q[i12] = it.next();
        }
        this.f24343r = size() + collection.size();
    }

    private final void m(int i10) {
        Object[] objArr = new Object[i10];
        Object[] objArr2 = this.f24342q;
        q.k(objArr2, objArr, 0, this.f24341p, objArr2.length);
        Object[] objArr3 = this.f24342q;
        int length = objArr3.length;
        int i11 = this.f24341p;
        q.k(objArr3, objArr, length - i11, 0, i11);
        this.f24341p = 0;
        this.f24342q = objArr;
    }

    private final int p(int i10) {
        return i10 == 0 ? s.V(this.f24342q) : i10 - 1;
    }

    private final void r(int i10) {
        if (i10 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f24342q;
        if (i10 <= objArr.length) {
            return;
        }
        if (objArr == f24340t) {
            this.f24342q = new Object[s9.g.e(i10, 10)];
        } else {
            m(d.f24319p.e(objArr.length, i10));
        }
    }

    private final int s(int i10) {
        if (i10 == s.V(this.f24342q)) {
            return 0;
        }
        return i10 + 1;
    }

    private final int u(int i10) {
        return i10 < 0 ? i10 + this.f24342q.length : i10;
    }

    private final void v(int i10, int i11) {
        if (i10 < i11) {
            q.s(this.f24342q, null, i10, i11);
            return;
        }
        Object[] objArr = this.f24342q;
        q.s(objArr, null, i10, objArr.length);
        q.s(this.f24342q, null, 0, i11);
    }

    private final int w(int i10) {
        Object[] objArr = this.f24342q;
        return i10 >= objArr.length ? i10 - objArr.length : i10;
    }

    private final void x() {
        this.modCount++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection collection) {
        m9.t.e(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        x();
        r(size() + collection.size());
        j(w(this.f24341p + size()), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        x();
        r(size() + 1);
        int iP = p(this.f24341p);
        this.f24341p = iP;
        this.f24342q[iP] = obj;
        this.f24343r = size() + 1;
    }

    public final void addLast(Object obj) {
        x();
        r(size() + 1);
        this.f24342q[w(this.f24341p + size())] = obj;
        this.f24343r = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        if (!isEmpty()) {
            x();
            v(this.f24341p, w(this.f24341p + size()));
        }
        this.f24341p = 0;
        this.f24343r = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // z8.h
    public int e() {
        return this.f24343r;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        d.f24319p.b(i10, size());
        return this.f24342q[w(this.f24341p + i10)];
    }

    @Override // z8.h
    public Object h(int i10) {
        d.f24319p.b(i10, size());
        if (i10 == w.n(this)) {
            return removeLast();
        }
        if (i10 == 0) {
            return removeFirst();
        }
        x();
        int iW = w(this.f24341p + i10);
        Object obj = this.f24342q[iW];
        if (i10 < (size() >> 1)) {
            int i11 = this.f24341p;
            if (iW >= i11) {
                Object[] objArr = this.f24342q;
                q.k(objArr, objArr, i11 + 1, i11, iW);
            } else {
                Object[] objArr2 = this.f24342q;
                q.k(objArr2, objArr2, 1, 0, iW);
                Object[] objArr3 = this.f24342q;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i12 = this.f24341p;
                q.k(objArr3, objArr3, i12 + 1, i12, objArr3.length - 1);
            }
            Object[] objArr4 = this.f24342q;
            int i13 = this.f24341p;
            objArr4[i13] = null;
            this.f24341p = s(i13);
        } else {
            int iW2 = w(this.f24341p + w.n(this));
            if (iW <= iW2) {
                Object[] objArr5 = this.f24342q;
                q.k(objArr5, objArr5, iW, iW + 1, iW2 + 1);
            } else {
                Object[] objArr6 = this.f24342q;
                q.k(objArr6, objArr6, iW, iW + 1, objArr6.length);
                Object[] objArr7 = this.f24342q;
                objArr7[objArr7.length - 1] = objArr7[0];
                q.k(objArr7, objArr7, 0, 1, iW2 + 1);
            }
            this.f24342q[iW2] = null;
        }
        this.f24343r = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        int end = w(this.f24341p + size());
        int index = this.f24341p;
        if (index < end) {
            while (index < end) {
                if (m9.t.a(obj, this.f24342q[index])) {
                    return index - this.f24341p;
                }
                index++;
            }
            return -1;
        }
        int length = this.f24342q.length;
        while (index < length) {
            if (m9.t.a(obj, this.f24342q[index])) {
                return index - this.f24341p;
            }
            index++;
        }
        for (int tail = 0; tail < end; tail++) {
            if (m9.t.a(obj, this.f24342q[tail])) {
                return tail + this.f24342q.length - this.f24341p;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    public final Object last() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return this.f24342q[w(this.f24341p + w.n(this))];
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object obj) {
        int iV;
        int i10;
        int iW = w(this.f24341p + size());
        int i11 = this.f24341p;
        if (i11 < iW) {
            iV = iW - 1;
            if (i11 <= iV) {
                while (!m9.t.a(obj, this.f24342q[iV])) {
                    if (iV != i11) {
                        iV--;
                    }
                }
                i10 = this.f24341p;
                return iV - i10;
            }
            return -1;
        }
        if (i11 > iW) {
            for (int i12 = iW - 1; -1 < i12; i12--) {
                if (m9.t.a(obj, this.f24342q[i12])) {
                    iV = i12 + this.f24342q.length;
                    i10 = this.f24341p;
                    return iV - i10;
                }
            }
            iV = s.V(this.f24342q);
            int i13 = this.f24341p;
            if (i13 <= iV) {
                while (!m9.t.a(obj, this.f24342q[iV])) {
                    if (iV != i13) {
                        iV--;
                    }
                }
                i10 = this.f24341p;
                return iV - i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        h(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection collection) {
        int iW;
        m9.t.e(collection, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.f24342q.length != 0) {
            int iW2 = w(this.f24341p + size());
            int i10 = this.f24341p;
            if (i10 < iW2) {
                iW = i10;
                while (i10 < iW2) {
                    Object obj = this.f24342q[i10];
                    if (collection.contains(obj)) {
                        z10 = true;
                    } else {
                        this.f24342q[iW] = obj;
                        iW++;
                    }
                    i10++;
                }
                q.s(this.f24342q, null, iW, iW2);
            } else {
                int length = this.f24342q.length;
                int i11 = i10;
                boolean z11 = false;
                while (i10 < length) {
                    Object[] objArr = this.f24342q;
                    Object obj2 = objArr[i10];
                    objArr[i10] = null;
                    if (collection.contains(obj2)) {
                        z11 = true;
                    } else {
                        this.f24342q[i11] = obj2;
                        i11++;
                    }
                    i10++;
                }
                iW = w(i11);
                for (int i12 = 0; i12 < iW2; i12++) {
                    Object[] objArr2 = this.f24342q;
                    Object obj3 = objArr2[i12];
                    objArr2[i12] = null;
                    if (collection.contains(obj3)) {
                        z11 = true;
                    } else {
                        this.f24342q[iW] = obj3;
                        iW = s(iW);
                    }
                }
                z10 = z11;
            }
            if (z10) {
                x();
                this.f24343r = u(iW - this.f24341p);
            }
        }
        return z10;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        x();
        Object[] objArr = this.f24342q;
        int i10 = this.f24341p;
        Object obj = objArr[i10];
        objArr[i10] = null;
        this.f24341p = s(i10);
        this.f24343r = size() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        x();
        int iW = w(this.f24341p + w.n(this));
        Object[] objArr = this.f24342q;
        Object obj = objArr[iW];
        objArr[iW] = null;
        this.f24343r = size() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i10, int i11) {
        d.f24319p.d(i10, i11, size());
        int i12 = i11 - i10;
        if (i12 == 0) {
            return;
        }
        if (i12 == size()) {
            clear();
            return;
        }
        if (i12 == 1) {
            h(i10);
            return;
        }
        x();
        if (i10 < size() - i11) {
            A(i10, i11);
            int iW = w(this.f24341p + i12);
            v(this.f24341p, iW);
            this.f24341p = iW;
        } else {
            B(i10, i11);
            int iW2 = w(this.f24341p + size());
            v(u(iW2 - i12), iW2);
        }
        this.f24343r = size() - i12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection collection) {
        int iW;
        m9.t.e(collection, "elements");
        boolean z10 = false;
        z10 = false;
        z10 = false;
        if (!isEmpty() && this.f24342q.length != 0) {
            int iW2 = w(this.f24341p + size());
            int i10 = this.f24341p;
            if (i10 < iW2) {
                iW = i10;
                while (i10 < iW2) {
                    Object obj = this.f24342q[i10];
                    if (collection.contains(obj)) {
                        this.f24342q[iW] = obj;
                        iW++;
                    } else {
                        z10 = true;
                    }
                    i10++;
                }
                q.s(this.f24342q, null, iW, iW2);
            } else {
                int length = this.f24342q.length;
                int i11 = i10;
                boolean z11 = false;
                while (i10 < length) {
                    Object[] objArr = this.f24342q;
                    Object obj2 = objArr[i10];
                    objArr[i10] = null;
                    if (collection.contains(obj2)) {
                        this.f24342q[i11] = obj2;
                        i11++;
                    } else {
                        z11 = true;
                    }
                    i10++;
                }
                iW = w(i11);
                for (int i12 = 0; i12 < iW2; i12++) {
                    Object[] objArr2 = this.f24342q;
                    Object obj3 = objArr2[i12];
                    objArr2[i12] = null;
                    if (collection.contains(obj3)) {
                        this.f24342q[iW] = obj3;
                        iW = s(iW);
                    } else {
                        z11 = true;
                    }
                }
                z10 = z11;
            }
            if (z10) {
                x();
                this.f24343r = u(iW - this.f24341p);
            }
        }
        return z10;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        d.f24319p.b(i10, size());
        int iW = w(this.f24341p + i10);
        Object[] objArr = this.f24342q;
        Object obj2 = objArr[iW];
        objArr[iW] = obj;
        return obj2;
    }

    public final Object t() {
        if (isEmpty()) {
            return null;
        }
        return this.f24342q[w(this.f24341p + w.n(this))];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray(Object[] objArr) {
        m9.t.e(objArr, "array");
        if (objArr.length < size()) {
            objArr = o.a(objArr, size());
        }
        Object[] objArr2 = objArr;
        int iW = w(this.f24341p + size());
        int i10 = this.f24341p;
        if (i10 < iW) {
            q.o(this.f24342q, objArr2, 0, i10, iW, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr3 = this.f24342q;
            q.k(objArr3, objArr2, 0, this.f24341p, objArr3.length);
            Object[] objArr4 = this.f24342q;
            q.k(objArr4, objArr2, objArr4.length - this.f24341p, 0, iW);
        }
        return v.f(size(), objArr2);
    }

    public final Object y() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    public final Object z() {
        if (isEmpty()) {
            return null;
        }
        return removeLast();
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        d.f24319p.c(i10, size());
        if (i10 == size()) {
            addLast(obj);
            return;
        }
        if (i10 == 0) {
            addFirst(obj);
            return;
        }
        x();
        r(size() + 1);
        int iW = w(this.f24341p + i10);
        if (i10 < ((size() + 1) >> 1)) {
            int iP = p(iW);
            int iP2 = p(this.f24341p);
            int i11 = this.f24341p;
            if (iP >= i11) {
                Object[] objArr = this.f24342q;
                objArr[iP2] = objArr[i11];
                q.k(objArr, objArr, i11, i11 + 1, iP + 1);
            } else {
                Object[] objArr2 = this.f24342q;
                q.k(objArr2, objArr2, i11 - 1, i11, objArr2.length);
                Object[] objArr3 = this.f24342q;
                objArr3[objArr3.length - 1] = objArr3[0];
                q.k(objArr3, objArr3, 0, 1, iP + 1);
            }
            this.f24342q[iP] = obj;
            this.f24341p = iP2;
        } else {
            int iW2 = w(this.f24341p + size());
            if (iW < iW2) {
                Object[] objArr4 = this.f24342q;
                q.k(objArr4, objArr4, iW + 1, iW, iW2);
            } else {
                Object[] objArr5 = this.f24342q;
                q.k(objArr5, objArr5, 1, 0, iW2);
                Object[] objArr6 = this.f24342q;
                objArr6[0] = objArr6[objArr6.length - 1];
                q.k(objArr6, objArr6, iW + 1, iW, objArr6.length - 1);
            }
            this.f24342q[iW] = obj;
        }
        this.f24343r = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection collection) {
        m9.t.e(collection, "elements");
        d.f24319p.c(i10, size());
        if (collection.isEmpty()) {
            return false;
        }
        if (i10 == size()) {
            return addAll(collection);
        }
        x();
        r(size() + collection.size());
        int iW = w(this.f24341p + size());
        int iW2 = w(this.f24341p + i10);
        int size = collection.size();
        if (i10 < ((size() + 1) >> 1)) {
            int i11 = this.f24341p;
            int length = i11 - size;
            if (iW2 < i11) {
                Object[] objArr = this.f24342q;
                q.k(objArr, objArr, length, i11, objArr.length);
                if (size >= iW2) {
                    Object[] objArr2 = this.f24342q;
                    q.k(objArr2, objArr2, objArr2.length - size, 0, iW2);
                } else {
                    Object[] objArr3 = this.f24342q;
                    q.k(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.f24342q;
                    q.k(objArr4, objArr4, 0, size, iW2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.f24342q;
                q.k(objArr5, objArr5, length, i11, iW2);
            } else {
                Object[] objArr6 = this.f24342q;
                length += objArr6.length;
                int i12 = iW2 - i11;
                int length2 = objArr6.length - length;
                if (length2 >= i12) {
                    q.k(objArr6, objArr6, length, i11, iW2);
                } else {
                    q.k(objArr6, objArr6, length, i11, i11 + length2);
                    Object[] objArr7 = this.f24342q;
                    q.k(objArr7, objArr7, 0, this.f24341p + length2, iW2);
                }
            }
            this.f24341p = length;
            j(u(iW2 - size), collection);
        } else {
            int i13 = iW2 + size;
            if (iW2 < iW) {
                int i14 = size + iW;
                Object[] objArr8 = this.f24342q;
                if (i14 <= objArr8.length) {
                    q.k(objArr8, objArr8, i13, iW2, iW);
                } else if (i13 >= objArr8.length) {
                    q.k(objArr8, objArr8, i13 - objArr8.length, iW2, iW);
                } else {
                    int length3 = iW - (i14 - objArr8.length);
                    q.k(objArr8, objArr8, 0, length3, iW);
                    Object[] objArr9 = this.f24342q;
                    q.k(objArr9, objArr9, i13, iW2, length3);
                }
            } else {
                Object[] objArr10 = this.f24342q;
                q.k(objArr10, objArr10, size, 0, iW);
                Object[] objArr11 = this.f24342q;
                if (i13 >= objArr11.length) {
                    q.k(objArr11, objArr11, i13 - objArr11.length, iW2, objArr11.length);
                } else {
                    q.k(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.f24342q;
                    q.k(objArr12, objArr12, i13, iW2, objArr12.length - size);
                }
            }
            j(iW2, collection);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
