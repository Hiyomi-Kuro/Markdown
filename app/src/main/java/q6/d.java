package q6;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import k6.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f16828f = k.f("ConstraintTracker");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final u6.a f16829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Context f16830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f16831c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f16832d = new LinkedHashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Object f16833e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ List f16834p;

        a(List list) {
            this.f16834p = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f16834p.iterator();
            while (it.hasNext()) {
                ((o6.a) it.next()).a(d.this.f16833e);
            }
        }
    }

    d(Context context, u6.a aVar) {
        this.f16830b = context.getApplicationContext();
        this.f16829a = aVar;
    }

    public void a(o6.a aVar) {
        synchronized (this.f16831c) {
            try {
                if (this.f16832d.add(aVar)) {
                    if (this.f16832d.size() == 1) {
                        this.f16833e = b();
                        k.c().a(f16828f, String.format("%s: initial state = %s", getClass().getSimpleName(), this.f16833e), new Throwable[0]);
                        e();
                    }
                    aVar.a(this.f16833e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract Object b();

    public void c(o6.a aVar) {
        synchronized (this.f16831c) {
            try {
                if (this.f16832d.remove(aVar) && this.f16832d.isEmpty()) {
                    f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(Object obj) {
        synchronized (this.f16831c) {
            try {
                Object obj2 = this.f16833e;
                if (obj2 != obj && (obj2 == null || !obj2.equals(obj))) {
                    this.f16833e = obj;
                    this.f16829a.a().execute(new a(new ArrayList(this.f16832d)));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void e();

    public abstract void f();
}
