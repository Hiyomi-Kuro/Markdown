package z0;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import m9.j;
import m9.t;
import y8.k;
import z8.n;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements RandomAccess {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f24248s = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Object[] f24249p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private List f24250q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f24251r;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a implements List, n9.c {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final c f24252p;

        public a(c cVar) {
            this.f24252p = cVar;
        }

        @Override // java.util.List, java.util.Collection
        public boolean add(Object obj) {
            return this.f24252p.b(obj);
        }

        @Override // java.util.List
        public boolean addAll(int i10, Collection collection) {
            return this.f24252p.e(i10, collection);
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            this.f24252p.k();
        }

        @Override // java.util.List, java.util.Collection
        public boolean contains(Object obj) {
            return this.f24252p.l(obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(Collection collection) {
            return this.f24252p.m(collection);
        }

        public int e() {
            return this.f24252p.n();
        }

        @Override // java.util.List
        public Object get(int i10) {
            d.a(this, i10);
            return this.f24252p.f24249p[i10];
        }

        public Object h(int i10) {
            d.a(this, i10);
            return this.f24252p.t(i10);
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            return this.f24252p.o(obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return this.f24252p.n() == 0;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new C0413c(this, 0);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            return this.f24252p.q(obj);
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            return new C0413c(this, 0);
        }

        @Override // java.util.List
        public final /* bridge */ Object remove(int i10) {
            return h(i10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(Collection collection) {
            return this.f24252p.s(collection);
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(Collection collection) {
            return this.f24252p.w(collection);
        }

        @Override // java.util.List
        public Object set(int i10, Object obj) {
            d.a(this, i10);
            return this.f24252p.x(i10, obj);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return e();
        }

        @Override // java.util.List
        public List subList(int i10, int i11) {
            d.b(this, i10, i11);
            return new b(this, i10, i11);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return j.a(this);
        }

        @Override // java.util.List
        public void add(int i10, Object obj) {
            this.f24252p.a(i10, obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(Collection collection) {
            return this.f24252p.i(collection);
        }

        @Override // java.util.List
        public ListIterator listIterator(int i10) {
            return new C0413c(this, i10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            return this.f24252p.r(obj);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            return j.b(this, objArr);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class b implements List, n9.c {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final List f24253p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f24254q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f24255r;

        public b(List list, int i10, int i11) {
            this.f24253p = list;
            this.f24254q = i10;
            this.f24255r = i11;
        }

        @Override // java.util.List, java.util.Collection
        public boolean add(Object obj) {
            List list = this.f24253p;
            int i10 = this.f24255r;
            this.f24255r = i10 + 1;
            list.add(i10, obj);
            return true;
        }

        @Override // java.util.List
        public boolean addAll(int i10, Collection collection) {
            this.f24253p.addAll(i10 + this.f24254q, collection);
            int size = collection.size();
            this.f24255r += size;
            return size > 0;
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            int i10 = this.f24255r - 1;
            int i11 = this.f24254q;
            if (i11 <= i10) {
                while (true) {
                    this.f24253p.remove(i10);
                    if (i10 == i11) {
                        break;
                    } else {
                        i10--;
                    }
                }
            }
            this.f24255r = this.f24254q;
        }

        @Override // java.util.List, java.util.Collection
        public boolean contains(Object obj) {
            int i10 = this.f24255r;
            for (int i11 = this.f24254q; i11 < i10; i11++) {
                if (t.a(this.f24253p.get(i11), obj)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(Collection collection) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        public int e() {
            return this.f24255r - this.f24254q;
        }

        @Override // java.util.List
        public Object get(int i10) {
            d.a(this, i10);
            return this.f24253p.get(i10 + this.f24254q);
        }

        public Object h(int i10) {
            d.a(this, i10);
            Object objRemove = this.f24253p.remove(i10 + this.f24254q);
            this.f24255r--;
            return objRemove;
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            int i10 = this.f24255r;
            for (int i11 = this.f24254q; i11 < i10; i11++) {
                if (t.a(this.f24253p.get(i11), obj)) {
                    return i11 - this.f24254q;
                }
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return this.f24255r == this.f24254q;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new C0413c(this, 0);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            int i10 = this.f24255r - 1;
            int i11 = this.f24254q;
            if (i11 > i10) {
                return -1;
            }
            while (!t.a(this.f24253p.get(i10), obj)) {
                if (i10 == i11) {
                    return -1;
                }
                i10--;
            }
            return i10 - this.f24254q;
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            return new C0413c(this, 0);
        }

        @Override // java.util.List
        public final /* bridge */ Object remove(int i10) {
            return h(i10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(Collection collection) {
            int i10 = this.f24255r;
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                remove(it.next());
            }
            return i10 != this.f24255r;
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(Collection collection) {
            int i10 = this.f24255r;
            int i11 = i10 - 1;
            int i12 = this.f24254q;
            if (i12 <= i11) {
                while (true) {
                    if (!collection.contains(this.f24253p.get(i11))) {
                        this.f24253p.remove(i11);
                        this.f24255r--;
                    }
                    if (i11 == i12) {
                        break;
                    }
                    i11--;
                }
            }
            return i10 != this.f24255r;
        }

        @Override // java.util.List
        public Object set(int i10, Object obj) {
            d.a(this, i10);
            return this.f24253p.set(i10 + this.f24254q, obj);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return e();
        }

        @Override // java.util.List
        public List subList(int i10, int i11) {
            d.b(this, i10, i11);
            return new b(this, i10, i11);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return j.a(this);
        }

        @Override // java.util.List
        public void add(int i10, Object obj) {
            this.f24253p.add(i10 + this.f24254q, obj);
            this.f24255r++;
        }

        @Override // java.util.List
        public ListIterator listIterator(int i10) {
            return new C0413c(this, i10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            int i10 = this.f24255r;
            for (int i11 = this.f24254q; i11 < i10; i11++) {
                if (t.a(this.f24253p.get(i11), obj)) {
                    this.f24253p.remove(i11);
                    this.f24255r--;
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            return j.b(this, objArr);
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(Collection collection) {
            this.f24253p.addAll(this.f24255r, collection);
            int size = collection.size();
            this.f24255r += size;
            return size > 0;
        }
    }

    /* JADX INFO: renamed from: z0.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class C0413c implements ListIterator, n9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final List f24256p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f24257q;

        public C0413c(List list, int i10) {
            this.f24256p = list;
            this.f24257q = i10;
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            this.f24256p.add(this.f24257q, obj);
            this.f24257q++;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f24257q < this.f24256p.size();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f24257q > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            List list = this.f24256p;
            int i10 = this.f24257q;
            this.f24257q = i10 + 1;
            return list.get(i10);
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f24257q;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            int i10 = this.f24257q - 1;
            this.f24257q = i10;
            return this.f24256p.get(i10);
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f24257q - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            int i10 = this.f24257q - 1;
            this.f24257q = i10;
            this.f24256p.remove(i10);
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            this.f24256p.set(this.f24257q, obj);
        }
    }

    public c(Object[] objArr, int i10) {
        this.f24249p = objArr;
        this.f24251r = i10;
    }

    public final Void A(String str) {
        throw new NoSuchElementException(str);
    }

    public final void a(int i10, Object obj) {
        int i11 = this.f24251r + 1;
        if (this.f24249p.length < i11) {
            v(i11);
        }
        Object[] objArr = this.f24249p;
        int i12 = this.f24251r;
        if (i10 != i12) {
            System.arraycopy(objArr, i10, objArr, i10 + 1, i12 - i10);
        }
        objArr[i10] = obj;
        this.f24251r++;
    }

    public final boolean b(Object obj) {
        int i10 = this.f24251r + 1;
        if (this.f24249p.length < i10) {
            v(i10);
        }
        Object[] objArr = this.f24249p;
        int i11 = this.f24251r;
        objArr[i11] = obj;
        this.f24251r = i11 + 1;
        return true;
    }

    public final boolean e(int i10, Collection collection) {
        int i11 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        int size = collection.size();
        int i12 = this.f24251r + size;
        if (this.f24249p.length < i12) {
            v(i12);
        }
        Object[] objArr = this.f24249p;
        int i13 = this.f24251r;
        if (i10 != i13) {
            System.arraycopy(objArr, i10, objArr, i10 + size, i13 - i10);
        }
        for (Object obj : collection) {
            int i14 = i11 + 1;
            if (i11 < 0) {
                u.v();
            }
            objArr[i11 + i10] = obj;
            i11 = i14;
        }
        this.f24251r += size;
        return true;
    }

    public final boolean g(int i10, List list) {
        if (list.isEmpty()) {
            return false;
        }
        int size = list.size();
        int i11 = this.f24251r + size;
        if (this.f24249p.length < i11) {
            v(i11);
        }
        Object[] objArr = this.f24249p;
        int i12 = this.f24251r;
        if (i10 != i12) {
            System.arraycopy(objArr, i10, objArr, i10 + size, i12 - i10);
        }
        int size2 = list.size();
        for (int i13 = 0; i13 < size2; i13++) {
            objArr[i10 + i13] = list.get(i13);
        }
        this.f24251r += size;
        return true;
    }

    public final boolean h(int i10, c cVar) {
        int i11 = cVar.f24251r;
        if (i11 == 0) {
            return false;
        }
        int i12 = this.f24251r + i11;
        if (this.f24249p.length < i12) {
            v(i12);
        }
        Object[] objArr = this.f24249p;
        int i13 = this.f24251r;
        if (i10 != i13) {
            System.arraycopy(objArr, i10, objArr, i10 + i11, i13 - i10);
        }
        System.arraycopy(cVar.f24249p, 0, objArr, i10, i11);
        this.f24251r += i11;
        return true;
    }

    public final boolean i(Collection collection) {
        return e(this.f24251r, collection);
    }

    public final List j() {
        List list = this.f24250q;
        if (list != null) {
            return list;
        }
        a aVar = new a(this);
        this.f24250q = aVar;
        return aVar;
    }

    public final void k() {
        Object[] objArr = this.f24249p;
        int i10 = this.f24251r;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f24251r = 0;
    }

    public final boolean l(Object obj) {
        int iN = n() - 1;
        if (iN >= 0) {
            for (int i10 = 0; !t.a(this.f24249p[i10], obj); i10++) {
                if (i10 != iN) {
                }
            }
            return true;
        }
        return false;
    }

    public final boolean m(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!l(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final int n() {
        return this.f24251r;
    }

    public final int o(Object obj) {
        Object[] objArr = this.f24249p;
        int i10 = this.f24251r;
        for (int i11 = 0; i11 < i10; i11++) {
            if (t.a(obj, objArr[i11])) {
                return i11;
            }
        }
        return -1;
    }

    public final Object p() {
        if (n() != 0) {
            return this.f24249p[n() - 1];
        }
        A("MutableVector is empty.");
        throw new k();
    }

    public final int q(Object obj) {
        Object[] objArr = this.f24249p;
        for (int i10 = this.f24251r - 1; i10 >= 0; i10--) {
            if (t.a(obj, objArr[i10])) {
                return i10;
            }
        }
        return -1;
    }

    public final boolean r(Object obj) {
        int iO = o(obj);
        if (iO < 0) {
            return false;
        }
        t(iO);
        return true;
    }

    public final boolean s(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int i10 = this.f24251r;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            r(it.next());
        }
        return i10 != this.f24251r;
    }

    public final Object t(int i10) {
        Object[] objArr = this.f24249p;
        Object obj = objArr[i10];
        if (i10 != n() - 1) {
            int i11 = i10 + 1;
            System.arraycopy(objArr, i11, objArr, i10, this.f24251r - i11);
        }
        int i12 = this.f24251r - 1;
        this.f24251r = i12;
        objArr[i12] = null;
        return obj;
    }

    public final void u(int i10, int i11) {
        if (i11 > i10) {
            int i12 = this.f24251r;
            if (i11 < i12) {
                Object[] objArr = this.f24249p;
                System.arraycopy(objArr, i11, objArr, i10, i12 - i11);
            }
            int i13 = this.f24251r - (i11 - i10);
            int iN = n() - 1;
            if (i13 <= iN) {
                int i14 = i13;
                while (true) {
                    this.f24249p[i14] = null;
                    if (i14 == iN) {
                        break;
                    } else {
                        i14++;
                    }
                }
            }
            this.f24251r = i13;
        }
    }

    public final void v(int i10) {
        Object[] objArr = this.f24249p;
        int length = objArr.length;
        Object[] objArr2 = new Object[Math.max(i10, length * 2)];
        System.arraycopy(objArr, 0, objArr2, 0, length);
        this.f24249p = objArr2;
    }

    public final boolean w(Collection collection) {
        int i10 = this.f24251r;
        for (int iN = n() - 1; -1 < iN; iN--) {
            if (!collection.contains(this.f24249p[iN])) {
                t(iN);
            }
        }
        return i10 != this.f24251r;
    }

    public final Object x(int i10, Object obj) {
        Object[] objArr = this.f24249p;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        return obj2;
    }

    public final void y(int i10) {
        this.f24251r = i10;
    }

    public final void z(Comparator comparator) {
        n.D(this.f24249p, comparator, 0, this.f24251r);
    }
}
