package fa;

import ca.g1;
import ca.y0;
import ca.z0;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class l0 extends j0 implements z0 {
    private yb.r0 B;
    private final z0 C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(y0 y0Var, da.h hVar, ca.e0 e0Var, ca.u uVar, boolean z10, boolean z11, boolean z12, ca.b.a aVar, z0 z0Var, g1 g1Var) {
        super(e0Var, uVar, y0Var, hVar, gb.f.o("<get-" + y0Var.getName() + ">"), z10, z11, z12, aVar, g1Var);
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
        this.C = z0Var != null ? z0Var : this;
    }

    private static /* synthetic */ void M(int i10) {
        String str = (i10 == 6 || i10 == 7 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 6 || i10 == 7 || i10 == 8) ? 2 : 3];
        switch (i10) {
            case 1:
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
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
                break;
            default:
                objArr[0] = "correspondingProperty";
                break;
        }
        if (i10 == 6) {
            objArr[1] = "getOverriddenDescriptors";
        } else if (i10 == 7) {
            objArr[1] = "getValueParameters";
        } else if (i10 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyGetterDescriptorImpl";
        } else {
            objArr[1] = "getOriginal";
        }
        if (i10 != 6 && i10 != 7 && i10 != 8) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 6 && i10 != 7 && i10 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // fa.n, fa.m, ca.m
    /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
    public z0 a() {
        z0 z0Var = this.C;
        if (z0Var == null) {
            M(8);
        }
        return z0Var;
    }

    public void V0(yb.r0 r0Var) {
        if (r0Var == null) {
            r0Var = H0().getType();
        }
        this.B = r0Var;
    }

    @Override // ca.z, ca.b, ca.a
    public Collection f() {
        Collection collectionQ0 = super.Q0(true);
        if (collectionQ0 == null) {
            M(6);
        }
        return collectionQ0;
    }

    @Override // ca.a
    public yb.r0 g() {
        return this.B;
    }

    @Override // ca.a
    public List l() {
        List list = Collections.EMPTY_LIST;
        if (list == null) {
            M(7);
        }
        return list;
    }

    @Override // ca.m
    public Object s0(ca.o oVar, Object obj) {
        try { return oVar.c(this, obj); } catch (java.io.IOException failure) { throw l0.<RuntimeException>nativeRethrow(failure); }
    }


    public ca.z.a y() { return null; }


    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException nativeRethrow(Throwable failure) throws E {
        throw (E) failure;
    }
}
