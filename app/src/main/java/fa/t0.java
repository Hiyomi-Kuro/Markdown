package fa;

import ca.g1;
import ca.j1;
import ca.l1;
import java.util.ArrayList;
import java.util.List;
import yb.m2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class t0 extends h {
    private final List A;
    private boolean B;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final l9.l f10469z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private t0(ca.m mVar, da.h hVar, boolean z10, m2 m2Var, gb.f fVar, int i10, g1 g1Var, l9.l lVar, j1 j1Var, xb.n nVar) {
        super(nVar, mVar, hVar, fVar, m2Var, z10, i10, g1Var, j1Var);
        if (mVar == null) {
            M(19);
        }
        if (hVar == null) {
            M(20);
        }
        if (m2Var == null) {
            M(21);
        }
        if (fVar == null) {
            M(22);
        }
        if (g1Var == null) {
            M(23);
        }
        if (j1Var == null) {
            M(24);
        }
        if (nVar == null) {
            M(25);
        }
        this.A = new ArrayList(1);
        this.B = false;
        this.f10469z = lVar;
    }

    private static /* synthetic */ void M(int i10) {
        String str = (i10 == 5 || i10 == 28) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 5 || i10 == 28) ? 2 : 3];
        switch (i10) {
            case 1:
            case 7:
            case 13:
            case 20:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 14:
            case 21:
                objArr[0] = "variance";
                break;
            case 3:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case 15:
            case 22:
                objArr[0] = "name";
                break;
            case 4:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 18:
            case 25:
                objArr[0] = "storageManager";
                break;
            case 5:
            case 28:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                break;
            case 6:
            case 12:
            case 19:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case 16:
            case 23:
                objArr[0] = "source";
                break;
            case 17:
                objArr[0] = "supertypeLoopsResolver";
                break;
            case 24:
                objArr[0] = "supertypeLoopsChecker";
                break;
            case 26:
                objArr[0] = "bound";
                break;
            case 27:
                objArr[0] = "type";
                break;
        }
        if (i10 == 5) {
            objArr[1] = "createWithDefaultBound";
        } else if (i10 != 28) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
        } else {
            objArr[1] = "resolveUpperBounds";
        }
        switch (i10) {
            case 5:
            case 28:
                break;
            case 6:
            case 7:
            case 8:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createForFurtherModification";
                break;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
                objArr[2] = "<init>";
                break;
            case 26:
                objArr[2] = "addUpperBound";
                break;
            case 27:
                objArr[2] = "reportSupertypeLoopError";
                break;
            default:
                objArr[2] = "createWithDefaultBound";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 5 && i10 != 28) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    private void T0() {
        if (this.B) {
            return;
        }
        throw new IllegalStateException("Type parameter descriptor is not initialized: " + a1());
    }

    private void U0() {
        if (this.B) {
            throw new IllegalStateException("Type parameter descriptor is already initialized: " + a1());
        }
    }

    public static t0 V0(ca.m mVar, da.h hVar, boolean z10, m2 m2Var, gb.f fVar, int i10, g1 g1Var, l9.l lVar, j1 j1Var, xb.n nVar) {
        if (mVar == null) {
            M(12);
        }
        if (hVar == null) {
            M(13);
        }
        if (m2Var == null) {
            M(14);
        }
        if (fVar == null) {
            M(15);
        }
        if (g1Var == null) {
            M(16);
        }
        if (j1Var == null) {
            M(17);
        }
        if (nVar == null) {
            M(18);
        }
        return new t0(mVar, hVar, z10, m2Var, fVar, i10, g1Var, lVar, j1Var, nVar);
    }

    public static t0 W0(ca.m mVar, da.h hVar, boolean z10, m2 m2Var, gb.f fVar, int i10, g1 g1Var, xb.n nVar) {
        if (mVar == null) {
            M(6);
        }
        if (hVar == null) {
            M(7);
        }
        if (m2Var == null) {
            M(8);
        }
        if (fVar == null) {
            M(9);
        }
        if (g1Var == null) {
            M(10);
        }
        if (nVar == null) {
            M(11);
        }
        return V0(mVar, hVar, z10, m2Var, fVar, i10, g1Var, null, j1.a.f7166a, nVar);
    }

    public static l1 X0(ca.m mVar, da.h hVar, boolean z10, m2 m2Var, gb.f fVar, int i10, xb.n nVar) {
        if (mVar == null) {
            M(0);
        }
        if (hVar == null) {
            M(1);
        }
        if (m2Var == null) {
            M(2);
        }
        if (fVar == null) {
            M(3);
        }
        if (nVar == null) {
            M(4);
        }
        t0 t0VarW0 = W0(mVar, hVar, z10, m2Var, fVar, i10, g1.f7161a, nVar);
        t0VarW0.S0(ob.e.m(mVar).z());
        t0VarW0.b1();
        return t0VarW0;
    }

    private void Y0(yb.r0 r0Var) {
        if (yb.v0.a(r0Var)) {
            return;
        }
        this.A.add(r0Var);
    }

    private String a1() {
        return getName() + " declared in " + kb.i.m(b());
    }

    @Override // fa.h
    protected void Q0(yb.r0 r0Var) {
        if (r0Var == null) {
            M(27);
        }
        l9.l lVar = this.f10469z;
        if (lVar == null) {
            return;
        }
        lVar.m(r0Var);
    }

    @Override // fa.h
    protected List R0() {
        T0();
        List list = this.A;
        if (list == null) {
            M(28);
        }
        return list;
    }

    public void S0(yb.r0 r0Var) {
        if (r0Var == null) {
            M(26);
        }
        U0();
        Y0(r0Var);
    }

    public boolean Z0() {
        return this.B;
    }

    public void b1() {
        U0();
        this.B = true;
    }
}
