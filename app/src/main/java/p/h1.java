package p;

import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class h1 implements Collection, n9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final y0 f15296p;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.k implements l9.p {

        final h1 A;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Object f15297r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f15298s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f15299t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f15300u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f15301v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f15302w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        long f15303x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f15304y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private /* synthetic */ Object f15305z;

        a(h1 h1Var, c9.e eVar) {
            super(2, eVar);
            this.A = h1Var;
        }

        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object C(kc.j jVar, c9.e eVar) {
            return ((a) a(jVar, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return C((kc.j) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            a aVar = new a(this.A, eVar);
            aVar.f15305z = obj;
            return aVar;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0059  */
        /* JADX WARN: Code duplicated, block: B:21:0x0096 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:22:0x0098  */
        /* JADX WARN: Code duplicated, block: B:24:0x009e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0057 -> B:23:0x009c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0059 -> B:14:0x006a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0073 -> B:20:0x0093). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0090 -> B:20:0x0093). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // e9.a
        public final java.lang.Object z(java.lang.Object r22) {
            /*
                r21 = this;
                r0 = r21
                java.lang.Object r1 = d9.b.f()
                int r2 = r0.f15304y
                r3 = 0
                r4 = 8
                r5 = 1
                if (r2 == 0) goto L32
                if (r2 != r5) goto L2a
                int r2 = r0.f15302w
                int r6 = r0.f15301v
                long r7 = r0.f15303x
                int r9 = r0.f15300u
                int r10 = r0.f15299t
                java.lang.Object r11 = r0.f15298s
                long[] r11 = (long[]) r11
                java.lang.Object r12 = r0.f15297r
                java.lang.Object[] r12 = (java.lang.Object[]) r12
                java.lang.Object r13 = r0.f15305z
                kc.j r13 = (kc.j) r13
                y8.y.b(r22)
                goto L93
            L2a:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L32:
                y8.y.b(r22)
                java.lang.Object r2 = r0.f15305z
                kc.j r2 = (kc.j) r2
                p.h1 r6 = p.h1.this
                p.y0 r6 = p.h1.e(r6)
                java.lang.Object[] r7 = r6.f15417c
                long[] r6 = r6.f15415a
                int r8 = r6.length
                int r8 = r8 + (-2)
                if (r8 < 0) goto La1
                r9 = 0
            L49:
                r10 = r6[r9]
                long r12 = ~r10
                r14 = 7
                long r12 = r12 << r14
                long r12 = r12 & r10
                r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r12 = r12 & r14
                int r16 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
                if (r16 == 0) goto L9c
                int r12 = r9 - r8
                int r12 = ~r12
                int r12 = r12 >>> 31
                int r12 = 8 - r12
                r13 = r2
                r2 = 0
                r19 = r10
                r11 = r6
                r10 = r8
                r6 = r12
                r12 = r7
                r7 = r19
            L6a:
                if (r2 >= r6) goto L96
                r14 = 255(0xff, double:1.26E-321)
                long r14 = r14 & r7
                r16 = 128(0x80, double:6.32E-322)
                int r18 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
                if (r18 >= 0) goto L93
                int r14 = r9 << 3
                int r14 = r14 + r2
                r14 = r12[r14]
                r0.f15305z = r13
                r0.f15297r = r12
                r0.f15298s = r11
                r0.f15299t = r10
                r0.f15300u = r9
                r0.f15303x = r7
                r0.f15301v = r6
                r0.f15302w = r2
                r0.f15304y = r5
                java.lang.Object r14 = r13.c(r14, r0)
                if (r14 != r1) goto L93
                return r1
            L93:
                long r7 = r7 >> r4
                int r2 = r2 + r5
                goto L6a
            L96:
                if (r6 != r4) goto La1
                r8 = r10
                r6 = r11
                r7 = r12
                r2 = r13
            L9c:
                if (r9 == r8) goto La1
                int r9 = r9 + 1
                goto L49
            La1:
                y8.n0 r1 = y8.n0.f23721a
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: p.h1.a.z(java.lang.Object):java.lang.Object");
        }
    }

    public h1(y0 y0Var) {
        m9.t.e(y0Var, "parent");
        this.f15296p = y0Var;
    }

    @Override // java.util.Collection
    public boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return this.f15296p.d(obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        m9.t.e(collection, "elements");
        Collection collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!this.f15296p.d(it.next())) {
                return false;
            }
        }
        return true;
    }

    public int h() {
        return this.f15296p.f15419e;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.f15296p.h();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return kc.k.a(new a(this, null));
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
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
        m9.t.e(objArr, "array");
        return m9.j.b(this, objArr);
    }
}
