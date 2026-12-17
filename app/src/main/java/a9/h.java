package a9;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import m9.k;
import m9.t;
import z8.j;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h extends j implements Set, Serializable, n9.e {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final a f829q = new a(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final h f830r = new h(d.C.e());

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final d f831p;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        private a() {
        }
    }

    public h(d dVar) {
        t.e(dVar, "backing");
        this.f831p = dVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        return this.f831p.m(obj) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        t.e(collection, "elements");
        this.f831p.p();
        return super.addAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f831p.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f831p.containsKey(obj);
    }

    @Override // z8.j
    public int e() {
        return this.f831p.size();
    }

    public final Set h() {
        this.f831p.o();
        return size() > 0 ? this : f830r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f831p.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return this.f831p.H();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        return this.f831p.Q(obj);
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        t.e(collection, "elements");
        this.f831p.p();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        t.e(collection, "elements");
        this.f831p.p();
        return super.retainAll(collection);
    }

    public h() {
        this(new d());
    }
}
