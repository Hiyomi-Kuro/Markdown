package t6;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f19426f = k6.k.f("WorkTimer");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadFactory f19427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f19428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map f19429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Map f19430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Object f19431e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f19432a = 0;

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
            threadNewThread.setName("WorkManager-WorkTimer-thread-" + this.f19432a);
            this.f19432a = this.f19432a + 1;
            return threadNewThread;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface b {
        void a(String str);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class c implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final s f19434p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final String f19435q;

        c(s sVar, String str) {
            this.f19434p = sVar;
            this.f19435q = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f19434p.f19431e) {
                try {
                    if (((c) this.f19434p.f19429c.remove(this.f19435q)) != null) {
                        b bVar = (b) this.f19434p.f19430d.remove(this.f19435q);
                        if (bVar != null) {
                            bVar.a(this.f19435q);
                        }
                    } else {
                        k6.k.c().a("WrkTimerRunnable", String.format("Timer with %s is already marked as complete.", this.f19435q), new Throwable[0]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public s() {
        a aVar = new a();
        this.f19427a = aVar;
        this.f19429c = new HashMap();
        this.f19430d = new HashMap();
        this.f19431e = new Object();
        this.f19428b = Executors.newSingleThreadScheduledExecutor(aVar);
    }

    public void a() {
        if (this.f19428b.isShutdown()) {
            return;
        }
        this.f19428b.shutdownNow();
    }

    public void b(String str, long j10, b bVar) {
        synchronized (this.f19431e) {
            k6.k.c().a(f19426f, String.format("Starting timer for %s", str), new Throwable[0]);
            c(str);
            c cVar = new c(this, str);
            this.f19429c.put(str, cVar);
            this.f19430d.put(str, bVar);
            this.f19428b.schedule(cVar, j10, TimeUnit.MILLISECONDS);
        }
    }

    public void c(String str) {
        synchronized (this.f19431e) {
            try {
                if (((c) this.f19429c.remove(str)) != null) {
                    k6.k.c().a(f19426f, String.format("Stopping timer for %s", str), new Throwable[0]);
                    this.f19430d.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
