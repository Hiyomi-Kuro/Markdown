package k6;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import oc.q1;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements m8.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final q1 f13300p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final androidx.work.impl.utils.futures.c f13301q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.l {
        final j q;

        a(j jVar) {
            super(1);
            this.q = jVar;
        }

        public final void a(Throwable th) {
            if (th == null) {
                if (!this.q.f13301q.isDone()) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            } else {
                if (th instanceof CancellationException) {
                    this.q.f13301q.cancel(true);
                    return;
                }
                androidx.work.impl.utils.futures.c cVar = this.q.f13301q;
                Throwable cause = th.getCause();
                if (cause != null) {
                    th = cause;
                }
                cVar.q(th);
            }
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((Throwable) obj);
            return n0.f23721a;
        }
    }

    public j(q1 q1Var, androidx.work.impl.utils.futures.c cVar) {
        m9.t.e(q1Var, "job");
        m9.t.e(cVar, "underlying");
        this.f13300p = q1Var;
        this.f13301q = cVar;
        q1Var.V(new a(this));
    }

    @Override // m8.a
    public void a(Runnable runnable, Executor executor) {
        this.f13301q.a(runnable, executor);
    }

    public final void c(Object obj) {
        this.f13301q.p(obj);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return this.f13301q.cancel(z10);
    }

    @Override // java.util.concurrent.Future
    public Object get() throws InterruptedException, java.util.concurrent.ExecutionException {
        return this.f13301q.get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f13301q.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f13301q.isDone();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) throws InterruptedException, java.util.concurrent.ExecutionException, java.util.concurrent.TimeoutException {
        return this.f13301q.get(j10, timeUnit);
    }

    private static androidx.work.impl.utils.futures.c createDefaultFuture() {
        androidx.work.impl.utils.futures.c cVar = androidx.work.impl.utils.futures.c.t();
        m9.t.d(cVar, "create()");
        return cVar;
    }

    public /* synthetic */ j(q1 q1Var, androidx.work.impl.utils.futures.c cVar, int i10, m9.k kVar) {
        this(q1Var, (i10 & 2) != 0 ? createDefaultFuture() : cVar);
    }
}
