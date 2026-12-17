package y8;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e0 implements Collection, n9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final byte[] f23689p;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a implements Iterator, n9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final byte[] f23690p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f23691q;

        public a(byte[] bArr) {
            m9.t.e(bArr, "array");
            this.f23690p = bArr;
        }

        public byte c() {
            int i10 = this.f23691q;
            byte[] bArr = this.f23690p;
            if (i10 >= bArr.length) {
                throw new NoSuchElementException(String.valueOf(this.f23691q));
            }
            this.f23691q = i10 + 1;
            return d0.f(bArr[i10]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f23691q < this.f23690p.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return d0.a(c());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private /* synthetic */ e0(byte[] bArr) {
        this.f23689p = bArr;
    }

    public static String A(byte[] bArr) {
        return "UByteArray(storage=" + Arrays.toString(bArr) + ')';
    }

    public static final /* synthetic */ e0 e(byte[] bArr) {
        return new e0(bArr);
    }

    public static byte[] h(int i10) {
        return j(new byte[i10]);
    }

    public static byte[] j(byte[] bArr) {
        m9.t.e(bArr, "storage");
        return bArr;
    }

    public static boolean p(byte[] bArr, byte b10) {
        return z8.n.H(bArr, b10);
    }

    public static boolean r(byte[] bArr, Collection collection) {
        m9.t.e(collection, "elements");
        Collection collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        for (Object obj : collection2) {
            if (!(obj instanceof d0) || !z8.n.H(bArr, ((d0) obj).l())) {
                return false;
            }
        }
        return true;
    }

    public static boolean s(byte[] bArr, Object obj) {
        return (obj instanceof e0) && m9.t.a(bArr, ((e0) obj).B());
    }

    public static final byte t(byte[] bArr, int i10) {
        return d0.f(bArr[i10]);
    }

    public static int v(byte[] bArr) {
        return bArr.length;
    }

    public static int w(byte[] bArr) {
        return Arrays.hashCode(bArr);
    }

    public static boolean x(byte[] bArr) {
        return bArr.length == 0;
    }

    public static Iterator y(byte[] bArr) {
        return new a(bArr);
    }

    public static final void z(byte[] bArr, int i10, byte b10) {
        bArr[i10] = b10;
    }

    public final /* synthetic */ byte[] B() {
        return this.f23689p;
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
        if (obj instanceof d0) {
            return m(((d0) obj).l());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        m9.t.e(collection, "elements");
        return r(this.f23689p, collection);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return s(this.f23689p, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return w(this.f23689p);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return x(this.f23689p);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return y(this.f23689p);
    }

    public boolean m(byte b10) {
        return p(this.f23689p, b10);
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
        return A(this.f23689p);
    }

    @Override // java.util.Collection
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public int size() {
        return v(this.f23689p);
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] objArr) {
        m9.t.e(objArr, "array");
        return m9.j.b(this, objArr);
    }
}
