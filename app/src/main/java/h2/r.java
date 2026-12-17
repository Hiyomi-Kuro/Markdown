package h2;

import j2.__NativeAlias_h1_bf2635;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r {
    public static final q1.g a(q qVar) {
        q1.g gVarA;
        q qVarB0 = qVar.b0();
        return (qVarB0 == null || (gVarA = p.a(qVarB0, qVar, false, 2, null)) == null) ? new q1.g(0.0f, 0.0f, (int) (qVar.a() >> 32), (int) (qVar.a() & 4294967295L)) : gVarA;
    }

    public static final q1.g b(q qVar) {
        return p.a(d(qVar), qVar, false, 2, null);
    }

    public static final q1.g c(q qVar) {
        q qVarD = d(qVar);
        float fA = (int) (qVarD.a() >> 32);
        float fA2 = (int) (qVarD.a() & 4294967295L);
        q1.g gVarA = p.a(qVarD, qVar, false, 2, null);
        float fH = gVarA.h();
        if (fH < 0.0f) {
            fH = 0.0f;
        }
        if (fH > fA) {
            fH = fA;
        }
        float fK = gVarA.k();
        if (fK < 0.0f) {
            fK = 0.0f;
        }
        if (fK > fA2) {
            fK = fA2;
        }
        float fI = gVarA.i();
        if (fI < 0.0f) {
            fI = 0.0f;
        }
        if (fI <= fA) {
            fA = fI;
        }
        float fE = gVarA.e();
        float f10 = fE >= 0.0f ? fE : 0.0f;
        if (f10 <= fA2) {
            fA2 = f10;
        }
        if (fH == fA || fK == fA2) {
            return q1.g.f16611e.a();
        }
        long J = qVarD.J(q1.e.e((((long) Float.floatToRawIntBits(fH)) << 32) | (((long) Float.floatToRawIntBits(fK)) & 4294967295L)));
        long J2 = qVarD.J(q1.e.e((((long) Float.floatToRawIntBits(fK)) & 4294967295L) | (((long) Float.floatToRawIntBits(fA)) << 32)));
        long J3 = qVarD.J(q1.e.e((((long) Float.floatToRawIntBits(fA)) << 32) | (((long) Float.floatToRawIntBits(fA2)) & 4294967295L)));
        long J4 = qVarD.J(q1.e.e((((long) Float.floatToRawIntBits(fA2)) & 4294967295L) | (((long) Float.floatToRawIntBits(fH)) << 32)));
        float fIntBitsToFloat = Float.intBitsToFloat((int) (J >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (J2 >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (J4 >> 32));
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (J3 >> 32));
        float fMin = Math.min(fIntBitsToFloat, Math.min(fIntBitsToFloat2, Math.min(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fMax = Math.max(fIntBitsToFloat, Math.max(fIntBitsToFloat2, Math.max(fIntBitsToFloat3, fIntBitsToFloat4)));
        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (J & 4294967295L));
        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (J2 & 4294967295L));
        float fIntBitsToFloat7 = Float.intBitsToFloat((int) (J4 & 4294967295L));
        float fIntBitsToFloat8 = Float.intBitsToFloat((int) (4294967295L & J3));
        return new q1.g(fMin, Math.min(fIntBitsToFloat5, Math.min(fIntBitsToFloat6, Math.min(fIntBitsToFloat7, fIntBitsToFloat8))), fMax, Math.max(fIntBitsToFloat5, Math.max(fIntBitsToFloat6, Math.max(fIntBitsToFloat7, fIntBitsToFloat8))));
    }

    public static final q d(q qVar) {
        q qVar2;
        q qVarB0 = qVar.b0();
        while (true) {
            q qVar3 = qVarB0;
            qVar2 = qVar;
            qVar = qVar3;
            if (qVar == null) {
                break;
            }
            qVarB0 = qVar.b0();
        }
        __NativeAlias_h1_bf2635 h1Var = qVar2 instanceof __NativeAlias_h1_bf2635 ? (__NativeAlias_h1_bf2635) qVar2 : null;
        if (h1Var == null) {
            return qVar2;
        }
        __NativeAlias_h1_bf2635 h1VarY2 = h1Var.y2();
        while (true) {
            __NativeAlias_h1_bf2635 h1Var2 = h1VarY2;
            __NativeAlias_h1_bf2635 h1Var3 = h1Var;
            h1Var = h1Var2;
            if (h1Var == null) {
                return h1Var3;
            }
            h1VarY2 = h1Var.y2();
        }
    }

    public static final long e(q qVar) {
        return qVar.h0(q1.e.f16606b.c());
    }

    public static final long f(q qVar) {
        return qVar.J(q1.e.f16606b.c());
    }

    public static final long g(q qVar) {
        return qVar.o(q1.e.f16606b.c());
    }
}
