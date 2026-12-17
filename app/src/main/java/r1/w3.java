package r1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class w3 extends d1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f17227c;

    public /* synthetic */ w3(long j10, m9.k kVar) {
        this(j10);
    }

    @Override // r1.d1
    public void a(long j10, g3 g3Var, float f10) {
        long jK;
        g3Var.e(1.0f);
        if (f10 == 1.0f) {
            jK = this.f17227c;
        } else {
            long j11 = this.f17227c;
            jK = o1.k(j11, o1.n(j11) * f10, 0.0f, 0.0f, 0.0f, 14, null);
        }
        g3Var.v(jK);
        if (g3Var.n() != null) {
            g3Var.m(null);
        }
    }

    public final long b() {
        return this.f17227c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w3) && o1.m(this.f17227c, ((w3) obj).f17227c);
    }

    public int hashCode() {
        return o1.s(this.f17227c);
    }

    public String toString() {
        return "SolidColor(value=" + ((Object) o1.t(this.f17227c)) + ')';
    }

    private w3(long j10) {
        super(null);
        this.f17227c = j10;
    }
}
