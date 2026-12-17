package s1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f18054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f18055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final double f18056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double f18057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final double f18058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final double f18059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final double f18060g;

    public h0(double d10, double d11, double d12, double d13, double d14, double d15, double d16) {
        this.f18054a = d10;
        this.f18055b = d11;
        this.f18056c = d12;
        this.f18057d = d13;
        this.f18058e = d14;
        this.f18059f = d15;
        this.f18060g = d16;
        if (Double.isNaN(d11) || Double.isNaN(d12) || Double.isNaN(d13) || Double.isNaN(d14) || Double.isNaN(d15) || Double.isNaN(d16) || Double.isNaN(d10)) {
            throw new IllegalArgumentException("Parameters cannot be NaN");
        }
        if (i0.b(d10)) {
            return;
        }
        if (d14 < 0.0d || d14 > 1.0d) {
            throw new IllegalArgumentException("Parameter d must be in the range [0..1], was " + d14);
        }
        if (d14 == 0.0d && (d11 == 0.0d || d10 == 0.0d)) {
            throw new IllegalArgumentException("Parameter a or g is zero, the transfer function is constant");
        }
        if (d14 >= 1.0d && d13 == 0.0d) {
            throw new IllegalArgumentException("Parameter c is zero, the transfer function is constant");
        }
        if ((d11 == 0.0d || d10 == 0.0d) && d13 == 0.0d) {
            throw new IllegalArgumentException("Parameter a or g is zero, and c is zero, the transfer function is constant");
        }
        if (d13 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be increasing");
        }
        if (d11 < 0.0d || d10 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be positive or increasing");
        }
    }

    public final double a() {
        return this.f18055b;
    }

    public final double b() {
        return this.f18056c;
    }

    public final double c() {
        return this.f18057d;
    }

    public final double d() {
        return this.f18058e;
    }

    public final double e() {
        return this.f18059f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return Double.compare(this.f18054a, h0Var.f18054a) == 0 && Double.compare(this.f18055b, h0Var.f18055b) == 0 && Double.compare(this.f18056c, h0Var.f18056c) == 0 && Double.compare(this.f18057d, h0Var.f18057d) == 0 && Double.compare(this.f18058e, h0Var.f18058e) == 0 && Double.compare(this.f18059f, h0Var.f18059f) == 0 && Double.compare(this.f18060g, h0Var.f18060g) == 0;
    }

    public final double f() {
        return this.f18060g;
    }

    public final double g() {
        return this.f18054a;
    }

    public final boolean h() {
        return this.f18054a == -3.0d;
    }

    public int hashCode() {
        return (((((((((((g0.a(this.f18054a) * 31) + g0.a(this.f18055b)) * 31) + g0.a(this.f18056c)) * 31) + g0.a(this.f18057d)) * 31) + g0.a(this.f18058e)) * 31) + g0.a(this.f18059f)) * 31) + g0.a(this.f18060g);
    }

    public final boolean i() {
        return this.f18054a == -2.0d;
    }

    public String toString() {
        return "TransferParameters(gamma=" + this.f18054a + ", a=" + this.f18055b + ", b=" + this.f18056c + ", c=" + this.f18057d + ", d=" + this.f18058e + ", e=" + this.f18059f + ", f=" + this.f18060g + ')';
    }

    public /* synthetic */ h0(double d10, double d11, double d12, double d13, double d14, double d15, double d16, int i10, m9.k kVar) {
        this(d10, d11, d12, d13, d14, (i10 & 32) != 0 ? 0.0d : d15, (i10 & 64) != 0 ? 0.0d : d16);
    }
}
