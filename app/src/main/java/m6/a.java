package m6;

import java.util.HashMap;
import java.util.Map;
import k6.k;
import k6.r;
import s6.p;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f14374d = k.f("DelayedWorkTracker");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f14375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r f14376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f14377c = new HashMap();

    /* JADX INFO: renamed from: m6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class RunnableC0268a implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ p f14378p;

        RunnableC0268a(p pVar) {
            this.f14378p = pVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            k.c().a(a.f14374d, String.format("Scheduling work %s", this.f14378p.f18219a), new Throwable[0]);
            a.this.f14375a.f(this.f14378p);
        }
    }

    public a(b bVar, r rVar) {
        this.f14375a = bVar;
        this.f14376b = rVar;
    }

    public void a(p pVar) {
        Runnable runnable = (Runnable) this.f14377c.remove(pVar.f18219a);
        if (runnable != null) {
            this.f14376b.b(runnable);
        }
        RunnableC0268a runnableC0268a = new RunnableC0268a(pVar);
        this.f14377c.put(pVar.f18219a, runnableC0268a);
        this.f14376b.a(pVar.a() - System.currentTimeMillis(), runnableC0268a);
    }

    public void b(String str) {
        Runnable runnable = (Runnable) this.f14377c.remove(str);
        if (runnable != null) {
            this.f14376b.b(runnable);
        }
    }
}
