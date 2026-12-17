package z;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f24106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f24107b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f24108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f24109d;

    public g0(int i10, int i11, int i12, int i13) {
        this.f24106a = i10;
        this.f24107b = i11;
        this.f24108c = i12;
        this.f24109d = i13;
    }

    public final int a() {
        return this.f24109d;
    }

    public final int b() {
        return this.f24106a;
    }

    public final int c() {
        return this.f24108c;
    }

    public final int d() {
        return this.f24107b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return this.f24106a == g0Var.f24106a && this.f24107b == g0Var.f24107b && this.f24108c == g0Var.f24108c && this.f24109d == g0Var.f24109d;
    }

    public int hashCode() {
        return (((((this.f24106a * 31) + this.f24107b) * 31) + this.f24108c) * 31) + this.f24109d;
    }

    public String toString() {
        return "InsetsValues(left=" + this.f24106a + ", top=" + this.f24107b + ", right=" + this.f24108c + ", bottom=" + this.f24109d + ')';
    }
}
