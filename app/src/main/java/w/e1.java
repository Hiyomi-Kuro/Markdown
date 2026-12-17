package w;

import android.view.KeyEvent;
import j2.e2;
import j2.f2;
import j2.g2;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e1 extends z implements b2.e, j2.f2, j2.h, n0 {
    private u.__NativeAlias_h1_51e698 P;
    private __NativeAlias_b0_aff024 Q;
    private final boolean R;
    private final c2.c S;
    private final v0 T;
    private final m U;
    private final __NativeAlias_k1_aff024 V;
    private final __NativeAlias_z0_aff024 W;
    private final i X;
    private l9.p Y;
    private l9.p Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private i0 f20991a0;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f20992t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f20993u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ l9.p f20994v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ __NativeAlias_k1_aff024 f20995w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l9.p pVar, __NativeAlias_k1_aff024 k1Var, c9.e eVar) {
            super(2, eVar);
            this.f20994v = pVar;
            this.f20995w = k1Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y8.n0 F(m0 m0Var, __NativeAlias_k1_aff024 k1Var, o.b bVar) {
            m0Var.a(k1Var.F(bVar.a()), c2.f.f7005a.b());
            return y8.n0.f23721a;
        }

        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public final Object E(m0 m0Var, c9.e eVar) {
            return ((a) a(m0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public Object u(Object obj, Object obj2) {
            return E((m0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            a aVar = new a(this.f20994v, this.f20995w, eVar);
            aVar.f20993u = obj;
            return aVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f20992t;
            if (i10 == 0) {
                y8.y.b(obj);
                final m0 m0Var = (m0) this.f20993u;
                l9.p pVar = this.f20994v;
                final __NativeAlias_k1_aff024 k1Var = this.f20995w;
                l9.l lVar = new l9.l() { // from class: w.d1
                    @Override // l9.l
                    public final Object m(Object obj2) {
                        return e1.a.F(m0Var, k1Var, (o.b) obj2);
                    }
                };
                this.f20992t = 1;
                if (pVar.u(lVar, this) == objF) {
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

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    /* synthetic */ class b extends m9.a implements l9.p {
        b(Object obj) {
            super(2, obj, e1.class, "onWheelScrollStopped", "onWheelScrollStopped-TH1AsA0(J)V", 4);
        }

        public final Object a(long j10, c9.e eVar) {
            return e1.R2((e1) this.f14389p, j10, eVar);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return a(((f3.a0) obj).n(), (c9.e) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends e9.m implements l9.p {

        final e1 f20997u;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f20996t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ long f20998v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(e1 e1Var, long j10, c9.e eVar) {
            super(2, eVar);
            this.f20997u = e1Var;
            this.f20998v = j10;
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
            return new c(this.f20997u,this.f20998v, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f20996t;
            if (i10 == 0) {
                y8.y.b(obj);
                __NativeAlias_k1_aff024 k1Var = this.f20997u.V;
                long j10 = this.f20998v;
                this.f20996t = 1;
                if (k1Var.x(j10, false, this) == objF) {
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

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends e9.m implements l9.p {

        final e1 f21000u;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f20999t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ long f21001v;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f21002t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private /* synthetic */ Object f21003u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ long f21004v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(long j10, c9.e eVar) {
                super(2, eVar);
                this.f21004v = j10;
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object D(m0 m0Var, c9.e eVar) {
                return ((a) a(m0Var, eVar)).z(y8.n0.f23721a);
            }

            @Override // l9.p
            public Object u(Object obj, Object obj2) {
                return D((m0) obj, (c9.e) obj2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                a aVar = new a(this.f21004v, eVar);
                aVar.f21003u = obj;
                return aVar;
            }

            @Override // e9.a
            public final Object z(Object obj) {
                d9.b.f();
                if (this.f21002t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
                ((m0) this.f21003u).b(this.f21004v, c2.f.f7005a.b());
                return y8.n0.f23721a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(e1 e1Var, long j10, c9.e eVar) {
            super(2, eVar);
            this.f21000u = e1Var;
            this.f21001v = j10;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((d) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public Object u(Object obj, Object obj2) {
            return D((oc.j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new d(this.f21000u,this.f21001v, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f20999t;
            if (i10 == 0) {
                y8.y.b(obj);
                __NativeAlias_k1_aff024 k1Var = this.f21000u.V;
                u.a1 a1Var = u.a1.UserInput;
                a aVar = new a(this.f21001v, null);
                this.f20999t = 1;
                if (k1Var.C(a1Var, aVar, this) == objF) {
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

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e extends e9.m implements l9.p {

        final e1 f21006u;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f21005t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ long f21007v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(e1 e1Var, long j10, c9.e eVar) {
            super(2, eVar);
            this.f21006u = e1Var;
            this.f21007v = j10;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((e) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public Object u(Object obj, Object obj2) {
            return D((oc.j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new e(this.f21006u,this.f21007v, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f21005t;
            if (i10 == 0) {
                y8.y.b(obj);
                __NativeAlias_k1_aff024 k1Var = this.f21006u.V;
                long j10 = this.f21007v;
                this.f21005t = 1;
                if (k1Var.x(j10, true, this) == objF) {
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

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class f extends e9.m implements l9.p {

        final e1 f21009u;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f21008t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ float f21010v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ float f21011w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(e1 e1Var, float f10, float f11, c9.e eVar) {
            super(2, eVar);
            this.f21009u = e1Var;
            this.f21010v = f10;
            this.f21011w = f11;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((f) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public Object u(Object obj, Object obj2) {
            return D((oc.j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new f(this.f21009u,this.f21010v, this.f21011w, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f21008t;
            if (i10 == 0) {
                y8.y.b(obj);
                __NativeAlias_k1_aff024 k1Var = this.f21009u.V;
                float f10 = this.f21010v;
                float f11 = this.f21011w;
                long jE = q1.e.e((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L));
                this.f21008t = 1;
                if (androidx.compose.foundation.gestures.a.n(k1Var, jE, this) == objF) {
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

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class g extends e9.m implements l9.p {

        final e1 f21014v;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f21012t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ long f21013u;

        g(e1 e1Var, c9.e eVar) {
            super(2, eVar);
            this.f21014v = e1Var;
        }

        public final Object D(long j10, c9.e eVar) {
            return ((g) a(q1.e.d(j10), eVar)).z(y8.n0.f23721a);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            g gVar = new g(this.f21014v,eVar);
            gVar.f21013u = ((q1.e) obj).t();
            return gVar;
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D(((q1.e) obj).t(), (c9.e) obj2);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f21012t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
                return obj;
            }
            y8.y.b(obj);
            long j10 = this.f21013u;
            __NativeAlias_k1_aff024 k1Var = this.f21014v.V;
            this.f21012t = 1;
            Object objN = androidx.compose.foundation.gestures.a.n(k1Var, j10, this);
            return objN == objF ? objF : objN;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e1(g1 g1Var, u.__NativeAlias_h1_51e698 h1Var, __NativeAlias_b0_aff024 b0Var, o0 o0Var, boolean z10, boolean z11, x.l lVar, w.f fVar) {
        super(androidx.compose.foundation.gestures.a.f(), z10, lVar, o0Var);
        this.R = false;
        this.P = h1Var;
        this.Q = b0Var;
        c2.c cVar = new c2.c();
        this.S = cVar;
        this.T = (v0) e2(new v0(z10));
        m mVar = new m(r.f.c(androidx.compose.foundation.gestures.a.i()), null, 2, null);
        this.U = mVar;
        u.__NativeAlias_h1_51e698 h1Var2 = this.P;
        __NativeAlias_b0_aff024 b0Var2 = this.Q;
        __NativeAlias_k1_aff024 k1Var = new __NativeAlias_k1_aff024(g1Var, h1Var2, b0Var2 == null ? mVar : b0Var2, o0Var, z11, cVar, this, new l9.a() { // from class: w.a1
            @Override // l9.a
            public final Object b() {
                return Boolean.valueOf(e1.T2(e1.this));
            }
        });
        this.V = k1Var;
        __NativeAlias_z0_aff024 z0Var = new __NativeAlias_z0_aff024(k1Var, z10);
        this.W = z0Var;
        i iVar = (i) e2(new i(o0Var, k1Var, z11, fVar));
        this.X = iVar;
        e2(c2.e.c(z0Var, cVar));
        e2(androidx.compose.ui.focus.p.b(androidx.compose.ui.focus.t.f2386a.b(), null, 2, null));
        e2(new b0.e(iVar));
        e2(new u.l0(new l9.l() { // from class: w.b1
            @Override // l9.l
            public final Object m(Object obj) {
                return e1.M2(e1.this, (h2.q) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 M2(e1 e1Var, h2.q qVar) {
        e1Var.X.y2(qVar);
        return y8.n0.f23721a;
    }

    private final void P2() {
        this.Y = null;
        this.Z = null;
    }

    private final void Q2() {
        if (this.f20991a0 == null) {
            this.f20991a0 = new i0(this.V, w.b.a(this), new b(this), j2.l.l(this));
        }
        i0 i0Var = this.f20991a0;
        if (i0Var != null) {
            i0Var.y(B1());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ Object R2(e1 e1Var, long j10, c9.e eVar) {
        e1Var.S2(j10);
        return y8.n0.f23721a;
    }

    private final void S2(long j10) {
        oc.k.d(this.S.e(), null, null, new e(this, j10, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean T2(e1 e1Var) {
        return e1Var.I1();
    }

    private final void U2() {
        this.Y = new l9.p() { // from class: w.c1
            @Override // l9.p
            public final Object u(Object obj, Object obj2) {
                return Boolean.valueOf(e1.V2(e1.this, ((Float) obj).floatValue(), ((Float) obj2).floatValue()));
            }
        };
        this.Z = new g(this, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean V2(e1 e1Var, float f10, float f11) {
        oc.k.d(e1Var.B1(), null, null, new f(e1Var, f10, f11, null), 3, null);
        return true;
    }

    private final void X2() {
        if (I1()) {
            this.U.e(j2.l.l(this));
        }
    }

    @Override // w.z
    public void B2(long j10) {
    }

    @Override // w.z
    public void C2(long j10) {
        oc.k.d(this.S.e(), null, null, new c(this, j10, null), 3, null);
    }

    @Override // w.n0
    public void D0(long j10) {
        if (I1()) {
            j2.l.e(this, j10);
        }
    }

    @Override // k1.n.c
    public boolean G1() {
        return this.R;
    }

    @Override // w.z
    public boolean G2() {
        return this.V.E();
    }

    @Override // j2.f2
    public /* synthetic */ boolean L() {
        return e2.c(this);
    }

    @Override // k1.n.c
    public void L1() {
        X2();
        i0 i0Var = this.f20991a0;
        if (i0Var != null) {
            i0Var.D(j2.l.l(this));
        }
    }

    @Override // k1.n.c
    public void M1() {
        s0();
        X2();
        i0 i0Var = this.f20991a0;
        if (i0Var != null) {
            i0Var.D(j2.l.l(this));
        }
    }

    @Override // b2.e
    public boolean N(KeyEvent keyEvent) {
        return false;
    }

    public final void W2(g1 g1Var, o0 o0Var, u.__NativeAlias_h1_51e698 h1Var, boolean z10, boolean z11, __NativeAlias_b0_aff024 b0Var, x.l lVar, w.f fVar) {
        boolean z12;
        if (z2() != z10) {
            this.W.a(z10);
            this.T.f2(z10);
            z12 = true;
        } else {
            z12 = false;
        }
        boolean zL = this.V.L(g1Var, o0Var, h1Var, z11, b0Var == null ? this.U : b0Var, this.S);
        this.X.B2(o0Var, z11, fVar);
        this.P = h1Var;
        this.Q = b0Var;
        I2(androidx.compose.foundation.gestures.a.f(), z10, lVar, this.V.w() ? o0.Vertical : o0.Horizontal, zL);
        if (z12) {
            P2();
            g2.b(this);
        }
    }

    @Override // j2.f2
    public void f0(q2.b0 b0Var) {
        if (z2() && (this.Y == null || this.Z == null)) {
            U2();
        }
        l9.p pVar = this.Y;
        if (pVar != null) {
            q2.z.B(b0Var, null, pVar, 1, null);
        }
        l9.p pVar2 = this.Z;
        if (pVar2 != null) {
            q2.z.C(b0Var, pVar2);
        }
    }

    @Override // w.z, j2.a2
    public void l0(d2.r rVar, d2.t tVar, long j10) {
        List listC = rVar.c();
        int size = listC.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((Boolean) y2().m((d2.d0) listC.get(i10))).booleanValue()) {
                super.l0(rVar, tVar, j10);
                break;
            }
        }
        if (z2()) {
            if (tVar == d2.t.Initial && d2.v.i(rVar.f(), d2.v.f9169a.f())) {
                Q2();
            }
            i0 i0Var = this.f20991a0;
            if (i0Var != null) {
                i0Var.x(rVar, tVar, j10);
            }
        }
    }

    @Override // b2.e
    public boolean m0(KeyEvent keyEvent) {
        long jE;
        if (!z2()) {
            return false;
        }
        long jA = b2.d.a(keyEvent);
        b2.a.C0101a c0101a = b2.a.f6028a;
        if ((!b2.a.q(jA, c0101a.l()) && !b2.a.q(b2.d.a(keyEvent), c0101a.m())) || !b2.c.e(b2.d.b(keyEvent), b2.c.f6185a.a()) || b2.d.e(keyEvent)) {
            return false;
        }
        if (this.V.w()) {
            int iU2 = (int) (this.X.u2() & 4294967295L);
            jE = q1.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(b2.a.q(b2.d.a(keyEvent), c0101a.m()) ? iU2 : -iU2)) & 4294967295L));
        } else {
            int iU3 = (int) (this.X.u2() >> 32);
            jE = q1.e.e((((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(b2.a.q(b2.d.a(keyEvent), c0101a.m()) ? iU3 : -iU3)) << 32));
        }
        oc.k.d(B1(), null, null, new d(this, jE, null), 3, null);
        return true;
    }

    @Override // j2.f2
    public /* synthetic */ boolean s1() {
        return e2.b(this);
    }

    @Override // j2.f2
    public /* synthetic */ boolean t0() {
        return e2.a(this);
    }

    @Override // w.z
    public Object x2(l9.p pVar, c9.e eVar) {
        __NativeAlias_k1_aff024 k1Var = this.V;
        Object objC = k1Var.C(u.a1.UserInput, new a(pVar, k1Var, null), eVar);
        return objC == d9.b.f() ? objC : y8.n0.f23721a;
    }
}
