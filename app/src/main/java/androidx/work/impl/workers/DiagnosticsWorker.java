package androidx.work.impl.workers;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import k6.k;
import l6.j;
import s6.g;
import s6.h;
import s6.p;
import s6.q;
import s6.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsWorker extends Worker {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f5976v = k.f("DiagnosticsWrkr");

    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    private static String s(p pVar, String str, Integer num, String str2) {
        return String.format("\n%s\t %s\t %s\t %s\t %s\t %s\t", pVar.f18219a, pVar.f18221c, num, pVar.f18220b.name(), str, str2);
    }

    private static String t(s6.k kVar, t tVar, h hVar, List list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("\n Id \t Class Name\t %s\t State\t Unique Name\t Tags\t", Build.VERSION.SDK_INT >= 23 ? "Job Id" : "Alarm Id"));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            p pVar = (p) it.next();
            g gVarC = hVar.c(pVar.f18219a);
            sb2.append(s(pVar, TextUtils.join(",", kVar.b(pVar.f18219a)), gVarC != null ? Integer.valueOf(gVarC.f18199b) : null, TextUtils.join(",", tVar.b(pVar.f18219a))));
        }
        return sb2.toString();
    }

    @Override // androidx.work.Worker
    public ListenableWorker.a r() {
        WorkDatabase workDatabaseQ = j.m(a()).q();
        q qVarB = workDatabaseQ.B();
        s6.k kVarZ = workDatabaseQ.z();
        t tVarC = workDatabaseQ.C();
        h hVarY = workDatabaseQ.y();
        List listD = qVarB.d(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        List listI = qVarB.i();
        List listT = qVarB.t(200);
        if (listD != null && !listD.isEmpty()) {
            k kVarC = k.c();
            String str = f5976v;
            kVarC.d(str, "Recently completed work:\n\n", new Throwable[0]);
            k.c().d(str, t(kVarZ, tVarC, hVarY, listD), new Throwable[0]);
        }
        if (listI != null && !listI.isEmpty()) {
            k kVarC2 = k.c();
            String str2 = f5976v;
            kVarC2.d(str2, "Running work:\n\n", new Throwable[0]);
            k.c().d(str2, t(kVarZ, tVarC, hVarY, listI), new Throwable[0]);
        }
        if (listT != null && !listT.isEmpty()) {
            k kVarC3 = k.c();
            String str3 = f5976v;
            kVarC3.d(str3, "Enqueued work:\n\n", new Throwable[0]);
            k.c().d(str3, t(kVarZ, tVarC, hVarY, listT), new Throwable[0]);
        }
        return ListenableWorker.a.c();
    }
}
