package ed;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f9830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f9831b;

    public h(t tVar) {
        m9.t.e(tVar, "writer");
        this.f9830a = tVar;
        this.f9831b = true;
    }

    public final boolean a() {
        return this.f9831b;
    }

    public void b() {
        this.f9831b = true;
    }

    public void c() {
        this.f9831b = false;
    }

    public void d() {
        this.f9831b = false;
    }

    public void e(byte b10) {
        this.f9830a.writeLong(b10);
    }

    public final void f(char c10) {
        this.f9830a.a(c10);
    }

    public void g(double d10) {
        this.f9830a.c(String.valueOf(d10));
    }

    public void h(float f10) {
        this.f9830a.c(String.valueOf(f10));
    }

    public void i(int i10) {
        this.f9830a.writeLong(i10);
    }

    public void j(long j10) {
        this.f9830a.writeLong(j10);
    }

    public final void k(String str) {
        m9.t.e(str, "v");
        this.f9830a.c(str);
    }

    public void l(short s10) {
        this.f9830a.writeLong(s10);
    }

    public void m(boolean z10) {
        this.f9830a.c(String.valueOf(z10));
    }

    public void n(String str) {
        m9.t.e(str, "value");
        this.f9830a.b(str);
    }

    protected final void o(boolean z10) {
        this.f9831b = z10;
    }

    public void p() {
    }

    public void q() {
    }
}
