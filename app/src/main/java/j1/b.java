package j1;

import java.util.List;
import m9.m0;
import x0.a0;
import x0.i4;
import x0.j4;
import x0.m4;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final List a(i4 i4Var) {
        if (i4Var.i() || i4Var.x() == 0) {
            return z8.u.l();
        }
        __NativeAlias_u_679212 uVar = new __NativeAlias_u_679212(i4Var);
        int iU = i4Var.u();
        Object objValueOf = Integer.valueOf(i4Var.y());
        while (iU >= 0) {
            uVar.f(i4Var.z().H(iU), objValueOf);
            objValueOf = i4Var.a(iU);
            iU = i4Var.Q(iU);
        }
        return uVar.i();
    }

    public static final List b(m4 m4Var, Object obj, int i10, Integer num) {
        int iC0;
        if (m4Var.Y() || m4Var.b0() == 0) {
            return z8.u.l();
        }
        y yVar = new y(m4Var);
        if (num != null) {
            iC0 = num.intValue();
        } else {
            iC0 = m4Var.a0() < 0 ? m4Var.C0(i10) : m4Var.a0();
        }
        if (obj == null) {
            obj = Integer.valueOf(m4Var.i0(i10));
        }
        while (i10 >= 0) {
            yVar.f(m4Var.b1(i10), obj);
            obj = m4Var.B(i10);
            if (iC0 >= 0) {
                int i11 = iC0;
                iC0 = m4Var.C0(iC0);
                i10 = i11;
            } else {
                i10 = iC0;
            }
        }
        return yVar.i();
    }

    public static /* synthetic */ List c(m4 m4Var, Object obj, int i10, Integer num, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            obj = null;
        }
        if ((i11 & 2) != 0) {
            i10 = m4Var.Z();
        }
        if ((i11 & 4) != 0) {
            num = null;
        }
        return b(m4Var, obj, i10, num);
    }

    public static final q d(j4 j4Var, l9.l lVar) {
        i4 i4VarD = j4Var.D();
        try {
            m0 m0Var = new m0();
            while (m0Var.f14420p < j4Var.w()) {
                if (i4VarD.K(m0Var.f14420p) && ((Boolean) lVar.m(i4VarD.M(m0Var.f14420p))).booleanValue()) {
                    q qVar = new q(m0Var.f14420p, null);
                    i4VarD.d();
                    return qVar;
                }
                int iV = i4VarD.V(m0Var.f14420p);
                for (int i10 = 0; i10 < iV; i10++) {
                    if (((Boolean) lVar.m(i4VarD.C(m0Var.f14420p, i10))).booleanValue()) {
                        q qVar2 = new q(m0Var.f14420p, Integer.valueOf(i10));
                        i4VarD.d();
                        return qVar2;
                    }
                }
                m0Var.f14420p++;
            }
            n0 n0Var = n0.f23721a;
            i4VarD.d();
            return null;
        } catch (Throwable th) {
            i4VarD.d();
            throw th;
        }
    }

    public static final Integer e(j4 j4Var, a0 a0Var) {
        i4 i4VarD = j4Var.D();
        try {
            return f(i4VarD, a0Var, 0, i4VarD.x());
        } finally {
            i4VarD.d();
        }
    }

    private static final Integer f(i4 i4Var, a0 a0Var, int i10, int i11) {
        Integer numF;
        while (true) {
            if (i10 >= i11) {
                return null;
            }
            int iF = i4Var.F(i10) + i10;
            if (i4Var.G(i10) && i4Var.D(i10) == 206 && m9.t.a(i4Var.E(i10), x0.y.H())) {
                Object objC = i4Var.C(i10, 0);
                x0.u.a aVar = objC instanceof x0.u.a ? (x0.u.a) objC : null;
                if (aVar != null && m9.t.a(aVar.a(), a0Var)) {
                    return Integer.valueOf(i10);
                }
            }
            if (i4Var.e(i10) && (numF = f(i4Var, a0Var, i10 + 1, iF)) != null) {
                return Integer.valueOf(numF.intValue());
            }
            i10 = iF;
        }
    }

    public static final List g(i4 i4Var, int i10, Object obj) {
        __NativeAlias_u_679212 uVar = new __NativeAlias_u_679212(i4Var);
        i10 = i4Var.Q(i10);
        x0.b bVarA = i4Var.a(i10);
        while (i10 >= 0) {
            uVar.f(i4Var.z().H(i10), obj);
            if (i10 >= 0) {
                x0.b bVar = bVarA;
                bVarA = i4Var.a(i10);
                i10 = i4Var.Q(i10);
                obj = bVar;
            } else {
                obj = bVarA;
            }
        }
        return uVar.i();
    }
}
