package m3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class g extends f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f14316m;

    public g(p pVar) {
        super(pVar);
        if (pVar instanceof l) {
            this.f14299e = f.a.HORIZONTAL_DIMENSION;
        } else {
            this.f14299e = f.a.VERTICAL_DIMENSION;
        }
    }

    @Override // m3.f
    public void d(int i10) {
        if (this.f14304j) {
            return;
        }
        this.f14304j = true;
        this.f14301g = i10;
        for (d dVar : (java.lang.Iterable<d>) this.f14305k) {
            dVar.a(dVar);
        }
    }
}
