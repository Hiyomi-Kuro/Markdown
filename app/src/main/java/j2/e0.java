package j2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class e0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f12400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f12401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f12402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f12403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f12404g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f12398a = 1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f12399b = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f12405h = 8.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f12406i = androidx.compose.ui.graphics.j.f2472a.a();

    public final void a(androidx.compose.ui.graphics.g gVar) {
        this.f12398a = gVar.r();
        this.f12399b = gVar.I();
        this.f12400c = gVar.D();
        this.f12401d = gVar.z();
        this.f12402e = gVar.F();
        this.f12403f = gVar.w();
        this.f12404g = gVar.x();
        this.f12405h = gVar.C();
        this.f12406i = gVar.Z0();
    }

    public final void b(e0 e0Var) {
        this.f12398a = e0Var.f12398a;
        this.f12399b = e0Var.f12399b;
        this.f12400c = e0Var.f12400c;
        this.f12401d = e0Var.f12401d;
        this.f12402e = e0Var.f12402e;
        this.f12403f = e0Var.f12403f;
        this.f12404g = e0Var.f12404g;
        this.f12405h = e0Var.f12405h;
        this.f12406i = e0Var.f12406i;
    }

    public final boolean c(e0 e0Var) {
        return this.f12398a == e0Var.f12398a && this.f12399b == e0Var.f12399b && this.f12400c == e0Var.f12400c && this.f12401d == e0Var.f12401d && this.f12402e == e0Var.f12402e && this.f12403f == e0Var.f12403f && this.f12404g == e0Var.f12404g && this.f12405h == e0Var.f12405h && androidx.compose.ui.graphics.j.c(this.f12406i, e0Var.f12406i);
    }
}
