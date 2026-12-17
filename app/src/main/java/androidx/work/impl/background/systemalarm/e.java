package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k6.k;
import l6.j;
import t6.o;
import t6.s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class e implements l6.b {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final String f5881z = k.f("SystemAlarmDispatcher");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final Context f5882p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final u6.a f5883q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final s f5884r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final l6.d f5885s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final j f5886t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final androidx.work.impl.background.systemalarm.b f5887u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Handler f5888v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final List f5889w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    Intent f5890x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private c f5891y;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e eVar;
            d dVar;
            synchronized (e.this.f5889w) {
                e eVar2 = e.this;
                eVar2.f5890x = (Intent) eVar2.f5889w.get(0);
            }
            Intent intent = e.this.f5890x;
            if (intent != null) {
                String action = intent.getAction();
                int intExtra = e.this.f5890x.getIntExtra("KEY_START_ID", 0);
                k kVarC = k.c();
                String str = e.f5881z;
                kVarC.a(str, String.format("Processing command %s, %s", e.this.f5890x, Integer.valueOf(intExtra)), new Throwable[0]);
                PowerManager.WakeLock wakeLockB = o.b(e.this.f5882p, String.format("%s (%s)", action, Integer.valueOf(intExtra)));
                try {
                    k.c().a(str, String.format("Acquiring operation wake lock (%s) %s", action, wakeLockB), new Throwable[0]);
                    wakeLockB.acquire();
                    e eVar3 = e.this;
                    eVar3.f5887u.p(eVar3.f5890x, intExtra, eVar3);
                    k.c().a(str, String.format("Releasing operation wake lock (%s) %s", action, wakeLockB), new Throwable[0]);
                    wakeLockB.release();
                    eVar = e.this;
                    dVar = new d(eVar);
                } catch (Throwable th) {
                    try {
                        k kVarC2 = k.c();
                        String str2 = e.f5881z;
                        kVarC2.b(str2, "Unexpected error in onHandleIntent", th);
                        k.c().a(str2, String.format("Releasing operation wake lock (%s) %s", action, wakeLockB), new Throwable[0]);
                        wakeLockB.release();
                        eVar = e.this;
                        dVar = new d(eVar);
                    } catch (Throwable th2) {
                        k.c().a(e.f5881z, String.format("Releasing operation wake lock (%s) %s", action, wakeLockB), new Throwable[0]);
                        wakeLockB.release();
                        e eVar4 = e.this;
                        eVar4.k(new d(eVar4));
                        throw th2;
                    }
                }
                eVar.k(dVar);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final e f5893p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Intent f5894q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final int f5895r;

        b(e eVar, Intent intent, int i10) {
            this.f5893p = eVar;
            this.f5894q = intent;
            this.f5895r = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5893p.a(this.f5894q, this.f5895r);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    interface c {
        void a();
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class d implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final e f5896p;

        d(e eVar) {
            this.f5896p = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5896p.d();
        }
    }

    e(Context context) {
        this(context, null, null);
    }

    private void b() {
        if (this.f5888v.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    private boolean i(String str) {
        b();
        synchronized (this.f5889w) {
            try {
                Iterator it = this.f5889w.iterator();
                while (it.hasNext()) {
                    if (str.equals(((Intent) it.next()).getAction())) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void l() {
        b();
        PowerManager.WakeLock wakeLockB = o.b(this.f5882p, "ProcessCommand");
        try {
            wakeLockB.acquire();
            this.f5886t.r().b(new a());
        } finally {
            wakeLockB.release();
        }
    }

    public boolean a(Intent intent, int i10) {
        k kVarC = k.c();
        String str = f5881z;
        kVarC.a(str, String.format("Adding command %s (%s)", intent, Integer.valueOf(i10)), new Throwable[0]);
        b();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            k.c().h(str, "Unknown command. Ignoring", new Throwable[0]);
            return false;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && i("ACTION_CONSTRAINTS_CHANGED")) {
            return false;
        }
        intent.putExtra("KEY_START_ID", i10);
        synchronized (this.f5889w) {
            try {
                boolean zIsEmpty = this.f5889w.isEmpty();
                this.f5889w.add(intent);
                if (zIsEmpty) {
                    l();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    @Override // l6.b
    public void c(String str, boolean z10) {
        k(new b(this, androidx.work.impl.background.systemalarm.b.d(this.f5882p, str, z10), 0));
    }

    void d() {
        k kVarC = k.c();
        String str = f5881z;
        kVarC.a(str, "Checking if commands are complete.", new Throwable[0]);
        b();
        synchronized (this.f5889w) {
            try {
                if (this.f5890x != null) {
                    k.c().a(str, String.format("Removing command %s", this.f5890x), new Throwable[0]);
                    if (!((Intent) this.f5889w.remove(0)).equals(this.f5890x)) {
                        throw new IllegalStateException("Dequeue-d command is not the first.");
                    }
                    this.f5890x = null;
                }
                t6.k kVarC2 = this.f5883q.c();
                if (!this.f5887u.o() && this.f5889w.isEmpty() && !kVarC2.a()) {
                    k.c().a(str, "No more commands & intents.", new Throwable[0]);
                    c cVar = this.f5891y;
                    if (cVar != null) {
                        cVar.a();
                    }
                } else if (!this.f5889w.isEmpty()) {
                    l();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    l6.d e() {
        return this.f5885s;
    }

    u6.a f() {
        return this.f5883q;
    }

    j g() {
        return this.f5886t;
    }

    s h() {
        return this.f5884r;
    }

    void j() {
        k.c().a(f5881z, "Destroying SystemAlarmDispatcher", new Throwable[0]);
        this.f5885s.i(this);
        this.f5884r.a();
        this.f5891y = null;
    }

    void k(Runnable runnable) {
        this.f5888v.post(runnable);
    }

    void m(c cVar) {
        if (this.f5891y != null) {
            k.c().b(f5881z, "A completion listener for SystemAlarmDispatcher already exists.", new Throwable[0]);
        } else {
            this.f5891y = cVar;
        }
    }

    e(Context context, l6.d dVar, j jVar) {
        Context applicationContext = context.getApplicationContext();
        this.f5882p = applicationContext;
        this.f5887u = new androidx.work.impl.background.systemalarm.b(applicationContext);
        this.f5884r = new s();
        jVar = jVar == null ? j.m(context) : jVar;
        this.f5886t = jVar;
        dVar = dVar == null ? jVar.o() : dVar;
        this.f5885s = dVar;
        this.f5883q = jVar.r();
        dVar.d(this);
        this.f5889w = new ArrayList();
        this.f5890x = null;
        this.f5888v = new Handler(Looper.getMainLooper());
    }
}
