package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.work.WorkerParameters;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import k6.k;
import l6.b;
import l6.j;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class SystemJobService extends JobService implements b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f5899r = k.f("SystemJobService");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private j f5900p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Map f5901q = new HashMap();

    private static String a(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return extras.getString("EXTRA_WORK_SPEC_ID");
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // l6.b
    public void c(String str, boolean z10) {
        JobParameters jobParameters;
        k.c().a(f5899r, String.format("%s executed on JobScheduler", str), new Throwable[0]);
        synchronized (this.f5901q) {
            jobParameters = (JobParameters) this.f5901q.remove(str);
        }
        if (jobParameters != null) {
            jobFinished(jobParameters, z10);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            j jVarM = j.m(getApplicationContext());
            this.f5900p = jVarM;
            jVarM.o().d(this);
        } catch (IllegalStateException unused) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().");
            }
            k.c().h(f5899r, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.", new Throwable[0]);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        j jVar = this.f5900p;
        if (jVar != null) {
            jVar.o().i(this);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        WorkerParameters.a aVar;
        if (this.f5900p == null) {
            k.c().a(f5899r, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            jobFinished(jobParameters, true);
            return false;
        }
        String strA = a(jobParameters);
        if (TextUtils.isEmpty(strA)) {
            k.c().b(f5899r, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        synchronized (this.f5901q) {
            try {
                if (this.f5901q.containsKey(strA)) {
                    k.c().a(f5899r, String.format("Job is already being executed by SystemJobService: %s", strA), new Throwable[0]);
                    return false;
                }
                k.c().a(f5899r, String.format("onStartJob for %s", strA), new Throwable[0]);
                this.f5901q.put(strA, jobParameters);
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 24) {
                    aVar = new WorkerParameters.a();
                    if (jobParameters.getTriggeredContentUris() != null) {
                        aVar.f5802b = Arrays.asList(jobParameters.getTriggeredContentUris());
                    }
                    if (jobParameters.getTriggeredContentAuthorities() != null) {
                        aVar.f5801a = Arrays.asList(jobParameters.getTriggeredContentAuthorities());
                    }
                    if (i10 >= 28) {
                        aVar.f5803c = jobParameters.getNetwork();
                    }
                } else {
                    aVar = null;
                }
                this.f5900p.x(strA, aVar);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        if (this.f5900p == null) {
            k.c().a(f5899r, "WorkManager is not initialized; requesting retry.", new Throwable[0]);
            return true;
        }
        String strA = a(jobParameters);
        if (TextUtils.isEmpty(strA)) {
            k.c().b(f5899r, "WorkSpec id not found!", new Throwable[0]);
            return false;
        }
        k.c().a(f5899r, String.format("onStopJob for %s", strA), new Throwable[0]);
        synchronized (this.f5901q) {
            this.f5901q.remove(strA);
        }
        this.f5900p.z(strA);
        return !this.f5900p.o().f(strA);
    }
}
