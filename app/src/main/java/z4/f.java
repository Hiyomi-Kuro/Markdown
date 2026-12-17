package z4;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f24303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l9.a f24304b;

    public f(String str, l9.a aVar) {
        this.f24303a = str;
        this.f24304b = aVar;
    }

    public final l9.a c() {
        return this.f24304b;
    }

    public final String d() {
        return this.f24303a;
    }

    public String toString() {
        return "LambdaAction(" + this.f24303a + ", " + this.f24304b.hashCode() + ')';
    }
}
