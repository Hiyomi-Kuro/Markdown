package t6;

import androidx.work.impl.WorkDatabase;
import k6.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class n implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f19397s = k6.k.f("StopWorkRunnable");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final l6.j f19398p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f19399q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f19400r;

    public n(l6.j jVar, String str, boolean z10) {
        this.f19398p = jVar;
        this.f19399q = str;
        this.f19400r = z10;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zO;
        WorkDatabase workDatabaseQ = this.f19398p.q();
        l6.d dVarO = this.f19398p.o();
        s6.q qVarB = workDatabaseQ.B();
        workDatabaseQ.c();
        try {
            boolean zH = dVarO.h(this.f19399q);
            if (this.f19400r) {
                zO = this.f19398p.o().n(this.f19399q);
            } else {
                if (!zH && qVarB.m(this.f19399q) == t.a.RUNNING) {
                    qVarB.l(t.a.ENQUEUED, this.f19399q);
                }
                zO = this.f19398p.o().o(this.f19399q);
            }
            k6.k.c().a(f19397s, String.format("StopWorkRunnable for %s; Processor.stopWork = %s", this.f19399q, Boolean.valueOf(zO)), new Throwable[0]);
            workDatabaseQ.r();
        } finally {
            workDatabaseQ.g();
        }
    }
}
