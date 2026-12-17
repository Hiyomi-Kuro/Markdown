package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class t implements yc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f7348a = new t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ad.f f7349b = new k1("kotlin.Double", ad.d.C0018d.f1001a);

    private t() {
    }

    @Override // yc.b, yc.j, yc.a
    public ad.f a() {
        return f7349b;
    }

    @Override // yc.j
    public /* bridge */ /* synthetic */ void d(bd.j jVar, Object obj) {
        g(jVar, ((Number) obj).doubleValue());
    }

    @Override // yc.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Double e(bd.h hVar) {
        m9.t.e(hVar, "decoder");
        return Double.valueOf(hVar.G());
    }

    public void g(bd.j jVar, double d10) {
        m9.t.e(jVar, "encoder");
        jVar.h(d10);
    }
}
