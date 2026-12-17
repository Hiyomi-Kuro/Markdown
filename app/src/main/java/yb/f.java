package yb;

/* JADX INFO: loaded from: classes2.dex */
class f implements l9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final t1 f23890p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final cc.s f23891q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final cc.j f23892r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final cc.j f23893s;

    public f(t1 t1Var, cc.s sVar, cc.j jVar, cc.j jVar2) {
        this.f23890p = t1Var;
        this.f23891q = sVar;
        this.f23892r = jVar;
        this.f23893s = jVar2;
    }

    @Override // l9.a
    public Object b() {
        return Boolean.valueOf(g.z(this.f23890p, this.f23891q, this.f23892r, this.f23893s));
    }
}
