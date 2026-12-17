package p;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class n0 extends x0 implements Set, n9.e {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final m0 f15332q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements Iterator, n9.a {

        final n0 r;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f15333p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Iterator f15334q;

        /* JADX INFO: renamed from: p.n0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0295a extends e9.k implements l9.p {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            Object f15336r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            Object f15337s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            Object f15338t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f15339u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            int f15340v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            private /* synthetic */ Object f15341w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ n0 f15342x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            final /* synthetic */ a f15343y;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0295a(n0 n0Var, a aVar, c9.e eVar) {
                super(2, eVar);
                this.f15342x = n0Var;
                this.f15343y = aVar;
            }

            /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
            public final Object C(kc.j jVar, c9.e eVar) {
                return ((C0295a) a(jVar, eVar)).z(y8.n0.f23721a);
            }

            @Override // l9.p
            public final Object u(Object obj, Object obj2) {
                return C((kc.j) obj, (c9.e) obj2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                C0295a c0295a = new C0295a(this.f15342x, this.f15343y, eVar);
                c0295a.f15341w = obj;
                return c0295a;
            }

            @Override // e9.a
            public final Object z(Object obj) {
                n0 n0Var;
                int i10;
                a aVar;
                long[] jArr;
                kc.j jVar;
                Object objF = d9.b.f();
                int i11 = this.f15340v;
                if (i11 == 0) {
                    y8.y.b(obj);
                    kc.j jVar2 = (kc.j) this.f15341w;
                    m0 m0Var = this.f15342x.f15332q;
                    a aVar2 = this.f15343y;
                    n0Var = this.f15342x;
                    long[] jArr2 = m0Var.f15400c;
                    i10 = m0Var.f15402e;
                    aVar = aVar2;
                    jArr = jArr2;
                    jVar = jVar2;
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = this.f15339u;
                    jArr = (long[]) this.f15338t;
                    n0Var = (n0) this.f15337s;
                    aVar = (a) this.f15336r;
                    jVar = (kc.j) this.f15341w;
                    y8.y.b(obj);
                }
                while (i10 != Integer.MAX_VALUE) {
                    int i12 = (int) ((jArr[i10] >> 31) & 2147483647L);
                    aVar.c(i10);
                    Object obj2 = n0Var.f15332q.f15399b[i10];
                    this.f15341w = jVar;
                    this.f15336r = aVar;
                    this.f15337s = n0Var;
                    this.f15338t = jArr;
                    this.f15339u = i12;
                    this.f15340v = 1;
                    if (jVar.c(obj2, this) == objF) {
                        return objF;
                    }
                    i10 = i12;
                }
                return y8.n0.f23721a;
            }
        }

        a(n0 n0Var) {
            this.r = n0Var;
            this.f15334q = kc.k.a(new C0295a(n0Var, this, null));
        }

        public final void c(int i10) {
            this.f15333p = i10;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f15334q.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return this.f15334q.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f15333p != -1) {
                this.r.f15332q.z(this.f15333p);
                this.f15333p = -1;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(m0 m0Var) {
        super(m0Var);
        m9.t.e(m0Var, "parent");
        this.f15332q = m0Var;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean add(Object obj) {
        return this.f15332q.g(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection collection) {
        m9.t.e(collection, "elements");
        return this.f15332q.h(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        this.f15332q.k();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new a(this);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        return this.f15332q.x(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection collection) {
        m9.t.e(collection, "elements");
        return this.f15332q.y(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection collection) {
        m9.t.e(collection, "elements");
        return this.f15332q.B(collection);
    }
}
