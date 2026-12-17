package o7;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class j implements Runnable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final /* synthetic */ f f14901p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ k f14902q;

    j(k kVar, f fVar) {
        this.f14902q = kVar;
        this.f14901p = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (k.c(this.f14902q)) {
            try {
                k kVar = this.f14902q;
                if (k.b(kVar) != null) {
                    k.b(kVar).a(this.f14901p);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
