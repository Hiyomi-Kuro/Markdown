package lc;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b0 extends a0 {
    public static /* synthetic */ boolean A(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return z(str, str2, z10);
    }

    public static boolean B(String str, String str2, boolean z10) {
        if (str == null) {
            return str2 == null;
        }
        return !z10 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static boolean C(String str, int i10, String str2, int i11, int i12, boolean z10) {
        m9.t.e(str, "<this>");
        m9.t.e(str2, "other");
        return !z10 ? str.regionMatches(i10, str2, i11, i12) : str.regionMatches(z10, i10, str2, i11, i12);
    }

    public static String E(CharSequence charSequence, int i10) {
        m9.t.e(charSequence, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i10 + '.').toString());
        }
        if (i10 == 0) {
            return "";
        }
        int i11 = 1;
        if (i10 == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return "";
        }
        if (length == 1) {
            char cCharAt = charSequence.charAt(0);
            char[] cArr = new char[i10];
            for (int i12 = 0; i12 < i10; i12++) {
                cArr[i12] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb2 = new StringBuilder(charSequence.length() * i10);
        if (1 <= i10) {
            while (true) {
                sb2.append(charSequence);
                if (i11 == i10) {
                    break;
                }
                i11++;
            }
        }
        String string = sb2.toString();
        m9.t.b(string);
        return string;
    }

    public static final String F(String str, char c10, char c11, boolean z10) {
        m9.t.e(str, "<this>");
        if (!z10) {
            String strReplace = str.replace(c10, c11);
            m9.t.d(strReplace, "replace(...)");
            return strReplace;
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (c.d(cCharAt, c10, z10)) {
                cCharAt = c11;
            }
            sb2.append(cCharAt);
        }
        return sb2.toString();
    }

    public static final String G(String str, String str2, String str3, boolean z10) {
        m9.t.e(str, "<this>");
        m9.t.e(str2, "oldValue");
        m9.t.e(str3, "newValue");
        int i10 = 0;
        int iA0 = c0.a0(str, str2, 0, z10);
        if (iA0 < 0) {
            return str;
        }
        int length = str2.length();
        int iE = s9.g.e(length, 1);
        int length2 = (str.length() - length) + str3.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb2 = new StringBuilder(length2);
        do {
            sb2.append((CharSequence) str, i10, iA0);
            sb2.append(str3);
            i10 = iA0 + length;
            if (iA0 >= str.length()) {
                break;
            }
            iA0 = c0.a0(str, str2, iA0 + iE, z10);
        } while (iA0 > 0);
        sb2.append((CharSequence) str, i10, str.length());
        String string = sb2.toString();
        m9.t.d(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String H(String str, char c10, char c11, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return F(str, c10, c11, z10);
    }

    public static /* synthetic */ String I(String str, String str2, String str3, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return G(str, str2, str3, z10);
    }

    public static final String J(String str, String str2, String str3, boolean z10) {
        m9.t.e(str, "<this>");
        m9.t.e(str2, "oldValue");
        m9.t.e(str3, "newValue");
        int iE0 = c0.e0(str, str2, 0, z10, 2, null);
        return iE0 < 0 ? str : c0.t0(str, iE0, str2.length() + iE0, str3).toString();
    }

    public static /* synthetic */ String K(String str, String str2, String str3, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return J(str, str2, str3, z10);
    }

    public static final boolean L(String str, String str2, int i10, boolean z10) {
        m9.t.e(str, "<this>");
        m9.t.e(str2, "prefix");
        return !z10 ? str.startsWith(str2, i10) : C(str, i10, str2, 0, str2.length(), z10);
    }

    public static final boolean M(String str, String str2, boolean z10) {
        m9.t.e(str, "<this>");
        m9.t.e(str2, "prefix");
        return !z10 ? str.startsWith(str2) : C(str, 0, str2, 0, str2.length(), z10);
    }

    public static /* synthetic */ boolean N(String str, String str2, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return L(str, str2, i10, z10);
    }

    public static /* synthetic */ boolean O(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return M(str, str2, z10);
    }

    public static String x(byte[] bArr) {
        m9.t.e(bArr, "<this>");
        return new String(bArr, d.f14155b);
    }

    public static byte[] y(String str) {
        m9.t.e(str, "<this>");
        byte[] bytes = str.getBytes(d.f14155b);
        m9.t.d(bytes, "getBytes(...)");
        return bytes;
    }

    public static final boolean z(String str, String str2, boolean z10) {
        m9.t.e(str, "<this>");
        m9.t.e(str2, "suffix");
        return !z10 ? str.endsWith(str2) : C(str, str.length() - str2.length(), str2, 0, str2.length(), true);
    }
}
