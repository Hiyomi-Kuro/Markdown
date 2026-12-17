package ed;

import kotlin.text.Typography;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class o0 extends a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f9877e;

    public o0(String str) {
        m9.t.e(str, "source");
        this.f9877e = str;
    }

    @Override // ed.a
    public String E(String str, boolean z10) {
        m9.t.e(str, "keyToMatch");
        int i10 = this.f9800a;
        try {
            if (k() == 6 && m9.t.a(G(z10), str)) {
                v();
                if (k() == 5) {
                    return G(z10);
                }
            }
            return null;
        } finally {
            this.f9800a = i10;
            v();
        }
    }

    @Override // ed.a
    public int H(int i10) {
        if (i10 < C().length()) {
            return i10;
        }
        return -1;
    }

    @Override // ed.a
    public int J() {
        char cCharAt;
        int i10 = this.f9800a;
        if (i10 == -1) {
            return i10;
        }
        String strC = C();
        while (i10 < strC.length() && ((cCharAt = strC.charAt(i10)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
            i10++;
        }
        this.f9800a = i10;
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ed.a
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public String C() {
        return this.f9877e;
    }

    @Override // ed.a
    public boolean f() {
        int i10 = this.f9800a;
        if (i10 == -1) {
            return false;
        }
        String strC = C();
        while (i10 < strC.length()) {
            char cCharAt = strC.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f9800a = i10;
                return D(cCharAt);
            }
            i10++;
        }
        this.f9800a = i10;
        return false;
    }

    @Override // ed.a
    public String j() {
        m(Typography.quote);
        int i10 = this.f9800a;
        int iD0 = lc.p.d0(C(), Typography.quote, i10, false, 4, null);
        if (iD0 != -1) {
            for (int i11 = i10; i11 < iD0; i11++) {
                if (C().charAt(i11) == '\\') {
                    return r(C(), this.f9800a, i11);
                }
            }
            this.f9800a = iD0 + 1;
            String strSubstring = C().substring(i10, iD0);
            m9.t.d(strSubstring, "substring(...)");
            return strSubstring;
        }
        s();
        String strC = b.c((byte) 1);
        int i12 = this.f9800a;
        a.z(this, "Expected " + strC + ", but had '" + ((i12 == C().length() || i12 < 0) ? "EOF" : String.valueOf(C().charAt(i12))) + "' instead", i12, null, 4, null);
        throw new y8.k();
    }

    @Override // ed.a
    public byte k() {
        String strC = C();
        int i10 = this.f9800a;
        while (i10 != -1 && i10 < strC.length()) {
            int i11 = i10 + 1;
            char cCharAt = strC.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f9800a = i11;
                return b.a(cCharAt);
            }
            i10 = i11;
        }
        this.f9800a = strC.length();
        return (byte) 10;
    }

    @Override // ed.a
    public void m(char c10) {
        if (this.f9800a == -1) {
            P(c10);
        }
        String strC = C();
        int i10 = this.f9800a;
        while (i10 < strC.length()) {
            int i11 = i10 + 1;
            char cCharAt = strC.charAt(i10);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.f9800a = i11;
                if (cCharAt == c10) {
                    return;
                } else {
                    P(c10);
                }
            }
            i10 = i11;
        }
        this.f9800a = -1;
        P(c10);
    }
}
