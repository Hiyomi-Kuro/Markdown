package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class h2 implements yc.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h2 f7291b = new h2();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ w0 f7292a = new w0("kotlin.Unit", y8.n0.f23721a);

    private h2() {
    }

    @Override // yc.b, yc.j, yc.a
    public ad.f a() {
        return this.f7292a.a();
    }

    @Override // yc.a
    public /* bridge */ /* synthetic */ Object e(bd.h hVar) {
        f(hVar);
        return y8.n0.f23721a;
    }

    public void f(bd.h hVar) {
        m9.t.e(hVar, "decoder");
        this.f7292a.e(hVar);
    }

    public void g(bd.j jVar, y8.n0 n0Var) {
        m9.t.e(jVar, "encoder");
        m9.t.e(n0Var, "value");
        this.f7292a.d(jVar, n0Var);
    }

    @Override
    public void d(bd.j encoder, Object value) {
        g(encoder, (y8.n0) value);
    }
}
