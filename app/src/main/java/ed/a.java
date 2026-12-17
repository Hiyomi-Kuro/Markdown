package ed;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9800a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f9802c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c0 f9801b = new c0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private StringBuilder f9803d = new StringBuilder();

    private final int B(CharSequence charSequence, int i10) {
        char cCharAt = charSequence.charAt(i10);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        z(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6, null);
        throw new y8.k();
    }

    private final String L() {
        String str = this.f9802c;
        m9.t.b(str);
        this.f9802c = null;
        return str;
    }

    public static /* synthetic */ boolean O(a aVar, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryConsumeNull");
        }
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return aVar.N(z10);
    }

    private final boolean Q() {
        return C().charAt(this.f9800a - 1) != '\"';
    }

    private final int b(int i10) {
        int iH = H(i10);
        if (iH == -1) {
            z(this, "Expected escape sequence to continue, got EOF", 0, null, 6, null);
            throw new y8.k();
        }
        int i11 = iH + 1;
        char cCharAt = C().charAt(iH);
        if (cCharAt == 'u') {
            return d(C(), i11);
        }
        char cB = b.b(cCharAt);
        if (cB != 0) {
            this.f9803d.append(cB);
            return i11;
        }
        z(this, "Invalid escaped char '" + cCharAt + '\'', 0, null, 6, null);
        throw new y8.k();
    }

    private final int c(int i10, int i11) {
        e(i10, i11);
        return b(i11 + 1);
    }

    private final int d(CharSequence charSequence, int i10) {
        int i11 = i10 + 4;
        if (i11 < charSequence.length()) {
            this.f9803d.append((char) ((B(charSequence, i10) << 12) + (B(charSequence, i10 + 1) << 8) + (B(charSequence, i10 + 2) << 4) + B(charSequence, i10 + 3)));
            return i11;
        }
        this.f9800a = i10;
        w();
        if (this.f9800a + 4 < charSequence.length()) {
            return d(charSequence, this.f9800a);
        }
        z(this, "Unexpected EOF during unicode escape", 0, null, 6, null);
        throw new y8.k();
    }

    private final boolean g(int i10) {
        int iH = H(i10);
        if (iH >= C().length() || iH == -1) {
            z(this, "EOF", 0, null, 6, null);
            throw new y8.k();
        }
        int i11 = iH + 1;
        int iCharAt = C().charAt(iH) | ' ';
        if (iCharAt == 102) {
            i("alse", i11);
            return false;
        }
        if (iCharAt == 116) {
            i("rue", i11);
            return true;
        }
        z(this, "Expected valid boolean literal prefix, but had '" + s() + '\'', 0, null, 6, null);
        throw new y8.k();
    }

    private final void i(String str, int i10) {
        if (C().length() - i10 < str.length()) {
            z(this, "Unexpected end of boolean literal", 0, null, 6, null);
            throw new y8.k();
        }
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (str.charAt(i11) != (C().charAt(i10 + i11) | ' ')) {
                z(this, "Expected valid boolean literal prefix, but had '" + s() + '\'', 0, null, 6, null);
                throw new y8.k();
            }
        }
        this.f9800a = i10 + str.length();
    }

    private static final double o(long j10, boolean z10) {
        if (!z10) {
            return Math.pow(10.0d, -j10);
        }
        if (z10) {
            return Math.pow(10.0d, j10);
        }
        throw new y8.t();
    }

    private final String u(int i10, int i11) {
        e(i10, i11);
        String string = this.f9803d.toString();
        m9.t.d(string, "toString(...)");
        this.f9803d.setLength(0);
        return string;
    }

    public static /* synthetic */ Void z(a aVar, String str, int i10, String str2, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fail");
        }
        if ((i11 & 2) != 0) {
            i10 = aVar.f9800a;
        }
        if ((i11 & 4) != 0) {
            str2 = "";
        }
        return aVar.y(str, i10, str2);
    }

    public final void A(String str) {
        m9.t.e(str, "key");
        int iK0 = lc.p.k0(K(0, this.f9800a), str, 0, false, 6, null);
        throw new v("Encountered an unknown key '" + str + "' at offset " + iK0 + " at path: " + this.f9801b.a() + "\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.\nJSON input: " + ((Object) z.h(C(), iK0)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract CharSequence C();

    protected final boolean D(char c10) {
        return (c10 == ',' || c10 == ':' || c10 == ']' || c10 == '}') ? false : true;
    }

    public abstract String E(String str, boolean z10);

    public byte F() {
        CharSequence charSequenceC = C();
        int i10 = this.f9800a;
        while (true) {
            int iH = H(i10);
            if (iH == -1) {
                this.f9800a = iH;
                return (byte) 10;
            }
            char cCharAt = charSequenceC.charAt(iH);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                this.f9800a = iH;
                return b.a(cCharAt);
            }
            i10 = iH + 1;
        }
    }

    public final String G(boolean z10) {
        String strQ;
        byte bF = F();
        if (z10) {
            if (bF != 1 && bF != 0) {
                return null;
            }
            strQ = s();
        } else {
            if (bF != 1) {
                return null;
            }
            strQ = q();
        }
        this.f9802c = strQ;
        return strQ;
    }

    public abstract int H(int i10);

    public final void I(boolean z10) {
        ArrayList arrayList = new ArrayList();
        byte bF = F();
        if (bF != 8 && bF != 6) {
            s();
            return;
        }
        while (true) {
            byte bF2 = F();
            if (bF2 != 1) {
                if (bF2 == 8 || bF2 == 6) {
                    arrayList.add(Byte.valueOf(bF2));
                } else if (bF2 == 9) {
                    if (((Number) z8.u.m0(arrayList)).byteValue() != 8) {
                        throw z.e(this.f9800a, "found ] instead of } at path: " + this.f9801b, C());
                    }
                    z8.u.G(arrayList);
                } else if (bF2 == 7) {
                    if (((Number) z8.u.m0(arrayList)).byteValue() != 6) {
                        throw z.e(this.f9800a, "found } instead of ] at path: " + this.f9801b, C());
                    }
                    z8.u.G(arrayList);
                } else if (bF2 == 10) {
                    z(this, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6, null);
                    throw new y8.k();
                }
                k();
                if (arrayList.size() == 0) {
                    return;
                }
            } else if (z10) {
                s();
            } else {
                j();
            }
        }
    }

    public abstract int J();

    public String K(int i10, int i11) {
        return C().subSequence(i10, i11).toString();
    }

    public final boolean M() {
        int iJ = J();
        CharSequence charSequenceC = C();
        if (iJ >= charSequenceC.length() || iJ == -1 || charSequenceC.charAt(iJ) != ',') {
            return false;
        }
        this.f9800a++;
        return true;
    }

    public final boolean N(boolean z10) {
        int iH = H(J());
        int length = C().length() - iH;
        if (length < 4 || iH == -1) {
            return false;
        }
        for (int i10 = 0; i10 < 4; i10++) {
            if ("null".charAt(i10) != C().charAt(iH + i10)) {
                return false;
            }
        }
        if (length > 4 && b.a(C().charAt(iH + 4)) == 0) {
            return false;
        }
        if (!z10) {
            return true;
        }
        this.f9800a = iH + 4;
        return true;
    }

    protected final void P(char c10) {
        int i10 = this.f9800a;
        if (i10 > 0 && c10 == '\"') {
            try {
                this.f9800a = i10 - 1;
                String strS = s();
                this.f9800a = i10;
                if (m9.t.a(strS, "null")) {
                    y("Expected string literal but 'null' literal was found", this.f9800a - 1, "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw new y8.k();
                }
            } catch (Throwable th) {
                this.f9800a = i10;
                throw th;
            }
        }
        String strC = b.c(b.a(c10));
        int i11 = this.f9800a;
        int i12 = i11 - 1;
        z(this, "Expected " + strC + ", but had '" + ((i11 == C().length() || i12 < 0) ? "EOF" : String.valueOf(C().charAt(i12))) + "' instead", i12, null, 4, null);
        throw new y8.k();
    }

    protected void e(int i10, int i11) {
        this.f9803d.append(C(), i10, i11);
    }

    public abstract boolean f();

    public final boolean h() {
        boolean z10;
        int iJ = J();
        if (iJ == C().length()) {
            z(this, "EOF", 0, null, 6, null);
            throw new y8.k();
        }
        if (C().charAt(iJ) == '\"') {
            iJ++;
            z10 = true;
        } else {
            z10 = false;
        }
        boolean zG = g(iJ);
        if (!z10) {
            return zG;
        }
        if (this.f9800a == C().length()) {
            z(this, "EOF", 0, null, 6, null);
            throw new y8.k();
        }
        if (C().charAt(this.f9800a) == '\"') {
            this.f9800a++;
            return zG;
        }
        z(this, "Expected closing quotation mark", 0, null, 6, null);
        throw new y8.k();
    }

    public abstract String j();

    public abstract byte k();

    public final byte l(byte b10) {
        byte bK = k();
        if (bK == b10) {
            return bK;
        }
        String strC = b.c(b10);
        int i10 = this.f9800a;
        int i11 = i10 - 1;
        z(this, "Expected " + strC + ", but had '" + ((i10 == C().length() || i11 < 0) ? "EOF" : String.valueOf(C().charAt(i11))) + "' instead", i11, null, 4, null);
        throw new y8.k();
    }

    public abstract void m(char c10);

    public final long n() {
        boolean z10;
        boolean z11;
        int iH = H(J());
        if (iH >= C().length() || iH == -1) {
            z(this, "EOF", 0, null, 6, null);
            throw new y8.k();
        }
        if (C().charAt(iH) == '\"') {
            iH++;
            if (iH == C().length()) {
                z(this, "EOF", 0, null, 6, null);
                throw new y8.k();
            }
            z10 = true;
        } else {
            z10 = false;
        }
        int i10 = iH;
        boolean z12 = false;
        boolean z13 = false;
        long j10 = 0;
        long j11 = 0;
        z11 = false;
        while (i10 != C().length()) {
            char ch = C().charAt(i10);
            if ((ch == 'e' || ch == 'E') && !z12) {
                if (i10 == iH) {
                    z(this, "Unexpected symbol " + ch + " in numeric literal", 0, null, 6, null);
                    throw new y8.k();
                }
                i10++;
                z12 = true;
                z11 = true;
                continue;
            }
            if (ch == '-') {
                if (i10 == iH && z12 || i10 != iH && !z12) {
                    z(this, "Unexpected symbol '-' in numeric literal", 0, null, 6, null);
                    throw new y8.k();
                }
                i10++;
                if (!z12) {
                    z13 = true;
                }
                z11 = false;
                continue;
            }
            if (ch == '+' && z12) {
                if (i10 == iH) {
                    z(this, "Unexpected symbol '+' in numeric literal", 0, null, 6, null);
                    throw new y8.k();
                }
                i10++;
                z11 = true;
                continue;
            }
            if (b.a(ch) != 0) {
                break;
            }
            i10++;
            int digit = ch - '0';
            if (digit < 0 || digit >= 10) {
                z(this, "Unexpected symbol '" + ch + "' in numeric literal", 0, null, 6, null);
                throw new y8.k();
            }
            if (z12) {
                j11 = j11 * 10 + digit;
            } else {
                j10 = j10 * 10 - digit;
                if (j10 > 0) {
                    z(this, "Numeric value overflow", 0, null, 6, null);
                    throw new y8.k();
                }
            }
        }
        boolean z14 = i10 != iH;
        if (iH == i10 || (z13 && iH == i10 - 1)) {
            z(this, "Expected numeric literal", 0, null, 6, null);
            throw new y8.k();
        }
        if (z10) {
            if (!z14) {
                z(this, "EOF", 0, null, 6, null);
                throw new y8.k();
            }
            if (C().charAt(i10) != '\"') {
                z(this, "Expected closing quotation mark", 0, null, 6, null);
                throw new y8.k();
            }
            i10++;
        }
        this.f9800a = i10;
        if (z12) {
            double dO = j10 * o(j11, z11);
            if (dO > 9.223372036854776E18d || dO < -9.223372036854776E18d) {
                z(this, "Numeric value overflow", 0, null, 6, null);
                throw new y8.k();
            }
            if (Math.floor(dO) != dO) {
                z(this, "Can't convert " + dO + " to Long", 0, null, 6, null);
                throw new y8.k();
            }
            j10 = (long) dO;
        }
        if (z13) {
            return j10;
        }
        if (j10 != Long.MIN_VALUE) {
            return -j10;
        }
        z(this, "Numeric value overflow", 0, null, 6, null);
        throw new y8.k();
    }

    public final long p() {
        long jN = n();
        if (k() == 10) {
            return jN;
        }
        b.c((byte) 10);
        int i10 = this.f9800a;
        int i11 = i10 - 1;
        z(this, "Expected input to contain a single valid number, but got '" + ((i10 == C().length() || i11 < 0) ? "EOF" : String.valueOf(C().charAt(i11))) + "' after it", i11, null, 4, null);
        throw new y8.k();
    }

    public final String q() {
        return this.f9802c != null ? L() : j();
    }

    protected final String r(CharSequence charSequence, int i10, int i11) {
        m9.t.e(charSequence, "source");
        char cCharAt = charSequence.charAt(i11);
        boolean z10 = false;
        while (cCharAt != '\"') {
            if (cCharAt == '\\') {
                int iH = H(c(i10, i11));
                if (iH == -1) {
                    z(this, "Unexpected EOF", iH, null, 4, null);
                    throw new y8.k();
                }
                i10 = iH;
            } else {
                i11++;
                if (i11 >= charSequence.length()) {
                    e(i10, i11);
                    int iH2 = H(i11);
                    if (iH2 == -1) {
                        z(this, "Unexpected EOF", iH2, null, 4, null);
                        throw new y8.k();
                    }
                    i10 = iH2;
                } else {
                    continue;
                }
                cCharAt = charSequence.charAt(i11);
            }
            i11 = i10;
            z10 = true;
            cCharAt = charSequence.charAt(i11);
        }
        String strK = !z10 ? K(i10, i11) : u(i10, i11);
        this.f9800a = i11 + 1;
        return strK;
    }

    public final String s() {
        if (this.f9802c != null) {
            return L();
        }
        int iJ = J();
        if (iJ >= C().length() || iJ == -1) {
            z(this, "EOF", iJ, null, 4, null);
            throw new y8.k();
        }
        byte bA = b.a(C().charAt(iJ));
        if (bA == 1) {
            return q();
        }
        if (bA != 0) {
            z(this, "Expected beginning of the string, but got " + C().charAt(iJ), 0, null, 6, null);
            throw new y8.k();
        }
        boolean z10 = false;
        while (b.a(C().charAt(iJ)) == 0) {
            iJ++;
            if (iJ >= C().length()) {
                e(this.f9800a, iJ);
                int iH = H(iJ);
                if (iH == -1) {
                    this.f9800a = iJ;
                    return u(0, 0);
                }
                iJ = iH;
                z10 = true;
            }
        }
        String strK = !z10 ? K(this.f9800a, iJ) : u(this.f9800a, iJ);
        this.f9800a = iJ;
        return strK;
    }

    public final String t() {
        String strS = s();
        if (!m9.t.a(strS, "null") || !Q()) {
            return strS;
        }
        z(this, "Unexpected 'null' value instead of string literal", 0, null, 6, null);
        throw new y8.k();
    }

    public String toString() {
        return "JsonReader(source='" + ((Object) C()) + "', currentPosition=" + this.f9800a + ')';
    }

    public final void v() {
        this.f9802c = null;
    }

    public void w() {
    }

    public final void x() {
        if (k() == 10) {
            return;
        }
        z(this, "Expected EOF after parsing, but had " + C().charAt(this.f9800a - 1) + " instead", 0, null, 6, null);
        throw new y8.k();
    }

    public final Void y(String str, int i10, String str2) {
        String str3;
        m9.t.e(str, "message");
        m9.t.e(str2, "hint");
        if (str2.length() == 0) {
            str3 = "";
        } else {
            str3 = '\n' + str2;
        }
        throw z.e(i10, str + " at path: " + this.f9801b.a() + str3, C());
    }
}
