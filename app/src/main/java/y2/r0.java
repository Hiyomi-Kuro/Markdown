package y2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class r0 implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23511b;

    public r0(int i10, int i11) {
        this.f23510a = i10;
        this.f23511b = i11;
    }

    @Override // y2.i
    public void a(m mVar) {
        if (mVar.l()) {
            mVar.a();
        }
        int iL = s9.g.l(this.f23510a, 0, mVar.h());
        int iL2 = s9.g.l(this.f23511b, 0, mVar.h());
        if (iL != iL2) {
            if (iL < iL2) {
                mVar.n(iL, iL2);
            } else {
                mVar.n(iL2, iL);
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return this.f23510a == r0Var.f23510a && this.f23511b == r0Var.f23511b;
    }

    public int hashCode() {
        return (this.f23510a * 31) + this.f23511b;
    }

    public String toString() {
        return "SetComposingRegionCommand(start=" + this.f23510a + ", end=" + this.f23511b + ')';
    }
}
