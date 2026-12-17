package androidx.compose.ui.platform;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j4 {
    private static final boolean a(q1.i iVar) {
        return Float.intBitsToFloat((int) (iVar.h() >> 32)) + Float.intBitsToFloat((int) (iVar.i() >> 32)) <= iVar.j() && Float.intBitsToFloat((int) (iVar.b() >> 32)) + Float.intBitsToFloat((int) (iVar.c() >> 32)) <= iVar.j() && Float.intBitsToFloat((int) (iVar.h() & 4294967295L)) + Float.intBitsToFloat((int) (iVar.b() & 4294967295L)) <= iVar.d() && Float.intBitsToFloat((int) (iVar.i() & 4294967295L)) + Float.intBitsToFloat((int) (4294967295L & iVar.c())) <= iVar.d();
    }

    public static final boolean b(r1.e3 e3Var, float f10, float f11, r1.j3 j3Var, r1.j3 j3Var2) {
        if (e3Var instanceof r1.e3.b) {
            return e(((r1.e3.b) e3Var).b(), f10, f11);
        }
        if (e3Var instanceof r1.e3.c) {
            return f((r1.e3.c) e3Var, f10, f11, j3Var, j3Var2);
        }
        if (e3Var instanceof r1.e3.a) {
            return d(((r1.e3.a) e3Var).b(), f10, f11, j3Var, j3Var2);
        }
        throw new y8.t();
    }

    public static /* synthetic */ boolean c(r1.e3 e3Var, float f10, float f11, r1.j3 j3Var, r1.j3 j3Var2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            j3Var = null;
        }
        if ((i10 & 16) != 0) {
            j3Var2 = null;
        }
        return b(e3Var, f10, f11, j3Var, j3Var2);
    }

    private static final boolean d(r1.j3 j3Var, float f10, float f11, r1.j3 j3Var2, r1.j3 j3Var3) {
        q1.g gVar = new q1.g(f10 - 0.005f, f11 - 0.005f, f10 + 0.005f, f11 + 0.005f);
        if (j3Var2 == null) {
            j3Var2 = r1.u0.a();
        }
        r1.i3.b(j3Var2, gVar, null, 2, null);
        if (j3Var3 == null) {
            j3Var3 = r1.u0.a();
        }
        j3Var3.m(j3Var, j3Var2, r1.n3.f17176a.b());
        boolean zIsEmpty = j3Var3.isEmpty();
        j3Var3.reset();
        j3Var2.reset();
        return !zIsEmpty;
    }

    private static final boolean e(q1.g gVar, float f10, float f11) {
        return gVar.h() <= f10 && f10 < gVar.i() && gVar.k() <= f11 && f11 < gVar.e();
    }

    private static final boolean f(r1.e3.c cVar, float f10, float f11, r1.j3 j3Var, r1.j3 j3Var2) {
        q1.i iVarB = cVar.b();
        if (f10 < iVarB.e() || f10 >= iVarB.f() || f11 < iVarB.g() || f11 >= iVarB.a()) {
            return false;
        }
        if (!a(iVarB)) {
            r1.j3 j3VarA = j3Var2 == null ? r1.u0.a() : j3Var2;
            r1.i3.c(j3VarA, iVarB, null, 2, null);
            return d(j3VarA, f10, f11, j3Var, j3Var2);
        }
        float fE = iVarB.e() + Float.intBitsToFloat((int) (iVarB.h() >> 32));
        float fG = iVarB.g() + Float.intBitsToFloat((int) (iVarB.h() & 4294967295L));
        float f12 = iVarB.f() - Float.intBitsToFloat((int) (iVarB.i() >> 32));
        float fG2 = iVarB.g() + Float.intBitsToFloat((int) (iVarB.i() & 4294967295L));
        float f13 = iVarB.f() - Float.intBitsToFloat((int) (iVarB.c() >> 32));
        float fA = iVarB.a() - Float.intBitsToFloat((int) (iVarB.c() & 4294967295L));
        float fA2 = iVarB.a() - Float.intBitsToFloat((int) (4294967295L & iVarB.b()));
        float fE2 = iVarB.e() + Float.intBitsToFloat((int) (iVarB.b() >> 32));
        if (f10 < fE && f11 < fG) {
            return g(f10, f11, iVarB.h(), fE, fG);
        }
        if (f10 < fE2 && f11 > fA2) {
            return g(f10, f11, iVarB.b(), fE2, fA2);
        }
        if (f10 > f12 && f11 < fG2) {
            return g(f10, f11, iVarB.i(), f12, fG2);
        }
        if (f10 <= f13 || f11 <= fA) {
            return true;
        }
        return g(f10, f11, iVarB.c(), f13, fA);
    }

    private static final boolean g(float f10, float f11, long j10, float f12, float f13) {
        float f14 = f10 - f12;
        float f15 = f11 - f13;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        return ((f14 * f14) / (fIntBitsToFloat * fIntBitsToFloat)) + ((f15 * f15) / (fIntBitsToFloat2 * fIntBitsToFloat2)) <= 1.0f;
    }
}
