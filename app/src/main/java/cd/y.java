package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class y implements yc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f7379a = new y();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ad.f f7380b = new k1("kotlin.Float", ad.d.e.f1002a);

    private y() {
    }

    @Override // yc.b, yc.j, yc.a
    public ad.f a() {
        return f7380b;
    }

    @Override // yc.j
    public /* bridge */ /* synthetic */ void d(bd.j jVar, Object obj) {
        g(jVar, ((Number) obj).floatValue());
    }

    @Override // yc.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Float e(bd.h hVar) {
        m9.t.e(hVar, "decoder");
        return Float.valueOf(hVar.E());
    }

    public void g(bd.j jVar, float f10) {
        m9.t.e(jVar, "encoder");
        jVar.o(f10);
    }
}
