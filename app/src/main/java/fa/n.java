package fa;

import ca.g1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n extends m implements ca.n {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ca.m f10409r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final g1 f10410s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected n(ca.m mVar, da.h hVar, gb.f fVar, g1 g1Var) {
        super(hVar, fVar);
        if (mVar == null) {
            M(0);
        }
        if (hVar == null) {
            M(1);
        }
        if (fVar == null) {
            M(2);
        }
        if (g1Var == null) {
            M(3);
        }
        this.f10409r = mVar;
        this.f10410s = g1Var;
    }

    private static /* synthetic */ void M(int i10) {
        String str = (i10 == 4 || i10 == 5 || i10 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5 || i10 == 6) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "source";
                break;
            case 4:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "getOriginal";
        } else if (i10 == 5) {
            objArr[1] = "getContainingDeclaration";
        } else if (i10 != 6) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
        } else {
            objArr[1] = "getSource";
        }
        if (i10 != 4 && i10 != 5 && i10 != 6) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5 && i10 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // fa.m, ca.m
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public ca.p a() {
        ca.p pVar = (ca.p) super.a();
        if (pVar == null) {
            M(4);
        }
        return pVar;
    }

    public ca.m b() {
        ca.m mVar = this.f10409r;
        if (mVar == null) {
            M(5);
        }
        return mVar;
    }

    public g1 n() {
        g1 g1Var = this.f10410s;
        if (g1Var == null) {
            M(6);
        }
        return g1Var;
    }
}
