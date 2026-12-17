package ya;

/* JADX INFO: loaded from: classes2.dex */
class a implements l9.l {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final e f23744p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final e.a f23745q;

    public a(e eVar, e.a aVar) {
        this.f23744p = eVar;
        this.f23745q = aVar;
    }

    @Override // l9.l
    public Object m(Object obj) {
        return Boolean.valueOf(e.l(this.f23744p, this.f23745q, obj));
    }
}
