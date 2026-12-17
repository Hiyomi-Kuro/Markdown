package h2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements b0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final l f11502p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final n f11503q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final o f11504r;

    public h(l lVar, n nVar, o oVar) {
        this.f11502p = lVar;
        this.f11503q = nVar;
        this.f11504r = oVar;
    }

    @Override // h2.l
    public int B(int i10) {
        return this.f11502p.B(i10);
    }

    @Override // h2.l
    public int R(int i10) {
        return this.f11502p.R(i10);
    }

    @Override // h2.l
    public int S(int i10) {
        return this.f11502p.S(i10);
    }

    @Override // h2.b0
    public androidx.compose.ui.layout.s T(long j10) {
        if (this.f11504r == o.Width) {
            return new j(this.f11503q == n.Max ? this.f11502p.S(f3.b.k(j10)) : this.f11502p.R(f3.b.k(j10)), f3.b.g(j10) ? f3.b.k(j10) : 32767);
        }
        return new j(f3.b.h(j10) ? f3.b.l(j10) : 32767, this.f11503q == n.Max ? this.f11502p.B(f3.b.l(j10)) : this.f11502p.m0(f3.b.l(j10)));
    }

    @Override // h2.l
    public Object Y() {
        return this.f11502p.Y();
    }

    @Override // h2.l
    public int m0(int i10) {
        return this.f11502p.m0(i10);
    }
}
