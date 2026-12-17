package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class q1 implements yc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q1 f7333a = new q1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ad.f f7334b = new k1("kotlin.Short", ad.d.h.f1005a);

    private q1() {
    }

    @Override // yc.b, yc.j, yc.a
    public ad.f a() {
        return f7334b;
    }

    @Override // yc.j
    public /* bridge */ /* synthetic */ void d(bd.j jVar, Object obj) {
        g(jVar, ((Number) obj).shortValue());
    }

    @Override // yc.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Short e(bd.h hVar) {
        m9.t.e(hVar, "decoder");
        return Short.valueOf(hVar.D());
    }

    public void g(bd.j jVar, short s10) {
        m9.t.e(jVar, "encoder");
        jVar.i(s10);
    }
}
