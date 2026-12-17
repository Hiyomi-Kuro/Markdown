package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class w0 implements a4 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final l9.l f22942p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private __NativeAlias_x0_2c7c1a f22943q;

    public w0(l9.l lVar) {
        this.f22942p = lVar;
    }

    @Override // x0.a4
    public void e() {
    }

    @Override // x0.a4
    public void g() {
        __NativeAlias_x0_2c7c1a x0Var = this.f22943q;
        if (x0Var != null) {
            x0Var.a();
        }
        this.f22943q = null;
    }

    @Override // x0.a4
    public void h() {
        this.f22943q = (__NativeAlias_x0_2c7c1a) this.f22942p.m(b1.f());
    }
}
