package p;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h implements Iterator, n9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f15293p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f15294q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f15295r;

    public h(int i10) {
        this.f15293p = i10;
    }

    protected abstract Object c(int i10);

    protected abstract void d(int i10);

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f15294q < this.f15293p;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objC = c(this.f15294q);
        this.f15294q++;
        this.f15295r = true;
        return objC;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.f15295r) {
            q.d.b("Call next() before removing an element.");
        }
        int i10 = this.f15294q - 1;
        this.f15294q = i10;
        d(i10);
        this.f15293p--;
        this.f15295r = false;
    }
}
