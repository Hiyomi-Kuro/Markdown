package kb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class m extends n {
    @Override // kb.n
    public void b(ca.b bVar, ca.b bVar2) {
        m9.t.e(bVar, "first");
        m9.t.e(bVar2, "second");
        e(bVar, bVar2);
    }

    @Override // kb.n
    public void c(ca.b bVar, ca.b bVar2) {
        m9.t.e(bVar, "fromSuper");
        m9.t.e(bVar2, "fromCurrent");
        e(bVar, bVar2);
    }

    protected abstract void e(ca.b bVar, ca.b bVar2);
}
