package o7;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class n implements Runnable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final /* synthetic */ f f14911p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ o f14912q;

    n(o oVar, f fVar) {
        this.f14912q = oVar;
        this.f14911p = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (o.c(this.f14912q)) {
            try {
                o oVar = this.f14912q;
                if (o.b(oVar) != null) {
                    o.b(oVar).a(this.f14911p.e());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
