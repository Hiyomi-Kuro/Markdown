package z8;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class n0 implements Iterator, n9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Iterator f24345p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f24346q;

    public n0(Iterator it) {
        m9.t.e(it, "iterator");
        this.f24345p = it;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final l0 next() {
        int i10 = this.f24346q;
        this.f24346q = i10 + 1;
        if (i10 < 0) {
            w.v();
        }
        return new l0(i10, this.f24345p.next());
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f24345p.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
