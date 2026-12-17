package j0;

import y8.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f12305a;

    public final g a() {
        return this.f12305a;
    }

    public abstract void b();

    public final g c() {
        g gVar = this.f12305a;
        if (gVar != null) {
            return gVar;
        }
        y.e.d("ToolbarRequester is not initialized.");
        throw new k();
    }

    public final void d(g gVar) {
        this.f12305a = gVar;
    }

    public abstract void e();
}
