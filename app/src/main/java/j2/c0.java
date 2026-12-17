package j2;


/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n0 f12374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x0.g2 f12375b;

    public c0(n0 n0Var, h2.d0 d0Var) {
        this.f12374a = n0Var;
        this.f12375b = x0.a5.f(d0Var, x0.a5.n());
    }

    private final h2.d0 a() {
        return (h2.d0) this.f12375b.getValue();
    }

    private final void j(h2.d0 d0Var) {
        this.f12375b.setValue(d0Var);
    }

    public final int b(int i10) {
        return a().h(this.f12374a.v0(), this.f12374a.O(), i10);
    }

    public final int c(int i10) {
        return a().i(this.f12374a.v0(), this.f12374a.O(), i10);
    }

    public final int d(int i10) {
        return a().h(this.f12374a.v0(), this.f12374a.N(), i10);
    }

    public final int e(int i10) {
        return a().i(this.f12374a.v0(), this.f12374a.N(), i10);
    }

    public final int f(int i10) {
        return a().d(this.f12374a.v0(), this.f12374a.O(), i10);
    }

    public final int g(int i10) {
        return a().b(this.f12374a.v0(), this.f12374a.O(), i10);
    }

    public final int h(int i10) {
        return a().d(this.f12374a.v0(), this.f12374a.N(), i10);
    }

    public final int i(int i10) {
        return a().b(this.f12374a.v0(), this.f12374a.N(), i10);
    }

    public final void k(h2.d0 d0Var) {
        j(d0Var);
    }
}
