package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class s0 implements yc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s0 f7343a = new s0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ad.f f7344b = r0.f7337a;

    private s0() {
    }

    @Override // yc.b, yc.j, yc.a
    public ad.f a() {
        return f7344b;
    }

    @Override // yc.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Void e(bd.h hVar) {
        m9.t.e(hVar, "decoder");
        throw new yc.i("'kotlin.Nothing' does not have instances");
    }

    public void g(bd.j jVar, Void r10) {
        m9.t.e(jVar, "encoder");
        m9.t.e(r10, "value");
        throw new yc.i("'kotlin.Nothing' cannot be serialized");
    }

    @Override
    public void d(bd.j encoder, Object value) {
        g(encoder, (Void) value);
    }
}
