package k8;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j implements Runnable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final o7.g f13346p;

    j() {
        this.f13346p = null;
    }

    protected abstract void a();

    final o7.g b() {
        return this.f13346p;
    }

    public final void c(Exception exc) {
        o7.g gVar = this.f13346p;
        if (gVar != null) {
            gVar.b(exc);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e10) {
            c(e10);
        }
    }

    public j(o7.g gVar) {
        this.f13346p = gVar;
    }
}
