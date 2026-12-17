package fa;

import ca.b1;
import ca.f1;
import ca.g1;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class o0 extends s implements f1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected o0(ca.m mVar, f1 f1Var, da.h hVar, gb.f fVar, ca.b.a aVar, g1 g1Var) {
        super(mVar, f1Var, hVar, fVar, aVar, g1Var);
        if (mVar == null) {
            M(0);
        }
        if (hVar == null) {
            M(1);
        }
        if (fVar == null) {
            M(2);
        }
        if (aVar == null) {
            M(3);
        }
        if (g1Var == null) {
            M(4);
        }
    }

    private static /* synthetic */ void M(int i10) {
        String str = (i10 == 13 || i10 == 18 || i10 == 23 || i10 == 24 || i10 == 29 || i10 == 30) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 13 || i10 == 18 || i10 == 23 || i10 == 24 || i10 == 29 || i10 == 30) ? 2 : 3];
        switch (i10) {
            case 1:
            case 6:
            case 27:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = "name";
                break;
            case 3:
            case 8:
            case 26:
                objArr[0] = "kind";
                break;
            case 4:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case 28:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case 15:
            case 20:
                objArr[0] = "typeParameters";
                break;
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 16:
            case 21:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
            case 17:
            case 22:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30 /* 30 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
                break;
            case 14:
            case 19:
                objArr[0] = "contextReceiverParameters";
                break;
            case 25:
                objArr[0] = "newOwner";
                break;
        }
        if (i10 == 13 || i10 == 18 || i10 == 23) {
            objArr[1] = "initialize";
        } else if (i10 == 24) {
            objArr[1] = "getOriginal";
        } else if (i10 == 29) {
            objArr[1] = "copy";
        } else if (i10 != 30) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
        } else {
            objArr[1] = "newCopyBuilder";
        }
        switch (i10) {
            case 5:
            case 6:
            case 7:
            case 8:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                objArr[2] = "create";
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 23:
            case 24:
            case 29:
            case 30 /* 30 */:
                break;
            case 25:
            case 26:
            case 27:
            case 28:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 13 && i10 != 18 && i10 != 23 && i10 != 24 && i10 != 29 && i10 != 30) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static o0 r1(ca.m mVar, da.h hVar, gb.f fVar, ca.b.a aVar, g1 g1Var) {
        if (mVar == null) {
            M(5);
        }
        if (hVar == null) {
            M(6);
        }
        if (fVar == null) {
            M(7);
        }
        if (aVar == null) {
            M(8);
        }
        if (g1Var == null) {
            M(9);
        }
        return new o0(mVar, null, hVar, fVar, aVar, g1Var);
    }

    @Override // fa.s
    protected s R0(ca.m mVar, ca.z zVar, ca.b.a aVar, gb.f fVar, da.h hVar, g1 g1Var) {
        if (mVar == null) {
            M(25);
        }
        if (aVar == null) {
            M(26);
        }
        if (hVar == null) {
            M(27);
        }
        if (g1Var == null) {
            M(28);
        }
        f1 f1Var = (f1) zVar;
        if (fVar == null) {
            fVar = getName();
        }
        return new o0(mVar, f1Var, hVar, fVar, aVar, g1Var);
    }

    @Override // ca.b
    /* JADX INFO: renamed from: q1 */
    public f1 B(ca.m mVar, ca.e0 e0Var, ca.u uVar, ca.b.a aVar, boolean z10) {
        f1 f1Var = (f1) super.Q0(mVar, e0Var, uVar, aVar, z10);
        if (f1Var == null) {
            M(29);
        }
        return f1Var;
    }

    @Override // fa.s, fa.n, fa.m, ca.m
    /* JADX INFO: renamed from: s1, reason: merged with bridge method [inline-methods] */
    public f1 a() {
        f1 f1Var = (f1) super.a();
        if (f1Var == null) {
            M(24);
        }
        return f1Var;
    }

    @Override // fa.s
    /* JADX INFO: renamed from: t1, reason: merged with bridge method [inline-methods] */
    public o0 X0(b1 b1Var, b1 b1Var2, List list, List list2, List list3, yb.r0 r0Var, ca.e0 e0Var, ca.u uVar) {
        if (list == null) {
            M(14);
        }
        if (list2 == null) {
            M(15);
        }
        if (list3 == null) {
            M(16);
        }
        if (uVar == null) {
            M(17);
        }
        o0 o0VarU1 = u1(b1Var, b1Var2, list, list2, list3, r0Var, e0Var, uVar, null);
        if (o0VarU1 == null) {
            M(18);
        }
        return o0VarU1;
    }

    public o0 u1(b1 b1Var, b1 b1Var2, List list, List list2, List list3, yb.r0 r0Var, ca.e0 e0Var, ca.u uVar, Map map) {
        if (list == null) {
            M(19);
        }
        if (list2 == null) {
            M(20);
        }
        if (list3 == null) {
            M(21);
        }
        if (uVar == null) {
            M(22);
        }
        super.X0(b1Var, b1Var2, list, list2, list3, r0Var, e0Var, uVar);
        if (map != null && !map.isEmpty()) {
            this.S = new LinkedHashMap(map);
        }
        return this;
    }

    @Override // fa.s, ca.z, ca.f1
    public ca.z.a y() {
        ca.z.a aVarY = super.y();
        if (aVarY == null) {
            M(30);
        }
        return aVarY;
    }
}
