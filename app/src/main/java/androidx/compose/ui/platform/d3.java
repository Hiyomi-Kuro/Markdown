package androidx.compose.ui.platform;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d3 implements c5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private l9.a f2845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private x0.g2 f2846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x0.g2 f2847c = x0.a5.f(Boolean.FALSE, x0.a5.n());

    public static final x0.g2 b(d3 owner) {
        return owner.f2846b;
    }

    @Override // androidx.compose.ui.platform.c5
    public boolean a() {
        return ((Boolean) this.f2847c.getValue()).booleanValue();
    }

    public void c(int i10) {
        d5.f2849a.a().setValue(d2.l0.a(i10));
    }

    public final void d(l9.a aVar) {
        if (this.f2846b == null) {
            this.f2845a = aVar;
        }
    }

    public void e(boolean z10) {
        this.f2847c.setValue(Boolean.valueOf(z10));
    }
}
