package e3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0157a f9557b = new C0157a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f9558c = c(0.5f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f9559d = c(-0.5f);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f9560e = c(0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f9561a;

    /* JADX INFO: renamed from: e3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0157a {
        public /* synthetic */ C0157a(m9.k kVar) {
            this();
        }

        public final float a() {
            return a.f9560e;
        }

        private C0157a() {
        }
    }

    private /* synthetic */ a(float f10) {
        this.f9561a = f10;
    }

    public static final /* synthetic */ a b(float f10) {
        return new a(f10);
    }

    public static float c(float f10) {
        return f10;
    }

    public static boolean d(float f10, Object obj) {
        return (obj instanceof a) && Float.compare(f10, ((a) obj).h()) == 0;
    }

    public static final boolean e(float f10, float f11) {
        return Float.compare(f10, f11) == 0;
    }

    public static int f(float f10) {
        return Float.floatToIntBits(f10);
    }

    public static String g(float f10) {
        return "BaselineShift(multiplier=" + f10 + ')';
    }

    public boolean equals(Object obj) {
        return d(this.f9561a, obj);
    }

    public final /* synthetic */ float h() {
        return this.f9561a;
    }

    public int hashCode() {
        return f(this.f9561a);
    }

    public String toString() {
        return g(this.f9561a);
    }
}
