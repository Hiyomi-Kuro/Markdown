package l6;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Build;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.ForceStopRunnable;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import k6.n;
import k6.q;
import k6.u;
import n6.l;
import t6.m;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class j extends u {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f13853j = k6.k.f("WorkManagerImpl");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static j f13854k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static j f13855l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Object f13856m = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f13857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.work.a f13858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WorkDatabase f13859c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private u6.a f13860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List f13861e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f13862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private t6.h f13863g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f13864h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private BroadcastReceiver.PendingResult f13865i;

    public j(Context context, androidx.work.a aVar, u6.a aVar2) {
        this(context, aVar, aVar2, context.getResources().getBoolean(q.f13319a));
    }

    public static void g(Context context, androidx.work.a aVar) {
        synchronized (f13856m) {
            try {
                j jVar = f13854k;
                if (jVar != null && f13855l != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (jVar == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (f13855l == null) {
                        f13855l = new j(applicationContext, aVar, new u6.b(aVar.l()));
                    }
                    f13854k = f13855l;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static j l() {
        synchronized (f13856m) {
            try {
                j jVar = f13854k;
                if (jVar != null) {
                    return jVar;
                }
                return f13855l;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static j m(Context context) {
        j jVarL;
        synchronized (f13856m) {
            try {
                jVarL = l();
                if (jVarL == null) {
                    context.getApplicationContext();
                    throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return jVarL;
    }

    private void s(Context context, androidx.work.a aVar, u6.a aVar2, WorkDatabase workDatabase, List list, d dVar) {
        Context applicationContext = context.getApplicationContext();
        this.f13857a = applicationContext;
        this.f13858b = aVar;
        this.f13860d = aVar2;
        this.f13859c = workDatabase;
        this.f13861e = list;
        this.f13862f = dVar;
        this.f13863g = new t6.h(workDatabase);
        this.f13864h = false;
        if (Build.VERSION.SDK_INT >= 24 && applicationContext.isDeviceProtectedStorage()) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        this.f13860d.b(new ForceStopRunnable(applicationContext, this));
    }

    @Override // k6.u
    public n a(List list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        return new g(this, list).a();
    }

    @Override // k6.u
    public n c(String str, k6.d dVar, List list) {
        return new g(this, str, dVar, list).a();
    }

    @Override // k6.u
    public m8.a f(String str) {
        m mVarA = m.a(this, str);
        this.f13860d.c().execute(mVarA);
        return mVarA.b();
    }

    public n h(UUID uuid) {
        t6.a aVarB = t6.a.b(uuid, this);
        this.f13860d.b(aVarB);
        return aVarB.d();
    }

    public List i(Context context, androidx.work.a aVar, u6.a aVar2) {
        return Arrays.asList(f.a(context, this), new m6.b(context, aVar, aVar2, this));
    }

    public Context j() {
        return this.f13857a;
    }

    public androidx.work.a k() {
        return this.f13858b;
    }

    public t6.h n() {
        return this.f13863g;
    }

    public d o() {
        return this.f13862f;
    }

    public List p() {
        return this.f13861e;
    }

    public WorkDatabase q() {
        return this.f13859c;
    }

    public u6.a r() {
        return this.f13860d;
    }

    public void t() {
        synchronized (f13856m) {
            try {
                this.f13864h = true;
                BroadcastReceiver.PendingResult pendingResult = this.f13865i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f13865i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void u() {
        if (Build.VERSION.SDK_INT >= 23) {
            l.b(j());
        }
        q().B().u();
        f.b(k(), q(), p());
    }

    public void v(BroadcastReceiver.PendingResult pendingResult) {
        synchronized (f13856m) {
            try {
                this.f13865i = pendingResult;
                if (this.f13864h) {
                    pendingResult.finish();
                    this.f13865i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void w(String str) {
        x(str, null);
    }

    public void x(String str, WorkerParameters.a aVar) {
        this.f13860d.b(new t6.l(this, str, aVar));
    }

    public void y(String str) {
        this.f13860d.b(new t6.n(this, str, true));
    }

    public void z(String str) {
        this.f13860d.b(new t6.n(this, str, false));
    }

    public j(Context context, androidx.work.a aVar, u6.a aVar2, boolean z10) {
        this(context, aVar, aVar2, WorkDatabase.s(context.getApplicationContext(), aVar2.c(), z10));
    }

    public j(Context context, androidx.work.a aVar, u6.a aVar2, WorkDatabase workDatabase) {
        Context applicationContext = context.getApplicationContext();
        k6.k.e(new k6.k.a(aVar.j()));
        List listI = i(applicationContext, aVar, aVar2);
        s(context, aVar, aVar2, workDatabase, listI, new d(context, aVar, aVar2, workDatabase, listI));
    }
}
