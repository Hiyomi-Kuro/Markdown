package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class x1 implements yc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x1 f7377a = new x1();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ad.f f7378b = c0.a("kotlin.UByte", zc.a.r(m9.e.f14401a));

    private x1() {
    }

    @Override // yc.b, yc.j, yc.a
    public ad.f a() {
        return f7378b;
    }

    @Override // yc.j
    public /* bridge */ /* synthetic */ void d(bd.j jVar, Object obj) {
        g(jVar, ((y8.d0) obj).l());
    }

    @Override // yc.a
    public /* bridge */ /* synthetic */ Object e(bd.h hVar) {
        return y8.d0.a(f(hVar));
    }

    public byte f(bd.h hVar) {
        m9.t.e(hVar, "decoder");
        return y8.d0.f(hVar.o(a()).B());
    }

    public void g(bd.j jVar, byte b10) {
        m9.t.e(jVar, "encoder");
        jVar.x(a()).k(b10);
    }
}
