package l6;

import android.content.Context;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Iterator;
import java.util.List;
import n6.l;
import s6.p;
import s6.q;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f13840a = k6.k.f("Schedulers");

    static e a(Context context, j jVar) {
        if (Build.VERSION.SDK_INT >= 23) {
            l lVar = new l(context, jVar);
            t6.g.a(context, SystemJobService.class, true);
            k6.k.c().a(f13840a, "Created SystemJobScheduler and enabled SystemJobService", new Throwable[0]);
            return lVar;
        }
        e eVarC = c(context);
        if (eVarC != null) {
            return eVarC;
        }
        androidx.work.impl.background.systemalarm.f fVar = new androidx.work.impl.background.systemalarm.f(context);
        t6.g.a(context, SystemAlarmService.class, true);
        k6.k.c().a(f13840a, "Created SystemAlarmScheduler", new Throwable[0]);
        return fVar;
    }

    public static void b(androidx.work.a aVar, WorkDatabase workDatabase, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        q qVarB = workDatabase.B();
        workDatabase.c();
        try {
            List listF = qVarB.f(aVar.h());
            List listT = qVarB.t(200);
            if (listF != null && listF.size() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator it = listF.iterator();
                while (it.hasNext()) {
                    qVarB.b(((p) it.next()).f18219a, jCurrentTimeMillis);
                }
            }
            workDatabase.r();
            workDatabase.g();
            if (listF != null && listF.size() > 0) {
                p[] pVarArr = (p[]) listF.toArray(new p[listF.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    e eVar = (e) it2.next();
                    if (eVar.a()) {
                        eVar.f(pVarArr);
                    }
                }
            }
            if (listT == null || listT.size() <= 0) {
                return;
            }
            p[] pVarArr2 = (p[]) listT.toArray(new p[listT.size()]);
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                e eVar2 = (e) it3.next();
                if (!eVar2.a()) {
                    eVar2.f(pVarArr2);
                }
            }
        } catch (Throwable th) {
            workDatabase.g();
            throw th;
        }
    }

    private static e c(Context context) {
        try {
            e eVar = (e) Class.forName("androidx.work.impl.background.gcm.GcmScheduler").getConstructor(Context.class).newInstance(context);
            k6.k.c().a(f13840a, String.format("Created %s", "androidx.work.impl.background.gcm.GcmScheduler"), new Throwable[0]);
            return eVar;
        } catch (Throwable th) {
            k6.k.c().a(f13840a, "Unable to create GCM Scheduler", th);
            return null;
        }
    }
}
