package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class t0 implements yc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final yc.b f7350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ad.f f7351b;

    public t0(yc.b bVar) {
        m9.t.e(bVar, "serializer");
        this.f7350a = bVar;
        this.f7351b = new m1(bVar.a());
    }

    @Override // yc.b, yc.j, yc.a
    public ad.f a() {
        return this.f7351b;
    }

    @Override // yc.j
    public void d(bd.j jVar, Object obj) {
        m9.t.e(jVar, "encoder");
        if (obj == null) {
            jVar.e();
        } else {
            jVar.s();
            jVar.m(this.f7350a, obj);
        }
    }

    @Override // yc.a
    public Object e(bd.h hVar) {
        m9.t.e(hVar, "decoder");
        return hVar.u() ? hVar.q(this.f7350a) : hVar.m();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && t0.class == obj.getClass() && m9.t.a(this.f7350a, ((t0) obj).f7350a);
    }

    public int hashCode() {
        return this.f7350a.hashCode();
    }
}
