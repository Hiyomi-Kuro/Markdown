package y2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f23544b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f23545c = g(-1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f23546d = g(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f23547e = g(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f23548f = g(2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f23549g = g(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23550a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final int a() {
            return y.f23547e;
        }

        public final int b() {
            return y.f23546d;
        }

        public final int c() {
            return y.f23549g;
        }

        public final int d() {
            return y.f23545c;
        }

        public final int e() {
            return y.f23548f;
        }

        private a() {
        }
    }

    private /* synthetic */ y(int i10) {
        this.f23550a = i10;
    }

    public static final /* synthetic */ y f(int i10) {
        return new y(i10);
    }

    private static int g(int i10) {
        return i10;
    }

    public static boolean h(int i10, Object obj) {
        return (obj instanceof y) && i10 == ((y) obj).l();
    }

    public static final boolean i(int i10, int i11) {
        return i10 == i11;
    }

    public static int j(int i10) {
        return i10;
    }

    public static String k(int i10) {
        if (i(i10, f23545c)) {
            return "Unspecified";
        }
        if (i(i10, f23546d)) {
            return "None";
        }
        if (i(i10, f23547e)) {
            return "Characters";
        }
        if (i(i10, f23548f)) {
            return "Words";
        }
        return i(i10, f23549g) ? "Sentences" : "Invalid";
    }

    public boolean equals(Object obj) {
        return h(this.f23550a, obj);
    }

    public int hashCode() {
        return j(this.f23550a);
    }

    public final /* synthetic */ int l() {
        return this.f23550a;
    }

    public String toString() {
        return k(this.f23550a);
    }
}
