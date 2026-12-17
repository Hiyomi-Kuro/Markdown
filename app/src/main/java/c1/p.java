package c1;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class p extends z8.k implements a1.e {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final d f6968q;

    public p(d dVar) {
        this.f6968q = dVar;
    }

    @Override // z8.b, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return this.f6968q.containsKey(obj);
    }

    @Override // z8.b
    public int h() {
        return this.f6968q.size();
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new q(this.f6968q.t());
    }
}
