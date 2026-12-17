package m9;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class b implements Iterator, n9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Object[] f14396p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f14397q;

    public b(Object[] objArr) {
        t.e(objArr, "array");
        this.f14396p = objArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f14397q < this.f14396p.length;
    }

    @Override // java.util.Iterator
    public Object next() {
        try {
            Object[] objArr = this.f14396p;
            int i10 = this.f14397q;
            this.f14397q = i10 + 1;
            return objArr[i10];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f14397q--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
