package r1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class __NativeAlias_f3_5573e3 {
    public static final void a(t1.g gVar, e3 e3Var, d1 d1Var, float f10, t1.h hVar, androidx.compose.ui.graphics.d dVar, int i10) {
        if (e3Var instanceof e3.b) {
            q1.g gVarB = ((e3.b) e3Var).b();
            gVar.F0(d1Var, g(gVarB), e(gVarB), f10, hVar, dVar, i10);
            return;
        }
        if (!(e3Var instanceof e3.c)) {
            if (!(e3Var instanceof e3.a)) {
                throw new y8.t();
            }
            gVar.t1(((e3.a) e3Var).b(), d1Var, f10, hVar, dVar, i10);
            return;
        }
        e3.c cVar = (e3.c) e3Var;
        j3 j3VarC = cVar.c();
        if (j3VarC != null) {
            gVar.t1(j3VarC, d1Var, f10, hVar, dVar, i10);
            return;
        }
        q1.i iVarB = cVar.b();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (iVarB.b() >> 32));
        gVar.e1(d1Var, h(iVarB), f(iVarB), q1.a.b((((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)), f10, hVar, dVar, i10);
    }

    public static /* synthetic */ void b(t1.g gVar, e3 e3Var, d1 d1Var, float f10, t1.h hVar, androidx.compose.ui.graphics.d dVar, int i10, int i11, Object obj) {
        float f11 = (i11 & 4) != 0 ? 1.0f : f10;
        if ((i11 & 8) != 0) {
            hVar = t1.l.f19099a;
        }
        t1.h hVar2 = hVar;
        if ((i11 & 16) != 0) {
            dVar = null;
        }
        androidx.compose.ui.graphics.d dVar2 = dVar;
        if ((i11 & 32) != 0) {
            i10 = t1.g.f19094m.a();
        }
        a(gVar, e3Var, d1Var, f11, hVar2, dVar2, i10);
    }

    public static final void c(t1.g gVar, e3 e3Var, long j10, float f10, t1.h hVar, androidx.compose.ui.graphics.d dVar, int i10) {
        if (e3Var instanceof e3.b) {
            q1.g gVarB = ((e3.b) e3Var).b();
            gVar.x0(j10, g(gVarB), e(gVarB), f10, hVar, dVar, i10);
            return;
        }
        if (!(e3Var instanceof e3.c)) {
            if (!(e3Var instanceof e3.a)) {
                throw new y8.t();
            }
            gVar.K0(((e3.a) e3Var).b(), j10, f10, hVar, dVar, i10);
            return;
        }
        e3.c cVar = (e3.c) e3Var;
        j3 j3VarC = cVar.c();
        if (j3VarC != null) {
            gVar.K0(j3VarC, j10, f10, hVar, dVar, i10);
            return;
        }
        q1.i iVarB = cVar.b();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (iVarB.b() >> 32));
        gVar.i0(j10, h(iVarB), f(iVarB), q1.a.b((((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)), hVar, f10, dVar, i10);
    }

    public static /* synthetic */ void d(t1.g gVar, e3 e3Var, long j10, float f10, t1.h hVar, androidx.compose.ui.graphics.d dVar, int i10, int i11, Object obj) {
        float f11 = (i11 & 4) != 0 ? 1.0f : f10;
        if ((i11 & 8) != 0) {
            hVar = t1.l.f19099a;
        }
        t1.h hVar2 = hVar;
        if ((i11 & 16) != 0) {
            dVar = null;
        }
        c(gVar, e3Var, j10, f11, hVar2, dVar, (i11 & 32) != 0 ? t1.g.f19094m.a() : i10);
    }

    private static final long e(q1.g gVar) {
        float fI = gVar.i() - gVar.h();
        return q1.k.d((((long) Float.floatToRawIntBits(gVar.e() - gVar.k())) & 4294967295L) | (Float.floatToRawIntBits(fI) << 32));
    }

    private static final long f(q1.i iVar) {
        float fJ = iVar.j();
        float fD = iVar.d();
        return q1.k.d((((long) Float.floatToRawIntBits(fJ)) << 32) | (((long) Float.floatToRawIntBits(fD)) & 4294967295L));
    }

    private static final long g(q1.g gVar) {
        float fH = gVar.h();
        float fK = gVar.k();
        return q1.e.e((((long) Float.floatToRawIntBits(fH)) << 32) | (((long) Float.floatToRawIntBits(fK)) & 4294967295L));
    }

    private static final long h(q1.i iVar) {
        float fE = iVar.e();
        float fG = iVar.g();
        return q1.e.e((((long) Float.floatToRawIntBits(fE)) << 32) | (((long) Float.floatToRawIntBits(fG)) & 4294967295L));
    }
}
