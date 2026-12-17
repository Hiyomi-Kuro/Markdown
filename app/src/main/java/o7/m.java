package o7;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class m implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f14908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f14909b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f14910c;

    public m(Executor executor, c cVar) {
        this.f14908a = executor;
        this.f14910c = cVar;
    }

    @Override // o7.p
    public final void a(f fVar) {
        if (fVar.h() || fVar.f()) {
            return;
        }
        synchronized (this.f14909b) {
            try {
                if (this.f14910c == null) {
                    return;
                }
                this.f14908a.execute(new l(this, fVar));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

static /* bridge */ /* synthetic */ c b(m mVar) {
        return mVar.f14910c;
    }

static /* bridge */ /* synthetic */ Object c(m mVar) {
        return mVar.f14909b;
    }

}
