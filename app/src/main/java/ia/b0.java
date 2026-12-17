package ia;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class b0 extends u implements xa.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final gb.c f11965a;

    public b0(gb.c cVar) {
        m9.t.e(cVar, "fqName");
        this.f11965a = cVar;
    }

    @Override // xa.u
    public Collection C() {
        return z8.u.l();
    }

    @Override // xa.d
    public xa.a b(gb.c cVar) {
        m9.t.e(cVar, "fqName");
        return null;
    }

    @Override // xa.u
    public gb.c e() {
        return this.f11965a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof b0) && m9.t.a(e(), ((b0) obj).e());
    }

    public int hashCode() {
        return e().hashCode();
    }

    @Override // xa.d
    public boolean n() {
        return false;
    }

    public String toString() {
        return b0.class.getName() + ": " + e();
    }

    @Override // xa.u
    public Collection v(l9.l lVar) {
        m9.t.e(lVar, "nameFilter");
        return z8.u.l();
    }

    @Override // xa.d
    public List getAnnotations() {
        return z8.u.l();
    }
}
