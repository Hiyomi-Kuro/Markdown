package a9;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final d f826p;

    public e(d dVar) {
        t.e(dVar, "backing");
        this.f826p = dVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        t.e(collection, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f826p.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        t.e(collection, "elements");
        return this.f826p.s(collection);
    }

    @Override // z8.j
    public int e() {
        return this.f826p.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f826p.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return this.f826p.x();
    }

    @Override // a9.a
    public boolean j(Map.Entry entry) {
        t.e(entry, "element");
        return this.f826p.t(entry);
    }

    @Override // a9.a
    public boolean m(Map.Entry entry) {
        t.e(entry, "element");
        return this.f826p.N(entry);
    }


    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public boolean add(Map.Entry entry) {
        t.e(entry, "element");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        t.e(collection, "elements");
        this.f826p.p();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        t.e(collection, "elements");
        this.f826p.p();
        return super.retainAll(collection);
    }
}
