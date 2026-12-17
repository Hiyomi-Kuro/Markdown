package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k3 f22687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f22689c;

    public k1(k3 k3Var, int i10, Object obj) {
        this.f22687a = k3Var;
        this.f22688b = i10;
        this.f22689c = obj;
    }

    public final Object a() {
        return this.f22689c;
    }

    public final int b() {
        return this.f22688b;
    }

    public final k3 c() {
        return this.f22687a;
    }

    public final boolean d() {
        return this.f22687a.x(this.f22689c);
    }

    public final void e(Object obj) {
        this.f22689c = obj;
    }

    public final void f(int i10) {
        this.f22688b = i10;
    }
}
