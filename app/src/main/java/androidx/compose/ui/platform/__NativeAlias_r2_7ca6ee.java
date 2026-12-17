package androidx.compose.ui.platform;

import android.os.Build;
import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_r2_7ca6ee implements j2.__NativeAlias_r1_bf2635 {
    private f3.v A;
    private final t1.a B;
    private int C;
    private long D;
    private r1.e3 E;
    private boolean F;
    private boolean G;
    private boolean H;
    private float I;
    private boolean J;
    private boolean K;
    private final l9.l L;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private u1.c f3084p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final r1.w2 f3085q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final AndroidComposeView f3086r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private l9.p f3087s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private l9.a f3088t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f3089u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f3090v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final float[] f3091w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float[] f3092x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f3093y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private f3.e f3094z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.l {
        final __NativeAlias_r2_7ca6ee owner;

        a(__NativeAlias_r2_7ca6ee owner) {
            super(1);
            this.owner = owner;
        }

        public final void a(t1.g gVar) {
            __NativeAlias_r2_7ca6ee r2Var = this.owner;
            r1.g1 g1VarI = gVar.U0().i();
            l9.p pVar = r2Var.f3087s;
            if (pVar != null) {
                pVar.u(g1VarI, gVar.U0().h());
            }
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((t1.g) obj);
            return y8.n0.f23721a;
        }
    }

    public __NativeAlias_r2_7ca6ee(u1.c cVar, r1.w2 w2Var, AndroidComposeView androidComposeView, l9.p pVar, l9.a aVar) {
        this.f3084p = cVar;
        this.f3085q = w2Var;
        this.f3086r = androidComposeView;
        this.f3087s = pVar;
        this.f3088t = aVar;
        long j10 = IntCompanionObject.MAX_VALUE;
        this.f3089u = f3.t.c((j10 & 4294967295L) | (j10 << 32));
        this.f3091w = r1.c3.c(null, 1, null);
        this.f3094z = f3.g.b(1.0f, 0.0f, 2, null);
        this.A = f3.v.Ltr;
        this.B = new t1.a();
        this.D = androidx.compose.ui.graphics.j.f2472a.a();
        this.H = true;
        this.L = new a(this);
    }

    private final float[] n() {
        float[] fArrC = this.f3092x;
        if (fArrC == null) {
            fArrC = r1.c3.c(null, 1, null);
            this.f3092x = fArrC;
        }
        if (!this.G) {
            if (Float.isNaN(fArrC[0])) {
                return null;
            }
            return fArrC;
        }
        this.G = false;
        float[] fArrO = o();
        if (this.H) {
            return fArrO;
        }
        if (a3.a(fArrO, fArrC)) {
            return fArrC;
        }
        fArrC[0] = Float.NaN;
        return null;
    }

    private final float[] o() {
        t();
        return this.f3091w;
    }

    private final void p(boolean z10) {
        if (z10 != this.f3093y) {
            this.f3093y = z10;
            this.f3086r.G0(this, z10);
        }
    }

    private final void s() {
        if (Build.VERSION.SDK_INT >= 26) {
            k5.f2967a.a(this.f3086r);
        } else {
            this.f3086r.invalidate();
        }
    }

    private final void t() {
        if (this.F) {
            u1.c cVar = this.f3084p;
            long jA = (cVar.p() & 9223372034707292159L) == 9205357640488583168L ? q1.l.a(f3.u.c(this.f3089u)) : cVar.p();
            r1.c3.i(this.f3091w, Float.intBitsToFloat((int) (jA >> 32)), Float.intBitsToFloat((int) (jA & 4294967295L)), cVar.x(), cVar.y(), 1.0f, cVar.q(), cVar.r(), cVar.s(), cVar.t(), cVar.u(), 1.0f);
            this.F = false;
            this.H = r1.d3.a(this.f3091w);
        }
    }

    private final void u() {
        l9.a aVar;
        r1.e3 e3Var = this.E;
        if (e3Var == null) {
            return;
        }
        u1.f.b(this.f3084p, e3Var);
        if (!(e3Var instanceof r1.e3.a) || Build.VERSION.SDK_INT >= 33 || (aVar = this.f3088t) == null) {
            return;
        }
        aVar.b();
    }

    @Override // j2.r1
    public void a(float[] fArr) {
        r1.c3.l(fArr, o());
    }

    @Override // j2.r1
    public void b(r1.g1 g1Var, u1.c cVar) {
        k();
        this.K = this.f3084p.v() > 0.0f;
        t1.d dVarU0 = this.B.U0();
        dVarU0.e(g1Var);
        dVarU0.d(cVar);
        u1.f.a(this.B, this.f3084p);
    }

    @Override // j2.r1
    public void c(q1.c cVar, boolean z10) {
        float[] fArrN = z10 ? n() : o();
        if (this.H) {
            return;
        }
        if (fArrN == null) {
            cVar.g(0.0f, 0.0f, 0.0f, 0.0f);
        } else {
            r1.c3.g(fArrN, cVar);
        }
    }

    @Override // j2.r1
    public void d(l9.p pVar, l9.a aVar) {
        r1.w2 w2Var = this.f3085q;
        if (w2Var == null) {
            g2.a.c("currently reuse is only supported when we manage the layer lifecycle");
            throw new y8.k();
        }
        if (!this.f3084p.z()) {
            g2.a.a("layer should have been released before reuse");
        }
        this.f3084p = w2Var.b();
        this.f3090v = false;
        this.f3087s = pVar;
        this.f3088t = aVar;
        this.F = false;
        this.G = false;
        this.H = true;
        r1.c3.h(this.f3091w);
        float[] fArr = this.f3092x;
        if (fArr != null) {
            r1.c3.h(fArr);
        }
        this.D = androidx.compose.ui.graphics.j.f2472a.a();
        this.K = false;
        long j10 = IntCompanionObject.MAX_VALUE;
        this.f3089u = f3.t.c((j10 & 4294967295L) | (j10 << 32));
        this.E = null;
        this.C = 0;
    }

    @Override // j2.r1
    public void destroy() {
        q(0.0f);
        r(false);
        this.f3087s = null;
        this.f3088t = null;
        this.f3090v = true;
        p(false);
        r1.w2 w2Var = this.f3085q;
        if (w2Var != null) {
            w2Var.a(this.f3084p);
            this.f3086r.L0(this);
        }
    }

    @Override // j2.r1
    public boolean e(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        if (this.f3084p.l()) {
            return j4.c(this.f3084p.o(), fIntBitsToFloat, fIntBitsToFloat2, null, null, 24, null);
        }
        return true;
    }

    @Override // j2.r1
    public void f(androidx.compose.ui.graphics.h hVar) {
        int iB;
        l9.a aVar;
        int iK = hVar.K() | this.C;
        this.A = hVar.J();
        this.f3094z = hVar.H();
        int i10 = iK & 4096;
        if (i10 != 0) {
            this.D = hVar.Z0();
        }
        if ((iK & 1) != 0) {
            this.f3084p.Z(hVar.r());
        }
        if ((iK & 2) != 0) {
            this.f3084p.a0(hVar.I());
        }
        if ((iK & 4) != 0) {
            this.f3084p.J(hVar.f());
        }
        if ((iK & 8) != 0) {
            this.f3084p.f0(hVar.D());
        }
        if ((iK & 16) != 0) {
            this.f3084p.g0(hVar.z());
        }
        if ((iK & 32) != 0) {
            this.f3084p.b0(hVar.N());
            if (hVar.N() > 0.0f && !this.K && (aVar = this.f3088t) != null) {
                aVar.b();
            }
        }
        if ((iK & 64) != 0) {
            this.f3084p.K(hVar.h());
        }
        if ((iK & Uuid.SIZE_BITS) != 0) {
            this.f3084p.d0(hVar.Q());
        }
        if ((iK & Spliterator.IMMUTABLE) != 0) {
            this.f3084p.X(hVar.x());
        }
        if ((iK & Spliterator.NONNULL) != 0) {
            this.f3084p.V(hVar.F());
        }
        if ((iK & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            this.f3084p.W(hVar.w());
        }
        if ((iK & 2048) != 0) {
            this.f3084p.M(hVar.C());
        }
        if (i10 != 0) {
            if (androidx.compose.ui.graphics.j.c(this.D, androidx.compose.ui.graphics.j.f2472a.a())) {
                this.f3084p.R(q1.e.f16606b.b());
            } else {
                this.f3084p.R(q1.e.e((((long) Float.floatToRawIntBits(androidx.compose.ui.graphics.j.e(this.D) * ((int) (this.f3089u & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(androidx.compose.ui.graphics.j.d(this.D) * ((int) (this.f3089u >> 32)))) << 32)));
            }
        }
        if ((iK & Spliterator.SUBSIZED) != 0) {
            this.f3084p.N(hVar.u());
        }
        if ((131072 & iK) != 0) {
            u1.c cVar = this.f3084p;
            hVar.M();
            cVar.U(null);
        }
        if ((262144 & iK) != 0) {
            this.f3084p.O(hVar.y());
        }
        if ((524288 & iK) != 0) {
            this.f3084p.L(hVar.o());
        }
        if ((32768 & iK) != 0) {
            u1.c cVar2 = this.f3084p;
            int iB2 = hVar.B();
            androidx.compose.ui.graphics.e.a aVar2 = androidx.compose.ui.graphics.e.f2454a;
            if (androidx.compose.ui.graphics.e.e(iB2, aVar2.a())) {
                iB = u1.b.f19986a.a();
            } else if (androidx.compose.ui.graphics.e.e(iB2, aVar2.c())) {
                iB = u1.b.f19986a.c();
            } else {
                if (!androidx.compose.ui.graphics.e.e(iB2, aVar2.b())) {
                    throw new IllegalStateException("Not supported composition strategy");
                }
                iB = u1.b.f19986a.b();
            }
            cVar2.P(iB);
        }
        boolean z10 = true;
        if ((iK & 7963) != 0) {
            this.F = true;
            this.G = true;
        }
        if (m9.t.a(this.E, hVar.L())) {
            z10 = false;
        } else {
            this.E = hVar.L();
            u();
        }
        this.C = hVar.K();
        if (iK != 0 || z10) {
            s();
            if (this.f3086r.B0()) {
                this.f3086r.k(m());
            }
        }
    }

    @Override // j2.r1
    public long g(long j10, boolean z10) {
        float[] fArrO;
        if (z10) {
            fArrO = n();
            if (fArrO == null) {
                return q1.e.f16606b.a();
            }
        } else {
            fArrO = o();
        }
        return this.H ? j10 : r1.c3.f(fArrO, j10);
    }

    @Override // j2.r1
    /* JADX INFO: renamed from: getUnderlyingMatrix-sQKQjiQ */
    public float[] mo1getUnderlyingMatrixsQKQjiQ() {
        return o();
    }

    @Override // j2.r1
    public void h(long j10) {
        if (f3.t.e(j10, this.f3089u)) {
            return;
        }
        if (this.f3086r.B0()) {
            this.f3086r.k(k1.l.f13136a.a());
        }
        this.f3089u = j10;
        invalidate();
    }

    @Override // j2.r1
    public void i(float[] fArr) {
        float[] fArrN = n();
        if (fArrN != null) {
            r1.c3.l(fArr, fArrN);
        }
    }

    @Override // j2.r1
    public void invalidate() {
        if (this.f3093y || this.f3090v) {
            return;
        }
        this.f3086r.invalidate();
        p(true);
    }

    @Override // j2.r1
    public void j(long j10) {
        if (this.f3086r.B0()) {
            this.f3086r.k(k1.l.f13136a.a());
        }
        this.f3084p.e0(j10);
        s();
    }

    @Override // j2.r1
    public void k() {
        if (this.f3086r.B0() && m() != 0.0f) {
            this.f3086r.k(m());
        }
        if (this.f3093y) {
            if (!androidx.compose.ui.graphics.j.c(this.D, androidx.compose.ui.graphics.j.f2472a.a()) && !f3.t.e(this.f3084p.w(), this.f3089u)) {
                u1.c cVar = this.f3084p;
                float fD = androidx.compose.ui.graphics.j.d(this.D) * ((int) (this.f3089u >> 32));
                cVar.R(q1.e.e((((long) Float.floatToRawIntBits(androidx.compose.ui.graphics.j.e(this.D) * ((int) (this.f3089u & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fD) << 32)));
            }
            this.f3084p.E(this.f3094z, this.A, this.f3089u, this.L);
            p(false);
        }
    }

    public float m() {
        return this.I;
    }

    public void q(float f10) {
        this.I = f10;
    }

    public void r(boolean z10) {
        this.J = z10;
    }
}
