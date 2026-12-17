package h2;

import x0.b2;
import x0.b3;
import x0.f2;
import x0.g2;
import x0.r4;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class s0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final androidx.compose.ui.layout.u f11537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final androidx.compose.ui.layout.u f11538g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g2 f11532a = x0.a5.f(Boolean.TRUE, x0.a5.n());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g2 f11533b = x0.a5.f(Boolean.FALSE, x0.a5.n());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b2 f11534c = b3.a(0.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f2 f11535d = r4.a(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b2 f11536e = b3.a(1.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f11539h = q0.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f11540i = q0.a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f11541j = q0.a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f11542k = q0.a();

    public s0(String str) {
        this.f11537f = androidx.compose.ui.layout.w.a(str + " source");
        this.f11538g = androidx.compose.ui.layout.w.a(str + " target");
    }

    public final long a() {
        return this.f11539h;
    }

    public final long b() {
        return this.f11540i;
    }

    public androidx.compose.ui.layout.u c() {
        return this.f11537f;
    }

    public final long d() {
        return this.f11541j;
    }

    public androidx.compose.ui.layout.u e() {
        return this.f11538g;
    }

    public final long f() {
        return this.f11542k;
    }

    public boolean g() {
        return ((Boolean) this.f11533b.getValue()).booleanValue();
    }

    public void h(float f10) {
        this.f11536e.g(f10);
    }

    public void i(boolean z10) {
        this.f11533b.setValue(Boolean.valueOf(z10));
    }

    public final void j(long j10) {
        this.f11539h = j10;
    }

    public void k(long j10) {
        this.f11535d.i(j10);
    }

    public void l(float f10) {
        this.f11534c.g(f10);
    }

    public final void m(long j10) {
        this.f11540i = j10;
    }

    public final void n(long j10) {
        this.f11541j = j10;
    }

    public final void o(long j10) {
        this.f11542k = j10;
    }

    public void p(boolean z10) {
        this.f11532a.setValue(Boolean.valueOf(z10));
    }
}
