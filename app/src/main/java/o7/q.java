package o7;

import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f14916a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Queue f14917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f14918c;

    q() {
    }

    public final void a(p pVar) {
        synchronized (this.f14916a) {
            try {
                if (this.f14917b == null) {
                    this.f14917b = new ArrayDeque();
                }
                this.f14917b.add(pVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(f fVar) {
        p pVar;
        synchronized (this.f14916a) {
            if (this.f14917b != null && !this.f14918c) {
                this.f14918c = true;
                while (true) {
                    synchronized (this.f14916a) {
                        try {
                            pVar = (p) this.f14917b.poll();
                            if (pVar == null) {
                                this.f14918c = false;
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    pVar.a(fVar);
                }
            }
        }
    }
}
