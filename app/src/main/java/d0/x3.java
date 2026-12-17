package d0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class x3 implements y2.m0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y2.m0 f8994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f8995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f8996d;

    public x3(y2.m0 m0Var, int i10, int i11) {
        this.f8994b = m0Var;
        this.f8995c = i10;
        this.f8996d = i11;
    }

    @Override // y2.m0
    public int a(int i10) {
        int iA = this.f8994b.a(i10);
        if (i10 >= 0 && i10 <= this.f8996d) {
            y3.h(iA, this.f8995c, i10);
        }
        return iA;
    }

    @Override // y2.m0
    public int b(int i10) {
        int iB = this.f8994b.b(i10);
        if (i10 >= 0 && i10 <= this.f8995c) {
            y3.g(iB, this.f8996d, i10);
        }
        return iB;
    }
}
