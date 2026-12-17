package sc;

import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends g {
    public /* synthetic */ h(rc.d dVar, c9.i iVar, int i10, qc.a aVar, int i11, m9.k kVar) {
        this(dVar, (i11 & 2) != 0 ? c9.j.f7120p : iVar, (i11 & 4) != 0 ? -3 : i10, (i11 & 8) != 0 ? qc.a.SUSPEND : aVar);
    }

    @Override // sc.e
    protected e g(c9.i iVar, int i10, qc.a aVar) {
        return new h(this.f18338s, iVar, i10, aVar);
    }

    @Override // sc.e
    public rc.d h() {
        return this.f18338s;
    }

    @Override // sc.g
    protected Object s(rc.e eVar, c9.e eVar2) {
        Object objA = this.f18338s.a(eVar, eVar2);
        return objA == d9.b.f() ? objA : n0.f23721a;
    }

    public h(rc.d dVar, c9.i iVar, int i10, qc.a aVar) {
        super(dVar, iVar, i10, aVar);
    }
}
