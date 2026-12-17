package kc;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f13444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f13445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l9.l f13446c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements Iterator, n9.a {
        final e owner;


        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final Iterator f13447p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f13448q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Object f13449r;

        a(e owner) {
            this.owner = owner;
            this.f13447p = owner.f13444a.iterator();
        }

        private final void c() {
            while (this.f13447p.hasNext()) {
                Object next = this.f13447p.next();
                if (((Boolean) this.owner.f13446c.m(next)).booleanValue() == this.owner.f13445b) {
                    this.f13449r = next;
                    this.f13448q = 1;
                    return;
                }
            }
            this.f13448q = 0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f13448q == -1) {
                c();
            }
            return this.f13448q == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f13448q == -1) {
                c();
            }
            if (this.f13448q == 0) {
                throw new NoSuchElementException();
            }
            Object obj = this.f13449r;
            this.f13449r = null;
            this.f13448q = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public e(h hVar, boolean z10, l9.l lVar) {
        m9.t.e(hVar, "sequence");
        m9.t.e(lVar, "predicate");
        this.f13444a = hVar;
        this.f13445b = z10;
        this.f13446c = lVar;
    }

    @Override // kc.h
    public Iterator iterator() {
        return new a(this);
    }
}
