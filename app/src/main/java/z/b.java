package z;

import f4.u1;
import x0.g2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements i1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f24063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f24064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g2 f24065d = x0.a5.f(u3.f.f20219e, x0.a5.n());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final g2 f24066e = x0.a5.f(Boolean.TRUE, x0.a5.n());

    public b(int i10, String str) {
        this.f24063b = i10;
        this.f24064c = str;
    }

    private final void g(boolean z10) {
        this.f24066e.setValue(Boolean.valueOf(z10));
    }

    @Override // z.i1
    public int a(f3.e eVar, f3.v vVar) {
        return e().f20220a;
    }

    @Override // z.i1
    public int b(f3.e eVar) {
        return e().f20221b;
    }

    @Override // z.i1
    public int c(f3.e eVar) {
        return e().f20223d;
    }

    @Override // z.i1
    public int d(f3.e eVar, f3.v vVar) {
        return e().f20222c;
    }

    public final u3.f e() {
        return (u3.f) this.f24065d.getValue();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f24063b == ((b) obj).f24063b;
    }

    public final void f(u3.f fVar) {
        this.f24065d.setValue(fVar);
    }

    public final void h(u1 u1Var, int i10) {
        if (i10 == 0 || (i10 & this.f24063b) != 0) {
            f(u1Var.f(this.f24063b));
            g(u1Var.q(this.f24063b));
        }
    }

    public int hashCode() {
        return this.f24063b;
    }

    public String toString() {
        return this.f24064c + '(' + e().f20220a + ", " + e().f20221b + ", " + e().f20222c + ", " + e().f20223d + ')';
    }
}
