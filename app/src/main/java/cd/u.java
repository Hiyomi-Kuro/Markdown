package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class u implements yc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f7355a = new u();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ad.f f7356b = new k1("kotlin.time.Duration", ad.d.i.f1006a);

    private u() {
    }

    @Override // yc.b, yc.j, yc.a
    public ad.f a() {
        return f7356b;
    }

    @Override // yc.j
    public /* bridge */ /* synthetic */ void d(bd.j jVar, Object obj) {
        g(jVar, ((mc.a) obj).O());
    }

    @Override // yc.a
    public /* bridge */ /* synthetic */ Object e(bd.h hVar) {
        return mc.a.j(f(hVar));
    }

    public long f(bd.h hVar) {
        m9.t.e(hVar, "decoder");
        return mc.a.f14497q.c(hVar.n());
    }

    public void g(bd.j jVar, long j10) {
        m9.t.e(jVar, "encoder");
        jVar.E(mc.a.K(j10));
    }
}
