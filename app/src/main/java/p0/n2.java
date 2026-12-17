package p0;


import androidx.compose.ui.platform.m4;
import androidx.compose.ui.platform.o4;
import d0.__NativeAlias_p1_98c4c2;
import d0.e2;
import d0.u3;
import d0.y0;
import d0.y3;
import d0.z0;
import x0.a5;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class n2 {
    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException __r977Rethrow(Throwable failure) throws T {
        throw (T) failure;
    }

    private final e2 A;
    private final p B;
    private boolean C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u3 f15605a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private __NativeAlias_p1_98c4c2 f15608d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private l9.a f15611g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private androidx.compose.ui.platform.__NativeAlias_y1_7ca6ee f15612h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private oc.j0 f15613i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private r f15614j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private m4 f15615k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private y1.a f15616l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private androidx.compose.ui.focus.k f15617m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final x0.g2 f15618n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final x0.g2 f15619o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f15620p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private t2.v2 f15621q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f15622r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final x0.g2 f15623s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final x0.g2 f15624t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f15625u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private y2.w0 f15626v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private j1 f15627w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private t2.v2 f15628x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final x0.g2 f15629y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private j0.h f15630z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private y2.m0 f15606b = y3.d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private l9.l f15607c = new l9.l() { // from class: p0.l2
        @Override // l9.l
        public final Object m(Object obj) {
            return n2.r0((y2.w0) obj);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x0.g2 f15609e = a5.f(new y2.w0((String) null, 0, (t2.v2) null, 7, (m9.k) null), a5.n());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private y2.h1 f15610f = y2.h1.f23475a.c();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class a extends e9.m implements l9.l {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f15631t;

        a(c9.e eVar) {
            super(1, eVar);
        }

        public final c9.e D(c9.e eVar) {
            return n2.this.new a(eVar);
        }

        @Override // l9.l
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public final Object m(Object obj) {
            return ((a) D((c9.e) obj)).z(y8.n0.f23721a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
        
            if (r5.q0(r4) == r0) goto L15;
         */
        @Override // e9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object z(Object obj) {
            Object suspended = d9.b.f();
            int state = this.f15631t;
            if (state == 0) {
                y8.y.b(obj);
                this.f15631t = 1;
                if (n2.this.S0(this) == suspended) {
                    return suspended;
                }
            } else if (state == 1) {
                y8.y.b(obj);
            } else if (state == 2) {
                y8.y.b(obj);
                return y8.n0.f23721a;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.f15631t = 2;
            if (n2.this.q0(this) == suspended) {
                return suspended;
            }
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class b extends e9.m implements l9.l {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f15633t;

        b(c9.e eVar) {
            super(1, eVar);
        }

        public final c9.e D(c9.e eVar) {
            return n2.this.new b(eVar);
        }

        @Override // l9.l
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public final Object m(Object obj) {
            return ((b) D((c9.e) obj)).z(y8.n0.f23721a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
        
            if (r5.q0(r4) == r0) goto L15;
         */
        @Override // e9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object z(Object obj) {
            Object suspended = d9.b.f();
            int state = this.f15633t;
            if (state == 0) {
                y8.y.b(obj);
                this.f15633t = 1;
                if (n2.this.S0(this) == suspended) {
                    return suspended;
                }
            } else if (state == 1) {
                y8.y.b(obj);
            } else if (state == 2) {
                y8.y.b(obj);
                n2.this.N0(true);
                return y8.n0.f23721a;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.f15633t = 2;
            if (n2.this.q0(this) == suspended) {
                return suspended;
            }
            n2.this.N0(true);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class c extends e9.m implements l9.l {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f15635t;

        c(c9.e eVar) {
            super(1, eVar);
        }

        public final c9.e D(c9.e eVar) {
            return n2.this.new c(eVar);
        }

        @Override // l9.l
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public final Object m(Object obj) {
            return ((c) D((c9.e) obj)).z(y8.n0.f23721a);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            d9.b.f();
            if (this.f15635t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y8.y.b(obj);
            n2.this.N0(false);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class d extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f15637t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ boolean f15639v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(boolean z10, c9.e eVar) {
            super(2, eVar);
            this.f15639v = z10;
        }

        @Override // l9.p
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(Object obj, Object obj2) {
            return ((d) a((oc.j0) obj, (c9.e) obj2)).z(y8.n0.f23721a);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return n2.this.new d(this.f15639v, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f15637t;
            if (i10 == 0) {
                y8.y.b(obj);
                if (t2.v2.h(n2.this.k0().k())) {
                    return y8.n0.f23721a;
                }
                androidx.compose.ui.platform.__NativeAlias_y1_7ca6ee y1VarL = n2.this.L();
                if (y1VarL != null) {
                    androidx.compose.ui.platform.x1 x1VarE = y.b.e(y2.x0.a(n2.this.k0()));
                    this.f15637t = 1;
                    if (y1VarL.a(x1VarE, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
            }
            if (!this.f15639v) {
                return y8.n0.f23721a;
            }
            int iK = t2.v2.k(n2.this.k0().k());
            n2 n2Var = n2.this;
            y2.w0 w0VarC = n2Var.C(n2Var.k0().i(), t2.w2.b(iK, iK));
            n2.this.c0().m(w0VarC);
            n2.this.F0(t2.v2.b(w0VarC.k()));
            n2.this.D0(z0.None);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public final class e implements e2 {
        e() {
        }

        @Override // e2
        public void a(long j10) {
        }

        @Override // e2
        public void b(long j10) {
            d0.r3 r3VarN;
            long jA = __NativeAlias_h1_f187ce.a(n2.this.W(true));
            __NativeAlias_p1_98c4c2 p1VarE0 = n2.this.e0();
            if (p1VarE0 == null || (r3VarN = p1VarE0.n()) == null) {
                return;
            }
            long jK = r3VarN.k(jA);
            n2.this.f15620p = jK;
            n2.this.x0(q1.e.d(jK));
            n2.this.f15622r = q1.e.f16606b.c();
            n2.this.z0(y0.Cursor);
            n2.this.T0(false);
        }

        @Override // e2
        public void c() {
            n2.this.z0(null);
            n2.this.x0(null);
        }

        @Override // e2
        public void d() {
            n2.this.z0(null);
            n2.this.x0(null);
        }

        @Override // e2
        public void e(long j10) {
            d0.r3 r3VarN;
            y1.a aVarX;
            n2 n2Var = n2.this;
            n2Var.f15622r = q1.e.q(n2Var.f15622r, j10);
            __NativeAlias_p1_98c4c2 p1VarE0 = n2.this.e0();
            if (p1VarE0 == null || (r3VarN = p1VarE0.n()) == null) {
                return;
            }
            n2 n2Var2 = n2.this;
            n2Var2.x0(q1.e.d(q1.e.q(n2Var2.f15620p, n2Var2.f15622r)));
            y2.m0 m0VarB0 = n2Var2.b0();
            q1.e eVarP = n2Var2.P();
            m9.t.b(eVarP);
            int iA = m0VarB0.a(d0.r3.e(r3VarN, eVarP.t(), false, 2, null));
            long jB = t2.w2.b(iA, iA);
            if (t2.v2.g(jB, n2Var2.k0().k())) {
                return;
            }
            __NativeAlias_p1_98c4c2 p1VarE1 = n2Var2.e0();
            if ((p1VarE1 == null || p1VarE1.C()) && (aVarX = n2Var2.X()) != null) {
                aVarX.a(y1.b.f23396a.j());
            }
            n2Var2.c0().m(n2Var2.C(n2Var2.k0().i(), jB));
            n2Var2.F0(t2.v2.b(jB));
        }

        @Override // e2
        public void onCancel() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class f extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f15641t;

        f(c9.e eVar) {
            super(2, eVar);
        }

        @Override // l9.p
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(Object obj, Object obj2) {
            return ((f) a((oc.j0) obj, (c9.e) obj2)).z(y8.n0.f23721a);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return n2.this.new f(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f15641t;
            if (i10 == 0) {
                y8.y.b(obj);
                if (t2.v2.h(n2.this.k0().k())) {
                    return y8.n0.f23721a;
                }
                androidx.compose.ui.platform.__NativeAlias_y1_7ca6ee y1VarL = n2.this.L();
                if (y1VarL != null) {
                    androidx.compose.ui.platform.x1 x1VarE = y.b.e(y2.x0.a(n2.this.k0()));
                    this.f15641t = 1;
                    if (y1VarL.a(x1VarE, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
            }
            t2.e eVarM = y2.x0.c(n2.this.k0(), n2.this.k0().l().length()).m(y2.x0.b(n2.this.k0(), n2.this.k0().l().length()));
            int iL = t2.v2.l(n2.this.k0().k());
            y2.w0 w0VarC = n2.this.C(eVarM, t2.w2.b(iL, iL));
            n2.this.c0().m(w0VarC);
            n2.this.F0(t2.v2.b(w0VarC.k()));
            n2.this.D0(z0.None);
            u3 u3VarJ0 = n2.this.j0();
            if (u3VarJ0 != null) {
                u3VarJ0.a();
            }
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public final class g implements e2 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f15644b;

        g(boolean z10) {
            this.f15644b = z10;
        }

        @Override // e2
        public void a(long j10) {
            d0.r3 r3VarN;
            n2.this.z0(this.f15644b ? y0.SelectionStart : y0.SelectionEnd);
            long jA = __NativeAlias_h1_f187ce.a(n2.this.W(this.f15644b));
            __NativeAlias_p1_98c4c2 p1VarE0 = n2.this.e0();
            if (p1VarE0 == null || (r3VarN = p1VarE0.n()) == null) {
                return;
            }
            long jK = r3VarN.k(jA);
            n2.this.f15620p = jK;
            n2.this.x0(q1.e.d(jK));
            n2.this.f15622r = q1.e.f16606b.c();
            n2.this.f15625u = -1;
            __NativeAlias_p1_98c4c2 p1VarE1 = n2.this.e0();
            if (p1VarE1 != null) {
                p1VarE1.M(true);
            }
            n2.this.T0(false);
        }

        @Override // e2
        public void b(long j10) {
        }

        @Override // e2
        public void c() {
            n2.this.z0(null);
            n2.this.x0(null);
            n2.this.T0(true);
        }

        @Override // e2
        public void d() {
            n2.this.z0(null);
            n2.this.x0(null);
            n2.this.T0(true);
        }

        @Override // e2
        public void e(long j10) {
            n2 n2Var = n2.this;
            n2Var.f15622r = q1.e.q(n2Var.f15622r, j10);
            n2 n2Var2 = n2.this;
            n2Var2.x0(q1.e.d(q1.e.q(n2Var2.f15620p, n2.this.f15622r)));
            n2 n2Var3 = n2.this;
            y2.w0 w0VarK0 = n2Var3.k0();
            q1.e eVarP = n2.this.P();
            m9.t.b(eVarP);
            n2Var3.U0(w0VarK0, eVarP.t(), false, this.f15644b, __NativeAlias_x0_f187ce.f15747a.k(), true);
            n2.this.T0(false);
        }

        @Override // e2
        public void onCancel() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */


    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class h extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f15645t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ r f15646u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ String f15647v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ long f15648w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ t2.v2 f15649x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            final /* synthetic */ n2 f15650y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            final /* synthetic */ y2.m0 f15651z;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            h(r rVar, String str, long j10, t2.v2 v2Var, n2 n2Var, y2.m0 m0Var, c9.e eVar) {
                super(2, eVar);
                this.f15646u = rVar;
                this.f15647v = str;
                this.f15648w = j10;
                this.f15649x = v2Var;
                this.f15650y = n2Var;
                this.f15651z = m0Var;
            }

            @Override // l9.p
            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object u(Object obj, Object obj2) {
                return ((h) a((oc.j0) obj, (c9.e) obj2)).z(y8.n0.f23721a);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                return new h(this.f15646u, this.f15647v, this.f15648w, this.f15649x, this.f15650y, this.f15651z, eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                Object objF = d9.b.f();
                int i10 = this.f15645t;
                if (i10 == 0) {
                    y8.y.b(obj);
                    r rVar = this.f15646u;
                    String str = this.f15647v;
                    long j10 = this.f15648w;
                    this.f15645t = 1;
                    obj = rVar.b(str, j10, this);
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(obj);
                }
                t2.v2 v2Var = (t2.v2) obj;
                if (v2Var == null) {
                    return y8.n0.f23721a;
                }
                y2.m0 m0Var = this.f15651z;
                long jR = v2Var.r();
                long jB = t2.w2.b(m0Var.a(t2.v2.n(jR)), m0Var.a(t2.v2.i(jR)));
                if (!t2.v2.f(jB, this.f15649x) && m9.t.a(this.f15650y.k0().l(), this.f15647v) && this.f15651z == this.f15650y.b0()) {
                    l9.l lVarC0 = this.f15650y.c0();
                    n2 n2Var = this.f15650y;
                    lVarC0.m(n2Var.C(n2Var.k0().i(), jB));
                    this.f15650y.F0(t2.v2.b(jB));
                }
                return y8.n0.f23721a;
            }
        }

    public final class i implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f15652a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private t2.v2 f15653b;

        i() {
        }

        @Override // p0.p
        public boolean a(long j10) {
            __NativeAlias_p1_98c4c2 p1VarE0;
            if (!n2.this.T() || n2.this.k0().l().length() == 0 || (p1VarE0 = n2.this.e0()) == null || p1VarE0.n() == null) {
                return false;
            }
            f(n2.this.k0(), j10, false, __NativeAlias_x0_f187ce.f15747a.l());
            return true;
        }

        @Override // p0.p
        public boolean b(long j10, __NativeAlias_x0_f187ce x0Var, int i10) {
            __NativeAlias_p1_98c4c2 p1VarE0;
            if (!n2.this.T() || n2.this.k0().l().length() == 0 || (p1VarE0 = n2.this.e0()) == null || p1VarE0.n() == null) {
                return false;
            }
            androidx.compose.ui.focus.k kVarU = n2.this.U();
            if (kVarU != null) {
                androidx.compose.ui.focus.k.g(kVarU, 0, 1, null);
            }
            n2.this.f15620p = j10;
            n2.this.f15625u = -1;
            n2.I(n2.this, false, 1, null);
            long jF = f(n2.this.k0(), n2.this.f15620p, true, x0Var);
            if (i10 >= 2) {
                this.f15652a = true;
                this.f15653b = t2.v2.b(jF);
            }
            return true;
        }

        @Override // p0.p
        public boolean c(long j10, __NativeAlias_x0_f187ce x0Var) {
            __NativeAlias_p1_98c4c2 p1VarE0;
            if (!n2.this.T() || n2.this.k0().l().length() == 0 || (p1VarE0 = n2.this.e0()) == null || p1VarE0.n() == null) {
                return false;
            }
            f(n2.this.k0(), j10, false, x0Var);
            return true;
        }

        @Override // p0.p
        public void d() {
            if (this.f15652a) {
                n2.this.p0(this.f15653b);
            }
        }

        @Override // p0.p
        public boolean e(long j10) {
            __NativeAlias_p1_98c4c2 p1VarE0 = n2.this.e0();
            if (p1VarE0 == null || p1VarE0.n() == null || !n2.this.T()) {
                return false;
            }
            n2.this.f15625u = -1;
            f(n2.this.k0(), j10, false, __NativeAlias_x0_f187ce.f15747a.l());
            return true;
        }

        public final long f(y2.w0 w0Var, long j10, boolean z10, __NativeAlias_x0_f187ce x0Var) {
            long jU0 = n2.this.U0(w0Var, j10, z10, false, x0Var, false);
            if (!t2.v2.f(jU0, this.f15653b)) {
                this.f15652a = false;
            }
            n2.this.D0(t2.v2.h(jU0) ? z0.Cursor : z0.Selection);
            return jU0;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class j extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        /* synthetic */ Object f15655s;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f15657u;

        j(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f15655s = obj;
            this.f15657u |= IntCompanionObject.MIN_VALUE;
            return n2.this.q0(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class k extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f15658t;

        k(c9.e eVar) {
            super(2, eVar);
        }

        @Override // l9.p
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(Object obj, Object obj2) {
            return ((k) a((oc.j0) obj, (c9.e) obj2)).z(y8.n0.f23721a);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return n2.this.new k(eVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
        
            if (r5 == r0) goto L19;
         */
        @Override // e9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object z(Object obj) {
            Object suspended = d9.b.f();
            int state = this.f15658t;
            if (state == 0) {
                y8.y.b(obj);
                androidx.compose.ui.platform.__NativeAlias_y1_7ca6ee service = n2.this.L();
                if (service == null) {
                    return y8.n0.f23721a;
                }
                this.f15658t = 1;
                obj = service.b(this);
                if (obj == suspended) {
                    return suspended;
                }
            } else if (state == 1) {
                y8.y.b(obj);
            } else if (state == 2) {
                y8.y.b(obj);
                return y8.n0.f23721a;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            androidx.compose.ui.platform.x1 value = (androidx.compose.ui.platform.x1) obj;
            if (value != null) {
                this.f15658t = 2;
                if (y.b.d(value, this) == suspended) {
                    return suspended;
                }
            }
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class l extends e9.m implements l9.p {
        int A;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f15660t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f15661u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f15662v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f15663w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        Object f15664x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        Object f15665y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        Object f15666z;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f15667t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ n2 f15668u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(n2 n2Var, c9.e eVar) {
                super(2, eVar);
                this.f15668u = n2Var;
            }

            @Override // l9.p
            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object u(Object obj, Object obj2) {
                return ((a) a((oc.j0) obj, (c9.e) obj2)).z(y8.n0.f23721a);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                return new a(this.f15668u, eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                d9.b.f();
                if (this.f15667t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
                n2.B(this.f15668u, false, 1, null);
                return y8.n0.f23721a;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class b extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f15669t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ n2 f15670u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(n2 n2Var, c9.e eVar) {
                super(2, eVar);
                this.f15670u = n2Var;
            }

            @Override // l9.p
            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object u(Object obj, Object obj2) {
                return ((b) a((oc.j0) obj, (c9.e) obj2)).z(y8.n0.f23721a);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                return new b(this.f15670u, eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                d9.b.f();
                if (this.f15669t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
                this.f15670u.E();
                return y8.n0.f23721a;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class c extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f15671t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ n2 f15672u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(n2 n2Var, c9.e eVar) {
                super(2, eVar);
                this.f15672u = n2Var;
            }

            @Override // l9.p
            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object u(Object obj, Object obj2) {
                return ((c) a((oc.j0) obj, (c9.e) obj2)).z(y8.n0.f23721a);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                return new c(this.f15672u, eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                d9.b.f();
                if (this.f15671t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
                this.f15672u.s0();
                return y8.n0.f23721a;
            }
        }

        l(c9.e eVar) {
            super(2, eVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y8.n0 L(n2 n2Var) {
            oc.j0 j0VarO = n2Var.O();
            if (j0VarO != null) {
                oc.k.d(j0VarO, null, oc.l0.UNDISPATCHED, new a(n2Var, null), 1, null);
            }
            n2Var.m0();
            return y8.n0.f23721a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y8.n0 M(n2 n2Var) {
            oc.j0 j0VarO = n2Var.O();
            if (j0VarO != null) {
                oc.k.d(j0VarO, null, oc.l0.UNDISPATCHED, new b(n2Var, null), 1, null);
            }
            n2Var.m0();
            return y8.n0.f23721a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y8.n0 N(n2 n2Var) {
            oc.j0 j0VarO = n2Var.O();
            if (j0VarO != null) {
                oc.k.d(j0VarO, null, oc.l0.UNDISPATCHED, new c(n2Var, null), 1, null);
            }
            n2Var.m0();
            return y8.n0.f23721a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y8.n0 O(n2 n2Var) {
            n2Var.t0();
            return y8.n0.f23721a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y8.n0 P(n2 n2Var) {
            n2Var.t();
            return y8.n0.f23721a;
        }

        @Override // l9.p
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public final Object u(Object obj, Object obj2) {
            return ((l) a((oc.j0) obj, (c9.e) obj2)).z(y8.n0.f23721a);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return n2.this.new l(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            h1.l.a aVar;
            final n2 n2Var;
            h1.l lVarD;
            l9.l lVarG;
            h1.l lVar;
            l9.a aVar2;
            l9.a aVar3;
            Object objF = d9.b.f();
            int i10 = this.A;
            if (i10 == 0) {
                y8.y.b(obj);
                aVar = h1.l.f11412e;
                n2Var = n2.this;
                lVarD = aVar.d();
                lVarG = lVarD != null ? lVarD.g() : null;
                h1.l lVarE = aVar.e(lVarD);
                try {
                    l9.a aVar4 = n2Var.v() ? new l9.a() { // from class: p0.o2
                        @Override // l9.a
                        public final Object b() {
                            return n2.l.L(n2Var);
                        }
                    } : null;
                    l9.a aVar5 = n2Var.w() ? new l9.a() { // from class: p0.p2
                        @Override // l9.a
                        public final Object b() {
                            return n2.l.M(n2Var);
                        }
                    } : null;
                    this.f15660t = aVar;
                    this.f15661u = n2Var;
                    this.f15662v = lVarD;
                    this.f15663w = lVarG;
                    this.f15664x = lVarE;
                    this.f15665y = aVar4;
                    this.f15666z = aVar5;
                    this.A = 1;
                    if (n2Var.S0(this) == objF) {
                        return objF;
                    }
                    lVar = lVarE;
                    aVar2 = aVar4;
                    aVar3 = aVar5;
                } catch (Throwable th) {
                    th = th;
                    lVar = lVarE;
                    aVar.l(lVarD, lVar, lVarG);
                    throw __r977Rethrow(th);
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l9.a aVar6 = (l9.a) this.f15666z;
                l9.a aVar7 = (l9.a) this.f15665y;
                lVar = (h1.l) this.f15664x;
                lVarG = (l9.l) this.f15663w;
                lVarD = (h1.l) this.f15662v;
                n2Var = (n2) this.f15661u;
                aVar = (h1.l.a) this.f15660t;
                try {
                    y8.y.b(obj);
                    aVar3 = aVar6;
                    aVar2 = aVar7;
                } catch (Throwable th2) {
                    aVar.l(lVarD, lVar, lVarG);
                    throw th2;
                }
            }
            l9.a aVar8 = n2Var.x() ? new l9.a() { // from class: p0.q2
                @Override // l9.a
                public final Object b() {
                    return n2.l.N(n2Var);
                }
            } : null;
            l9.a aVar9 = n2Var.y() ? new l9.a() { // from class: p0.r2
                @Override // l9.a
                public final Object b() {
                    return n2.l.O(n2Var);
                }
            } : null;
            l9.a aVar10 = n2Var.u() ? new l9.a() { // from class: p0.s2
                @Override // l9.a
                public final Object b() {
                    return n2.l.P(n2Var);
                }
            } : null;
            m4 m4VarF0 = n2Var.f0();
            if (m4VarF0 != null) {
                m4VarF0.b(n2Var.M(), aVar2, aVar8, aVar3, aVar9, aVar10);
            }
            y8.n0 n0Var = y8.n0.f23721a;
            aVar.l(lVarD, lVar, lVarG);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public final class m implements e2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f15673a = true;

        m() {
        }

        private final void f() {
            n2.this.z0(null);
            n2.this.x0(null);
            n2.this.T0(true);
            boolean zH = t2.v2.h(n2.this.k0().k());
            n2.this.D0(zH ? z0.Cursor : z0.Selection);
            __NativeAlias_p1_98c4c2 p1VarE0 = n2.this.e0();
            if (p1VarE0 != null) {
                p1VarE0.W(!zH && u2.e(n2.this, true));
            }
            __NativeAlias_p1_98c4c2 p1VarE1 = n2.this.e0();
            if (p1VarE1 != null) {
                p1VarE1.V(!zH && u2.e(n2.this, false));
            }
            __NativeAlias_p1_98c4c2 p1VarE2 = n2.this.e0();
            if (p1VarE2 != null) {
                p1VarE2.T(zH && u2.e(n2.this, true));
            }
            if (this.f15673a) {
                n2 n2Var = n2.this;
                n2Var.p0(n2Var.f15621q);
            }
            n2.this.f15621q = null;
        }

        @Override // e2
        public void a(long j10) {
        }

        @Override // e2
        public void b(long j10) {
            long j11;
            d0.r3 r3VarN;
            d0.r3 r3VarN2;
            if (n2.this.T() && n2.this.R() == null) {
                n2.this.z0(y0.SelectionEnd);
                n2.this.f15625u = -1;
                this.f15673a = true;
                n2.this.m0();
                __NativeAlias_p1_98c4c2 p1VarE0 = n2.this.e0();
                if (p1VarE0 == null || (r3VarN2 = p1VarE0.n()) == null || !r3VarN2.g(j10)) {
                    j11 = j10;
                    __NativeAlias_p1_98c4c2 p1VarE1 = n2.this.e0();
                    if (p1VarE1 != null && (r3VarN = p1VarE1.n()) != null) {
                        n2 n2Var = n2.this;
                        int iA = n2Var.b0().a(d0.r3.e(r3VarN, j11, false, 2, null));
                        y2.w0 w0VarC = n2Var.C(n2Var.k0().i(), t2.w2.b(iA, iA));
                        n2Var.H(false);
                        y1.a aVarX = n2Var.X();
                        if (aVarX != null) {
                            aVarX.a(y1.b.f23396a.j());
                        }
                        n2Var.c0().m(w0VarC);
                        n2Var.F0(t2.v2.b(w0VarC.k()));
                    }
                    this.f15673a = false;
                } else {
                    if (n2.this.k0().l().length() == 0) {
                        return;
                    }
                    n2.this.H(false);
                    n2 n2Var2 = n2.this;
                    j11 = j10;
                    n2.this.f15621q = t2.v2.b(n2Var2.U0(y2.w0.h(n2Var2.k0(), null, t2.v2.f19282b.a(), null, 5, null), j10, true, false, __NativeAlias_x0_f187ce.f15747a.n(), true));
                }
                n2.this.D0(z0.None);
                n2.this.f15620p = j11;
                n2 n2Var3 = n2.this;
                n2Var3.x0(q1.e.d(n2Var3.f15620p));
                n2.this.f15622r = q1.e.f16606b.c();
            }
        }

        @Override // e2
        public void c() {
            f();
        }

        @Override // e2
        public void d() {
        }

        /* JADX WARN: Code duplicated, block: B:21:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:23:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:24:0x00c4  */
        @Override // e2
        public void e(long j10) {
            d0.r3 r3VarN;
            n2 n2Var;
            t2.v2 v2Var;
            int iD;
            long jU0;
            if (!n2.this.T() || n2.this.k0().l().length() == 0) {
                return;
            }
            n2 n2Var2 = n2.this;
            n2Var2.f15622r = q1.e.q(n2Var2.f15622r, j10);
            __NativeAlias_p1_98c4c2 p1VarE0 = n2.this.e0();
            if (p1VarE0 != null && (r3VarN = p1VarE0.n()) != null) {
                n2 n2Var3 = n2.this;
                n2Var3.x0(q1.e.d(q1.e.q(n2Var3.f15620p, n2Var3.f15622r)));
                if (n2Var3.f15621q == null) {
                    q1.e eVarP = n2Var3.P();
                    m9.t.b(eVarP);
                    if (r3VarN.g(eVarP.t())) {
                        n2Var = n2Var3;
                        v2Var = n2Var.f15621q;
                        if (v2Var != null) {
                            iD = t2.v2.n(v2Var.r());
                        } else {
                            iD = r3VarN.d(n2Var.f15620p, false);
                        }
                        q1.e eVarP2 = n2Var.P();
                        m9.t.b(eVarP2);
                        int iD2 = r3VarN.d(eVarP2.t(), false);
                        if (n2Var.f15621q != null && iD == iD2) {
                            return;
                        }
                        y2.w0 w0VarK0 = n2Var.k0();
                        q1.e eVarP3 = n2Var.P();
                        m9.t.b(eVarP3);
                        jU0 = n2Var.U0(w0VarK0, eVarP3.t(), false, false, __NativeAlias_x0_f187ce.f15747a.n(), true);
                    } else {
                        int iA = n2Var3.b0().a(d0.r3.e(r3VarN, n2Var3.f15620p, false, 2, null));
                        y2.m0 m0VarB0 = n2Var3.b0();
                        q1.e eVarP4 = n2Var3.P();
                        m9.t.b(eVarP4);
                        __NativeAlias_x0_f187ce x0VarL = iA == m0VarB0.a(d0.r3.e(r3VarN, eVarP4.t(), false, 2, null)) ? __NativeAlias_x0_f187ce.f15747a.l() : __NativeAlias_x0_f187ce.f15747a.n();
                        y2.w0 w0VarK1 = n2Var3.k0();
                        q1.e eVarP5 = n2Var3.P();
                        m9.t.b(eVarP5);
                        n2Var = n2Var3;
                        jU0 = n2Var.U0(w0VarK1, eVarP5.t(), false, false, x0VarL, true);
                    }
                } else {
                    n2Var = n2Var3;
                    v2Var = n2Var.f15621q;
                    if (v2Var != null) {
                        iD = t2.v2.n(v2Var.r());
                    } else {
                        iD = r3VarN.d(n2Var.f15620p, false);
                    }
                    q1.e eVarP6 = n2Var.P();
                    m9.t.b(eVarP6);
                    int iD3 = r3VarN.d(eVarP6.t(), false);
                    if (n2Var.f15621q != null) {
                    }
                    y2.w0 w0VarK2 = n2Var.k0();
                    q1.e eVarP7 = n2Var.P();
                    m9.t.b(eVarP7);
                    jU0 = n2Var.U0(w0VarK2, eVarP7.t(), false, false, __NativeAlias_x0_f187ce.f15747a.n(), true);
                }
                if (!t2.v2.f(jU0, n2Var.f15621q)) {
                    this.f15673a = false;
                }
            }
            n2.this.T0(false);
        }

        @Override // e2
        public void onCancel() {
            f();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class n extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f15675s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f15676t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f15678v;

        n(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f15676t = obj;
            this.f15678v |= IntCompanionObject.MIN_VALUE;
            return n2.this.S0(this);
        }
    }

    public n2(u3 u3Var) {
        this.f15605a = u3Var;
        Boolean bool = Boolean.TRUE;
        this.f15618n = a5.f(bool, a5.n());
        this.f15619o = a5.f(bool, a5.n());
        q1.e.a aVar = q1.e.f16606b;
        this.f15620p = aVar.c();
        this.f15622r = aVar.c();
        this.f15623s = a5.f(null, a5.n());
        this.f15624t = a5.f(null, a5.n());
        this.f15625u = -1;
        this.f15626v = new y2.w0((String) null, 0L, (t2.v2) null, 7, (m9.k) null);
        this.f15629y = a5.f(null, a5.n());
        this.f15630z = new j0.i();
        this.A = new m();
        this.B = new i();
    }

    public static /* synthetic */ oc.q1 B(n2 n2Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return n2Var.A(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final y2.w0 C(t2.e eVar, long j10) {
        return new y2.w0(eVar, j10, (t2.v2) null, 4, (m9.k) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D0(z0 z0Var) {
        __NativeAlias_p1_98c4c2 p1Var = this.f15608d;
        if (p1Var != null) {
            if (p1Var.g() == z0Var) {
                p1Var = null;
            }
            if (p1Var != null) {
                p1Var.K(z0Var);
            }
        }
    }

    public static /* synthetic */ void G(n2 n2Var, q1.e eVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eVar = null;
        }
        n2Var.F(eVar);
    }

    public static /* synthetic */ void I(n2 n2Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        n2Var.H(z10);
    }

    private final androidx.compose.ui.platform.x1 K() {
        return (androidx.compose.ui.platform.x1) this.f15629y.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final q1.g M() {
        char c10;
        long j10;
        float fIntBitsToFloat;
        h2.q qVarM;
        t2.s2 s2VarF;
        q1.g gVarE;
        h2.q qVarM2;
        t2.s2 s2VarF2;
        q1.g gVarE2;
        h2.q qVarM3;
        h2.q qVarM4;
        __NativeAlias_p1_98c4c2 p1Var = this.f15608d;
        if (p1Var != null) {
            if (p1Var.D()) {
                p1Var = null;
            }
            if (p1Var != null) {
                int iB = this.f15606b.b(t2.v2.n(k0().k()));
                int iB2 = this.f15606b.b(t2.v2.i(k0().k()));
                __NativeAlias_p1_98c4c2 p1Var2 = this.f15608d;
                long jC = (p1Var2 == null || (qVarM4 = p1Var2.m()) == null) ? q1.e.f16606b.c() : qVarM4.h0(W(true));
                __NativeAlias_p1_98c4c2 p1Var3 = this.f15608d;
                long jC2 = (p1Var3 == null || (qVarM3 = p1Var3.m()) == null) ? q1.e.f16606b.c() : qVarM3.h0(W(false));
                __NativeAlias_p1_98c4c2 p1Var4 = this.f15608d;
                float fIntBitsToFloat2 = 0.0f;
                if (p1Var4 == null || (qVarM2 = p1Var4.m()) == null) {
                    c10 = ' ';
                    j10 = 4294967295L;
                    fIntBitsToFloat = 0.0f;
                } else {
                    d0.r3 r3VarN = p1Var.n();
                    c10 = ' ';
                    j10 = 4294967295L;
                    fIntBitsToFloat = Float.intBitsToFloat((int) (qVarM2.h0(q1.e.e((((long) Float.floatToRawIntBits((r3VarN == null || (s2VarF2 = r3VarN.f()) == null || (gVarE2 = s2VarF2.e(iB)) == null) ? 0.0f : gVarE2.k())) & 4294967295L) | (((long) Float.floatToRawIntBits(0.0f)) << 32))) & 4294967295L));
                }
                __NativeAlias_p1_98c4c2 p1Var5 = this.f15608d;
                if (p1Var5 != null && (qVarM = p1Var5.m()) != null) {
                    d0.r3 r3VarN2 = p1Var.n();
                    fIntBitsToFloat2 = Float.intBitsToFloat((int) (qVarM.h0(q1.e.e((((long) Float.floatToRawIntBits(0.0f)) << c10) | (((long) Float.floatToRawIntBits((r3VarN2 == null || (s2VarF = r3VarN2.f()) == null || (gVarE = s2VarF.e(iB2)) == null) ? 0.0f : gVarE.k())) & j10))) & j10));
                }
                int i10 = (int) (jC >> c10);
                int i11 = (int) (jC2 >> c10);
                return new q1.g(Math.min(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11)), Math.min(fIntBitsToFloat, fIntBitsToFloat2), Math.max(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11)), Math.max(Float.intBitsToFloat((int) (jC & j10)), Float.intBitsToFloat((int) (jC2 & j10))) + (f3.i.m(25) * p1Var.z().a().getDensity()));
            }
        }
        return q1.g.f16611e.a();
    }

    private final oc.q1 R0() {
        oc.j0 j0Var = this.f15613i;
        if (j0Var != null) {
            return oc.k.d(j0Var, null, oc.l0.UNDISPATCHED, new l(null), 1, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void T0(boolean z10) {
        __NativeAlias_p1_98c4c2 p1Var = this.f15608d;
        if (p1Var != null) {
            p1Var.U(z10);
        }
        if (z10) {
            Q0();
        } else {
            m0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long U0(y2.w0 w0Var, long j10, boolean z10, boolean z11, __NativeAlias_x0_f187ce x0Var, boolean z12) {
        d0.r3 r3VarN;
        int i10;
        y1.a aVar;
        __NativeAlias_p1_98c4c2 p1Var = this.f15608d;
        if (p1Var == null || (r3VarN = p1Var.n()) == null) {
            return t2.v2.f19282b.a();
        }
        long jB = t2.w2.b(this.f15606b.b(t2.v2.n(w0Var.k())), this.f15606b.b(t2.v2.i(w0Var.k())));
        boolean z13 = false;
        int iD = r3VarN.d(j10, false);
        int iN = (z11 || z10) ? iD : t2.v2.n(jB);
        int i11 = (!z11 || z10) ? iD : t2.v2.i(jB);
        j1 j1Var = this.f15627w;
        if (z10 || j1Var == null || (i10 = this.f15625u) == -1) {
            i10 = -1;
        }
        j1 j1VarB = l1.b(r3VarN.f(), iN, i11, i10, jB, z10, z11);
        if (!j1VarB.g(j1Var)) {
            return w0Var.k();
        }
        this.f15627w = j1VarB;
        this.f15625u = iD;
        r0 r0VarA = x0Var.a(j1VarB);
        long jB2 = t2.w2.b(this.f15606b.a(r0VarA.e().c()), this.f15606b.a(r0VarA.c().c()));
        if (t2.v2.g(jB2, w0Var.k())) {
            return w0Var.k();
        }
        boolean z14 = t2.v2.m(jB2) != t2.v2.m(w0Var.k()) && t2.v2.g(t2.w2.b(t2.v2.i(jB2), t2.v2.n(jB2)), w0Var.k());
        boolean z15 = t2.v2.h(jB2) && t2.v2.h(w0Var.k());
        if (z12 && w0Var.l().length() > 0 && !z14 && !z15 && (aVar = this.f15616l) != null) {
            aVar.a(y1.b.f23396a.j());
        }
        this.f15607c.m(C(w0Var.i(), jB2));
        this.f15628x = t2.v2.b(jB2);
        if (!z12) {
            T0(!t2.v2.h(jB2));
        }
        __NativeAlias_p1_98c4c2 p1Var2 = this.f15608d;
        if (p1Var2 != null) {
            p1Var2.M(z12);
        }
        __NativeAlias_p1_98c4c2 p1Var3 = this.f15608d;
        if (p1Var3 != null) {
            p1Var3.W(!t2.v2.h(jB2) && u2.e(this, true));
        }
        __NativeAlias_p1_98c4c2 p1Var4 = this.f15608d;
        if (p1Var4 != null) {
            p1Var4.V(!t2.v2.h(jB2) && u2.e(this, false));
        }
        __NativeAlias_p1_98c4c2 p1Var5 = this.f15608d;
        if (p1Var5 != null) {
            if (t2.v2.h(jB2) && u2.e(this, true)) {
                z13 = true;
            }
            p1Var5.T(z13);
        }
        return jB2;
    }

    private final boolean Y() {
        return !t2.v2.h(k0().k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static q1.g b(n2 n2Var, h2.q qVar) {
        return c(n2Var, qVar);
    }

    public static final q1.g c(n2 n2Var, h2.q qVar) {
        q1.g gVarM = n2Var.M();
        __NativeAlias_p1_98c4c2 p1Var = n2Var.f15608d;
        h2.q qVarM = p1Var != null ? p1Var.m() : null;
        if (qVarM != null) {
            return androidx.compose.foundation.text.contextmenu.modifier.f.b(gVarM, qVarM, qVar);
        }
        y.e.d("Required value was null.");
        throw new y8.k();
    }

    private final boolean n0() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p0(t2.v2 v2Var) {
        r rVar;
        t2.e eVarI0;
        String strH;
        oc.j0 j0Var;
        if (v2Var == null || (rVar = this.f15614j) == null || (eVarI0 = i0()) == null || (strH = eVarI0.h()) == null) {
            return;
        }
        y2.m0 m0Var = this.f15606b;
        long jB = t2.w2.b(m0Var.b(t2.v2.n(v2Var.r())), m0Var.b(t2.v2.i(v2Var.r())));
        if (strH.length() <= 0 || t2.v2.h(jB) || (j0Var = this.f15613i) == null) {
            return;
        }
        oc.k.d(j0Var, null, null, new h(rVar, strH, jB, v2Var, this, m0Var, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q0(c9.e eVar) {
        j jVar;
        String strH;
        t2.v2 v2Var;
        if (eVar instanceof j) {
            jVar = (j) eVar;
            int i10 = jVar.f15657u;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                jVar.f15657u = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                jVar = new j(eVar);
            }
        } else {
            jVar = new j(eVar);
        }
        Object obj = jVar.f15655s;
        Object objF = d9.b.f();
        int i11 = jVar.f15657u;
        if (i11 == 0) {
            y8.y.b(obj);
            t2.e eVarI0 = i0();
            if (eVarI0 != null && (strH = eVarI0.h()) != null && (v2Var = this.f15628x) != null) {
                long jR = v2Var.r();
                r rVar = this.f15614j;
                if (rVar != null) {
                    long jB = t2.w2.b(this.f15606b.b(t2.v2.n(jR)), this.f15606b.b(t2.v2.i(jR)));
                    jVar.f15657u = 1;
                    if (rVar.a(strH, jB, jVar) == objF) {
                        return objF;
                    }
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y8.y.b(obj);
        }
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 r0(y2.w0 w0Var) {
        return y8.n0.f23721a;
    }

    private final void u0(androidx.compose.ui.platform.x1 x1Var) {
        this.f15629y.setValue(x1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x0(q1.e eVar) {
        this.f15624t.setValue(eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z0(y0 y0Var) {
        this.f15623s.setValue(y0Var);
    }

    public final oc.q1 A(boolean z10) {
        oc.j0 j0Var = this.f15613i;
        if (j0Var != null) {
            return oc.k.d(j0Var, null, oc.l0.UNDISPATCHED, new d(z10, null), 1, null);
        }
        return null;
    }

    public final void A0(boolean z10) {
        this.f15618n.setValue(Boolean.valueOf(z10));
    }

    public final void B0(boolean z10) {
        this.f15619o.setValue(Boolean.valueOf(z10));
    }

    public final void C0(androidx.compose.ui.focus.k kVar) {
        this.f15617m = kVar;
    }

    public final e2 D() {
        return new e();
    }

    public final oc.q1 E() {
        oc.j0 j0Var = this.f15613i;
        if (j0Var != null) {
            return oc.k.d(j0Var, null, oc.l0.UNDISPATCHED, new f(null), 1, null);
        }
        return null;
    }

    public final void E0(y1.a aVar) {
        this.f15616l = aVar;
    }

    public final void F(q1.e eVar) {
        if (!t2.v2.h(k0().k())) {
            __NativeAlias_p1_98c4c2 p1Var = this.f15608d;
            d0.r3 r3VarN = p1Var != null ? p1Var.n() : null;
            y2.w0 w0VarH = y2.w0.h(k0(), null, t2.w2.a((eVar == null || r3VarN == null) ? t2.v2.k(k0().k()) : this.f15606b.a(d0.r3.e(r3VarN, eVar.t(), false, 2, null))), null, 5, null);
            this.f15607c.m(w0VarH);
            this.f15628x = t2.v2.b(w0VarH.k());
        }
        D0((eVar == null || k0().l().length() <= 0) ? z0.None : z0.Cursor);
        T0(false);
    }

    public final void F0(t2.v2 v2Var) {
        this.f15628x = v2Var;
    }

    public final void G0(y2.m0 m0Var) {
        this.f15606b = m0Var;
    }

    public final void H(boolean z10) {
        androidx.compose.ui.focus.k kVar;
        __NativeAlias_p1_98c4c2 p1Var = this.f15608d;
        if (p1Var != null && !p1Var.h() && (kVar = this.f15617m) != null) {
            androidx.compose.ui.focus.k.g(kVar, 0, 1, null);
        }
        this.f15626v = k0();
        T0(z10);
        D0(z0.Selection);
    }

    public final void H0(l9.l lVar) {
        this.f15607c = lVar;
    }

    public final void I0(r rVar) {
        this.f15614j = rVar;
    }

    public final void J() {
        T0(false);
        D0(z0.None);
    }

    public final void J0(l9.a aVar) {
        this.f15611g = aVar;
    }

    public final void K0(long j10) {
        __NativeAlias_p1_98c4c2 p1Var = this.f15608d;
        if (p1Var != null) {
            p1Var.S(j10);
        }
        __NativeAlias_p1_98c4c2 p1Var2 = this.f15608d;
        if (p1Var2 != null) {
            p1Var2.J(t2.v2.f19282b.a());
        }
        if (t2.v2.h(j10)) {
            return;
        }
        J();
    }

    public final androidx.compose.ui.platform.__NativeAlias_y1_7ca6ee L() {
        return this.f15612h;
    }

    public final void L0(__NativeAlias_p1_98c4c2 p1Var) {
        this.f15608d = p1Var;
    }

    public final void M0(m4 m4Var) {
        this.f15615k = m4Var;
    }

    public final k1.n N() {
        return !T() ? k1.n.f13140a : androidx.compose.foundation.text.contextmenu.modifier.f.a(androidx.compose.foundation.text.contextmenu.modifier.d.a(k1.n.f13140a, new a(null)), this.f15630z, new b(null), new c(null), new m2(this));
    }

    public final void N0(boolean z10) {
        this.C = z10;
    }

    public final oc.j0 O() {
        return this.f15613i;
    }

    public final void O0(y2.w0 w0Var) {
        this.f15609e.setValue(w0Var);
        this.f15628x = t2.v2.b(w0Var.k());
    }

    public final q1.e P() {
        return (q1.e) this.f15624t.getValue();
    }

    public final void P0(y2.h1 h1Var) {
        this.f15610f = h1Var;
    }

    public final long Q(f3.e eVar) {
        int iB = this.f15606b.b(t2.v2.n(k0().k()));
        __NativeAlias_p1_98c4c2 p1Var = this.f15608d;
        d0.r3 r3VarN = p1Var != null ? p1Var.n() : null;
        m9.t.b(r3VarN);
        t2.s2 s2VarF = r3VarN.f();
        q1.g gVarE = s2VarF.e(s9.g.l(iB, 0, s2VarF.l().j().length()));
        return q1.e.e((((long) Float.floatToRawIntBits(gVarE.h() + (eVar.R0(d0.__NativeAlias_h2_98c4c2.a()) / 2))) << 32) | (((long) Float.floatToRawIntBits(gVarE.e())) & 4294967295L));
    }

    public final void Q0() {
        __NativeAlias_p1_98c4c2 p1Var;
        h1.l.a aVar = h1.l.f11412e;
        h1.l lVarD = aVar.d();
        l9.l lVarG = lVarD != null ? lVarD.g() : null;
        h1.l lVarE = aVar.e(lVarD);
        try {
            if (T() && ((p1Var = this.f15608d) == null || p1Var.C())) {
                y8.n0 n0Var = y8.n0.f23721a;
                aVar.l(lVarD, lVarE, lVarG);
                if (u.c0.f19718d) {
                    this.f15630z.e();
                    return;
                } else {
                    R0();
                    return;
                }
            }
            aVar.l(lVarD, lVarE, lVarG);
        } catch (Throwable th) {
            aVar.l(lVarD, lVarE, lVarG);
            throw th;
        }
    }

    public final y0 R() {
        return (y0) this.f15623s.getValue();
    }

    public final boolean S() {
        return ((Boolean) this.f15618n.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object S0(c9.e eVar) {
        n nVar;
        androidx.compose.ui.platform.x1 x1Var;
        n2 n2Var;
        if (eVar instanceof n) {
            nVar = (n) eVar;
            int i10 = nVar.f15678v;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                nVar.f15678v = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                nVar = new n(eVar);
            }
        } else {
            nVar = new n(eVar);
        }
        Object objB = nVar.f15676t;
        Object objF = d9.b.f();
        int i11 = nVar.f15678v;
        if (i11 == 0) {
            y8.y.b(objB);
            androidx.compose.ui.platform.__NativeAlias_y1_7ca6ee y1Var = this.f15612h;
            if (y1Var != null) {
                nVar.f15675s = this;
                nVar.f15678v = 1;
                objB = y1Var.b(nVar);
                if (objB == objF) {
                    return objF;
                }
                x1Var = (androidx.compose.ui.platform.x1) objB;
                n2Var = this;
            } else {
                x1Var = null;
                n2Var = this;
            }
            n2Var.u0(x1Var);
            return y8.n0.f23721a;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        n2Var = (n2) nVar.f15675s;
        y8.y.b(objB);
        x1Var = (androidx.compose.ui.platform.x1) objB;
        n2Var.u0(x1Var);
        return y8.n0.f23721a;
    }

    public final boolean T() {
        return ((Boolean) this.f15619o.getValue()).booleanValue();
    }

    public final androidx.compose.ui.focus.k U() {
        return this.f15617m;
    }

    public final float V(boolean z10) {
        d0.r3 r3VarN;
        t2.s2 s2VarF;
        int iN = z10 ? t2.v2.n(k0().k()) : t2.v2.i(k0().k());
        __NativeAlias_p1_98c4c2 p1Var = this.f15608d;
        if (p1Var == null || (r3VarN = p1Var.n()) == null || (s2VarF = r3VarN.f()) == null) {
            return 0.0f;
        }
        return d0.q3.b(s2VarF, iN);
    }

    public final long W(boolean z10) {
        d0.r3 r3VarN;
        t2.s2 s2VarF;
        __NativeAlias_p1_98c4c2 p1Var = this.f15608d;
        if (p1Var == null || (r3VarN = p1Var.n()) == null || (s2VarF = r3VarN.f()) == null) {
            return q1.e.f16606b.b();
        }
        t2.e eVarI0 = i0();
        if (eVarI0 == null) {
            return q1.e.f16606b.b();
        }
        if (!m9.t.a(eVarI0.h(), s2VarF.l().j().h())) {
            return q1.e.f16606b.b();
        }
        long jK = k0().k();
        return r3.b(s2VarF, this.f15606b.b(z10 ? t2.v2.n(jK) : t2.v2.i(jK)), z10, t2.v2.m(k0().k()));
    }

    public final y1.a X() {
        return this.f15616l;
    }

    public final t2.v2 Z() {
        return this.f15628x;
    }

    public final p a0() {
        return this.B;
    }

    public final y2.m0 b0() {
        return this.f15606b;
    }

    public final l9.l c0() {
        return this.f15607c;
    }

    public final r d0() {
        return this.f15614j;
    }

    public final __NativeAlias_p1_98c4c2 e0() {
        return this.f15608d;
    }

    public final m4 f0() {
        return this.f15615k;
    }

    public final boolean g0() {
        if (u.c0.f19718d) {
            return this.C;
        }
        m4 m4Var = this.f15615k;
        return (m4Var != null ? m4Var.c() : null) == o4.Shown;
    }

    public final e2 h0() {
        return this.A;
    }

    public final t2.e i0() {
        d0.c2 c2VarZ;
        __NativeAlias_p1_98c4c2 p1Var = this.f15608d;
        if (p1Var == null || (c2VarZ = p1Var.z()) == null) {
            return null;
        }
        return c2VarZ.k();
    }

    public final u3 j0() {
        return this.f15605a;
    }

    public final y2.w0 k0() {
        return (y2.w0) this.f15609e.getValue();
    }

    public final e2 l0(boolean z10) {
        return new g(z10);
    }

    public final void m0() {
        m4 m4Var;
        if (u.c0.f19718d) {
            this.f15630z.b();
            return;
        }
        m4 m4Var2 = this.f15615k;
        if ((m4Var2 != null ? m4Var2.c() : null) != o4.Shown || (m4Var = this.f15615k) == null) {
            return;
        }
        m4Var.a();
    }

    public final boolean o0() {
        return !m9.t.a(this.f15626v.l(), k0().l());
    }

    public final oc.q1 s0() {
        oc.j0 j0Var = this.f15613i;
        if (j0Var != null) {
            return oc.k.d(j0Var, null, oc.l0.UNDISPATCHED, new k(null), 1, null);
        }
        return null;
    }

    public final void t() {
        l9.a aVar = this.f15611g;
        if (aVar != null) {
            aVar.b();
        }
    }

    public final void t0() {
        y2.w0 w0VarC = C(k0().i(), t2.w2.b(0, k0().l().length()));
        this.f15607c.m(w0VarC);
        this.f15628x = t2.v2.b(w0VarC.k());
        this.f15626v = y2.w0.h(this.f15626v, null, w0VarC.k(), null, 5, null);
        H(true);
    }

    public final boolean u() {
        return S() && t2.v2.h(k0().k());
    }

    public final boolean v() {
        return Y() && !n0();
    }

    public final void v0(androidx.compose.ui.platform.__NativeAlias_y1_7ca6ee y1Var) {
        this.f15612h = y1Var;
    }

    public final boolean w() {
        return Y() && S() && !n0();
    }

    public final void w0(oc.j0 j0Var) {
        this.f15613i = j0Var;
    }

    public final boolean x() {
        androidx.compose.ui.platform.x1 x1VarK;
        return S() && (x1VarK = K()) != null && y.b.c(x1VarK);
    }

    public final boolean y() {
        return t2.v2.j(k0().k()) != k0().l().length();
    }

    public final void y0(long j10) {
        __NativeAlias_p1_98c4c2 p1Var = this.f15608d;
        if (p1Var != null) {
            p1Var.J(j10);
        }
        __NativeAlias_p1_98c4c2 p1Var2 = this.f15608d;
        if (p1Var2 != null) {
            p1Var2.S(t2.v2.f19282b.a());
        }
        if (t2.v2.h(j10)) {
            return;
        }
        J();
    }

    public final void z() {
        __NativeAlias_p1_98c4c2 p1Var = this.f15608d;
        if (p1Var != null) {
            p1Var.J(t2.v2.f19282b.a());
        }
        __NativeAlias_p1_98c4c2 p1Var2 = this.f15608d;
        if (p1Var2 != null) {
            p1Var2.S(t2.v2.f19282b.a());
        }
    }
}
