package t6;

import android.content.Context;
import androidx.work.ListenableWorker;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class p implements Runnable {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final String f19403v = k6.k.f("WorkForegroundRunnable");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final androidx.work.impl.utils.futures.c f19404p = androidx.work.impl.utils.futures.c.t();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final Context f19405q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final s6.p f19406r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final ListenableWorker f19407s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final k6.f f19408t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final u6.a f19409u;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.c f19410p;

        a(androidx.work.impl.utils.futures.c cVar) {
            this.f19410p = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f19410p.r(p.this.f19407s.d());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.c f19412p;

        b(androidx.work.impl.utils.futures.c cVar) {
            this.f19412p = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                k6.e eVar = (k6.e) this.f19412p.get();
                if (eVar == null) {
                    throw new IllegalStateException(String.format("Worker was marked important (%s) but did not provide ForegroundInfo", p.this.f19406r.f18221c));
                }
                k6.k.c().a(p.f19403v, String.format("Updating notification for %s", p.this.f19406r.f18221c), new Throwable[0]);
                p.this.f19407s.n(true);
                p pVar = p.this;
                pVar.f19404p.r(pVar.f19408t.a(pVar.f19405q, pVar.f19407s.f(), eVar));
            } catch (Throwable th) {
                p.this.f19404p.q(th);
            }
        }
    }

    public p(Context context, s6.p pVar, ListenableWorker listenableWorker, k6.f fVar, u6.a aVar) {
        this.f19405q = context;
        this.f19406r = pVar;
        this.f19407s = listenableWorker;
        this.f19408t = fVar;
        this.f19409u = aVar;
    }

    public m8.a a() {
        return this.f19404p;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!this.f19406r.f18235q || z3.a.b()) {
            this.f19404p.p(null);
            return;
        }
        androidx.work.impl.utils.futures.c cVarT = androidx.work.impl.utils.futures.c.t();
        this.f19409u.a().execute(new a(cVarT));
        cVarT.a(new b(cVarT), this.f19409u.a());
    }
}
