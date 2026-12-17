package sc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class u implements c9.e, e9.e {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final c9.e f18379p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final c9.i f18380q;

    public u(c9.e eVar, c9.i iVar) {
        this.f18379p = eVar;
        this.f18380q = iVar;
    }

    @Override // e9.e
    public e9.e g() {
        c9.e eVar = this.f18379p;
        if (eVar instanceof e9.e) {
            return (e9.e) eVar;
        }
        return null;
    }

    @Override // c9.e
    public c9.i getContext() {
        return this.f18380q;
    }

    @Override // c9.e
    public void o(Object obj) {
        this.f18379p.o(obj);
    }
}
