package fa;

import ca.a1;
import ca.g1;
import ca.s1;
import ca.y0;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import yb.c1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class m0 extends j0 implements a1 {
    private s1 B;
    private final a1 C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(y0 y0Var, da.h hVar, ca.e0 e0Var, ca.u uVar, boolean z10, boolean z11, boolean z12, ca.b.a aVar, a1 a1Var, g1 g1Var) {
        super(e0Var, uVar, y0Var, hVar, gb.f.o("<set-" + y0Var.getName() + ">"), z10, z11, z12, aVar, g1Var);
        if (y0Var == null) {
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
        if (aVar == null) {
            M(4);
        }
        if (g1Var == null) {
            M(5);
        }
        this.C = a1Var != null ? a1Var : this;
    }

    private static /* synthetic */ void M(int i10) {
        String str;
        int i11;
        switch (i10) {
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 12:
            case 13:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 12:
            case 13:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "modality";
                break;
            case 3:
                objArr[0] = "visibility";
                break;
            case 4:
                objArr[0] = "kind";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "parameter";
                break;
            case 7:
                objArr[0] = "setterDescriptor";
                break;
            case 8:
                objArr[0] = "type";
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 12:
            case 13:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        switch (i10) {
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                objArr[1] = "getValueParameters";
                break;
            case 12:
                objArr[1] = "getReturnType";
                break;
            case 13:
                objArr[1] = "getOriginal";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertySetterDescriptorImpl";
                break;
        }
        switch (i10) {
            case 6:
                objArr[2] = "initialize";
                break;
            case 7:
            case 8:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                objArr[2] = "createSetterParameter";
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 12:
            case 13:
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 12:
            case 13:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static u0 U0(a1 a1Var, yb.r0 r0Var, da.h hVar) {
        if (a1Var == null) {
            M(7);
        }
        if (r0Var == null) {
            M(8);
        }
        if (hVar == null) {
            M(9);
        }
        return new u0(a1Var, null, 0, hVar, gb.h.f10947p, r0Var, false, false, false, null, g1.f7161a);
    }

    @Override // fa.n, fa.m, ca.m
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public a1 a() {
        a1 a1Var = this.C;
        if (a1Var == null) {
            M(13);
        }
        return a1Var;
    }

    public void W0(s1 s1Var) {
        if (s1Var == null) {
            M(6);
        }
        this.B = s1Var;
    }

    @Override // ca.z, ca.b, ca.a
    public Collection f() {
        Collection collectionQ0 = super.Q0(false);
        if (collectionQ0 == null) {
            M(10);
        }
        return collectionQ0;
    }

    @Override // ca.a
    public yb.r0 g() {
        c1 c1VarA0 = ob.e.m(this).a0();
        if (c1VarA0 == null) {
            M(12);
        }
        return c1VarA0;
    }

    @Override // ca.a
    public List l() {
        s1 s1Var = this.B;
        if (s1Var == null) {
            throw new IllegalStateException();
        }
        List listSingletonList = Collections.singletonList(s1Var);
        if (listSingletonList == null) {
            M(11);
        }
        return listSingletonList;
    }

    @Override // ca.m
    public Object s0(ca.o oVar, Object obj) {
        try { return oVar.l(this, obj); } catch (java.io.IOException failure) { throw m0.<RuntimeException>nativeRethrow(failure); }
    }


    public ca.z.a y() { return null; }


    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException nativeRethrow(Throwable failure) throws E {
        throw (E) failure;
    }
}
