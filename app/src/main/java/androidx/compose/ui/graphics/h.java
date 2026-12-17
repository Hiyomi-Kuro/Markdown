package androidx.compose.ui.graphics;

import f3.m;
import f3.v;
import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import m9.t;
import q1.k;
import r1.e3;
import r1.o1;
import r1.q3;
import r1.r3;
import r1.v3;
import r1.x2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements g {
    private float A;
    private boolean E;
    private d J;
    private e3 L;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f2458p;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f2462t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f2463u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f2464v;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f2467y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private float f2468z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f2459q = 1.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f2460r = 1.0f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f2461s = 1.0f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f2465w = x2.a();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f2466x = x2.a();
    private float B = 8.0f;
    private long C = j.f2472a.a();
    private v3 D = q3.a();
    private int F = e.f2454a.a();
    private long G = k.f16627b.a();
    private f3.e H = f3.g.b(1.0f, 0.0f, 2, null);
    private v I = v.Ltr;
    private int K = c.f2426a.B();

    @Override // androidx.compose.ui.graphics.g
    public void A(long j10) {
        if (o1.m(this.f2465w, j10)) {
            return;
        }
        this.f2458p |= 64;
        this.f2465w = j10;
    }

    @Override // f3.e
    public /* synthetic */ float A0(int i10) {
        return f3.d.c(this, i10);
    }

    public int B() {
        return this.F;
    }

    @Override // androidx.compose.ui.graphics.g
    public float C() {
        return this.B;
    }

    @Override // f3.e
    public /* synthetic */ float C0(float f10) {
        return f3.d.b(this, f10);
    }

    @Override // androidx.compose.ui.graphics.g
    public float D() {
        return this.f2462t;
    }

    @Override // androidx.compose.ui.graphics.g
    public void E(boolean z10) {
        if (this.E != z10) {
            this.f2458p |= Spliterator.SUBSIZED;
            this.E = z10;
        }
    }

    @Override // androidx.compose.ui.graphics.g
    public float F() {
        return this.f2467y;
    }

    @Override // androidx.compose.ui.graphics.g
    public void G(long j10) {
        if (o1.m(this.f2466x, j10)) {
            return;
        }
        this.f2458p |= Uuid.SIZE_BITS;
        this.f2466x = j10;
    }

    public final f3.e H() {
        return this.H;
    }

    @Override // androidx.compose.ui.graphics.g
    public float I() {
        return this.f2460r;
    }

    public final v J() {
        return this.I;
    }

    public final int K() {
        return this.f2458p;
    }

    public final e3 L() {
        return this.L;
    }

    @Override // f3.n
    public float L0() {
        return this.H.L0();
    }

    public r3 M() {
        return null;
    }

    public float N() {
        return this.f2464v;
    }

    public v3 P() {
        return this.D;
    }

    public long Q() {
        return this.f2466x;
    }

    public final void R() {
        m(1.0f);
        k(1.0f);
        e(1.0f);
        n(0.0f);
        j(0.0f);
        s(0.0f);
        A(x2.a());
        G(x2.a());
        q(0.0f);
        g(0.0f);
        i(0.0f);
        p(8.0f);
        c1(j.f2472a.a());
        v1(q3.a());
        E(false);
        l(null);
        d(null);
        b(c.f2426a.B());
        v(e.f2454a.a());
        W(k.f16627b.a());
        this.L = null;
        this.f2458p = 0;
    }

    @Override // f3.e
    public /* synthetic */ float R0(float f10) {
        return f3.d.f(this, f10);
    }

    public final void S(f3.e eVar) {
        this.H = eVar;
    }

    public final void T(v vVar) {
        this.I = vVar;
    }

    public void W(long j10) {
        this.G = j10;
    }

    public final void X() {
        this.L = P().a(c(), this.I, this.H);
    }

    @Override // f3.n
    public /* synthetic */ long Z(float f10) {
        return m.b(this, f10);
    }

    @Override // androidx.compose.ui.graphics.g
    public long Z0() {
        return this.C;
    }

    @Override // f3.e
    public /* synthetic */ long a0(long j10) {
        return f3.d.d(this, j10);
    }

    @Override // androidx.compose.ui.graphics.g
    public void b(int i10) {
        if (c.E(this.K, i10)) {
            return;
        }
        this.f2458p |= 524288;
        this.K = i10;
    }

    @Override // f3.e
    public /* synthetic */ int b1(float f10) {
        return f3.d.a(this, f10);
    }

    public long c() {
        return this.G;
    }

    @Override // androidx.compose.ui.graphics.g
    public void c1(long j10) {
        if (j.c(this.C, j10)) {
            return;
        }
        this.f2458p |= 4096;
        this.C = j10;
    }

    @Override // androidx.compose.ui.graphics.g
    public void d(d dVar) {
        if (t.a(this.J, dVar)) {
            return;
        }
        this.f2458p |= 262144;
        this.J = dVar;
    }

    @Override // androidx.compose.ui.graphics.g
    public void e(float f10) {
        if (this.f2461s == f10) {
            return;
        }
        this.f2458p |= 4;
        this.f2461s = f10;
    }

    public float f() {
        return this.f2461s;
    }

    @Override // androidx.compose.ui.graphics.g
    public void g(float f10) {
        if (this.f2468z == f10) {
            return;
        }
        this.f2458p |= ConstantsKt.MINIMUM_BLOCK_SIZE;
        this.f2468z = f10;
    }

    @Override // f3.e
    public float getDensity() {
        return this.H.getDensity();
    }

    public long h() {
        return this.f2465w;
    }

    @Override // androidx.compose.ui.graphics.g
    public void i(float f10) {
        if (this.A == f10) {
            return;
        }
        this.f2458p |= Spliterator.IMMUTABLE;
        this.A = f10;
    }

    @Override // androidx.compose.ui.graphics.g
    public void j(float f10) {
        if (this.f2463u == f10) {
            return;
        }
        this.f2458p |= 16;
        this.f2463u = f10;
    }

    @Override // f3.n
    public /* synthetic */ float j0(long j10) {
        return m.a(this, j10);
    }

    @Override // androidx.compose.ui.graphics.g
    public void k(float f10) {
        if (this.f2460r == f10) {
            return;
        }
        this.f2458p |= 2;
        this.f2460r = f10;
    }

    @Override // f3.e
    public /* synthetic */ long k1(long j10) {
        return f3.d.g(this, j10);
    }

    @Override // androidx.compose.ui.graphics.g
    public void l(r3 r3Var) {
        if (t.a(null, r3Var)) {
            return;
        }
        this.f2458p |= 131072;
    }

    @Override // androidx.compose.ui.graphics.g
    public void m(float f10) {
        if (this.f2459q == f10) {
            return;
        }
        this.f2458p |= 1;
        this.f2459q = f10;
    }

    @Override // androidx.compose.ui.graphics.g
    public void n(float f10) {
        if (this.f2462t == f10) {
            return;
        }
        this.f2458p |= 8;
        this.f2462t = f10;
    }

    public int o() {
        return this.K;
    }

    @Override // f3.e
    public /* synthetic */ float o1(long j10) {
        return f3.d.e(this, j10);
    }

    @Override // androidx.compose.ui.graphics.g
    public void p(float f10) {
        if (this.B == f10) {
            return;
        }
        this.f2458p |= 2048;
        this.B = f10;
    }

    @Override // androidx.compose.ui.graphics.g
    public void q(float f10) {
        if (this.f2467y == f10) {
            return;
        }
        this.f2458p |= Spliterator.NONNULL;
        this.f2467y = f10;
    }

    @Override // androidx.compose.ui.graphics.g
    public float r() {
        return this.f2459q;
    }

    @Override // androidx.compose.ui.graphics.g
    public void s(float f10) {
        if (this.f2464v == f10) {
            return;
        }
        this.f2458p |= 32;
        this.f2464v = f10;
    }

    public boolean u() {
        return this.E;
    }

    @Override // androidx.compose.ui.graphics.g
    public void v(int i10) {
        if (e.e(this.F, i10)) {
            return;
        }
        this.f2458p |= 32768;
        this.F = i10;
    }

    @Override // f3.e
    public /* synthetic */ long v0(float f10) {
        return f3.d.h(this, f10);
    }

    @Override // androidx.compose.ui.graphics.g
    public void v1(v3 v3Var) {
        if (t.a(this.D, v3Var)) {
            return;
        }
        this.f2458p |= ConstantsKt.DEFAULT_BUFFER_SIZE;
        this.D = v3Var;
    }

    @Override // androidx.compose.ui.graphics.g
    public float w() {
        return this.f2468z;
    }

    @Override // androidx.compose.ui.graphics.g
    public float x() {
        return this.A;
    }

    public d y() {
        return this.J;
    }

    @Override // androidx.compose.ui.graphics.g
    public float z() {
        return this.f2463u;
    }
}
