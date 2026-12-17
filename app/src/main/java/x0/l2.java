package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class l2 implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f22710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f22711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22712c;

    public l2(e eVar, int i10) {
        this.f22710a = eVar;
        this.f22711b = i10;
    }

    @Override // x0.e
    public Object a() {
        return this.f22710a.a();
    }

    @Override // x0.e
    public void b(int i10, int i11) {
        this.f22710a.b(i10 + (this.f22712c == 0 ? this.f22711b : 0), i11);
    }

    @Override // x0.e
    public void c(int i10, Object obj) {
        this.f22710a.c(i10 + (this.f22712c == 0 ? this.f22711b : 0), obj);
    }

    @Override // x0.e
    public void clear() {
        y.t("Clear is not valid on OffsetApplier");
    }

    @Override // x0.e
    public void d(Object obj) {
        this.f22712c++;
        this.f22710a.d(obj);
    }

    @Override // x0.e
    public void e() {
        this.f22710a.e();
    }

    @Override // x0.e
    public /* synthetic */ void f() {
        d.b(this);
    }

    @Override // x0.e
    public void g(l9.p pVar, Object obj) {
        this.f22710a.g(pVar, obj);
    }

    @Override // x0.e
    public void h(int i10, int i11, int i12) {
        int i13 = this.f22712c == 0 ? this.f22711b : 0;
        this.f22710a.h(i10 + i13, i11 + i13, i12);
    }

    @Override // x0.e
    public void i() {
        if (!(this.f22712c > 0)) {
            y.t("OffsetApplier up called with no corresponding down");
        }
        this.f22712c--;
        this.f22710a.i();
    }

    @Override // x0.e
    public void j(int i10, Object obj) {
        this.f22710a.j(i10 + (this.f22712c == 0 ? this.f22711b : 0), obj);
    }

    @Override // x0.e
    public /* synthetic */ void k() {
        d.c(this);
    }
}
