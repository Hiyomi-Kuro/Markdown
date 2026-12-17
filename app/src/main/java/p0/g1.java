package p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0.y0 f15546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f15547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f1 f15548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f15549d;

    public /* synthetic */ g1(d0.y0 y0Var, long j10, f1 f1Var, boolean z10, m9.k kVar) {
        this(y0Var, j10, f1Var, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) obj;
        return this.f15546a == g1Var.f15546a && q1.e.j(this.f15547b, g1Var.f15547b) && this.f15548c == g1Var.f15548c && this.f15549d == g1Var.f15549d;
    }

    public int hashCode() {
        return (((((this.f15546a.hashCode() * 31) + q1.e.o(this.f15547b)) * 31) + this.f15548c.hashCode()) * 31) + u.__NativeAlias_w_51e698.a(this.f15549d);
    }

    public String toString() {
        return "SelectionHandleInfo(handle=" + this.f15546a + ", position=" + ((Object) q1.e.s(this.f15547b)) + ", anchor=" + this.f15548c + ", visible=" + this.f15549d + ')';
    }

    private g1(d0.y0 y0Var, long j10, f1 f1Var, boolean z10) {
        this.f15546a = y0Var;
        this.f15547b = j10;
        this.f15548c = f1Var;
        this.f15549d = z10;
    }
}
