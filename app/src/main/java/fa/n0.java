package fa;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class n0 extends c {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ca.m f10411r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private sb.g f10412s;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n0(ca.m mVar, sb.g gVar, da.h hVar) {
        this(mVar, gVar, hVar, gb.h.f10940i);
        if (mVar == null) {
            M(0);
        }
        if (gVar == null) {
            M(1);
        }
        if (hVar == null) {
            M(2);
        }
    }

    private static /* synthetic */ void M(int i10) {
        String str = (i10 == 7 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 7 || i10 == 8) ? 2 : 3];
        switch (i10) {
            case 1:
            case 4:
                objArr[0] = "value";
                break;
            case 2:
            case 5:
                objArr[0] = "annotations";
                break;
            case 3:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 6:
                objArr[0] = "name";
                break;
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                break;
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                objArr[0] = "newOwner";
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                objArr[0] = "outType";
                break;
        }
        if (i10 == 7) {
            objArr[1] = "getValue";
        } else if (i10 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
        } else {
            objArr[1] = "getContainingDeclaration";
        }
        switch (i10) {
            case 7:
            case 8:
                break;
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                objArr[2] = "copy";
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                objArr[2] = "setOutType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 7 && i10 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // ca.m
    public ca.m b() {
        ca.m mVar = this.f10411r;
        if (mVar == null) {
            M(8);
        }
        return mVar;
    }

    @Override // ca.b1
    public sb.g getValue() {
        sb.g gVar = this.f10412s;
        if (gVar == null) {
            M(7);
        }
        return gVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(ca.m mVar, sb.g gVar, da.h hVar, gb.f fVar) {
        super(hVar, fVar);
        if (mVar == null) {
            M(3);
        }
        if (gVar == null) {
            M(4);
        }
        if (hVar == null) {
            M(5);
        }
        if (fVar == null) {
            M(6);
        }
        this.f10411r = mVar;
        this.f10412s = gVar;
    }


    public java.util.List v0() { return java.util.Collections.emptyList(); }


    public Object T(ca.a.InterfaceC0120a ignored) { return null; }
}
