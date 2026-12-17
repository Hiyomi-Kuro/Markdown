package oc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class q2 extends tc.b0 implements Runnable {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f15019t;

    public q2(long j10, c9.e eVar) {
        super(eVar.getContext(), eVar);
        this.f15019t = j10;
    }

    @Override // oc.a, oc.x1
    public String I0() {
        return super.I0() + "(timeMillis=" + this.f15019t + ')';
    }

    @Override // java.lang.Runnable
    public void run() {
        a0(r2.a(this.f15019t, t0.d(getContext()), this));
    }
}
