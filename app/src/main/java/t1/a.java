package t1;

import f3.v;
import kotlin.io.ConstantsKt;
import m9.t;
import r1.d1;
import r1.g1;
import r1.g3;
import r1.h3;
import r1.j3;
import r1.k3;
import r1.o1;
import r1.q0;
import r1.u2;
import r1.x3;
import r1.y2;
import r1.y3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements g {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final C0348a f19081p = new C0348a(null, null, null, 0, 15, null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final d f19082q = new b(this);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private g3 f19083r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private g3 f19084s;

    /* JADX INFO: renamed from: t1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0348a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private f3.e f19085a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private v f19086b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private g1 f19087c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f19088d;

        public /* synthetic */ C0348a(f3.e eVar, v vVar, g1 g1Var, long j10, m9.k kVar) {
            this(eVar, vVar, g1Var, j10);
        }

        public final f3.e a() {
            return this.f19085a;
        }

        public final v b() {
            return this.f19086b;
        }

        public final g1 c() {
            return this.f19087c;
        }

        public final long d() {
            return this.f19088d;
        }

        public final g1 e() {
            return this.f19087c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0348a)) {
                return false;
            }
            C0348a c0348a = (C0348a) obj;
            return t.a(this.f19085a, c0348a.f19085a) && this.f19086b == c0348a.f19086b && t.a(this.f19087c, c0348a.f19087c) && q1.k.f(this.f19088d, c0348a.f19088d);
        }

        public final f3.e f() {
            return this.f19085a;
        }

        public final v g() {
            return this.f19086b;
        }

        public final long h() {
            return this.f19088d;
        }

        public int hashCode() {
            return (((((this.f19085a.hashCode() * 31) + this.f19086b.hashCode()) * 31) + this.f19087c.hashCode()) * 31) + q1.k.j(this.f19088d);
        }

        public final void i(g1 g1Var) {
            this.f19087c = g1Var;
        }

        public final void j(f3.e eVar) {
            this.f19085a = eVar;
        }

        public final void k(v vVar) {
            this.f19086b = vVar;
        }

        public final void l(long j10) {
            this.f19088d = j10;
        }

        public String toString() {
            return "DrawParams(density=" + this.f19085a + ", layoutDirection=" + this.f19086b + ", canvas=" + this.f19087c + ", size=" + ((Object) q1.k.l(this.f19088d)) + ')';
        }

        private C0348a(f3.e eVar, v vVar, g1 g1Var, long j10) {
            this.f19085a = eVar;
            this.f19086b = vVar;
            this.f19087c = g1Var;
            this.f19088d = j10;
        }

        public /* synthetic */ C0348a(f3.e eVar, v vVar, g1 g1Var, long j10, int i10, m9.k kVar) {
            this((i10 & 1) != 0 ? e.a() : eVar, (i10 & 2) != 0 ? v.Ltr : vVar, (i10 & 4) != 0 ? k.f19098a : g1Var, (i10 & 8) != 0 ? q1.k.f16627b.b() : j10, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b implements d {

        final t1.a c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final j f19089a = t1.b.b(this);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private u1.c f19090b;

        b(t1.a outer) {
            this.c = outer;
        }

        @Override // t1.d
        public void a(f3.e eVar) {
            this.c.H().j(eVar);
        }

        @Override // t1.d
        public void b(v vVar) {
            this.c.H().k(vVar);
        }

        @Override // t1.d
        public long c() {
            return this.c.H().h();
        }

        @Override // t1.d
        public void d(u1.c cVar) {
            this.f19090b = cVar;
        }

        @Override // t1.d
        public void e(g1 g1Var) {
            this.c.H().i(g1Var);
        }

        @Override // t1.d
        public j f() {
            return this.f19089a;
        }

        @Override // t1.d
        public void g(long j10) {
            this.c.H().l(j10);
        }

        @Override // t1.d
        public f3.e getDensity() {
            return this.c.H().f();
        }

        @Override // t1.d
        public v getLayoutDirection() {
            return this.c.H().g();
        }

        @Override // t1.d
        public u1.c h() {
            return this.f19090b;
        }

        @Override // t1.d
        public g1 i() {
            return this.c.H().e();
        }
    }

    static /* synthetic */ g3 B(t1.a aVar, d1 d1Var, float f10, float f11, int i10, int i11, k3 k3Var, float f12, androidx.compose.ui.graphics.d dVar, int i12, int i13, int i14, Object obj) {
        return aVar.y(d1Var, f10, f11, i10, i11, k3Var, f12, dVar, i12, (i14 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? g.f19094m.b() : i13);
    }

    private final long J(long j10, float f10) {
        return f10 == 1.0f ? j10 : o1.k(j10, o1.n(j10) * f10, 0.0f, 0.0f, 0.0f, 14, null);
    }

    private final g3 K() {
        g3 g3Var = this.f19083r;
        if (g3Var != null) {
            return g3Var;
        }
        g3 g3VarA = q0.a();
        g3VarA.u(h3.f17145a.a());
        this.f19083r = g3VarA;
        return g3VarA;
    }

    private final g3 L() {
        g3 g3Var = this.f19084s;
        if (g3Var != null) {
            return g3Var;
        }
        g3 g3VarA = q0.a();
        g3VarA.u(h3.f17145a.b());
        this.f19084s = g3VarA;
        return g3VarA;
    }

    private final g3 M(h hVar) {
        if (t.a(hVar, l.f19099a)) {
            return K();
        }
        if (!(hVar instanceof m)) {
            throw new y8.t();
        }
        g3 g3VarL = L();
        m mVar = (m) hVar;
        if (g3VarL.y() != mVar.f()) {
            g3VarL.x(mVar.f());
        }
        if (!x3.e(g3VarL.s(), mVar.b())) {
            g3VarL.j(mVar.b());
        }
        if (g3VarL.k() != mVar.d()) {
            g3VarL.p(mVar.d());
        }
        if (!y3.e(g3VarL.i(), mVar.c())) {
            g3VarL.t(mVar.c());
        }
        g3VarL.w();
        mVar.e();
        if (!t.a(null, null)) {
            mVar.e();
            g3VarL.o(null);
        }
        return g3VarL;
    }

    private final g3 f(long j10, h hVar, float f10, androidx.compose.ui.graphics.d dVar, int i10, int i11) {
        g3 g3VarM = M(hVar);
        long J = J(j10, f10);
        if (!o1.m(g3VarM.a(), J)) {
            g3VarM.v(J);
        }
        if (g3VarM.n() != null) {
            g3VarM.m(null);
        }
        if (!t.a(g3VarM.c(), dVar)) {
            g3VarM.d(dVar);
        }
        if (!androidx.compose.ui.graphics.c.E(g3VarM.h(), i10)) {
            g3VarM.b(i10);
        }
        if (!u2.d(g3VarM.r(), i11)) {
            g3VarM.q(i11);
        }
        return g3VarM;
    }

    static /* synthetic */ g3 h(t1.a aVar, long j10, h hVar, float f10, androidx.compose.ui.graphics.d dVar, int i10, int i11, int i12, Object obj) {
        return aVar.f(j10, hVar, f10, dVar, i10, (i12 & 32) != 0 ? g.f19094m.b() : i11);
    }

    private final g3 o(d1 d1Var, h hVar, float f10, androidx.compose.ui.graphics.d dVar, int i10, int i11) {
        g3 g3VarM = M(hVar);
        if (d1Var != null) {
            d1Var.a(c(), g3VarM, f10);
        } else {
            if (g3VarM.n() != null) {
                g3VarM.m(null);
            }
            long jA = g3VarM.a();
            o1.a aVar = o1.f17182b;
            if (!o1.m(jA, aVar.a())) {
                g3VarM.v(aVar.a());
            }
            if (g3VarM.f() != f10) {
                g3VarM.e(f10);
            }
        }
        if (!t.a(g3VarM.c(), dVar)) {
            g3VarM.d(dVar);
        }
        if (!androidx.compose.ui.graphics.c.E(g3VarM.h(), i10)) {
            g3VarM.b(i10);
        }
        if (!u2.d(g3VarM.r(), i11)) {
            g3VarM.q(i11);
        }
        return g3VarM;
    }

    static /* synthetic */ g3 u(t1.a aVar, d1 d1Var, h hVar, float f10, androidx.compose.ui.graphics.d dVar, int i10, int i11, int i12, Object obj) {
        if ((i12 & 32) != 0) {
            i11 = g.f19094m.b();
        }
        return aVar.o(d1Var, hVar, f10, dVar, i10, i11);
    }

    private final g3 y(d1 d1Var, float f10, float f11, int i10, int i11, k3 k3Var, float f12, androidx.compose.ui.graphics.d dVar, int i12, int i13) {
        g3 g3VarL = L();
        if (d1Var != null) {
            d1Var.a(c(), g3VarL, f12);
        } else if (g3VarL.f() != f12) {
            g3VarL.e(f12);
        }
        if (!t.a(g3VarL.c(), dVar)) {
            g3VarL.d(dVar);
        }
        if (!androidx.compose.ui.graphics.c.E(g3VarL.h(), i12)) {
            g3VarL.b(i12);
        }
        if (g3VarL.y() != f10) {
            g3VarL.x(f10);
        }
        if (g3VarL.k() != f11) {
            g3VarL.p(f11);
        }
        if (!x3.e(g3VarL.s(), i10)) {
            g3VarL.j(i10);
        }
        if (!y3.e(g3VarL.i(), i11)) {
            g3VarL.t(i11);
        }
        g3VarL.w();
        if (!t.a(null, k3Var)) {
            g3VarL.o(k3Var);
        }
        if (!u2.d(g3VarL.r(), i13)) {
            g3VarL.q(i13);
        }
        return g3VarL;
    }

    @Override // f3.e
    public /* synthetic */ float A0(int i10) {
        return f3.d.c(this, i10);
    }

    @Override // f3.e
    public /* synthetic */ float C0(float f10) {
        return f3.d.b(this, f10);
    }

    @Override // t1.g
    public void F0(d1 d1Var, long j10, long j11, float f10, h hVar, androidx.compose.ui.graphics.d dVar, int i10) {
        int i11 = (int) (j10 >> 32);
        int i12 = (int) (j10 & 4294967295L);
        this.f19081p.e().u(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat(i11) + Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat(i12) + Float.intBitsToFloat((int) (j11 & 4294967295L)), u(this, d1Var, hVar, f10, dVar, i10, 0, 32, null));
    }

    public final C0348a H() {
        return this.f19081p;
    }

    @Override // t1.g
    public void K0(j3 j3Var, long j10, float f10, h hVar, androidx.compose.ui.graphics.d dVar, int i10) {
        this.f19081p.e().j(j3Var, h(this, j10, hVar, f10, dVar, i10, 0, 32, null));
    }

    @Override // f3.n
    public float L0() {
        return this.f19081p.f().L0();
    }

    @Override // t1.g
    public void N0(long j10, float f10, long j11, float f11, h hVar, androidx.compose.ui.graphics.d dVar, int i10) {
        this.f19081p.e().n(j11, f10, h(this, j10, hVar, f11, dVar, i10, 0, 32, null));
    }

    @Override // f3.e
    public /* synthetic */ float R0(float f10) {
        return f3.d.f(this, f10);
    }

    @Override // t1.g
    public d U0() {
        return this.f19082q;
    }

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

    @Override // t1.g
    public /* synthetic */ long c() {
        return f.b(this);
    }

    @Override // t1.g
    public void e1(d1 d1Var, long j10, long j11, long j12, float f10, h hVar, androidx.compose.ui.graphics.d dVar, int i10) {
        int i11 = (int) (j10 >> 32);
        int i12 = (int) (j10 & 4294967295L);
        this.f19081p.e().g(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat(i11) + Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat(i12) + Float.intBitsToFloat((int) (j11 & 4294967295L)), Float.intBitsToFloat((int) (j12 >> 32)), Float.intBitsToFloat((int) (j12 & 4294967295L)), u(this, d1Var, hVar, f10, dVar, i10, 0, 32, null));
    }

    @Override // t1.g
    public void g1(y2 y2Var, long j10, float f10, h hVar, androidx.compose.ui.graphics.d dVar, int i10) {
        this.f19081p.e().r(y2Var, j10, u(this, null, hVar, f10, dVar, i10, 0, 32, null));
    }

    @Override // f3.e
    public float getDensity() {
        return this.f19081p.f().getDensity();
    }

    @Override // t1.g
    public v getLayoutDirection() {
        return this.f19081p.g();
    }

    @Override // t1.g
    public /* synthetic */ long h1() {
        return f.a(this);
    }

    @Override // t1.g
    public void i0(long j10, long j11, long j12, long j13, h hVar, float f10, androidx.compose.ui.graphics.d dVar, int i10) {
        int i11 = (int) (j11 >> 32);
        int i12 = (int) (j11 & 4294967295L);
        this.f19081p.e().g(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat(i11) + Float.intBitsToFloat((int) (j12 >> 32)), Float.intBitsToFloat(i12) + Float.intBitsToFloat((int) (j12 & 4294967295L)), Float.intBitsToFloat((int) (j13 >> 32)), Float.intBitsToFloat((int) (j13 & 4294967295L)), h(this, j10, hVar, f10, dVar, i10, 0, 32, null));
    }

    @Override // f3.n
    public /* synthetic */ float j0(long j10) {
        return f3.m.a(this, j10);
    }

    @Override // f3.e
    public /* synthetic */ long k1(long j10) {
        return f3.d.g(this, j10);
    }

    @Override // f3.e
    public /* synthetic */ float o1(long j10) {
        return f3.d.e(this, j10);
    }

    @Override // t1.g
    public void p0(long j10, float f10, float f11, boolean z10, long j11, long j12, float f12, h hVar, androidx.compose.ui.graphics.d dVar, int i10) {
        int i11 = (int) (j11 >> 32);
        int i12 = (int) (j11 & 4294967295L);
        this.f19081p.e().p(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat(i11) + Float.intBitsToFloat((int) (j12 >> 32)), Float.intBitsToFloat(i12) + Float.intBitsToFloat((int) (j12 & 4294967295L)), f10, f11, z10, h(this, j10, hVar, f12, dVar, i10, 0, 32, null));
    }

    @Override // t1.g
    public void q0(y2 y2Var, long j10, long j11, long j12, long j13, float f10, h hVar, androidx.compose.ui.graphics.d dVar, int i10, int i11) {
        this.f19081p.e().t(y2Var, j10, j11, j12, j13, o(null, hVar, f10, dVar, i10, i11));
    }

    @Override // t1.g
    public void t1(j3 j3Var, d1 d1Var, float f10, h hVar, androidx.compose.ui.graphics.d dVar, int i10) {
        this.f19081p.e().j(j3Var, u(this, d1Var, hVar, f10, dVar, i10, 0, 32, null));
    }

    @Override // f3.e
    public /* synthetic */ long v0(float f10) {
        return f3.d.h(this, f10);
    }

    @Override // t1.g
    public void w1(d1 d1Var, long j10, long j11, float f10, int i10, k3 k3Var, float f11, androidx.compose.ui.graphics.d dVar, int i11) {
        this.f19081p.e().h(j10, j11, B(this, d1Var, f10, 4.0f, i10, y3.f17237a.b(), k3Var, f11, dVar, i11, 0, ConstantsKt.MINIMUM_BLOCK_SIZE, null));
    }

    @Override // t1.g
    public void x0(long j10, long j11, long j12, float f10, h hVar, androidx.compose.ui.graphics.d dVar, int i10) {
        int i11 = (int) (j11 >> 32);
        int i12 = (int) (j11 & 4294967295L);
        this.f19081p.e().u(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat(i11) + Float.intBitsToFloat((int) (j12 >> 32)), Float.intBitsToFloat(i12) + Float.intBitsToFloat((int) (j12 & 4294967295L)), h(this, j10, hVar, f10, dVar, i10, 0, 32, null));
    }
}
