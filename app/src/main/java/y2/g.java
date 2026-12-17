package y2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23472b;

    public g(int i10, int i11) {
        this.f23471a = i10;
        this.f23472b = i11;
        if (i10 >= 0 && i11 >= 0) {
            return;
        }
        z2.a.a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i10 + " and " + i11 + " respectively.");
    }

    @Override // y2.i
    public void a(m mVar) {
        int iJ = mVar.j();
        int i10 = this.f23472b;
        int iH = iJ + i10;
        if (((iJ ^ iH) & (i10 ^ iH)) < 0) {
            iH = mVar.h();
        }
        mVar.b(mVar.j(), Math.min(iH, mVar.h()));
        int iK = mVar.k();
        int i11 = this.f23471a;
        int i12 = iK - i11;
        if (((iK ^ i12) & (i11 ^ iK)) < 0) {
            i12 = 0;
        }
        mVar.b(Math.max(0, i12), mVar.k());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f23471a == gVar.f23471a && this.f23472b == gVar.f23472b;
    }

    public int hashCode() {
        return (this.f23471a * 31) + this.f23472b;
    }

    public String toString() {
        return "DeleteSurroundingTextCommand(lengthBeforeCursor=" + this.f23471a + ", lengthAfterCursor=" + this.f23472b + ')';
    }
}
