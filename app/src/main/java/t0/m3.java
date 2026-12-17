package t0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class m3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f18793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f18794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f18795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f18796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f18797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f18798f;

    public /* synthetic */ m3(long j10, long j11, long j12, long j13, long j14, long j15, m9.k kVar) {
        this(j10, j11, j12, j13, j14, j15);
    }

    public final long a(float f10) {
        return r1.p1.h(this.f18793a, this.f18794b, s.h0.c().a(f10));
    }

    public final long b() {
        return this.f18797e;
    }

    public final long c() {
        return this.f18795c;
    }

    public final long d() {
        return this.f18798f;
    }

    public final long e() {
        return this.f18796d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof m3)) {
            return false;
        }
        m3 m3Var = (m3) obj;
        return r1.o1.m(this.f18793a, m3Var.f18793a) && r1.o1.m(this.f18794b, m3Var.f18794b) && r1.o1.m(this.f18795c, m3Var.f18795c) && r1.o1.m(this.f18796d, m3Var.f18796d) && r1.o1.m(this.f18797e, m3Var.f18797e) && r1.o1.m(this.f18798f, m3Var.f18798f);
    }

    public int hashCode() {
        return (((((((((r1.o1.s(this.f18793a) * 31) + r1.o1.s(this.f18794b)) * 31) + r1.o1.s(this.f18795c)) * 31) + r1.o1.s(this.f18796d)) * 31) + r1.o1.s(this.f18797e)) * 31) + r1.o1.s(this.f18798f);
    }

    private m3(long j10, long j11, long j12, long j13, long j14, long j15) {
        this.f18793a = j10;
        this.f18794b = j11;
        this.f18795c = j12;
        this.f18796d = j13;
        this.f18797e = j14;
        this.f18798f = j15;
    }
}
