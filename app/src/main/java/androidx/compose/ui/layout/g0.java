package androidx.compose.ui.layout;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class g0 implements f0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u f2568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final u f2569d;

    public g0(String str) {
        this.f2567b = str;
        this.f2568c = w.a(str);
        this.f2569d = w.a(str + " maximum");
    }

    @Override // androidx.compose.ui.layout.f0
    public u a() {
        return this.f2568c;
    }

    @Override // androidx.compose.ui.layout.f0
    public u b() {
        return this.f2569d;
    }

    public String toString() {
        return this.f2567b;
    }
}
