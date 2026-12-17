package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class k implements yc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f7303a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ad.f f7304b = new k1("kotlin.Byte", ad.d.b.f999a);

    private k() {
    }

    @Override // yc.b, yc.j, yc.a
    public ad.f a() {
        return f7304b;
    }

    @Override // yc.j
    public /* bridge */ /* synthetic */ void d(bd.j jVar, Object obj) {
        g(jVar, ((Number) obj).byteValue());
    }

    @Override // yc.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Byte e(bd.h hVar) {
        m9.t.e(hVar, "decoder");
        return Byte.valueOf(hVar.B());
    }

    public void g(bd.j jVar, byte b10) {
        m9.t.e(jVar, "encoder");
        jVar.k(b10);
    }
}
