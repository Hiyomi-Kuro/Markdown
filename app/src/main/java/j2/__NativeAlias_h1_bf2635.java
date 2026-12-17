package j2;

import java.util.Map;
import static g2.__NativeProbeChecks.checkA;
import static g2.__NativeProbeChecks.checkB;
import static g2.__NativeProbeChecks.checkC;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.uuid.Uuid;
import r1.c3;
import r1.d3;
import r1.g3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class __NativeAlias_h1_bf2635 extends w0 implements h2.b0, h2.q, __NativeAlias_u1_bf2635 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final e f12447d0 = new e(null);

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final l9.l f12448e0 = d.f12459q;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final l9.l f12449f0 = c.f12458q;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final androidx.compose.ui.graphics.h f12450g0 = new androidx.compose.ui.graphics.h();

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final e0 f12451h0 = new e0();

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final float[] f12452i0 = c3.c(null, 1, null);

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final f f12453j0 = new a();

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final f f12454k0 = new b();
    private final n0 F;
    private boolean G;
    private boolean H;
    private __NativeAlias_h1_bf2635 I;
    private __NativeAlias_h1_bf2635 J;
    private boolean K;
    private boolean L;
    private l9.l M;
    private h2.e0 Q;
    private p.k0 R;
    private float T;
    private q1.c U;
    private e0 V;
    private u1.c W;
    private r1.g1 X;
    private l9.p Y;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private boolean f12455a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private __NativeAlias_r1_bf2635 f12456b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private u1.c f12457c0;
    private f3.e N;
    private f3.v O;
    private float P = 0.8f;
    private long S = f3.p.f10005b.b();
    private final l9.a Z = new i(this);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements f {
        a() {
        }

        @Override // j2.h1.f
        public int a() {
            return __NativeAlias_j1_bf2635.a(16);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v0, types: [k1.n$c] */
        /* JADX WARN: Type inference failed for: r10v1, types: [k1.n$c] */
        /* JADX WARN: Type inference failed for: r10v10 */
        /* JADX WARN: Type inference failed for: r10v11 */
        /* JADX WARN: Type inference failed for: r10v12 */
        /* JADX WARN: Type inference failed for: r10v4 */
        /* JADX WARN: Type inference failed for: r10v5, types: [k1.n$c] */
        /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r10v7 */
        /* JADX WARN: Type inference failed for: r10v8 */
        /* JADX WARN: Type inference failed for: r10v9 */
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
        /* JADX WARN: Type inference failed for: r5v4 */
        @Override // j2.h1.f
        public boolean b(k1.n.c cVar) {
            int iA = __NativeAlias_j1_bf2635.a(16);
            z0.c cVar2 = null;
            while (cVar != null) {
                if (cVar instanceof a2) {
                    if (((a2) cVar).z0()) {
                        return true;
                    }
                } else if ((cVar.D1() & iA) != 0 && (cVar instanceof n)) {
                    k1.n.c cVarF2 = ((n) cVar).f2();
                    int i10 = 0;
                    while (cVarF2 != null) {
                        if ((cVarF2.D1() & iA) != 0) {
                            i10++;
                            if (i10 == 1) {
                                cVar2 = cVar2;
                                cVar = cVar;
                                cVar2 = cVar2;
                                cVar = cVarF2;
                            } else {
                                if (cVar2 == null) {
                                    cVar2 = new z0.c(new k1.n.c[16], 0);
                                }
                                if (cVar != null) {
                                    cVar2.b(cVar);
                                    cVar = null;
                                }
                                cVar2.b(cVarF2);
                            }
                        } else {
                            cVar2 = cVar2;
                            cVar = cVar;
                        }
                        cVarF2 = cVarF2.z1();
                        cVar2 = cVar2;
                        cVar = cVar;
                    }
                    if (i10 == 1) {
                        cVar2 = cVar2;
                        cVar = cVar;
                    } else {
                        cVar2 = cVar2;
                        cVar = cVar;
                    }
                }
                cVar = j2.l.i(cVar2);
            }
            return false;
        }

        @Override // j2.h1.f
        public boolean c(n0 n0Var) {
            return true;
        }

        @Override // j2.h1.f
        public void d(n0 n0Var, long j10, y yVar, int i10, boolean z10) {
            n0Var.I0(j10, yVar, i10, z10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b implements f {
        b() {
        }

        @Override // j2.h1.f
        public int a() {
            return __NativeAlias_j1_bf2635.a(8);
        }

        @Override // j2.h1.f
        public boolean b(k1.n.c cVar) {
            return false;
        }

        @Override // j2.h1.f
        public boolean c(n0 n0Var) {
            q2.k kVarC = n0Var.c();
            boolean z10 = false;
            if (kVarC != null && kVarC.w()) {
                z10 = true;
            }
            return !z10;
        }

        @Override // j2.h1.f
        public void d(n0 n0Var, long j10, y yVar, int i10, boolean z10) {
            n0Var.K0(j10, yVar, i10, z10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final c f12458q = new c();

        c() {
            super(1);
        }

        public final void a(__NativeAlias_h1_bf2635 h1Var) {
            __NativeAlias_r1_bf2635 r1VarQ2 = h1Var.q2();
            if (r1VarQ2 != null) {
                r1VarQ2.invalidate();
            }
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((__NativeAlias_h1_bf2635) obj);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final d f12459q = new d();

        d() {
            super(1);
        }

        public final void a(__NativeAlias_h1_bf2635 h1Var) {
            if (h1Var.c0() && __NativeAlias_h1_bf2635.r3(h1Var, false, 1, null)) {
                n0 n0VarQ1 = h1Var.q1();
                s0 s0VarD0 = n0VarQ1.d0();
                if (s0VarD0.c() > 0) {
                    if (s0VarD0.e() || s0VarD0.f()) {
                        n0.F1(n0VarQ1, false, 1, null);
                    }
                    s0VarD0.v().M1();
                }
                n0VarQ1.p1();
                __NativeAlias_t1_bf2635 t1VarB = r0.b(n0VarQ1);
                r2.b rectManager = t1VarB.getRectManager();
                if (h1Var == n0VarQ1.v0()) {
                    rectManager.l(n0VarQ1, false);
                    rectManager.j(n0VarQ1);
                } else {
                    rectManager.k(n0VarQ1);
                }
                if (n0VarQ1.U() > 0) {
                    t1VarB.F(n0VarQ1);
                }
            }
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((__NativeAlias_h1_bf2635) obj);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class e {
        public /* synthetic */ e(m9.k kVar) {
            this();
        }

        public final f a() {
            return __NativeAlias_h1_bf2635.f12453j0;
        }

        public final f b() {
            return __NativeAlias_h1_bf2635.f12454k0;
        }

        private e() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface f {
        int a();

        boolean b(k1.n.c cVar);

        boolean c(n0 n0Var);

        void d(n0 n0Var, long j10, y yVar, int i10, boolean z10);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class g extends m9.v implements l9.p {
        final __NativeAlias_h1_bf2635 q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ l9.a f12461r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(__NativeAlias_h1_bf2635 owner, l9.a aVar) {
            super(2);
            this.q = owner;
            this.f12461r = aVar;
        }

        public final void a(r1.g1 g1Var, u1.c cVar) {
            if (!this.q.q1().u()) {
                this.q.f12455a0 = true;
                return;
            }
            this.q.X = g1Var;
            this.q.W = cVar;
            this.q.v2().h(this.q, __NativeAlias_h1_bf2635.f12449f0, this.f12461r);
            this.q.f12455a0 = false;
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((r1.g1) obj, (u1.c) obj2);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class h extends m9.v implements l9.a {
        final __NativeAlias_h1_bf2635 q;
        h(__NativeAlias_h1_bf2635 owner) {
            super(0);
            this.q = owner;
        }

        public final void a() {
            __NativeAlias_h1_bf2635 h1Var = this.q;
            r1.g1 g1Var = h1Var.X;
            m9.t.b(g1Var);
            h1Var.f2(g1Var, this.q.W);
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class i extends m9.v implements l9.a {
        final __NativeAlias_h1_bf2635 q;
        i(__NativeAlias_h1_bf2635 owner) {
            super(0);
            this.q = owner;
        }

        public final void a() {
            __NativeAlias_h1_bf2635 h1VarY2 = this.q.y2();
            if (h1VarY2 != null) {
                h1VarY2.H2();
            }
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class j extends m9.v implements l9.a {
        final __NativeAlias_h1_bf2635 q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k1.n.c f12465r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ f f12466s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ long f12467t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ y f12468u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ int f12469v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ boolean f12470w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ float f12471x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ boolean f12472y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(__NativeAlias_h1_bf2635 owner, k1.n.c cVar, f fVar, long j10, y yVar, int i10, boolean z10, float f10, boolean z11) {
            super(0);
            this.q = owner;
            this.f12465r = cVar;
            this.f12466s = fVar;
            this.f12467t = j10;
            this.f12468u = yVar;
            this.f12469v = i10;
            this.f12470w = z10;
            this.f12471x = f10;
            this.f12472y = z11;
        }

        public final void a() {
            this.q.U2(i1.d(this.f12465r, this.f12466s.a(), __NativeAlias_j1_bf2635.a(2)), this.f12466s, this.f12467t, this.f12468u, this.f12469v, this.f12470w, this.f12471x, this.f12472y);
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class k extends m9.v implements l9.a {
        final __NativeAlias_h1_bf2635 q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k1.n.c f12474r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ f f12475s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ long f12476t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ y f12477u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ int f12478v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ boolean f12479w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ float f12480x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(__NativeAlias_h1_bf2635 owner, k1.n.c cVar, f fVar, long j10, y yVar, int i10, boolean z10, float f10) {
            super(0);
            this.q = owner;
            this.f12474r = cVar;
            this.f12475s = fVar;
            this.f12476t = j10;
            this.f12477u = yVar;
            this.f12478v = i10;
            this.f12479w = z10;
            this.f12480x = f10;
        }

        public final void a() {
            this.q.U2(i1.d(this.f12474r, this.f12475s.a(), __NativeAlias_j1_bf2635.a(2)), this.f12475s, this.f12476t, this.f12477u, this.f12478v, this.f12479w, this.f12480x, false);
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class l extends m9.v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ l9.l f12481q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(l9.l lVar) {
            super(0);
            this.f12481q = lVar;
        }

        public final void a() {
            this.f12481q.m(__NativeAlias_h1_bf2635.f12450g0);
            __NativeAlias_h1_bf2635.f12450g0.X();
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return y8.n0.f23721a;
        }
    }

    public __NativeAlias_h1_bf2635(n0 n0Var) {
        this.F = n0Var;
        this.N = q1().R();
        this.O = q1().getLayoutDirection();
    }

    private final boolean A2(int i10) {
        k1.n.c cVarC2 = C2(__NativeAlias_k1.i(i10));
        return cVarC2 != null && j2.l.g(cVarC2, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final k1.n.c C2(boolean z10) {
        k1.n.c cVarW2;
        if (q1().v0() == this) {
            return q1().s0().k();
        }
        if (!z10) {
            __NativeAlias_h1_bf2635 h1Var = this.J;
            if (h1Var != null) {
                return h1Var.w2();
            }
            return null;
        }
        __NativeAlias_h1_bf2635 h1Var2 = this.J;
        if (h1Var2 == null || (cVarW2 = h1Var2.w2()) == null) {
            return null;
        }
        return cVarW2.z1();
    }

    private final void D2(k1.n.c cVar, f fVar, long j10, y yVar, int i10, boolean z10) {
        if (cVar == null) {
            G2(fVar, j10, yVar, i10, z10);
            return;
        }
        int i11 = y.j(yVar);
        yVar.C(y.j(yVar) + 1, yVar.size());
        y.r(yVar, y.j(yVar) + 1);
        y.m(yVar).n(cVar);
        y.h(yVar).d(z.a(-1.0f, z10, false));
        D2(i1.d(cVar, fVar.a(), __NativeAlias_j1_bf2635.a(2)), fVar, j10, yVar, i10, z10);
        y.r(yVar, i11);
    }

    private final void E2(k1.n.c cVar, f fVar, long j10, y yVar, int i10, boolean z10, float f10) {
        if (cVar == null) {
            G2(fVar, j10, yVar, i10, z10);
            return;
        }
        int i11 = y.j(yVar);
        yVar.C(y.j(yVar) + 1, yVar.size());
        y.r(yVar, y.j(yVar) + 1);
        y.m(yVar).n(cVar);
        y.h(yVar).d(z.a(f10, z10, false));
        U2(i1.d(cVar, fVar.a(), __NativeAlias_j1_bf2635.a(2)), fVar, j10, yVar, i10, z10, f10, true);
        y.r(yVar, i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r9v0, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r9v1, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    private final boolean I2(k1.n.c cVar, long j10, int i10) {
        if (cVar == null) {
            return false;
        }
        d2.m0.a aVar = d2.m0.f9120a;
        if (!d2.m0.g(i10, aVar.c()) && !d2.m0.g(i10, aVar.a())) {
            return false;
        }
        int iA = __NativeAlias_j1_bf2635.a(16);
        z0.c cVar2 = null;
        while (cVar != null) {
            if (cVar instanceof a2) {
                long jW = ((a2) cVar).W();
                int i11 = (int) (j10 >> 32);
                if (Float.intBitsToFloat(i11) >= (-k2.b(jW, getLayoutDirection())) && Float.intBitsToFloat(i11) < B0() + k2.c(jW, getLayoutDirection())) {
                    int i12 = (int) (j10 & 4294967295L);
                    if (Float.intBitsToFloat(i12) >= (-k2.h(jW)) && Float.intBitsToFloat(i12) < y0() + k2.e(jW)) {
                        return true;
                    }
                }
                return false;
            }
            if ((cVar.D1() & iA) != 0 && (cVar instanceof n)) {
                k1.n.c cVarF2 = ((n) cVar).f2();
                int i13 = 0;
                while (cVarF2 != null) {
                    if ((cVarF2.D1() & iA) != 0) {
                        i13++;
                        if (i13 == 1) {
                            cVar2 = cVar2;
                            cVar = cVar;
                            cVar2 = cVar2;
                            cVar = cVarF2;
                        } else {
                            if (cVar2 == null) {
                                cVar2 = new z0.c(new k1.n.c[16], 0);
                            }
                            if (cVar != null) {
                                cVar2.b(cVar);
                                cVar = null;
                            }
                            cVar2.b(cVarF2);
                        }
                    } else {
                        cVar2 = cVar2;
                        cVar = cVar;
                    }
                    cVarF2 = cVarF2.z1();
                    cVar2 = cVar2;
                    cVar = cVar;
                }
                if (i13 == 1) {
                    cVar2 = cVar2;
                    cVar = cVar;
                } else {
                    cVar2 = cVar2;
                    cVar = cVar;
                }
            }
            cVar = j2.l.i(cVar2);
        }
        return false;
    }

    private final long L2(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fMax = Math.max(0.0f, fIntBitsToFloat < 0.0f ? -fIntBitsToFloat : fIntBitsToFloat - B0());
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        return q1.e.e((((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat2 < 0.0f ? -fIntBitsToFloat2 : fIntBitsToFloat2 - y0()))) & 4294967295L) | (((long) Float.floatToRawIntBits(fMax)) << 32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U2(k1.n.c cVar, f fVar, long j10, y yVar, int i10, boolean z10, float f10, boolean z11) {
        if (cVar == null) {
            G2(fVar, j10, yVar, i10, z10);
            return;
        }
        if (I2(cVar, j10, i10)) {
            yVar.x(cVar, z10, new j(this, cVar, fVar, j10, yVar, i10, z10, f10, z11));
        } else if (z11) {
            E2(cVar, fVar, j10, yVar, i10, z10, f10);
        } else {
            h3(cVar, fVar, j10, yVar, i10, z10, f10);
        }
    }

    private final void W2(long j10, float f10, l9.l lVar, u1.c cVar) {
        if (cVar != null) {
            if (!(lVar == null)) {
                checkA("both ways to create layers shouldn't be used together");
            }
            if (this.f12457c0 != cVar) {
                this.f12457c0 = null;
                p3(this, null, false, 2, null);
                this.f12457c0 = cVar;
            }
            if (this.f12456b0 == null) {
                __NativeAlias_r1_bf2635 r1VarM = r0.b(q1()).m(m2(), this.Z, cVar);
                r1VarM.h(z0());
                r1VarM.j(j10);
                this.f12456b0 = r1VarM;
                q1().O1(true);
                this.Z.b();
            }
        } else {
            if (this.f12457c0 != null) {
                this.f12457c0 = null;
                p3(this, null, false, 2, null);
            }
            p3(this, lVar, false, 2, null);
        }
        if (!f3.p.f(y1(), j10)) {
            r0.b(q1()).k(k1.l.f13136a.a());
            d3(j10);
            q1().d0().v().M1();
            __NativeAlias_r1_bf2635 r1Var = this.f12456b0;
            if (r1Var != null) {
                r1Var.j(j10);
            } else {
                __NativeAlias_h1_bf2635 h1Var = this.J;
                if (h1Var != null) {
                    h1Var.H2();
                }
            }
            q1().p1();
            A1(this);
            __NativeAlias_t1_bf2635 t1VarY0 = q1().y0();
            if (t1VarY0 != null) {
                t1VarY0.z(q1());
            }
        }
        this.T = f10;
        if (!D1()) {
            f1(r1());
        }
        if (this == q1().v0()) {
            r0.b(q1()).getRectManager().l(q1(), !q1().l0().C1());
        }
    }

    private final void Z1(__NativeAlias_h1_bf2635 h1Var, q1.c cVar, boolean z10) {
        if (h1Var == this) {
            return;
        }
        __NativeAlias_h1_bf2635 h1Var2 = this.J;
        if (h1Var2 != null) {
            h1Var2.Z1(h1Var, cVar, z10);
        }
        k2(cVar, z10);
    }

    public static /* synthetic */ void Z2(__NativeAlias_h1_bf2635 h1Var, q1.c cVar, boolean z10, boolean z11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: rectInParent");
        }
        if ((i10 & 4) != 0) {
            z11 = false;
        }
        h1Var.Y2(cVar, z10, z11);
    }

    private final long a2(__NativeAlias_h1_bf2635 h1Var, long j10, boolean z10) {
        if (h1Var == this) {
            return j10;
        }
        __NativeAlias_h1_bf2635 h1Var2 = this.J;
        return (h1Var2 == null || m9.t.a(h1Var, h1Var2)) ? i2(j10, z10) : i2(h1Var2.a2(h1Var, j10, z10), z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f2(r1.g1 g1Var, u1.c cVar) {
        k1.n.c cVarB2 = B2(__NativeAlias_j1_bf2635.a(4));
        if (cVarB2 == null) {
            V2(g1Var, cVar);
        } else {
            q1().k0().f(g1Var, f3.u.c(a()), this, cVarB2, cVar);
        }
    }

    private final void h3(k1.n.c cVar, f fVar, long j10, y yVar, int i10, boolean z10, float f10) {
        if (cVar == null) {
            G2(fVar, j10, yVar, i10, z10);
        } else if (fVar.b(cVar)) {
            yVar.D(cVar, f10, z10, new k(this, cVar, fVar, j10, yVar, i10, z10, f10));
        } else {
            U2(i1.d(cVar, fVar.a(), __NativeAlias_j1_bf2635.a(2)), fVar, j10, yVar, i10, z10, f10, false);
        }
    }

    private final __NativeAlias_h1_bf2635 i3(h2.q qVar) {
        __NativeAlias_h1_bf2635 h1VarB;
        h2.__NativeAlias_z_bf1c36 zVar = qVar instanceof h2.__NativeAlias_z_bf1c36 ? (h2.__NativeAlias_z_bf1c36) qVar : null;
        if (zVar != null && (h1VarB = zVar.b()) != null) {
            return h1VarB;
        }
        m9.t.c(qVar, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
        return (__NativeAlias_h1_bf2635) qVar;
    }

    public static /* synthetic */ long j2(__NativeAlias_h1_bf2635 h1Var, long j10, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fromParentPosition-8S9VItk");
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return h1Var.i2(j10, z10);
    }

    private final void k2(q1.c cVar, boolean z10) {
        float fG = f3.p.g(y1());
        cVar.i(cVar.b() - fG);
        cVar.j(cVar.c() - fG);
        float fH = f3.p.h(y1());
        cVar.k(cVar.d() - fH);
        cVar.h(cVar.a() - fH);
        __NativeAlias_r1_bf2635 r1Var = this.f12456b0;
        if (r1Var != null) {
            r1Var.c(cVar, true);
            if (this.L && z10) {
                cVar.e(0.0f, 0.0f, (int) (a() >> 32), (int) (a() & 4294967295L));
                cVar.f();
            }
        }
    }

    public static /* synthetic */ long k3(__NativeAlias_h1_bf2635 h1Var, long j10, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toParentPosition-8S9VItk");
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return h1Var.j3(j10, z10);
    }

    private final l9.p m2() {
        l9.p pVar = this.Y;
        if (pVar != null) {
            return pVar;
        }
        g gVar = new g(this, new h(this));
        this.Y = gVar;
        return gVar;
    }

    private final void m3(__NativeAlias_h1_bf2635 h1Var, float[] fArr) {
        if (m9.t.a(h1Var, this)) {
            return;
        }
        __NativeAlias_h1_bf2635 h1Var2 = this.J;
        m9.t.b(h1Var2);
        h1Var2.m3(h1Var, fArr);
        if (!f3.p.f(y1(), f3.p.f10005b.b())) {
            float[] fArr2 = f12452i0;
            c3.h(fArr2);
            c3.o(fArr2, -f3.p.g(y1()), -f3.p.h(y1()), 0.0f, 4, null);
            c3.l(fArr, fArr2);
        }
        __NativeAlias_r1_bf2635 r1Var = this.f12456b0;
        if (r1Var != null) {
            r1Var.i(fArr);
        }
    }

    private final void n3(__NativeAlias_h1_bf2635 h1Var, float[] fArr) {
        __NativeAlias_h1_bf2635 h1Var2 = this;
        while (!m9.t.a(h1Var2, h1Var)) {
            __NativeAlias_r1_bf2635 r1Var = h1Var2.f12456b0;
            if (r1Var != null) {
                r1Var.a(fArr);
            }
            long jY1 = h1Var2.y1();
            if (!f3.p.f(jY1, f3.p.f10005b.b())) {
                float[] fArr2 = f12452i0;
                c3.h(fArr2);
                c3.o(fArr2, f3.p.g(jY1), f3.p.h(jY1), 0.0f, 4, null);
                c3.l(fArr, fArr2);
            }
            h1Var2 = h1Var2.J;
            m9.t.b(h1Var2);
        }
    }

    public static /* synthetic */ void p3(__NativeAlias_h1_bf2635 h1Var, l9.l lVar, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateLayerBlock");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        h1Var.o3(lVar, z10);
    }

    private final boolean q3(boolean z10) {
        __NativeAlias_t1_bf2635 t1VarY0;
        if (this.f12457c0 != null) {
            return false;
        }
        __NativeAlias_r1_bf2635 r1Var = this.f12456b0;
        if (r1Var == null) {
            if (!(this.M == null)) {
                checkB("null layer with a non-null layerBlock");
            }
            return false;
        }
        l9.l lVar = this.M;
        if (lVar == null) {
            checkC("updateLayerParameters requires a non-null layerBlock");
            throw new y8.k();
        }
        androidx.compose.ui.graphics.h hVar = f12450g0;
        hVar.R();
        hVar.S(q1().R());
        hVar.T(q1().getLayoutDirection());
        hVar.W(f3.u.c(a()));
        v2().h(this, f12448e0, new l(lVar));
        e0 e0Var = this.V;
        if (e0Var == null) {
            e0Var = new e0();
            this.V = e0Var;
        }
        e0 e0Var2 = f12451h0;
        e0Var2.b(e0Var);
        e0Var.a(hVar);
        r1Var.f(hVar);
        boolean z11 = this.L;
        this.L = hVar.u();
        this.P = hVar.f();
        boolean zC = e0Var2.c(e0Var);
        boolean z12 = !zC;
        if (z10 && ((!zC || z11 != this.L) && (t1VarY0 = q1().y0()) != null)) {
            t1VarY0.z(q1());
        }
        return z12;
    }

    static /* synthetic */ boolean r3(__NativeAlias_h1_bf2635 h1Var, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateLayerParameters");
        }
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return h1Var.q3(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final v1 v2() {
        return r0.b(q1()).getSnapshotObserver();
    }

    public final k1.n.c B2(int i10) {
        boolean zI = __NativeAlias_k1.i(i10);
        k1.n.c cVarW2 = w2();
        if (!zI && (cVarW2 = cVarW2.F1()) == null) {
            return null;
        }
        for (k1.n.c cVarC2 = C2(zI); cVarC2 != null && (cVarC2.y1() & i10) != 0; cVarC2 = cVarC2.z1()) {
            if ((cVarC2.D1() & i10) != 0) {
                return cVarC2;
            }
            if (cVarC2 == cVarW2) {
                return null;
            }
        }
        return null;
    }

    public final void F2(f fVar, long j10, y yVar, int i10, boolean z10) {
        boolean z11;
        k1.n.c cVarB2 = B2(fVar.a());
        if (!s3(j10)) {
            if (d2.m0.g(i10, d2.m0.f9120a.d())) {
                float fC2 = c2(j10, s2());
                if ((Float.floatToRawIntBits(fC2) & IntCompanionObject.MAX_VALUE) >= 2139095040 || !yVar.z(fC2, false)) {
                    return;
                }
                E2(cVarB2, fVar, j10, yVar, i10, false, fC2);
                return;
            }
            return;
        }
        if (cVarB2 == null) {
            G2(fVar, j10, yVar, i10, z10);
            return;
        }
        if (J2(j10)) {
            D2(cVarB2, fVar, j10, yVar, i10, z10);
            return;
        }
        float fC3 = !d2.m0.g(i10, d2.m0.f9120a.d()) ? Float.POSITIVE_INFINITY : c2(j10, s2());
        z11 = false;
        if ((Float.floatToRawIntBits(fC3) & IntCompanionObject.MAX_VALUE) < 2139095040) {
            z11 = yVar.z(fC3, z10);
        }
        U2(cVarB2, fVar, j10, yVar, i10, z11, fC3, z11);
    }

    public void G2(f fVar, long j10, y yVar, int i10, boolean z10) {
        __NativeAlias_h1_bf2635 h1Var = this.I;
        if (h1Var != null) {
            h1Var.F2(fVar, j2(h1Var, j10, false, 2, null), yVar, i10, z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.s
    public void H0(long j10, float f10, l9.l lVar) {
        if (!this.G) {
            W2(j10, f10, lVar, null);
            return;
        }
        __NativeAlias_x0_bf2635 x0VarR2 = r2();
        m9.t.b(x0VarR2);
        W2(x0VarR2.y1(), f10, lVar, null);
    }

    @Override // j2.w0
    public void H1() {
        u1.c cVar = this.f12457c0;
        if (cVar != null) {
            I0(y1(), this.T, cVar);
        } else {
            H0(y1(), this.T, this.M);
        }
    }

    public void H2() {
        __NativeAlias_r1_bf2635 r1Var = this.f12456b0;
        if (r1Var != null) {
            r1Var.invalidate();
            return;
        }
        __NativeAlias_h1_bf2635 h1Var = this.J;
        if (h1Var != null) {
            h1Var.H2();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.s
    public void I0(long j10, float f10, u1.c cVar) {
        if (!this.G) {
            W2(j10, f10, null, cVar);
            return;
        }
        __NativeAlias_x0_bf2635 x0VarR2 = r2();
        m9.t.b(x0VarR2);
        W2(x0VarR2.y1(), f10, null, cVar);
    }

    @Override // h2.q
    public long J(long j10) {
        return r0.b(q1()).e(h0(j10));
    }

    protected final boolean J2(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        return fIntBitsToFloat >= 0.0f && fIntBitsToFloat2 >= 0.0f && fIntBitsToFloat < ((float) B0()) && fIntBitsToFloat2 < ((float) y0());
    }

    @Override // h2.q
    public long K(h2.q qVar, long j10) {
        return M(qVar, j10, true);
    }

    public final boolean K2() {
        if (this.f12456b0 != null && this.P <= 0.0f) {
            return true;
        }
        __NativeAlias_h1_bf2635 h1Var = this.J;
        if (h1Var != null) {
            return h1Var.K2();
        }
        return false;
    }

    @Override // f3.n
    public float L0() {
        return q1().R().L0();
    }

    @Override // h2.q
    public long M(h2.q qVar, long j10, boolean z10) {
        if (qVar instanceof h2.__NativeAlias_z_bf1c36) {
            h2.__NativeAlias_z_bf1c36 zVar = (h2.__NativeAlias_z_bf1c36) qVar;
            zVar.b().M2();
            return q1.e.e(zVar.M(this, q1.e.e(j10 ^ (-9223372034707292160L)), z10) ^ (-9223372034707292160L));
        }
        __NativeAlias_h1_bf2635 h1VarI3 = i3(qVar);
        h1VarI3.M2();
        __NativeAlias_h1_bf2635 h1VarH2 = h2(h1VarI3);
        while (h1VarI3 != h1VarH2) {
            j10 = h1VarI3.j3(j10, z10);
            h1VarI3 = h1VarI3.J;
            m9.t.b(h1VarI3);
        }
        return a2(h1VarH2, j10, z10);
    }

    public final void M2() {
        q1().d0().H();
    }

    public void N2() {
        __NativeAlias_r1_bf2635 r1Var = this.f12456b0;
        if (r1Var != null) {
            r1Var.invalidate();
        }
    }

    public final void O2() {
        a3();
    }

    @Override // h2.q
    public void P(float[] fArr) {
        __NativeAlias_t1_bf2635 t1VarB = r0.b(q1());
        __NativeAlias_h1_bf2635 h1VarI3 = i3(h2.r.d(this));
        n3(h1VarI3, fArr);
        if (t1VarB instanceof d2.i) {
            ((d2.i) t1VarB).u(fArr);
            return;
        }
        long jG = h2.r.g(h1VarI3);
        if ((9223372034707292159L & jG) != 9205357640488583168L) {
            c3.n(fArr, Float.intBitsToFloat((int) (jG >> 32)), Float.intBitsToFloat((int) (jG & 4294967295L)), 0.0f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    protected void P2(int i10, int i11) {
        __NativeAlias_h1_bf2635 h1Var;
        __NativeAlias_r1_bf2635 r1Var = this.f12456b0;
        if (r1Var != null) {
            r1Var.h(f3.t.c((((long) i10) << 32) | (((long) i11) & 4294967295L)));
        } else if (q1().u() && (h1Var = this.J) != null) {
            h1Var.H2();
        }
        J0(f3.t.c((((long) i11) & 4294967295L) | (((long) i10) << 32)));
        if (this.M != null) {
            q3(false);
        }
        int iA = __NativeAlias_j1_bf2635.a(4);
        boolean zI = __NativeAlias_k1.i(iA);
        k1.n.c cVarW2 = w2();
        if (zI || (cVarW2 = cVarW2.F1()) != null) {
            for (k1.n.c cVarC2 = C2(zI); cVarC2 != null && (cVarC2.y1() & iA) != 0; cVarC2 = cVarC2.z1()) {
                if ((cVarC2.D1() & iA) != 0) {
                    k1.n.c I = cVarC2;
                    z0.c cVar = null;
                    while (I != null) {
                        if (I instanceof v) {
                            ((v) I).w0();
                        } else if ((I.D1() & iA) != 0 && (I instanceof n)) {
                            k1.n.c cVarF2 = ((n) I).f2();
                            int i12 = 0;
                            I = I;
                            cVar = cVar;
                            while (cVarF2 != null) {
                                if ((cVarF2.D1() & iA) != 0) {
                                    i12++;
                                    if (i12 == 1) {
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
                            if (i12 == 1) {
                            }
                        }
                        I = j2.l.i(cVar);
                    }
                }
                if (cVarC2 == cVarW2) {
                    break;
                }
            }
        }
        __NativeAlias_t1_bf2635 t1VarY0 = q1().y0();
        if (t1VarY0 != null) {
            t1VarY0.z(q1());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r8v7, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final void Q2() {
        k1.n.c cVarF1;
        if (A2(__NativeAlias_j1_bf2635.a(Uuid.SIZE_BITS))) {
            h1.l.a aVar = h1.l.f11412e;
            h1.l lVarD = aVar.d();
            l9.l lVarG = lVarD != null ? lVarD.g() : null;
            h1.l lVarE = aVar.e(lVarD);
            try {
                int iA = __NativeAlias_j1_bf2635.a(Uuid.SIZE_BITS);
                boolean zI = __NativeAlias_k1.i(iA);
                if (!zI) {
                    cVarF1 = w2().F1();
                    if (cVarF1 == null) {
                    }
                    y8.n0 n0Var = y8.n0.f23721a;
                }
                cVarF1 = w2();
                for (k1.n.c cVarC2 = C2(zI); cVarC2 != null && (cVarC2.y1() & iA) != 0; cVarC2 = cVarC2.z1()) {
                    if ((cVarC2.D1() & iA) != 0) {
                        z0.c cVar = null;
                        k1.n.c I = cVarC2;
                        while (I != null) {
                            if (I instanceof g0) {
                                ((g0) I).X(z0());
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
                            I = j2.l.i(cVar);
                        }
                    }
                    if (cVarC2 == cVarF1) {
                        break;
                    }
                }
                y8.n0 n0Var2 = y8.n0.f23721a;
            } finally {
                aVar.l(lVarD, lVarE, lVarG);
            }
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
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void R2() {
        int iA = __NativeAlias_j1_bf2635.a(Uuid.SIZE_BITS);
        boolean zI = __NativeAlias_k1.i(iA);
        k1.n.c cVarW2 = w2();
        if (!zI && (cVarW2 = cVarW2.F1()) == null) {
            return;
        }
        for (k1.n.c cVarC2 = C2(zI); cVarC2 != null && (cVarC2.y1() & iA) != 0; cVarC2 = cVarC2.z1()) {
            if ((cVarC2.D1() & iA) != 0) {
                k1.n.c I = cVarC2;
                z0.c cVar = null;
                while (I != null) {
                    if (I instanceof g0) {
                        ((g0) I).P(this);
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
                    I = j2.l.i(cVar);
                }
            }
            if (cVarC2 == cVarW2) {
                return;
            }
        }
    }

    public final void S2() {
        this.K = true;
        this.Z.b();
        a3();
        if (f3.p.f(y1(), f3.p.f10005b.b())) {
            return;
        }
        q1().p1();
    }

    public final void T2() {
        if (A2(__NativeAlias_j1_bf2635.a(1048576))) {
            int iA = __NativeAlias_j1_bf2635.a(1048576);
            boolean zI = __NativeAlias_k1.i(iA);
            k1.n.c cVarW2 = w2();
            if (!zI && (cVarW2 = cVarW2.F1()) == null) {
                return;
            }
            for (k1.n.c cVarC2 = C2(zI); cVarC2 != null && (cVarC2.y1() & iA) != 0; cVarC2 = cVarC2.z1()) {
                if ((cVarC2.D1() & iA) != 0) {
                    k1.n.c cVarI = cVarC2;
                    z0.c cVar = null;
                    while (cVarI != null) {
                        if ((cVarI.D1() & iA) != 0 && (cVarI instanceof n)) {
                            int i10 = 0;
                            for (k1.n.c cVarF2 = ((n) cVarI).f2(); cVarF2 != null; cVarF2 = cVarF2.z1()) {
                                if ((cVarF2.D1() & iA) != 0) {
                                    i10++;
                                    if (i10 == 1) {
                                        cVarI = cVarF2;
                                    } else {
                                        if (cVar == null) {
                                            cVar = new z0.c(new k1.n.c[16], 0);
                                        }
                                        if (cVarI != null) {
                                            cVar.b(cVarI);
                                            cVarI = null;
                                        }
                                        cVar.b(cVarF2);
                                    }
                                }
                            }
                            if (i10 == 1) {
                            }
                        }
                        cVarI = j2.l.i(cVar);
                    }
                }
                if (cVarC2 == cVarW2) {
                    return;
                }
            }
        }
    }

    public abstract void V2(r1.g1 g1Var, u1.c cVar);

    @Override // h2.q
    public long W(long j10) {
        if (!f()) {
            checkB("LayoutCoordinate operations are only valid when isAttached is true");
        }
        h2.q qVarD = h2.r.d(this);
        return K(qVarD, q1.e.p(r0.b(q1()).h(j10), h2.r.e(qVarD)));
    }

    @Override // h2.q
    public q1.g X(h2.q qVar, boolean z10) {
        if (!f()) {
            checkB("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if (!qVar.f()) {
            checkB("LayoutCoordinates " + qVar + " is not attached!");
        }
        __NativeAlias_h1_bf2635 h1VarI3 = i3(qVar);
        h1VarI3.M2();
        __NativeAlias_h1_bf2635 h1VarH2 = h2(h1VarI3);
        q1.c cVarU2 = u2();
        cVarU2.i(0.0f);
        cVarU2.k(0.0f);
        cVarU2.j((int) (qVar.a() >> 32));
        cVarU2.h((int) (qVar.a() & 4294967295L));
        __NativeAlias_h1_bf2635 h1Var = h1VarI3;
        while (h1Var != h1VarH2) {
            boolean z11 = z10;
            Z2(h1Var, cVarU2, z11, false, 4, null);
            if (cVarU2.f()) {
                return q1.g.f16611e.a();
            }
            h1Var = h1Var.J;
            m9.t.b(h1Var);
            z10 = z11;
        }
        Z1(h1VarH2, cVarU2, z10);
        return q1.d.a(cVarU2);
    }

    public final void X2(long j10, float f10, l9.l lVar, u1.c cVar) {
        W2(f3.p.k(j10, u0()), f10, lVar, cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v6 */
    @Override // androidx.compose.ui.layout.s, h2.l
    public Object Y() {
        if (!q1().s0().p(__NativeAlias_j1_bf2635.a(64))) {
            return null;
        }
        w2();
        m9.o0 o0Var = new m9.o0();
        for (k1.n.c cVarO = q1().s0().o(); cVarO != null; cVarO = cVarO.F1()) {
            if ((__NativeAlias_j1_bf2635.a(64) & cVarO.D1()) != 0) {
                int iA = __NativeAlias_j1_bf2635.a(64);
                z0.c cVar = null;
                k1.n.c I = cVarO;
                while (I != null) {
                    if (I instanceof w1) {
                        o0Var.f14422p = ((w1) I).S0(q1().R(), o0Var.f14422p);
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
                    I = j2.l.i(cVar);
                }
            }
        }
        return o0Var.f14422p;
    }

    public final void Y2(q1.c cVar, boolean z10, boolean z11) {
        __NativeAlias_r1_bf2635 r1Var = this.f12456b0;
        if (r1Var != null) {
            if (this.L) {
                if (z11) {
                    long jS2 = s2();
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jS2 >> 32)) / 2.0f;
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jS2 & 4294967295L)) / 2.0f;
                    cVar.e(-fIntBitsToFloat, -fIntBitsToFloat2, ((int) (a() >> 32)) + fIntBitsToFloat, ((int) (4294967295L & a())) + fIntBitsToFloat2);
                } else if (z10) {
                    cVar.e(0.0f, 0.0f, (int) (a() >> 32), (int) (4294967295L & a()));
                }
                if (cVar.f()) {
                    return;
                }
            }
            r1Var.c(cVar, false);
        }
        float fG = f3.p.g(y1());
        cVar.i(cVar.b() + fG);
        cVar.j(cVar.c() + fG);
        float fH = f3.p.h(y1());
        cVar.k(cVar.d() + fH);
        cVar.h(cVar.a() + fH);
    }

    @Override // h2.q
    public final long a() {
        return z0();
    }

    public final void a3() {
        if (this.f12456b0 != null) {
            if (this.f12457c0 != null) {
                this.f12457c0 = null;
            }
            p3(this, null, false, 2, null);
            n0.F1(q1(), false, 1, null);
        }
    }

    @Override // h2.q
    public final h2.q b0() {
        if (!f()) {
            checkB("LayoutCoordinate operations are only valid when isAttached is true");
        }
        M2();
        return q1().v0().J;
    }

    protected final long b2(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) - B0();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L)) - y0();
        float fMax = Math.max(0.0f, fIntBitsToFloat / 2.0f);
        return q1.k.d((((long) Float.floatToRawIntBits(Math.max(0.0f, fIntBitsToFloat2 / 2.0f))) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32));
    }

    public final void b3(boolean z10) {
        this.G = z10;
    }

    @Override // j2.u1
    public boolean c0() {
        return (this.f12456b0 == null || this.K || !q1().f()) ? false : true;
    }

    protected final float c2(long j10, long j11) {
        if (B0() >= Float.intBitsToFloat((int) (j11 >> 32)) && y0() >= Float.intBitsToFloat((int) (j11 & 4294967295L))) {
            return Float.POSITIVE_INFINITY;
        }
        long jB2 = b2(j11);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jB2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jB2 & 4294967295L));
        long jL2 = L2(j10);
        if ((fIntBitsToFloat > 0.0f || fIntBitsToFloat2 > 0.0f) && Float.intBitsToFloat((int) (jL2 >> 32)) <= fIntBitsToFloat && Float.intBitsToFloat((int) (jL2 & 4294967295L)) <= fIntBitsToFloat2) {
            return q1.e.l(jL2);
        }
        return Float.POSITIVE_INFINITY;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0034  */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    public void c3(h2.e0 e0Var) {
        h2.e0 e0Var2 = this.Q;
        if (e0Var != e0Var2) {
            this.Q = e0Var;
            if (e0Var2 == null || e0Var.c() != e0Var2.c() || e0Var.a() != e0Var2.a()) {
                P2(e0Var.c(), e0Var.a());
            }
            p.k0 k0Var = this.R;
            if (k0Var != null) {
                m9.t.b(k0Var);
                if (!k0Var.h()) {
                    if (e0Var.h().isEmpty()) {
                        return;
                    }
                }
            } else if (e0Var.h().isEmpty()) {
                return;
            }
            if (i1.c(this.R, e0Var.h())) {
                return;
            }
            l2().h().m();
            p.k0 k0VarB = this.R;
            if (k0VarB == null) {
                k0VarB = p.s0.b();
                this.R = k0VarB;
            }
            k0VarB.j();
            for (Object entryObject : e0Var.h().entrySet()) {
                Map.Entry entry = (Map.Entry) entryObject;
                k0VarB.u(entry.getKey(), ((Number) entry.getValue()).intValue());
            }
        }
    }

    public final void d2(r1.g1 g1Var, u1.c cVar) {
        __NativeAlias_r1_bf2635 r1Var = this.f12456b0;
        if (r1Var != null) {
            r1Var.b(g1Var, cVar);
            return;
        }
        float fG = f3.p.g(y1());
        float fH = f3.p.h(y1());
        g1Var.d(fG, fH);
        f2(g1Var, cVar);
        g1Var.d(-fG, -fH);
    }

    protected void d3(long j10) {
        this.S = j10;
    }

    protected final void e2(r1.g1 g1Var, g3 g3Var) {
        g1Var.u(0.5f, 0.5f, ((int) (z0() >> 32)) - 0.5f, ((int) (z0() & 4294967295L)) - 0.5f, g3Var);
    }

    public final void e3(__NativeAlias_h1_bf2635 h1Var) {
        this.I = h1Var;
    }

    @Override // h2.q
    public boolean f() {
        return w2().I1();
    }

    public final void f3(__NativeAlias_h1_bf2635 h1Var) {
        this.J = h1Var;
    }

    @Override // h2.q
    public void g0(h2.q qVar, float[] fArr) {
        __NativeAlias_h1_bf2635 h1VarI3 = i3(qVar);
        h1VarI3.M2();
        __NativeAlias_h1_bf2635 h1VarH2 = h2(h1VarI3);
        c3.h(fArr);
        h1VarI3.n3(h1VarH2, fArr);
        m3(h1VarH2, fArr);
    }

    public abstract void g2();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v4 */
    public final boolean g3() {
        k1.n.c cVarC2 = C2(__NativeAlias_k1.i(__NativeAlias_j1_bf2635.a(16)));
        if (cVarC2 != null && cVarC2.I1()) {
            int iA = __NativeAlias_j1_bf2635.a(16);
            if (!cVarC2.B().I1()) {
                checkB("visitLocalDescendants called on an unattached node");
            }
            k1.n.c cVarB = cVarC2.B();
            if ((cVarB.y1() & iA) != 0) {
                while (cVarB != null) {
                    if ((cVarB.D1() & iA) != 0) {
                        k1.n.c I = cVarB;
                        z0.c cVar = null;
                        while (I != null) {
                            if (I instanceof a2) {
                                if (((a2) I).i1()) {
                                    return true;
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
                            I = j2.l.i(cVar);
                        }
                    }
                    cVarB = cVarB.z1();
                }
            }
        }
        return false;
    }

    @Override // f3.e
    public float getDensity() {
        return q1().R().getDensity();
    }

    @Override // h2.m
    public f3.v getLayoutDirection() {
        return q1().getLayoutDirection();
    }

    @Override // h2.q
    public long h0(long j10) {
        if (!f()) {
            checkB("LayoutCoordinate operations are only valid when isAttached is true");
        }
        M2();
        long jK3 = j10;
        for (__NativeAlias_h1_bf2635 h1Var = this; h1Var != null; h1Var = h1Var.J) {
            jK3 = k3(h1Var, jK3, false, 2, null);
        }
        return jK3;
    }

    public final __NativeAlias_h1_bf2635 h2(__NativeAlias_h1_bf2635 h1Var) {
        n0 n0VarQ1 = h1Var.q1();
        n0 n0VarQ2 = q1();
        if (n0VarQ1 == n0VarQ2) {
            k1.n.c cVarW2 = h1Var.w2();
            k1.n.c cVarW3 = w2();
            int iA = __NativeAlias_j1_bf2635.a(2);
            if (!cVarW3.B().I1()) {
                checkB("visitLocalAncestors called on an unattached node");
            }
            for (k1.n.c cVarF1 = cVarW3.B().F1(); cVarF1 != null; cVarF1 = cVarF1.F1()) {
                if ((cVarF1.D1() & iA) != 0 && cVarF1 == cVarW2) {
                    return h1Var;
                }
            }
            return this;
        }
        while (n0VarQ1.S() > n0VarQ2.S()) {
            n0VarQ1 = n0VarQ1.z0();
            m9.t.b(n0VarQ1);
        }
        while (n0VarQ2.S() > n0VarQ1.S()) {
            n0VarQ2 = n0VarQ2.z0();
            m9.t.b(n0VarQ2);
        }
        while (n0VarQ1 != n0VarQ2) {
            n0VarQ1 = n0VarQ1.z0();
            n0VarQ2 = n0VarQ2.z0();
            if (n0VarQ1 == null || n0VarQ2 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        if (n0VarQ2 != q1()) {
            if (n0VarQ1 != h1Var.q1()) {
                return n0VarQ1.X();
            }
            return h1Var;
        }
        return this;
    }

    public long i2(long j10, boolean z10) {
        if (z10 || !C1()) {
            j10 = f3.q.a(j10, y1());
        }
        __NativeAlias_r1_bf2635 r1Var = this.f12456b0;
        return r1Var != null ? r1Var.g(j10, true) : j10;
    }

    public long j3(long j10, boolean z10) {
        __NativeAlias_r1_bf2635 r1Var = this.f12456b0;
        if (r1Var != null) {
            j10 = r1Var.g(j10, false);
        }
        return (z10 || !C1()) ? f3.q.b(j10, y1()) : j10;
    }

    public j2.b l2() {
        return q1().d0().b();
    }

    public final q1.g l3() {
        if (!f()) {
            return q1.g.f16611e.a();
        }
        h2.q qVarD = h2.r.d(this);
        q1.c cVarU2 = u2();
        long jB2 = b2(s2());
        int i10 = (int) (jB2 >> 32);
        cVarU2.i(-Float.intBitsToFloat(i10));
        int i11 = (int) (jB2 & 4294967295L);
        cVarU2.k(-Float.intBitsToFloat(i11));
        cVarU2.j(B0() + Float.intBitsToFloat(i10));
        cVarU2.h(y0() + Float.intBitsToFloat(i11));
        __NativeAlias_h1_bf2635 h1Var = this;
        while (h1Var != qVarD) {
            h1Var.Y2(cVarU2, false, true);
            if (cVarU2.f()) {
                return q1.g.f16611e.a();
            }
            h1Var = h1Var.J;
            m9.t.b(h1Var);
        }
        return q1.d.a(cVarU2);
    }

    @Override // j2.w0
    public w0 m1() {
        return this.I;
    }

    @Override // j2.w0
    public boolean n1() {
        return this.Q != null;
    }

    public final boolean n2() {
        return this.H;
    }

    @Override // h2.q
    public long o(long j10) {
        if (!f()) {
            checkB("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return r0.b(q1()).o(h0(j10));
    }

    public final boolean o2() {
        return this.f12455a0;
    }

    public final void o3(l9.l lVar, boolean z10) {
        __NativeAlias_t1_bf2635 t1VarY0;
        if (!(lVar == null || this.f12457c0 == null)) {
            checkA("layerBlock can't be provided when explicitLayer is provided");
        }
        n0 n0VarQ1 = q1();
        boolean z11 = (!z10 && this.M == lVar && m9.t.a(this.N, n0VarQ1.R()) && this.O == n0VarQ1.getLayoutDirection()) ? false : true;
        this.N = n0VarQ1.R();
        this.O = n0VarQ1.getLayoutDirection();
        if (!n0VarQ1.f() || lVar == null) {
            this.M = null;
            __NativeAlias_r1_bf2635 r1Var = this.f12456b0;
            if (r1Var != null) {
                if (!d3.a(r1Var.mo1getUnderlyingMatrixsQKQjiQ())) {
                    n0VarQ1.p1();
                }
                r1Var.destroy();
                n0VarQ1.O1(true);
                this.Z.b();
                if (f() && n0VarQ1.u() && (t1VarY0 = n0VarQ1.y0()) != null) {
                    t1VarY0.z(n0VarQ1);
                }
            }
            this.f12456b0 = null;
            this.f12455a0 = false;
            return;
        }
        this.M = lVar;
        if (this.f12456b0 != null) {
            if (z11 && r3(this, false, 1, null)) {
                n0VarQ1.p1();
                r0.b(n0VarQ1).getRectManager().k(n0VarQ1);
                return;
            }
            return;
        }
        __NativeAlias_r1_bf2635 r1VarA = s1.a(r0.b(n0VarQ1), m2(), this.Z, null, 4, null);
        r1VarA.h(z0());
        r1VarA.j(y1());
        this.f12456b0 = r1VarA;
        r3(this, false, 1, null);
        n0VarQ1.O1(true);
        this.Z.b();
    }

    public final long p2() {
        return D0();
    }

    @Override // j2.w0
    public n0 q1() {
        return this.F;
    }

    // Forwarders corresponding to the accessors in the original h1 class.
    public static final void L1(__NativeAlias_h1_bf2635 h, r1.g1 x, u1.c w) { h.f2(x, w); }
    public static final r1.g1 M1(__NativeAlias_h1_bf2635 h) { return h.X; }
    public static final u1.c N1(__NativeAlias_h1_bf2635 h) { return h.W; }
    public static final androidx.compose.ui.graphics.h O1() { return f12450g0; }
    public static final l9.l P1() { return f12449f0; }
    public static final f Q1() { return f12453j0; }
    public static final f R1() { return f12454k0; }
    public static final v1 S1(__NativeAlias_h1_bf2635 h) { return h.v2(); }
    public static final k1.n.c T1(__NativeAlias_h1_bf2635 h, boolean z) { return h.C2(z); }
    public static final void U1(__NativeAlias_h1_bf2635 h, k1.n.c c, f f, long j, y y, int i, boolean z, float v, boolean z2) { h.U2(c, f, j, y, i, z, v, z2); }
    public static final void V1(__NativeAlias_h1_bf2635 h, r1.g1 x) { h.X = x; }
    public static final void W1(__NativeAlias_h1_bf2635 h, u1.c w) { h.W = w; }
    public static final void X1(__NativeAlias_h1_bf2635 h, boolean z) { h.f12455a0 = z; }
    public static final void Y1(__NativeAlias_h1_bf2635 h, long j) { h.M0(j); }

    public final __NativeAlias_r1_bf2635 q2() {
        return this.f12456b0;
    }

    @Override // j2.w0
    public h2.e0 r1() {
        h2.e0 e0Var = this.Q;
        if (e0Var != null) {
            return e0Var;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier");
    }

    public abstract __NativeAlias_x0_bf2635 r2();

    @Override // j2.w0
    public w0 s1() {
        return this.J;
    }

    public final long s2() {
        return this.N.k1(q1().D0().e());
    }

    protected final boolean s3(long j10) {
        if ((((9187343241974906880L ^ (j10 & 9187343241974906880L)) - 4294967297L) & (-9223372034707292160L)) != 0) {
            return false;
        }
        __NativeAlias_r1_bf2635 r1Var = this.f12456b0;
        return r1Var == null || !this.L || r1Var.e(j10);
    }

    @Override // j2.w0
    public h2.q t() {
        return this;
    }

    public final h2.q t2() {
        if (!f()) {
            checkB("LayoutCoordinate operations are only valid when isAttached is true");
        }
        M2();
        return this.J;
    }

    protected final q1.c u2() {
        q1.c cVar = this.U;
        if (cVar != null) {
            return cVar;
        }
        q1.c cVar2 = new q1.c(0.0f, 0.0f, 0.0f, 0.0f);
        this.U = cVar2;
        return cVar2;
    }

    public abstract k1.n.c w2();

    public final __NativeAlias_h1_bf2635 x2() {
        return this.I;
    }

    @Override // h2.q
    public long y(long j10) {
        if (!f()) {
            checkB("LayoutCoordinate operations are only valid when isAttached is true");
        }
        return K(h2.r.d(this), r0.b(q1()).y(j10));
    }

    @Override // j2.w0
    public long y1() {
        return this.S;
    }

    public final __NativeAlias_h1_bf2635 y2() {
        return this.J;
    }

    public final float z2() {
        return this.T;
    }
}
