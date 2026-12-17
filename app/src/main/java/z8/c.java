package z8;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c implements Iterator, n9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f24317p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Object f24318q;

    private final boolean f() {
        this.f24317p = 3;
        c();
        return this.f24317p == 1;
    }

    protected abstract void c();

    protected final void d() {
        this.f24317p = 2;
    }

    protected final void e(Object obj) {
        this.f24318q = obj;
        this.f24317p = 1;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i10 = this.f24317p;
        if (i10 == 0) {
            return f();
        }
        if (i10 == 1) {
            return true;
        }
        if (i10 == 2) {
            return false;
        }
        throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
    }

    @Override // java.util.Iterator
    public Object next() {
        int i10 = this.f24317p;
        if (i10 == 1) {
            this.f24317p = 0;
            return this.f24318q;
        }
        if (i10 == 2 || !f()) {
            throw new NoSuchElementException();
        }
        this.f24317p = 0;
        return this.f24318q;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
