package w;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e2.c f21148a = new e2.c(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e2.c f21149b = new e2.c(true);

    public final void a(long j10, long j11) {
        this.f21148a.a(j10, Float.intBitsToFloat((int) (j11 >> 32)));
        this.f21149b.a(j10, Float.intBitsToFloat((int) (j11 & 4294967295L)));
    }

    public final long b() {
        return f3.b0.a(this.f21148a.d(Float.MAX_VALUE), this.f21149b.d(Float.MAX_VALUE));
    }
}
