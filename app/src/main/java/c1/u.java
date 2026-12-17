package c1;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u implements Iterator, n9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Object[] f6979p = t.f6970e.a().p();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f6980q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f6981r;

    public final Object c() {
        e1.a.a(h());
        return this.f6979p[this.f6981r];
    }

    public final t d() {
        e1.a.a(j());
        Object obj = this.f6979p[this.f6981r];
        m9.t.c(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        return (t) obj;
    }

    protected final Object[] e() {
        return this.f6979p;
    }

    protected final int f() {
        return this.f6981r;
    }

    public final boolean h() {
        return this.f6981r < this.f6980q;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return h();
    }

    public final boolean j() {
        e1.a.a(this.f6981r >= this.f6980q);
        return this.f6981r < this.f6979p.length;
    }

    public final void k() {
        e1.a.a(h());
        this.f6981r += 2;
    }

    public final void m() {
        e1.a.a(j());
        this.f6981r++;
    }

    public final void n(Object[] objArr, int i10) {
        o(objArr, i10, 0);
    }

    public final void o(Object[] objArr, int i10, int i11) {
        this.f6979p = objArr;
        this.f6980q = i10;
        this.f6981r = i11;
    }

    protected final void p(int i10) {
        this.f6981r = i10;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
