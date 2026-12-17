package oc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class h2 extends w1 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final n f14983t;

    public h2(n nVar) {
        this.f14983t = nVar;
    }

    @Override // oc.n1
    public void c(Throwable th) {
        Object objT0 = w().t0();
        if (objT0 instanceof a0) {
            n nVar = this.f14983t;
            y8.x.a aVar = y8.x.f23732q;
            nVar.o(y8.x.b(y8.y.a(((a0) objT0).f14941a)));
        } else {
            n nVar2 = this.f14983t;
            y8.x.a aVar2 = y8.x.f23732q;
            nVar2.o(y8.x.b(y1.h(objT0)));
        }
    }
}
