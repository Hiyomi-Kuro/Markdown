package fa;

import ca.b1;
import ca.g1;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import yb.f2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class i extends s implements ca.d {
    protected final boolean T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected i(ca.e eVar, ca.l lVar, da.h hVar, boolean z10, ca.b.a aVar, g1 g1Var) {
        super(eVar, lVar, hVar, gb.h.f10941j, aVar, g1Var);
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
        this.T = z10;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001a  */
    /* JADX WARN: Code duplicated, block: B:7:0x000e  */
    private static /* synthetic */ void M(int i10) {
        String str;
        int i11;
        if (i10 != 21 && i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 21 && i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    i11 = 2;
                    break;
                default:
                    i11 = 3;
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 5:
            case 8:
            case 25:
                objArr[0] = "annotations";
                break;
            case 2:
            case 24:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case 26:
                objArr[0] = "source";
                break;
            case 4:
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case 13:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 14:
                objArr[0] = "visibility";
                break;
            case 12:
                objArr[0] = "typeParameterDescriptors";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                break;
            case 20:
                objArr[0] = "originalSubstitutor";
                break;
            case 22:
                objArr[0] = "overriddenDescriptors";
                break;
            case 23:
                objArr[0] = "newOwner";
                break;
        }
        if (i10 == 21) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                    objArr[1] = "calculateContextReceiverParameters";
                    break;
                case 17:
                    objArr[1] = "getContainingDeclaration";
                    break;
                case 18:
                    objArr[1] = "getConstructedClass";
                    break;
                case 19:
                    objArr[1] = "getOriginal";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                    break;
            }
        } else {
            objArr[1] = "copy";
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "create";
                break;
            case 7:
            case 8:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                objArr[2] = "createSynthesized";
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 12:
            case 13:
            case 14:
                objArr[2] = "initialize";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            case 27:
                break;
            case 20:
                objArr[2] = "substitute";
                break;
            case 22:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 23:
            case 24:
            case 25:
            case 26:
                objArr[2] = "createSubstitutedCopy";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 21 && i10 != 27) {
            switch (i10) {
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    private List q1() {
        ca.e eVarB = b();
        if (eVarB.M0().isEmpty()) {
            List list = Collections.EMPTY_LIST;
            if (list == null) {
                M(16);
            }
            return list;
        }
        List listM0 = eVarB.M0();
        if (listM0 == null) {
            M(15);
        }
        return listM0;
    }

    public static i t1(ca.e eVar, da.h hVar, boolean z10, g1 g1Var) {
        if (eVar == null) {
            M(4);
        }
        if (hVar == null) {
            M(5);
        }
        if (g1Var == null) {
            M(6);
        }
        return new i(eVar, null, hVar, z10, ca.b.a.DECLARATION, g1Var);
    }

    @Override // fa.s, ca.b
    public void D0(Collection collection) {
        if (collection == null) {
            M(22);
        }
    }

    @Override // ca.l
    public boolean G() {
        return this.T;
    }

    @Override // ca.l
    public ca.e H() {
        ca.e eVarB = b();
        if (eVarB == null) {
            M(18);
        }
        return eVarB;
    }

    @Override // fa.s, ca.z, ca.b, ca.a
    public Collection f() {
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            M(21);
        }
        return set;
    }

    public b1 r1() {
        ca.e eVarB = b();
        if (!eVarB.P()) {
            return null;
        }
        ca.m mVarB = eVarB.b();
        if (mVarB instanceof ca.e) {
            return ((ca.e) mVarB).P0();
        }
        return null;
    }

    private static <T extends Throwable> RuntimeException rethrowVisitorIOException(Throwable failure) throws T {
        throw (T) failure;
    }

    @Override // fa.s, ca.m
    public Object s0(ca.o oVar, Object obj) {
        try {
            return oVar.f(this, obj);
        } catch (java.io.IOException exception) {
            throw rethrowVisitorIOException(exception);
        }
    }

    @Override // ca.b
    /* JADX INFO: renamed from: s1, reason: merged with bridge method [inline-methods] */
    public ca.d B(ca.m mVar, ca.e0 e0Var, ca.u uVar, ca.b.a aVar, boolean z10) {
        ca.d dVar = (ca.d) super.Q0(mVar, e0Var, uVar, aVar, z10);
        if (dVar == null) {
            M(27);
        }
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // fa.s
    /* JADX INFO: renamed from: u1, reason: merged with bridge method [inline-methods] */
    public i R0(ca.m mVar, ca.z zVar, ca.b.a aVar, gb.f fVar, da.h hVar, g1 g1Var) {
        if (mVar == null) {
            M(23);
        }
        if (aVar == null) {
            M(24);
        }
        if (hVar == null) {
            M(25);
        }
        if (g1Var == null) {
            M(26);
        }
        ca.b.a aVar2 = ca.b.a.DECLARATION;
        if (aVar == aVar2 || aVar == ca.b.a.SYNTHESIZED) {
            return new i((ca.e) mVar, this, hVar, this.T, aVar2, g1Var);
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + mVar + "\nkind: " + aVar);
    }

    @Override // fa.n, ca.m
    /* JADX INFO: renamed from: v1, reason: merged with bridge method [inline-methods] */
    public ca.e b() {
        ca.e eVar = (ca.e) super.b();
        if (eVar == null) {
            M(17);
        }
        return eVar;
    }

    public i w1(List list, ca.u uVar) {
        if (list == null) {
            M(13);
        }
        if (uVar == null) {
            M(14);
        }
        x1(list, uVar, b().z());
        return this;
    }

    public i x1(List list, ca.u uVar, List list2) {
        if (list == null) {
            M(10);
        }
        if (uVar == null) {
            M(11);
        }
        if (list2 == null) {
            M(12);
        }
        super.X0(null, r1(), q1(), list2, list, null, ca.e0.FINAL, uVar);
        return this;
    }

    @Override // fa.s, ca.z, ca.i1
    public ca.d c(f2 f2Var) {
        if (f2Var == null) {
            M(20);
        }
        return (ca.d) super.c(f2Var);
    }

    @Override // fa.s, fa.n, fa.m, ca.m
    public ca.d a() {
        ca.d dVar = (ca.d) super.a();
        if (dVar == null) {
            M(19);
        }
        return dVar;
    }
}
