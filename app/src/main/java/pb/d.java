package pb;

import d5.g;
import kotlin.text.Typography;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private gb.c f16555b;

    private d(String str) {
        if (str == null) {
            a(7);
        }
        this.f16554a = str;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0018  */
    /* JADX WARN: Code duplicated, block: B:7:0x000c  */
    private static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        if (i10 != 3 && i10 != 5) {
            switch (i10) {
                case 8:
                case g.HASACTION_FIELD_NUMBER /* 9 */:
                case g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 3 && i10 != 5) {
            switch (i10) {
                case 8:
                case g.HASACTION_FIELD_NUMBER /* 9 */:
                case g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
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
            case 2:
                objArr[0] = "classId";
                break;
            case 3:
            case 5:
            case 8:
            case g.HASACTION_FIELD_NUMBER /* 9 */:
            case g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
                break;
            case 4:
            case 6:
                objArr[0] = "fqName";
                break;
            case 7:
            default:
                objArr[0] = "internalName";
                break;
        }
        if (i10 == 3) {
            objArr[1] = "internalNameByClassId";
        } else if (i10 != 5) {
            switch (i10) {
                case 8:
                    objArr[1] = "getFqNameForClassNameWithoutDollars";
                    break;
                case g.HASACTION_FIELD_NUMBER /* 9 */:
                    objArr[1] = "getPackageFqName";
                    break;
                case g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                    objArr[1] = "getInternalName";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
                    break;
            }
        } else {
            objArr[1] = "byFqNameWithoutInnerClasses";
        }
        switch (i10) {
            case 1:
                objArr[2] = "byClassId";
                break;
            case 2:
                objArr[2] = "internalNameByClassId";
                break;
            case 3:
            case 5:
            case 8:
            case g.HASACTION_FIELD_NUMBER /* 9 */:
            case g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                break;
            case 4:
            case 6:
                objArr[2] = "byFqNameWithoutInnerClasses";
                break;
            case 7:
                objArr[2] = "<init>";
                break;
            default:
                objArr[2] = "byInternalName";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 3 && i10 != 5) {
            switch (i10) {
                case 8:
                case g.HASACTION_FIELD_NUMBER /* 9 */:
                case g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    public static d b(gb.b bVar) {
        if (bVar == null) {
            a(1);
        }
        return new d(h(bVar));
    }

    public static d c(gb.c cVar) {
        if (cVar == null) {
            a(4);
        }
        d dVar = new d(cVar.a().replace('.', '/'));
        dVar.f16555b = cVar;
        return dVar;
    }

    public static d d(String str) {
        if (str == null) {
            a(0);
        }
        return new d(str);
    }

    public static String h(gb.b bVar) {
        if (bVar == null) {
            a(2);
        }
        gb.c cVarF = bVar.f();
        String strReplace = bVar.g().a().replace('.', Typography.dollar);
        if (!cVarF.c()) {
            strReplace = cVarF.a().replace('.', '/') + "/" + strReplace;
        }
        if (strReplace == null) {
            a(3);
        }
        return strReplace;
    }

    public gb.c e() {
        return new gb.c(this.f16554a.replace('/', '.'));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f16554a.equals(((d) obj).f16554a);
    }

    public String f() {
        String str = this.f16554a;
        if (str == null) {
            a(10);
        }
        return str;
    }

    public gb.c g() {
        int iLastIndexOf = this.f16554a.lastIndexOf("/");
        if (iLastIndexOf != -1) {
            return new gb.c(this.f16554a.substring(0, iLastIndexOf).replace('/', '.'));
        }
        gb.c cVar = gb.c.f10916d;
        if (cVar == null) {
            a(9);
        }
        return cVar;
    }

    public int hashCode() {
        return this.f16554a.hashCode();
    }

    public String toString() {
        return this.f16554a;
    }
}
