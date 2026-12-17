package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class i2 implements yc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i2 f7297a = new i2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ad.f f7298b = new k1("kotlin.uuid.Uuid", ad.d.i.f1006a);

    private i2() {
    }

    @Override // yc.b, yc.j, yc.a
    public ad.f a() {
        return f7298b;
    }

    @Override // yc.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public nc.a e(bd.h hVar) {
        m9.t.e(hVar, "decoder");
        return nc.a.f14755r.c(hVar.n());
    }

    public void g(bd.j jVar, nc.a aVar) {
        m9.t.e(jVar, "encoder");
        m9.t.e(aVar, "value");
        jVar.E(aVar.toString());
    }

    @Override
    public void d(bd.j encoder, Object value) {
        g(encoder, (nc.a) value);
    }
}
