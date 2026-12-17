package y8;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class i0 implements Collection, n9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long[] f23704p;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a implements Iterator, n9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final long[] f23705p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f23706q;

        public a(long[] jArr) {
            m9.t.e(jArr, "array");
            this.f23705p = jArr;
        }

        public long c() {
            int i10 = this.f23706q;
            long[] jArr = this.f23705p;
            if (i10 >= jArr.length) {
                throw new NoSuchElementException(String.valueOf(this.f23706q));
            }
            this.f23706q = i10 + 1;
            return h0.f(jArr[i10]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f23706q < this.f23705p.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return h0.a(c());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private /* synthetic */ i0(long[] jArr) {
        this.f23704p = jArr;
    }

    public static String A(long[] jArr) {
        return "ULongArray(storage=" + Arrays.toString(jArr) + ')';
    }

    public static final /* synthetic */ i0 e(long[] jArr) {
        return new i0(jArr);
    }

    public static long[] h(int i10) {
        return j(new long[i10]);
    }

    public static long[] j(long[] jArr) {
        m9.t.e(jArr, "storage");
        return jArr;
    }

    public static boolean p(long[] jArr, long j10) {
        return z8.n.J(jArr, j10);
    }

    public static boolean r(long[] jArr, Collection collection) {
        m9.t.e(collection, "elements");
        Collection collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        for (Object obj : collection2) {
            if (!(obj instanceof h0) || !z8.n.J(jArr, ((h0) obj).m())) {
                return false;
            }
        }
        return true;
    }

    public static boolean s(long[] jArr, Object obj) {
        return (obj instanceof i0) && m9.t.a(jArr, ((i0) obj).B());
    }

    public static final long t(long[] jArr, int i10) {
        return h0.f(jArr[i10]);
    }

    public static int v(long[] jArr) {
        return jArr.length;
    }

    public static int w(long[] jArr) {
        return Arrays.hashCode(jArr);
    }

    public static boolean x(long[] jArr) {
        return jArr.length == 0;
    }

    public static Iterator y(long[] jArr) {
        return new a(jArr);
    }

    public static final void z(long[] jArr, int i10, long j10) {
        jArr[i10] = j10;
    }

    public final /* synthetic */ long[] B() {
        return this.f23704p;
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
        if (obj instanceof h0) {
            return m(((h0) obj).m());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        m9.t.e(collection, "elements");
        return r(this.f23704p, collection);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return s(this.f23704p, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return w(this.f23704p);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return x(this.f23704p);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return y(this.f23704p);
    }

    public boolean m(long j10) {
        return p(this.f23704p, j10);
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
        return A(this.f23704p);
    }

    @Override // java.util.Collection
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public int size() {
        return v(this.f23704p);
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] objArr) {
        m9.t.e(objArr, "array");
        return m9.j.b(this, objArr);
    }
}
