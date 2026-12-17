package kc;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class w implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f13482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l9.l f13483b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements Iterator, n9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final Iterator f13484p;

        final w q;

        a(w owner) {
            this.q = owner;
            this.f13484p = this.q.f13482a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f13484p.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return this.q.f13483b.m(this.f13484p.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public w(h hVar, l9.l lVar) {
        m9.t.e(hVar, "sequence");
        m9.t.e(lVar, "transformer");
        this.f13482a = hVar;
        this.f13483b = lVar;
    }

    public final h d(l9.l lVar) {
        m9.t.e(lVar, "iterator");
        return new f(this.f13482a, this.f13483b, lVar);
    }

    @Override // kc.h
    public Iterator iterator() {
        return new a(this);
    }
}
