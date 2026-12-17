package yb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z extends d2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d2 f24037c;

    public z(d2 d2Var) {
        m9.t.e(d2Var, "substitution");
        this.f24037c = d2Var;
    }

    @Override // yb.d2
    public boolean a() {
        return this.f24037c.a();
    }

    @Override // yb.d2
    public da.h d(da.h hVar) {
        m9.t.e(hVar, "annotations");
        return this.f24037c.d(hVar);
    }

    @Override // yb.d2
    public a2 e(r0 r0Var) {
        m9.t.e(r0Var, "key");
        return this.f24037c.e(r0Var);
    }

    @Override // yb.d2
    public boolean f() {
        return this.f24037c.f();
    }

    @Override // yb.d2
    public r0 g(r0 r0Var, m2 m2Var) {
        m9.t.e(r0Var, "topLevelType");
        m9.t.e(m2Var, "position");
        return this.f24037c.g(r0Var, m2Var);
    }
}
