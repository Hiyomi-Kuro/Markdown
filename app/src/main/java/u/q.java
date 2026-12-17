package u;

import r1.a3;
import r1.e3;
import r1.i3;
import r1.j3;
import r1.n3;
import r1.v3;
import r1.w3;
import r1.y2;
import r1.z2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class q extends j2.n implements j2.f2 {
    private final boolean F;
    private final boolean G;
    private h H;
    private float I;
    private r1.d1 J;
    private v3 K;
    private final o1.c L;

    public /* synthetic */ q(float f10, r1.d1 d1Var, v3 v3Var, m9.k kVar) {
        this(f10, d1Var, v3Var);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:41:0x015d  */
    private final o1.h p2(o1.d dVar, final r1.d1 d1Var, final e3.a aVar, boolean z10, float f10) {
        if (z10) {
            return dVar.o(new o(aVar, d1Var));
        }

        int i10;
        androidx.compose.ui.graphics.d dVarB;
        if (d1Var instanceof w3) {
            i10 = z2.f17241b.a();
            dVarB = androidx.compose.ui.graphics.d.a.b(
                    androidx.compose.ui.graphics.d.f2452b,
                    r1.o1.k(((w3) d1Var).b(), 1.0f, 0.0f, 0.0f, 0.0f, 14, null),
                    0, 2, null);
        } else {
            i10 = z2.f17241b.b();
            dVarB = null;
        }

        q1.g bounds = aVar.b().getBounds();
        if (this.H == null) {
            this.H = new h(null, null, null, null, 15, null);
        }
        h hVar = this.H;
        m9.t.b(hVar);
        j3 j3VarG = hVar.g();
        j3VarG.reset();
        i3.b(j3VarG, bounds, null, 2, null);
        j3VarG.m(j3VarG, aVar.b(), n3.f17176a.a());

        m9.o0 o0Var = new m9.o0();
        final long jC2 = f3.t.c(
                ((((long) ((int) Math.ceil(bounds.e() - bounds.k()))) & 4294967295L)
                        | (((long) ((int) Math.ceil(bounds.i() - bounds.h()))) << 32)));
        y2 y2Var2 = h.c(hVar);
        r1.g1 g1Var2 = h.a(hVar);
        z2 z2Var = y2Var2 != null ? z2.f(y2Var2.d()) : null;
        boolean z11 = z2Var != null && z2.i(z2Var.l(), z2.f17241b.b());
        if (!z11) {
            z11 = z2.h(i10, y2Var2 != null ? z2.f(y2Var2.d()) : null);
        }

        y2 y2Var;
        r1.g1 g1Var;
        long currentSize = dVar.c();
        if (y2Var2 != null && g1Var2 != null
                && Float.intBitsToFloat((int) (currentSize >> 32)) <= y2Var2.c()
                && Float.intBitsToFloat((int) (currentSize & 4294967295L)) <= y2Var2.a()
                && z11) {
            y2Var = y2Var2;
            g1Var = g1Var2;
        } else {
            y2Var = a3.b((int) (jC2 >> 32), (int) (jC2 & 4294967295L), i10, false, null, 24, null);
            h.f(hVar, y2Var);
            g1Var = r1.i1.a(y2Var);
            h.d(hVar, g1Var);
        }

        t1.a aVar3 = h.b(hVar);
        if (aVar3 == null) {
            aVar3 = new t1.a();
            h.e(hVar, aVar3);
        }

        long jC3 = f3.u.c(jC2);
        f3.v layoutDirection = dVar.getLayoutDirection();
        t1.a.C0348a previousState = aVar3.H();
        f3.e previousDrawContext = previousState.a();
        f3.v previousLayoutDirection = previousState.b();
        r1.g1 previousCanvas = previousState.c();
        long previousSize = previousState.d();

        t1.a.C0348a drawState = aVar3.H();
        drawState.j(dVar);
        drawState.k(layoutDirection);
        drawState.i(g1Var);
        drawState.l(jC3);
        g1Var.i();

        long jA = r1.o1.f17182b.a();
        androidx.compose.ui.graphics.c.a paint = androidx.compose.ui.graphics.c.f2426a;
        t1.f.k(aVar3, jA, 0L, jC3, 0.0f, null, null, paint.a(), 58, null);
        float translateX = -bounds.h();
        float translateY = -bounds.k();
        aVar3.U0().f().d(translateX, translateY);
        try {
            t1.f.i(aVar3, aVar.b(), d1Var, 0.0f,
                    new t1.m(f10 * 2, 0.0f, 0, 0, null, 30, null), null, 0, 52, null);

            float f15 = 1;
            float scaleX = (Float.intBitsToFloat((int) (aVar3.c() >> 32)) + f15)
                    / Float.intBitsToFloat((int) (aVar3.c() >> 32));
            float scaleY = (Float.intBitsToFloat((int) (aVar3.c() & 4294967295L)) + f15)
                    / Float.intBitsToFloat((int) (aVar3.c() & 4294967295L));
            long jH1 = aVar3.h1();
            t1.d dVarU0 = aVar3.U0();
            long oldCanvasSize = dVarU0.c();
            dVarU0.i().i();
            try {
                dVarU0.f().e(scaleX, scaleY, jH1);
                t1.f.i(aVar3, j3VarG, d1Var, 0.0f, null, null, paint.a(), 28, null);
            } finally {
                dVarU0.i().q();
                dVarU0.g(oldCanvasSize);
            }
        } catch (Throwable th) {
            aVar3.U0().f().d(-translateX, -translateY);
            throw th;
        }
        aVar3.U0().f().d(-translateX, -translateY);
        g1Var.q();

        t1.a.C0348a restoredState = aVar3.H();
        restoredState.j(previousDrawContext);
        restoredState.k(previousLayoutDirection);
        restoredState.i(previousCanvas);
        restoredState.l(previousSize);
        y2Var.b();
        o0Var.f14422p = y2Var;
        return dVar.o(new p(bounds, o0Var, jC2, dVarB));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 q2(e3.a aVar, r1.d1 d1Var, t1.c cVar) {
        cVar.u1();
        t1.f.i(cVar, aVar.b(), d1Var, 0.0f, null, null, 0, 60, null);
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 r2(q1.g gVar, m9.o0 o0Var, long j10, androidx.compose.ui.graphics.d dVar, t1.c cVar) {
        cVar.u1();
        float fH = gVar.h();
        float fK = gVar.k();
        cVar.U0().f().d(fH, fK);
        try {
            t1.f.f(cVar, (y2) o0Var.f14422p, 0L, j10, 0L, 0L, 0.0f, null, dVar, 0, 0, 890, null);
            return y8.n0.f23721a;
        } finally {
            cVar.U0().f().d(-fH, -fK);
        }
    }

    private final o1.h s2(o1.d dVar, final r1.d1 d1Var, e3.c cVar, final long j10, final long j11, final boolean z10, final float f10) {
        if (q1.j.e(cVar.b())) {
            final long jH = cVar.b().h();
            final float f11 = f10 / 2;
            final t1.m mVar = new t1.m(f10, 0.0f, 0, 0, null, 30, null);
            return dVar.o(new m(z10, d1Var, jH, f11, f10, j10, j11, mVar));
        }
        if (this.H == null) {
            this.H = new h(null, null, null, null, 15, null);
        }
        h hVar = this.H;
        m9.t.b(hVar);
        final j3 j3VarJ = k.j(hVar.g(), cVar.b(), f10, z10);
        return dVar.o(new n(j3VarJ, d1Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 t2(boolean z10, r1.d1 d1Var, long j10, float f10, float f11, long j11, long j12, t1.m mVar, t1.c cVar) {
        cVar.u1();
        if (z10) {
            t1.f.l(cVar, d1Var, 0L, 0L, j10, 0.0f, null, null, 0, 246, null);
        } else if (Float.intBitsToFloat((int) (j10 >> 32)) < f10) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (cVar.c() >> 32)) - f11;
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (cVar.c() & 4294967295L)) - f11;
            int iA = r1.n1.f17173a.a();
            t1.d dVarU0 = cVar.U0();
            long jC = dVarU0.c();
            dVarU0.i().i();
            try {
                dVarU0.f().c(f11, f11, fIntBitsToFloat, fIntBitsToFloat2, iA);
                t1.f.l(cVar, d1Var, 0L, 0L, j10, 0.0f, null, null, 0, 246, null);
            } finally {
                dVarU0.i().q();
                dVarU0.g(jC);
            }
        } else {
            t1.f.l(cVar, d1Var, j11, j12, k.o(j10, f10), 0.0f, mVar, null, 0, 208, null);
        }
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 u2(j3 j3Var, r1.d1 d1Var, t1.c cVar) {
        cVar.u1();
        t1.f.i(cVar, j3Var, d1Var, 0.0f, null, null, 0, 60, null);
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o1.h v2(q qVar, o1.d dVar) {
        if (dVar.R0(qVar.I) < 0.0f || q1.k.h(dVar.c()) <= 0.0f) {
            return k.k(dVar);
        }
        float f10 = 2;
        float fMin = Math.min(f3.i.o(qVar.I, f3.i.f9992q.a()) ? 1.0f : (float) Math.ceil(dVar.R0(qVar.I)), (float) Math.ceil(q1.k.h(dVar.c()) / f10));
        float f11 = fMin / f10;
        long jE = q1.e.e((((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (((long) Float.floatToRawIntBits(f11)) << 32));
        long jD = q1.k.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.c() & 4294967295L)) - fMin)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar.c() >> 32)) - fMin)) << 32));
        boolean z10 = f10 * fMin > q1.k.h(dVar.c());
        e3 e3VarA = qVar.K.a(dVar.c(), dVar.getLayoutDirection(), dVar);
        if (e3VarA instanceof e3.a) {
            return qVar.p2(dVar, qVar.J, (e3.a) e3VarA, z10, fMin);
        }
        if (e3VarA instanceof e3.c) {
            return qVar.s2(dVar, qVar.J, (e3.c) e3VarA, jE, jD, z10, fMin);
        }
        if (e3VarA instanceof e3.b) {
            return k.m(dVar, qVar.J, jE, jD, z10, fMin);
        }
        throw new y8.t();
    }

    @Override // k1.n.c
    public boolean G1() {
        return this.F;
    }

    @Override // j2.f2
    public boolean L() {
        return this.G;
    }

    @Override // j2.f2
    public void f0(q2.b0 b0Var) {
    }

    @Override // j2.f2
    public /* synthetic */ boolean s1() {
        return j2.e2.b(this);
    }

    @Override // j2.f2
    public /* synthetic */ boolean t0() {
        return j2.e2.a(this);
    }

    public final void v1(v3 v3Var) {
        if (m9.t.a(this.K, v3Var)) {
            return;
        }
        this.K = v3Var;
        this.L.Y();
    }

    public final void w2(r1.d1 d1Var) {
        if (m9.t.a(this.J, d1Var)) {
            return;
        }
        this.J = d1Var;
        this.L.Y();
    }

    public final void x2(float f10) {
        if (f3.i.o(this.I, f10)) {
            return;
        }
        this.I = f10;
        this.L.Y();
    }

    /* Public synthetic accessors recovered from Lu/q.smali for lambda classes Lu/l; through Lu/p;. */
    public static y8.n0 k2(boolean z10, r1.d1 d1Var, long j10, float f10, float f11, long j11, long j12, t1.m mVar, t1.c cVar) {
        return t2(z10, d1Var, j10, f10, f11, j11, j12, mVar, cVar);
    }

    public static y8.n0 l2(e3.a aVar, r1.d1 d1Var, t1.c cVar) {
        return q2(aVar, d1Var, cVar);
    }

    public static o1.h m2(q qVar, o1.d dVar) {
        return v2(qVar, dVar);
    }

    public static y8.n0 n2(j3 j3Var, r1.d1 d1Var, t1.c cVar) {
        return u2(j3Var, d1Var, cVar);
    }

    public static y8.n0 o2(q1.g gVar, m9.o0 o0Var, long j10, androidx.compose.ui.graphics.d dVar, t1.c cVar) {
        return r2(gVar, o0Var, j10, dVar, cVar);
    }

    private q(float f10, r1.d1 d1Var, v3 v3Var) {
        this.F = false;
        this.G = false;
        this.I = f10;
        this.J = d1Var;
        this.K = v3Var;
        this.L = (o1.c) e2(androidx.compose.ui.draw.b.a(new l(this)));
    }
}
