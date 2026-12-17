package h1;

import java.util.ConcurrentModificationException;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class j0 implements ListIterator, n9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final b0 f11404p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f11405q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f11406r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f11407s;

    public j0(b0 b0Var, int i10) {
        this.f11404p = b0Var;
        this.f11405q = i10 - 1;
        this.f11407s = c0.h(b0Var);
    }

    private final void c() {
        if (c0.h(this.f11404p) != this.f11407s) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        c();
        this.f11404p.add(this.f11405q + 1, obj);
        this.f11406r = -1;
        this.f11405q++;
        this.f11407s = c0.h(this.f11404p);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.f11405q < this.f11404p.size() - 1;
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.f11405q >= 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        c();
        int i10 = this.f11405q + 1;
        this.f11406r = i10;
        c0.m(i10, this.f11404p.size());
        Object obj = this.f11404p.get(i10);
        this.f11405q = i10;
        return obj;
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.f11405q + 1;
    }

    @Override // java.util.ListIterator
    public Object previous() {
        c();
        c0.m(this.f11405q, this.f11404p.size());
        int i10 = this.f11405q;
        this.f11406r = i10;
        Object obj = this.f11404p.get(i10);
        this.f11405q--;
        return obj;
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.f11405q;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        c();
        this.f11404p.remove(this.f11406r);
        this.f11405q--;
        this.f11406r = -1;
        this.f11407s = c0.h(this.f11404p);
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        c();
        int i10 = this.f11406r;
        if (i10 < 0) {
            c0.i();
            throw new y8.k();
        }
        this.f11404p.set(i10, obj);
        this.f11407s = c0.h(this.f11404p);
    }
}
