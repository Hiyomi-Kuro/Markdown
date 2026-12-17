package androidx.work;

import android.content.Context;
import androidx.work.impl.utils.futures.c;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class Worker extends ListenableWorker {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    c f5789u;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Worker.this.f5789u.p(Worker.this.r());
            } catch (Throwable th) {
                Worker.this.f5789u.q(th);
            }
        }
    }

    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.ListenableWorker
    public final m8.a p() {
        this.f5789u = c.t();
        c().execute(new a());
        return this.f5789u;
    }

    public abstract ListenableWorker.a r();
}
