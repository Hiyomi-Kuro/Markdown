package androidx.compose.foundation;

import j2.e2;
import j2.f2;
import j2.m1;
import j2.__NativeAlias_n1_bf2635;
import j2.u;
import j2.v;
import j2.w;
import k1.n;
import m9.t;
import q2.b0;
import r1.d1;
import r1.e3;
import r1.__NativeAlias_f3_5573e3;
import r1.o1;
import r1.q3;
import r1.v3;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class c extends n.c implements v, m1, f2 {
    private long D;
    private d1 E;
    private float F;
    private v3 G;
    private final boolean H;
    private final boolean I;
    private long J;
    private f3.v K;
    private e3 L;
    private v3 M;
    private e3 N;

    public /* synthetic */ c(long j10, d1 d1Var, float f10, v3 v3Var, m9.k kVar) {
        this(j10, d1Var, f10, v3Var);
    }

    private final void f2(t1.c cVar) {
        t1.c cVar2;
        e3 e3VarH2 = h2(cVar);
        if (o1.m(this.D, o1.f17182b.e())) {
            cVar2 = cVar;
        } else {
            cVar2 = cVar;
            __NativeAlias_f3_5573e3.d(cVar2, e3VarH2, this.D, 0.0f, null, null, 0, 60, null);
        }
        d1 d1Var = this.E;
        if (d1Var != null) {
            __NativeAlias_f3_5573e3.b(cVar2, e3VarH2, d1Var, this.F, null, null, 0, 56, null);
        }
    }

    private final void g2(t1.c cVar) {
        if (!o1.m(this.D, o1.f17182b.e())) {
            t1.f.k(cVar, this.D, 0L, 0L, 0.0f, null, null, 0, 126, null);
        }
        d1 d1Var = this.E;
        if (d1Var != null) {
            t1.f.j(cVar, d1Var, 0L, 0L, this.F, null, null, 0, 118, null);
        }
    }

    private final e3 h2(final t1.c cVar) {
        e3 e3Var;
        if (q1.k.f(cVar.c(), this.J) && cVar.getLayoutDirection() == this.K && t.a(this.M, this.G)) {
            e3Var = this.L;
            t.b(e3Var);
        } else {
            __NativeAlias_n1_bf2635.a(this, new l9.a() { // from class: androidx.compose.foundation.b
                @Override // l9.a
                public final Object b() {
                    return c.i2(c.this, cVar);
                }
            });
            e3Var = this.N;
            this.N = null;
        }
        this.L = e3Var;
        this.J = cVar.c();
        this.K = cVar.getLayoutDirection();
        this.M = this.G;
        t.b(e3Var);
        return e3Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 i2(c cVar, t1.c cVar2) {
        cVar.N = cVar.G.a(cVar2.c(), cVar2.getLayoutDirection(), cVar2);
        return n0.f23721a;
    }

    @Override // k1.n.c
    public boolean G1() {
        return this.H;
    }

    @Override // j2.f2
    public boolean L() {
        return this.I;
    }

    @Override // j2.m1
    public void Y0() {
        this.J = q1.k.f16627b.a();
        this.K = null;
        this.L = null;
        this.M = null;
        w.a(this);
    }

    public final void e(float f10) {
        this.F = f10;
    }

    @Override // j2.f2
    public void f0(b0 b0Var) {
    }

    @Override // j2.v
    public void h(t1.c cVar) {
        if (this.G == q3.a()) {
            g2(cVar);
        } else {
            f2(cVar);
        }
        cVar.u1();
    }

    public final void j2(d1 d1Var) {
        this.E = d1Var;
    }

    public final void k2(long j10) {
        this.D = j10;
    }

    @Override // j2.f2
    public /* synthetic */ boolean s1() {
        return e2.b(this);
    }

    @Override // j2.f2
    public /* synthetic */ boolean t0() {
        return e2.a(this);
    }

    public final void v1(v3 v3Var) {
        this.G = v3Var;
    }

    @Override // j2.v
    public /* synthetic */ void w0() {
        u.a(this);
    }

    private c(long j10, d1 d1Var, float f10, v3 v3Var) {
        this.H = false;
        this.I = false;
        this.D = j10;
        this.E = d1Var;
        this.F = f10;
        this.G = v3Var;
        this.J = q1.k.f16627b.a();
    }
}
