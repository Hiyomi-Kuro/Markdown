package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements yc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f7289a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ad.f f7290b = new k1("kotlin.Boolean", ad.d.a.f998a);

    private h() {
    }

    @Override // yc.b, yc.j, yc.a
    public ad.f a() {
        return f7290b;
    }

    @Override // yc.j
    public /* bridge */ /* synthetic */ void d(bd.j jVar, Object obj) {
        g(jVar, ((Boolean) obj).booleanValue());
    }

    @Override // yc.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Boolean e(bd.h hVar) {
        m9.t.e(hVar, "decoder");
        return Boolean.valueOf(hVar.e());
    }

    public void g(bd.j jVar, boolean z10) {
        m9.t.e(jVar, "encoder");
        jVar.l(z10);
    }
}
