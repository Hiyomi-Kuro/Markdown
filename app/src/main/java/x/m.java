package x;

import rc.q;
import rc.w;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class m implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f22520a = w.b(0, 16, qc.a.DROP_OLDEST, 1, null);

    @Override // x.l
    public boolean a(i iVar) {
        return c().p(iVar);
    }

    @Override // x.l
    public Object b(i iVar, c9.e eVar) {
        Object objC = c().c(iVar, eVar);
        return objC == d9.b.f() ? objC : n0.f23721a;
    }

    @Override // x.j
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public q c() {
        return this.f22520a;
    }
}
