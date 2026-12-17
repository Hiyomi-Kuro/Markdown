package sa;

import ca.g1;
import ca.m;
import ca.z;
import fa.i;
import java.util.List;
import y8.v;
import yb.r0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class b extends i implements a {
    private Boolean U;
    private Boolean V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected b(ca.e eVar, b bVar, da.h hVar, boolean z10, ca.b.a aVar, g1 g1Var) {
        super(eVar, bVar, hVar, z10, aVar, g1Var);
        if (eVar == null) {
            M(0);
        }
        if (hVar == null) {
            M(1);
        }
        if (aVar == null) {
            M(2);
        }
        if (g1Var == null) {
            M(3);
        }
        this.U = null;
        this.V = null;
    }

    private static /* synthetic */ void M(int i10) {
        String str = (i10 == 11 || i10 == 18) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 11 || i10 == 18) ? 2 : 3];
        switch (i10) {
            case 1:
            case 5:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case 15:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 13:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                objArr[0] = "source";
                break;
            case 4:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 7:
            case 12:
                objArr[0] = "newOwner";
                break;
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                break;
            case 14:
                objArr[0] = "sourceElement";
                break;
            case 16:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 17:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i10 == 11) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i10 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "createJavaConstructor";
                break;
            case 7:
            case 8:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                objArr[2] = "createSubstitutedCopy";
                break;
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 18:
                break;
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[2] = "createDescriptor";
                break;
            case 16:
            case 17:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 11 && i10 != 18) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static b z1(ca.e eVar, da.h hVar, boolean z10, g1 g1Var) {
        if (eVar == null) {
            M(4);
        }
        if (hVar == null) {
            M(5);
        }
        if (g1Var == null) {
            M(6);
        }
        return new b(eVar, null, hVar, z10, ca.b.a.DECLARATION, g1Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // fa.i
    /* JADX INFO: renamed from: A1, reason: merged with bridge method [inline-methods] */
    public b R0(m mVar, z zVar, ca.b.a aVar, gb.f fVar, da.h hVar, g1 g1Var) {
        if (mVar == null) {
            M(7);
        }
        if (aVar == null) {
            M(8);
        }
        if (hVar == null) {
            M(9);
        }
        if (g1Var == null) {
            M(10);
        }
        if (aVar == ca.b.a.DECLARATION || aVar == ca.b.a.SYNTHESIZED) {
            b bVarY1 = y1((ca.e) mVar, (b) zVar, aVar, g1Var, hVar);
            bVarY1.e1(W0());
            bVarY1.f1(L());
            return bVarY1;
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + mVar + "\nkind: " + aVar);
    }

    @Override // sa.a
    /* JADX INFO: renamed from: B1, reason: merged with bridge method [inline-methods] */
    public b o0(r0 r0Var, List list, r0 r0Var2, v vVar) {
        if (list == null) {
            M(16);
        }
        if (r0Var2 == null) {
            M(17);
        }
        b bVarR0 = R0(b(), null, k(), null, getAnnotations(), n());
        bVarR0.X0(r0Var == null ? null : kb.h.i(bVarR0, r0Var, da.h.f9348e.b()), i0(), u.l(), getTypeParameters(), h.a(list, l(), bVarR0), r0Var2, q(), h());
        if (vVar != null) {
            bVarR0.a1((ca.a.InterfaceC0120a) vVar.c(), vVar.d());
        }
        return bVarR0;
    }

    @Override // fa.s, ca.a
    public boolean L() {
        return this.V.booleanValue();
    }

    @Override // fa.s
    public boolean W0() {
        return this.U.booleanValue();
    }

    @Override // fa.s
    public void e1(boolean z10) {
        this.U = Boolean.valueOf(z10);
    }

    @Override // fa.s
    public void f1(boolean z10) {
        this.V = Boolean.valueOf(z10);
    }

    protected b y1(ca.e eVar, b bVar, ca.b.a aVar, g1 g1Var, da.h hVar) {
        if (eVar == null) {
            M(12);
        }
        if (aVar == null) {
            M(13);
        }
        if (g1Var == null) {
            M(14);
        }
        if (hVar == null) {
            M(15);
        }
        return new b(eVar, bVar, hVar, this.T, aVar, g1Var);
    }
}
