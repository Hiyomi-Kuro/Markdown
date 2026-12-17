package t6;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import java.util.UUID;
import k6.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class q implements k6.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f19414d = k6.k.f("WMFgUpdater");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u6.a f19415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final r6.a f19416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final s6.q f19417c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.c f19418p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ UUID f19419q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k6.e f19420r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Context f19421s;

        a(androidx.work.impl.utils.futures.c cVar, UUID uuid, k6.e eVar, Context context) {
            this.f19418p = cVar;
            this.f19419q = uuid;
            this.f19420r = eVar;
            this.f19421s = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!this.f19418p.isCancelled()) {
                    String string = this.f19419q.toString();
                    t.a aVarM = q.this.f19417c.m(string);
                    if (aVarM == null || aVarM.a()) {
                        throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                    q.this.f19416b.b(string, this.f19420r);
                    this.f19421s.startService(androidx.work.impl.foreground.a.a(this.f19421s, string, this.f19420r));
                }
                this.f19418p.p(null);
            } catch (Throwable th) {
                this.f19418p.q(th);
            }
        }
    }

    public q(WorkDatabase workDatabase, r6.a aVar, u6.a aVar2) {
        this.f19416b = aVar;
        this.f19415a = aVar2;
        this.f19417c = workDatabase.B();
    }

    @Override // k6.f
    public m8.a a(Context context, UUID uuid, k6.e eVar) {
        androidx.work.impl.utils.futures.c cVarT = androidx.work.impl.utils.futures.c.t();
        this.f19415a.b(new a(cVarT, uuid, eVar, context));
        return cVarT;
    }
}
