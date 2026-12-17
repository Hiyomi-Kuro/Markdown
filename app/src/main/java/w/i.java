package w;

import java.util.concurrent.CancellationException;
import oc.u1;
import oc.v1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends k1.n.c implements b0.c, j2.h, j2.g0 {
    private o0 D;
    private final __NativeAlias_k1_aff024 E;
    private boolean F;
    private f G;
    private final boolean H;
    private h2.q J;
    private boolean K;
    private boolean L;
    private boolean N;
    private final d I = new d();
    private long M = f3.t.f10015b.a();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l9.a f21031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final oc.m f21032b;

        public a(l9.a aVar, oc.m mVar) {
            this.f21031a = aVar;
            this.f21032b = mVar;
        }

        public final oc.m a() {
            return this.f21032b;
        }

        public final l9.a b() {
            return this.f21031a;
        }

        public String toString() {
            androidx.appcompat.app.g0.a(this.f21032b.getContext().c(oc.i0.f14984q));
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Request@");
            String string = Integer.toString(hashCode(), lc.a.a(16));
            m9.t.d(string, "toString(...)");
            sb2.append(string);
            sb2.append("(");
            sb2.append("currentBounds()=");
            sb2.append(this.f21031a.b());
            sb2.append(", continuation=");
            sb2.append(this.f21032b);
            sb2.append(')');
            return sb2.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21033a;

        static {
            int[] iArr = new int[o0.values().length];
            try {
                iArr[o0.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[o0.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f21033a = iArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends e9.m implements l9.p {

        final i f21036v;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f21034t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f21035u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ __NativeAlias_q1_aff024 f21037w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ f f21038x;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f21039t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private /* synthetic */ Object f21040u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ __NativeAlias_q1_aff024 f21041v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ i f21042w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ f f21043x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            final /* synthetic */ oc.q1 f21044y;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(__NativeAlias_q1_aff024 q1Var, i iVar, f fVar, oc.q1 q1Var2, c9.e eVar) {
                super(2, eVar);
                this.f21041v = q1Var;
                this.f21042w = iVar;
                this.f21043x = fVar;
                this.f21044y = q1Var2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final y8.n0 G(i iVar, __NativeAlias_q1_aff024 q1Var, oc.q1 q1Var2, m0 m0Var, float f10) {
                float f11 = iVar.F ? 1.0f : -1.0f;
                __NativeAlias_k1_aff024 k1Var = iVar.E;
                float fI = f11 * k1Var.I(k1Var.B(m0Var.b(k1Var.B(k1Var.J(f11 * f10)), c2.f.f7005a.b())));
                if (Math.abs(fI) < Math.abs(f10)) {
                    v1.f(q1Var2, "Scroll animation cancelled because scroll was not consumed (" + fI + " < " + f10 + ')', null, 2, null);
                }
                return y8.n0.f23721a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final y8.n0 I(i iVar, __NativeAlias_q1_aff024 q1Var, f fVar) {
                i iVar2;
                boolean zW2;
                d dVar = iVar.I;
                while (true) {
                    if (d.b(dVar).n() == 0) {
                        iVar2 = iVar;
                        break;
                    }
                    q1.g gVar = (q1.g) ((i.a) d.b(dVar).p()).b().b();
                    if (gVar == null) {
                        iVar2 = iVar;
                        zW2 = true;
                    } else {
                        iVar2 = iVar;
                        zW2 = i.w2(iVar2, gVar, 0L, 1, null);
                    }
                    if (!zW2) {
                        break;
                    }
                    ((i.a) d.b(dVar).t(d.b(dVar).n() - 1)).a().o(y8.x.b(y8.n0.f23721a));
                    iVar = iVar2;
                }
                if (iVar2.K) {
                    q1.g gVarT2 = iVar2.t2();
                    if (gVarT2 != null && i.w2(iVar2, gVarT2, 0L, 1, null)) {
                        iVar2.K = false;
                    }
                }
                q1Var.f(iVar2.o2(fVar));
                return y8.n0.f23721a;
            }

            /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
            public final Object F(m0 m0Var, c9.e eVar) {
                return ((a) a(m0Var, eVar)).z(y8.n0.f23721a);
            }

            @Override // l9.p
            public Object u(Object obj, Object obj2) {
                return F((m0) obj, (c9.e) obj2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                a aVar = new a(this.f21041v, this.f21042w, this.f21043x, this.f21044y, eVar);
                aVar.f21040u = obj;
                return aVar;
            }

            @Override // e9.a
            public final Object z(Object obj) {
                Object objF = d9.b.f();
                int i10 = this.f21039t;
                if (i10 == 0) {
                    y8.y.b(obj);
                    final m0 m0Var = (m0) this.f21040u;
                    this.f21041v.f(this.f21042w.o2(this.f21043x));
                    final __NativeAlias_q1_aff024 q1Var = this.f21041v;
                    final i iVar = this.f21042w;
                    final oc.q1 q1Var2 = this.f21044y;
                    l9.l lVar = new l9.l() { // from class: w.j
                        @Override // l9.l
                        public final Object m(Object obj2) {
                            return i.c.a.G(iVar, q1Var, q1Var2, m0Var, ((Float) obj2).floatValue());
                        }
                    };
                    final i iVar2 = this.f21042w;
                    final __NativeAlias_q1_aff024 q1Var3 = this.f21041v;
                    final f fVar = this.f21043x;
                    l9.a aVar = new l9.a() { // from class: w.k
                        @Override // l9.a
                        public final Object b() {
                            return i.c.a.I(iVar2, q1Var3, fVar);
                        }
                    };
                    this.f21039t = 1;
                    if (q1Var.c(lVar, aVar, this) == objF) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(i iVar, __NativeAlias_q1_aff024 q1Var, f fVar, c9.e eVar) {
            super(2, eVar);
            this.f21036v = iVar;
            this.f21037w = q1Var;
            this.f21038x = fVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((c) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public Object u(Object obj, Object obj2) {
            return D((oc.j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            c cVar = new c(this.f21036v,this.f21037w, this.f21038x, eVar);
            cVar.f21035u = obj;
            return cVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f21034t;
            try {
                try {
                    if (i10 == 0) {
                        y8.y.b(obj);
                        oc.q1 q1VarK = u1.k(((oc.j0) this.f21035u).getCoroutineContext());
                        this.f21036v.N = true;
                        __NativeAlias_k1_aff024 k1Var = this.f21036v.E;
                        u.a1 a1Var = u.a1.Default;
                        a aVar = new a(this.f21037w, this.f21036v, this.f21038x, q1VarK, null);
                        this.f21034t = 1;
                        if (k1Var.C(a1Var, aVar, this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        y8.y.b(obj);
                    }
                    this.f21036v.I.f();
                    this.f21036v.N = false;
                    this.f21036v.I.c(null);
                    this.f21036v.K = false;
                    return y8.n0.f23721a;
                } catch (CancellationException e10) {
                    throw e10;
                }
            } catch (Throwable th) {
                this.f21036v.N = false;
                this.f21036v.I.c(null);
                this.f21036v.K = false;
                throw th;
            }
        }
    }

    public i(o0 o0Var, __NativeAlias_k1_aff024 k1Var, boolean z10, f fVar) {
        this.D = o0Var;
        this.E = k1Var;
        this.F = z10;
        this.G = fVar;
        this.H = false;
    }

    private final f A2() {
        f fVar = this.G;
        return fVar == null ? (f) j2.i.a(this, h.c()) : fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float o2(f fVar) {
        if (f3.t.e(this.M, f3.t.f10015b.a())) {
            return 0.0f;
        }
        q1.g gVarS2 = s2();
        if (gVarS2 == null) {
            gVarS2 = this.K ? t2() : null;
            if (gVarS2 == null) {
                return 0.0f;
            }
        }
        long jC = f3.u.c(this.M);
        int i10 = b.f21033a[this.D.ordinal()];
        if (i10 == 1) {
            return fVar.a(gVarS2.k(), gVarS2.e() - gVarS2.k(), Float.intBitsToFloat((int) (jC & 4294967295L)));
        }
        if (i10 == 2) {
            return fVar.a(gVarS2.h(), gVarS2.i() - gVarS2.h(), Float.intBitsToFloat((int) (jC >> 32)));
        }
        throw new y8.t();
    }

    private final int p2(long j10, long j11) {
        int i10 = b.f21033a[this.D.ordinal()];
        if (i10 == 1) {
            return m9.t.g((int) (j10 & 4294967295L), (int) (j11 & 4294967295L));
        }
        if (i10 == 2) {
            return m9.t.g((int) (j10 >> 32), (int) (j11 >> 32));
        }
        throw new y8.t();
    }

    private final int q2(long j10, long j11) {
        int i10 = b.f21033a[this.D.ordinal()];
        if (i10 == 1) {
            return Float.compare(Float.intBitsToFloat((int) (j10 & 4294967295L)), Float.intBitsToFloat((int) (j11 & 4294967295L)));
        }
        if (i10 == 2) {
            return Float.compare(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j11 >> 32)));
        }
        throw new y8.t();
    }

    private final q1.g r2(q1.g gVar, long j10) {
        return gVar.r(q1.e.e(z2(gVar, j10) ^ (-9223372034707292160L)));
    }

    private final q1.g s2() {
        z0.c cVar = d.b(this.I);
        int iN = cVar.n() - 1;
        Object[] objArr = cVar.f24249p;
        q1.g gVar = null;
        if (iN < objArr.length) {
            while (iN >= 0) {
                q1.g gVar2 = (q1.g) ((a) objArr[iN]).b().b();
                if (gVar2 != null) {
                    if (q2(gVar2.j(), f3.u.c(this.M)) > 0) {
                        return gVar == null ? gVar2 : gVar;
                    }
                    gVar = gVar2;
                }
                iN--;
            }
        }
        return gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final q1.g t2() {
        if (!I1()) {
            return null;
        }
        h2.q qVarN = j2.l.n(this);
        h2.q qVar = this.J;
        if (qVar != null) {
            if (!qVar.f()) {
                qVar = null;
            }
            if (qVar != null) {
                return qVarN.X(qVar, false);
            }
        }
        return null;
    }

    private final boolean v2(q1.g gVar, long j10) {
        long jZ2 = z2(gVar, j10);
        return Math.abs(Float.intBitsToFloat((int) (jZ2 >> 32))) <= 0.5f && Math.abs(Float.intBitsToFloat((int) (jZ2 & 4294967295L))) <= 0.5f;
    }

    static /* synthetic */ boolean w2(i iVar, q1.g gVar, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = iVar.M;
        }
        return iVar.v2(gVar, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x2() {
        f fVarA2 = A2();
        if (this.N) {
            y.e.c("launchAnimation called when previous animation was running");
        }
        oc.k.d(B1(), null, oc.l0.UNDISPATCHED, new c(this, new __NativeAlias_q1_aff024(A2().b()), fVarA2, null), 1, null);
    }

    private final long z2(q1.g gVar, long j10) {
        long jC = f3.u.c(j10);
        int i10 = b.f21033a[this.D.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                throw new y8.t();
            }
            return q1.e.e((((long) Float.floatToRawIntBits(A2().a(gVar.h(), gVar.i() - gVar.h(), Float.intBitsToFloat((int) (jC >> 32))))) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
        }
        float fA = A2().a(gVar.k(), gVar.e() - gVar.k(), Float.intBitsToFloat((int) (jC & 4294967295L)));
        return q1.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fA)) & 4294967295L));
    }

    public final void B2(o0 o0Var, boolean z10, f fVar) {
        this.D = o0Var;
        this.F = z10;
        this.G = fVar;
    }

    @Override // b0.c
    public q1.g E0(q1.g gVar) {
        if (f3.t.e(this.M, f3.t.f10015b.a())) {
            y.e.c("Expected BringIntoViewRequester to not be used before parents are placed.");
        }
        return r2(gVar, this.M);
    }

    @Override // k1.n.c
    public boolean G1() {
        return this.H;
    }

    @Override // j2.g0
    public /* synthetic */ void P(h2.q qVar) {
        j2.f0.a(this, qVar);
    }

    @Override // j2.g0
    public void X(long j10) {
        q1.g gVarT2;
        long j11 = this.M;
        this.M = j10;
        if (p2(j10, j11) >= 0 || this.N || this.K || (gVarT2 = t2()) == null || !v2(gVarT2, j11)) {
            return;
        }
        this.L = true;
    }

    @Override // b0.c
    public Object f1(l9.a aVar, c9.e eVar) {
        q1.g gVar = (q1.g) aVar.b();
        if (gVar == null || w2(this, gVar, 0L, 1, null)) {
            return y8.n0.f23721a;
        }
        oc.n nVar = new oc.n(d9.b.c(eVar), 1);
        nVar.C();
        if (this.I.d(new a(aVar, nVar)) && !this.N) {
            x2();
        }
        Object objV = nVar.v();
        if (objV == d9.b.f()) {
            e9.h.c(eVar);
        }
        return objV == d9.b.f() ? objV : y8.n0.f23721a;
    }

    public final long u2() {
        return this.M;
    }

    public final void y2(h2.q qVar) {
        q1.g gVarT2;
        this.J = qVar;
        if (this.L && (gVarT2 = t2()) != null && !v2(gVarT2, this.M)) {
            this.K = true;
            x2();
        }
        this.L = false;
    }
}
