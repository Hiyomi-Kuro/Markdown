package y2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class t0 implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23534b;

    public t0(int i10, int i11) {
        this.f23533a = i10;
        this.f23534b = i11;
    }

    @Override // y2.i
    public void a(m mVar) {
        int iL = s9.g.l(this.f23533a, 0, mVar.h());
        int iL2 = s9.g.l(this.f23534b, 0, mVar.h());
        if (iL < iL2) {
            mVar.p(iL, iL2);
        } else {
            mVar.p(iL2, iL);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return this.f23533a == t0Var.f23533a && this.f23534b == t0Var.f23534b;
    }

    public int hashCode() {
        return (this.f23533a * 31) + this.f23534b;
    }

    public String toString() {
        return "SetSelectionCommand(start=" + this.f23533a + ", end=" + this.f23534b + ')';
    }
}
