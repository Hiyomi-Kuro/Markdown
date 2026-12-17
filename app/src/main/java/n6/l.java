package n6;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import k6.t;
import s6.p;
import s6.q;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class l implements l6.e {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f14739t = k6.k.f("SystemJobScheduler");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Context f14740p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final JobScheduler f14741q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final l6.j f14742r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final k f14743s;

    public l(Context context, l6.j jVar) {
        this(context, jVar, (JobScheduler) context.getSystemService("jobscheduler"), new k(context));
    }

    public static void b(Context context) {
        List listG;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler == null || (listG = g(context, jobScheduler)) == null || listG.isEmpty()) {
            return;
        }
        Iterator it = listG.iterator();
        while (it.hasNext()) {
            c(jobScheduler, ((JobInfo) it.next()).getId());
        }
    }

    private static void c(JobScheduler jobScheduler, int i10) {
        try {
            jobScheduler.cancel(i10);
        } catch (Throwable th) {
            k6.k.c().b(f14739t, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i10)), th);
        }
    }

    private static List e(Context context, JobScheduler jobScheduler, String str) {
        List<JobInfo> listG = g(context, jobScheduler);
        if (listG == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : listG) {
            if (str.equals(h(jobInfo))) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    private static List g(Context context, JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
        } catch (Throwable th) {
            k6.k.c().b(f14739t, "getAllPendingJobs() is not reliable on this device.", th);
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    private static String h(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return extras.getString("EXTRA_WORK_SPEC_ID");
            }
            return null;
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public static boolean i(Context context, l6.j jVar) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        List<JobInfo> listG = g(context, jobScheduler);
        List listA = jVar.q().y().a();
        boolean z10 = false;
        HashSet hashSet = new HashSet(listG != null ? listG.size() : 0);
        if (listG != null && !listG.isEmpty()) {
            for (JobInfo jobInfo : listG) {
                String strH = h(jobInfo);
                if (TextUtils.isEmpty(strH)) {
                    c(jobScheduler, jobInfo.getId());
                } else {
                    hashSet.add(strH);
                }
            }
        }
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            if (!hashSet.contains((String) it.next())) {
                k6.k.c().a(f14739t, "Reconciling jobs", new Throwable[0]);
                z10 = true;
                break;
            }
        }
        if (!z10) {
            return z10;
        }
        WorkDatabase workDatabaseQ = jVar.q();
        workDatabaseQ.c();
        try {
            q qVarB = workDatabaseQ.B();
            Iterator it2 = listA.iterator();
            while (it2.hasNext()) {
                qVarB.b((String) it2.next(), -1L);
            }
            workDatabaseQ.r();
            return z10;
        } finally {
            workDatabaseQ.g();
        }
    }

    @Override // l6.e
    public boolean a() {
        return true;
    }

    @Override // l6.e
    public void d(String str) {
        List listE = e(this.f14740p, this.f14741q, str);
        if (listE == null || listE.isEmpty()) {
            return;
        }
        Iterator it = listE.iterator();
        while (it.hasNext()) {
            c(this.f14741q, ((Integer) it.next()).intValue());
        }
        this.f14742r.q().y().d(str);
    }

    @Override // l6.e
    public void f(p... pVarArr) {
        List listE;
        WorkDatabase workDatabaseQ = this.f14742r.q();
        t6.f fVar = new t6.f(workDatabaseQ);
        for (p pVar : pVarArr) {
            workDatabaseQ.c();
            try {
                p pVarN = workDatabaseQ.B().n(pVar.f18219a);
                if (pVarN == null) {
                    k6.k.c().h(f14739t, "Skipping scheduling " + pVar.f18219a + " because it's no longer in the DB", new Throwable[0]);
                    workDatabaseQ.r();
                } else if (pVarN.f18220b != t.a.ENQUEUED) {
                    k6.k.c().h(f14739t, "Skipping scheduling " + pVar.f18219a + " because it is no longer enqueued", new Throwable[0]);
                    workDatabaseQ.r();
                } else {
                    s6.g gVarC = workDatabaseQ.y().c(pVar.f18219a);
                    int iD = gVarC != null ? gVarC.f18199b : fVar.d(this.f14742r.k().i(), this.f14742r.k().g());
                    if (gVarC == null) {
                        this.f14742r.q().y().b(new s6.g(pVar.f18219a, iD));
                    }
                    j(pVar, iD);
                    if (Build.VERSION.SDK_INT == 23 && (listE = e(this.f14740p, this.f14741q, pVar.f18219a)) != null) {
                        int iIndexOf = listE.indexOf(Integer.valueOf(iD));
                        if (iIndexOf >= 0) {
                            listE.remove(iIndexOf);
                        }
                        j(pVar, !listE.isEmpty() ? ((Integer) listE.get(0)).intValue() : fVar.d(this.f14742r.k().i(), this.f14742r.k().g()));
                    }
                    workDatabaseQ.r();
                }
                workDatabaseQ.g();
            } catch (Throwable th) {
                workDatabaseQ.g();
                throw th;
            }
        }
    }

    public void j(p pVar, int i10) {
        JobInfo jobInfoA = this.f14743s.a(pVar, i10);
        k6.k kVarC = k6.k.c();
        String str = f14739t;
        kVarC.a(str, String.format("Scheduling work ID %s Job ID %s", pVar.f18219a, Integer.valueOf(i10)), new Throwable[0]);
        try {
            if (this.f14741q.schedule(jobInfoA) == 0) {
                k6.k.c().h(str, String.format("Unable to schedule work ID %s", pVar.f18219a), new Throwable[0]);
                if (pVar.f18235q && pVar.f18236r == k6.o.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    pVar.f18235q = false;
                    k6.k.c().a(str, String.format("Scheduling a non-expedited job (work ID %s)", pVar.f18219a), new Throwable[0]);
                    j(pVar, i10);
                }
            }
        } catch (IllegalStateException e10) {
            List listG = g(this.f14740p, this.f14741q);
            String str2 = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(listG != null ? listG.size() : 0), Integer.valueOf(this.f14742r.q().B().g().size()), Integer.valueOf(this.f14742r.k().h()));
            k6.k.c().b(f14739t, str2, new Throwable[0]);
            throw new IllegalStateException(str2, e10);
        } catch (Throwable th) {
            k6.k.c().b(f14739t, String.format("Unable to schedule %s", pVar), th);
        }
    }

    public l(Context context, l6.j jVar, JobScheduler jobScheduler, k kVar) {
        this.f14740p = context;
        this.f14742r = jVar;
        this.f14741q = jobScheduler;
        this.f14743s = kVar;
    }
}
