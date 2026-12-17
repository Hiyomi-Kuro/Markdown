package t8;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements v8.b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private volatile Object f19449p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f19450q = new Object();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final e f19451r;

    public d(e eVar) {
        this.f19451r = eVar;
    }

    @Override // v8.b
    public Object d() {
        if (this.f19449p == null) {
            synchronized (this.f19450q) {
                try {
                    if (this.f19449p == null) {
                        this.f19449p = this.f19451r.get();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f19449p;
    }
}
