package kc;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements h, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f13439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f13440b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements Iterator, n9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final Iterator f13441p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f13442q;

        a(b bVar) {
            this.f13441p = bVar.f13439a.iterator();
            this.f13442q = bVar.f13440b;
        }

        private final void c() {
            while (this.f13442q > 0 && this.f13441p.hasNext()) {
                this.f13441p.next();
                this.f13442q--;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            c();
            return this.f13441p.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            c();
            return this.f13441p.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public b(h hVar, int i10) {
        m9.t.e(hVar, "sequence");
        this.f13439a = hVar;
        this.f13440b = i10;
        if (i10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i10 + '.').toString());
    }

    @Override // kc.c
    public h a(int i10) {
        int i11 = this.f13440b + i10;
        return i11 < 0 ? new b(this, i10) : new b(this.f13439a, i11);
    }

    @Override // kc.h
    public Iterator iterator() {
        return new a(this);
    }
}
