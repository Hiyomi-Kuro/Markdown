package j2;

import g2.__NativeProbeChecks;

import r1.j3;
import r1.k3;
import r1.y2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class p0 implements t1.g, t1.c {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final t1.a f12558p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private v f12559q;

    public p0(t1.a aVar) {
        this.f12558p = aVar;
    }

    @Override // f3.e
    public float A0(int i10) {
        return this.f12558p.A0(i10);
    }

    @Override // f3.e
    public float C0(float f10) {
        return this.f12558p.C0(f10);
    }

    @Override // t1.g
    public void F0(r1.d1 d1Var, long j10, long j11, float f10, t1.h hVar, androidx.compose.ui.graphics.d dVar, int i10) {
        this.f12558p.F0(d1Var, j10, j11, f10, hVar, dVar, i10);
    }

    @Override // t1.g
    public void K0(j3 j3Var, long j10, float f10, t1.h hVar, androidx.compose.ui.graphics.d dVar, int i10) {
        this.f12558p.K0(j3Var, j10, f10, hVar, dVar, i10);
    }

    @Override // f3.n
    public float L0() {
        return this.f12558p.L0();
    }

    @Override // t1.g
    public void N0(long j10, float f10, long j11, float f11, t1.h hVar, androidx.compose.ui.graphics.d dVar, int i10) {
        this.f12558p.N0(j10, f10, j11, f11, hVar, dVar, i10);
    }

    @Override // f3.e
    public float R0(float f10) {
        return this.f12558p.R0(f10);
    }

    @Override // t1.g
    public t1.d U0() {
        return this.f12558p.U0();
    }

    @Override // f3.n
    public long Z(float f10) {
        return this.f12558p.Z(f10);
    }

    @Override // f3.e
    public long a0(long j10) {
        return this.f12558p.a0(j10);
    }

    @Override // f3.e
    public int b1(float f10) {
        return this.f12558p.b1(f10);
    }

    @Override // t1.g
    public long c() {
        return this.f12558p.c();
    }

    @Override // t1.g
    public void e1(r1.d1 d1Var, long j10, long j11, long j12, float f10, t1.h hVar, androidx.compose.ui.graphics.d dVar, int i10) {
        this.f12558p.e1(d1Var, j10, j11, j12, f10, hVar, dVar, i10);
    }

    public final void f(r1.g1 g1Var, long j10, __NativeAlias_h1_bf2635 h1Var, k1.n.c cVar, u1.c cVar2) {
        int iA = __NativeAlias_j1_bf2635.a(4);
        k1.n.c cVarI = cVar;
        z0.c cVar3 = null;
        while (cVarI != null) {
            if (cVarI instanceof v) {
                h(g1Var, j10, h1Var, (v) cVarI, cVar2);
            } else if ((cVarI.D1() & iA) != 0 && (cVarI instanceof n)) {
                int i10 = 0;
                for (k1.n.c cVarF2 = ((n) cVarI).f2(); cVarF2 != null; cVarF2 = cVarF2.z1()) {
                    if ((cVarF2.D1() & iA) != 0) {
                        i10++;
                        if (i10 == 1) {
                            cVarI = cVarF2;
                        } else {
                            if (cVar3 == null) {
                                cVar3 = new z0.c(new k1.n.c[16], 0);
                            }
                            if (cVarI != null) {
                                cVar3.b(cVarI);
                                cVarI = null;
                            }
                            cVar3.b(cVarF2);
                        }
                    }
                }
                if (i10 == 1) {
                }
            }
            cVarI = l.i(cVar3);
        }
    }

    @Override // t1.g
    public void g1(y2 y2Var, long j10, float f10, t1.h hVar, androidx.compose.ui.graphics.d dVar, int i10) {
        this.f12558p.g1(y2Var, j10, f10, hVar, dVar, i10);
    }

    @Override // f3.e
    public float getDensity() {
        return this.f12558p.getDensity();
    }

    @Override // t1.g
    public f3.v getLayoutDirection() {
        return this.f12558p.getLayoutDirection();
    }

    public final void h(r1.g1 g1Var, long j10, __NativeAlias_h1_bf2635 h1Var, v vVar, u1.c cVar) {
        v vVar2 = this.f12559q;
        this.f12559q = vVar;
        t1.a aVar = this.f12558p;
        f3.v layoutDirection = h1Var.getLayoutDirection();
        f3.e density = aVar.U0().getDensity();
        f3.v layoutDirection2 = aVar.U0().getLayoutDirection();
        r1.g1 g1VarI = aVar.U0().i();
        long jC = aVar.U0().c();
        u1.c cVarH = aVar.U0().h();
        t1.d dVarU0 = aVar.U0();
        dVarU0.a(h1Var);
        dVarU0.b(layoutDirection);
        dVarU0.e(g1Var);
        dVarU0.g(j10);
        dVarU0.d(cVar);
        g1Var.i();
        try {
            vVar.h(this);
            g1Var.q();
            t1.d dVarU1 = aVar.U0();
            dVarU1.a(density);
            dVarU1.b(layoutDirection2);
            dVarU1.e(g1VarI);
            dVarU1.g(jC);
            dVarU1.d(cVarH);
            this.f12559q = vVar2;
        } catch (Throwable th) {
            g1Var.q();
            t1.d dVarU2 = aVar.U0();
            dVarU2.a(density);
            dVarU2.b(layoutDirection2);
            dVarU2.e(g1VarI);
            dVarU2.g(jC);
            dVarU2.d(cVarH);
            throw th;
        }
    }

    @Override // t1.g
    public long h1() {
        return this.f12558p.h1();
    }

    @Override // t1.g
    public void i0(long j10, long j11, long j12, long j13, t1.h hVar, float f10, androidx.compose.ui.graphics.d dVar, int i10) {
        this.f12558p.i0(j10, j11, j12, j13, hVar, f10, dVar, i10);
    }

    @Override // f3.n
    public float j0(long j10) {
        return this.f12558p.j0(j10);
    }

    @Override // f3.e
    public long k1(long j10) {
        return this.f12558p.k1(j10);
    }

    public final void o(v vVar, r1.g1 g1Var, u1.c cVar) {
        __NativeAlias_h1_bf2635 h1VarK = l.k(vVar, __NativeAlias_j1_bf2635.a(4));
        h1VarK.q1().k0().h(g1Var, f3.u.c(h1VarK.a()), h1VarK, vVar, cVar);
    }

    @Override // f3.e
    public float o1(long j10) {
        return this.f12558p.o1(j10);
    }

    @Override // t1.g
    public void p0(long j10, float f10, float f11, boolean z10, long j11, long j12, float f12, t1.h hVar, androidx.compose.ui.graphics.d dVar, int i10) {
        this.f12558p.p0(j10, f10, f11, z10, j11, j12, f12, hVar, dVar, i10);
    }

    @Override // t1.g
    public void q0(y2 y2Var, long j10, long j11, long j12, long j13, float f10, t1.h hVar, androidx.compose.ui.graphics.d dVar, int i10, int i11) {
        this.f12558p.q0(y2Var, j10, j11, j12, j13, f10, hVar, dVar, i10, i11);
    }

    @Override // t1.g
    public void t1(j3 j3Var, r1.d1 d1Var, float f10, t1.h hVar, androidx.compose.ui.graphics.d dVar, int i10) {
        this.f12558p.t1(j3Var, d1Var, f10, hVar, dVar, i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v5, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // t1.c
    public void u1() {
        r1.g1 g1VarI = U0().i();
        v vVar = this.f12559q;
        if (vVar == null) {
            __NativeProbeChecks.checkC("Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer.");
            throw new y8.k();
        }
        k1.n.c B = q0.b(vVar);
        if (B == null) {
            __NativeAlias_h1_bf2635 h1VarK = l.k(vVar, __NativeAlias_j1_bf2635.a(4));
            if (h1VarK.w2() == vVar.B()) {
                h1VarK = h1VarK.x2();
                m9.t.b(h1VarK);
            }
            h1VarK.V2(g1VarI, U0().h());
            return;
        }
        int iA = __NativeAlias_j1_bf2635.a(4);
        z0.c cVar = null;
        while (B != null) {
            if (B instanceof v) {
                o((v) B, g1VarI, U0().h());
            } else if ((B.D1() & iA) != 0 && (B instanceof n)) {
                k1.n.c cVarF2 = ((n) B).f2();
                int i10 = 0;
                B = B;
                cVar = cVar;
                while (cVarF2 != null) {
                    if ((cVarF2.D1() & iA) != 0) {
                        i10++;
                        if (i10 == 1) {
                            cVar = cVar;
                            B = cVarF2;
                        } else {
                            if (cVar == null) {
                                cVar = new z0.c(new k1.n.c[16], 0);
                            }
                            if (B != null) {
                                cVar.b(B);
                                B = null;
                            }
                            cVar.b(cVarF2);
                        }
                    }
                    cVarF2 = cVarF2.z1();
                    B = B;
                    cVar = cVar;
                }
                if (i10 == 1) {
                }
            }
            B = l.i(cVar);
        }
    }

    @Override // f3.e
    public long v0(float f10) {
        return this.f12558p.v0(f10);
    }

    @Override // t1.g
    public void w1(r1.d1 d1Var, long j10, long j11, float f10, int i10, k3 k3Var, float f11, androidx.compose.ui.graphics.d dVar, int i11) {
        this.f12558p.w1(d1Var, j10, j11, f10, i10, k3Var, f11, dVar, i11);
    }

    @Override // t1.g
    public void x0(long j10, long j11, long j12, float f10, t1.h hVar, androidx.compose.ui.graphics.d dVar, int i10) {
        this.f12558p.x0(j10, j11, j12, f10, hVar, dVar, i10);
    }

    public /* synthetic */ p0(t1.a aVar, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? new t1.a() : aVar);
    }
}
