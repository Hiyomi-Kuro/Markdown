package kb;

/* JADX INFO: loaded from: classes2.dex */
class f implements l9.p {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ca.a f13392p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ca.a f13393q;

    public f(ca.a aVar, ca.a aVar2) {
        this.f13392p = aVar;
        this.f13393q = aVar2;
    }

    @Override // l9.p
    public Object u(Object obj, Object obj2) {
        return Boolean.valueOf(g.i(this.f13392p, this.f13393q, (ca.m) obj, (ca.m) obj2));
    }
}
