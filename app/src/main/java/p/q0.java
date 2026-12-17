package p;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class q0 extends c1 implements Set, n9.e {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p0 f15362q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements Iterator, n9.a {

        final q0 r;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f15363p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Iterator f15364q;

        /* JADX INFO: renamed from: p.q0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0296a extends e9.k implements l9.p {
            private /* synthetic */ Object A;
            final /* synthetic */ q0 B;
            final /* synthetic */ a C;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            Object f15366r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            Object f15367s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            Object f15368t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f15369u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            int f15370v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            int f15371w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            int f15372x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            long f15373y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            int f15374z;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0296a(q0 q0Var, a aVar, c9.e eVar) {
                super(2, eVar);
                this.B = q0Var;
                this.C = aVar;
            }

            /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
            public final Object C(kc.j jVar, c9.e eVar) {
                return ((C0296a) a(jVar, eVar)).z(y8.n0.f23721a);
            }

            @Override // l9.p
            public final Object u(Object obj, Object obj2) {
                return C((kc.j) obj, (c9.e) obj2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                C0296a c0296a = new C0296a(this.B, this.C, eVar);
                c0296a.A = obj;
                return c0296a;
            }

            /* JADX WARN: Code duplicated, block: B:13:0x005f  */
            /* JADX WARN: Code duplicated, block: B:21:0x00aa A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:22:0x00ac  */
            /* JADX WARN: Code duplicated, block: B:24:0x00b5  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x005d -> B:23:0x00b3). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x005f -> B:14:0x0073). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x007c -> B:20:0x00a7). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00a4 -> B:20:0x00a7). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // e9.a
            public final java.lang.Object z(java.lang.Object r23) {
                /*
                    r22 = this;
                    r0 = r22
                    java.lang.Object r1 = d9.b.f()
                    int r2 = r0.f15374z
                    r4 = 8
                    r5 = 1
                    if (r2 == 0) goto L36
                    if (r2 != r5) goto L2e
                    int r2 = r0.f15372x
                    int r6 = r0.f15371w
                    long r7 = r0.f15373y
                    int r9 = r0.f15370v
                    int r10 = r0.f15369u
                    java.lang.Object r11 = r0.f15368t
                    long[] r11 = (long[]) r11
                    java.lang.Object r12 = r0.f15367s
                    p.q0 r12 = (p.q0) r12
                    java.lang.Object r13 = r0.f15366r
                    p.q0$a r13 = (p.q0.a) r13
                    java.lang.Object r14 = r0.A
                    kc.j r14 = (kc.j) r14
                    y8.y.b(r23)
                    goto La7
                L2e:
                    java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                    java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                    r1.<init>(r2)
                    throw r1
                L36:
                    y8.y.b(r23)
                    java.lang.Object r2 = r0.A
                    kc.j r2 = (kc.j) r2
                    p.q0 r6 = r0.B
                    p.p0 r6 = p.q0.h(r6)
                    p.q0$a r7 = r0.C
                    p.q0 r8 = r0.B
                    long[] r6 = r6.f15255a
                    int r9 = r6.length
                    int r9 = r9 + (-2)
                    if (r9 < 0) goto Lb8
                    r10 = 0
                L4f:
                    r11 = r6[r10]
                    long r13 = ~r11
                    r15 = 7
                    long r13 = r13 << r15
                    long r13 = r13 & r11
                    r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                    long r13 = r13 & r15
                    int r17 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
                    if (r17 == 0) goto Lb3
                    int r13 = r10 - r9
                    int r13 = ~r13
                    int r13 = r13 >>> 31
                    int r13 = 8 - r13
                    r14 = r10
                    r10 = r9
                    r9 = r14
                    r14 = r2
                    r2 = 0
                    r20 = r11
                    r11 = r6
                    r12 = r8
                    r6 = r13
                    r13 = r7
                    r7 = r20
                L73:
                    if (r2 >= r6) goto Laa
                    r15 = 255(0xff, double:1.26E-321)
                    long r15 = r15 & r7
                    r17 = 128(0x80, double:6.32E-322)
                    int r19 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
                    if (r19 >= 0) goto La7
                    int r15 = r9 << 3
                    int r15 = r15 + r2
                    r13.c(r15)
                    p.p0 r3 = p.q0.h(r12)
                    java.lang.Object[] r3 = r3.f15256b
                    r3 = r3[r15]
                    r0.A = r14
                    r0.f15366r = r13
                    r0.f15367s = r12
                    r0.f15368t = r11
                    r0.f15369u = r10
                    r0.f15370v = r9
                    r0.f15373y = r7
                    r0.f15371w = r6
                    r0.f15372x = r2
                    r0.f15374z = r5
                    java.lang.Object r3 = r14.c(r3, r0)
                    if (r3 != r1) goto La7
                    return r1
                La7:
                    long r7 = r7 >> r4
                    int r2 = r2 + r5
                    goto L73
                Laa:
                    if (r6 != r4) goto Lb8
                    r2 = r10
                    r10 = r9
                    r9 = r2
                    r6 = r11
                    r8 = r12
                    r7 = r13
                    r2 = r14
                Lb3:
                    if (r10 == r9) goto Lb8
                    int r10 = r10 + 1
                    goto L4f
                Lb8:
                    y8.n0 r1 = y8.n0.f23721a
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: p.q0.a.C0296a.z(java.lang.Object):java.lang.Object");
            }
        }

        a(q0 q0Var) {
            this.r = q0Var;
            this.f15364q = kc.k.a(new C0296a(q0Var, this, null));
        }

        public final void c(int i10) {
            this.f15363p = i10;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f15364q.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return this.f15364q.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f15363p != -1) {
                this.r.f15362q.A(this.f15363p);
                this.f15363p = -1;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(p0 p0Var) {
        super(p0Var);
        m9.t.e(p0Var, "parent");
        this.f15362q = p0Var;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean add(Object obj) {
        return this.f15362q.h(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection collection) {
        m9.t.e(collection, "elements");
        return this.f15362q.i(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        this.f15362q.m();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return new a(this);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        return this.f15362q.y(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection collection) {
        m9.t.e(collection, "elements");
        return this.f15362q.z(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection collection) {
        m9.t.e(collection, "elements");
        return this.f15362q.C(collection);
    }
}
