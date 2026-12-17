package j2;

import g2.__NativeProbeChecks;

import java.util.Map;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w0 extends androidx.compose.ui.layout.s implements androidx.compose.ui.layout.l, c1 {
    public static final b D = new b(null);
    private static final l9.l E = a.f12623q;
    private final androidx.compose.ui.layout.s.a A = androidx.compose.ui.layout.t.a(this);
    private __NativeAlias_d2_bf2635 B;
    private p.o0 C;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private c f12617u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private l9.l f12618v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private __NativeAlias_y1_bf2635 f12619w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f12620x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f12621y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f12622z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f12623q = new a();

        a() {
            super(1);
        }

        public final void a(__NativeAlias_y1_bf2635 y1Var) {
            if (y1Var.c0()) {
                y1Var.a().d1(y1Var);
            }
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((__NativeAlias_y1_bf2635) obj);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {
        public /* synthetic */ b(m9.k kVar) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private final class c implements h2.l0 {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private boolean f12624p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private long f12625q = f3.p.f10005b.a();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private long f12626r = f3.t.f10015b.a();

        public c() {
        }

        @Override // f3.e
        public /* synthetic */ float A0(int i10) {
            return f3.d.c(this, i10);
        }

        @Override // f3.e
        public /* synthetic */ float C0(float f10) {
            return f3.d.b(this, f10);
        }

        @Override // f3.n
        public float L0() {
            return w0.this.L0();
        }

        @Override // f3.e
        public /* synthetic */ float R0(float f10) {
            return f3.d.f(this, f10);
        }

        @Override // f3.n
        public /* synthetic */ long Z(float f10) {
            return f3.m.b(this, f10);
        }

        public final long a() {
            return this.f12626r;
        }

        @Override // f3.e
        public /* synthetic */ long a0(long j10) {
            return f3.d.d(this, j10);
        }

        @Override // f3.e
        public /* synthetic */ int b1(float f10) {
            return f3.d.a(this, f10);
        }

        public final boolean f() {
            return this.f12624p;
        }

        @Override // f3.e
        public float getDensity() {
            return w0.this.getDensity();
        }

        public final long h() {
            return this.f12625q;
        }

        @Override // f3.n
        public /* synthetic */ float j0(long j10) {
            return f3.m.a(this, j10);
        }

        @Override // f3.e
        public /* synthetic */ long k1(long j10) {
            return f3.d.g(this, j10);
        }

        public final void o(boolean z10) {
            this.f12624p = z10;
        }

        @Override // f3.e
        public /* synthetic */ float o1(long j10) {
            return f3.d.e(this, j10);
        }

        @Override // h2.l0
        public void p1(androidx.compose.ui.layout.y yVar, float f10) {
            w0.this.G1(yVar, f10);
        }

        @Override // h2.l0
        public h2.q t() {
            this.f12624p = true;
            h2.q qVarT = w0.this.t();
            if (f3.p.f(this.f12625q, f3.p.f10005b.a())) {
                this.f12625q = f3.q.c(h2.r.g(qVarT));
                this.f12626r = qVarT.a();
            }
            w0.this.q1().d0().H();
            return qVarT;
        }

        public final void u(long j10) {
            this.f12625q = j10;
        }

        @Override // f3.e
        public /* synthetic */ long v0(float f10) {
            return f3.d.h(this, f10);
        }

        public final void y(long j10) {
            this.f12626r = j10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends m9.v implements l9.a {

        /* JADX INFO: renamed from: q, reason for package name */
        final /* synthetic */ w0 f12628q;

        /* JADX INFO: renamed from: r, reason for package name */
        final /* synthetic */ long f12629r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ long f12630s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ __NativeAlias_y1_bf2635 f12631t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(w0 w0Var, long j10, long j11, __NativeAlias_y1_bf2635 y1Var) {
            super(0);
            this.f12628q = w0Var;
            this.f12629r = j10;
            this.f12630s = j11;
            this.f12631t = y1Var;
        }

        public final void a() {
            this.f12628q.z1().o(false);
            this.f12628q.z1().u(this.f12629r);
            this.f12628q.z1().y(this.f12630s);
            l9.l lVarJ = this.f12631t.b().j();
            if (lVarJ != null) {
                lVarJ.m(this.f12628q.z1());
            }
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class e implements h2.e0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f12632a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f12633b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Map f12634c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l9.l f12635d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ l9.l f12636e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ w0 f12637f;

        e(int i10, int i11, Map map, l9.l lVar, l9.l lVar2, w0 w0Var) {
            this.f12632a = i10;
            this.f12633b = i11;
            this.f12634c = map;
            this.f12635d = lVar;
            this.f12636e = lVar2;
            this.f12637f = w0Var;
        }

        @Override // h2.e0
        public int a() {
            return this.f12633b;
        }

        @Override // h2.e0
        public int c() {
            return this.f12632a;
        }

        @Override // h2.e0
        public Map h() {
            return this.f12634c;
        }

        @Override // h2.e0
        public void i() {
            this.f12636e.m(this.f12637f.x1());
        }

        @Override // h2.e0
        public l9.l j() {
            return this.f12635d;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void F1(p.p0 p0Var) {
        n0 n0Var;
        Object[] objArr = p0Var.f15256b;
        long[] jArr = p0Var.f15255a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128 && (n0Var = (n0) ((__NativeAlias_q2_bf2635) objArr[(i10 << 3) + i12]).get()) != null) {
                        if (O0()) {
                            n0Var.A1(false);
                        } else {
                            n0Var.E1(false);
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0097  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:87:0x009f A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    private final void T0(n0 n0Var, androidx.compose.ui.layout.y yVar) {
        long j10;
        long j11;
        long j12;
        char c10;
        int i10;
        int i11;
        long[] jArr;
        long[] jArr2;
        long j13;
        int i12;
        long j14;
        int i13;
        int i14;
        boolean z10;
        p.o0 o0Var = this.C;
        char c11 = 7;
        long j15 = -9187201950435737472L;
        if (o0Var != null) {
            Object[] objArr = o0Var.f15417c;
            long[] jArr3 = o0Var.f15415a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i15 = 0;
                j11 = 128;
                while (true) {
                    long j16 = jArr3[i15];
                    j12 = 255;
                    if ((((~j16) << c11) & j16 & j15) != j15) {
                        int i16 = 8 - ((~(i15 - length)) >>> 31);
                        int i17 = 0;
                        while (i17 < i16) {
                            if ((j16 & 255) < 128) {
                                p.p0 p0Var = (p.p0) objArr[(i15 << 3) + i17];
                                j14 = j15;
                                Object[] objArr2 = p0Var.f15256b;
                                long[] jArr4 = p0Var.f15255a;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    int i18 = 0;
                                    while (true) {
                                        int i19 = length2;
                                        long j17 = jArr4[i18];
                                        jArr2 = jArr3;
                                        j13 = j16;
                                        if ((((~j17) << 7) & j17 & j14) != j14) {
                                            int i20 = 8 - ((~(i18 - i19)) >>> 31);
                                            int i21 = 0;
                                            while (i21 < i20) {
                                                if ((j17 & 255) < 128) {
                                                    int i22 = (i18 << 3) + i21;
                                                    n0 n0Var2 = (n0) ((__NativeAlias_q2_bf2635) objArr2[i22]).get();
                                                    i13 = i21;
                                                    i14 = i17;
                                                    z10 = n0Var2 != null && n0Var2.f();
                                                    if (!z10) {
                                                        p0Var.A(i22);
                                                    }
                                                } else {
                                                    i13 = i21;
                                                    i14 = i17;
                                                }
                                                j17 >>= 8;
                                                i21 = i13 + 1;
                                                i17 = i14;
                                            }
                                            i12 = i17;
                                            if (i20 != 8) {
                                                break;
                                            }
                                        } else {
                                            i12 = i17;
                                        }
                                        length2 = i19;
                                        if (i18 == length2) {
                                            break;
                                        }
                                        i18++;
                                        jArr3 = jArr2;
                                        j16 = j13;
                                        i17 = i12;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    j13 = j16;
                                    i12 = i17;
                                }
                            } else {
                                jArr2 = jArr3;
                                j13 = j16;
                                i12 = i17;
                                j14 = j15;
                            }
                            j16 = j13 >> 8;
                            j15 = j14;
                            i17 = i12 + 1;
                            jArr3 = jArr2;
                        }
                        jArr = jArr3;
                        j10 = j15;
                        c10 = 7;
                        if (i16 != 8) {
                            break;
                        }
                    } else {
                        jArr = jArr3;
                        j10 = j15;
                        c10 = 7;
                    }
                    if (i15 == length) {
                        break;
                    }
                    i15++;
                    j15 = j10;
                    jArr3 = jArr;
                    c11 = 7;
                }
            } else {
                j10 = -9187201950435737472L;
                j11 = 128;
                j12 = 255;
                c10 = 7;
            }
        } else {
            j10 = -9187201950435737472L;
            j11 = 128;
            j12 = 255;
            c10 = 7;
        }
        p.o0 o0Var2 = this.C;
        if (o0Var2 != null) {
            long[] jArr5 = o0Var2.f15415a;
            int length3 = jArr5.length - 2;
            if (length3 >= 0) {
                int i23 = 0;
                while (true) {
                    long j18 = jArr5[i23];
                    if ((((~j18) << c10) & j18 & j10) != j10) {
                        int i24 = 8 - ((~(i23 - length3)) >>> 31);
                        for (int i25 = 0; i25 < i24; i25++) {
                            if ((j18 & j12) < j11) {
                                int i26 = (i23 << 3) + i25;
                                if (((p.p0) o0Var2.f15417c[i26]).d()) {
                                    o0Var2.v(i26);
                                }
                            }
                            j18 >>= 8;
                        }
                        if (i24 != 8) {
                            break;
                        }
                    }
                    if (i23 == length3) {
                        break;
                    } else {
                        i23++;
                    }
                }
            }
        }
        p.o0 o0Var3 = this.C;
        m9.k kVar = null;
        if (o0Var3 == null) {
            i10 = 0;
            i11 = 1;
            o0Var3 = new p.o0(i10, i11, kVar);
            this.C = o0Var3;
        } else {
            i10 = 0;
            i11 = 1;
        }
        Object objE = o0Var3.e(yVar);
        if (objE == null) {
            objE = new p.p0(i10, i11, null);
            o0Var3.x(yVar, objE);
        }
        ((p.p0) objE).w(new __NativeAlias_q2_bf2635(n0Var));
    }

    private final void X0(__NativeAlias_y1_bf2635 y1Var, long j10, long j11) {
        v1 snapshotObserver;
        p.o0 o0Var = this.C;
        __NativeAlias_d2_bf2635 d2Var = this.B;
        if (d2Var == null) {
            d2Var = new __NativeAlias_d2_bf2635();
            this.B = d2Var;
        }
        __NativeAlias_t1_bf2635 t1VarY0 = q1().y0();
        if (t1VarY0 != null && (snapshotObserver = t1VarY0.getSnapshotObserver()) != null) {
            snapshotObserver.h(y1Var, E, new d(this, j10, j11, y1Var));
        }
        d2Var.d(O0(), this, o0Var);
    }

    static /* synthetic */ void Y0(w0 w0Var, __NativeAlias_y1_bf2635 y1Var, long j10, long j11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: captureRulers-OSxE8f4");
        }
        if ((i10 & 2) != 0) {
            j10 = f3.p.f10005b.a();
        }
        long j12 = j10;
        if ((i10 & 4) != 0) {
            j11 = f3.t.f10015b.a();
        }
        w0Var.X0(y1Var, j12, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0057 A[LOOP:0: B:11:0x0020->B:21:0x0057, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x005a A[EDGE_INSN: B:27:0x005a->B:22:0x005a BREAK  A[LOOP:0: B:11:0x0020->B:21:0x0057], SYNTHETIC] */
    public final void d1(__NativeAlias_y1_bf2635 y1Var) {
        if (this.f12622z) {
            return;
        }
        l9.l lVarJ = y1Var.b().j();
        p.o0 o0Var = this.C;
        if (lVarJ != null) {
            Y0(this, y1Var, 0L, 0L, 6, null);
            this.f12618v = lVarJ;
            return;
        }
        if (o0Var != null) {
            Object[] objArr = o0Var.f15417c;
            long[] jArr = o0Var.f15415a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i10 != length) {
                            break;
                        }
                        i10++;
                    } else {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                F1((p.p0) objArr[(i10 << 3) + i12]);
                            }
                            j10 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        } else if (i10 != length) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
            }
            o0Var.k();
        }
    }

    private final w0 i1(androidx.compose.ui.layout.y yVar) {
        w0 w0Var = this;
        while (true) {
            __NativeAlias_d2_bf2635 d2Var = w0Var.B;
            if (d2Var != null && d2Var.b(yVar)) {
                return w0Var;
            }
            w0 w0VarS1 = w0Var.s1();
            if (w0VarS1 == null) {
                return w0Var;
            }
            w0Var = w0VarS1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final c z1() {
        c cVar = this.f12617u;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c();
        this.f12617u = cVar2;
        return cVar2;
    }

    @Override // f3.e
    public /* synthetic */ float A0(int i10) {
        return f3.d.c(this, i10);
    }

    protected final void A1(__NativeAlias_h1_bf2635 h1Var) {
        j2.a aVarH;
        __NativeAlias_h1_bf2635 h1VarX2 = h1Var.x2();
        if (!m9.t.a(h1VarX2 != null ? h1VarX2.q1() : null, h1Var.q1())) {
            h1Var.l2().h().m();
            return;
        }
        j2.b bVarN = h1Var.l2().N();
        if (bVarN == null || (aVarH = bVarN.h()) == null) {
            return;
        }
        aVarH.m();
    }

    public final void B1(androidx.compose.ui.layout.y yVar) {
        p.o0 o0Var = i1(yVar).C;
        p.p0 p0Var = o0Var != null ? (p.p0) o0Var.u(yVar) : null;
        if (p0Var != null) {
            F1(p0Var);
        }
    }

    @Override // f3.e
    public /* synthetic */ float C0(float f10) {
        return f3.d.b(this, f10);
    }

    public boolean C1() {
        return this.f12620x;
    }

    public final boolean D1() {
        return this.f12622z;
    }

    public final boolean E1() {
        return this.f12621y;
    }

    public final void G1(androidx.compose.ui.layout.y yVar, float f10) {
        __NativeAlias_d2_bf2635 d2Var = this.B;
        if (d2Var == null) {
            d2Var = new __NativeAlias_d2_bf2635();
            this.B = d2Var;
        }
        d2Var.e(yVar, f10);
    }

    public abstract void H1();

    public void I1(boolean z10) {
        this.f12620x = z10;
    }

    public final void J1(boolean z10) {
        this.f12622z = z10;
    }

    public final void K1(boolean z10) {
        this.f12621y = z10;
    }

    @Override // androidx.compose.ui.layout.l
    public /* synthetic */ h2.e0 O(int i10, int i11, Map map, l9.l lVar) {
        return h2.f0.a(this, i10, i11, map, lVar);
    }

    @Override // h2.m
    public boolean O0() {
        return false;
    }

    @Override // f3.e
    public /* synthetic */ float R0(float f10) {
        return f3.d.f(this, f10);
    }

    public abstract int W0(h2.a aVar);

    @Override // f3.n
    public /* synthetic */ long Z(float f10) {
        return f3.m.b(this, f10);
    }

    @Override // f3.e
    public /* synthetic */ long a0(long j10) {
        return f3.d.d(this, j10);
    }

    @Override // f3.e
    public /* synthetic */ int b1(float f10) {
        return f3.d.a(this, f10);
    }

    @Override // j2.c1
    public void e0(boolean z10) {
        w0 w0VarS1 = s1();
        n0 n0VarQ1 = w0VarS1 != null ? w0VarS1.q1() : null;
        if (m9.t.a(n0VarQ1, q1())) {
            I1(z10);
            return;
        }
        if ((n0VarQ1 != null ? n0VarQ1.f0() : null) != n0.e.LayingOut) {
            if ((n0VarQ1 != null ? n0VarQ1.f0() : null) != n0.e.LookaheadLayingOut) {
                return;
            }
        }
        I1(z10);
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0117 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x0119 A[LOOP:2: B:57:0x00ec->B:67:0x0119, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x011c A[EDGE_INSN: B:80:0x011c->B:68:0x011c BREAK  A[LOOP:2: B:57:0x00ec->B:67:0x0119], SYNTHETIC] */
    public final void f1(h2.e0 e0Var) {
        p.o0 o0Var = this.C;
        char c10 = 7;
        if (e0Var == null) {
            if (o0Var != null) {
                Object[] objArr = o0Var.f15417c;
                long[] jArr = o0Var.f15415a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i10 = 0;
                    while (true) {
                        long j10 = jArr[i10];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i10 != length) {
                                break;
                            }
                            i10++;
                        } else {
                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                            for (int i12 = 0; i12 < i11; i12++) {
                                if ((j10 & 255) < 128) {
                                    F1((p.p0) objArr[(i10 << 3) + i12]);
                                }
                                j10 >>= 8;
                            }
                            if (i11 != 8) {
                                break;
                            } else if (i10 != length) {
                                break;
                            } else {
                                i10++;
                            }
                        }
                    }
                }
            }
            if (o0Var != null) {
                o0Var.k();
            }
            __NativeAlias_d2_bf2635 d2Var = this.B;
            if (d2Var != null) {
                d2Var.a();
                return;
            }
            return;
        }
        if (this.f12622z) {
            return;
        }
        l9.l lVarJ = e0Var.j();
        if (lVarJ != null) {
            boolean z10 = this.f12618v != lVarJ;
            long jA = f3.p.f10005b.a();
            long jA2 = f3.t.f10015b.a();
            if (!z10 && z1().f()) {
                h2.q qVarT = t();
                jA = f3.q.c(h2.r.g(qVarT));
                jA2 = qVarT.a();
                z10 = (f3.p.f(jA, z1().h()) && f3.t.e(jA2, z1().a())) ? false : true;
            }
            long j11 = jA;
            long j12 = jA2;
            if (z10) {
                __NativeAlias_y1_bf2635 y1Var = this.f12619w;
                if (y1Var != null) {
                    y1Var.c(e0Var);
                } else {
                    y1Var = new __NativeAlias_y1_bf2635(e0Var, this);
                    this.f12619w = y1Var;
                }
                X0(y1Var, j11, j12);
                this.f12618v = e0Var.j();
                return;
            }
            return;
        }
        if (o0Var != null) {
            Object[] objArr2 = o0Var.f15417c;
            long[] jArr2 = o0Var.f15415a;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i13 = 0;
                while (true) {
                    long j13 = jArr2[i13];
                    if ((((~j13) << c10) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i14 = 8 - ((~(i13 - length2)) >>> 31);
                        for (int i15 = 0; i15 < i14; i15++) {
                            if ((j13 & 255) < 128) {
                                F1((p.p0) objArr2[(i13 << 3) + i15]);
                            }
                            j13 >>= 8;
                        }
                        if (i14 != 8) {
                            break;
                        }
                    }
                    if (i13 == length2) {
                        break;
                    }
                    i13++;
                    c10 = 7;
                }
            }
            o0Var.k();
        }
    }

    @Override // f3.n
    public /* synthetic */ float j0(long j10) {
        return f3.m.a(this, j10);
    }

    @Override // f3.e
    public /* synthetic */ long k1(long j10) {
        return f3.d.g(this, j10);
    }

    @Override // h2.h0
    public final int l0(h2.a aVar) {
        int iW0;
        if (n1() && (iW0 = W0(aVar)) != Integer.MIN_VALUE) {
            return iW0 + (aVar instanceof h2.r0 ? f3.p.g(u0()) : f3.p.h(u0()));
        }
        return IntCompanionObject.MIN_VALUE;
    }

    public final float l1(androidx.compose.ui.layout.y yVar, float f10) {
        if (this.f12622z) {
            return f10;
        }
        w0 w0Var = this;
        while (true) {
            __NativeAlias_d2_bf2635 d2Var = w0Var.B;
            float fC = d2Var != null ? d2Var.c(yVar, Float.NaN) : Float.NaN;
            if (!Float.isNaN(fC)) {
                w0Var.T0(q1(), yVar);
                return yVar.a(fC, w0Var.t(), t());
            }
            w0 w0VarS1 = w0Var.s1();
            if (w0VarS1 == null) {
                w0Var.T0(q1(), yVar);
                return f10;
            }
            w0Var = w0VarS1;
        }
    }

    public abstract w0 m1();

    @Override // androidx.compose.ui.layout.l
    public h2.e0 n0(int i10, int i11, Map map, l9.l lVar, l9.l lVar2) {
        if (!((i10 & (-16777216)) == 0 && ((-16777216) & i11) == 0)) {
            __NativeProbeChecks.checkB("Size(" + i10 + " x " + i11 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new e(i10, i11, map, lVar, lVar2, this);
    }

    public abstract boolean n1();

    @Override // f3.e
    public /* synthetic */ float o1(long j10) {
        return f3.d.e(this, j10);
    }

    public abstract n0 q1();

    public abstract h2.e0 r1();

    public abstract w0 s1();

    public abstract h2.q t();

    @Override // f3.e
    public /* synthetic */ long v0(float f10) {
        return f3.d.h(this, f10);
    }

    public final androidx.compose.ui.layout.s.a x1() {
        return this.A;
    }

    public abstract long y1();
}
