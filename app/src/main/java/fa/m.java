package fa;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class m extends da.b implements ca.m {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final gb.f f10408q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(da.h hVar, gb.f fVar) {
        super(hVar);
        if (hVar == null) {
            M(0);
        }
        if (fVar == null) {
            M(1);
        }
        this.f10408q = fVar;
    }

    private static /* synthetic */ void M(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "name";
                break;
            case 2:
            case 3:
            case 5:
            case 6:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
                break;
            case 4:
                objArr[0] = "descriptor";
                break;
            default:
                objArr[0] = "annotations";
                break;
        }
        if (i10 == 2) {
            objArr[1] = "getName";
        } else if (i10 == 3) {
            objArr[1] = "getOriginal";
        } else if (i10 == 5 || i10 == 6) {
            objArr[1] = "toString";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorImpl";
        }
        if (i10 != 2 && i10 != 3) {
            if (i10 == 4) {
                objArr[2] = "toString";
            } else if (i10 != 5 && i10 != 6) {
                objArr[2] = "<init>";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 5 && i10 != 6) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static String h0(ca.m mVar) {
        if (mVar == null) {
            M(4);
        }
        try {
            String str = jb.n.f12997k.M(mVar) + "[" + mVar.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(mVar)) + "]";
            if (str == null) {
                M(5);
            }
            return str;
        } catch (Throwable unused) {
            String str2 = mVar.getClass().getSimpleName() + " " + mVar.getName();
            if (str2 == null) {
                M(6);
            }
            return str2;
        }
    }

    public ca.m a() {
        return this;
    }

    @Override // ca.j0
    public gb.f getName() {
        gb.f fVar = this.f10408q;
        if (fVar == null) {
            M(2);
        }
        return fVar;
    }

    public String toString() {
        return h0(this);
    }
}
