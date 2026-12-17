package u2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b2 f20157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f20158b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f20159c;

    public l0(b2 b2Var) {
        this.f20157a = b2Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    private final float a(int i10, boolean z10, boolean z11, boolean z12) {
        boolean z13;
        int i11 = 1;
        if (z10) {
            int iA = n0.a(this.f20157a.i(), i10, z10);
            int iV = this.f20157a.v(iA);
            int iP = this.f20157a.p(iA);
            if (i10 == iV || i10 == iP) {
                z13 = true;
            } else {
                z13 = false;
            }
        } else {
            z13 = false;
        }
        int i12 = i10 * 4;
        if (!z12) {
            i11 = z13 ? 2 : 3;
        } else if (z13) {
            i11 = 0;
        }
        int i13 = i12 + i11;
        if (this.f20158b == i13) {
            return this.f20159c;
        }
        float fA = z12 ? this.f20157a.A(i10, z10) : this.f20157a.D(i10, z10);
        if (z11) {
            this.f20158b = i13;
            this.f20159c = fA;
        }
        return fA;
    }

    public final float b(int i10) {
        return a(i10, false, false, true);
    }

    public final float c(int i10) {
        return a(i10, true, true, true);
    }

    public final float d(int i10) {
        return a(i10, false, false, false);
    }

    public final float e(int i10) {
        return a(i10, true, true, false);
    }
}
