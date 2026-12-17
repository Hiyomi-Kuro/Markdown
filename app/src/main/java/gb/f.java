package gb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements Comparable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f10927p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f10928q;

    private f(String str, boolean z10) {
        if (str == null) {
            a(0);
        }
        this.f10927p = str;
        this.f10928q = z10;
    }

    private static /* synthetic */ void a(int i10) {
        String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? 2 : 3];
        if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/name/Name";
        } else {
            objArr[0] = "name";
        }
        if (i10 == 1) {
            objArr[1] = "asString";
        } else if (i10 == 2) {
            objArr[1] = "getIdentifier";
        } else if (i10 == 3 || i10 == 4) {
            objArr[1] = "asStringStripSpecialMarkers";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/name/Name";
        }
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
                break;
            case 5:
                objArr[2] = "identifier";
                break;
            case 6:
                objArr[2] = "isValidIdentifier";
                break;
            case 7:
                objArr[2] = "identifierIfValid";
                break;
            case 8:
                objArr[2] = "special";
                break;
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                objArr[2] = "guessByFirstCharacter";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static f j(String str) {
        if (str == null) {
            a(9);
        }
        return str.startsWith("<") ? o(str) : l(str);
    }

    public static f l(String str) {
        if (str == null) {
            a(5);
        }
        return new f(str, false);
    }

    public static boolean n(String str) {
        if (str == null) {
            a(6);
        }
        if (str.isEmpty() || str.startsWith("<")) {
            return false;
        }
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '.' || cCharAt == '/' || cCharAt == '\\') {
                return false;
            }
        }
        return true;
    }

    public static f o(String str) {
        if (str == null) {
            a(8);
        }
        if (str.startsWith("<")) {
            return new f(str, true);
        }
        throw new IllegalArgumentException("special name must start with '<': " + str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f10928q == fVar.f10928q && this.f10927p.equals(fVar.f10927p);
    }

    public String f() {
        String str = this.f10927p;
        if (str == null) {
            a(1);
        }
        return str;
    }

    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public int g(f fVar) {
        return this.f10927p.compareTo(fVar.f10927p);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return g((f) obj);
    }

    public int hashCode() {
        return (this.f10927p.hashCode() * 31) + (this.f10928q ? 1 : 0);
    }

    public String i() {
        if (this.f10928q) {
            throw new IllegalStateException("not identifier: " + this);
        }
        String strF = f();
        if (strF == null) {
            a(2);
        }
        return strF;
    }

    public boolean m() {
        return this.f10928q;
    }

    public String toString() {
        return this.f10927p;
    }
}
