package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class d2 implements yc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d2 f7273a = new d2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ad.f f7274b = c0.a("kotlin.ULong", zc.a.w(m9.w.f14432a));

    private d2() {
    }

    @Override // yc.b, yc.j, yc.a
    public ad.f a() {
        return f7274b;
    }

    @Override // yc.j
    public /* bridge */ /* synthetic */ void d(bd.j jVar, Object obj) {
        g(jVar, ((y8.h0) obj).m());
    }

    @Override // yc.a
    public /* bridge */ /* synthetic */ Object e(bd.h hVar) {
        return y8.h0.a(f(hVar));
    }

    public long f(bd.h hVar) {
        m9.t.e(hVar, "decoder");
        return y8.h0.f(hVar.o(a()).s());
    }

    public void g(bd.j jVar, long j10) {
        m9.t.e(jVar, "encoder");
        jVar.x(a()).B(j10);
    }
}
