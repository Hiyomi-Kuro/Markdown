package rb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final xb.i f17377b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public i(l9.a aVar) {
        this(null, aVar, 1, null);
        m9.t.e(aVar, "getScope");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k k(l9.a aVar) {
        k kVar = (k) aVar.b();
        return kVar instanceof rb.a ? ((rb.a) kVar).h() : kVar;
    }

    @Override // rb.a
    protected k i() {
        return (k) this.f17377b.b();
    }

    public i(xb.n nVar, l9.a aVar) {
        m9.t.e(nVar, "storageManager");
        m9.t.e(aVar, "getScope");
        this.f17377b = nVar.f(new h(aVar));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private static xb.n __r808DefaultLocks() {
        xb.n value = xb.f.f23198e;
        m9.t.d(value, "NO_LOCKS");
        return value;
    }

    public /* synthetic */ i(xb.n nVar, l9.a aVar, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? __r808DefaultLocks() : nVar, aVar);
    }
}
