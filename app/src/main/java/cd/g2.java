package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class g2 implements yc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g2 f7287a = new g2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ad.f f7288b = c0.a("kotlin.UShort", zc.a.x(m9.s0.f14428a));

    private g2() {
    }

    @Override // yc.b, yc.j, yc.a
    public ad.f a() {
        return f7288b;
    }

    @Override // yc.j
    public /* bridge */ /* synthetic */ void d(bd.j jVar, Object obj) {
        g(jVar, ((y8.k0) obj).l());
    }

    @Override // yc.a
    public /* bridge */ /* synthetic */ Object e(bd.h hVar) {
        return y8.k0.a(f(hVar));
    }

    public short f(bd.h hVar) {
        m9.t.e(hVar, "decoder");
        return y8.k0.f(hVar.o(a()).D());
    }

    public void g(bd.j jVar, short s10) {
        m9.t.e(jVar, "encoder");
        jVar.x(a()).i(s10);
    }
}
