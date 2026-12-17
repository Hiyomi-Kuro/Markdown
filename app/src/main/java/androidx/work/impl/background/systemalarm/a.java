package androidx.work.impl.background.systemalarm;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import k6.k;
import l6.j;
import s6.g;
import s6.h;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f5861a = k.f("Alarms");

    public static void a(Context context, j jVar, String str) {
        h hVarY = jVar.q().y();
        g gVarC = hVarY.c(str);
        if (gVarC != null) {
            b(context, str, gVarC.f18199b);
            k.c().a(f5861a, String.format("Removing SystemIdInfo for workSpecId (%s)", str), new Throwable[0]);
            hVarY.d(str);
        }
    }

    private static void b(Context context, String str, int i10) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i10, b.b(context, str), Build.VERSION.SDK_INT >= 23 ? 603979776 : 536870912);
        if (service == null || alarmManager == null) {
            return;
        }
        k.c().a(f5861a, String.format("Cancelling existing alarm with (workSpecId, systemId) (%s, %s)", str, Integer.valueOf(i10)), new Throwable[0]);
        alarmManager.cancel(service);
    }

    public static void c(Context context, j jVar, String str, long j10) {
        WorkDatabase workDatabaseQ = jVar.q();
        h hVarY = workDatabaseQ.y();
        g gVarC = hVarY.c(str);
        if (gVarC != null) {
            b(context, str, gVarC.f18199b);
            d(context, str, gVarC.f18199b, j10);
        } else {
            int iB = new t6.f(workDatabaseQ).b();
            hVarY.b(new g(str, iB));
            d(context, str, iB, j10);
        }
    }

    private static void d(Context context, String str, int i10, long j10) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i10, b.b(context, str), Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728);
        if (alarmManager != null) {
            alarmManager.setExact(0, j10, service);
        }
    }
}
