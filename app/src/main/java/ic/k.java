package ic;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Set;
import m9.t;
import m9.v0;
import z8.n;
import z8.x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class k extends z8.j {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final b f12172r = new b(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Object f12173p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f12174q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a implements Iterator, n9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final Iterator f12175p;

        public a(Object[] objArr) {
            t.e(objArr, "array");
            this.f12175p = m9.c.a(objArr);
        }


        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Void c() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public void remove() {
            c();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f12175p.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return this.f12175p.next();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {
        public /* synthetic */ b(m9.k kVar) {
            this();
        }

        public final k a() {
            return new k(null);
        }

        public final k b(Collection collection) {
            t.e(collection, "set");
            k kVar = new k(null);
            kVar.addAll(collection);
            return kVar;
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class c implements Iterator, n9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final Object f12176p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private boolean f12177q = true;

        public c(Object obj) {
            this.f12176p = obj;
        }


        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Void c() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public void remove() {
            c();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f12177q;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (!this.f12177q) {
                throw new NoSuchElementException();
            }
            this.f12177q = false;
            return this.f12176p;
        }
    }

    public /* synthetic */ k(m9.k kVar) {
        this();
    }

    public static final k h() {
        return f12172r.a();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        Object obj2;
        if (size() == 0) {
            this.f12173p = obj;
        } else if (size() == 1) {
            if (t.a(this.f12173p, obj)) {
                return false;
            }
            this.f12173p = new Object[]{this.f12173p, obj};
        } else if (size() < 5) {
            Object obj3 = this.f12173p;
            t.c(obj3, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            Object[] objArr = (Object[]) obj3;
            if (n.K(objArr, obj)) {
                return false;
            }
            if (size() == 4) {
                LinkedHashSet linkedHashSetE = x0.e(Arrays.copyOf(objArr, objArr.length));
                linkedHashSetE.add(obj);
                obj2 = linkedHashSetE;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(objArr, size() + 1);
                t.d(objArrCopyOf, "copyOf(...)");
                objArrCopyOf[objArrCopyOf.length - 1] = obj;
                obj2 = objArrCopyOf;
            }
            this.f12173p = obj2;
        } else {
            Object obj4 = this.f12173p;
            t.c(obj4, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
            if (!v0.c(obj4).add(obj)) {
                return false;
            }
        }
        j(size() + 1);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f12173p = null;
        j(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (size() == 0) {
            return false;
        }
        if (size() == 1) {
            return t.a(this.f12173p, obj);
        }
        if (size() < 5) {
            Object obj2 = this.f12173p;
            t.c(obj2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return n.K((Object[]) obj2, obj);
        }
        Object obj3 = this.f12173p;
        t.c(obj3, "null cannot be cast to non-null type kotlin.collections.Set<T of org.jetbrains.kotlin.utils.SmartSet>");
        return ((Set) obj3).contains(obj);
    }

    @Override // z8.j
    public int e() {
        return this.f12174q;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        if (size() == 0) {
            return Collections.EMPTY_SET.iterator();
        }
        if (size() == 1) {
            return new c(this.f12173p);
        }
        if (size() < 5) {
            Object obj = this.f12173p;
            t.c(obj, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            return new a((Object[]) obj);
        }
        Object obj2 = this.f12173p;
        t.c(obj2, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
        return v0.c(obj2).iterator();
    }

    public void j(int i10) {
        this.f12174q = i10;
    }

    private k() {
    }
}
