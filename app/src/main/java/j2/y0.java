package j2;

import g2.__NativeProbeChecks;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class y0 extends androidx.compose.ui.layout.s implements h2.b0, j2.b, c1 {
    private boolean A;
    private boolean B;
    private f3.b C;
    private float E;
    private l9.l F;
    private u1.c G;
    private boolean L;
    private boolean O;
    private boolean P;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final s0 f12648u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f12649v;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f12653z;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f12650w = IntCompanionObject.MAX_VALUE;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f12651x = IntCompanionObject.MAX_VALUE;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private n0.g f12652y = n0.g.NotUsed;
    private long D = f3.p.f10005b.b();
    private a H = a.IsNotPlaced;
    private final j2.a I = new v0(this);
    private final z0.c J = new z0.c(new y0[16], 0);
    private boolean K = true;
    private boolean M = true;
    private Object N;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private enum a {
        IsPlacedInLookahead,
        IsPlacedInApproach,
        IsNotPlaced;


        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final /* synthetic */ f9.a f12658t = f9.b.a(a.values());
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f12660b;

        static {
            int[] iArr = new int[n0.e.values().length];
            try {
                iArr[n0.e.LookaheadMeasuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n0.e.Measuring.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[n0.e.LayingOut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[n0.e.LookaheadLayingOut.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f12659a = iArr;
            int[] iArr2 = new int[n0.g.values().length];
            try {
                iArr2[n0.g.InMeasureBlock.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[n0.g.InLayoutBlock.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            f12660b = iArr2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends m9.v implements l9.a {
        final /* synthetic */ y0 f12661q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ __NativeAlias_x0_bf2635 f12662r;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends m9.v implements l9.l {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final a f12663q = new a();

            a() {
                super(1);
            }

            public final void a(j2.b bVar) {
                bVar.h().t(false);
            }

            @Override // l9.l
            public /* bridge */ /* synthetic */ Object m(Object obj) {
                a((j2.b) obj);
                return y8.n0.f23721a;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class b extends m9.v implements l9.l {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final b f12664q = new b();

            b() {
                super(1);
            }

            public final void a(j2.b bVar) {
                bVar.h().q(bVar.h().l());
            }

            @Override // l9.l
            public /* bridge */ /* synthetic */ Object m(Object obj) {
                a((j2.b) obj);
                return y8.n0.f23721a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(y0 y0Var, __NativeAlias_x0_bf2635 x0Var) {
            super(0);
            this.f12661q = y0Var;
            this.f12662r = x0Var;
        }

        public final void a() {
            this.f12661q.d1();
            this.f12661q.Q(a.f12663q);
            __NativeAlias_x0_bf2635 x0VarR2 = this.f12661q.L().r2();
            if (x0VarR2 != null) {
                boolean zD1 = x0VarR2.D1();
                List listP = this.f12661q.n1().P();
                int size = listP.size();
                for (int i10 = 0; i10 < size; i10++) {
                    __NativeAlias_x0_bf2635 x0VarR3 = ((n0) listP.get(i10)).v0().r2();
                    if (x0VarR3 != null) {
                        x0VarR3.J1(zD1);
                    }
                }
            }
            this.f12662r.r1().i();
            __NativeAlias_x0_bf2635 x0VarR4 = this.f12661q.L().r2();
            if (x0VarR4 != null) {
                x0VarR4.D1();
                List listP2 = this.f12661q.n1().P();
                int size2 = listP2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    __NativeAlias_x0_bf2635 x0VarR5 = ((n0) listP2.get(i11)).v0().r2();
                    if (x0VarR5 != null) {
                        x0VarR5.J1(false);
                    }
                }
            }
            this.f12661q.Y0();
            this.f12661q.Q(b.f12664q);
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends m9.v implements l9.a {
        final /* synthetic */ y0 f12665q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ long f12666r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(y0 y0Var, long j10) {
            super(0);
            this.f12665q = y0Var;
            this.f12666r = j10;
        }

        public final void a() {
            __NativeAlias_x0_bf2635 x0VarR2 = this.f12665q.A1().r2();
            m9.t.b(x0VarR2);
            x0VarR2.T(this.f12666r);
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e extends m9.v implements l9.a {
        final /* synthetic */ y0 f12667q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ __NativeAlias_t1_bf2635 f12668r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ long f12669s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(y0 y0Var, __NativeAlias_t1_bf2635 t1Var, long j10) {
            super(0);
            this.f12667q = y0Var;
            this.f12668r = t1Var;
            this.f12669s = j10;
        }

        public final void a() {
            __NativeAlias_x0_bf2635 x0VarR2;
            androidx.compose.ui.layout.s.a aVarX1 = null;
            if (t0.a(this.f12667q.n1()) || this.f12667q.f12648u.h()) {
                __NativeAlias_h1_bf2635 h1VarY2 = this.f12667q.A1().y2();
                if (h1VarY2 != null) {
                    aVarX1 = h1VarY2.x1();
                }
            } else {
                __NativeAlias_h1_bf2635 h1VarY3 = this.f12667q.A1().y2();
                if (h1VarY3 != null && (x0VarR2 = h1VarY3.r2()) != null) {
                    aVarX1 = x0VarR2.x1();
                }
            }
            if (aVarX1 == null) {
                aVarX1 = this.f12668r.getPlacementScope();
            }
            y0 y0Var = this.f12667q;
            long j10 = this.f12669s;
            __NativeAlias_x0_bf2635 x0VarR3 = y0Var.A1().r2();
            m9.t.b(x0VarR3);
            androidx.compose.ui.layout.s.a.M(aVarX1, x0VarR3, j10, 0.0f, 2, null);
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class f extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final f f12670q = new f();

        f() {
            super(1);
        }

        public final void a(j2.b bVar) {
            bVar.h().u(false);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((j2.b) obj);
            return y8.n0.f23721a;
        }
    }

    public y0(s0 s0Var) {
        this.f12648u = s0Var;
        this.N = x1().Y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final __NativeAlias_h1_bf2635 A1() {
        return this.f12648u.z();
    }

    private final void G1() {
        a aVar = this.H;
        if (i1()) {
            this.H = a.IsPlacedInApproach;
        } else {
            this.H = a.IsPlacedInLookahead;
        }
        if (aVar != a.IsPlacedInLookahead && this.f12648u.t()) {
            n0.D1(n1(), true, false, false, 6, null);
        }
        z0.c cVarH0 = n1().H0();
        Object[] objArr = cVarH0.f24249p;
        int iN = cVarH0.n();
        for (int i10 = 0; i10 < iN; i10++) {
            n0 n0Var = (n0) objArr[i10];
            y0 y0VarI0 = n0Var.i0();
            if (y0VarI0 == null) {
                throw new IllegalArgumentException("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
            }
            if (y0VarI0.f12651x != Integer.MAX_VALUE) {
                y0VarI0.G1();
                n0Var.I1(n0Var);
            }
        }
    }

    private final void J1() {
        z0.c cVarH0 = n1().H0();
        Object[] objArr = cVarH0.f24249p;
        int iN = cVarH0.n();
        for (int i10 = 0; i10 < iN; i10++) {
            n0 n0Var = (n0) objArr[i10];
            if (n0Var.h0() && n0Var.p0() == n0.g.InMeasureBlock) {
                y0 y0VarU = n0Var.d0().u();
                m9.t.b(y0VarU);
                f3.b bVarK = n0Var.d0().k();
                m9.t.b(bVarK);
                if (y0VarU.P1(bVarK.q())) {
                    n0.D1(n1(), false, false, false, 7, null);
                }
            }
        }
    }

    private final void K1() {
        n0.g gVarA0;
        n0.D1(n1(), false, false, false, 7, null);
        n0 n0VarZ0 = n1().z0();
        if (n0VarZ0 == null || n1().a0() != n0.g.NotUsed) {
            return;
        }
        n0 n0VarN1 = n1();
        int i10 = b.f12659a[n0VarZ0.f0().ordinal()];
        if (i10 != 2) {
            gVarA0 = i10 != 3 ? n0VarZ0.a0() : n0.g.InLayoutBlock;
        } else {
            gVarA0 = n0.g.InMeasureBlock;
        }
        n0VarN1.P1(gVarA0);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException rethrow(Throwable throwable) throws T {
        throw (T) throwable;
    }

    private final void O1(long j10, float f10, l9.l lVar, u1.c cVar) throws Throwable {
        n0 n0VarN1 = n1();
        try {
            n0 n0VarZ0 = n1().z0();
            n0.e eVarF0 = n0VarZ0 != null ? n0VarZ0.f0() : null;
            n0.e eVar = n0.e.LookaheadLayingOut;
            if (eVarF0 == eVar) {
                this.f12648u.Q(false);
            }
            if (n1().w()) {
                __NativeProbeChecks.checkA("place is called on a deactivated node");
            }
            U1(eVar);
            this.A = true;
            this.P = false;
            if (!f3.p.f(j10, this.D)) {
                if (this.f12648u.p() || this.f12648u.q()) {
                    S1(true);
                }
                H1();
            }
            __NativeAlias_t1_bf2635 t1VarB = r0.b(n1());
            if (q1() || !u()) {
                this.f12648u.S(false);
                h().r(false);
                v1.c(t1VarB.getSnapshotObserver(), n1(), false, new e(this, t1VarB, j10), 2, null);
            } else {
                __NativeAlias_x0_bf2635 x0VarR2 = A1().r2();
                m9.t.b(x0VarR2);
                x0VarR2.V1(j10);
                M1();
            }
            this.D = j10;
            this.E = f10;
            this.F = lVar;
            this.G = cVar;
            U1(n0.e.Idle);
            y8.n0 n0Var = y8.n0.f23721a;
        } catch (Throwable th) {
            n0VarN1.L1(th);
            throw new y8.k();
        }
    }

    private final void S1(boolean z10) {
        this.f12648u.U(z10);
    }

    private final void T1(boolean z10) {
        this.f12648u.V(z10);
    }

    private final void U1(n0.e eVar) {
        this.f12648u.R(eVar);
    }

    private final void V1(boolean z10) {
        this.f12648u.W(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Y0() {
        z0.c cVarH0 = n1().H0();
        Object[] objArr = cVarH0.f24249p;
        int iN = cVarH0.n();
        for (int i10 = 0; i10 < iN; i10++) {
            y0 y0VarU = ((n0) objArr[i10]).d0().u();
            m9.t.b(y0VarU);
            int i11 = y0VarU.f12650w;
            int i12 = y0VarU.f12651x;
            if (i11 != i12 && i12 == Integer.MAX_VALUE) {
                y0VarU.F1(true);
            }
        }
    }

    private final void Z1(n0 n0Var) {
        n0.g gVar;
        n0 n0VarZ0 = n0Var.z0();
        if (n0VarZ0 == null) {
            this.f12652y = n0.g.NotUsed;
            return;
        }
        if (!(this.f12652y == n0.g.NotUsed || n0Var.M())) {
            __NativeProbeChecks.checkB("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
        }
        int i10 = b.f12659a[n0VarZ0.f0().ordinal()];
        if (i10 == 1 || i10 == 2) {
            gVar = n0.g.InMeasureBlock;
        } else {
            if (i10 != 3 && i10 != 4) {
                throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + n0VarZ0.f0());
            }
            gVar = n0.g.InLayoutBlock;
        }
        this.f12652y = gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d1() {
        this.f12648u.X(0);
        z0.c cVarH0 = n1().H0();
        Object[] objArr = cVarH0.f24249p;
        int iN = cVarH0.n();
        for (int i10 = 0; i10 < iN; i10++) {
            y0 y0VarU = ((n0) objArr[i10]).d0().u();
            m9.t.b(y0VarU);
            y0VarU.f12650w = y0VarU.f12651x;
            y0VarU.f12651x = IntCompanionObject.MAX_VALUE;
            if (y0VarU.f12652y == n0.g.InLayoutBlock) {
                y0VarU.f12652y = n0.g.NotUsed;
            }
        }
    }

    private final boolean i1() {
        return this.f12648u.h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final n0 n1() {
        return this.f12648u.l();
    }

    private final boolean q1() {
        return this.f12648u.r();
    }

    private final boolean r1() {
        return this.f12648u.s();
    }

    private final n0.e s1() {
        return this.f12648u.n();
    }

    @Override // h2.l
    public int B(int i10) {
        K1();
        __NativeAlias_x0_bf2635 x0VarR2 = A1().r2();
        m9.t.b(x0VarR2);
        return x0VarR2.B(i10);
    }

    public final boolean B1() {
        return this.A;
    }

    public final void C1(boolean z10) {
        n0 n0Var;
        n0 n0VarZ0 = n1().z0();
        n0.g gVarA0 = n1().a0();
        if (n0VarZ0 == null || gVarA0 == n0.g.NotUsed) {
            return;
        }
        do {
            n0Var = n0VarZ0;
            if (n0Var.a0() != gVarA0) {
                break;
            } else {
                n0VarZ0 = n0Var.z0();
            }
        } while (n0VarZ0 != null);
        int i10 = b.f12660b[gVarA0.ordinal()];
        if (i10 == 1) {
            if (n0Var.j0() != null) {
                n0.D1(n0Var, z10, false, false, 6, null);
                return;
            } else {
                n0.H1(n0Var, z10, false, false, 6, null);
                return;
            }
        }
        if (i10 != 2) {
            throw new IllegalStateException("Intrinsics isn't used by the parent");
        }
        if (n0Var.j0() != null) {
            n0Var.A1(z10);
        } else {
            n0Var.E1(z10);
        }
    }

    public final void D1() {
        this.M = true;
    }

    public final void E1() {
        S1(true);
        T1(true);
    }

    public final void F1(boolean z10) {
        if (z10 && i1()) {
            return;
        }
        if (z10 || i1()) {
            this.H = a.IsNotPlaced;
            z0.c cVarH0 = n1().H0();
            Object[] objArr = cVarH0.f24249p;
            int iN = cVarH0.n();
            for (int i10 = 0; i10 < iN; i10++) {
                y0 y0VarU = ((n0) objArr[i10]).d0().u();
                m9.t.b(y0VarU);
                y0VarU.F1(true);
            }
        }
    }

    @Override // j2.b
    public Map H() {
        if (!this.f12653z) {
            if (s1() == n0.e.LookaheadMeasuring) {
                h().s(true);
                if (h().g()) {
                    this.f12648u.E();
                }
            } else {
                h().r(true);
            }
        }
        __NativeAlias_x0_bf2635 x0VarR2 = L().r2();
        if (x0VarR2 != null) {
            x0VarR2.J1(true);
        }
        f0();
        __NativeAlias_x0_bf2635 x0VarR3 = L().r2();
        if (x0VarR3 != null) {
            x0VarR3.J1(false);
        }
        return h().h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.s
    public void H0(long j10, float f10, l9.l lVar) {
        try {
            O1(j10, f10, lVar, null);
        } catch (Throwable throwable) {
            throw y0.<RuntimeException>rethrow(throwable);
        }
    }

    public final void H1() {
        if (this.f12648u.d() > 0) {
            z0.c cVarH0 = n1().H0();
            Object[] objArr = cVarH0.f24249p;
            int iN = cVarH0.n();
            for (int i10 = 0; i10 < iN; i10++) {
                n0 n0Var = (n0) objArr[i10];
                s0 s0VarD0 = n0Var.d0();
                if ((s0VarD0.q() || s0VarD0.p()) && !s0VarD0.r()) {
                    n0.B1(n0Var, false, 1, null);
                }
                y0 y0VarU = s0VarD0.u();
                if (y0VarU != null) {
                    y0VarU.H1();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.s
    public void I0(long j10, float f10, u1.c cVar) {
        try {
            O1(j10, f10, null, cVar);
        } catch (Throwable throwable) {
            throw y0.<RuntimeException>rethrow(throwable);
        }
    }

    public final void I1() {
        this.H = a.IsPlacedInLookahead;
    }

    @Override // j2.b
    public __NativeAlias_h1_bf2635 L() {
        return n1().X();
    }

    public final void L1() {
        this.f12651x = IntCompanionObject.MAX_VALUE;
        this.f12650w = IntCompanionObject.MAX_VALUE;
        this.H = a.IsNotPlaced;
    }

    public final void M1() {
        this.P = true;
        n0 n0VarZ0 = n1().z0();
        if ((this.H != a.IsPlacedInLookahead && !i1()) || (this.H != a.IsPlacedInApproach && i1())) {
            G1();
            if (this.f12649v && n0VarZ0 != null) {
                n0.B1(n0VarZ0, false, 1, null);
            }
        }
        if (n0VarZ0 == null) {
            this.f12651x = 0;
        } else if (!this.f12649v && (n0VarZ0.f0() == n0.e.LayingOut || n0VarZ0.f0() == n0.e.LookaheadLayingOut)) {
            if (!(this.f12651x == Integer.MAX_VALUE)) {
                __NativeProbeChecks.checkB("Place was called on a node which was placed already");
            }
            this.f12651x = n0VarZ0.d0().x();
            s0 s0VarD0 = n0VarZ0.d0();
            s0VarD0.X(s0VarD0.x() + 1);
        }
        f0();
    }

    @Override // j2.b
    public j2.b N() {
        s0 s0VarD0;
        n0 n0VarZ0 = n1().z0();
        if (n0VarZ0 == null || (s0VarD0 = n0VarZ0.d0()) == null) {
            return null;
        }
        return s0VarD0.o();
    }

    public final void N1(long j10) {
        U1(n0.e.LookaheadMeasuring);
        V1(false);
        v1.g(r0.b(n1()).getSnapshotObserver(), n1(), false, new d(this, j10), 2, null);
        E1();
        if (t0.a(n1())) {
            x1().I1();
        } else {
            x1().J1();
        }
        U1(n0.e.Idle);
    }

    public final boolean P1(long j10) {
        long jC;
        n0 n0VarN1 = n1();
        try {
            if (n1().w()) {
                __NativeProbeChecks.checkA("measure is called on a deactivated node");
            }
            n0 n0VarZ0 = n1().z0();
            n1().M1(n1().M() || (n0VarZ0 != null && n0VarZ0.M()));
            if (!n1().h0()) {
                f3.b bVar = this.C;
                if (bVar == null ? false : f3.b.f(bVar.q(), j10)) {
                    __NativeAlias_t1_bf2635 t1VarY0 = n1().y0();
                    if (t1VarY0 != null) {
                        t1VarY0.H(n1(), true);
                    }
                    n1().K1();
                    return false;
                }
            }
            this.C = f3.b.a(j10);
            M0(j10);
            h().s(false);
            Q(f.f12670q);
            if (this.B) {
                jC = z0();
            } else {
                long j11 = IntCompanionObject.MIN_VALUE;
                jC = f3.t.c((j11 & 4294967295L) | (j11 << 32));
            }
            this.B = true;
            __NativeAlias_x0_bf2635 x0VarR2 = A1().r2();
            if (!(x0VarR2 != null)) {
                __NativeProbeChecks.checkB("Lookahead result from lookaheadRemeasure cannot be null");
            }
            this.f12648u.J(j10);
            J0(f3.t.c((((long) x0VarR2.w0()) & 4294967295L) | (((long) x0VarR2.E0()) << 32)));
            return (((int) (jC >> 32)) == x0VarR2.E0() && ((int) (jC & 4294967295L)) == x0VarR2.w0()) ? false : true;
        } catch (Throwable th) {
            try {
                n0VarN1.L1(th);
            } catch (Throwable failure) {
                throw y0.<RuntimeException>rethrow(failure);
            }
            throw new y8.k();
        }
    }

    @Override // j2.b
    public void Q(l9.l lVar) {
        z0.c cVarH0 = n1().H0();
        Object[] objArr = cVarH0.f24249p;
        int iN = cVarH0.n();
        for (int i10 = 0; i10 < iN; i10++) {
            j2.b bVarO = ((n0) objArr[i10]).d0().o();
            m9.t.b(bVarO);
            lVar.m(bVarO);
        }
    }

    public final void Q1() {
        this.f12649v = true;
        try {
            if (!this.A) {
                __NativeProbeChecks.checkB("replace() called on item that was not placed");
            }
            this.P = false;
            boolean zU = u();
            try {
                O1(this.D, 0.0f, this.F, this.G);
            } catch (Throwable throwable) {
                throw y0.<RuntimeException>rethrow(throwable);
            }
            if (zU && !this.P) {
                n0 n0VarZ0 = n1().z0();
                if (n0VarZ0 != null) {
                    n0.B1(n0VarZ0, false, 1, null);
                }
            }
        } finally {
            this.f12649v = false;
        }
    }

    @Override // h2.l
    public int R(int i10) {
        K1();
        __NativeAlias_x0_bf2635 x0VarR2 = A1().r2();
        m9.t.b(x0VarR2);
        return x0VarR2.R(i10);
    }

    public final void R1(boolean z10) {
        this.K = z10;
    }

    @Override // h2.l
    public int S(int i10) {
        K1();
        __NativeAlias_x0_bf2635 x0VarR2 = A1().r2();
        m9.t.b(x0VarR2);
        return x0VarR2.S(i10);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    @Override // h2.b0
    public androidx.compose.ui.layout.s T(long j10) {
        n0 n0VarZ0 = n1().z0();
        if ((n0VarZ0 != null ? n0VarZ0.f0() : null) == n0.e.LookaheadMeasuring) {
            this.f12648u.P(false);
        } else {
            n0 n0VarZ1 = n1().z0();
            if ((n0VarZ1 != null ? n0VarZ1.f0() : null) == n0.e.LookaheadLayingOut) {
                this.f12648u.P(false);
            }
        }
        Z1(n1());
        if (n1().a0() == n0.g.NotUsed) {
            n1().C();
        }
        P1(j10);
        return this;
    }

    public final void W1(n0.g gVar) {
        this.f12652y = gVar;
    }

    public final void X1(int i10) {
        this.f12651x = i10;
    }

    @Override // androidx.compose.ui.layout.s, h2.l
    public Object Y() {
        return this.N;
    }

    public void Y1(boolean z10) {
        this.O = z10;
    }

    public final boolean a2() {
        if (Y() == null) {
            __NativeAlias_x0_bf2635 x0VarR2 = A1().r2();
            m9.t.b(x0VarR2);
            if (x0VarR2.Y() == null) {
                return false;
            }
        }
        if (!this.M) {
            return false;
        }
        this.M = false;
        __NativeAlias_x0_bf2635 x0VarR3 = A1().r2();
        m9.t.b(x0VarR3);
        this.N = x0VarR3.Y();
        return true;
    }

    @Override // j2.c1
    public void e0(boolean z10) {
        __NativeAlias_x0_bf2635 x0VarR2;
        __NativeAlias_x0_bf2635 x0VarR3 = A1().r2();
        if (!m9.t.a(Boolean.valueOf(z10), x0VarR3 != null ? Boolean.valueOf(x0VarR3.C1()) : null) && (x0VarR2 = A1().r2()) != null) {
            x0VarR2.I1(z10);
        }
        Y1(z10);
    }

    @Override // j2.b
    public void f0() {
        this.L = true;
        h().o();
        if (q1()) {
            J1();
        }
        __NativeAlias_x0_bf2635 x0VarR2 = L().r2();
        m9.t.b(x0VarR2);
        if (r1() || (!this.f12653z && !x0VarR2.D1() && q1())) {
            S1(false);
            n0.e eVarS1 = s1();
            U1(n0.e.LookaheadLayingOut);
            __NativeAlias_t1_bf2635 t1VarB = r0.b(n1());
            this.f12648u.T(false);
            v1.e(t1VarB.getSnapshotObserver(), n1(), false, new c(this, x0VarR2), 2, null);
            U1(eVarS1);
            if (this.f12648u.q() && x0VarR2.D1()) {
                requestLayout();
            }
            T1(false);
        }
        if (h().l()) {
            h().q(true);
        }
        if (h().g() && h().k()) {
            h().n();
        }
        this.L = false;
    }

    public final List f1() {
        n1().P();
        if (!this.K) {
            return this.J.j();
        }
        n0 n0VarN1 = n1();
        z0.c cVar = this.J;
        z0.c cVarH0 = n0VarN1.H0();
        Object[] objArr = cVarH0.f24249p;
        int iN = cVarH0.n();
        for (int i10 = 0; i10 < iN; i10++) {
            n0 n0Var = (n0) objArr[i10];
            if (cVar.n() <= i10) {
                y0 y0VarU = n0Var.d0().u();
                m9.t.b(y0VarU);
                cVar.b(y0VarU);
            } else {
                y0 y0VarU2 = n0Var.d0().u();
                m9.t.b(y0VarU2);
                cVar.x(i10, y0VarU2);
            }
        }
        cVar.u(n0VarN1.P().size(), cVar.n());
        this.K = false;
        return this.J.j();
    }

    @Override // j2.b
    public j2.a h() {
        return this.I;
    }

    @Override // j2.b
    public void k0() {
        n0.D1(n1(), false, false, false, 7, null);
    }

    @Override // h2.h0
    public int l0(h2.a aVar) {
        n0 n0VarZ0 = n1().z0();
        if ((n0VarZ0 != null ? n0VarZ0.f0() : null) == n0.e.LookaheadMeasuring) {
            h().u(true);
        } else {
            n0 n0VarZ1 = n1().z0();
            if ((n0VarZ1 != null ? n0VarZ1.f0() : null) == n0.e.LookaheadLayingOut) {
                h().t(true);
            }
        }
        this.f12653z = true;
        __NativeAlias_x0_bf2635 x0VarR2 = A1().r2();
        m9.t.b(x0VarR2);
        int iL0 = x0VarR2.l0(aVar);
        this.f12653z = false;
        return iL0;
    }

    public final f3.b l1() {
        return this.C;
    }

    @Override // h2.l
    public int m0(int i10) {
        K1();
        __NativeAlias_x0_bf2635 x0VarR2 = A1().r2();
        m9.t.b(x0VarR2);
        return x0VarR2.m0(i10);
    }

    public final boolean m1() {
        return this.L;
    }

    @Override // j2.b
    public void requestLayout() {
        n0.B1(n1(), false, 1, null);
    }

    @Override // j2.b
    public boolean u() {
        return this.H != a.IsNotPlaced;
    }

    public final a1 x1() {
        return this.f12648u.v();
    }

    public final n0.g y1() {
        return this.f12652y;
    }

    public final boolean z1() {
        if (t0.a(n1())) {
            return true;
        }
        if (this.H == a.IsNotPlaced && !this.f12648u.g()) {
            this.f12648u.Q(true);
        }
        return i1();
    }
}
