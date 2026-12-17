package fa;

import ca.g1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j extends a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ca.m f10377u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final g1 f10378v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final boolean f10379w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected j(xb.n nVar, ca.m mVar, gb.f fVar, g1 g1Var, boolean z10) {
        super(nVar, fVar);
        if (nVar == null) {
            G0(0);
        }
        if (mVar == null) {
            G0(1);
        }
        if (fVar == null) {
            G0(2);
        }
        if (g1Var == null) {
            G0(3);
        }
        this.f10377u = mVar;
        this.f10378v = g1Var;
        this.f10379w = z10;
    }

    private static /* synthetic */ void G0(int i10) {
        String str = (i10 == 4 || i10 == 5) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 4 || i10 == 5) ? 2 : 3];
        if (i10 == 1) {
            objArr[0] = "containingDeclaration";
        } else if (i10 == 2) {
            objArr[0] = "name";
        } else if (i10 == 3) {
            objArr[0] = "source";
        } else if (i10 == 4 || i10 == 5) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[0] = "storageManager";
        }
        if (i10 == 4) {
            objArr[1] = "getContainingDeclaration";
        } else if (i10 != 5) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorBase";
        } else {
            objArr[1] = "getSource";
        }
        if (i10 != 4 && i10 != 5) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 5) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public boolean D() {
        return this.f10379w;
    }

    @Override // ca.e, ca.n, ca.m
    public ca.m b() {
        ca.m mVar = this.f10377u;
        if (mVar == null) {
            G0(4);
        }
        return mVar;
    }

    @Override // ca.p
    public g1 n() {
        g1 g1Var = this.f10378v;
        if (g1Var == null) {
            G0(5);
        }
        return g1Var;
    }
}
