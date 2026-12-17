package j1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f12329b;

    public v(String str) {
        this.f12328a = str;
    }

    public static /* synthetic */ void b(v vVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 1;
        }
        vVar.a(i10);
    }

    public final void a(int i10) {
        this.f12329b += i10;
    }

    public final boolean c() {
        return this.f12329b >= this.f12328a.length();
    }

    public final char d() {
        return this.f12328a.charAt(this.f12329b);
    }

    public final void e(char c10) throws t {
        if (h(c10)) {
            return;
        }
        m("expected " + c10);
        throw new y8.k();
    }

    public final String f() {
        return this.f12328a;
    }

    public final int g() {
        return this.f12329b;
    }

    public final boolean h(char c10) {
        return this.f12329b < this.f12328a.length() && this.f12328a.charAt(this.f12329b) == c10;
    }

    public final void i(String str) {
        while (this.f12329b < this.f12328a.length() && !lc.p.R(str, this.f12328a.charAt(this.f12329b), false, 2, null)) {
            this.f12329b++;
        }
    }

    public final int j(String str) throws t {
        Integer numT = lc.p.t(k(str));
        if (numT != null) {
            return numT.intValue();
        }
        m("expected int");
        throw new y8.k();
    }

    public final String k(String str) {
        int i10 = this.f12329b;
        i(str);
        int i11 = this.f12329b;
        if (i11 <= i10) {
            return "";
        }
        String strSubstring = this.f12328a.substring(i10, i11);
        m9.t.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final String l() {
        String str = this.f12328a;
        String strSubstring = str.substring(this.f12329b, str.length());
        m9.t.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final Void m(String str) throws t {
        int iMin = Math.min(this.f12329b, this.f12328a.length());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Error while parsing source information: ");
        sb2.append(str);
        sb2.append(" at ");
        String strSubstring = this.f12328a.substring(0, iMin);
        m9.t.d(strSubstring, "substring(...)");
        sb2.append(strSubstring);
        sb2.append('|');
        String strSubstring2 = this.f12328a.substring(iMin);
        m9.t.d(strSubstring2, "substring(...)");
        sb2.append(strSubstring2);
        throw new t(sb2.toString());
    }
}
