package kc;

import java.util.Iterator;
import java.util.NoSuchElementException;
import y8.n0;
import y8.x;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class i extends j implements Iterator, c9.e, n9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f13463p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Object f13464q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Iterator f13465r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private c9.e f13466s;

    private final Throwable d() {
        int i10 = this.f13463p;
        if (i10 == 4) {
            return new NoSuchElementException();
        }
        if (i10 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f13463p);
    }

    private final Object e() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    @Override // kc.j
    public Object c(Object obj, c9.e eVar) {
        this.f13464q = obj;
        this.f13463p = 3;
        this.f13466s = eVar;
        Object objF = d9.b.f();
        if (objF == d9.b.f()) {
            e9.h.c(eVar);
        }
        return objF == d9.b.f() ? objF : n0.f23721a;
    }

    @Override // c9.e
    public c9.i getContext() {
        return c9.j.f7120p;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        while (true) {
            int i10 = this.f13463p;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2 || i10 == 3) {
                        return true;
                    }
                    if (i10 == 4) {
                        return false;
                    }
                    throw (RuntimeException) d();
                }
                Iterator it = this.f13465r;
                m9.t.b(it);
                if (it.hasNext()) {
                    this.f13463p = 2;
                    return true;
                }
                this.f13465r = null;
            }
            this.f13463p = 5;
            c9.e eVar = this.f13466s;
            m9.t.b(eVar);
            this.f13466s = null;
            eVar.o(x.b(n0.f23721a));
        }
    }

    public final void j(c9.e eVar) {
        this.f13466s = eVar;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i10 = this.f13463p;
        if (i10 == 0 || i10 == 1) {
            return e();
        }
        if (i10 == 2) {
            this.f13463p = 1;
            Iterator it = this.f13465r;
            m9.t.b(it);
            return it.next();
        }
        if (i10 != 3) {
            throw (RuntimeException) d();
        }
        this.f13463p = 0;
        Object obj = this.f13464q;
        this.f13464q = null;
        return obj;
    }

    @Override // c9.e
    public void o(Object obj) {
        y.b(obj);
        this.f13463p = 4;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
