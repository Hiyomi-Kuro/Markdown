package androidx.compose.ui.layout;

import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;
import p.m0;
import p.w0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public interface d0 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements Collection, n9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final m0 f2530p;

        public a(m0 m0Var) {
            this.f2530p = m0Var;
        }

        @Override // java.util.Collection
        public boolean addAll(Collection collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Collection
        public final void clear() {
            this.f2530p.k();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return this.f2530p.a(obj);
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection collection) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (!this.f2530p.a(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public final boolean add(Object obj) {
            return this.f2530p.g(obj);
        }

        public int h() {
            return this.f2530p.c();
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.f2530p.d();
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return this.f2530p.j().iterator();
        }

        @Override // java.util.Collection
        public final boolean remove(Object obj) {
            return this.f2530p.x(obj);
        }

        @Override // java.util.Collection
        public final boolean removeAll(Collection collection) {
            return this.f2530p.x(collection);
        }

        @Override // java.util.Collection
        public boolean removeIf(Predicate predicate) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Collection
        public final boolean retainAll(Collection collection) {
            return this.f2530p.B(collection);
        }

        @Override // java.util.Collection
        public final /* bridge */ int size() {
            return h();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            return m9.j.a(this);
        }

        @Override // java.util.Collection
        public Object[] toArray(Object[] objArr) {
            return m9.j.b(this, objArr);
        }

        public /* synthetic */ a(m0 m0Var, int i10, m9.k kVar) {
            this((i10 & 1) != 0 ? w0.a() : m0Var);
        }
    }

    void a(a aVar);

    boolean b(Object obj, Object obj2);
}
