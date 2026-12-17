package t0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f18508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f18509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f18510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f18511d;

    public /* synthetic */ g0(long j10, long j11, long j12, long j13, m9.k kVar) {
        this(j10, j11, j12, j13);
    }

    public static /* synthetic */ g0 d(g0 g0Var, long j10, long j11, long j12, long j13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = g0Var.f18508a;
        }
        long j14 = j10;
        if ((i10 & 2) != 0) {
            j11 = g0Var.f18509b;
        }
        long j15 = j11;
        if ((i10 & 4) != 0) {
            j12 = g0Var.f18510c;
        }
        return g0Var.c(j14, j15, j12, (i10 & 8) != 0 ? g0Var.f18511d : j13);
    }

    public final long a(boolean z10) {
        return z10 ? this.f18508a : this.f18510c;
    }

    public final long b(boolean z10) {
        return z10 ? this.f18509b : this.f18511d;
    }

    public final g0 c(long j10, long j11, long j12, long j13) {
        return new g0(j10 != 16 ? j10 : this.f18508a, j11 != 16 ? j11 : this.f18509b, j12 != 16 ? j12 : this.f18510c, j13 != 16 ? j13 : this.f18511d, null);
    }

    public final long e() {
        return this.f18509b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return r1.o1.m(this.f18508a, g0Var.f18508a) && r1.o1.m(this.f18509b, g0Var.f18509b) && r1.o1.m(this.f18510c, g0Var.f18510c) && r1.o1.m(this.f18511d, g0Var.f18511d);
    }

    public int hashCode() {
        return (((((r1.o1.s(this.f18508a) * 31) + r1.o1.s(this.f18509b)) * 31) + r1.o1.s(this.f18510c)) * 31) + r1.o1.s(this.f18511d);
    }

    private g0(long j10, long j11, long j12, long j13) {
        this.f18508a = j10;
        this.f18509b = j11;
        this.f18510c = j12;
        this.f18511d = j13;
    }
}
