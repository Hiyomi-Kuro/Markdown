package androidx.work.impl.utils;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import java.util.List;
import java.util.concurrent.TimeUnit;
import k6.k;
import k6.t;
import l6.f;
import l6.h;
import l6.j;
import n6.l;
import s6.__NativeAlias_n_bc6df4;
import s6.p;
import s6.q;
import t6.d;
import z3.a;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class ForceStopRunnable implements Runnable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f5932s = k.f("ForceStopRunnable");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final long f5933t = TimeUnit.DAYS.toMillis(3650);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Context f5934p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final j f5935q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f5936r = 0;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class BroadcastReceiver extends android.content.BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String f5937a = k.f("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            k.c().g(f5937a, "Rescheduling alarm that keeps track of force-stops.", new Throwable[0]);
            ForceStopRunnable.g(context);
        }
    }

    public ForceStopRunnable(Context context, j jVar) {
        this.f5934p = context.getApplicationContext();
        this.f5935q = jVar;
    }

    static Intent c(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return intent;
    }

    private static PendingIntent d(Context context, int i10) {
        return PendingIntent.getBroadcast(context, -1, c(context), i10);
    }

    static void g(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent pendingIntentD = d(context, a.b() ? 167772160 : 134217728);
        long jCurrentTimeMillis = System.currentTimeMillis() + f5933t;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, pendingIntentD);
        }
    }

    public boolean a() {
        boolean zI = Build.VERSION.SDK_INT >= 23 ? l.i(this.f5934p, this.f5935q) : false;
        WorkDatabase workDatabaseQ = this.f5935q.q();
        q qVarB = workDatabaseQ.B();
        __NativeAlias_n_bc6df4 nVarA = workDatabaseQ.A();
        workDatabaseQ.c();
        try {
            List<p> listI = qVarB.i();
            boolean z10 = (listI == null || listI.isEmpty()) ? false : true;
            if (z10) {
                for (p pVar : listI) {
                    qVarB.l(t.a.ENQUEUED, pVar.f18219a);
                    qVarB.b(pVar.f18219a, -1L);
                }
            }
            nVarA.b();
            workDatabaseQ.r();
            workDatabaseQ.g();
            return z10 || zI;
        } catch (Throwable th) {
            workDatabaseQ.g();
            throw th;
        }
    }

    public void b() {
        boolean zA = a();
        if (h()) {
            k.c().a(f5932s, "Rescheduling Workers.", new Throwable[0]);
            this.f5935q.u();
            this.f5935q.n().c(false);
        } else if (e()) {
            k.c().a(f5932s, "Application was force-stopped, rescheduling.", new Throwable[0]);
            this.f5935q.u();
        } else if (zA) {
            k.c().a(f5932s, "Found unfinished work, scheduling it.", new Throwable[0]);
            f.b(this.f5935q.k(), this.f5935q.q(), this.f5935q.p());
        }
    }

    public boolean e() {
        try {
            PendingIntent pendingIntentD = d(this.f5934p, a.b() ? 570425344 : 536870912);
            if (Build.VERSION.SDK_INT >= 30) {
                if (pendingIntentD != null) {
                    pendingIntentD.cancel();
                }
                List historicalProcessExitReasons = ((ActivityManager) this.f5934p.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    for (int i10 = 0; i10 < historicalProcessExitReasons.size(); i10++) {
                        if (d.a(historicalProcessExitReasons.get(i10)).getReason() == 10) {
                            return true;
                        }
                    }
                }
            } else if (pendingIntentD == null) {
                g(this.f5934p);
                return true;
            }
            return false;
        } catch (IllegalArgumentException e10) {
            k.c().h(f5932s, "Ignoring exception", e10);
            return true;
        } catch (SecurityException e11) {
            k.c().h(f5932s, "Ignoring exception", e11);
            return true;
        }
    }

    public boolean f() {
        androidx.work.a aVarK = this.f5935q.k();
        if (TextUtils.isEmpty(aVarK.c())) {
            k.c().a(f5932s, "The default process name was not specified.", new Throwable[0]);
            return true;
        }
        boolean zB = t6.j.b(this.f5934p, aVarK);
        k.c().a(f5932s, String.format("Is default app process = %s", Boolean.valueOf(zB)), new Throwable[0]);
        return zB;
    }

    boolean h() {
        return this.f5935q.n().a();
    }

    public void i(long j10) {
        try {
            Thread.sleep(j10);
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i10;
        try {
            if (f()) {
                while (true) {
                    h.e(this.f5934p);
                    k.c().a(f5932s, "Performing cleanup operations.", new Throwable[0]);
                    try {
                        b();
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteTableLockedException e10) {
                        i10 = this.f5936r + 1;
                        this.f5936r = i10;
                        if (i10 >= 3) {
                            k.c().b(f5932s, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e10);
                            IllegalStateException illegalStateException = new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e10);
                            this.f5935q.k().d();
                            throw illegalStateException;
                        }
                        k.c().a(f5932s, String.format("Retrying after %s", Long.valueOf(((long) i10) * 300)), e10);
                        i(((long) this.f5936r) * 300);
                    }
                }
            }
            this.f5935q.t();
        } catch (Throwable th) {
            this.f5935q.t();
            throw th;
        }
    }
}
