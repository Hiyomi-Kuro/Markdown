package fa;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class t extends c {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ca.e f10467r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final sb.e f10468s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(ca.e eVar) {
        super(da.h.f9348e.b());
        if (eVar == null) {
            M(0);
        }
        this.f10467r = eVar;
        this.f10468s = new sb.e(eVar, null);
    }

    private static /* synthetic */ void M(int i10) {
        String str = (i10 == 1 || i10 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 2) ? 2 : 3];
        if (i10 == 1 || i10 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else if (i10 != 3) {
            objArr[0] = "descriptor";
        } else {
            objArr[0] = "newOwner";
        }
        if (i10 == 1) {
            objArr[1] = "getValue";
        } else if (i10 != 2) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazyClassReceiverParameterDescriptor";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "copy";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // ca.m
    public ca.m b() {
        ca.e eVar = this.f10467r;
        if (eVar == null) {
            M(2);
        }
        return eVar;
    }

    @Override // ca.b1
    public sb.g getValue() {
        sb.e eVar = this.f10468s;
        if (eVar == null) {
            M(1);
        }
        return eVar;
    }

    @Override // fa.m
    public String toString() {
        return "class " + this.f10467r.getName() + "::this";
    }


    public java.util.List v0() { return java.util.Collections.emptyList(); }


    public Object T(ca.a.InterfaceC0120a ignored) { return null; }
}
