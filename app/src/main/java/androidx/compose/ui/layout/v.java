package androidx.compose.ui.layout;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class v implements u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e0 f2636c = new e0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f2637d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private e0 f2638e = new e0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f2639f = new c();

    public v(String str) {
        this.f2635b = str;
    }

    @Override // androidx.compose.ui.layout.u
    public e0 h() {
        return this.f2636c;
    }

    @Override // androidx.compose.ui.layout.u
    public e0 o() {
        return this.f2638e;
    }

    @Override // androidx.compose.ui.layout.u
    public c r() {
        return this.f2639f;
    }

    @Override // androidx.compose.ui.layout.u
    public c s() {
        return this.f2637d;
    }

    public String toString() {
        if (this.f2635b == null) {
            return super.toString();
        }
        return "RectRulers(" + this.f2635b + ')';
    }
}
