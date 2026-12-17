package f1;

import java.util.concurrent.atomic.AtomicReference;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f9969a = new AtomicReference(r.a());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f9970b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f9971c;

    public final Object a() {
        long jA = v.a();
        return jA == u.a() ? this.f9971c : ((t) this.f9969a.get()).b(jA);
    }

    public final void b(Object obj) {
        long jA = v.a();
        if (jA == u.a()) {
            this.f9971c = obj;
            return;
        }
        synchronized (this.f9970b) {
            t tVar = (t) this.f9969a.get();
            if (tVar.d(jA, obj)) {
                return;
            }
            this.f9969a.set(tVar.c(jA, obj));
            n0 n0Var = n0.f23721a;
        }
    }
}
