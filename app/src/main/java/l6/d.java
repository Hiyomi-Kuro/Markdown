package l6;

import android.content.Context;
import android.os.PowerManager;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import t6.o;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class d implements b, r6.a {
    private static final String A = k6.k.f("Processor");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Context f13827q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private androidx.work.a f13828r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private u6.a f13829s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private WorkDatabase f13830t;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private List f13833w;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Map f13832v = new HashMap();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Map f13831u = new HashMap();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Set f13834x = new HashSet();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final List f13835y = new ArrayList();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private PowerManager.WakeLock f13826p = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Object f13836z = new Object();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class a implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private b f13837p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private String f13838q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private m8.a f13839r;

        a(b bVar, String str, m8.a aVar) {
            this.f13837p = bVar;
            this.f13838q = str;
            this.f13839r = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zBooleanValue;
            try {
                zBooleanValue = ((Boolean) this.f13839r.get()).booleanValue();
            } catch (InterruptedException | ExecutionException unused) {
                zBooleanValue = true;
            }
            this.f13837p.c(this.f13838q, zBooleanValue);
        }
    }

    public d(Context context, androidx.work.a aVar, u6.a aVar2, WorkDatabase workDatabase, List list) {
        this.f13827q = context;
        this.f13828r = aVar;
        this.f13829s = aVar2;
        this.f13830t = workDatabase;
        this.f13833w = list;
    }

    private static boolean e(String str, k kVar) {
        if (kVar == null) {
            k6.k.c().a(A, String.format("WorkerWrapper could not be found for %s", str), new Throwable[0]);
            return false;
        }
        kVar.d();
        k6.k.c().a(A, String.format("WorkerWrapper interrupted for %s", str), new Throwable[0]);
        return true;
    }

    private void m() {
        synchronized (this.f13836z) {
            try {
                if (this.f13831u.isEmpty()) {
                    try {
                        this.f13827q.startService(androidx.work.impl.foreground.a.f(this.f13827q));
                    } catch (Throwable th) {
                        k6.k.c().b(A, "Unable to stop foreground service", th);
                    }
                    PowerManager.WakeLock wakeLock = this.f13826p;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.f13826p = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // r6.a
    public void a(String str) {
        synchronized (this.f13836z) {
            this.f13831u.remove(str);
            m();
        }
    }

    @Override // r6.a
    public void b(String str, k6.e eVar) {
        synchronized (this.f13836z) {
            try {
                k6.k.c().d(A, String.format("Moving WorkSpec (%s) to the foreground", str), new Throwable[0]);
                k kVar = (k) this.f13832v.remove(str);
                if (kVar != null) {
                    if (this.f13826p == null) {
                        PowerManager.WakeLock wakeLockB = o.b(this.f13827q, "ProcessorForegroundLck");
                        this.f13826p = wakeLockB;
                        wakeLockB.acquire();
                    }
                    this.f13831u.put(str, kVar);
                    r3.a.i(this.f13827q, androidx.work.impl.foreground.a.d(this.f13827q, str, eVar));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // l6.b
    public void c(String str, boolean z10) {
        synchronized (this.f13836z) {
            try {
                this.f13832v.remove(str);
                k6.k.c().a(A, String.format("%s %s executed; reschedule = %s", getClass().getSimpleName(), str, Boolean.valueOf(z10)), new Throwable[0]);
                Iterator it = this.f13835y.iterator();
                while (it.hasNext()) {
                    ((b) it.next()).c(str, z10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(b bVar) {
        synchronized (this.f13836z) {
            this.f13835y.add(bVar);
        }
    }

    public boolean f(String str) {
        boolean zContains;
        synchronized (this.f13836z) {
            zContains = this.f13834x.contains(str);
        }
        return zContains;
    }

    public boolean g(String str) {
        boolean z10;
        synchronized (this.f13836z) {
            try {
                z10 = this.f13832v.containsKey(str) || this.f13831u.containsKey(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    public boolean h(String str) {
        boolean zContainsKey;
        synchronized (this.f13836z) {
            zContainsKey = this.f13831u.containsKey(str);
        }
        return zContainsKey;
    }

    public void i(b bVar) {
        synchronized (this.f13836z) {
            this.f13835y.remove(bVar);
        }
    }

    public boolean j(String str) {
        return k(str, null);
    }

    public boolean k(String str, WorkerParameters.a aVar) {
        synchronized (this.f13836z) {
            if (!g(str)) {
                k kVarA = new k.c(this.f13827q, this.f13828r, this.f13829s, this, this.f13830t, str).c(this.f13833w).b(aVar).a();
                m8.a aVarB = kVarA.b();
                aVarB.a(new a(this, str, aVarB), this.f13829s.a());
                this.f13832v.put(str, kVarA);
                this.f13829s.c().execute(kVarA);
                k6.k.c().a(A, String.format("%s: processing %s", getClass().getSimpleName(), str), new Throwable[0]);
                return true;
            }
            k6.k.c().a(A, String.format("Work %s is already enqueued for processing", str), new Throwable[0]);
            return false;
        }
    }

    public boolean l(String str) {
        boolean zE;
        synchronized (this.f13836z) {
            try {
                boolean z10 = true;
                k6.k.c().a(A, String.format("Processor cancelling %s", str), new Throwable[0]);
                this.f13834x.add(str);
                k kVar = (k) this.f13831u.remove(str);
                if (kVar == null) {
                    z10 = false;
                }
                if (kVar == null) {
                    kVar = (k) this.f13832v.remove(str);
                }
                zE = e(str, kVar);
                if (z10) {
                    m();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zE;
    }

    public boolean n(String str) {
        boolean zE;
        synchronized (this.f13836z) {
            k6.k.c().a(A, String.format("Processor stopping foreground work %s", str), new Throwable[0]);
            zE = e(str, (k) this.f13831u.remove(str));
        }
        return zE;
    }

    public boolean o(String str) {
        boolean zE;
        synchronized (this.f13836z) {
            k6.k.c().a(A, String.format("Processor stopping background work %s", str), new Throwable[0]);
            zE = e(str, (k) this.f13832v.remove(str));
        }
        return zE;
    }
}
