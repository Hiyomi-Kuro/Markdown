package t2;

import r1.t3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_u2_2a5bd0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final __NativeAlias_u2_2a5bd0 f19281a = new __NativeAlias_u2_2a5bd0();

    private __NativeAlias_u2_2a5bd0() {
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:54:? A[SYNTHETIC] */
    public final void a(r1.g1 g1Var, s2 s2Var) {
        r1.g1 g1Var2;
        Throwable th;
        r1.g1 g1Var3;
        float f10;
        boolean z10 = s2Var.i() && !e3.w.g(s2Var.l().f(), e3.w.f9661a.e());
        if (z10) {
            float fB = (int) (s2Var.B() >> 32);
            q1.g gVarB = q1.h.b(q1.e.f16606b.c(), q1.k.d((((long) Float.floatToRawIntBits((int) (s2Var.B() & 4294967295L))) & 4294967295L) | (((long) Float.floatToRawIntBits(fB)) << 32)));
            g1Var.i();
            g1Var2 = null;
            r1.f1.d(g1Var, gVarB, 0, 2, null);
        }
        i2 i2VarY = s2Var.l().i().y();
        e3.k kVarS = i2VarY.s();
        if (kVarS == null) {
            kVarS = e3.k.f9625b.c();
        }
        e3.k kVar = kVarS;
        t3 t3VarR = i2VarY.r();
        if (t3VarR == null) {
            t3VarR = t3.f17214d.a();
        }
        t3 t3Var = t3VarR;
        t1.h hVarH = i2VarY.h();
        if (hVarH == null) {
            hVarH = t1.l.f19099a;
        }
        t1.h hVar = hVarH;
        try {
            r1.d1 decoration = i2VarY.f();
            if (decoration != null) {
                float alpha = i2VarY.t() != e3.q.b.f9642b ? i2VarY.t().f() : 1.0f;
                s2Var.w().L(g1Var, decoration, alpha, t3Var, kVar, hVar, t1.g.f19094m.a());
            } else {
                long value = i2VarY.t() != e3.q.b.f9642b
                        ? i2VarY.t().a() : r1.o1.f17182b.a();
                s2Var.w().J(g1Var, value, t3Var, kVar, hVar, t1.g.f19094m.a());
            }
        } finally {
            if (z10) {
                g1Var.q();
            }
        }
    }
}
