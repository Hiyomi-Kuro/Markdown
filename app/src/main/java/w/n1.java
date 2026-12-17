package w;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o0 f21267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f21268b;

    public /* synthetic */ n1(o0 o0Var, long j10, m9.k kVar) {
        this(o0Var, j10);
    }

    private final long b(float f10) {
        if (this.f21267a == null) {
            long j10 = this.f21268b;
            return q1.e.p(this.f21268b, q1.e.r(q1.e.h(j10, q1.e.k(j10)), f10));
        }
        float fD = d(this.f21268b) - (Math.signum(d(this.f21268b)) * f10);
        float fC = c(this.f21268b);
        if (this.f21267a == o0.Horizontal) {
            return q1.e.e((((long) Float.floatToRawIntBits(fD)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fC))));
        }
        return q1.e.e((((long) Float.floatToRawIntBits(fC)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fD))));
    }

    public final long a(d2.d0 d0Var, float f10) {
        long jQ = q1.e.q(this.f21268b, q1.e.p(d0Var.h(), d0Var.k()));
        this.f21268b = jQ;
        return (this.f21267a == null ? q1.e.k(jQ) : Math.abs(d(jQ))) >= f10 ? b(f10) : q1.e.f16606b.b();
    }

    public final float c(long j10) {
        return Float.intBitsToFloat((int) (this.f21267a == o0.Horizontal ? j10 & 4294967295L : j10 >> 32));
    }

    public final float d(long j10) {
        return Float.intBitsToFloat((int) (this.f21267a == o0.Horizontal ? j10 >> 32 : j10 & 4294967295L));
    }

    public final void e() {
        this.f21268b = q1.e.f16606b.c();
    }

    private n1(o0 o0Var, long j10) {
        this.f21267a = o0Var;
        this.f21268b = j10;
    }
}
