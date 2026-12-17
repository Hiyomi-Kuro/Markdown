package androidx.compose.ui.platform;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.os.Build;
import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c4 implements j2.__NativeAlias_r1_bf2635 {
    public static final b C = new b(null);
    public static final int D = 8;
    private static final l9.p E = a.f2833q;
    private final __NativeAlias_f2_7ca6ee A;
    private int B;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final AndroidComposeView f2822p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private l9.p f2823q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private l9.a f2824r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f2825s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f2827u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f2828v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private r1.g3 f2829w;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final __NativeAlias_h3_7ca6ee f2826t = new __NativeAlias_h3_7ca6ee();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final c3 f2830x = new c3(E);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final r1.h1 f2831y = new r1.h1();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f2832z = androidx.compose.ui.graphics.j.f2472a.a();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f2833q = new a();

        a() {
            super(2);
        }

        public final void a(__NativeAlias_f2_7ca6ee f2Var, Matrix matrix) {
            f2Var.M(matrix);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((__NativeAlias_f2_7ca6ee) obj, (Matrix) obj2);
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
    static final class c extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ l9.p f2834q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(l9.p pVar) {
            super(1);
            this.f2834q = pVar;
        }

        public final void a(r1.g1 g1Var) {
            this.f2834q.u(g1Var, null);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((r1.g1) obj);
            return y8.n0.f23721a;
        }
    }

    public c4(AndroidComposeView androidComposeView, l9.p pVar, l9.a aVar) {
        this.f2822p = androidComposeView;
        this.f2823q = pVar;
        this.f2824r = aVar;
        __NativeAlias_f2_7ca6ee a4Var = Build.VERSION.SDK_INT >= 29 ? new a4(androidComposeView) : new n3(androidComposeView);
        a4Var.K(true);
        a4Var.z(false);
        this.A = a4Var;
    }

    private final void l(r1.g1 g1Var) {
        if (this.A.I() || this.A.G()) {
            this.f2826t.a(g1Var);
        }
    }

    private final void m(boolean z10) {
        if (z10 != this.f2825s) {
            this.f2825s = z10;
            this.f2822p.G0(this, z10);
        }
    }

    private final void n() {
        if (Build.VERSION.SDK_INT >= 26) {
            k5.f2967a.a(this.f2822p);
        } else {
            this.f2822p.invalidate();
        }
    }

    @Override // j2.r1
    public void a(float[] fArr) {
        r1.c3.l(fArr, this.f2830x.b(this.A));
    }

    @Override // j2.r1
    public void b(r1.g1 g1Var, u1.c cVar) {
        Canvas canvasD = r1.e0.d(g1Var);
        if (canvasD.isHardwareAccelerated()) {
            k();
            boolean z10 = this.A.N() > 0.0f;
            this.f2828v = z10;
            if (z10) {
                g1Var.s();
            }
            this.A.x(canvasD);
            if (this.f2828v) {
                g1Var.l();
                return;
            }
            return;
        }
        float fH = this.A.h();
        float fS = this.A.s();
        float fO = this.A.o();
        float fR = this.A.r();
        if (this.A.f() < 1.0f) {
            r1.g3 g3VarA = this.f2829w;
            if (g3VarA == null) {
                g3VarA = r1.q0.a();
                this.f2829w = g3VarA;
            }
            g3VarA.e(this.A.f());
            canvasD.saveLayer(fH, fS, fO, fR, g3VarA.l());
        } else {
            g1Var.i();
        }
        g1Var.d(fH, fS);
        g1Var.m(this.f2830x.b(this.A));
        l(g1Var);
        l9.p pVar = this.f2823q;
        if (pVar != null) {
            pVar.u(g1Var, null);
        }
        g1Var.q();
        m(false);
    }

    @Override // j2.r1
    public void c(q1.c cVar, boolean z10) {
        if (z10) {
            this.f2830x.f(this.A, cVar);
        } else {
            this.f2830x.d(this.A, cVar);
        }
    }

    @Override // j2.r1
    public void d(l9.p pVar, l9.a aVar) {
        this.f2830x.h();
        m(false);
        this.f2827u = false;
        this.f2828v = false;
        this.f2832z = androidx.compose.ui.graphics.j.f2472a.a();
        this.f2823q = pVar;
        this.f2824r = aVar;
    }

    @Override // j2.r1
    public void destroy() {
        if (this.A.u()) {
            this.A.t();
        }
        this.f2823q = null;
        this.f2824r = null;
        this.f2827u = true;
        m(false);
        this.f2822p.M0();
        this.f2822p.L0(this);
    }

    @Override // j2.r1
    public boolean e(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (4294967295L & j10));
        if (this.A.G()) {
            return 0.0f <= fIntBitsToFloat && fIntBitsToFloat < ((float) this.A.c()) && 0.0f <= fIntBitsToFloat2 && fIntBitsToFloat2 < ((float) this.A.a());
        }
        if (this.A.I()) {
            return this.f2826t.f(j10);
        }
        return true;
    }

    @Override // j2.r1
    public void f(androidx.compose.ui.graphics.h hVar) {
        l9.a aVar;
        int iK = hVar.K() | this.B;
        int i10 = iK & 4096;
        if (i10 != 0) {
            this.f2832z = hVar.Z0();
        }
        boolean z10 = false;
        boolean z11 = this.A.I() && !this.f2826t.e();
        if ((iK & 1) != 0) {
            this.A.m(hVar.r());
        }
        if ((iK & 2) != 0) {
            this.A.k(hVar.I());
        }
        if ((iK & 4) != 0) {
            this.A.e(hVar.f());
        }
        if ((iK & 8) != 0) {
            this.A.n(hVar.D());
        }
        if ((iK & 16) != 0) {
            this.A.j(hVar.z());
        }
        if ((iK & 32) != 0) {
            this.A.C(hVar.N());
        }
        if ((iK & 64) != 0) {
            this.A.H(r1.p1.i(hVar.h()));
        }
        if ((iK & Uuid.SIZE_BITS) != 0) {
            this.A.L(r1.p1.i(hVar.Q()));
        }
        if ((iK & Spliterator.IMMUTABLE) != 0) {
            this.A.i(hVar.x());
        }
        if ((iK & Spliterator.NONNULL) != 0) {
            this.A.q(hVar.F());
        }
        if ((iK & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            this.A.g(hVar.w());
        }
        if ((iK & 2048) != 0) {
            this.A.p(hVar.C());
        }
        if (i10 != 0) {
            this.A.y(androidx.compose.ui.graphics.j.d(this.f2832z) * this.A.c());
            this.A.B(androidx.compose.ui.graphics.j.e(this.f2832z) * this.A.a());
        }
        boolean z12 = hVar.u() && hVar.P() != r1.q3.a();
        if ((iK & 24576) != 0) {
            this.A.J(z12);
            this.A.z(hVar.u() && hVar.P() == r1.q3.a());
        }
        if ((131072 & iK) != 0) {
            __NativeAlias_f2_7ca6ee f2Var = this.A;
            hVar.M();
            f2Var.l(null);
        }
        if ((262144 & iK) != 0) {
            this.A.d(hVar.y());
        }
        if ((524288 & iK) != 0) {
            this.A.b(hVar.o());
        }
        if ((32768 & iK) != 0) {
            this.A.v(hVar.B());
        }
        boolean zH = this.f2826t.h(hVar.L(), hVar.f(), z12, hVar.N(), hVar.c());
        if (this.f2826t.c()) {
            this.A.F(this.f2826t.b());
        }
        if (z12 && !this.f2826t.e()) {
            z10 = true;
        }
        if (z11 != z10 || (z10 && zH)) {
            invalidate();
        } else {
            n();
        }
        if (!this.f2828v && this.A.N() > 0.0f && (aVar = this.f2824r) != null) {
            aVar.b();
        }
        if ((iK & 7963) != 0) {
            this.f2830x.c();
        }
        this.B = hVar.K();
    }

    @Override // j2.r1
    public long g(long j10, boolean z10) {
        return z10 ? this.f2830x.g(this.A, j10) : this.f2830x.e(this.A, j10);
    }

    @Override // j2.r1
    /* JADX INFO: renamed from: getUnderlyingMatrix-sQKQjiQ, reason: not valid java name */
    public float[] mo1getUnderlyingMatrixsQKQjiQ() {
        return this.f2830x.b(this.A);
    }

    @Override // j2.r1
    public void h(long j10) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        this.A.y(androidx.compose.ui.graphics.j.d(this.f2832z) * i10);
        this.A.B(androidx.compose.ui.graphics.j.e(this.f2832z) * i11);
        __NativeAlias_f2_7ca6ee f2Var = this.A;
        if (f2Var.A(f2Var.h(), this.A.s(), this.A.h() + i10, this.A.s() + i11)) {
            this.A.F(this.f2826t.b());
            invalidate();
            this.f2830x.c();
        }
    }

    @Override // j2.r1
    public void i(float[] fArr) {
        float[] fArrA = this.f2830x.a(this.A);
        if (fArrA != null) {
            r1.c3.l(fArr, fArrA);
        }
    }

    @Override // j2.r1
    public void invalidate() {
        if (this.f2825s || this.f2827u) {
            return;
        }
        this.f2822p.invalidate();
        m(true);
    }

    @Override // j2.r1
    public void j(long j10) {
        int iH = this.A.h();
        int iS = this.A.s();
        int iG = f3.p.g(j10);
        int iH2 = f3.p.h(j10);
        if (iH == iG && iS == iH2) {
            return;
        }
        if (iH != iG) {
            this.A.w(iG - iH);
        }
        if (iS != iH2) {
            this.A.E(iH2 - iS);
        }
        n();
        this.f2830x.c();
    }

    @Override // j2.r1
    public void k() {
        if (this.f2825s || !this.A.u()) {
            r1.j3 j3VarD = (!this.A.I() || this.f2826t.e()) ? null : this.f2826t.d();
            l9.p pVar = this.f2823q;
            if (pVar != null) {
                this.A.D(this.f2831y, j3VarD, new c(pVar));
            }
            m(false);
        }
    }
}
