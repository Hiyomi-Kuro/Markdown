package b1;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements ListIterator, n9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f5996p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f5997q;

    public a(int i10, int i11) {
        this.f5996p = i10;
        this.f5997q = i11;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void c() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
    }

    public final void d() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
    }

    public final int e() {
        return this.f5996p;
    }

    public final int f() {
        return this.f5997q;
    }

    public final void h(int i10) {
        this.f5996p = i10;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.f5996p < this.f5997q;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.f5996p > 0;
    }

    public final void j(int i10) {
        this.f5997q = i10;
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.f5996p;
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.f5996p - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
