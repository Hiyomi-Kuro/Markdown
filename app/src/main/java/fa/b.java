package fa;

import ca.g1;
import ca.j1;
import yb.m2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(xb.n nVar, ca.m mVar, da.h hVar, gb.f fVar, m2 m2Var, boolean z10, int i10, g1 g1Var, j1 j1Var) {
        super(nVar, mVar, hVar, fVar, m2Var, z10, i10, g1Var, j1Var);
        if (nVar == null) {
            M(0);
        }
        if (mVar == null) {
            M(1);
        }
        if (hVar == null) {
            M(2);
        }
        if (fVar == null) {
            M(3);
        }
        if (m2Var == null) {
            M(4);
        }
        if (g1Var == null) {
            M(5);
        }
        if (j1Var == null) {
            M(6);
        }
    }

    private static /* synthetic */ void M(int i10) {
        Object[] objArr = new Object[3];
        switch (i10) {
            case 1:
                objArr[0] = "containingDeclaration";
                break;
            case 2:
                objArr[0] = "annotations";
                break;
            case 3:
                objArr[0] = "name";
                break;
            case 4:
                objArr[0] = "variance";
                break;
            case 5:
                objArr[0] = "source";
                break;
            case 6:
                objArr[0] = "supertypeLoopChecker";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractLazyTypeParameterDescriptor";
        objArr[2] = "<init>";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // fa.m
    public String toString() {
        String str = "";
        String str2 = K() ? "reified " : "";
        if (t() != m2.INVARIANT) {
            str = t() + " ";
        }
        return String.format("%s%s%s", str2, str, getName());
    }
}
