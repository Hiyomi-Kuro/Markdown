package p;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class f implements Set, n9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final y0 f15276p;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.k implements l9.p {

        final f A;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Object f15277r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f15278s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f15279t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f15280u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f15281v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f15282w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        long f15283x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f15284y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private /* synthetic */ Object f15285z;

        a(f fVar, c9.e eVar) {
            super(2, eVar);
            this.A = fVar;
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
            aVar.f15285z = obj;
            return aVar;
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0059  */
        /* JADX WARN: Code duplicated, block: B:25:0x00b9  */
        /* JADX WARN: Code duplicated, block: B:27:0x00bd  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0059 -> B:14:0x006a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0073 -> B:20:0x00a8). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00a5 -> B:21:0x00aa). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00b9 -> B:26:0x00bb). Please report as a decompilation issue!!! */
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
                int r2 = r0.f15284y
                r4 = 8
                r5 = 1
                if (r2 == 0) goto L32
                if (r2 != r5) goto L2a
                int r2 = r0.f15282w
                int r6 = r0.f15281v
                long r7 = r0.f15283x
                int r9 = r0.f15280u
                int r10 = r0.f15279t
                java.lang.Object r11 = r0.f15278s
                long[] r11 = (long[]) r11
                java.lang.Object r12 = r0.f15277r
                p.f r12 = (p.f) r12
                java.lang.Object r13 = r0.f15285z
                kc.j r13 = (kc.j) r13
                y8.y.b(r22)
                goto La8
            L2a:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L32:
                y8.y.b(r22)
                java.lang.Object r2 = r0.f15285z
                kc.j r2 = (kc.j) r2
                p.f r6 = p.f.this
                p.y0 r6 = p.f.e(r6)
                p.f r7 = p.f.this
                long[] r6 = r6.f15415a
                int r8 = r6.length
                int r8 = r8 + (-2)
                if (r8 < 0) goto Lc2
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
                if (r16 == 0) goto Lb9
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
                if (r2 >= r6) goto Lb0
                r14 = 255(0xff, double:1.26E-321)
                long r14 = r14 & r7
                r16 = 128(0x80, double:6.32E-322)
                int r18 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
                if (r18 >= 0) goto La8
                int r14 = r9 << 3
                int r14 = r14 + r2
                p.a0 r15 = new p.a0
                p.y0 r3 = p.f.e(r12)
                java.lang.Object[] r3 = r3.f15416b
                r3 = r3[r14]
                r17 = 8
                p.y0 r4 = p.f.e(r12)
                java.lang.Object[] r4 = r4.f15417c
                r4 = r4[r14]
                r15.<init>(r3, r4)
                r0.f15285z = r13
                r0.f15277r = r12
                r0.f15278s = r11
                r0.f15279t = r10
                r0.f15280u = r9
                r0.f15283x = r7
                r0.f15281v = r6
                r0.f15282w = r2
                r0.f15284y = r5
                java.lang.Object r3 = r13.c(r15, r0)
                if (r3 != r1) goto Laa
                return r1
            La8:
                r17 = 8
            Laa:
                long r7 = r7 >> r17
                int r2 = r2 + r5
                r4 = 8
                goto L6a
            Lb0:
                r3 = 8
                if (r6 != r3) goto Lc2
                r8 = r10
                r6 = r11
                r7 = r12
                r2 = r13
                goto Lbb
            Lb9:
                r3 = 8
            Lbb:
                if (r9 == r8) goto Lc2
                int r9 = r9 + 1
                r4 = 8
                goto L49
            Lc2:
                y8.n0 r1 = y8.n0.f23721a
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: p.f.a.z(java.lang.Object):java.lang.Object");
        }
    }

    public f(y0 y0Var) {
        m9.t.e(y0Var, "parent");
        this.f15276p = y0Var;
    }

    @Override // java.util.Set, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            return h((Map.Entry) obj);
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection collection) {
        m9.t.e(collection, "elements");
        Collection<Map.Entry> collection2 = collection;
        if (collection2.isEmpty()) {
            return true;
        }
        for (Map.Entry entry : collection2) {
            if (!m9.t.a(this.f15276p.e(entry.getKey()), entry.getValue())) {
                return false;
            }
        }
        return true;
    }

    public boolean h(Map.Entry entry) {
        m9.t.e(entry, "element");
        return m9.t.a(this.f15276p.e(entry.getKey()), entry.getValue());
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.f15276p.h();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return kc.k.a(new a(this, null));
    }

    public int j() {
        return this.f15276p.f15419e;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ int size() {
        return j();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return m9.j.a(this);
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        m9.t.e(objArr, "array");
        return m9.j.b(this, objArr);
    }
}
