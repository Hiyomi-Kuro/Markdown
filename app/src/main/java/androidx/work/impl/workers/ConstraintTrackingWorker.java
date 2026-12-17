package androidx.work.impl.workers;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import java.util.Collections;
import java.util.List;
import k6.k;
import l6.j;
import o6.c;
import o6.d;
import s6.p;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class ConstraintTrackingWorker extends ListenableWorker implements c {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f5967z = k.f("ConstraintTrkngWrkr");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private WorkerParameters f5968u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final Object f5969v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    volatile boolean f5970w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    androidx.work.impl.utils.futures.c f5971x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private ListenableWorker f5972y;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ConstraintTrackingWorker.this.u();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ m8.a f5974p;

        b(m8.a aVar) {
            this.f5974p = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (ConstraintTrackingWorker.this.f5969v) {
                try {
                    if (ConstraintTrackingWorker.this.f5970w) {
                        ConstraintTrackingWorker.this.t();
                    } else {
                        ConstraintTrackingWorker.this.f5971x.r(this.f5974p);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f5968u = workerParameters;
        this.f5969v = new Object();
        this.f5970w = false;
        this.f5971x = androidx.work.impl.utils.futures.c.t();
    }

    @Override // o6.c
    public void b(List list) {
        k.c().a(f5967z, String.format("Constraints changed for %s", list), new Throwable[0]);
        synchronized (this.f5969v) {
            this.f5970w = true;
        }
    }

    @Override // o6.c
    public void e(List list) {
    }

    @Override // androidx.work.ListenableWorker
    public u6.a h() {
        return j.m(a()).r();
    }

    @Override // androidx.work.ListenableWorker
    public boolean j() {
        ListenableWorker listenableWorker = this.f5972y;
        return listenableWorker != null && listenableWorker.j();
    }

    @Override // androidx.work.ListenableWorker
    public void m() {
        super.m();
        ListenableWorker listenableWorker = this.f5972y;
        if (listenableWorker == null || listenableWorker.k()) {
            return;
        }
        this.f5972y.q();
    }

    @Override // androidx.work.ListenableWorker
    public m8.a p() {
        c().execute(new a());
        return this.f5971x;
    }

    public WorkDatabase r() {
        return j.m(a()).q();
    }

    void s() {
        this.f5971x.p(ListenableWorker.a.a());
    }

    void t() {
        this.f5971x.p(ListenableWorker.a.b());
    }

    void u() {
        String strI = g().i("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
        if (TextUtils.isEmpty(strI)) {
            k.c().b(f5967z, "No worker to delegate to.", new Throwable[0]);
            s();
            return;
        }
        ListenableWorker listenableWorkerB = i().b(a(), strI, this.f5968u);
        this.f5972y = listenableWorkerB;
        if (listenableWorkerB == null) {
            k.c().a(f5967z, "No worker to delegate to.", new Throwable[0]);
            s();
            return;
        }
        p pVarN = r().B().n(f().toString());
        if (pVarN == null) {
            s();
            return;
        }
        d dVar = new d(a(), h(), this);
        dVar.d(Collections.singletonList(pVarN));
        if (!dVar.c(f().toString())) {
            k.c().a(f5967z, String.format("Constraints not met for delegate %s. Requesting retry.", strI), new Throwable[0]);
            t();
            return;
        }
        k.c().a(f5967z, String.format("Constraints met for delegate %s", strI), new Throwable[0]);
        try {
            m8.a aVarP = this.f5972y.p();
            aVarP.a(new b(aVarP), c());
        } catch (Throwable th) {
            k kVarC = k.c();
            String str = f5967z;
            kVarC.a(str, String.format("Delegated worker %s threw exception in startWork.", strI), th);
            synchronized (this.f5969v) {
                try {
                    if (this.f5970w) {
                        k.c().a(str, "Constraints were unmet, Retrying.", new Throwable[0]);
                        t();
                    } else {
                        s();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
