package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class f0 implements yc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f0 f7282a = new f0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ad.f f7283b = new k1("kotlin.Int", ad.d.f.f1003a);

    private f0() {
    }

    @Override // yc.b, yc.j, yc.a
    public ad.f a() {
        return f7283b;
    }

    @Override // yc.j
    public /* bridge */ /* synthetic */ void d(bd.j jVar, Object obj) {
        g(jVar, ((Number) obj).intValue());
    }

    @Override // yc.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Integer e(bd.h hVar) {
        m9.t.e(hVar, "decoder");
        return Integer.valueOf(hVar.j());
    }

    public void g(bd.j jVar, int i10) {
        m9.t.e(jVar, "encoder");
        jVar.A(i10);
    }
}
