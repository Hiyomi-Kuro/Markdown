package kc;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class v implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f13476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l9.l f13477b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements Iterator, n9.a {
        final v owner;


        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final Iterator f13478p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f13479q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Object f13480r;

        a(v owner) {
            this.owner = owner;
            this.f13478p = owner.f13476a.iterator();
        }

        private final void c() {
            if (this.f13478p.hasNext()) {
                Object next = this.f13478p.next();
                if (((Boolean) this.owner.f13477b.m(next)).booleanValue()) {
                    this.f13479q = 1;
                    this.f13480r = next;
                    return;
                }
            }
            this.f13479q = 0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f13479q == -1) {
                c();
            }
            return this.f13479q == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f13479q == -1) {
                c();
            }
            if (this.f13479q == 0) {
                throw new NoSuchElementException();
            }
            Object obj = this.f13480r;
            this.f13480r = null;
            this.f13479q = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public v(h hVar, l9.l lVar) {
        m9.t.e(hVar, "sequence");
        m9.t.e(lVar, "predicate");
        this.f13476a = hVar;
        this.f13477b = lVar;
    }

    @Override // kc.h
    public Iterator iterator() {
        return new a(this);
    }
}
