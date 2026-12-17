package y8;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class l0 implements Collection, n9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final short[] f23711p;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a implements Iterator, n9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final short[] f23712p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f23713q;

        public a(short[] sArr) {
            m9.t.e(sArr, "array");
            this.f23712p = sArr;
        }

        public short c() {
            int i10 = this.f23713q;
            short[] sArr = this.f23712p;
            if (i10 >= sArr.length) {
                throw new NoSuchElementException(String.valueOf(this.f23713q));
            }
            this.f23713q = i10 + 1;
            return k0.f(sArr[i10]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f23713q < this.f23712p.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ Object next() {
            return k0.a(c());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    private /* synthetic */ l0(short[] sArr) {
        this.f23711p = sArr;
    }

    public static String A(short[] sArr) {
        return "UShortArray(storage=" + Arrays.toString(sArr) + ')';
    }

    public static final /* synthetic */ l0 e(short[] sArr) {
        return new l0(sArr);
    }

    public static short[] h(int i10) {
        return j(new short[i10]);
    }

    public static short[] j(short[] sArr) {
        m9.t.e(sArr, "storage");
        return sArr;
    }

    public static boolean p(short[] sArr, short s10) {
        return z8.n.L(sArr, s10);
    }

    public static boolean r(short[] sArr, Collection collection) {
        m9.t.e(collection, "elements");
        Collection collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        for (Object obj : collection2) {
            if (!(obj instanceof k0) || !z8.n.L(sArr, ((k0) obj).l())) {
                return false;
            }
        }
        return true;
    }

    public static boolean s(short[] sArr, Object obj) {
        return (obj instanceof l0) && m9.t.a(sArr, ((l0) obj).B());
    }

    public static final short t(short[] sArr, int i10) {
        return k0.f(sArr[i10]);
    }

    public static int v(short[] sArr) {
        return sArr.length;
    }

    public static int w(short[] sArr) {
        return Arrays.hashCode(sArr);
    }

    public static boolean x(short[] sArr) {
        return sArr.length == 0;
    }

    public static Iterator y(short[] sArr) {
        return new a(sArr);
    }

    public static final void z(short[] sArr, int i10, short s10) {
        sArr[i10] = s10;
    }

    public final /* synthetic */ short[] B() {
        return this.f23711p;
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
        if (obj instanceof k0) {
            return m(((k0) obj).l());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        m9.t.e(collection, "elements");
        return r(this.f23711p, collection);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return s(this.f23711p, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return w(this.f23711p);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return x(this.f23711p);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return y(this.f23711p);
    }

    public boolean m(short s10) {
        return p(this.f23711p, s10);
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
        return A(this.f23711p);
    }

    @Override // java.util.Collection
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public int size() {
        return v(this.f23711p);
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] objArr) {
        m9.t.e(objArr, "array");
        return m9.j.b(this, objArr);
    }
}
