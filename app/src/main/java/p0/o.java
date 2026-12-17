package p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class o implements androidx.compose.ui.window.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k1.e f15680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f15681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f15682c = q1.e.f16606b.c();

    public o(k1.e eVar, q qVar) {
        this.f15680a = eVar;
        this.f15681b = qVar;
    }

    @Override // androidx.compose.ui.window.l
    public long a(f3.r rVar, long j10, f3.v vVar, long j11) {
        long jA = this.f15681b.a();
        if ((9223372034707292159L & jA) == 9205357640488583168L) {
            jA = this.f15682c;
        }
        this.f15682c = jA;
        return f3.p.k(f3.p.k(rVar.i(), f3.q.c(jA)), this.f15680a.a(j11, f3.t.f10015b.a(), vVar));
    }
}
