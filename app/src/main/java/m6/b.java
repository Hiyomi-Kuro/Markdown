package m6;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import k6.k;
import k6.t;
import l6.e;
import l6.j;
import o6.c;
import o6.d;
import s6.p;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class b implements e, c, l6.b {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f14380x = k.f("GreedyScheduler");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Context f14381p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final j f14382q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final d f14383r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private a f14385t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f14386u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    Boolean f14388w;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Set f14384s = new HashSet();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Object f14387v = new Object();

    public b(Context context, androidx.work.a aVar, u6.a aVar2, j jVar) {
        this.f14381p = context;
        this.f14382q = jVar;
        this.f14383r = new d(context, aVar2, this);
        this.f14385t = new a(this, aVar.k());
    }

    private void g() {
        this.f14388w = Boolean.valueOf(t6.j.b(this.f14381p, this.f14382q.k()));
    }

    private void h() {
        if (this.f14386u) {
            return;
        }
        this.f14382q.o().d(this);
        this.f14386u = true;
    }

    private void i(String str) {
        synchronized (this.f14387v) {
            try {
                for (p pVar : (java.lang.Iterable<p>) this.f14384s) {
                    if (pVar.f18219a.equals(str)) {
                        k.c().a(f14380x, String.format("Stopping tracking for %s", str), new Throwable[0]);
                        this.f14384s.remove(pVar);
                        this.f14383r.d(this.f14384s);
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // l6.e
    public boolean a() {
        return false;
    }

    @Override // o6.c
    public void b(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            k.c().a(f14380x, String.format("Constraints not met: Cancelling work ID %s", str), new Throwable[0]);
            this.f14382q.z(str);
        }
    }

    @Override // l6.b
    public void c(String str, boolean z10) {
        i(str);
    }

    @Override // l6.e
    public void d(String str) {
        if (this.f14388w == null) {
            g();
        }
        if (!this.f14388w.booleanValue()) {
            k.c().d(f14380x, "Ignoring schedule request in non-main process", new Throwable[0]);
            return;
        }
        h();
        k.c().a(f14380x, String.format("Cancelling work ID %s", str), new Throwable[0]);
        a aVar = this.f14385t;
        if (aVar != null) {
            aVar.b(str);
        }
        this.f14382q.z(str);
    }

    @Override // o6.c
    public void e(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            k.c().a(f14380x, String.format("Constraints met: Scheduling work ID %s", str), new Throwable[0]);
            this.f14382q.w(str);
        }
    }

    @Override // l6.e
    public void f(p... pVarArr) {
        if (this.f14388w == null) {
            g();
        }
        if (!this.f14388w.booleanValue()) {
            k.c().d(f14380x, "Ignoring schedule request in a secondary process", new Throwable[0]);
            return;
        }
        h();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (p pVar : pVarArr) {
            long jA = pVar.a();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (pVar.f18220b == t.a.ENQUEUED) {
                if (jCurrentTimeMillis < jA) {
                    a aVar = this.f14385t;
                    if (aVar != null) {
                        aVar.a(pVar);
                    }
                } else if (pVar.b()) {
                    int i10 = Build.VERSION.SDK_INT;
                    if (i10 >= 23 && pVar.f18228j.h()) {
                        k.c().a(f14380x, String.format("Ignoring WorkSpec %s, Requires device idle.", pVar), new Throwable[0]);
                    } else if (i10 < 24 || !pVar.f18228j.e()) {
                        hashSet.add(pVar);
                        hashSet2.add(pVar.f18219a);
                    } else {
                        k.c().a(f14380x, String.format("Ignoring WorkSpec %s, Requires ContentUri triggers.", pVar), new Throwable[0]);
                    }
                } else {
                    k.c().a(f14380x, String.format("Starting work for %s", pVar.f18219a), new Throwable[0]);
                    this.f14382q.w(pVar.f18219a);
                }
            }
        }
        synchronized (this.f14387v) {
            try {
                if (!hashSet.isEmpty()) {
                    k.c().a(f14380x, String.format("Starting tracking for [%s]", TextUtils.join(",", hashSet2)), new Throwable[0]);
                    this.f14384s.addAll(hashSet);
                    this.f14383r.d(this.f14384s);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
