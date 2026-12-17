package ed;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class q0 extends o0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(String str) {
        super(str);
        m9.t.e(str, "source");
    }

    @Override // ed.a
    public byte F() {
        String strC = C();
        int iJ = J();
        if (iJ >= strC.length() || iJ == -1) {
            return (byte) 10;
        }
        this.f9800a = iJ;
        return b.a(strC.charAt(iJ));
    }

    @Override // ed.o0, ed.a
    public int J() {
        int i10;
        int iD0 = this.f9800a;
        if (iD0 == -1) {
            return iD0;
        }
        String strC = C();
        while (iD0 < strC.length()) {
            char cCharAt = strC.charAt(iD0);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                if (cCharAt != '/' || (i10 = iD0 + 1) >= strC.length()) {
                    break;
                }
                char cCharAt2 = strC.charAt(i10);
                if (cCharAt2 == '*') {
                    int iE0 = lc.p.e0(strC, "*/", iD0 + 2, false, 4, null);
                    if (iE0 == -1) {
                        this.f9800a = strC.length();
                        a.z(this, "Expected end of the block comment: \"*/\", but had EOF instead", 0, null, 6, null);
                        throw new y8.k();
                    }
                    iD0 = iE0 + 2;
                } else {
                    if (cCharAt2 != '/') {
                        break;
                    }
                    iD0 = lc.p.d0(strC, '\n', iD0 + 2, false, 4, null);
                    iD0 = iD0 == -1 ? strC.length() : iD0 + 1;
                }
            }
        }
        this.f9800a = iD0;
        return iD0;
    }

    @Override // ed.o0, ed.a
    public boolean f() {
        int iJ = J();
        if (iJ >= C().length() || iJ == -1) {
            return false;
        }
        return D(C().charAt(iJ));
    }

    @Override // ed.o0, ed.a
    public byte k() {
        String strC = C();
        int iJ = J();
        if (iJ >= strC.length() || iJ == -1) {
            return (byte) 10;
        }
        this.f9800a = iJ + 1;
        return b.a(strC.charAt(iJ));
    }

    @Override // ed.o0, ed.a
    public void m(char c10) {
        String strC = C();
        int iJ = J();
        if (iJ >= strC.length() || iJ == -1) {
            this.f9800a = -1;
            P(c10);
        }
        char cCharAt = strC.charAt(iJ);
        this.f9800a = iJ + 1;
        if (cCharAt == c10) {
            return;
        }
        P(c10);
    }
}
