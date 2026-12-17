package kc;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class r extends m {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterator f13470a;

        public a(Iterator it) {
            this.f13470a = it;
        }

        @Override // kc.h
        public Iterator iterator() {
            return this.f13470a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f13471a;

        public b(Object obj) {
            this.f13471a = obj;
        }

        @Override // kc.h
        public Iterator iterator() {
            return new c(this.f13471a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c implements Iterator, n9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f13472p = true;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Object f13473q;

        c(Object obj) {
            this.f13473q = obj;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f13472p;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f13472p) {
                throw new NoSuchElementException();
            }
            this.f13472p = false;
            return this.f13473q;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public static h g(Iterator it) {
        m9.t.e(it, "<this>");
        return h(new a(it));
    }

    public static final h h(h hVar) {
        m9.t.e(hVar, "<this>");
        return hVar instanceof kc.a ? hVar : new kc.a(hVar);
    }

    public static h i() {
        return d.f13443a;
    }

    public static final h j(h hVar) {
        m9.t.e(hVar, "<this>");
        return k(hVar, new l9.l() { // from class: kc.p
            @Override // l9.l
            public final Object m(Object obj) {
                return r.l((h) obj);
            }
        });
    }

    private static final h k(h hVar, l9.l lVar) {
        return hVar instanceof w ? ((w) hVar).d(lVar) : new f(hVar, new l9.l() { // from class: kc.q
            @Override // l9.l
            public final Object m(Object obj) {
                return r.m(obj);
            }
        }, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterator l(h hVar) {
        m9.t.e(hVar, "it");
        return hVar.iterator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object m(Object obj) {
        return obj;
    }

    public static h n(final Object obj, l9.l lVar) {
        m9.t.e(lVar, "nextFunction");
        return obj == null ? d.f13443a : new g(new l9.a() { // from class: kc.n
            @Override // l9.a
            public final Object b() {
                return r.q(obj);
            }
        }, lVar);
    }

    public static h o(final l9.a aVar) {
        m9.t.e(aVar, "nextFunction");
        return h(new g(aVar, new l9.l() { // from class: kc.o
            @Override // l9.l
            public final Object m(Object obj) {
                return r.p(aVar, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object p(l9.a aVar, Object obj) {
        m9.t.e(obj, "it");
        return aVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object q(Object obj) {
        return obj;
    }

    public static final h r(Object obj) {
        return new b(obj);
    }

    public static h s(Object... objArr) {
        m9.t.e(objArr, "elements");
        return z8.n.G(objArr);
    }
}
