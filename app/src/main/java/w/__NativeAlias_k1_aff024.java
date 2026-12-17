package w;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_k1_aff024 implements t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g1 f21109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private u.__NativeAlias_h1_51e698 f21110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private __NativeAlias_b0_aff024 f21111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private o0 f21112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f21113e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c2.c f21114f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private n0 f21115g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final l9.a f21116h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f21117i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f21118j = c2.f.f7005a.b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private u0 f21119k = androidx.compose.foundation.gestures.a.c();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final c f21120l = new c(this);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final l9.l f21121m = new l9.l() { // from class: w.j1
        @Override // l9.l
        public final Object m(Object obj) {
            return __NativeAlias_k1_aff024.z(__NativeAlias_k1_aff024.this, (q1.e) obj);
        }
    };

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.d {

        final __NativeAlias_k1_aff024 f21124u;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f21122s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f21123t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f21125v;

        a(__NativeAlias_k1_aff024 k1Var, c9.e eVar) {
            super(eVar);
            this.f21124u = k1Var;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f21123t = obj;
            this.f21125v |= IntCompanionObject.MIN_VALUE;
            return this.f21124u.b(0L, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.m implements l9.p {

        final __NativeAlias_k1_aff024 f21131y;
        final /* synthetic */ long A;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f21126t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f21127u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        long f21128v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f21129w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private /* synthetic */ Object f21130x;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ m9.n0 f21132z;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a implements u0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ __NativeAlias_k1_aff024 f21133a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ m0 f21134b;

            a(__NativeAlias_k1_aff024 k1Var, m0 m0Var) {
                this.f21133a = k1Var;
                this.f21134b = m0Var;
            }

            @Override // w.u0
            public float a(float f10) {
                boolean zD;
                if (u.c0.f19724j) {
                    zD = !((Boolean) this.f21133a.f21116h.b()).booleanValue();
                } else {
                    zD = this.f21133a.D(f10);
                }
                if (Math.abs(f10) != 0.0f && zD) {
                    throw new c0();
                }
                __NativeAlias_k1_aff024 k1Var = this.f21133a;
                return k1Var.A(k1Var.I(this.f21134b.a(k1Var.B(k1Var.J(f10)), c2.f.f7005a.a())));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(__NativeAlias_k1_aff024 k1Var, m9.n0 n0Var, long j10, c9.e eVar) {
            super(2, eVar);
            this.f21131y = k1Var;
            this.f21132z = n0Var;
            this.A = j10;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(m0 m0Var, c9.e eVar) {
            return ((b) a(m0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public Object u(Object obj, Object obj2) {
            return D((m0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            b bVar = new b(this.f21131y,this.f21132z, this.A, eVar);
            bVar.f21130x = obj;
            return bVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            __NativeAlias_k1_aff024 k1Var;
            m9.n0 n0Var;
            __NativeAlias_k1_aff024 k1Var2;
            long j10;
            Object objF = d9.b.f();
            int i10 = this.f21129w;
            if (i10 == 0) {
                y8.y.b(obj);
                a aVar = new a(this.f21131y, (m0) this.f21130x);
                k1Var = this.f21131y;
                m9.n0 n0Var2 = this.f21132z;
                long j11 = this.A;
                __NativeAlias_b0_aff024 b0Var = k1Var.f21111c;
                long j12 = n0Var2.f14421p;
                float fA = k1Var.A(k1Var.H(j11));
                this.f21130x = k1Var;
                this.f21126t = k1Var;
                this.f21127u = n0Var2;
                this.f21128v = j12;
                this.f21129w = 1;
                Object objA = b0Var.a(aVar, fA, this);
                if (objA == objF) {
                    return objF;
                }
                n0Var = n0Var2;
                obj = objA;
                k1Var2 = k1Var;
                j10 = j12;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = this.f21128v;
                n0Var = (m9.n0) this.f21127u;
                k1Var = (__NativeAlias_k1_aff024) this.f21126t;
                k1Var2 = (__NativeAlias_k1_aff024) this.f21130x;
                y8.y.b(obj);
            }
            n0Var.f14421p = k1Var.M(j10, k1Var2.A(((Number) obj).floatValue()));
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c implements m0 {

        final __NativeAlias_k1_aff024 f21135p;
        c(__NativeAlias_k1_aff024 k1Var) {
            this.f21135p = k1Var;
        }

        @Override // w.m0
        public long a(long j10, int i10) {
            this.f21135p.f21118j = i10;
            u.__NativeAlias_h1_51e698 h1Var = this.f21135p.f21110b;
            if (h1Var != null && this.f21135p.v()) {
                return h1Var.b(j10, this.f21135p.f21118j, this.f21135p.f21121m);
            }
            return this.f21135p.y(this.f21135p.f21119k, j10, i10);
        }

        @Override // w.m0
        public long b(long j10, int i10) {
            return this.f21135p.y(this.f21135p.f21119k, j10, i10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends e9.m implements l9.p {

        final __NativeAlias_k1_aff024 f21139w;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        long f21136t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f21137u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ long f21138v;

        d(__NativeAlias_k1_aff024 k1Var, c9.e eVar) {
            super(2, eVar);
            this.f21139w = k1Var;
        }

        public final Object D(long j10, c9.e eVar) {
            return ((d) a(f3.a0.b(j10), eVar)).z(y8.n0.f23721a);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            d dVar = new d(this.f21139w,eVar);
            dVar.f21138v = ((f3.a0) obj).n();
            return dVar;
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D(((f3.a0) obj).n(), (c9.e) obj2);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0085, code lost:
        
            if (r0 == r6) goto L22;
         */
        @Override // e9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object z(Object obj) {
            Object suspended = d9.b.f();
            long original;
            long delta;
            Object result;
            switch (this.f21137u) {
                case 0:
                    y8.y.b(obj);
                    original = this.f21138v;
                    c2.c connection = this.f21139w.f21114f;
                    this.f21138v = original;
                    this.f21137u = 1;
                    result = connection.c(original, this);
                    if (result == suspended) return suspended;
                    break;
                case 1:
                    original = this.f21138v;
                    y8.y.b(obj);
                    result = obj;
                    break;
                case 2:
                    delta = this.f21136t;
                    original = this.f21138v;
                    y8.y.b(obj);
                    result = obj;
                    break;
                case 3:
                    delta = this.f21136t;
                    original = this.f21138v;
                    y8.y.b(obj);
                    return f3.a0.b(f3.a0.k(original, f3.a0.k(delta, ((f3.a0) obj).n())));
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            if (this.f21137u != 2) {
                delta = f3.a0.k(original, ((f3.a0) result).n());
                this.f21138v = original;
                this.f21136t = delta;
                this.f21137u = 2;
                result = this.f21139w.b(delta, this);
                if (result == suspended) return suspended;
            } else {
                delta = this.f21136t;
            }
            long value = ((f3.a0) result).n();
            c2.c connection = this.f21139w.f21114f;
            long sum = f3.a0.k(delta, value);
            this.f21138v = original;
            this.f21136t = value;
            this.f21137u = 3;
            result = connection.a(sum, value, this);
            if (result == suspended) return suspended;
            return f3.a0.b(f3.a0.k(original, f3.a0.k(value, ((f3.a0) result).n())));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e extends e9.m implements l9.p {

        final __NativeAlias_k1_aff024 f21142v;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f21140t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f21141u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ l9.p f21143w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(__NativeAlias_k1_aff024 k1Var, l9.p pVar, c9.e eVar) {
            super(2, eVar);
            this.f21142v = k1Var;
            this.f21143w = pVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(u0 u0Var, c9.e eVar) {
            return ((e) a(u0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public Object u(Object obj, Object obj2) {
            return D((u0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            e eVar2 = new e(this.f21142v,this.f21143w, eVar);
            eVar2.f21141u = obj;
            return eVar2;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f21140t;
            if (i10 == 0) {
                y8.y.b(obj);
                this.f21142v.f21119k = (u0) this.f21141u;
                l9.p pVar = this.f21143w;
                c cVar = this.f21142v.f21120l;
                this.f21140t = 1;
                if (pVar.u(cVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
            }
            return y8.n0.f23721a;
        }
    }

    public __NativeAlias_k1_aff024(g1 g1Var, u.__NativeAlias_h1_51e698 h1Var, __NativeAlias_b0_aff024 b0Var, o0 o0Var, boolean z10, c2.c cVar, n0 n0Var, l9.a aVar) {
        this.f21109a = g1Var;
        this.f21110b = h1Var;
        this.f21111c = b0Var;
        this.f21112d = o0Var;
        this.f21113e = z10;
        this.f21114f = cVar;
        this.f21115g = n0Var;
        this.f21116h = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean D(float f10) {
        if (f10 <= 0.0f || this.f21109a.d()) {
            return (f10 < 0.0f && !this.f21109a.c()) || !((Boolean) this.f21116h.b()).booleanValue();
        }
        return true;
    }

    private final long G(long j10) {
        return this.f21112d == o0.Horizontal ? f3.a0.e(j10, 0.0f, 0.0f, 1, null) : f3.a0.e(j10, 0.0f, 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float H(long j10) {
        return this.f21112d == o0.Horizontal ? f3.a0.h(j10) : f3.a0.i(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long M(long j10, float f10) {
        return this.f21112d == o0.Horizontal ? f3.a0.e(j10, f10, 0.0f, 2, null) : f3.a0.e(j10, 0.0f, f10, 1, null);
    }

    private final long t(long j10) {
        return J(A(this.f21109a.e(A(I(j10)))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean v() {
        return this.f21109a.d() || this.f21109a.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long y(u0 u0Var, long j10, int i10) {
        long jD = this.f21114f.d(j10, i10);
        long jP = q1.e.p(j10, jD);
        long jB = B(J(u0Var.a(I(B(F(jP))))));
        if (u.c0.f19722h) {
            this.f21115g.D0(jB);
        }
        return q1.e.q(q1.e.q(jD, jB), this.f21114f.b(jB, q1.e.p(jP, jB), i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q1.e z(__NativeAlias_k1_aff024 k1Var, q1.e eVar) {
        return q1.e.d(k1Var.y(k1Var.f21119k, eVar.t(), k1Var.f21118j));
    }

    public final float A(float f10) {
        return this.f21113e ? f10 * (-1) : f10;
    }

    public final long B(long j10) {
        return this.f21113e ? q1.e.r(j10, -1.0f) : j10;
    }

    public final Object C(u.a1 a1Var, l9.p pVar, c9.e eVar) {
        Object objB = this.f21109a.b(a1Var, new e(this, pVar, null), eVar);
        return objB == d9.b.f() ? objB : y8.n0.f23721a;
    }

    public final boolean E() {
        if (this.f21109a.a()) {
            return true;
        }
        u.__NativeAlias_h1_51e698 h1Var = this.f21110b;
        return h1Var != null ? h1Var.c() : false;
    }

    public final long F(long j10) {
        return this.f21112d == o0.Horizontal ? q1.e.g(j10, 0.0f, 0.0f, 1, null) : q1.e.g(j10, 0.0f, 0.0f, 2, null);
    }

    public final float I(long j10) {
        return Float.intBitsToFloat((int) (this.f21112d == o0.Horizontal ? j10 >> 32 : j10 & 4294967295L));
    }

    public final long J(float f10) {
        if (f10 == 0.0f) {
            return q1.e.f16606b.c();
        }
        if (this.f21112d == o0.Horizontal) {
            return q1.e.e((((long) Float.floatToRawIntBits(f10)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(0.0f))));
        }
        return q1.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(f10))));
    }

    public final long K(float f10) {
        if (f10 == 0.0f) {
            return f3.a0.f9982b.a();
        }
        return this.f21112d == o0.Horizontal ? f3.b0.a(f10, 0.0f) : f3.b0.a(0.0f, f10);
    }

    public final boolean L(g1 g1Var, o0 o0Var, u.__NativeAlias_h1_51e698 h1Var, boolean z10, __NativeAlias_b0_aff024 b0Var, c2.c cVar) {
        boolean z11;
        boolean z12 = true;
        if (m9.t.a(this.f21109a, g1Var)) {
            z11 = false;
        } else {
            this.f21109a = g1Var;
            z11 = true;
        }
        this.f21110b = h1Var;
        if (this.f21112d != o0Var) {
            this.f21112d = o0Var;
            z11 = true;
        }
        if (this.f21113e != z10) {
            this.f21113e = z10;
        } else {
            z12 = z11;
        }
        this.f21111c = b0Var;
        this.f21114f = cVar;
        return z12;
    }

    @Override // w.t0
    public boolean a() {
        return this.f21117i;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // w.t0
    public Object b(long j10, c9.e eVar) {
        a continuation;
        if (eVar instanceof a && ((((a) eVar).f21125v & Integer.MIN_VALUE) != 0)) {
            continuation = (a) eVar;
            continuation.f21125v -= Integer.MIN_VALUE;
        } else {
            continuation = new a(this, eVar);
        }
        Object obj = continuation.f21123t;
        Object suspended = d9.b.f();
        if (continuation.f21125v == 1) {
            m9.n0 state = (m9.n0) continuation.f21122s;
            try {
                y8.y.b(obj);
            } catch (Throwable failure) {
                this.f21117i = false;
                throw __nativeSneakyThrow(failure);
            }
            this.f21117i = false;
            return f3.a0.b(state.f14421p);
        }
        if (continuation.f21125v != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        y8.y.b(obj);
        m9.n0 state = new m9.n0();
        state.f14421p = j10;
        this.f21117i = true;
        try {
            u.a1 scope = u.a1.Default;
            b block = new b(this, state, j10, null);
            continuation.f21122s = state;
            continuation.f21125v = 1;
            if (C(scope, block, continuation) == suspended) return suspended;
        } catch (Throwable failure) {
            this.f21117i = false;
            throw __nativeSneakyThrow(failure);
        }
        this.f21117i = false;
        return f3.a0.b(state.f14421p);
    }

    @Override // w.t0
    public long c(long j10) {
        return this.f21109a.a() ? q1.e.f16606b.c() : t(j10);
    }

    public final g1 u() {
        return this.f21109a;
    }

    public final boolean w() {
        return this.f21112d == o0.Vertical;
    }

    public final Object x(long j10, boolean z10, c9.e eVar) {
        if (z10 && !androidx.compose.foundation.gestures.a.h(this.f21111c)) {
            return y8.n0.f23721a;
        }
        long jG = G(j10);
        d dVar = new d(this, null);
        u.__NativeAlias_h1_51e698 h1Var = this.f21110b;
        if (h1Var == null || !v()) {
            Object objU = dVar.u(f3.a0.b(jG), eVar);
            return objU == d9.b.f() ? objU : y8.n0.f23721a;
        }
        Object objA = h1Var.a(jG, dVar, eVar);
        return objA == d9.b.f() ? objA : y8.n0.f23721a;
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException __nativeSneakyThrow(Throwable throwable) throws T {
        throw (T) throwable;
    }
}
