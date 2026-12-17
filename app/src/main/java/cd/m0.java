package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class m0 implements yc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m0 f7313a = new m0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ad.f f7314b = new k1("kotlin.Long", ad.d.g.f1004a);

    private m0() {
    }

    @Override // yc.b, yc.j, yc.a
    public ad.f a() {
        return f7314b;
    }

    @Override // yc.j
    public /* bridge */ /* synthetic */ void d(bd.j jVar, Object obj) {
        g(jVar, ((Number) obj).longValue());
    }

    @Override // yc.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Long e(bd.h hVar) {
        m9.t.e(hVar, "decoder");
        return Long.valueOf(hVar.s());
    }

    public void g(bd.j jVar, long j10) {
        m9.t.e(jVar, "encoder");
        jVar.B(j10);
    }
}
