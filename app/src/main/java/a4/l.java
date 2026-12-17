package a4;

import android.os.Handler;
import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class l {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f72a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f73b;

        /* JADX INFO: renamed from: a4.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        private static class C0001a extends Thread {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private final int f74p;

            C0001a(Runnable runnable, String str, int i10) {
                super(runnable, str);
                this.f74p = i10;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.f74p);
                super.run();
            }
        }

        a(String str, int i10) {
            this.f72a = str;
            this.f73b = i10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0001a(runnable, this.f72a, this.f73b);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class b implements Executor {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final Handler f75p;

        b(Handler handler) {
            this.f75p = (Handler) e4.h.g(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.f75p.post((Runnable) e4.h.g(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f75p + " is shutting down");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class c implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private Callable f76p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private e4.a f77q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private Handler f78r;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class a implements Runnable {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ e4.a f79p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ Object f80q;

            a(e4.a aVar, Object obj) {
                this.f79p = aVar;
                this.f80q = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f79p.accept(this.f80q);
            }
        }

        c(Handler handler, Callable callable, e4.a aVar) {
            this.f76p = callable;
            this.f77q = aVar;
            this.f78r = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object objCall;
            try {
                objCall = this.f76p.call();
            } catch (Exception unused) {
                objCall = null;
            }
            this.f78r.post(new a(this.f77q, objCall));
        }
    }

    static ThreadPoolExecutor a(String str, int i10, int i11) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i11, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i10));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    static Executor b(Handler handler) {
        return new b(handler);
    }

    static void c(Executor executor, Callable callable, e4.a aVar) {
        executor.execute(new c(a4.b.a(), callable, aVar));
    }

    static Object d(ExecutorService executorService, Callable callable, int i10) throws InterruptedException {
        try {
            return executorService.submit(callable).get(i10, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            throw e10;
        } catch (ExecutionException e11) {
            throw new RuntimeException(e11);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
