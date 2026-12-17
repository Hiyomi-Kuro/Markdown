package t6;

import android.os.Build;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import k6.t;
import k6.v;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f19378r = k6.k.f("EnqueueRunnable");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final l6.g f19379p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final l6.c f19380q = new l6.c();

    public b(l6.g gVar) {
        this.f19379p = gVar;
    }

    private static boolean b(l6.g gVar) {
        boolean zC = c(gVar.g(), gVar.f(), (String[]) l6.g.l(gVar).toArray(new String[0]), gVar.d(), gVar.b());
        gVar.k();
        return zC;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x019f  */
    /* JADX WARN: Code duplicated, block: B:111:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:116:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:117:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:120:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:122:0x01c5 A[LOOP:4: B:121:0x01c3->B:122:0x01c5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:126:0x01e8 A[LOOP:5: B:124:0x01e2->B:126:0x01e8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:128:0x0201  */
    /* JADX WARN: Code duplicated, block: B:144:0x0211 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x014e  */
    /* JADX WARN: Instruction removed from duplicated block: B:120:0x01c1, please report this as an issue */
    private static boolean c(l6.j jVar, List list, String[] strArr, String str, k6.d dVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        WorkDatabase workDatabase;
        boolean z13;
        int i10;
        Iterator it;
        int i11;
        boolean z14;
        String[] strArr2 = strArr;
        long jCurrentTimeMillis = System.currentTimeMillis();
        WorkDatabase workDatabaseQ = jVar.q();
        boolean z15 = strArr2 != null && strArr2.length > 0;
        if (z15) {
            z10 = true;
            z11 = false;
            z12 = false;
            for (String str2 : strArr2) {
                s6.p pVarN = workDatabaseQ.B().n(str2);
                if (pVarN == null) {
                    k6.k.c().b(f19378r, String.format("Prerequisite %s doesn't exist; not enqueuing", str2), new Throwable[0]);
                    return false;
                }
                t.a aVar = pVarN.f18220b;
                z10 &= aVar == t.a.SUCCEEDED;
                if (aVar == t.a.FAILED) {
                    z12 = true;
                } else if (aVar == t.a.CANCELLED) {
                    z11 = true;
                }
            }
        } else {
            z10 = true;
            z11 = false;
            z12 = false;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        if (zIsEmpty || z15) {
            workDatabase = workDatabaseQ;
            z13 = false;
        } else {
            List<s6.p.b> listC = workDatabaseQ.B().c(str);
            if (listC.isEmpty()) {
                workDatabase = workDatabaseQ;
            } else if (dVar == k6.d.APPEND || dVar == k6.d.APPEND_OR_REPLACE) {
                s6.b bVarT = workDatabaseQ.t();
                List arrayList = new ArrayList();
                for (s6.p.b bVar : listC) {
                    if (!bVarT.d(bVar.f18237a)) {
                        t.a aVar2 = bVar.f18238b;
                        boolean z16 = (aVar2 == t.a.SUCCEEDED) & z10;
                        if (aVar2 == t.a.FAILED) {
                            z12 = true;
                        } else if (aVar2 == t.a.CANCELLED) {
                            z11 = true;
                        }
                        arrayList.add(bVar.f18237a);
                        z10 = z16;
                    }
                    workDatabaseQ = workDatabaseQ;
                }
                workDatabase = workDatabaseQ;
                if (dVar == k6.d.APPEND_OR_REPLACE && (z11 || z12)) {
                    s6.q qVarB = workDatabase.B();
                    Iterator it2 = qVarB.c(str).iterator();
                    while (it2.hasNext()) {
                        qVarB.a(((s6.p.b) it2.next()).f18237a);
                    }
                    arrayList = Collections.EMPTY_LIST;
                    z14 = false;
                    z11 = false;
                } else {
                    z14 = z12;
                }
                strArr2 = (String[]) arrayList.toArray(strArr2);
                z15 = strArr2.length > 0;
                z12 = z14;
            } else {
                if (dVar == k6.d.KEEP) {
                    Iterator it3 = listC.iterator();
                    while (it3.hasNext()) {
                        t.a aVar3 = ((s6.p.b) it3.next()).f18238b;
                        if (aVar3 == t.a.ENQUEUED || aVar3 == t.a.RUNNING) {
                            return false;
                        }
                    }
                }
                a.c(str, jVar, false).run();
                s6.q qVarB2 = workDatabaseQ.B();
                Iterator it4 = listC.iterator();
                while (it4.hasNext()) {
                    qVarB2.a(((s6.p.b) it4.next()).f18237a);
                }
                workDatabase = workDatabaseQ;
                z13 = true;
            }
            z13 = false;
        }
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            v vVar = (v) it5.next();
            s6.p pVarC = vVar.c();
            if (!z15 || z10) {
                if (pVarC.d()) {
                    pVarC.f18232n = 0L;
                } else {
                    pVarC.f18232n = jCurrentTimeMillis;
                }
                i10 = Build.VERSION.SDK_INT;
                if (i10 < 23 && i10 <= 25) {
                    g(pVarC);
                } else if (i10 <= 22 && h(jVar, "androidx.work.impl.background.gcm.GcmScheduler")) {
                    g(pVarC);
                }
                if (pVarC.f18220b == t.a.ENQUEUED) {
                    z13 = true;
                } else {
                    z13 = z13;
                }
                workDatabase.B().e(pVarC);
                if (z15) {
                    for (String str3 : strArr2) {
                        workDatabase.t().c(new s6.a(vVar.a(), str3));
                    }
                }
                it = vVar.b().iterator();
                while (it.hasNext()) {
                    workDatabase.C().a(new s6.s((String) it.next(), vVar.a()));
                }
                if (!zIsEmpty) {
                    workDatabase.z().a(new s6.j(str, vVar.a()));
                }
                jCurrentTimeMillis = jCurrentTimeMillis;
            } else if (z12) {
                pVarC.f18220b = t.a.FAILED;
            } else if (z11) {
                pVarC.f18220b = t.a.CANCELLED;
            } else {
                pVarC.f18220b = t.a.BLOCKED;
            }
            i10 = Build.VERSION.SDK_INT;
            if (i10 < 23) {
                if (i10 <= 22) {
                    g(pVarC);
                }
            } else if (i10 <= 22) {
                g(pVarC);
            }
            if (pVarC.f18220b == t.a.ENQUEUED) {
                z13 = true;
            } else {
                z13 = z13;
            }
            workDatabase.B().e(pVarC);
            if (z15) {
                for (String str3 : strArr2) {
                    workDatabase.t().c(new s6.a(vVar.a(), str3));
                }
            }
            it = vVar.b().iterator();
            while (it.hasNext()) {
                workDatabase.C().a(new s6.s((String) it.next(), vVar.a()));
            }
            if (!zIsEmpty) {
                workDatabase.z().a(new s6.j(str, vVar.a()));
            }
            jCurrentTimeMillis = jCurrentTimeMillis;
        }
        return z13;
    }

    private static boolean e(l6.g gVar) {
        List<l6.g> listE = gVar.e();
        boolean z10 = false;
        if (listE != null) {
            boolean zE = false;
            for (l6.g gVar2 : listE) {
                if (gVar2.j()) {
                    k6.k.c().h(f19378r, String.format("Already enqueued work ids (%s).", TextUtils.join(", ", gVar2.c())), new Throwable[0]);
                } else {
                    zE |= e(gVar2);
                }
            }
            z10 = zE;
        }
        return b(gVar) | z10;
    }

    private static void g(s6.p pVar) {
        k6.b bVar = pVar.f18228j;
        String str = pVar.f18221c;
        if (str.equals(ConstraintTrackingWorker.class.getName())) {
            return;
        }
        if (bVar.f() || bVar.i()) {
            androidx.work.b.a aVar = new androidx.work.b.a();
            aVar.c(pVar.f18223e).f("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str);
            pVar.f18221c = ConstraintTrackingWorker.class.getName();
            pVar.f18223e = aVar.a();
        }
    }

    private static boolean h(l6.j jVar, String str) {
        try {
            Class<?> cls = Class.forName(str);
            Iterator it = jVar.p().iterator();
            while (it.hasNext()) {
                if (cls.isAssignableFrom(((l6.e) it.next()).getClass())) {
                    return true;
                }
            }
        } catch (ClassNotFoundException unused) {
        }
        return false;
    }

    public boolean a() {
        WorkDatabase workDatabaseQ = this.f19379p.g().q();
        workDatabaseQ.c();
        try {
            boolean zE = e(this.f19379p);
            workDatabaseQ.r();
            return zE;
        } finally {
            workDatabaseQ.g();
        }
    }

    public k6.n d() {
        return this.f19380q;
    }

    public void f() {
        l6.j jVarG = this.f19379p.g();
        l6.f.b(jVarG.k(), jVarG.q(), jVarG.p());
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.f19379p.h()) {
                throw new IllegalStateException(String.format("WorkContinuation has cycles (%s)", this.f19379p));
            }
            if (a()) {
                g.a(this.f19379p.g().j(), RescheduleReceiver.class, true);
                f();
            }
            this.f19380q.b(k6.n.f13313a);
        } catch (Throwable th) {
            this.f19380q.b(new k6.n.b.a(th));
        }
    }
}
