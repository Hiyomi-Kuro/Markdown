package kc;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f13451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l9.l f13452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l9.l f13453c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements Iterator, n9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final Iterator f13454p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private Iterator f13455q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f13456r;

        final f s;

        a(f owner) {
            this.s = owner;
            this.f13454p = this.s.f13451a.iterator();
        }

        private final boolean c() {
            Iterator it = this.f13455q;
            if (it != null && it.hasNext()) {
                this.f13456r = 1;
                return true;
            }
            while (this.f13454p.hasNext()) {
                Iterator it2 = (Iterator) this.s.f13453c.m(this.s.f13452b.m(this.f13454p.next()));
                if (it2.hasNext()) {
                    this.f13455q = it2;
                    this.f13456r = 1;
                    return true;
                }
            }
            this.f13456r = 2;
            this.f13455q = null;
            return false;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i10 = this.f13456r;
            if (i10 == 1) {
                return true;
            }
            if (i10 == 2) {
                return false;
            }
            return c();
        }

        @Override // java.util.Iterator
        public Object next() {
            int i10 = this.f13456r;
            if (i10 == 2) {
                throw new NoSuchElementException();
            }
            if (i10 == 0 && !c()) {
                throw new NoSuchElementException();
            }
            this.f13456r = 0;
            Iterator it = this.f13455q;
            m9.t.b(it);
            return it.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public f(h hVar, l9.l lVar, l9.l lVar2) {
        m9.t.e(hVar, "sequence");
        m9.t.e(lVar, "transformer");
        m9.t.e(lVar2, "iterator");
        this.f13451a = hVar;
        this.f13452b = lVar;
        this.f13453c = lVar2;
    }

    @Override // kc.h
    public Iterator iterator() {
        return new a(this);
    }
}
