package d2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f9069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f9070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f9071c;

    public /* synthetic */ e(long j10, long j11, long j12, m9.k kVar) {
        this(j10, j11, j12);
    }

    public final long a() {
        return this.f9071c;
    }

    public final long b() {
        return this.f9070b;
    }

    public final long c() {
        return this.f9069a;
    }

    public String toString() {
        return "HistoricalChange(uptimeMillis=" + this.f9069a + ", position=" + ((Object) q1.e.s(this.f9070b)) + ')';
    }

    public /* synthetic */ e(long j10, long j11, m9.k kVar) {
        this(j10, j11);
    }

    private e(long j10, long j11) {
        this.f9069a = j10;
        this.f9070b = j11;
        this.f9071c = q1.e.f16606b.c();
    }

    private e(long j10, long j11, long j12) {
        this(j10, j11, (m9.k) null);
        this.f9071c = j12;
    }
}
