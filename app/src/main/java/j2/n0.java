package j2;

import g2.__NativeProbeChecks;

import android.view.View;
import androidx.compose.ui.platform.__NativeAlias_b3_7ca6ee;
import androidx.compose.ui.platform.s4;
import androidx.compose.ui.platform.t4;
import java.util.Spliterator;
import java.util.Comparator;
import java.util.List;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class n0 implements x0.j, __NativeAlias_u1_bf2635, h2.u, q2.m, j2.g, __NativeAlias_t1_bf2635.b {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final d f12508g0 = new d(null);

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final int f12509h0 = 8;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final f f12510i0 = new c();

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final l9.a f12511j0 = a.f12531q;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final t4 f12512k0 = new b();

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private static final Comparator f12513l0 = new Comparator() { // from class: j2.m0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return n0.r((n0) obj, (n0) obj2);
        }
    };
    private z0.c A;
    private boolean B;
    private n0 C;
    private __NativeAlias_t1_bf2635 D;
    private int E;
    private boolean F;
    private boolean G;
    private q2.k H;
    private boolean I;
    private final z0.c J;
    private boolean K;
    private h2.d0 L;
    private c0 M;
    private f3.e N;
    private f3.v O;
    private t4 P;
    private x0.k0 Q;
    private g R;
    private g S;
    private boolean T;
    private final f1 U;
    private final s0 V;
    private androidx.compose.ui.layout.j W;
    private __NativeAlias_h1_bf2635 X;
    private boolean Y;
    private k1.n Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private k1.n f12514a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private l9.l f12515b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private l9.l f12516c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private boolean f12517d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f12518e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private boolean f12519f0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f12520p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f12521q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f12522r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f12523s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f12524t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f12525u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f12526v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f12527w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private n0 f12528x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f12529y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final d1 f12530z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f12531q = new a();

        a() {
            super(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final n0 b() {
            return new n0(false, 0, 3, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b implements t4 {
        b() {
        }

        @Override // androidx.compose.ui.platform.t4
        public long a() {
            return 300L;
        }

        @Override // androidx.compose.ui.platform.t4
        public long b() {
            return 40L;
        }

        @Override // androidx.compose.ui.platform.t4
        public long c() {
            return 400L;
        }

        @Override // androidx.compose.ui.platform.t4
        public /* synthetic */ float d() {
            return s4.b(this);
        }

        @Override // androidx.compose.ui.platform.t4
        public long e() {
            return f3.l.f10001b.b();
        }

        @Override // androidx.compose.ui.platform.t4
        public /* synthetic */ float f() {
            return s4.c(this);
        }

        @Override // androidx.compose.ui.platform.t4
        public float g() {
            return 16.0f;
        }

        @Override // androidx.compose.ui.platform.t4
        public /* synthetic */ float h() {
            return s4.a(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c extends f {
        c() {
            super("Undefined intrinsics block and it is required");
        }

        @Override // h2.d0
        public /* bridge */ /* synthetic */ h2.e0 c(androidx.compose.ui.layout.l lVar, List list, long j10) {
            return (h2.e0) (Object) j(lVar, list, j10);
        }

        public Void j(androidx.compose.ui.layout.l lVar, List list, long j10) {
            throw new IllegalStateException("Undefined measure and it is required");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d {
        public /* synthetic */ d(m9.k kVar) {
            this();
        }

        public final l9.a a() {
            return n0.f12511j0;
        }

        public final Comparator b() {
            return n0.f12513l0;
        }

        private d() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum e {
        Measuring,
        LookaheadMeasuring,
        LayingOut,
        LookaheadLayingOut,
        Idle;


        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final /* synthetic */ f9.a f12538v = f9.b.a(values());
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class f implements h2.d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f12539a;

        public f(String str) {
            this.f12539a = str;
        }

        public Void a(h2.m mVar, List list, int i10) {
            throw new IllegalStateException(this.f12539a.toString());
        }

        @Override // h2.d0
        public /* bridge */ /* synthetic */ int b(h2.m mVar, List list, int i10) {
            return ((Number) (Object) g(mVar, list, i10)).intValue();
        }

        @Override // h2.d0
        public /* bridge */ /* synthetic */ int d(h2.m mVar, List list, int i10) {
            return ((Number) (Object) f(mVar, list, i10)).intValue();
        }

        public Void e(h2.m mVar, List list, int i10) {
            throw new IllegalStateException(this.f12539a.toString());
        }

        public Void f(h2.m mVar, List list, int i10) {
            throw new IllegalStateException(this.f12539a.toString());
        }

        public Void g(h2.m mVar, List list, int i10) {
            throw new IllegalStateException(this.f12539a.toString());
        }

        @Override // h2.d0
        public /* bridge */ /* synthetic */ int h(h2.m mVar, List list, int i10) {
            return ((Number) (Object) a(mVar, list, i10)).intValue();
        }

        @Override // h2.d0
        public /* bridge */ /* synthetic */ int i(h2.m mVar, List list, int i10) {
            return ((Number) (Object) e(mVar, list, i10)).intValue();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum g {
        InMeasureBlock,
        InLayoutBlock,
        NotUsed;


        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final /* synthetic */ f9.a f12544t = f9.b.a(values());
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12545a;

        static {
            int[] iArr = new int[e.values().length];
            try {
                iArr[e.Idle.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f12545a = iArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class i extends m9.v implements l9.a {
        final n0 q;
        i(n0 owner) {
            super(0);
            this.q = owner;
        }

        public final void a() {
            this.q.d0().C();
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class j extends m9.v implements l9.a {
        final n0 q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ m9.o0 f12548r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(n0 owner, m9.o0 o0Var) {
            super(0);
            this.q = owner;
            this.f12548r = o0Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0 */
        /* JADX WARN: Type inference failed for: r4v1, types: [k1.n$c] */
        /* JADX WARN: Type inference failed for: r4v10 */
        /* JADX WARN: Type inference failed for: r4v11 */
        /* JADX WARN: Type inference failed for: r4v3 */
        /* JADX WARN: Type inference failed for: r4v4, types: [k1.n$c] */
        /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r4v6 */
        /* JADX WARN: Type inference failed for: r4v7 */
        /* JADX WARN: Type inference failed for: r4v8 */
        /* JADX WARN: Type inference failed for: r4v9 */
        /* JADX WARN: Type inference failed for: r5v0 */
        /* JADX WARN: Type inference failed for: r5v1 */
        /* JADX WARN: Type inference failed for: r5v10 */
        /* JADX WARN: Type inference failed for: r5v11 */
        /* JADX WARN: Type inference failed for: r5v2 */
        /* JADX WARN: Type inference failed for: r5v3, types: [z0.c] */
        /* JADX WARN: Type inference failed for: r5v4 */
        /* JADX WARN: Type inference failed for: r5v5 */
        /* JADX WARN: Type inference failed for: r5v6, types: [z0.c] */
        /* JADX WARN: Type inference failed for: r5v8 */
        /* JADX WARN: Type inference failed for: r5v9 */
        /* JADX WARN: Type inference failed for: r6v11 */
        public final void a() {
            f1 f1VarS0 = this.q.s0();
            int iA = __NativeAlias_j1_bf2635.a(8);
            m9.o0 o0Var = this.f12548r;
            if ((f1.c(f1VarS0) & iA) != 0) {
                for (k1.n.c cVarO = f1VarS0.o(); cVarO != null; cVarO = cVarO.F1()) {
                    if ((cVarO.D1() & iA) != 0) {
                        k1.n.c I = cVarO;
                        z0.c cVar = null;
                        while (I != null) {
                            if (I instanceof j2.f2) {
                                j2.f2 f2Var = (j2.f2) I;
                                if (f2Var.t0()) {
                                    q2.k kVar = new q2.k();
                                    o0Var.f14422p = kVar;
                                    kVar.z(true);
                                }
                                if (f2Var.s1()) {
                                    ((q2.k) o0Var.f14422p).A(true);
                                }
                                f2Var.f0((q2.b0) o0Var.f14422p);
                            } else if ((I.D1() & iA) != 0 && (I instanceof n)) {
                                k1.n.c cVarF2 = ((n) I).f2();
                                int i10 = 0;
                                while (cVarF2 != null) {
                                    if ((cVarF2.D1() & iA) != 0) {
                                        i10++;
                                        if (i10 == 1) {
                                            I = I;
                                            cVar = cVar;
                                            cVar = cVar;
                                            I = cVarF2;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new z0.c(new k1.n.c[16], 0);
                                            }
                                            if (I != null) {
                                                cVar.b(I);
                                                I = null;
                                            }
                                            cVar.b(cVarF2);
                                        }
                                    } else {
                                        I = I;
                                        cVar = cVar;
                                    }
                                    cVarF2 = cVarF2.z1();
                                    I = I;
                                    cVar = cVar;
                                }
                                if (i10 == 1) {
                                    I = I;
                                    cVar = cVar;
                                } else {
                                    I = I;
                                    cVar = cVar;
                                }
                            }
                            I = l.i(cVar);
                        }
                    }
                }
            }
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return y8.n0.f23721a;
        }
    }

    public n0(boolean z10, int i10) {
        this.f12520p = z10;
        this.f12521q = i10;
        f3.p.a aVar = f3.p.f10005b;
        this.f12522r = aVar.a();
        this.f12523s = f3.t.f10015b.a();
        this.f12524t = aVar.a();
        this.f12525u = true;
        this.f12530z = new d1(new z0.c(new n0[16], 0), new i(this));
        this.J = new z0.c(new n0[16], 0);
        this.K = true;
        this.L = f12510i0;
        this.N = r0.a();
        this.O = f3.v.Ltr;
        this.P = f12512k0;
        this.Q = x0.k0.f22684n.a();
        g gVar = g.NotUsed;
        this.R = gVar;
        this.S = gVar;
        this.U = new f1(this);
        this.V = new s0(this);
        this.Y = true;
        this.Z = k1.n.f13140a;
    }

    private final q2.k B() {
        this.I = true;
        m9.o0 o0Var = new m9.o0();
        o0Var.f14422p = new q2.k();
        r0.b(this).getSnapshotObserver().i(this, new j(this, o0Var));
        this.I = false;
        return (q2.k) o0Var.f14422p;
    }

    public static /* synthetic */ void B1(n0 n0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        n0Var.A1(z10);
    }

    private final j1.f C0() {
        return (j1.f) Q().c(j1.j.c());
    }

    private final void D() {
        this.S = this.R;
        this.R = g.NotUsed;
        z0.c cVarH0 = H0();
        Object[] objArr = cVarH0.f24249p;
        int iN = cVarH0.n();
        for (int i10 = 0; i10 < iN; i10++) {
            n0 n0Var = (n0) objArr[i10];
            if (n0Var.R == g.InLayoutBlock) {
                n0Var.D();
            }
        }
    }

    public static /* synthetic */ void D1(n0 n0Var, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        if ((i10 & 4) != 0) {
            z12 = true;
        }
        n0Var.C1(z10, z11, z12);
    }

    private final String E(int i10) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("  ");
        }
        sb2.append("|-");
        sb2.append(toString());
        sb2.append('\n');
        z0.c cVarH0 = H0();
        Object[] objArr = cVarH0.f24249p;
        int iN = cVarH0.n();
        for (int i12 = 0; i12 < iN; i12++) {
            sb2.append(((n0) objArr[i12]).E(i10 + 1));
        }
        String string = sb2.toString();
        if (i10 != 0) {
            return string;
        }
        String strSubstring = string.substring(0, string.length() - 1);
        m9.t.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    static /* synthetic */ String F(n0 n0Var, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        return n0Var.E(i10);
    }

    private final float F0() {
        return l0().D1();
    }

    public static /* synthetic */ void F1(n0 n0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        n0Var.E1(z10);
    }

    public static /* synthetic */ void H1(n0 n0Var, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        if ((i10 & 4) != 0) {
            z12 = true;
        }
        n0Var.G1(z10, z11, z12);
    }

    private final String J(n0 n0Var) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Cannot insert ");
        sb2.append(n0Var);
        sb2.append(" because it already has a parent or an owner. This tree: ");
        sb2.append(F(this, 0, 1, null));
        sb2.append(" Other tree: ");
        n0 n0Var2 = n0Var.C;
        sb2.append(n0Var2 != null ? F(n0Var2, 0, 1, null) : null);
        return sb2.toString();
    }

    public static /* synthetic */ void J0(n0 n0Var, long j10, y yVar, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = d2.m0.f9120a.e();
        }
        n0Var.I0(j10, yVar, i10, (i11 & 8) != 0 ? true : z10);
    }

    private final void J1() {
        this.U.x();
    }

    public static /* synthetic */ void L0(n0 n0Var, long j10, y yVar, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = d2.m0.f9120a.d();
        }
        n0Var.K0(j10, yVar, i10, (i11 & 8) != 0 ? true : z10);
    }

    private final void Q0() {
        long j10 = this.f12522r;
        f3.p.a aVar = f3.p.f10005b;
        if (f3.p.f(j10, aVar.a())) {
            return;
        }
        this.f12522r = aVar.a();
        z0.c cVarH0 = H0();
        Object[] objArr = cVarH0.f24249p;
        int iN = cVarH0.n();
        for (int i10 = 0; i10 < iN; i10++) {
            ((n0) objArr[i10]).Q0();
        }
    }

    private final void R1(n0 n0Var) {
        if (m9.t.a(n0Var, this.f12528x)) {
            return;
        }
        this.f12528x = n0Var;
        if (n0Var != null) {
            this.V.a();
            __NativeAlias_h1_bf2635 h1VarX2 = X().x2();
            for (__NativeAlias_h1_bf2635 h1VarV0 = v0(); !m9.t.a(h1VarV0, h1VarX2) && h1VarV0 != null; h1VarV0 = h1VarV0.x2()) {
                h1VarV0.g2();
            }
        } else {
            this.V.I();
        }
        P0();
    }

    private final void U0() {
        n0 n0Var;
        if (this.f12529y > 0) {
            this.B = true;
        }
        if (!this.f12520p || (n0Var = this.C) == null) {
            return;
        }
        n0Var.U0();
    }

    public static /* synthetic */ boolean Z0(n0 n0Var, f3.b bVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bVar = n0Var.V.k();
        }
        return n0Var.Y0(bVar);
    }

    private final void o1(n0 n0Var) {
        if (n0Var.V.c() > 0) {
            s0 s0Var = this.V;
            s0Var.L(s0Var.c() - 1);
        }
        if (this.D != null) {
            n0Var.G();
        }
        n0Var.C = null;
        if (n0Var.f12518e0 > 0) {
            N1(this.f12518e0 - 1);
        }
        n0Var.v0().f3(null);
        if (n0Var.f12520p) {
            this.f12529y--;
            z0.c cVarC = n0Var.f12530z.c();
            Object[] objArr = cVarC.f24249p;
            int iN = cVarC.n();
            for (int i10 = 0; i10 < iN; i10++) {
                ((n0) objArr[i10]).v0().f3(null);
            }
        }
        U0();
        r1();
    }

    private final void q1() {
        P0();
        n0 n0VarZ0 = z0();
        if (n0VarZ0 != null) {
            n0VarZ0.N0();
        }
        O0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int r(n0 n0Var, n0 n0Var2) {
        return n0Var.F0() == n0Var2.F0() ? m9.t.g(n0Var.A0(), n0Var2.A0()) : Float.compare(n0Var.F0(), n0Var2.F0());
    }

    private final void t1() {
        if (this.B) {
            this.B = false;
            z0.c cVar = this.A;
            if (cVar == null) {
                cVar = new z0.c(new n0[16], 0);
                this.A = cVar;
            }
            cVar.k();
            z0.c cVarC = this.f12530z.c();
            Object[] objArr = cVarC.f24249p;
            int iN = cVarC.n();
            for (int i10 = 0; i10 < iN; i10++) {
                n0 n0Var = (n0) objArr[i10];
                if (n0Var.f12520p) {
                    cVar.h(cVar.n(), n0Var.H0());
                } else {
                    cVar.b(n0Var);
                }
            }
            this.V.C();
        }
    }

    private final c0 u0() {
        c0 c0Var = this.M;
        if (c0Var != null) {
            return c0Var;
        }
        c0 c0Var2 = new c0(this, n0());
        this.M = c0Var2;
        return c0Var2;
    }

    public static /* synthetic */ boolean v1(n0 n0Var, f3.b bVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bVar = n0Var.V.j();
        }
        return n0Var.u1(bVar);
    }

    private final void z(k1.n nVar) {
        boolean zP = this.U.p(__NativeAlias_j1_bf2635.a(16));
        boolean zP2 = this.U.p(__NativeAlias_j1_bf2635.a(Spliterator.IMMUTABLE));
        this.Z = nVar;
        this.U.E(nVar);
        boolean zP3 = this.U.p(__NativeAlias_j1_bf2635.a(16));
        boolean zP4 = this.U.p(__NativeAlias_j1_bf2635.a(Spliterator.IMMUTABLE));
        this.V.Z();
        if (this.f12528x == null && this.U.p(__NativeAlias_j1_bf2635.a(ConstantsKt.MINIMUM_BLOCK_SIZE))) {
            R1(this);
        }
        if (zP == zP3 && zP2 == zP4) {
            return;
        }
        r0.b(this).getRectManager().q(this, zP4, zP3);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003f  */
    public final void A(__NativeAlias_t1_bf2635 t1Var) {
        boolean z10;
        n0 n0Var;
        if (!(this.D == null)) {
            __NativeProbeChecks.checkB("Cannot attach " + this + " as it already is attached.  Tree: " + F(this, 0, 1, null));
        }
        n0 n0Var2 = this.C;
        if (n0Var2 == null) {
            z10 = true;
        } else if (m9.t.a(n0Var2 != null ? n0Var2.D : null, t1Var)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Attaching to a different owner(");
            sb2.append(t1Var);
            sb2.append(") than the parent's owner(");
            n0 n0VarZ0 = z0();
            sb2.append(n0VarZ0 != null ? n0VarZ0.D : null);
            sb2.append("). This tree: ");
            sb2.append(F(this, 0, 1, null));
            sb2.append(" Parent tree: ");
            n0 n0Var3 = this.C;
            sb2.append(n0Var3 != null ? F(n0Var3, 0, 1, null) : null);
            __NativeProbeChecks.checkB(sb2.toString());
        }
        n0 n0VarZ1 = z0();
        if (n0VarZ1 == null) {
            l0().Z1(true);
            y0 y0VarI0 = i0();
            if (y0VarI0 != null) {
                y0VarI0.I1();
            }
        }
        v0().f3(n0VarZ1 != null ? n0VarZ1.X() : null);
        this.D = t1Var;
        this.E = (n0VarZ1 != null ? n0VarZ1.E : -1) + 1;
        k1.n nVar = this.f12514a0;
        if (nVar != null) {
            z(nVar);
        }
        this.f12514a0 = null;
        if (!k1.i.f13121c && this.U.p(__NativeAlias_j1_bf2635.a(8))) {
            T0();
        }
        t1Var.r(this);
        if (this.f12527w) {
            R1(this);
        } else {
            n0 n0Var4 = this.C;
            if (n0Var4 == null || (n0Var = n0Var4.f12528x) == null) {
                n0Var = this.f12528x;
            }
            R1(n0Var);
            if (this.f12528x == null && this.U.p(__NativeAlias_j1_bf2635.a(ConstantsKt.MINIMUM_BLOCK_SIZE))) {
                R1(this);
            }
        }
        if (!w()) {
            this.U.s();
        }
        z0.c cVarC = this.f12530z.c();
        Object[] objArr = cVarC.f24249p;
        int iN = cVarC.n();
        for (int i10 = 0; i10 < iN; i10++) {
            ((n0) objArr[i10]).A(t1Var);
        }
        if (!w()) {
            this.U.y();
        }
        P0();
        if (n0VarZ1 != null) {
            n0VarZ1.P0();
        }
        l9.l lVar = this.f12515b0;
        if (lVar != null) {
            lVar.m(t1Var);
        }
        this.V.Z();
        if (k1.i.f13121c && !w() && this.U.p(__NativeAlias_j1_bf2635.a(8))) {
            T0();
        }
        t1Var.s(this);
    }

    public final int A0() {
        return l0().B1();
    }

    public final void A1(boolean z10) {
        __NativeAlias_t1_bf2635 t1Var;
        if (this.f12520p || (t1Var = this.D) == null) {
            return;
        }
        t1Var.A(this, true, z10);
    }

    public final androidx.compose.ui.layout.j B0() {
        return this.W;
    }

    public final void C() {
        this.S = this.R;
        this.R = g.NotUsed;
        z0.c cVarH0 = H0();
        Object[] objArr = cVarH0.f24249p;
        int iN = cVarH0.n();
        for (int i10 = 0; i10 < iN; i10++) {
            n0 n0Var = (n0) objArr[i10];
            if (n0Var.R != g.NotUsed) {
                n0Var.C();
            }
        }
    }

    public final void C1(boolean z10, boolean z11, boolean z12) {
        if (!(this.f12528x != null)) {
            __NativeProbeChecks.checkB("Lookahead measure cannot be requested on a node that is not a part of the LookaheadScope");
        }
        __NativeAlias_t1_bf2635 t1Var = this.D;
        if (t1Var == null || this.F || this.f12520p) {
            return;
        }
        t1Var.w(this, true, z10, z11);
        if (z12) {
            y0 y0VarI0 = i0();
            m9.t.b(y0VarI0);
            y0VarI0.C1(z10);
        }
    }

    public t4 D0() {
        return this.P;
    }

    public int E0() {
        return this.V.A();
    }

    public final void E1(boolean z10) {
        __NativeAlias_t1_bf2635 t1Var;
        if (this.f12520p || (t1Var = this.D) == null) {
            return;
        }
        s1.e(t1Var, this, false, z10, 2, null);
    }

    public final void G() {
        __NativeAlias_t1_bf2635 t1Var = this.D;
        if (t1Var == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Cannot detach node that is already detached!  Tree: ");
            n0 n0VarZ0 = z0();
            sb2.append(n0VarZ0 != null ? F(n0VarZ0, 0, 1, null) : null);
            __NativeProbeChecks.checkC(sb2.toString());
            throw new y8.k();
        }
        n0 n0VarZ1 = z0();
        if (n0VarZ1 != null) {
            n0VarZ1.N0();
            n0VarZ1.P0();
            a1 a1VarL0 = l0();
            g gVar = g.NotUsed;
            a1VarL0.Y1(gVar);
            y0 y0VarI0 = i0();
            if (y0VarI0 != null) {
                y0VarI0.W1(gVar);
            }
        }
        this.V.K();
        __NativeAlias_h1_bf2635 h1VarX2 = X().x2();
        for (__NativeAlias_h1_bf2635 h1VarV0 = v0(); !m9.t.a(h1VarV0, h1VarX2) && h1VarV0 != null; h1VarV0 = h1VarV0.x2()) {
            h1VarV0.O2();
        }
        l9.l lVar = this.f12516c0;
        if (lVar != null) {
            lVar.m(t1Var);
        }
        if (!k1.i.f13121c && this.U.p(__NativeAlias_j1_bf2635.a(8))) {
            T0();
        }
        this.U.z();
        this.F = true;
        z0.c cVarC = this.f12530z.c();
        Object[] objArr = cVarC.f24249p;
        int iN = cVarC.n();
        for (int i10 = 0; i10 < iN; i10++) {
            ((n0) objArr[i10]).G();
        }
        y8.n0 n0Var = y8.n0.f23721a;
        this.F = false;
        this.U.t();
        t1Var.G(this);
        this.D = null;
        this.f12522r = f3.p.f10005b.a();
        R1(null);
        this.E = 0;
        l0().P1();
        y0 y0VarI1 = i0();
        if (y0VarI1 != null) {
            y0VarI1.L1();
        }
        if (k1.i.f13121c && this.U.p(__NativeAlias_j1_bf2635.a(8))) {
            q2.k kVar = this.H;
            this.H = null;
            this.G = false;
            t1Var.getSemanticsOwner().e(this, kVar);
            t1Var.D();
        }
    }

    public final z0.c G0() {
        if (this.K) {
            this.J.k();
            z0.c cVar = this.J;
            cVar.h(cVar.n(), H0());
            this.J.z(f12513l0);
            this.K = false;
        }
        return this.J;
    }

    public final void G1(boolean z10, boolean z11, boolean z12) {
        __NativeAlias_t1_bf2635 t1Var;
        if (this.F || this.f12520p || (t1Var = this.D) == null) {
            return;
        }
        s1.d(t1Var, this, false, z10, z11, 2, null);
        if (z12) {
            l0().E1(z10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v6 */
    public final void H() {
        if (f0() != e.Idle || e0() || m0() || w() || !u()) {
            return;
        }
        f1 f1Var = this.U;
        int iA = __NativeAlias_j1_bf2635.a(Spliterator.NONNULL);
        if ((f1.c(f1Var) & iA) != 0) {
            for (k1.n.c cVarK = f1Var.k(); cVarK != null; cVarK = cVarK.z1()) {
                if ((cVarK.D1() & iA) != 0) {
                    k1.n.c I = cVarK;
                    z0.c cVar = null;
                    while (I != null) {
                        if (I instanceof x) {
                            x xVar = (x) I;
                            xVar.T0(l.k(xVar, __NativeAlias_j1_bf2635.a(Spliterator.NONNULL)));
                        } else if ((I.D1() & iA) != 0 && (I instanceof n)) {
                            k1.n.c cVarF2 = ((n) I).f2();
                            int i10 = 0;
                            I = I;
                            cVar = cVar;
                            while (cVarF2 != null) {
                                if ((cVarF2.D1() & iA) != 0) {
                                    i10++;
                                    if (i10 == 1) {
                                        cVar = cVar;
                                        I = cVarF2;
                                    } else {
                                        if (cVar == null) {
                                            cVar = new z0.c(new k1.n.c[16], 0);
                                        }
                                        if (I != null) {
                                            cVar.b(I);
                                            I = null;
                                        }
                                        cVar.b(cVarF2);
                                    }
                                }
                                cVarF2 = cVarF2.z1();
                                I = I;
                                cVar = cVar;
                            }
                            if (i10 == 1) {
                            }
                        }
                        I = l.i(cVar);
                    }
                }
                if ((cVarK.y1() & iA) == 0) {
                    return;
                }
            }
        }
    }

    public final z0.c H0() {
        Z1();
        if (this.f12529y == 0) {
            return this.f12530z.c();
        }
        z0.c cVar = this.A;
        m9.t.b(cVar);
        return cVar;
    }

    public final void I(r1.g1 g1Var, u1.c cVar) {
        try {
            v0().d2(g1Var, cVar);
            y8.n0 n0Var = y8.n0.f23721a;
        } catch (Throwable th) {
            try {
                L1(th);
            } catch (Throwable failure) {
                throw n0.<RuntimeException>__r977Rethrow(failure);
            }
            throw new y8.k();
        }
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException __r977Rethrow(Throwable failure) throws T {
        throw (T) failure;
    }

    public final void I0(long j10, y yVar, int i10, boolean z10) {
        v0().F2(__NativeAlias_h1_bf2635.f12447d0.a(), __NativeAlias_h1_bf2635.j2(v0(), j10, false, 2, null), yVar, i10, z10);
    }

    public final void I1(n0 n0Var) {
        if (h.f12545a[n0Var.f0().ordinal()] != 1) {
            throw new IllegalStateException("Unexpected state " + n0Var.f0());
        }
        if (n0Var.h0()) {
            D1(n0Var, true, false, false, 6, null);
            return;
        }
        if (n0Var.g0()) {
            n0Var.A1(true);
        }
        if (n0Var.m0()) {
            H1(n0Var, true, false, false, 6, null);
        } else if (n0Var.e0()) {
            n0Var.E1(true);
        }
    }

    public final boolean K() {
        j2.b bVarO;
        j2.a aVarH;
        s0 s0Var = this.V;
        return s0Var.b().h().k() || !((bVarO = s0Var.o()) == null || (aVarH = bVarO.h()) == null || !aVarH.k());
    }

    public final void K0(long j10, y yVar, int i10, boolean z10) {
        v0().F2(__NativeAlias_h1_bf2635.f12447d0.b(), __NativeAlias_h1_bf2635.j2(v0(), j10, false, 2, null), yVar, d2.m0.f9120a.d(), z10);
    }

    public final void K1() {
        z0.c cVarH0 = H0();
        Object[] objArr = cVarH0.f24249p;
        int iN = cVarH0.n();
        for (int i10 = 0; i10 < iN; i10++) {
            n0 n0Var = (n0) objArr[i10];
            g gVar = n0Var.S;
            n0Var.R = gVar;
            if (gVar != g.NotUsed) {
                n0Var.K1();
            }
        }
    }

    public final boolean L() {
        return this.f12514a0 != null;
    }

    public final Void L1(Throwable th) throws Throwable {
        j1.f fVarC0 = C0();
        if (fVarC0 == null) {
            throw th;
        }
        fVarC0.e(th, this);
        throw th;
    }

    public final boolean M() {
        return this.T;
    }

    public final void M0(int i10, n0 n0Var) {
        if (!(n0Var.C == null || n0Var.D == null)) {
            __NativeProbeChecks.checkB(J(n0Var));
        }
        n0Var.C = this;
        this.f12530z.a(i10, n0Var);
        r1();
        if (n0Var.f12520p) {
            this.f12529y++;
        }
        U0();
        __NativeAlias_t1_bf2635 t1Var = this.D;
        if (t1Var != null) {
            n0Var.A(t1Var);
        }
        if (n0Var.V.c() > 0) {
            s0 s0Var = this.V;
            s0Var.L(s0Var.c() + 1);
        }
        if (n0Var.f12518e0 > 0) {
            N1(this.f12518e0 + 1);
        }
    }

    public final void M1(boolean z10) {
        this.T = z10;
    }

    public final List N() {
        y0 y0VarI0 = i0();
        m9.t.b(y0VarI0);
        return y0VarI0.f1();
    }

    public final void N0() {
        __NativeAlias_h1_bf2635 h1VarY = Y();
        if (h1VarY != null) {
            h1VarY.H2();
            return;
        }
        n0 n0VarZ0 = z0();
        if (n0VarZ0 != null) {
            n0VarZ0.N0();
        }
    }

    public final void N1(int i10) {
        n0 n0VarZ0;
        n0 n0VarZ1;
        int i11 = this.f12518e0;
        if (i11 != i10) {
            if (i10 > 0 && i11 == 0 && (n0VarZ1 = z0()) != null) {
                n0VarZ1.N1(n0VarZ1.f12518e0 + 1);
            }
            if (i10 == 0 && this.f12518e0 > 0 && (n0VarZ0 = z0()) != null) {
                n0VarZ0.N1(n0VarZ0.f12518e0 - 1);
            }
            this.f12518e0 = i10;
        }
    }

    public final List O() {
        return l0().l1();
    }

    public final void O0() {
        __NativeAlias_h1_bf2635 h1VarV0 = v0();
        __NativeAlias_h1_bf2635 h1VarX = X();
        while (h1VarV0 != h1VarX) {
            m9.t.c(h1VarV0, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            j0 j0Var = (j0) h1VarV0;
            __NativeAlias_r1_bf2635 r1VarQ2 = j0Var.q2();
            if (r1VarQ2 != null) {
                r1VarQ2.invalidate();
            }
            h1VarV0 = j0Var.x2();
        }
        __NativeAlias_r1_bf2635 r1VarQ3 = X().q2();
        if (r1VarQ3 != null) {
            r1VarQ3.invalidate();
        }
    }

    public final void O1(boolean z10) {
        this.Y = z10;
    }

    public final List P() {
        return H0().j();
    }

    public final void P0() {
        if (this.f12520p) {
            n0 n0VarZ0 = z0();
            if (n0VarZ0 != null) {
                n0VarZ0.P0();
                return;
            }
            return;
        }
        if (this.f12528x != null) {
            D1(this, false, false, false, 7, null);
        } else {
            H1(this, false, false, false, 7, null);
        }
    }

    public final void P1(g gVar) {
        this.R = gVar;
    }

    public x0.k0 Q() {
        return this.Q;
    }

    public final void Q1(long j10) {
        this.f12523s = j10;
    }

    public f3.e R() {
        return this.N;
    }

    public final void R0() {
        if (this.f12518e0 == 0 || e0() || m0() || this.f12517d0) {
            return;
        }
        r0.b(this).F(this);
    }

    public final int S() {
        return this.E;
    }

    public final void S0() {
        this.V.B();
    }

    public final void S1(boolean z10) {
        this.f12517d0 = z10;
    }

    public final List T() {
        return this.f12530z.c().j();
    }

    public final void T0() {
        if (this.I) {
            return;
        }
        if (!k1.i.f13121c) {
            this.H = null;
            r0.b(this).D();
        } else {
            if (this.U.r() || L()) {
                this.G = true;
                return;
            }
            q2.k kVar = this.H;
            this.H = B();
            this.G = false;
            __NativeAlias_t1_bf2635 t1VarB = r0.b(this);
            t1VarB.getSemanticsOwner().e(this, kVar);
            t1VarB.D();
        }
    }

    public final void T1(long j10) {
        this.f12522r = j10;
    }

    public final int U() {
        return this.f12518e0;
    }

    public final void U1(long j10) {
        this.f12524t = j10;
    }

    public final boolean V() {
        long jP2 = X().p2();
        return f3.b.j(jP2) && f3.b.i(jP2);
    }

    public final boolean V0() {
        return l0().G1();
    }

    public final void V1(boolean z10) {
        this.f12525u = z10;
    }

    public int W() {
        return this.V.i();
    }

    public final Boolean W0() {
        y0 y0VarI0 = i0();
        if (y0VarI0 != null) {
            return Boolean.valueOf(y0VarI0.u());
        }
        return null;
    }

    public void W1(int i10) {
        this.f12521q = i10;
    }

    public final __NativeAlias_h1_bf2635 X() {
        return this.U.l();
    }

    public final boolean X0() {
        return this.f12527w;
    }

    public final void X1(boolean z10) {
        this.G = z10;
    }

    public final __NativeAlias_h1_bf2635 Y() {
        if (this.Y) {
            __NativeAlias_h1_bf2635 h1VarX = X();
            __NativeAlias_h1_bf2635 h1VarY2 = v0().y2();
            this.X = null;
            while (!m9.t.a(h1VarX, h1VarY2)) {
                if ((h1VarX != null ? h1VarX.q2() : null) != null) {
                    this.X = h1VarX;
                    break;
                }
                h1VarX = h1VarX != null ? h1VarX.y2() : null;
            }
        }
        __NativeAlias_h1_bf2635 h1Var = this.X;
        if (h1Var == null || h1Var.q2() != null) {
            return h1Var;
        }
        __NativeProbeChecks.checkC("layer was not set");
        throw new y8.k();
    }

    public final boolean Y0(f3.b bVar) {
        if (bVar == null || this.f12528x == null) {
            return false;
        }
        y0 y0VarI0 = i0();
        m9.t.b(y0VarI0);
        long packed = bVar.q();
        try {
            return y0VarI0.P1(packed);
        } catch (Throwable nativeFailure) {
            throw n0.<RuntimeException>nativeRethrow(nativeFailure);
        }
    }

    public final void Y1(androidx.compose.ui.layout.j jVar) {
        this.W = jVar;
    }

    public View Z() {
        return null;
    }

    public final void Z1() {
        if (this.f12529y > 0) {
            t1();
        }
    }

    @Override // j2.g
    public void a(f3.e eVar) {
        if (m9.t.a(this.N, eVar)) {
            return;
        }
        this.N = eVar;
        q1();
        for (k1.n.c cVarK = this.U.k(); cVarK != null; cVarK = cVarK.z1()) {
            cVarK.M1();
        }
    }

    public final g a0() {
        return this.R;
    }

    public final void a1() {
        if (this.R == g.NotUsed) {
            D();
        }
        y0 y0VarI0 = i0();
        m9.t.b(y0VarI0);
        y0VarI0.Q1();
    }

    @Override // j2.g
    public void b(f3.v vVar) {
        if (this.O != vVar) {
            this.O = vVar;
            q1();
            for (k1.n.c cVarK = this.U.k(); cVarK != null; cVarK = cVarK.z1()) {
                cVarK.O1();
            }
        }
    }

    public final long b0() {
        return this.f12523s;
    }

    public final void b1() {
        this.V.D();
    }

    @Override // q2.m
    public q2.k c() {
        if (!f() || w() || !this.U.p(__NativeAlias_j1_bf2635.a(8))) {
            return null;
        }
        if (!k1.i.f13121c && this.H == null) {
            this.H = B();
        }
        return this.H;
    }

    @Override // j2.u1
    public boolean c0() {
        return f();
    }

    public final void c1() {
        this.V.E();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    @Override // j2.t1.b
    public void d() {
        __NativeAlias_h1_bf2635 h1VarX = X();
        int iA = __NativeAlias_j1_bf2635.a(Uuid.SIZE_BITS);
        boolean zI = __NativeAlias_k1.i(iA);
        k1.n.c cVarW2 = h1VarX.w2();
        if (!zI && (cVarW2 = cVarW2.F1()) == null) {
            return;
        }
        for (k1.n.c cVarC2 = h1VarX.C2(zI); cVarC2 != null && (cVarC2.y1() & iA) != 0; cVarC2 = cVarC2.z1()) {
            if ((cVarC2.D1() & iA) != 0) {
                k1.n.c I = cVarC2;
                z0.c cVar = null;
                while (I != null) {
                    if (I instanceof g0) {
                        ((g0) I).P(X());
                    } else if ((I.D1() & iA) != 0 && (I instanceof n)) {
                        k1.n.c cVarF2 = ((n) I).f2();
                        int i10 = 0;
                        I = I;
                        cVar = cVar;
                        while (cVarF2 != null) {
                            if ((cVarF2.D1() & iA) != 0) {
                                i10++;
                                if (i10 == 1) {
                                    cVar = cVar;
                                    I = cVarF2;
                                } else {
                                    if (cVar == null) {
                                        cVar = new z0.c(new k1.n.c[16], 0);
                                    }
                                    if (I != null) {
                                        cVar.b(I);
                                        I = null;
                                    }
                                    cVar.b(cVarF2);
                                }
                            }
                            cVarF2 = cVarF2.z1();
                            I = I;
                            cVar = cVar;
                        }
                        if (i10 == 1) {
                        }
                    }
                    I = l.i(cVar);
                }
            }
            if (cVarC2 == cVarW2) {
                return;
            }
        }
    }

    public final s0 d0() {
        return this.V;
    }

    public final void d1() {
        this.V.F();
    }

    @Override // j2.g
    public void e(h2.d0 d0Var) {
        if (m9.t.a(this.L, d0Var)) {
            return;
        }
        this.L = d0Var;
        c0 c0Var = this.M;
        if (c0Var != null) {
            c0Var.k(n0());
        }
        P0();
    }

    public final boolean e0() {
        return this.V.m();
    }

    public final void e1() {
        this.V.G();
    }

    @Override // h2.u
    public boolean f() {
        return this.D != null;
    }

    public final e f0() {
        return this.V.n();
    }

    public final int f1(int i10) {
        return u0().b(i10);
    }

    @Override // j2.g
    public void g(int i10) {
        this.f12526v = i10;
    }

    public final boolean g0() {
        return this.V.r();
    }

    public final int g1(int i10) {
        return u0().c(i10);
    }

    @Override // h2.u
    public f3.v getLayoutDirection() {
        return this.O;
    }

    @Override // x0.j
    public void h() {
        androidx.compose.ui.layout.j jVar = this.W;
        if (jVar != null) {
            jVar.h();
        }
        __NativeAlias_h1_bf2635 h1VarX2 = X().x2();
        for (__NativeAlias_h1_bf2635 h1VarV0 = v0(); !m9.t.a(h1VarV0, h1VarX2) && h1VarV0 != null; h1VarV0 = h1VarV0.x2()) {
            h1VarV0.S2();
        }
    }

    public final boolean h0() {
        return this.V.t();
    }

    public final int h1(int i10) {
        return u0().d(i10);
    }

    @Override // q2.m
    public q2.m i() {
        return z0();
    }

    public final y0 i0() {
        return this.V.u();
    }

    public final int i1(int i10) {
        return u0().e(i10);
    }

    @Override // x0.j
    public void j() {
        androidx.compose.ui.layout.j jVar = this.W;
        if (jVar != null) {
            jVar.j();
        }
        this.f12519f0 = true;
        J1();
        if (f()) {
            if (k1.i.f13121c) {
                this.H = null;
                this.G = false;
            } else {
                T0();
            }
        }
        __NativeAlias_t1_bf2635 t1Var = this.D;
        if (t1Var != null) {
            t1Var.j(this);
        }
    }

    public final n0 j0() {
        return this.f12528x;
    }

    public final int j1(int i10) {
        return u0().f(i10);
    }

    @Override // q2.m
    public List k() {
        return P();
    }

    public final p0 k0() {
        return r0.b(this).getSharedDrawScope();
    }

    public final int k1(int i10) {
        return u0().g(i10);
    }

    @Override // j2.g
    public void l(k1.n nVar) {
        if (!(!this.f12520p || q0() == k1.n.f13140a)) {
            __NativeProbeChecks.checkA("Modifiers are not supported on virtual LayoutNodes");
        }
        if (w()) {
            __NativeProbeChecks.checkA("modifier is updated when deactivated");
        }
        if (!f()) {
            this.f12514a0 = nVar;
            return;
        }
        z(nVar);
        if (this.G) {
            T0();
        }
    }

    public final a1 l0() {
        return this.V.v();
    }

    public final int l1(int i10) {
        return u0().h(i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // j2.g
    public void m(x0.k0 k0Var) {
        this.Q = k0Var;
        a((f3.e) k0Var.c(androidx.compose.ui.platform.c2.e()));
        b((f3.v) k0Var.c(androidx.compose.ui.platform.c2.j()));
        n((t4) k0Var.c(androidx.compose.ui.platform.c2.p()));
        f1 f1Var = this.U;
        int iA = __NativeAlias_j1_bf2635.a(32768);
        if ((f1.c(f1Var) & iA) != 0) {
            for (k1.n.c cVarK = f1Var.k(); cVarK != null; cVarK = cVarK.z1()) {
                if ((cVarK.D1() & iA) != 0) {
                    k1.n.c I = cVarK;
                    z0.c cVar = null;
                    while (I != null) {
                        if (I instanceof j2.h) {
                            k1.n.c cVarB = ((j2.h) I).B();
                            if (cVarB.I1()) {
                                __NativeAlias_k1.e(cVarB);
                            } else {
                                cVarB.b2(true);
                            }
                        } else if ((I.D1() & iA) != 0 && (I instanceof n)) {
                            k1.n.c cVarF2 = ((n) I).f2();
                            int i10 = 0;
                            while (cVarF2 != null) {
                                if ((cVarF2.D1() & iA) != 0) {
                                    i10++;
                                    if (i10 == 1) {
                                        I = I;
                                        cVar = cVar;
                                        cVar = cVar;
                                        I = cVarF2;
                                    } else {
                                        if (cVar == null) {
                                            cVar = new z0.c(new k1.n.c[16], 0);
                                        }
                                        if (I != null) {
                                            cVar.b(I);
                                            I = null;
                                        }
                                        cVar.b(cVarF2);
                                    }
                                } else {
                                    I = I;
                                    cVar = cVar;
                                }
                                cVarF2 = cVarF2.z1();
                                I = I;
                                cVar = cVar;
                            }
                            if (i10 == 1) {
                                I = I;
                                cVar = cVar;
                            } else {
                                I = I;
                                cVar = cVar;
                            }
                        }
                        I = l.i(cVar);
                    }
                }
                if ((cVarK.y1() & iA) == 0) {
                    return;
                }
            }
        }
    }

    public final boolean m0() {
        return this.V.w();
    }

    public final int m1(int i10) {
        return u0().i(i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v4 */
    @Override // j2.g
    public void n(t4 t4Var) {
        if (m9.t.a(this.P, t4Var)) {
            return;
        }
        this.P = t4Var;
        f1 f1Var = this.U;
        int iA = __NativeAlias_j1_bf2635.a(16);
        if ((f1.c(f1Var) & iA) != 0) {
            for (k1.n.c cVarK = f1Var.k(); cVarK != null; cVarK = cVarK.z1()) {
                if ((cVarK.D1() & iA) != 0) {
                    k1.n.c I = cVarK;
                    z0.c cVar = null;
                    while (I != null) {
                        if (I instanceof a2) {
                            ((a2) I).m1();
                        } else if ((I.D1() & iA) != 0 && (I instanceof n)) {
                            k1.n.c cVarF2 = ((n) I).f2();
                            int i10 = 0;
                            I = I;
                            cVar = cVar;
                            while (cVarF2 != null) {
                                if ((cVarF2.D1() & iA) != 0) {
                                    i10++;
                                    if (i10 == 1) {
                                        cVar = cVar;
                                        I = cVarF2;
                                    } else {
                                        if (cVar == null) {
                                            cVar = new z0.c(new k1.n.c[16], 0);
                                        }
                                        if (I != null) {
                                            cVar.b(I);
                                            I = null;
                                        }
                                        cVar.b(cVarF2);
                                    }
                                }
                                cVarF2 = cVarF2.z1();
                                I = I;
                                cVar = cVar;
                            }
                            if (i10 == 1) {
                            }
                        }
                        I = l.i(cVar);
                    }
                }
                if ((cVarK.y1() & iA) == 0) {
                    return;
                }
            }
        }
    }

    public h2.d0 n0() {
        return this.L;
    }

    public final void n1(int i10, int i11, int i12) {
        if (i10 == i11) {
            return;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            this.f12530z.a(i10 > i11 ? i11 + i13 : (i11 + i12) - 2, (n0) this.f12530z.d(i10 > i11 ? i10 + i13 : i10));
        }
        r1();
        U0();
        P0();
    }

    @Override // x0.j
    public void o() {
        if (!f()) {
            __NativeProbeChecks.checkA("onReuse is only expected on attached node");
        }
        androidx.compose.ui.layout.j jVar = this.W;
        if (jVar != null) {
            jVar.o();
        }
        this.I = false;
        if (w()) {
            this.f12519f0 = false;
            if (!k1.i.f13121c) {
                T0();
            }
        } else {
            J1();
        }
        int iV = v();
        W1(q2.q.b());
        __NativeAlias_t1_bf2635 t1Var = this.D;
        if (t1Var != null) {
            t1Var.n(this, iV);
        }
        this.U.s();
        this.U.y();
        if (k1.i.f13121c && this.U.p(__NativeAlias_j1_bf2635.a(8))) {
            T0();
        }
        I1(this);
        __NativeAlias_t1_bf2635 t1Var2 = this.D;
        if (t1Var2 != null) {
            t1Var2.B(this, iV);
        }
    }

    public final g o0() {
        return l0().z1();
    }

    @Override // q2.m
    public boolean p() {
        return v0().K2();
    }

    public final g p0() {
        g gVarY1;
        y0 y0VarI0 = i0();
        return (y0VarI0 == null || (gVarY1 = y0VarI0.y1()) == null) ? g.NotUsed : gVarY1;
    }

    public final void p1() {
        this.f12525u = true;
        z0.c cVarH0 = H0();
        Object[] objArr = cVarH0.f24249p;
        int iN = cVarH0.n();
        for (int i10 = 0; i10 < iN; i10++) {
            ((n0) objArr[i10]).Q0();
        }
    }

    public k1.n q0() {
        return this.Z;
    }

    public final boolean r0() {
        return this.f12517d0;
    }

    public final void r1() {
        if (!this.f12520p) {
            this.K = true;
            return;
        }
        n0 n0VarZ0 = z0();
        if (n0VarZ0 != null) {
            n0VarZ0.r1();
        }
    }

    public final f1 s0() {
        return this.U;
    }

    public final void s1(int i10, int i11) {
        androidx.compose.ui.layout.s.a placementScope;
        __NativeAlias_h1_bf2635 h1VarX;
        if (this.R == g.NotUsed) {
            D();
        }
        n0 n0VarZ0 = z0();
        if (n0VarZ0 == null || (h1VarX = n0VarZ0.X()) == null || (placementScope = h1VarX.x1()) == null) {
            placementScope = r0.b(this).getPlacementScope();
        }
        androidx.compose.ui.layout.s.a.P(placementScope, l0(), i10, i11, 0.0f, 4, null);
    }

    @Override // h2.u
    public h2.q t() {
        return X();
    }

    public final long t0() {
        return this.f12522r;
    }

    public String toString() {
        return __NativeAlias_b3_7ca6ee.a(this, null) + " children: " + P().size() + " measurePolicy: " + n0() + " deactivated: " + w();
    }

    @Override // h2.u
    public boolean u() {
        return l0().u();
    }

    public final boolean u1(f3.b bVar) {
        if (bVar == null) {
            return false;
        }
        if (this.R == g.NotUsed) {
            C();
        }
        a1 a1Var = l0();
        long packed = bVar.q();
        try {
            return a1Var.U1(packed);
        } catch (Throwable nativeFailure) {
            throw n0.<RuntimeException>nativeRethrow(nativeFailure);
        }
    }

    @Override // h2.u
    public int v() {
        return this.f12521q;
    }

    public final __NativeAlias_h1_bf2635 v0() {
        return this.U.n();
    }

    @Override // h2.u
    public boolean w() {
        return this.f12519f0;
    }

    public final long w0() {
        return this.f12524t;
    }

    public final void w1() {
        int iN = this.f12530z.c().n();
        while (true) {
            iN--;
            if (-1 >= iN) {
                this.f12530z.b();
                return;
            }
            o1((n0) this.f12530z.c().f24249p[iN]);
        }
    }

    public final boolean x0() {
        return this.f12525u;
    }

    public final void x1(int i10, int i11) {
        if (!(i11 >= 0)) {
            __NativeProbeChecks.checkA("count (" + i11 + ") must be greater than 0");
        }
        int i12 = (i11 + i10) - 1;
        if (i10 > i12) {
            return;
        }
        while (true) {
            o1((n0) this.f12530z.c().f24249p[i12]);
            if (i12 == i10) {
                return;
            } else {
                i12--;
            }
        }
    }

    public final __NativeAlias_t1_bf2635 y0() {
        return this.D;
    }

    public final void y1() {
        if (this.R == g.NotUsed) {
            D();
        }
        l0().V1();
    }

    public final n0 z0() {
        n0 n0Var = this.C;
        while (n0Var != null && n0Var.f12520p) {
            n0Var = n0Var.C;
        }
        return n0Var;
    }

    public final void z1() {
        if (this.I) {
            return;
        }
        r0.b(this).I(this);
    }

    public /* synthetic */ n0(boolean z10, int i10, int i11, m9.k kVar) {
        this((i11 & 1) != 0 ? false : z10, (i11 & 2) != 0 ? q2.q.b() : i10);
    }


    public static final void y(n0 n0Var, boolean z10) {
        n0Var.F = z10;
    }


    private static <E extends Throwable> RuntimeException nativeRethrow(Throwable failure) throws E {
        throw (E) failure;
    }
}
