package l6;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import s6.p;
import s6.q;
import s6.t;
import t6.r;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class k implements Runnable {
    static final String I = k6.k.f("WorkerWrapper");
    private q A;
    private s6.b B;
    private t C;
    private List D;
    private String E;
    private volatile boolean H;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    Context f13866p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f13867q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List f13868r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private WorkerParameters.a f13869s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    p f13870t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    ListenableWorker f13871u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    u6.a f13872v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private androidx.work.a f13874x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private r6.a f13875y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private WorkDatabase f13876z;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    ListenableWorker.a f13873w = ListenableWorker.a.a();
    androidx.work.impl.utils.futures.c F = androidx.work.impl.utils.futures.c.t();
    m8.a G = null;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ m8.a f13877p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.c f13878q;

        a(m8.a aVar, androidx.work.impl.utils.futures.c cVar) {
            this.f13877p = aVar;
            this.f13878q = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f13877p.get();
                k6.k.c().a(k.I, String.format("Starting work for %s", k.this.f13870t.f18221c), new Throwable[0]);
                k kVar = k.this;
                kVar.G = kVar.f13871u.p();
                this.f13878q.r(k.this.G);
            } catch (Throwable th) {
                this.f13878q.q(th);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.utils.futures.c f13880p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ String f13881q;

        b(androidx.work.impl.utils.futures.c cVar, String str) {
            this.f13880p = cVar;
            this.f13881q = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ListenableWorker.a aVar = (ListenableWorker.a) this.f13880p.get();
                if (aVar == null) {
                    k6.k.c().b(k.I, String.format("%s returned a null result. Treating it as a failure.", k.this.f13870t.f18221c), new Throwable[0]);
                } else {
                    k6.k.c().a(k.I, String.format("%s returned a %s result.", k.this.f13870t.f18221c, aVar), new Throwable[0]);
                    k.this.f13873w = aVar;
                }
            } catch (CancellationException e10) {
                try {
                    k6.k.c().d(k.I, String.format("%s was cancelled", this.f13881q), e10);
                } catch (Throwable th2) {
                    k.this.f();
                    throw th2;
                }
            } catch (InterruptedException | ExecutionException e11) {
                try {
                    k6.k.c().b(k.I, String.format("%s failed because it threw an exception/error", this.f13881q), e11);
                } catch (Throwable th3) {
                    k.this.f();
                    throw th3;
                }
            } catch (Throwable th4) {
                k.this.f();
                throw th4;
            }
            k.this.f();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Context f13883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ListenableWorker f13884b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        r6.a f13885c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        u6.a f13886d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        androidx.work.a f13887e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        WorkDatabase f13888f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        String f13889g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        List f13890h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        WorkerParameters.a f13891i = new WorkerParameters.a();

        public c(Context context, androidx.work.a aVar, u6.a aVar2, r6.a aVar3, WorkDatabase workDatabase, String str) {
            this.f13883a = context.getApplicationContext();
            this.f13886d = aVar2;
            this.f13885c = aVar3;
            this.f13887e = aVar;
            this.f13888f = workDatabase;
            this.f13889g = str;
        }

        public k a() {
            return new k(this);
        }

        public c b(WorkerParameters.a aVar) {
            if (aVar != null) {
                this.f13891i = aVar;
            }
            return this;
        }

        public c c(List list) {
            this.f13890h = list;
            return this;
        }
    }

    k(c cVar) {
        this.f13866p = cVar.f13883a;
        this.f13872v = cVar.f13886d;
        this.f13875y = cVar.f13885c;
        this.f13867q = cVar.f13889g;
        this.f13868r = cVar.f13890h;
        this.f13869s = cVar.f13891i;
        this.f13871u = cVar.f13884b;
        this.f13874x = cVar.f13887e;
        WorkDatabase workDatabase = cVar.f13888f;
        this.f13876z = workDatabase;
        this.A = workDatabase.B();
        this.B = this.f13876z.t();
        this.C = this.f13876z.C();
    }

    private String a(List list) {
        StringBuilder sb2 = new StringBuilder("Work [ id=");
        sb2.append(this.f13867q);
        sb2.append(", tags={ ");
        Iterator it = list.iterator();
        boolean z10 = true;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (z10) {
                z10 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append(str);
        }
        sb2.append(" } ]");
        return sb2.toString();
    }

    private void c(ListenableWorker.a aVar) {
        if (aVar instanceof ListenableWorker.a.c) {
            k6.k.c().d(I, String.format("Worker result SUCCESS for %s", this.E), new Throwable[0]);
            if (this.f13870t.d()) {
                h();
                return;
            } else {
                m();
                return;
            }
        }
        if (aVar instanceof ListenableWorker.a.b) {
            k6.k.c().d(I, String.format("Worker result RETRY for %s", this.E), new Throwable[0]);
            g();
            return;
        }
        k6.k.c().d(I, String.format("Worker result FAILURE for %s", this.E), new Throwable[0]);
        if (this.f13870t.d()) {
            h();
        } else {
            l();
        }
    }

    private void e(String str) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            if (this.A.m(str2) != k6.t.a.CANCELLED) {
                this.A.l(k6.t.a.FAILED, str2);
            }
            linkedList.addAll(this.B.a(str2));
        }
    }

    private void g() {
        this.f13876z.c();
        try {
            this.A.l(k6.t.a.ENQUEUED, this.f13867q);
            this.A.r(this.f13867q, System.currentTimeMillis());
            this.A.b(this.f13867q, -1L);
            this.f13876z.r();
        } finally {
            this.f13876z.g();
            i(true);
        }
    }

    private void h() {
        this.f13876z.c();
        try {
            this.A.r(this.f13867q, System.currentTimeMillis());
            this.A.l(k6.t.a.ENQUEUED, this.f13867q);
            this.A.o(this.f13867q);
            this.A.b(this.f13867q, -1L);
            this.f13876z.r();
        } finally {
            this.f13876z.g();
            i(false);
        }
    }

    private void i(boolean z10) {
        ListenableWorker listenableWorker;
        this.f13876z.c();
        try {
            if (!this.f13876z.B().j()) {
                t6.g.a(this.f13866p, RescheduleReceiver.class, false);
            }
            if (z10) {
                this.A.l(k6.t.a.ENQUEUED, this.f13867q);
                this.A.b(this.f13867q, -1L);
            }
            if (this.f13870t != null && (listenableWorker = this.f13871u) != null && listenableWorker.j()) {
                this.f13875y.a(this.f13867q);
            }
            this.f13876z.r();
            this.f13876z.g();
            this.F.p(Boolean.valueOf(z10));
        } catch (Throwable th) {
            this.f13876z.g();
            throw th;
        }
    }

    private void j() {
        k6.t.a aVarM = this.A.m(this.f13867q);
        if (aVarM == k6.t.a.RUNNING) {
            k6.k.c().a(I, String.format("Status for %s is RUNNING;not doing any work and rescheduling for later execution", this.f13867q), new Throwable[0]);
            i(true);
        } else {
            k6.k.c().a(I, String.format("Status for %s is %s; not doing any work", this.f13867q, aVarM), new Throwable[0]);
            i(false);
        }
    }

    private void k() {
        androidx.work.b bVarB;
        if (n()) {
            return;
        }
        this.f13876z.c();
        try {
            p pVarN = this.A.n(this.f13867q);
            this.f13870t = pVarN;
            if (pVarN == null) {
                k6.k.c().b(I, String.format("Didn't find WorkSpec for id %s", this.f13867q), new Throwable[0]);
                i(false);
                this.f13876z.r();
                this.f13876z.g();
                return;
            }
            if (pVarN.f18220b != k6.t.a.ENQUEUED) {
                j();
                this.f13876z.r();
                k6.k.c().a(I, String.format("%s is not in ENQUEUED state. Nothing more to do.", this.f13870t.f18221c), new Throwable[0]);
                this.f13876z.g();
                return;
            }
            if (pVarN.d() || this.f13870t.c()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                p pVar = this.f13870t;
                if (pVar.f18232n != 0 && jCurrentTimeMillis < pVar.a()) {
                    k6.k.c().a(I, String.format("Delaying execution for %s because it is being executed before schedule.", this.f13870t.f18221c), new Throwable[0]);
                    i(true);
                    this.f13876z.r();
                    this.f13876z.g();
                    return;
                }
            }
            this.f13876z.r();
            this.f13876z.g();
            if (this.f13870t.d()) {
                bVarB = this.f13870t.f18223e;
            } else {
                k6.h hVarB = this.f13874x.f().b(this.f13870t.f18222d);
                if (hVarB == null) {
                    k6.k.c().b(I, String.format("Could not create Input Merger %s", this.f13870t.f18222d), new Throwable[0]);
                    l();
                    return;
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.f13870t.f18223e);
                    arrayList.addAll(this.A.p(this.f13867q));
                    bVarB = hVarB.b(arrayList);
                }
            }
            WorkerParameters workerParameters = new WorkerParameters(UUID.fromString(this.f13867q), bVarB, this.D, this.f13869s, this.f13870t.f18229k, this.f13874x.e(), this.f13872v, this.f13874x.m(), new r(this.f13876z, this.f13872v), new t6.q(this.f13876z, this.f13875y, this.f13872v));
            if (this.f13871u == null) {
                this.f13871u = this.f13874x.m().b(this.f13866p, this.f13870t.f18221c, workerParameters);
            }
            ListenableWorker listenableWorker = this.f13871u;
            if (listenableWorker == null) {
                k6.k.c().b(I, String.format("Could not create Worker %s", this.f13870t.f18221c), new Throwable[0]);
                l();
                return;
            }
            if (listenableWorker.l()) {
                k6.k.c().b(I, String.format("Received an already-used Worker %s; WorkerFactory should return new instances", this.f13870t.f18221c), new Throwable[0]);
                l();
                return;
            }
            this.f13871u.o();
            if (!o()) {
                j();
                return;
            }
            if (n()) {
                return;
            }
            androidx.work.impl.utils.futures.c cVarT = androidx.work.impl.utils.futures.c.t();
            t6.p pVar2 = new t6.p(this.f13866p, this.f13870t, this.f13871u, workerParameters.b(), this.f13872v);
            this.f13872v.a().execute(pVar2);
            m8.a aVarA = pVar2.a();
            aVarA.a(new a(aVarA, cVarT), this.f13872v.a());
            cVarT.a(new b(cVarT, this.E), this.f13872v.c());
        } catch (Throwable th) {
            this.f13876z.g();
            throw th;
        }
    }

    private void m() {
        this.f13876z.c();
        try {
            this.A.l(k6.t.a.SUCCEEDED, this.f13867q);
            this.A.h(this.f13867q, ((ListenableWorker.a.c) this.f13873w).e());
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (String str : (java.lang.Iterable<String>) this.B.a(this.f13867q)) {
                if (this.A.m(str) == k6.t.a.BLOCKED && this.B.b(str)) {
                    k6.k.c().d(I, String.format("Setting status to enqueued for %s", str), new Throwable[0]);
                    this.A.l(k6.t.a.ENQUEUED, str);
                    this.A.r(str, jCurrentTimeMillis);
                }
            }
            this.f13876z.r();
        } finally {
            this.f13876z.g();
            i(false);
        }
    }

    private boolean n() {
        if (!this.H) {
            return false;
        }
        k6.k.c().a(I, String.format("Work interrupted for %s", this.E), new Throwable[0]);
        k6.t.a aVarM = this.A.m(this.f13867q);
        if (aVarM == null) {
            i(false);
        } else {
            i(!aVarM.a());
        }
        return true;
    }

    private boolean o() {
        boolean z10;
        this.f13876z.c();
        try {
            if (this.A.m(this.f13867q) == k6.t.a.ENQUEUED) {
                this.A.l(k6.t.a.RUNNING, this.f13867q);
                this.A.q(this.f13867q);
                z10 = true;
            } else {
                z10 = false;
            }
            this.f13876z.r();
            return z10;
        } finally {
            this.f13876z.g();
        }
    }

    public m8.a b() {
        return this.F;
    }

    public void d() {
        boolean zIsDone;
        this.H = true;
        n();
        m8.a aVar = this.G;
        if (aVar != null) {
            zIsDone = aVar.isDone();
            this.G.cancel(true);
        } else {
            zIsDone = false;
        }
        ListenableWorker listenableWorker = this.f13871u;
        if (listenableWorker == null || zIsDone) {
            k6.k.c().a(I, String.format("WorkSpec %s is already done. Not interrupting.", this.f13870t), new Throwable[0]);
        } else {
            listenableWorker.q();
        }
    }

    void f() {
        if (!n()) {
            this.f13876z.c();
            try {
                k6.t.a aVarM = this.A.m(this.f13867q);
                this.f13876z.A().a(this.f13867q);
                if (aVarM == null) {
                    i(false);
                } else if (aVarM == k6.t.a.RUNNING) {
                    c(this.f13873w);
                } else if (!aVarM.a()) {
                    g();
                }
                this.f13876z.r();
                this.f13876z.g();
            } catch (Throwable th) {
                this.f13876z.g();
                throw th;
            }
        }
        List list = this.f13868r;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((e) it.next()).d(this.f13867q);
            }
            f.b(this.f13874x, this.f13876z, this.f13868r);
        }
    }

    void l() {
        this.f13876z.c();
        try {
            e(this.f13867q);
            this.A.h(this.f13867q, ((ListenableWorker.a.C0090a) this.f13873w).e());
            this.f13876z.r();
        } finally {
            this.f13876z.g();
            i(false);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        List listB = this.C.b(this.f13867q);
        this.D = listB;
        this.E = a(listB);
        k();
    }
}
