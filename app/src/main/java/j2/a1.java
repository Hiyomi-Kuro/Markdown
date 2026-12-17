package j2;

import g2.__NativeProbeChecks;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a1 extends androidx.compose.ui.layout.s implements h2.b0, j2.b, c1 {
    private boolean B;
    private long C;
    private l9.l D;
    private u1.c E;
    private float F;
    private boolean G;
    private Object H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private boolean M;
    private final j2.a N;
    private final z0.c O;
    private boolean P;
    private boolean Q;
    private long R;
    private final l9.a S;
    private final l9.a T;
    private float U;
    private boolean V;
    private l9.l W;
    private u1.c X;
    private long Y;
    private float Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private final l9.a f12353a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private boolean f12354b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f12355c0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final s0 f12356u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f12357v;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f12360y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f12361z;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f12358w = IntCompanionObject.MAX_VALUE;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f12359x = IntCompanionObject.MAX_VALUE;
    private n0.g A = n0.g.NotUsed;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12362a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f12363b;

        static {
            int[] iArr = new int[n0.e.values().length];
            try {
                iArr[n0.e.Measuring.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n0.e.LayingOut.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f12362a = iArr;
            int[] iArr2 = new int[n0.g.values().length];
            try {
                iArr2[n0.g.InMeasureBlock.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[n0.g.InLayoutBlock.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f12363b = iArr2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.a {
        final a1 q;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends m9.v implements l9.l {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final a f12365q = new a();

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

        /* JADX INFO: renamed from: j2.a1$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0229b extends m9.v implements l9.l {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            public static final C0229b f12366q = new C0229b();

            C0229b() {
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

        b(a1 owner) {
            super(0);
            this.q = owner;
        }

        public final void a() {
            this.q.i1();
            this.q.Q(a.f12365q);
            this.q.L().r1().i();
            this.q.f1();
            this.q.Q(C0229b.f12366q);
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends m9.v implements l9.a {
        final a1 q;
        c(a1 owner) {
            super(0);
            this.q = owner;
        }

        public final void a() {
            this.q.A1().T(this.q.R);
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends m9.v implements l9.a {
        final a1 q;
        d(a1 owner) {
            super(0);
            this.q = owner;
        }

        public final void a() {
            androidx.compose.ui.layout.s.a placementScope;
            __NativeAlias_h1_bf2635 h1VarY2 = this.q.A1().y2();
            if (h1VarY2 == null || (placementScope = h1VarY2.x1()) == null) {
                placementScope = r0.b(this.q.q1()).getPlacementScope();
            }
            androidx.compose.ui.layout.s.a aVar = placementScope;
            a1 a1Var = this.q;
            l9.l lVar = a1Var.W;
            u1.c cVar = a1Var.X;
            if (cVar != null) {
                aVar.b0(a1Var.A1(), a1Var.Y, cVar, a1Var.Z);
            } else if (lVar == null) {
                aVar.L(a1Var.A1(), a1Var.Y, a1Var.Z);
            } else {
                aVar.Y(a1Var.A1(), a1Var.Y, a1Var.Z, lVar);
            }
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final e f12369q = new e();

        e() {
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

    public a1(s0 s0Var) {
        this.f12356u = s0Var;
        f3.p.a aVar = f3.p.f10005b;
        this.C = aVar.b();
        this.G = true;
        this.N = new o0(this);
        this.O = new z0.c(new a1[16], 0);
        this.P = true;
        this.R = f3.c.b(0, 0, 0, 0, 15, null);
        this.S = new c(this);
        this.T = new b(this);
        this.Y = aVar.b();
        this.f12353a0 = new d(this);
    }

    private final void K1() {
        boolean zU = u();
        Z1(true);
        n0 n0VarQ1 = q1();
        if (!zU) {
            n0VarQ1.X().R2();
            if (n0VarQ1.m0()) {
                n0.H1(n0VarQ1, true, false, false, 6, null);
            } else if (n0VarQ1.h0()) {
                n0.D1(n0VarQ1, true, false, false, 6, null);
            }
        }
        __NativeAlias_h1_bf2635 h1VarX2 = n0VarQ1.X().x2();
        for (__NativeAlias_h1_bf2635 h1VarV0 = n0VarQ1.v0(); !m9.t.a(h1VarV0, h1VarX2) && h1VarV0 != null; h1VarV0 = h1VarV0.x2()) {
            if (h1VarV0.o2()) {
                h1VarV0.H2();
            }
        }
        z0.c cVarH0 = n0VarQ1.H0();
        Object[] objArr = cVarH0.f24249p;
        int iN = cVarH0.n();
        for (int i10 = 0; i10 < iN; i10++) {
            n0 n0Var = (n0) objArr[i10];
            if (n0Var.A0() != Integer.MAX_VALUE) {
                n0Var.l0().K1();
                n0VarQ1.I1(n0Var);
            }
        }
    }

    private final void L1() {
        if (u()) {
            Z1(false);
            n0 n0VarQ1 = q1();
            __NativeAlias_h1_bf2635 h1VarX2 = n0VarQ1.X().x2();
            for (__NativeAlias_h1_bf2635 h1VarV0 = n0VarQ1.v0(); !m9.t.a(h1VarV0, h1VarX2) && h1VarV0 != null; h1VarV0 = h1VarV0.x2()) {
                h1VarV0.T2();
                h1VarV0.a3();
            }
            z0.c cVarH0 = q1().H0();
            Object[] objArr = cVarH0.f24249p;
            int iN = cVarH0.n();
            for (int i10 = 0; i10 < iN; i10++) {
                ((n0) objArr[i10]).l0().L1();
            }
        }
    }

    private final void N1() {
        z0.c cVarH0 = q1().H0();
        Object[] objArr = cVarH0.f24249p;
        int iN = cVarH0.n();
        for (int i10 = 0; i10 < iN; i10++) {
            n0 n0Var = (n0) objArr[i10];
            if (n0Var.m0() && n0Var.o0() == n0.g.InMeasureBlock && n0.v1(n0Var, null, 1, null)) {
                n0.H1(q1(), false, false, false, 7, null);
            }
        }
    }

    private final void O1() {
        n0.g gVarA0;
        n0.H1(q1(), false, false, false, 7, null);
        n0 n0VarZ0 = q1().z0();
        if (n0VarZ0 == null || q1().a0() != n0.g.NotUsed) {
            return;
        }
        n0 n0VarQ1 = q1();
        int i10 = a.f12362a[n0VarZ0.f0().ordinal()];
        if (i10 != 1) {
            gVarA0 = i10 != 2 ? n0VarZ0.a0() : n0.g.InLayoutBlock;
        } else {
            gVarA0 = n0.g.InMeasureBlock;
        }
        n0VarQ1.P1(gVarA0);
    }

    private final void S1(long j10, float f10, l9.l lVar, u1.c cVar) {
        if (q1().w()) {
            __NativeProbeChecks.checkA("place is called on a deactivated node");
        }
        X1(n0.e.LayingOut);
        this.C = j10;
        this.F = f10;
        this.D = lVar;
        this.E = cVar;
        this.V = false;
        __NativeAlias_t1_bf2635 t1VarB = r0.b(q1());
        if (this.L || !u()) {
            h().r(false);
            this.f12356u.N(false);
            this.W = lVar;
            this.Y = j10;
            this.Z = f10;
            this.X = cVar;
            t1VarB.getSnapshotObserver().b(q1(), false, this.f12353a0);
        } else {
            A1().X2(j10, f10, lVar, cVar);
            Q1();
        }
        X1(n0.e.Idle);
        this.f12361z = true;
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException rethrow(Throwable throwable) throws T {
        throw (T) throwable;
    }

    private final void T1(long j10, float f10, l9.l lVar, u1.c cVar) throws Throwable {
        androidx.compose.ui.layout.s.a placementScope;
        n0 n0VarQ1 = q1();
        boolean z10 = true;
        try {
            this.J = true;
            if (!f3.p.f(j10, this.C) || this.f12354b0) {
                if (this.f12356u.e() || this.f12356u.f() || this.f12354b0) {
                    this.L = true;
                    this.f12354b0 = false;
                }
                M1();
            }
            y0 y0VarX1 = x1();
            if (y0VarX1 != null && y0VarX1.z1()) {
                __NativeAlias_h1_bf2635 h1VarY2 = A1().y2();
                if (h1VarY2 == null || (placementScope = h1VarY2.x1()) == null) {
                    placementScope = r0.b(q1()).getPlacementScope();
                }
                androidx.compose.ui.layout.s.a aVar = placementScope;
                y0 y0VarX2 = x1();
                m9.t.b(y0VarX2);
                n0 n0VarZ0 = q1().z0();
                if (n0VarZ0 != null) {
                    n0VarZ0.d0().X(0);
                }
                y0VarX2.X1(IntCompanionObject.MAX_VALUE);
                androidx.compose.ui.layout.s.a.K(aVar, y0VarX2, f3.p.g(j10), f3.p.h(j10), 0.0f, 4, null);
            }
            y0 y0VarX3 = x1();
            if (y0VarX3 == null || y0VarX3.B1()) {
                z10 = false;
            }
            if (z10) {
                __NativeProbeChecks.checkB("Error: Placement happened before lookahead.");
            }
            S1(j10, f10, lVar, cVar);
            y8.n0 n0Var = y8.n0.f23721a;
        } catch (Throwable th) {
            n0VarQ1.L1(th);
            throw new y8.k();
        }
    }

    private final void b2(n0 n0Var) {
        n0.g gVar;
        n0 n0VarZ0 = n0Var.z0();
        if (n0VarZ0 == null) {
            this.A = n0.g.NotUsed;
            return;
        }
        if (!(this.A == n0.g.NotUsed || n0Var.M())) {
            __NativeProbeChecks.checkB("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
        }
        int i10 = a.f12362a[n0VarZ0.f0().ordinal()];
        if (i10 == 1) {
            gVar = n0.g.InMeasureBlock;
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + n0VarZ0.f0());
            }
            gVar = n0.g.InLayoutBlock;
        }
        this.A = gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f1() {
        n0 n0VarQ1 = q1();
        z0.c cVarH0 = n0VarQ1.H0();
        Object[] objArr = cVarH0.f24249p;
        int iN = cVarH0.n();
        for (int i10 = 0; i10 < iN; i10++) {
            n0 n0Var = (n0) objArr[i10];
            if (n0Var.l0().f12358w != n0Var.A0()) {
                n0VarQ1.r1();
                n0VarQ1.N0();
                if (n0Var.A0() == Integer.MAX_VALUE) {
                    if (n0Var.d0().h()) {
                        y0 y0VarI0 = n0Var.i0();
                        m9.t.b(y0VarI0);
                        y0VarI0.F1(false);
                    }
                    n0Var.l0().L1();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i1() {
        this.f12356u.Y(0);
        z0.c cVarH0 = q1().H0();
        Object[] objArr = cVarH0.f24249p;
        int iN = cVarH0.n();
        for (int i10 = 0; i10 < iN; i10++) {
            a1 a1VarL0 = ((n0) objArr[i10]).l0();
            a1VarL0.f12358w = a1VarL0.f12359x;
            a1VarL0.f12359x = IntCompanionObject.MAX_VALUE;
            a1VarL0.J = false;
            if (a1VarL0.A == n0.g.InLayoutBlock) {
                a1VarL0.A = n0.g.NotUsed;
            }
        }
    }

    private final y0 x1() {
        return this.f12356u.u();
    }

    public final __NativeAlias_h1_bf2635 A1() {
        return this.f12356u.z();
    }

    @Override // h2.l
    public int B(int i10) {
        if (!t0.a(q1())) {
            O1();
            return A1().B(i10);
        }
        y0 y0VarX1 = x1();
        m9.t.b(y0VarX1);
        return y0VarX1.B(i10);
    }

    @Override // androidx.compose.ui.layout.s
    public int B0() {
        return A1().B0();
    }

    public final int B1() {
        return this.f12359x;
    }

    public final boolean C1() {
        return this.f12361z;
    }

    public final float D1() {
        return this.U;
    }

    public final void E1(boolean z10) {
        n0 n0Var;
        n0 n0VarZ0 = q1().z0();
        n0.g gVarA0 = q1().a0();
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
        int i10 = a.f12363b[gVarA0.ordinal()];
        if (i10 == 1) {
            n0.H1(n0Var, z10, false, false, 6, null);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("Intrinsics isn't used by the parent");
            }
            n0Var.E1(z10);
        }
    }

    public final void F1() {
        this.G = true;
    }

    public final boolean G1() {
        return this.J;
    }

    @Override // j2.b
    public Map H() {
        if (!this.B) {
            if (s1() == n0.e.Measuring) {
                h().s(true);
                if (h().g()) {
                    I1();
                }
            } else {
                h().r(true);
            }
        }
        L().J1(true);
        f0();
        L().J1(false);
        return h().h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.s
    public void H0(long j10, float f10, l9.l lVar) {
        try {
            T1(j10, f10, lVar, null);
        } catch (Throwable throwable) {
            throw a1.<RuntimeException>rethrow(throwable);
        }
    }

    public final void H1() {
        this.f12356u.P(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.s
    public void I0(long j10, float f10, u1.c cVar) {
        try {
            T1(j10, f10, null, cVar);
        } catch (Throwable throwable) {
            throw a1.<RuntimeException>rethrow(throwable);
        }
    }

    public final void I1() {
        this.L = true;
        this.M = true;
    }

    public final void J1() {
        this.K = true;
    }

    @Override // j2.b
    public __NativeAlias_h1_bf2635 L() {
        return q1().X();
    }

    public final void M1() {
        if (this.f12356u.c() > 0) {
            z0.c cVarH0 = q1().H0();
            Object[] objArr = cVarH0.f24249p;
            int iN = cVarH0.n();
            for (int i10 = 0; i10 < iN; i10++) {
                n0 n0Var = (n0) objArr[i10];
                s0 s0VarD0 = n0Var.d0();
                if ((s0VarD0.f() || s0VarD0.e()) && !s0VarD0.m()) {
                    n0.F1(n0Var, false, 1, null);
                }
                s0VarD0.v().M1();
            }
        }
    }

    @Override // j2.b
    public j2.b N() {
        s0 s0VarD0;
        n0 n0VarZ0 = q1().z0();
        if (n0VarZ0 == null || (s0VarD0 = n0VarZ0.d0()) == null) {
            return null;
        }
        return s0VarD0.b();
    }

    public final void P1() {
        this.f12359x = IntCompanionObject.MAX_VALUE;
        this.f12358w = IntCompanionObject.MAX_VALUE;
        Z1(false);
    }

    @Override // j2.b
    public void Q(l9.l lVar) {
        z0.c cVarH0 = q1().H0();
        Object[] objArr = cVarH0.f24249p;
        int iN = cVarH0.n();
        for (int i10 = 0; i10 < iN; i10++) {
            lVar.m(((n0) objArr[i10]).d0().b());
        }
    }

    public final void Q1() {
        this.V = true;
        n0 n0VarZ0 = q1().z0();
        float fZ2 = L().z2();
        n0 n0VarQ1 = q1();
        __NativeAlias_h1_bf2635 h1VarV0 = n0VarQ1.v0();
        __NativeAlias_h1_bf2635 h1VarX = n0VarQ1.X();
        while (h1VarV0 != h1VarX) {
            m9.t.c(h1VarV0, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            j0 j0Var = (j0) h1VarV0;
            fZ2 += j0Var.z2();
            h1VarV0 = j0Var.x2();
        }
        if (fZ2 != this.U) {
            this.U = fZ2;
            if (n0VarZ0 != null) {
                n0VarZ0.r1();
            }
            if (n0VarZ0 != null) {
                n0VarZ0.N0();
            }
        }
        if (u()) {
            q1().X().R2();
        } else {
            if (n0VarZ0 != null) {
                n0VarZ0.N0();
            }
            K1();
            if (this.f12357v && n0VarZ0 != null) {
                n0.F1(n0VarZ0, false, 1, null);
            }
        }
        if (n0VarZ0 == null) {
            this.f12359x = 0;
        } else if (!this.f12357v && n0VarZ0.f0() == n0.e.LayingOut) {
            if (!(this.f12359x == Integer.MAX_VALUE)) {
                __NativeProbeChecks.checkB("Place was called on a node which was placed already");
            }
            this.f12359x = n0VarZ0.d0().y();
            s0 s0VarD0 = n0VarZ0.d0();
            s0VarD0.Y(s0VarD0.y() + 1);
        }
        f0();
    }

    @Override // h2.l
    public int R(int i10) {
        if (!t0.a(q1())) {
            O1();
            return A1().R(i10);
        }
        y0 y0VarX1 = x1();
        m9.t.b(y0VarX1);
        return y0VarX1.R(i10);
    }

    public final void R1(long j10) {
        n0.e eVarS1 = s1();
        n0.e eVar = n0.e.Idle;
        if (!(eVarS1 == eVar)) {
            __NativeProbeChecks.checkB("layout state is not idle before measure starts");
        }
        this.R = j10;
        n0.e eVar2 = n0.e.Measuring;
        X1(eVar2);
        this.K = false;
        r0.b(q1()).getSnapshotObserver().f(q1(), false, this.S);
        if (s1() == eVar2) {
            I1();
            X1(eVar);
        }
    }

    @Override // h2.l
    public int S(int i10) {
        if (!t0.a(q1())) {
            O1();
            return A1().S(i10);
        }
        y0 y0VarX1 = x1();
        m9.t.b(y0VarX1);
        return y0VarX1.S(i10);
    }

    @Override // h2.b0
    public androidx.compose.ui.layout.s T(long j10) {
        n0.g gVarA0 = q1().a0();
        n0.g gVar = n0.g.NotUsed;
        if (gVarA0 == gVar) {
            q1().C();
        }
        if (t0.a(q1())) {
            y0 y0VarX1 = x1();
            m9.t.b(y0VarX1);
            y0VarX1.W1(gVar);
            y0VarX1.T(j10);
        }
        b2(q1());
        try {
            U1(j10);
        } catch (Throwable throwable) {
            throw a1.<RuntimeException>rethrow(throwable);
        }
        return this;
    }

    public final boolean U1(long j10) throws Throwable {
        n0 n0VarQ1 = q1();
        try {
            if (q1().w()) {
                __NativeProbeChecks.checkA("measure is called on a deactivated node");
            }
            __NativeAlias_t1_bf2635 t1VarB = r0.b(q1());
            n0 n0VarZ0 = q1().z0();
            boolean z10 = true;
            q1().M1(q1().M() || (n0VarZ0 != null && n0VarZ0.M()));
            if (!q1().m0() && f3.b.f(D0(), j10)) {
                s1.b(t1VarB, q1(), false, 2, null);
                q1().K1();
                return false;
            }
            h().s(false);
            Q(e.f12369q);
            this.f12360y = true;
            long jA = A1().a();
            M0(j10);
            R1(j10);
            if (f3.t.e(A1().a(), jA) && A1().E0() == E0() && A1().w0() == w0()) {
                z10 = false;
            }
            J0(f3.t.c((((long) A1().w0()) & 4294967295L) | (((long) A1().E0()) << 32)));
            return z10;
        } catch (Throwable th) {
            n0VarQ1.L1(th);
            throw new y8.k();
        }
    }

    public final void V1() {
        this.f12357v = true;
        try {
            if (!this.f12361z) {
                __NativeProbeChecks.checkB("replace called on unplaced item");
            }
            boolean zU = u();
            try {
                S1(this.C, this.F, this.D, this.E);
                if (zU && !this.V) {
                    n0 n0VarZ0 = q1().z0();
                    if (n0VarZ0 != null) {
                        n0.F1(n0VarZ0, false, 1, null);
                    }
                }
            } catch (Throwable throwable) {
                try {
                    q1().L1(throwable);
                } catch (Throwable failure) {
                    throw a1.<RuntimeException>rethrow(failure);
                }
                throw new y8.k();
            }
        } finally {
            this.f12357v = false;
        }
    }

    public final void W1(boolean z10) {
        this.P = z10;
    }

    public final void X1(n0.e eVar) {
        this.f12356u.R(eVar);
    }

    @Override // androidx.compose.ui.layout.s, h2.l
    public Object Y() {
        return this.H;
    }

    public final void Y1(n0.g gVar) {
        this.A = gVar;
    }

    public void Z1(boolean z10) {
        this.I = z10;
    }

    public void a2(boolean z10) {
        this.f12355c0 = z10;
    }

    public final boolean c2() {
        if ((Y() == null && A1().Y() == null) || !this.G) {
            return false;
        }
        this.G = false;
        this.H = A1().Y();
        return true;
    }

    @Override // j2.c1
    public void e0(boolean z10) {
        if (z10 != A1().C1()) {
            A1().I1(z10);
            this.f12354b0 = true;
        }
        a2(z10);
    }

    @Override // j2.b
    public void f0() {
        this.Q = true;
        h().o();
        if (this.L) {
            N1();
        }
        if (this.M || (!this.B && !L().D1() && this.L)) {
            this.L = false;
            n0.e eVarS1 = s1();
            X1(n0.e.LayingOut);
            this.f12356u.O(false);
            n0 n0VarQ1 = q1();
            r0.b(n0VarQ1).getSnapshotObserver().d(n0VarQ1, false, this.T);
            X1(eVarS1);
            if (L().D1() && this.f12356u.f()) {
                requestLayout();
            }
            this.M = false;
        }
        if (h().l()) {
            h().q(true);
        }
        if (h().g() && h().k()) {
            h().n();
        }
        this.Q = false;
    }

    @Override // j2.b
    public j2.a h() {
        return this.N;
    }

    @Override // j2.b
    public void k0() {
        n0.H1(q1(), false, false, false, 7, null);
    }

    @Override // h2.h0
    public int l0(h2.a aVar) {
        n0 n0VarZ0 = q1().z0();
        if ((n0VarZ0 != null ? n0VarZ0.f0() : null) == n0.e.Measuring) {
            h().u(true);
        } else {
            n0 n0VarZ1 = q1().z0();
            if ((n0VarZ1 != null ? n0VarZ1.f0() : null) == n0.e.LayingOut) {
                h().t(true);
            }
        }
        this.B = true;
        int iL0 = A1().l0(aVar);
        this.B = false;
        return iL0;
    }

    public final List l1() {
        q1().Z1();
        if (!this.P) {
            return this.O.j();
        }
        n0 n0VarQ1 = q1();
        z0.c cVar = this.O;
        z0.c cVarH0 = n0VarQ1.H0();
        Object[] objArr = cVarH0.f24249p;
        int iN = cVarH0.n();
        for (int i10 = 0; i10 < iN; i10++) {
            n0 n0Var = (n0) objArr[i10];
            if (cVar.n() <= i10) {
                cVar.b(n0Var.d0().v());
            } else {
                cVar.x(i10, n0Var.d0().v());
            }
        }
        cVar.u(n0VarQ1.P().size(), cVar.n());
        this.P = false;
        return this.O.j();
    }

    @Override // h2.l
    public int m0(int i10) {
        if (!t0.a(q1())) {
            O1();
            return A1().m0(i10);
        }
        y0 y0VarX1 = x1();
        m9.t.b(y0VarX1);
        return y0VarX1.m0(i10);
    }

    public final f3.b m1() {
        if (this.f12360y) {
            return f3.b.a(D0());
        }
        return null;
    }

    public final boolean n1() {
        return this.Q;
    }

    public final n0 q1() {
        return this.f12356u.l();
    }

    public final boolean r1() {
        return this.L;
    }

    @Override // j2.b
    public void requestLayout() {
        n0.F1(q1(), false, 1, null);
    }

    public final n0.e s1() {
        return this.f12356u.n();
    }

    @Override // j2.b
    public boolean u() {
        return this.I;
    }

    @Override // androidx.compose.ui.layout.s
    public int y0() {
        return A1().y0();
    }

    public final boolean y1() {
        return this.K;
    }

    public final n0.g z1() {
        return this.A;
    }
}
