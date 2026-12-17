package u0;

import x0.g2;
import z.i1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements i1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g2 f19941b;

    public j(i1 i1Var) {
        this.f19941b = x0.a5.f(i1Var, x0.a5.n());
    }

    @Override // z.i1
    public int a(f3.e eVar, f3.v vVar) {
        return e().a(eVar, vVar);
    }

    @Override // z.i1
    public int b(f3.e eVar) {
        return e().b(eVar);
    }

    @Override // z.i1
    public int c(f3.e eVar) {
        return e().c(eVar);
    }

    @Override // z.i1
    public int d(f3.e eVar, f3.v vVar) {
        return e().d(eVar, vVar);
    }

    public final i1 e() {
        return (i1) this.f19941b.getValue();
    }

    public final void f(i1 i1Var) {
        this.f19941b.setValue(i1Var);
    }
}
