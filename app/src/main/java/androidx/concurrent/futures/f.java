package androidx.concurrent.futures;

import java.util.concurrent.ExecutionException;
import m9.t;
import oc.m;
import y8.x;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class f implements Runnable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final m8.a f3327p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final m f3328q;

    public f(m8.a aVar, m mVar) {
        t.f(aVar, "futureToObserve");
        t.f(mVar, "continuation");
        this.f3327p = aVar;
        this.f3328q = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f3327p.isCancelled()) {
            m.a.a(this.f3328q, null, 1, null);
            return;
        }
        try {
            m mVar = this.f3328q;
            x.a aVar = x.f23732q;
            mVar.o(x.b(a.j(this.f3327p)));
        } catch (ExecutionException e10) {
            m mVar2 = this.f3328q;
            Throwable thC = d.c(e10);
            x.a aVar2 = x.f23732q;
            mVar2.o(x.b(y.a(thC)));
        }
    }
}
