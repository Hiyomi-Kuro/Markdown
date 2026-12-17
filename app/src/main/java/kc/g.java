package kc;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class g implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l9.a f13458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l9.l f13459b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements Iterator, n9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private Object f13460p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f13461q = -2;

        final g r;

        a(g owner) {
            this.r = owner;
        }

        private final void c() {
            Object objM;
            if (this.f13461q == -2) {
                objM = this.r.f13458a.b();
            } else {
                l9.l lVar = this.r.f13459b;
                Object obj = this.f13460p;
                m9.t.b(obj);
                objM = lVar.m(obj);
            }
            this.f13460p = objM;
            this.f13461q = objM == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f13461q < 0) {
                c();
            }
            return this.f13461q == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f13461q < 0) {
                c();
            }
            if (this.f13461q == 0) {
                throw new NoSuchElementException();
            }
            Object obj = this.f13460p;
            m9.t.c(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.f13461q = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public g(l9.a aVar, l9.l lVar) {
        m9.t.e(aVar, "getInitialValue");
        m9.t.e(lVar, "getNextValue");
        this.f13458a = aVar;
        this.f13459b = lVar;
    }

    @Override // kc.h
    public Iterator iterator() {
        return new a(this);
    }
}
