package p;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends t0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f15318c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a implements ListIterator, n9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final List f15319p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f15320q;

        public a(List list, int i10) {
            m9.t.e(list, "list");
            this.f15319p = list;
            this.f15320q = i10 - 1;
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            List list = this.f15319p;
            int i10 = this.f15320q + 1;
            this.f15320q = i10;
            list.add(i10, obj);
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f15320q < this.f15319p.size() - 1;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f15320q >= 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            List list = this.f15319p;
            int i10 = this.f15320q + 1;
            this.f15320q = i10;
            return list.get(i10);
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f15320q + 1;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            List list = this.f15319p;
            int i10 = this.f15320q;
            this.f15320q = i10 - 1;
            return list.get(i10);
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f15320q;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            this.f15319p.remove(this.f15320q);
            this.f15320q--;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            this.f15319p.set(this.f15320q, obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class b implements List, n9.c {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final l0 f15321p;

        public b(l0 l0Var) {
            m9.t.e(l0Var, "objectList");
            this.f15321p = l0Var;
        }

        @Override // java.util.List, java.util.Collection
        public boolean add(Object obj) {
            return this.f15321p.n(obj);
        }

        @Override // java.util.List
        public boolean addAll(int i10, Collection collection) {
            m9.t.e(collection, "elements");
            return this.f15321p.o(i10, collection);
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            this.f15321p.u();
        }

        @Override // java.util.List, java.util.Collection
        public boolean contains(Object obj) {
            return this.f15321p.a(obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(Collection collection) {
            m9.t.e(collection, "elements");
            return this.f15321p.b(collection);
        }

        public int e() {
            return this.f15321p.e();
        }

        @Override // java.util.List
        public Object get(int i10) {
            u0.d(this, i10);
            return this.f15321p.d(i10);
        }

        public Object h(int i10) {
            u0.d(this, i10);
            return this.f15321p.B(i10);
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            return this.f15321p.f(obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return this.f15321p.g();
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new a(this, 0);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            return this.f15321p.k(obj);
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            return new a(this, 0);
        }

        @Override // java.util.List
        public final /* bridge */ Object remove(int i10) {
            return h(i10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(Collection collection) {
            m9.t.e(collection, "elements");
            return this.f15321p.A(collection);
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(Collection collection) {
            m9.t.e(collection, "elements");
            return this.f15321p.E(collection);
        }

        @Override // java.util.List
        public Object set(int i10, Object obj) {
            u0.d(this, i10);
            return this.f15321p.F(i10, obj);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return e();
        }

        @Override // java.util.List
        public List subList(int i10, int i11) {
            u0.e(this, i10, i11);
            return new c(this, i10, i11);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return m9.j.a(this);
        }

        @Override // java.util.List
        public void add(int i10, Object obj) {
            this.f15321p.m(i10, obj);
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(Collection collection) {
            m9.t.e(collection, "elements");
            return this.f15321p.p(collection);
        }

        @Override // java.util.List
        public ListIterator listIterator(int i10) {
            return new a(this, i10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            return this.f15321p.z(obj);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            m9.t.e(objArr, "array");
            return m9.j.b(this, objArr);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class c implements List, n9.c {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final List f15322p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f15323q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f15324r;

        public c(List list, int i10, int i11) {
            m9.t.e(list, "list");
            this.f15322p = list;
            this.f15323q = i10;
            this.f15324r = i11;
        }

        @Override // java.util.List, java.util.Collection
        public boolean add(Object obj) {
            List list = this.f15322p;
            int i10 = this.f15324r;
            this.f15324r = i10 + 1;
            list.add(i10, obj);
            return true;
        }

        @Override // java.util.List
        public boolean addAll(int i10, Collection collection) {
            m9.t.e(collection, "elements");
            this.f15322p.addAll(i10 + this.f15323q, collection);
            this.f15324r += collection.size();
            return collection.size() > 0;
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            int i10 = this.f15324r - 1;
            int i11 = this.f15323q;
            if (i11 <= i10) {
                while (true) {
                    this.f15322p.remove(i10);
                    if (i10 == i11) {
                        break;
                    } else {
                        i10--;
                    }
                }
            }
            this.f15324r = this.f15323q;
        }

        @Override // java.util.List, java.util.Collection
        public boolean contains(Object obj) {
            int i10 = this.f15324r;
            for (int i11 = this.f15323q; i11 < i10; i11++) {
                if (m9.t.a(this.f15322p.get(i11), obj)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(Collection collection) {
            m9.t.e(collection, "elements");
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        public int e() {
            return this.f15324r - this.f15323q;
        }

        @Override // java.util.List
        public Object get(int i10) {
            u0.d(this, i10);
            return this.f15322p.get(i10 + this.f15323q);
        }

        public Object h(int i10) {
            u0.d(this, i10);
            Object objRemove = this.f15322p.remove(i10 + this.f15323q);
            this.f15324r--;
            return objRemove;
        }

        @Override // java.util.List
        public int indexOf(Object obj) {
            int i10 = this.f15324r;
            for (int i11 = this.f15323q; i11 < i10; i11++) {
                if (m9.t.a(this.f15322p.get(i11), obj)) {
                    return i11 - this.f15323q;
                }
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return this.f15324r == this.f15323q;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return new a(this, 0);
        }

        @Override // java.util.List
        public int lastIndexOf(Object obj) {
            int i10 = this.f15324r - 1;
            int i11 = this.f15323q;
            if (i11 > i10) {
                return -1;
            }
            while (!m9.t.a(this.f15322p.get(i10), obj)) {
                if (i10 == i11) {
                    return -1;
                }
                i10--;
            }
            return i10 - this.f15323q;
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            return new a(this, 0);
        }

        @Override // java.util.List
        public final /* bridge */ Object remove(int i10) {
            return h(i10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(Collection collection) {
            m9.t.e(collection, "elements");
            int i10 = this.f15324r;
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                remove(it.next());
            }
            return i10 != this.f15324r;
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(Collection collection) {
            m9.t.e(collection, "elements");
            int i10 = this.f15324r;
            int i11 = i10 - 1;
            int i12 = this.f15323q;
            if (i12 <= i11) {
                while (true) {
                    if (!collection.contains(this.f15322p.get(i11))) {
                        this.f15322p.remove(i11);
                        this.f15324r--;
                    }
                    if (i11 == i12) {
                        break;
                    }
                    i11--;
                }
            }
            return i10 != this.f15324r;
        }

        @Override // java.util.List
        public Object set(int i10, Object obj) {
            u0.d(this, i10);
            return this.f15322p.set(i10 + this.f15323q, obj);
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return e();
        }

        @Override // java.util.List
        public List subList(int i10, int i11) {
            u0.e(this, i10, i11);
            return new c(this, i10, i11);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return m9.j.a(this);
        }

        @Override // java.util.List
        public void add(int i10, Object obj) {
            this.f15322p.add(i10 + this.f15323q, obj);
            this.f15324r++;
        }

        @Override // java.util.List
        public ListIterator listIterator(int i10) {
            return new a(this, i10);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            int i10 = this.f15324r;
            for (int i11 = this.f15323q; i11 < i10; i11++) {
                if (m9.t.a(this.f15322p.get(i11), obj)) {
                    this.f15322p.remove(i11);
                    this.f15324r--;
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            m9.t.e(objArr, "array");
            return m9.j.b(this, objArr);
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(Collection collection) {
            m9.t.e(collection, "elements");
            this.f15322p.addAll(this.f15324r, collection);
            this.f15324r += collection.size();
            return collection.size() > 0;
        }
    }

    public l0(int i10) {
        super(i10, null);
    }

    private final void G(int i10) {
        q.d.c("Index " + i10 + " must be in 0.." + this.f15389b);
    }

    public final boolean A(Iterable iterable) {
        m9.t.e(iterable, "elements");
        int i10 = this.f15389b;
        v(iterable);
        return i10 != this.f15389b;
    }

    public final Object B(int i10) {
        if (i10 < 0 || i10 >= this.f15389b) {
            l(i10);
        }
        Object[] objArr = this.f15388a;
        Object obj = objArr[i10];
        int i11 = this.f15389b;
        if (i10 != i11 - 1) {
            z8.n.k(objArr, objArr, i10, i10 + 1, i11);
        }
        int i12 = this.f15389b - 1;
        this.f15389b = i12;
        objArr[i12] = null;
        return obj;
    }

    public final void C(int i10, int i11) {
        int i12;
        if (i10 < 0 || i10 > (i12 = this.f15389b) || i11 < 0 || i11 > i12) {
            q.d.c("Start (" + i10 + ") and end (" + i11 + ") must be in 0.." + this.f15389b);
        }
        if (i11 < i10) {
            q.d.a("Start (" + i10 + ") is more than end (" + i11 + ')');
        }
        if (i11 != i10) {
            int i13 = this.f15389b;
            if (i11 < i13) {
                Object[] objArr = this.f15388a;
                z8.n.k(objArr, objArr, i10, i11, i13);
            }
            int i14 = this.f15389b;
            int i15 = i14 - (i11 - i10);
            z8.n.s(this.f15388a, null, i15, i14);
            this.f15389b = i15;
        }
    }

    public final void D(int i10, Object[] objArr) {
        m9.t.e(objArr, "oldContent");
        int length = objArr.length;
        this.f15388a = z8.n.k(objArr, new Object[Math.max(i10, (length * 3) / 2)], 0, 0, length);
    }

    public final boolean E(Collection collection) {
        m9.t.e(collection, "elements");
        int i10 = this.f15389b;
        Object[] objArr = this.f15388a;
        for (int i11 = i10 - 1; -1 < i11; i11--) {
            if (!collection.contains(objArr[i11])) {
                B(i11);
            }
        }
        return i10 != this.f15389b;
    }

    public final Object F(int i10, Object obj) {
        if (i10 < 0 || i10 >= this.f15389b) {
            l(i10);
        }
        Object[] objArr = this.f15388a;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        return obj2;
    }

    public final void m(int i10, Object obj) {
        if (i10 < 0 || i10 > this.f15389b) {
            G(i10);
        }
        int i11 = this.f15389b + 1;
        Object[] objArr = this.f15388a;
        if (objArr.length < i11) {
            D(i11, objArr);
        }
        Object[] objArr2 = this.f15388a;
        int i12 = this.f15389b;
        if (i10 != i12) {
            z8.n.k(objArr2, objArr2, i10 + 1, i10, i12);
        }
        objArr2[i10] = obj;
        this.f15389b++;
    }

    public final boolean n(Object obj) {
        int i10 = this.f15389b + 1;
        Object[] objArr = this.f15388a;
        if (objArr.length < i10) {
            D(i10, objArr);
        }
        Object[] objArr2 = this.f15388a;
        int i11 = this.f15389b;
        objArr2[i11] = obj;
        this.f15389b = i11 + 1;
        return true;
    }

    public final boolean o(int i10, Collection collection) {
        m9.t.e(collection, "elements");
        if (i10 < 0 || i10 > this.f15389b) {
            G(i10);
        }
        int i11 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        int size = this.f15389b + collection.size();
        Object[] objArr = this.f15388a;
        if (objArr.length < size) {
            D(size, objArr);
        }
        Object[] objArr2 = this.f15388a;
        if (i10 != this.f15389b) {
            z8.n.k(objArr2, objArr2, collection.size() + i10, i10, this.f15389b);
        }
        for (Object obj : collection) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                z8.u.v();
            }
            objArr2[i11 + i10] = obj;
            i11 = i12;
        }
        this.f15389b += collection.size();
        return true;
    }

    public final boolean p(Iterable iterable) {
        m9.t.e(iterable, "elements");
        int i10 = this.f15389b;
        w(iterable);
        return i10 != this.f15389b;
    }

    public final boolean q(List list) {
        m9.t.e(list, "elements");
        int i10 = this.f15389b;
        x(list);
        return i10 != this.f15389b;
    }

    public final boolean r(t0 t0Var) {
        m9.t.e(t0Var, "elements");
        int i10 = this.f15389b;
        y(t0Var);
        return i10 != this.f15389b;
    }

    public List s() {
        return t();
    }

    public final List t() {
        b bVar = this.f15318c;
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(this);
        this.f15318c = bVar2;
        return bVar2;
    }

    public final void u() {
        z8.n.s(this.f15388a, null, 0, this.f15389b);
        this.f15389b = 0;
    }

    public final void v(Iterable iterable) {
        m9.t.e(iterable, "elements");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            z(it.next());
        }
    }

    public final void w(Iterable iterable) {
        m9.t.e(iterable, "elements");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            n(it.next());
        }
    }

    public final void x(List list) {
        m9.t.e(list, "elements");
        if (list.isEmpty()) {
            return;
        }
        int i10 = this.f15389b;
        int size = list.size() + i10;
        Object[] objArr = this.f15388a;
        if (objArr.length < size) {
            D(size, objArr);
        }
        Object[] objArr2 = this.f15388a;
        int size2 = list.size();
        for (int i11 = 0; i11 < size2; i11++) {
            objArr2[i11 + i10] = list.get(i11);
        }
        this.f15389b += list.size();
    }

    public final void y(t0 t0Var) {
        m9.t.e(t0Var, "elements");
        if (t0Var.g()) {
            return;
        }
        int i10 = this.f15389b + t0Var.f15389b;
        Object[] objArr = this.f15388a;
        if (objArr.length < i10) {
            D(i10, objArr);
        }
        z8.n.k(t0Var.f15388a, this.f15388a, this.f15389b, 0, t0Var.f15389b);
        this.f15389b += t0Var.f15389b;
    }

    public final boolean z(Object obj) {
        int iF = f(obj);
        if (iF < 0) {
            return false;
        }
        B(iF);
        return true;
    }

    public /* synthetic */ l0(int i10, int i11, m9.k kVar) {
        this((i11 & 1) != 0 ? 16 : i10);
    }
}
