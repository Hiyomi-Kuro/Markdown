package rc;

import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
class b extends sc.e {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final l9.p f17411s;

    public /* synthetic */ b(l9.p pVar, c9.i iVar, int i10, qc.a aVar, int i11, m9.k kVar) {
        this(pVar, (i11 & 2) != 0 ? c9.j.f7120p : iVar, (i11 & 4) != 0 ? -2 : i10, (i11 & 8) != 0 ? qc.a.SUSPEND : aVar);
    }

    static /* synthetic */ Object m(b bVar, qc.r rVar, c9.e eVar) {
        Object objU = bVar.f17411s.u(rVar, eVar);
        return objU == d9.b.f() ? objU : n0.f23721a;
    }

    @Override // sc.e
    protected Object f(qc.r rVar, c9.e eVar) {
        return m(this, rVar, eVar);
    }

    @Override // sc.e
    protected sc.e g(c9.i iVar, int i10, qc.a aVar) {
        return new b(this.f17411s, iVar, i10, aVar);
    }

    @Override // sc.e
    public String toString() {
        return "block[" + this.f17411s + "] -> " + super.toString();
    }

    public b(l9.p pVar, c9.i iVar, int i10, qc.a aVar) {
        super(iVar, i10, aVar);
        this.f17411s = pVar;
    }
}
