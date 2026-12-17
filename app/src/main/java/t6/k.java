package t6;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class k implements Executor {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Executor f19386q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile Runnable f19388s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ArrayDeque f19385p = new ArrayDeque();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object f19387r = new Object();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final k f19389p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final Runnable f19390q;

        a(k kVar, Runnable runnable) {
            this.f19389p = kVar;
            this.f19390q = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f19390q.run();
            } finally {
                this.f19389p.b();
            }
        }
    }

    public k(Executor executor) {
        this.f19386q = executor;
    }

    public boolean a() {
        boolean z10;
        synchronized (this.f19387r) {
            z10 = !this.f19385p.isEmpty();
        }
        return z10;
    }

    void b() {
        synchronized (this.f19387r) {
            try {
                Runnable runnable = (Runnable) this.f19385p.poll();
                this.f19388s = runnable;
                if (runnable != null) {
                    this.f19386q.execute(this.f19388s);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        synchronized (this.f19387r) {
            try {
                this.f19385p.add(new a(this, runnable));
                if (this.f19388s == null) {
                    b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
