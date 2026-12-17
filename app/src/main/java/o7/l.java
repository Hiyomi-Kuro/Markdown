package o7;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class l implements Runnable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final /* synthetic */ f f14906p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ m f14907q;

    l(m mVar, f fVar) {
        this.f14907q = mVar;
        this.f14906p = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (m.c(this.f14907q)) {
            try {
                m mVar = this.f14907q;
                if (m.b(mVar) != null) {
                    m.b(mVar).a((Exception) l7.b.a(this.f14906p.d()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
