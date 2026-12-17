package sa;

import ca.a1;
import ca.e0;
import ca.g1;
import ca.j;
import ca.m;
import ca.u;
import ca.y0;
import fa.k0;
import fa.l0;
import fa.m0;
import java.util.List;
import y8.v;
import ya.s1;
import yb.r0;
import z9.i;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class f extends k0 implements a {
    private final boolean R;
    private final v S;
    private r0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected f(m mVar, da.h hVar, e0 e0Var, u uVar, boolean z10, gb.f fVar, g1 g1Var, y0 y0Var, ca.b.a aVar, boolean z11, v vVar) {
        super(mVar, y0Var, hVar, e0Var, uVar, z10, fVar, aVar, g1Var, false, false, false, false, false, false);
        if (mVar == null) {
            M(0);
        }
        if (hVar == null) {
            M(1);
        }
        if (e0Var == null) {
            M(2);
        }
        if (uVar == null) {
            M(3);
        }
        if (fVar == null) {
            M(4);
        }
        if (g1Var == null) {
            M(5);
        }
        if (aVar == null) {
            M(6);
        }
        this.T = null;
        this.R = z11;
        this.S = vVar;
    }

    private static /* synthetic */ void M(int i10) {
        String str = i10 != 21 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 21 ? 3 : 2];
        switch (i10) {
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                objArr[0] = "modality";
                break;
            case 3:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                objArr[0] = "visibility";
                break;
            case 4:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                objArr[0] = "name";
                break;
            case 5:
            case 12:
            case 18:
                objArr[0] = "source";
                break;
            case 6:
            case 16:
                objArr[0] = "kind";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 13:
                objArr[0] = "newOwner";
                break;
            case 14:
                objArr[0] = "newModality";
                break;
            case 15:
                objArr[0] = "newVisibility";
                break;
            case 17:
                objArr[0] = "newName";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                break;
            case 22:
                objArr[0] = "inType";
                break;
        }
        if (i10 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i10) {
            case 7:
            case 8:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 12:
                objArr[2] = "create";
                break;
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            case 21:
                break;
            case 22:
                objArr[2] = "setInType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 == 21) {
            throw new IllegalStateException(str2);
        }
    }

    public static f l1(m mVar, da.h hVar, e0 e0Var, u uVar, boolean z10, gb.f fVar, g1 g1Var, boolean z11) {
        if (mVar == null) {
            M(7);
        }
        if (hVar == null) {
            M(8);
        }
        if (e0Var == null) {
            M(9);
        }
        if (uVar == null) {
            M(10);
        }
        if (fVar == null) {
            M(11);
        }
        if (g1Var == null) {
            M(12);
        }
        return new f(mVar, hVar, e0Var, uVar, z10, fVar, g1Var, null, ca.b.a.DECLARATION, z11, null);
    }

    @Override // fa.k0, ca.t1
    public boolean F() {
        r0 type = getType();
        if (this.R && j.a(type)) {
            return !s1.i(type) || i.w0(type);
        }
        return false;
    }

    @Override // fa.w0, ca.a
    public boolean L() {
        return false;
    }

    @Override // fa.k0, ca.a
    public Object T(ca.a.InterfaceC0120a interfaceC0120a) {
        v vVar = this.S;
        if (vVar == null || !((ca.a.InterfaceC0120a) vVar.c()).equals(interfaceC0120a)) {
            return null;
        }
        return this.S.d();
    }

    @Override // fa.k0
    protected k0 V0(m mVar, e0 e0Var, u uVar, y0 y0Var, ca.b.a aVar, gb.f fVar, g1 g1Var) {
        if (mVar == null) {
            M(13);
        }
        if (e0Var == null) {
            M(14);
        }
        if (uVar == null) {
            M(15);
        }
        if (aVar == null) {
            M(16);
        }
        if (fVar == null) {
            M(17);
        }
        if (g1Var == null) {
            M(18);
        }
        return new f(mVar, getAnnotations(), e0Var, uVar, l0(), fVar, g1Var, y0Var, aVar, this.R, this.S);
    }

    @Override // fa.k0
    public void f1(r0 r0Var) {
        if (r0Var == null) {
            M(22);
        }
        this.T = r0Var;
    }

    @Override // sa.a
    public sa.a o0(r0 r0Var, List list, r0 r0Var2, v vVar) {
        l0 l0Var;
        m0 m0Var;
        if (list == null) {
            M(19);
        }
        if (r0Var2 == null) {
            M(20);
        }
        y0 y0VarA = a() == this ? null : a();
        f fVar = new f(b(), getAnnotations(), q(), h(), l0(), getName(), n(), y0VarA, k(), this.R, vVar);
        l0 l0VarD = d();
        if (l0VarD != null) {
            l0 l0Var2 = new l0(fVar, l0VarD.getAnnotations(), l0VarD.q(), l0VarD.h(), l0VarD.Y(), l0VarD.D(), l0VarD.m(), k(), y0VarA == null ? null : y0VarA.d(), l0VarD.n());
            l0Var2.S0(l0VarD.g0());
            l0Var2.V0(r0Var2);
            l0Var = l0Var2;
        } else {
            l0Var = null;
        }
        a1 a1VarJ = j();
        if (a1VarJ != null) {
            m0Var = new m0(fVar, a1VarJ.getAnnotations(), a1VarJ.q(), a1VarJ.h(), a1VarJ.Y(), a1VarJ.D(), a1VarJ.m(), k(), y0VarA == null ? null : y0VarA.j(), a1VarJ.n());
            m0Var.S0(m0Var.g0());
            m0Var.W0((ca.s1) a1VarJ.l().get(0));
        } else {
            m0Var = null;
        }
        fVar.b1(l0Var, m0Var, t0(), p0());
        fVar.g1(c1());
        l9.a aVar = this.f10489w;
        if (aVar != null) {
            fVar.Q0(this.f10488v, aVar);
        }
        fVar.D0(f());
        fVar.h1(r0Var2, getTypeParameters(), i0(), r0Var != null ? kb.h.i(this, r0Var, da.h.f9348e.b()) : null, z8.u.l());
        return fVar;
    }
}
