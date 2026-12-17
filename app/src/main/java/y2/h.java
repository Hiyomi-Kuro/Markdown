package y2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23474b;

    public h(int i10, int i11) {
        this.f23473a = i10;
        this.f23474b = i11;
        if (i10 >= 0 && i11 >= 0) {
            return;
        }
        z2.a.a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i10 + " and " + i11 + " respectively.");
    }

    @Override // y2.i
    public void a(m mVar) {
        int i10 = this.f23473a;
        int iK = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = iK + 1;
            if (mVar.k() <= i12) {
                iK = mVar.k();
                break;
            }
            iK = j.b(mVar.c((mVar.k() - i12) + (-1)), mVar.c(mVar.k() - i12)) ? iK + 2 : i12;
        }
        int i13 = this.f23474b;
        int iH = 0;
        for (int i14 = 0; i14 < i13; i14++) {
            int i15 = iH + 1;
            if (mVar.j() + i15 >= mVar.h()) {
                iH = mVar.h() - mVar.j();
                break;
            }
            iH = j.b(mVar.c((mVar.j() + i15) + (-1)), mVar.c(mVar.j() + i15)) ? iH + 2 : i15;
        }
        mVar.b(mVar.j(), mVar.j() + iH);
        mVar.b(mVar.k() - iK, mVar.k());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f23473a == hVar.f23473a && this.f23474b == hVar.f23474b;
    }

    public int hashCode() {
        return (this.f23473a * 31) + this.f23474b;
    }

    public String toString() {
        return "DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=" + this.f23473a + ", lengthAfterCursor=" + this.f23474b + ')';
    }
}
