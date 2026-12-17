package r1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class z2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f17241b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f17242c = g(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f17243d = g(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f17244e = g(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f17245f = g(3);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f17246g = g(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f17247a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final int a() {
            return z2.f17243d;
        }

        public final int b() {
            return z2.f17242c;
        }

        public final int c() {
            return z2.f17245f;
        }

        public final int d() {
            return z2.f17246g;
        }

        public final int e() {
            return z2.f17244e;
        }

        private a() {
        }
    }

    private /* synthetic */ z2(int i10) {
        this.f17247a = i10;
    }

    public static final /* synthetic */ z2 f(int i10) {
        return new z2(i10);
    }

    public static int g(int i10) {
        return i10;
    }

    public static boolean h(int i10, Object obj) {
        return (obj instanceof z2) && i10 == ((z2) obj).l();
    }

    public static final boolean i(int i10, int i11) {
        return i10 == i11;
    }

    public static int j(int i10) {
        return i10;
    }

    public static String k(int i10) {
        if (i(i10, f17242c)) {
            return "Argb8888";
        }
        if (i(i10, f17243d)) {
            return "Alpha8";
        }
        if (i(i10, f17244e)) {
            return "Rgb565";
        }
        if (i(i10, f17245f)) {
            return "F16";
        }
        return i(i10, f17246g) ? "Gpu" : "Unknown";
    }

    public boolean equals(Object obj) {
        return h(this.f17247a, obj);
    }

    public int hashCode() {
        return j(this.f17247a);
    }

    public final /* synthetic */ int l() {
        return this.f17247a;
    }

    public String toString() {
        return k(this.f17247a);
    }
}
