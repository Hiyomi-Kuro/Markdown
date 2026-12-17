package androidx.room;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class l implements Executor {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Executor f5648p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ArrayDeque f5649q = new ArrayDeque();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Runnable f5650r;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Runnable f5651p;

        a(Runnable runnable) {
            this.f5651p = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f5651p.run();
            } finally {
                l.this.a();
            }
        }
    }

    l(Executor executor) {
        this.f5648p = executor;
    }

    synchronized void a() {
        Runnable runnable = (Runnable) this.f5649q.poll();
        this.f5650r = runnable;
        if (runnable != null) {
            this.f5648p.execute(runnable);
        }
    }

    @Override // java.util.concurrent.Executor
    public synchronized void execute(Runnable runnable) {
        this.f5649q.offer(new a(runnable));
        if (this.f5650r == null) {
            a();
        }
    }
}
