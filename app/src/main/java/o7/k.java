package o7;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class k implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f14903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f14904b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f14905c;

    public k(Executor executor, b bVar) {
        this.f14903a = executor;
        this.f14905c = bVar;
    }

    @Override // o7.p
    public final void a(f fVar) {
        synchronized (this.f14904b) {
            try {
                if (this.f14905c == null) {
                    return;
                }
                this.f14903a.execute(new j(this, fVar));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

static /* bridge */ /* synthetic */ b b(k kVar) {
        return kVar.f14905c;
    }

static /* bridge */ /* synthetic */ Object c(k kVar) {
        return kVar.f14904b;
    }

}
