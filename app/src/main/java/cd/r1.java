package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class r1 implements yc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final r1 f7340a = new r1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ad.f f7341b = new k1("kotlin.String", ad.d.i.f1006a);

    private r1() {
    }

    @Override // yc.b, yc.j, yc.a
    public ad.f a() {
        return f7341b;
    }

    @Override // yc.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public String e(bd.h hVar) {
        m9.t.e(hVar, "decoder");
        return hVar.n();
    }

    public void g(bd.j jVar, String str) {
        m9.t.e(jVar, "encoder");
        m9.t.e(str, "value");
        jVar.E(str);
    }

    @Override
    public void d(bd.j encoder, Object value) {
        g(encoder, (String) value);
    }
}
