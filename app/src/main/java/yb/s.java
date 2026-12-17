package yb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class s extends o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final da.h f23980a;

    public s(da.h hVar) {
        m9.t.e(hVar, "annotations");
        this.f23980a = hVar;
    }

    @Override // yb.o1
    public t9.c b() {
        return m9.p0.b(s.class);
    }


    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public s a(s sVar) {
        return sVar == null ? this : new s(da.j.a(this.f23980a, sVar.f23980a));
    }

    public final da.h e() {
        return this.f23980a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof s) {
            return m9.t.a(((s) obj).f23980a, this.f23980a);
        }
        return false;
    }


    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public s c(s sVar) {
        if (m9.t.a(sVar, this)) {
            return this;
        }
        return null;
    }

    public int hashCode() {
        return this.f23980a.hashCode();
    }


    @Override
    public o1 a(o1 value) {
        return a((s) value);
    }

    @Override
    public o1 c(o1 value) {
        return c((s) value);
    }
}
