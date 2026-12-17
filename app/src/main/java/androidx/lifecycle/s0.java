package androidx.lifecycle;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class s0 implements y8.o {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final t9.c f5034p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final l9.a f5035q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final l9.a f5036r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final l9.a f5037s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private q0 f5038t;

    public s0(t9.c cVar, l9.a aVar, l9.a aVar2, l9.a aVar3) {
        m9.t.e(cVar, "viewModelClass");
        m9.t.e(aVar, "storeProducer");
        m9.t.e(aVar2, "factoryProducer");
        m9.t.e(aVar3, "extrasProducer");
        this.f5034p = cVar;
        this.f5035q = aVar;
        this.f5036r = aVar2;
        this.f5037s = aVar3;
    }

    @Override // y8.o
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public q0 getValue() {
        q0 q0Var = this.f5038t;
        if (q0Var != null) {
            return q0Var;
        }
        q0 q0VarC = t0.f5040b.a((v0) this.f5035q.b(), (t0.c) this.f5036r.b(), (s5.a) this.f5037s.b()).c(this.f5034p);
        this.f5038t = q0VarC;
        return q0VarC;
    }

    @Override // y8.o
    public boolean d() {
        return this.f5038t != null;
    }
}
