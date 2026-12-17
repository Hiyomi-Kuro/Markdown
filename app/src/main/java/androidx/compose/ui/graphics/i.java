package androidx.compose.ui.graphics;

import androidx.compose.ui.layout.s;
import h2.b0;
import h2.e0;
import h2.f0;
import h2.m;
import j2.e2;
import j2.f2;
import j2.h0;
import j2.__NativeAlias_h1_bf2635;
import j2.i0;
import j2.__NativeAlias_j1_bf2635;
import k1.n;
import l9.l;
import m9.k;
import m9.v;
import r1.o1;
import r1.r3;
import r1.v3;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class i extends n.c implements i0, j2.f2 {
    private float D;
    private float E;
    private float F;
    private float G;
    private float H;
    private float I;
    private float J;
    private float K;
    private float L;
    private float M;
    private long N;
    private v3 O;
    private boolean P;
    private long Q;
    private long R;
    private int S;
    private int T;
    private d U;
    private final boolean V;
    private l W;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends v implements l {
        private final i q;

        a(i iVar) {
            super(1);
            this.q = iVar;
        }

        public final void a(g gVar) {
            gVar.m(this.q.r());
            gVar.k(this.q.I());
            gVar.e(this.q.f2());
            gVar.n(this.q.D());
            gVar.j(this.q.z());
            gVar.s(this.q.m2());
            gVar.q(this.q.F());
            gVar.g(this.q.w());
            gVar.i(this.q.x());
            gVar.p(this.q.C());
            gVar.c1(this.q.Z0());
            gVar.v1(this.q.n2());
            gVar.E(this.q.i2());
            this.q.l2();
            gVar.l(null);
            gVar.A(this.q.g2());
            gVar.G(this.q.o2());
            gVar.v(this.q.k2());
            gVar.b(this.q.h2());
            gVar.d(this.q.j2());
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((g) obj);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends v implements l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ s f2470q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ i f2471r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(s sVar, i iVar) {
            super(1);
            this.f2470q = sVar;
            this.f2471r = iVar;
        }

        public final void a(s.a aVar) {
            s.a.X(aVar, this.f2470q, 0, 0, 0.0f, i.e2(this.f2471r), 4, null);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((s.a) obj);
            return n0.f23721a;
        }
    }

    public /* synthetic */ i(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, v3 v3Var, boolean z10, r3 r3Var, long j11, long j12, int i10, int i11, d dVar, k kVar) {
        this(f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, j10, v3Var, z10, r3Var, j11, j12, i10, i11, dVar);
    }

    public final void A(long j10) {
        this.Q = j10;
    }

    public final float C() {
        return this.M;
    }

    public final float D() {
        return this.G;
    }

    public final void E(boolean z10) {
        this.P = z10;
    }

    public final float F() {
        return this.J;
    }

    public final void G(long j10) {
        this.R = j10;
    }

    @Override // k1.n.c
    public boolean G1() {
        return false;
    }

    @Override // j2.i0
    public /* synthetic */ int H(m mVar, h2.l lVar, int i10) {
        return h0.d(this, mVar, lVar, i10);
    }

    public final float I() {
        return this.E;
    }

    @Override // j2.f2
    public boolean L() {
        return this.V;
    }

    public static final /* synthetic */ l e2(i node) {
        return node.W;
    }

    public final long Z0() {
        return this.N;
    }

    public final void b(int i10) {
        this.T = i10;
    }

    public final void c1(long j10) {
        this.N = j10;
    }

    public final void d(d dVar) {
        this.U = dVar;
    }

    public final void e(float f10) {
        this.F = f10;
    }

    @Override // j2.i0
    public e0 f(androidx.compose.ui.layout.l lVar, b0 b0Var, long j10) {
        s sVarT = b0Var.T(j10);
        return f0.b(lVar, sVarT.E0(), sVarT.w0(), null, new b(sVarT, this), 4, null);
    }

    @Override // j2.f2
    public void f0(q2.b0 b0Var) {
    }

    public final float f2() {
        return this.F;
    }

    public final void g(float f10) {
        this.K = f10;
    }

    public final long g2() {
        return this.Q;
    }

    public final int h2() {
        return this.T;
    }

    public final void i(float f10) {
        this.L = f10;
    }

    public final boolean i2() {
        return this.P;
    }

    public final void j(float f10) {
        this.H = f10;
    }

    public final d j2() {
        return this.U;
    }

    public final void k(float f10) {
        this.E = f10;
    }

    public final int k2() {
        return this.S;
    }

    public final void l(r3 r3Var) {
    }

    public final r3 l2() {
        return null;
    }

    public final void m(float f10) {
        this.D = f10;
    }

    public final float m2() {
        return this.I;
    }

    public final void n(float f10) {
        this.G = f10;
    }

    public final v3 n2() {
        return this.O;
    }

    @Override // j2.i0
    public /* synthetic */ int o(m mVar, h2.l lVar, int i10) {
        return h0.a(this, mVar, lVar, i10);
    }

    public final long o2() {
        return this.R;
    }

    public final void p(float f10) {
        this.M = f10;
    }

    public final void p2() {
        __NativeAlias_h1_bf2635 h1VarX2 = j2.l.k(this, __NativeAlias_j1_bf2635.a(2)).x2();
        if (h1VarX2 != null) {
            h1VarX2.o3(this.W, true);
        }
    }

    public final void q(float f10) {
        this.J = f10;
    }

    public final float r() {
        return this.D;
    }

    public final void s(float f10) {
        this.I = f10;
    }

    @Override // j2.f2
    public /* synthetic */ boolean s1() {
        return e2.b(this);
    }

    @Override // j2.f2
    public /* synthetic */ boolean t0() {
        return e2.a(this);
    }

    public String toString() {
        return "SimpleGraphicsLayerModifier(scaleX=" + this.D + ", scaleY=" + this.E + ", alpha = " + this.F + ", translationX=" + this.G + ", translationY=" + this.H + ", shadowElevation=" + this.I + ", rotationX=" + this.J + ", rotationY=" + this.K + ", rotationZ=" + this.L + ", cameraDistance=" + this.M + ", transformOrigin=" + ((Object) j.g(this.N)) + ", shape=" + this.O + ", clip=" + this.P + ", renderEffect=" + ((Object) null) + ", ambientShadowColor=" + ((Object) o1.t(this.Q)) + ", spotShadowColor=" + ((Object) o1.t(this.R)) + ", compositingStrategy=" + ((Object) e.g(this.S)) + ", blendMode=" + ((Object) c.G(this.T)) + ", colorFilter=" + this.U + ')';
    }

    @Override // j2.i0
    public /* synthetic */ int u(m mVar, h2.l lVar, int i10) {
        return h0.c(this, mVar, lVar, i10);
    }

    public final void v(int i10) {
        this.S = i10;
    }

    public final void v1(v3 v3Var) {
        this.O = v3Var;
    }

    public final float w() {
        return this.K;
    }

    public final float x() {
        return this.L;
    }

    @Override // j2.i0
    public /* synthetic */ int y(m mVar, h2.l lVar, int i10) {
        return h0.b(this, mVar, lVar, i10);
    }

    public final float z() {
        return this.H;
    }

    private i(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, v3 v3Var, boolean z10, r3 r3Var, long j11, long j12, int i10, int i11, d dVar) {
        this.D = f10;
        this.E = f11;
        this.F = f12;
        this.G = f13;
        this.H = f14;
        this.I = f15;
        this.J = f16;
        this.K = f17;
        this.L = f18;
        this.M = f19;
        this.N = j10;
        this.O = v3Var;
        this.P = z10;
        this.Q = j11;
        this.R = j12;
        this.S = i10;
        this.T = i11;
        this.U = dVar;
        this.V = false;
        this.W = new a(this);
    }
}
