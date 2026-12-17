package ca;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class r extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w1 f7183a;

    public r(w1 w1Var) {
        m9.t.e(w1Var, "delegate");
        this.f7183a = w1Var;
    }

    @Override // ca.u
    public w1 b() {
        return this.f7183a;
    }

    @Override // ca.u
    public String c() {
        return b().b();
    }

    @Override // ca.u
    public u f() {
        u uVarJ = t.j(b().d());
        m9.t.d(uVarJ, "toDescriptorVisibility(...)");
        return uVarJ;
    }
}
