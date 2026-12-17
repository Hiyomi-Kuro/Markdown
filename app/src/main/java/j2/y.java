package j2;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class y implements List, n9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private p.l0 f12638p = new p.l0(16);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private p.h0 f12639q = new p.h0(16);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f12640r = -1;


    // Restored public synthetic bridges used by sibling classes in the original bytecode.
    public static final p.h0 h(y receiver) { return receiver.f12639q; }
    public static final int j(y receiver) { return receiver.f12640r; }
    public static final p.l0 m(y receiver) { return receiver.f12638p; }
    public static final void p(y receiver, int start, int end) { receiver.C(start, end); }
    public static final void r(y receiver, int index) { receiver.f12640r = index; }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private final class b implements List, n9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final int f12645p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f12646q;

        public b(int i10, int i11) {
            this.f12645p = i10;
            this.f12646q = i11;
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ void add(int i10, Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public boolean addAll(int i10, Collection collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public /* bridge */ /* synthetic */ void addFirst(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public /* bridge */ /* synthetic */ void addLast(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof k1.n.c) {
                return e((k1.n.c) obj);
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(Collection collection) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (!contains((k1.n.c) it.next())) {
                    return false;
                }
            }
            return true;
        }

        public boolean e(k1.n.c cVar) {
            return indexOf(cVar) != -1;
        }

        @Override // java.util.List
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public k1.n.c get(int i10) {
            Object objD = y.this.f12638p.d(i10 + this.f12645p);
            m9.t.c(objD, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
            return (k1.n.c) objD;
        }

        @Override // java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof k1.n.c) {
                return m((k1.n.c) obj);
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return size() == 0;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            y yVar = y.this;
            int i10 = this.f12645p;
            return yVar.new a(i10, i10, this.f12646q);
        }

        public int j() {
            return this.f12646q - this.f12645p;
        }

        @Override // java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof k1.n.c) {
                return p((k1.n.c) obj);
            }
            return -1;
        }

        @Override // java.util.List
        public ListIterator listIterator() {
            y yVar = y.this;
            int i10 = this.f12645p;
            return yVar.new a(i10, i10, this.f12646q);
        }

        public int m(k1.n.c cVar) {
            int i10 = this.f12645p;
            int i11 = this.f12646q;
            if (i10 > i11) {
                return -1;
            }
            while (!m9.t.a(y.this.f12638p.d(i10), cVar)) {
                if (i10 == i11) {
                    return -1;
                }
                i10++;
            }
            return i10 - this.f12645p;
        }

        public int p(k1.n.c cVar) {
            int i10 = this.f12646q;
            int i11 = this.f12645p;
            if (i11 > i10) {
                return -1;
            }
            while (!m9.t.a(y.this.f12638p.d(i10), cVar)) {
                if (i10 == i11) {
                    return -1;
                }
                i10--;
            }
            return i10 - this.f12645p;
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ Object remove(int i10) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(Collection collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public /* bridge */ /* synthetic */ Object removeFirst() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public /* bridge */ /* synthetic */ Object removeLast() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public void replaceAll(UnaryOperator unaryOperator) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(Collection collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return j();
        }

        @Override // java.util.List
        public void sort(Comparator comparator) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public List subList(int i10, int i11) {
            y yVar = y.this;
            int i12 = this.f12645p;
            return yVar.new b(i10 + i12, i12 + i11);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return m9.j.a(this);
        }

        @Override // java.util.List, java.util.Collection
        public /* bridge */ /* synthetic */ boolean add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(Collection collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public ListIterator listIterator(int i10) {
            y yVar = y.this;
            int i11 = this.f12645p;
            return yVar.new a(i10 + i11, i11, this.f12646q);
        }

        @Override // java.util.List, java.util.Collection
        public boolean remove(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            return m9.j.b(this, objArr);
        }
    }

    private final void B(int i10) {
        this.f12638p.B(i10);
        this.f12639q.h(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(int i10, int i11) {
        if (i10 >= i11) {
            return;
        }
        this.f12638p.C(i10, i11);
        this.f12639q.i(i10, i11);
    }

    private final long t() {
        long jB = z.b(Float.POSITIVE_INFINITY, false, false, 4, null);
        int i10 = this.f12640r + 1;
        int iN = z8.u.n(this);
        if (i10 <= iN) {
            while (true) {
                long jB2 = s.b(this.f12639q.a(i10));
                if (s.a(jB2, jB) < 0) {
                    jB = jB2;
                }
                if ((s.c(jB) < 0.0f && s.e(jB)) || i10 == iN) {
                    break;
                }
                i10++;
            }
        }
        return jB;
    }

    public int A(k1.n.c cVar) {
        for (int iN = z8.u.n(this); -1 < iN; iN--) {
            if (m9.t.a(this.f12638p.d(iN), cVar)) {
                return iN;
            }
        }
        return -1;
    }

    public final void D(k1.n.c cVar, float f10, boolean z10, l9.a aVar) {
        if (this.f12640r == z8.u.n(this)) {
            int i10 = this.f12640r;
            C(this.f12640r + 1, size());
            this.f12640r++;
            this.f12638p.n(cVar);
            this.f12639q.d(z.a(f10, z10, false));
            aVar.b();
            this.f12640r = i10;
            if (this.f12640r + 1 == z8.u.n(this) || s.d(t())) {
                B(this.f12640r + 1);
                return;
            }
            return;
        }
        long jT = t();
        int i11 = this.f12640r;
        this.f12640r = z8.u.n(this);
        int i12 = this.f12640r;
        C(this.f12640r + 1, size());
        this.f12640r++;
        this.f12638p.n(cVar);
        this.f12639q.d(z.a(f10, z10, false));
        aVar.b();
        this.f12640r = i12;
        long jT2 = t();
        if (this.f12640r + 1 >= z8.u.n(this) || s.a(jT, jT2) <= 0) {
            C(this.f12640r + 1, size());
        } else {
            C(i11 + 1, s.d(jT2) ? this.f12640r + 2 : this.f12640r + 1);
        }
        this.f12640r = i11;
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ void add(int i10, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i10, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public /* bridge */ /* synthetic */ void addFirst(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public /* bridge */ /* synthetic */ void addLast(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f12640r = -1;
        this.f12638p.u();
        this.f12639q.f();
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof k1.n.c) {
            return s((k1.n.c) obj);
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((k1.n.c) it.next())) {
                return false;
            }
        }
        return true;
    }

    public final void e() {
        this.f12640r = size() - 1;
    }

    @Override // java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof k1.n.c) {
            return y((k1.n.c) obj);
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.f12638p.g();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new a(this, 0, 0, 0, 7, null);
    }

    @Override // java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof k1.n.c) {
            return A((k1.n.c) obj);
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return new a(this, 0, 0, 0, 7, null);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ Object remove(int i10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public /* bridge */ /* synthetic */ Object removeFirst() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public /* bridge */ /* synthetic */ Object removeLast() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean s(k1.n.c cVar) {
        return indexOf(cVar) != -1;
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ int size() {
        return v();
    }

    @Override // java.util.List
    public void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public List subList(int i10, int i11) {
        return new b(i10, i11);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return m9.j.a(this);
    }

    @Override // java.util.List
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public k1.n.c get(int i10) {
        Object objD = this.f12638p.d(i10);
        m9.t.c(objD, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (k1.n.c) objD;
    }

    public int v() {
        return this.f12638p.e();
    }

    public final boolean w() {
        long jT = t();
        return s.c(jT) < 0.0f && s.e(jT) && !s.d(jT);
    }

    public final void x(k1.n.c cVar, boolean z10, l9.a aVar) {
        if (this.f12640r == z8.u.n(this)) {
            int i10 = this.f12640r;
            C(this.f12640r + 1, size());
            this.f12640r++;
            this.f12638p.n(cVar);
            this.f12639q.d(z.a(0.0f, z10, true));
            aVar.b();
            this.f12640r = i10;
            return;
        }
        long jT = t();
        int i11 = this.f12640r;
        if (!s.d(jT)) {
            if (s.c(jT) > 0.0f) {
                int i12 = this.f12640r;
                C(this.f12640r + 1, size());
                this.f12640r++;
                this.f12638p.n(cVar);
                this.f12639q.d(z.a(0.0f, z10, true));
                aVar.b();
                this.f12640r = i12;
                return;
            }
            return;
        }
        this.f12640r = z8.u.n(this);
        int i13 = this.f12640r;
        C(this.f12640r + 1, size());
        this.f12640r++;
        this.f12638p.n(cVar);
        this.f12639q.d(z.a(0.0f, z10, true));
        aVar.b();
        this.f12640r = i13;
        if (s.c(t()) < 0.0f) {
            C(i11 + 1, this.f12640r + 1);
        }
        this.f12640r = i11;
    }

    public int y(k1.n.c cVar) {
        int iN = z8.u.n(this);
        if (iN < 0) {
            return -1;
        }
        int i10 = 0;
        while (!m9.t.a(this.f12638p.d(i10), cVar)) {
            if (i10 == iN) {
                return -1;
            }
            i10++;
        }
        return i10;
    }

    public final boolean z(float f10, boolean z10) {
        if (this.f12640r == z8.u.n(this)) {
            return true;
        }
        return s.a(t(), z.b(f10, z10, false, 4, null)) > 0;
    }

    @Override // java.util.List, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public ListIterator listIterator(int i10) {
        return new a(this, i10, 0, 0, 6, null);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        return m9.j.b(this, objArr);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private final class a implements ListIterator, n9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f12641p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f12642q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final int f12643r;

        public a(int i10, int i11, int i12) {
            this.f12641p = i10;
            this.f12642q = i11;
            this.f12643r = i12;
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public k1.n.c next() {
            p.l0 l0Var = y.this.f12638p;
            int i10 = this.f12641p;
            this.f12641p = i10 + 1;
            Object objD = l0Var.d(i10);
            m9.t.c(objD, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
            return (k1.n.c) objD;
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public k1.n.c previous() {
            p.l0 l0Var = y.this.f12638p;
            int i10 = this.f12641p - 1;
            this.f12641p = i10;
            Object objD = l0Var.d(i10);
            m9.t.c(objD, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
            return (k1.n.c) objD;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f12641p < this.f12643r;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f12641p > this.f12642q;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f12641p - this.f12642q;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return (this.f12641p - this.f12642q) - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void set(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public /* synthetic */ a(y yVar, int i10, int i11, int i12, int i13, m9.k kVar) {
            this((i13 & 1) != 0 ? 0 : i10, (i13 & 2) != 0 ? 0 : i11, (i13 & 4) != 0 ? yVar.size() : i12);
        }
    }
}
