package y8;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class g0 implements Collection, n9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int[] f23699p;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a implements Iterator, n9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final int[] f23700p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f23701q;

        public a(int[] iArr) {
            m9.t.e(iArr, "array");
            this.f23700p = iArr;
        }

        public int c() {
            int i10 = this.f23701q;
            int[] iArr = this.f23700p;
            if (i10 >= iArr.length) {
                throw new NoSuchElementException(String.valueOf(this.f23701q));
            }
            this.f23701q = i10 + 1;
            return f0.f(iArr[i10]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f23701q < this.f23700p.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return f0.a(c());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private /* synthetic */ g0(int[] iArr) {
        this.f23699p = iArr;
    }

    public static String A(int[] iArr) {
        return "UIntArray(storage=" + Arrays.toString(iArr) + ')';
    }

    public static final /* synthetic */ g0 e(int[] iArr) {
        return new g0(iArr);
    }

    public static int[] h(int i10) {
        return j(new int[i10]);
    }

    public static int[] j(int[] iArr) {
        m9.t.e(iArr, "storage");
        return iArr;
    }

    public static boolean p(int[] iArr, int i10) {
        return z8.n.I(iArr, i10);
    }

    public static boolean r(int[] iArr, Collection collection) {
        m9.t.e(collection, "elements");
        Collection collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        for (Object obj : collection2) {
            if (!(obj instanceof f0) || !z8.n.I(iArr, ((f0) obj).l())) {
                return false;
            }
        }
        return true;
    }

    public static boolean s(int[] iArr, Object obj) {
        return (obj instanceof g0) && m9.t.a(iArr, ((g0) obj).B());
    }

    public static final int t(int[] iArr, int i10) {
        return f0.f(iArr[i10]);
    }

    public static int v(int[] iArr) {
        return iArr.length;
    }

    public static int w(int[] iArr) {
        return Arrays.hashCode(iArr);
    }

    public static boolean x(int[] iArr) {
        return iArr.length == 0;
    }

    public static Iterator y(int[] iArr) {
        return new a(iArr);
    }

    public static final void z(int[] iArr, int i10, int i11) {
        iArr[i10] = i11;
    }

    public final /* synthetic */ int[] B() {
        return this.f23699p;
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
        if (obj instanceof f0) {
            return m(((f0) obj).l());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        m9.t.e(collection, "elements");
        return r(this.f23699p, collection);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return s(this.f23699p, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return w(this.f23699p);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return x(this.f23699p);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return y(this.f23699p);
    }

    public boolean m(int i10) {
        return p(this.f23699p, i10);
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
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return m9.j.a(this);
    }

    public String toString() {
        return A(this.f23699p);
    }

    @Override // java.util.Collection
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public int size() {
        return v(this.f23699p);
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] objArr) {
        m9.t.e(objArr, "array");
        return m9.j.b(this, objArr);
    }
}
