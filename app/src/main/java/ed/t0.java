package ed;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public enum t0 {
    OBJ('{', '}'),
    LIST('[', ']'),
    MAP('{', '}'),
    POLY_OBJ('[', ']');


    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final /* synthetic */ f9.a f9888w = f9.b.a(a());

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final char f9889p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final char f9890q;

    t0(char c10, char c11) {
        this.f9889p = c10;
        this.f9890q = c11;
    }

    public static f9.a f() {
        return f9888w;
    }

    private static final t0[] a() {
        return values();
    }
}
