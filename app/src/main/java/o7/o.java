package o7;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class o implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f14913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f14914b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f14915c;

    public o(Executor executor, d dVar) {
        this.f14913a = executor;
        this.f14915c = dVar;
    }

    @Override // o7.p
    public final void a(f fVar) {
        if (fVar.h()) {
            synchronized (this.f14914b) {
                try {
                    if (this.f14915c == null) {
                        return;
                    }
                    this.f14913a.execute(new n(this, fVar));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

static /* bridge */ /* synthetic */ d b(o oVar) {
        return oVar.f14915c;
    }

static /* bridge */ /* synthetic */ Object c(o oVar) {
        return oVar.f14914b;
    }

}
