package w1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private l9.l f21987a;

    public /* synthetic */ l(m9.k kVar) {
        this();
    }

    public abstract void a(t1.g gVar);

    public l9.l b() {
        return this.f21987a;
    }

    public final void c() {
        l9.l lVarB = b();
        if (lVarB != null) {
            lVarB.m(this);
        }
    }

    public void d(l9.l lVar) {
        this.f21987a = lVar;
    }

    private l() {
    }
}
