package c1;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class l extends z8.g implements Collection, n9.b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final f f6966p;

    public l(f fVar) {
        this.f6966p = fVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.f6966p.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.f6966p.containsValue(obj);
    }

    @Override // z8.g
    public int e() {
        return this.f6966p.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new m(this.f6966p);
    }
}
