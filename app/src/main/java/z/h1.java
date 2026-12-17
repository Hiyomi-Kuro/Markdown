package z;

import x0.g2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h1 implements i1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f24115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g2 f24116c;

    public h1(g0 g0Var, String str) {
        this.f24115b = str;
        this.f24116c = x0.a5.f(g0Var, x0.a5.n());
    }

    @Override // z.i1
    public int a(f3.e eVar, f3.v vVar) {
        return e().b();
    }

    @Override // z.i1
    public int b(f3.e eVar) {
        return e().d();
    }

    @Override // z.i1
    public int c(f3.e eVar) {
        return e().a();
    }

    @Override // z.i1
    public int d(f3.e eVar, f3.v vVar) {
        return e().c();
    }

    public final g0 e() {
        return (g0) this.f24116c.getValue();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h1) {
            return m9.t.a(e(), ((h1) obj).e());
        }
        return false;
    }

    public final void f(g0 g0Var) {
        this.f24116c.setValue(g0Var);
    }

    public int hashCode() {
        return this.f24115b.hashCode();
    }

    public String toString() {
        return this.f24115b + "(left=" + e().b() + ", top=" + e().d() + ", right=" + e().c() + ", bottom=" + e().a() + ')';
    }
}
