package h2;

import j2.__NativeAlias_h1_bf2635;
import j2.__NativeAlias_x0_bf2635;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_z_bf1c36 implements q {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final __NativeAlias_x0_bf2635 f11543p;

    public __NativeAlias_z_bf1c36(__NativeAlias_x0_bf2635 x0Var) {
        this.f11543p = x0Var;
    }

    private final long c() {
        __NativeAlias_x0_bf2635 x0VarA = a0.a(this.f11543p);
        q qVarT = x0VarA.t();
        q1.e.a aVar = q1.e.f16606b;
        return q1.e.p(K(qVarT, aVar.c()), b().K(x0VarA.R1(), aVar.c()));
    }

    @Override // h2.q
    public long J(long j10) {
        return b().J(q1.e.q(j10, c()));
    }

    @Override // h2.q
    public long K(q qVar, long j10) {
        return M(qVar, j10, true);
    }

    @Override // h2.q
    public long M(q qVar, long j10, boolean z10) {
        if (!(qVar instanceof __NativeAlias_z_bf1c36)) {
            __NativeAlias_x0_bf2635 x0VarA = a0.a(this.f11543p);
            long jM = M(x0VarA.S1(), j10, z10);
            long jY1 = x0VarA.y1();
            float fG = f3.p.g(jY1);
            long jP = q1.e.p(jM, q1.e.e((4294967295L & ((long) Float.floatToRawIntBits(f3.p.h(jY1)))) | (Float.floatToRawIntBits(fG) << 32)));
            q qVarT2 = x0VarA.R1().t2();
            if (qVarT2 == null) {
                qVarT2 = x0VarA.R1().t();
            }
            return q1.e.q(jP, qVarT2.M(qVar, q1.e.f16606b.c(), z10));
        }
        __NativeAlias_x0_bf2635 x0Var = ((__NativeAlias_z_bf1c36) qVar).f11543p;
        x0Var.R1().M2();
        __NativeAlias_x0_bf2635 x0VarR2 = b().h2(x0Var.R1()).r2();
        if (x0VarR2 != null) {
            long j11 = f3.p.j(f3.p.k(x0Var.W1(x0VarR2, !z10), f3.q.c(j10)), this.f11543p.W1(x0VarR2, !z10));
            return q1.e.e((((long) Float.floatToRawIntBits(f3.p.g(j11))) << 32) | (((long) Float.floatToRawIntBits(f3.p.h(j11))) & 4294967295L));
        }
        __NativeAlias_x0_bf2635 x0VarA2 = a0.a(x0Var);
        long jK = f3.p.k(f3.p.k(x0Var.W1(x0VarA2, !z10), x0VarA2.y1()), f3.q.c(j10));
        __NativeAlias_x0_bf2635 x0VarA3 = a0.a(this.f11543p);
        long j12 = f3.p.j(jK, f3.p.k(this.f11543p.W1(x0VarA3, !z10), x0VarA3.y1()));
        float fG2 = f3.p.g(j12);
        long jE = q1.e.e((((long) Float.floatToRawIntBits(f3.p.h(j12))) & 4294967295L) | (Float.floatToRawIntBits(fG2) << 32));
        __NativeAlias_h1_bf2635 h1VarY2 = x0VarA3.R1().y2();
        m9.t.b(h1VarY2);
        __NativeAlias_h1_bf2635 h1VarY3 = x0VarA2.R1().y2();
        m9.t.b(h1VarY3);
        return h1VarY2.M(h1VarY3, jE, z10);
    }

    @Override // h2.q
    public void P(float[] fArr) {
        b().P(fArr);
    }

    @Override // h2.q
    public long W(long j10) {
        return q1.e.q(b().W(j10), c());
    }

    @Override // h2.q
    public q1.g X(q qVar, boolean z10) {
        return b().X(qVar, z10);
    }

    @Override // h2.q
    public long a() {
        __NativeAlias_x0_bf2635 x0Var = this.f11543p;
        return f3.t.c((((long) x0Var.E0()) << 32) | (((long) x0Var.w0()) & 4294967295L));
    }

    public final __NativeAlias_h1_bf2635 b() {
        return this.f11543p.R1();
    }

    @Override // h2.q
    public q b0() {
        __NativeAlias_x0_bf2635 x0VarR2;
        if (!f()) {
            g2.a.b("LayoutCoordinate operations are only valid when isAttached is true");
        }
        __NativeAlias_h1_bf2635 h1VarY2 = b().q1().v0().y2();
        if (h1VarY2 == null || (x0VarR2 = h1VarY2.r2()) == null) {
            return null;
        }
        return x0VarR2.t();
    }

    @Override // h2.q
    public boolean f() {
        return b().f();
    }

    @Override // h2.q
    public void g0(q qVar, float[] fArr) {
        b().g0(qVar, fArr);
    }

    @Override // h2.q
    public long h0(long j10) {
        return b().h0(q1.e.q(j10, c()));
    }

    @Override // h2.q
    public long o(long j10) {
        return b().o(q1.e.q(j10, c()));
    }

    @Override // h2.q
    public long y(long j10) {
        return q1.e.q(b().y(j10), c());
    }
}
