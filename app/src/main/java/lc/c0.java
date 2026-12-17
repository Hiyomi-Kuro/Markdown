package lc;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c0 extends b0 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements kc.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ CharSequence f14153a;

        public a(CharSequence charSequence) {
            this.f14153a = charSequence;
        }

        @Override // kc.h
        public Iterator iterator() {
            return new h(this.f14153a);
        }
    }

    public static /* synthetic */ String A0(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return y0(str, c10, str2);
    }

    public static /* synthetic */ String B0(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return z0(str, str2, str3);
    }

    public static String C0(String str, char c10, String str2) {
        m9.t.e(str, "<this>");
        m9.t.e(str2, "missingDelimiterValue");
        int iJ0 = j0(str, c10, 0, false, 6, null);
        if (iJ0 == -1) {
            return str2;
        }
        String strSubstring = str.substring(iJ0 + 1, str.length());
        m9.t.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final String D0(String str, String str2, String str3) {
        m9.t.e(str, "<this>");
        m9.t.e(str2, "delimiter");
        m9.t.e(str3, "missingDelimiterValue");
        int iK0 = k0(str, str2, 0, false, 6, null);
        if (iK0 == -1) {
            return str3;
        }
        String strSubstring = str.substring(iK0 + str2.length(), str.length());
        m9.t.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ String E0(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return C0(str, c10, str2);
    }

    public static /* synthetic */ String F0(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return D0(str, str2, str3);
    }

    public static final String G0(String str, char c10, String str2) {
        m9.t.e(str, "<this>");
        m9.t.e(str2, "missingDelimiterValue");
        int iD0 = d0(str, c10, 0, false, 6, null);
        if (iD0 == -1) {
            return str2;
        }
        String strSubstring = str.substring(0, iD0);
        m9.t.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final String H0(String str, String str2, String str3) {
        m9.t.e(str, "<this>");
        m9.t.e(str2, "delimiter");
        m9.t.e(str3, "missingDelimiterValue");
        int iE0 = e0(str, str2, 0, false, 6, null);
        if (iE0 == -1) {
            return str3;
        }
        String strSubstring = str.substring(0, iE0);
        m9.t.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ String I0(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return G0(str, c10, str2);
    }

    public static /* synthetic */ String J0(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return H0(str, str2, str3);
    }

    public static String K0(String str, char c10, String str2) {
        m9.t.e(str, "<this>");
        m9.t.e(str2, "missingDelimiterValue");
        int iJ0 = j0(str, c10, 0, false, 6, null);
        if (iJ0 == -1) {
            return str2;
        }
        String strSubstring = str.substring(0, iJ0);
        m9.t.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String L0(String str, String str2, String str3) {
        m9.t.e(str, "<this>");
        m9.t.e(str2, "delimiter");
        m9.t.e(str3, "missingDelimiterValue");
        int iK0 = k0(str, str2, 0, false, 6, null);
        if (iK0 == -1) {
            return str3;
        }
        String strSubstring = str.substring(0, iK0);
        m9.t.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static Boolean M0(String str) {
        m9.t.e(str, "<this>");
        if (m9.t.a(str, "true")) {
            return Boolean.TRUE;
        }
        if (m9.t.a(str, "false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static final boolean P(CharSequence charSequence, char c10, boolean z10) {
        m9.t.e(charSequence, "<this>");
        return d0(charSequence, c10, 0, z10, 2, null) >= 0;
    }

    public static final boolean Q(CharSequence charSequence, CharSequence charSequence2, boolean z10) {
        m9.t.e(charSequence, "<this>");
        m9.t.e(charSequence2, "other");
        if (charSequence2 instanceof String) {
            return e0(charSequence, (String) charSequence2, 0, z10, 2, null) >= 0;
        }
        return c0(charSequence, charSequence2, 0, charSequence.length(), z10, false, 16, null) >= 0;
    }

    public static /* synthetic */ boolean R(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return P(charSequence, c10, z10);
    }

    public static /* synthetic */ boolean S(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return Q(charSequence, charSequence2, z10);
    }

    public static final boolean T(CharSequence charSequence, char c10, boolean z10) {
        m9.t.e(charSequence, "<this>");
        return charSequence.length() > 0 && c.d(charSequence.charAt(Y(charSequence)), c10, z10);
    }

    public static final boolean U(CharSequence charSequence, CharSequence charSequence2, boolean z10) {
        m9.t.e(charSequence, "<this>");
        m9.t.e(charSequence2, "suffix");
        return (!z10 && (charSequence instanceof String) && (charSequence2 instanceof String)) ? b0.A((String) charSequence, (String) charSequence2, false, 2, null) : q0(charSequence, charSequence.length() - charSequence2.length(), charSequence2, 0, charSequence2.length(), z10);
    }

    public static /* synthetic */ boolean V(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return T(charSequence, c10, z10);
    }

    public static /* synthetic */ boolean W(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return U(charSequence, charSequence2, z10);
    }

    public static s9.f X(CharSequence charSequence) {
        m9.t.e(charSequence, "<this>");
        return new s9.f(0, charSequence.length() - 1);
    }

    public static int Y(CharSequence charSequence) {
        m9.t.e(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int Z(CharSequence charSequence, char c10, int i10, boolean z10) {
        m9.t.e(charSequence, "<this>");
        return (z10 || !(charSequence instanceof String)) ? f0(charSequence, new char[]{c10}, i10, z10) : ((String) charSequence).indexOf(c10, i10);
    }

    public static final int a0(CharSequence charSequence, String str, int i10, boolean z10) {
        m9.t.e(charSequence, "<this>");
        m9.t.e(str, "string");
        return (z10 || !(charSequence instanceof String)) ? c0(charSequence, str, i10, charSequence.length(), z10, false, 16, null) : ((String) charSequence).indexOf(str, i10);
    }

    private static final int b0(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z10, boolean z11) {
        s9.d fVar = !z11 ? new s9.f(s9.g.e(i10, 0), s9.g.h(i11, charSequence.length())) : s9.g.n(s9.g.h(i10, Y(charSequence)), s9.g.e(i11, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iH = fVar.h();
            int iJ = fVar.j();
            int iM = fVar.m();
            if ((iM <= 0 || iH > iJ) && (iM >= 0 || iJ > iH)) {
                return -1;
            }
            int i12 = iH;
            while (true) {
                String str = (String) charSequence2;
                boolean z12 = z10;
                if (b0.C(str, 0, (String) charSequence, i12, str.length(), z12)) {
                    return i12;
                }
                if (i12 == iJ) {
                    return -1;
                }
                i12 += iM;
                z10 = z12;
            }
        } else {
            boolean z13 = z10;
            int iH2 = fVar.h();
            int iJ2 = fVar.j();
            int iM2 = fVar.m();
            if ((iM2 <= 0 || iH2 > iJ2) && (iM2 >= 0 || iJ2 > iH2)) {
                return -1;
            }
            int i13 = iH2;
            while (true) {
                boolean z14 = z13;
                CharSequence charSequence3 = charSequence;
                CharSequence charSequence4 = charSequence2;
                z13 = z14;
                if (q0(charSequence4, 0, charSequence3, i13, charSequence2.length(), z14)) {
                    return i13;
                }
                if (i13 == iJ2) {
                    return -1;
                }
                i13 += iM2;
                charSequence2 = charSequence4;
                charSequence = charSequence3;
            }
        }
    }

    static /* synthetic */ int c0(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z10, boolean z11, int i12, Object obj) {
        return b0(charSequence, charSequence2, i10, i11, z10, (i12 & 16) != 0 ? false : z11);
    }

    public static /* synthetic */ int d0(CharSequence charSequence, char c10, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return Z(charSequence, c10, i10, z10);
    }

    public static /* synthetic */ int e0(CharSequence charSequence, String str, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return a0(charSequence, str, i10, z10);
    }

    public static final int f0(CharSequence charSequence, char[] cArr, int i10, boolean z10) {
        m9.t.e(charSequence, "<this>");
        m9.t.e(cArr, "chars");
        if (!z10 && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(z8.n.o0(cArr), i10);
        }
        int iE = s9.g.e(i10, 0);
        int iY = Y(charSequence);
        if (iE > iY) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(iE);
            for (char c10 : cArr) {
                if (c.d(c10, cCharAt, z10)) {
                    return iE;
                }
            }
            if (iE == iY) {
                return -1;
            }
            iE++;
        }
    }

    public static boolean g0(CharSequence charSequence) {
        m9.t.e(charSequence, "<this>");
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            if (!b.c(charSequence.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    public static final int h0(CharSequence charSequence, char c10, int i10, boolean z10) {
        m9.t.e(charSequence, "<this>");
        return (z10 || !(charSequence instanceof String)) ? l0(charSequence, new char[]{c10}, i10, z10) : ((String) charSequence).lastIndexOf(c10, i10);
    }

    public static final int i0(CharSequence charSequence, String str, int i10, boolean z10) {
        m9.t.e(charSequence, "<this>");
        m9.t.e(str, "string");
        return (z10 || !(charSequence instanceof String)) ? b0(charSequence, str, i10, 0, z10, true) : ((String) charSequence).lastIndexOf(str, i10);
    }

    public static /* synthetic */ int j0(CharSequence charSequence, char c10, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = Y(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return h0(charSequence, c10, i10, z10);
    }

    public static /* synthetic */ int k0(CharSequence charSequence, String str, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = Y(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return i0(charSequence, str, i10, z10);
    }

    public static final int l0(CharSequence charSequence, char[] cArr, int i10, boolean z10) {
        m9.t.e(charSequence, "<this>");
        m9.t.e(cArr, "chars");
        if (!z10 && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(z8.n.o0(cArr), i10);
        }
        for (int iH = s9.g.h(i10, Y(charSequence)); -1 < iH; iH--) {
            char cCharAt = charSequence.charAt(iH);
            for (char c10 : cArr) {
                if (c.d(c10, cCharAt, z10)) {
                    return iH;
                }
            }
        }
        return -1;
    }

    public static final kc.h m0(CharSequence charSequence) {
        m9.t.e(charSequence, "<this>");
        return new a(charSequence);
    }

    public static final List n0(CharSequence charSequence) {
        m9.t.e(charSequence, "<this>");
        return kc.k.O(m0(charSequence));
    }

    public static final CharSequence o0(CharSequence charSequence, int i10, char c10) {
        m9.t.e(charSequence, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException("Desired length " + i10 + " is less than zero.");
        }
        if (i10 <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb2 = new StringBuilder(i10);
        int length = i10 - charSequence.length();
        int i11 = 1;
        if (1 <= length) {
            while (true) {
                sb2.append(c10);
                if (i11 == length) {
                    break;
                }
                i11++;
            }
        }
        sb2.append(charSequence);
        return sb2;
    }

    public static String p0(String str, int i10, char c10) {
        m9.t.e(str, "<this>");
        return o0(str, i10, c10).toString();
    }

    public static final boolean q0(CharSequence charSequence, int i10, CharSequence charSequence2, int i11, int i12, boolean z10) {
        m9.t.e(charSequence, "<this>");
        m9.t.e(charSequence2, "other");
        if (i11 < 0 || i10 < 0 || i10 > charSequence.length() - i12 || i11 > charSequence2.length() - i12) {
            return false;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            if (!c.d(charSequence.charAt(i10 + i13), charSequence2.charAt(i11 + i13), z10)) {
                return false;
            }
        }
        return true;
    }

    public static String r0(String str, CharSequence charSequence) {
        m9.t.e(str, "<this>");
        m9.t.e(charSequence, "prefix");
        if (!x0(str, charSequence, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(charSequence.length());
        m9.t.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String s0(String str, CharSequence charSequence) {
        m9.t.e(str, "<this>");
        m9.t.e(charSequence, "suffix");
        if (!W(str, charSequence, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - charSequence.length());
        m9.t.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static CharSequence t0(CharSequence charSequence, int i10, int i11, CharSequence charSequence2) {
        m9.t.e(charSequence, "<this>");
        m9.t.e(charSequence2, "replacement");
        if (i11 >= i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(charSequence, 0, i10);
            m9.t.d(sb2, "append(...)");
            sb2.append(charSequence2);
            sb2.append(charSequence, i11, charSequence.length());
            m9.t.d(sb2, "append(...)");
            return sb2;
        }
        throw new IndexOutOfBoundsException("End index (" + i11 + ") is less than start index (" + i10 + ").");
    }

    public static final boolean u0(CharSequence charSequence, char c10, boolean z10) {
        m9.t.e(charSequence, "<this>");
        return charSequence.length() > 0 && c.d(charSequence.charAt(0), c10, z10);
    }

    public static final boolean v0(CharSequence charSequence, CharSequence charSequence2, boolean z10) {
        m9.t.e(charSequence, "<this>");
        m9.t.e(charSequence2, "prefix");
        return (!z10 && (charSequence instanceof String) && (charSequence2 instanceof String)) ? b0.O((String) charSequence, (String) charSequence2, false, 2, null) : q0(charSequence, 0, charSequence2, 0, charSequence2.length(), z10);
    }

    public static /* synthetic */ boolean w0(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return u0(charSequence, c10, z10);
    }

    public static /* synthetic */ boolean x0(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return v0(charSequence, charSequence2, z10);
    }

    public static String y0(String str, char c10, String str2) {
        m9.t.e(str, "<this>");
        m9.t.e(str2, "missingDelimiterValue");
        int iD0 = d0(str, c10, 0, false, 6, null);
        if (iD0 == -1) {
            return str2;
        }
        String strSubstring = str.substring(iD0 + 1, str.length());
        m9.t.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final String z0(String str, String str2, String str3) {
        m9.t.e(str, "<this>");
        m9.t.e(str2, "delimiter");
        m9.t.e(str3, "missingDelimiterValue");
        int iE0 = e0(str, str2, 0, false, 6, null);
        if (iE0 == -1) {
            return str3;
        }
        String strSubstring = str.substring(iE0 + str2.length(), str.length());
        m9.t.d(strSubstring, "substring(...)");
        return strSubstring;
    }
}
