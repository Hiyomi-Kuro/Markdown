package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class a2 implements yc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a2 f7250a = new a2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ad.f f7251b = c0.a("kotlin.UInt", zc.a.v(m9.s.f14427a));

    private a2() {
    }

    @Override // yc.b, yc.j, yc.a
    public ad.f a() {
        return f7251b;
    }

    @Override // yc.j
    public /* bridge */ /* synthetic */ void d(bd.j jVar, Object obj) {
        g(jVar, ((y8.f0) obj).l());
    }

    @Override // yc.a
    public /* bridge */ /* synthetic */ Object e(bd.h hVar) {
        return y8.f0.a(f(hVar));
    }

    public int f(bd.h hVar) {
        m9.t.e(hVar, "decoder");
        return y8.f0.f(hVar.o(a()).j());
    }

    public void g(bd.j jVar, int i10) {
        m9.t.e(jVar, "encoder");
        jVar.x(a()).A(i10);
    }
}
