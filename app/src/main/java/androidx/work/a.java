package androidx.work;

import android.os.Build;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import k6.g;
import k6.i;
import k6.r;
import k6.w;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Executor f5804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Executor f5805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final w f5806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final i f5807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final r f5808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final String f5809f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f5810g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final int f5811h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f5812i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int f5813j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f5814k;

    /* JADX INFO: renamed from: androidx.work.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class ThreadFactoryC0091a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f5815a = new AtomicInteger(0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f5816b;

        ThreadFactoryC0091a(boolean z10) {
            this.f5816b = z10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, (this.f5816b ? "WM.task-" : "androidx.work-") + this.f5815a.incrementAndGet());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Executor f5818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        w f5819b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        i f5820c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Executor f5821d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        r f5822e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        String f5823f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f5824g = 4;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f5825h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f5826i = IntCompanionObject.MAX_VALUE;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f5827j = 20;

        public a a() {
            return new a(this);
        }
    }

    a(b bVar) {
        Executor executor = bVar.f5818a;
        if (executor == null) {
            this.f5804a = a(false);
        } else {
            this.f5804a = executor;
        }
        Executor executor2 = bVar.f5821d;
        if (executor2 == null) {
            this.f5814k = true;
            this.f5805b = a(true);
        } else {
            this.f5814k = false;
            this.f5805b = executor2;
        }
        w wVar = bVar.f5819b;
        if (wVar == null) {
            this.f5806c = w.c();
        } else {
            this.f5806c = wVar;
        }
        i iVar = bVar.f5820c;
        if (iVar == null) {
            this.f5807d = i.c();
        } else {
            this.f5807d = iVar;
        }
        r rVar = bVar.f5822e;
        if (rVar == null) {
            this.f5808e = new l6.a();
        } else {
            this.f5808e = rVar;
        }
        this.f5810g = bVar.f5824g;
        this.f5811h = bVar.f5825h;
        this.f5812i = bVar.f5826i;
        this.f5813j = bVar.f5827j;
        this.f5809f = bVar.f5823f;
    }

    private Executor a(boolean z10) {
        return Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), b(z10));
    }

    private ThreadFactory b(boolean z10) {
        return new ThreadFactoryC0091a(z10);
    }

    public String c() {
        return this.f5809f;
    }

    public g d() {
        return null;
    }

    public Executor e() {
        return this.f5804a;
    }

    public i f() {
        return this.f5807d;
    }

    public int g() {
        return this.f5812i;
    }

    public int h() {
        return Build.VERSION.SDK_INT == 23 ? this.f5813j / 2 : this.f5813j;
    }

    public int i() {
        return this.f5811h;
    }

    public int j() {
        return this.f5810g;
    }

    public r k() {
        return this.f5808e;
    }

    public Executor l() {
        return this.f5805b;
    }

    public w m() {
        return this.f5806c;
    }
}
