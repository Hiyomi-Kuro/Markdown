package y2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f23498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private char[] f23499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f23500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f23501d;

    public p(char[] cArr, int i10, int i11) {
        this.f23498a = cArr.length;
        this.f23499b = cArr;
        this.f23500c = i10;
        this.f23501d = i11;
    }

    private final void b(int i10, int i11) {
        int i12 = this.f23500c;
        if (i10 < i12 && i11 <= i12) {
            int i13 = i12 - i11;
            char[] cArr = this.f23499b;
            z8.n.g(cArr, cArr, this.f23501d - i13, i11, i12);
            this.f23500c = i10;
            this.f23501d -= i13;
            return;
        }
        if (i10 < i12 && i11 >= i12) {
            this.f23501d = i11 + c();
            this.f23500c = i10;
            return;
        }
        int iC = i10 + c();
        int iC2 = i11 + c();
        int i14 = this.f23501d;
        char[] cArr2 = this.f23499b;
        z8.n.g(cArr2, cArr2, this.f23500c, i14, iC);
        this.f23500c += iC - i14;
        this.f23501d = iC2;
    }

    private final int c() {
        return this.f23501d - this.f23500c;
    }

    private final void f(int i10) {
        if (i10 <= c()) {
            return;
        }
        int iC = i10 - c();
        int i11 = this.f23498a;
        do {
            i11 *= 2;
        } while (i11 - this.f23498a < iC);
        char[] cArr = new char[i11];
        z8.n.g(this.f23499b, cArr, 0, 0, this.f23500c);
        int i12 = this.f23498a;
        int i13 = this.f23501d;
        int i14 = i12 - i13;
        int i15 = i11 - i14;
        z8.n.g(this.f23499b, cArr, i15, i13, i14 + i13);
        this.f23499b = cArr;
        this.f23498a = i11;
        this.f23501d = i15;
    }

    public final void a(StringBuilder sb2) {
        sb2.append(this.f23499b, 0, this.f23500c);
        m9.t.d(sb2, "append(...)");
        char[] cArr = this.f23499b;
        int i10 = this.f23501d;
        sb2.append(cArr, i10, this.f23498a - i10);
        m9.t.d(sb2, "append(...)");
    }

    public final char d(int i10) {
        int i11 = this.f23500c;
        return i10 < i11 ? this.f23499b[i10] : this.f23499b[(i10 - i11) + this.f23501d];
    }

    public final int e() {
        return this.f23498a - c();
    }

    public final void g(int i10, int i11, String str) {
        f(str.length() - (i11 - i10));
        b(i10, i11);
        q.b(str, this.f23499b, this.f23500c);
        this.f23500c += str.length();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) sb2);
        return sb2.toString();
    }
}
