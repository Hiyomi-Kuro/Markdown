package x2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f23070b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f23071c = f(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f23072d = f(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f23073e = f(2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f23074f = f(65535);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f23075a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final int a() {
            return r.f23074f;
        }

        public final int b() {
            return r.f23071c;
        }

        public final int c() {
            return r.f23073e;
        }

        public final int d() {
            return r.f23072d;
        }

        private a() {
        }
    }

    private /* synthetic */ r(int i10) {
        this.f23075a = i10;
    }

    public static final /* synthetic */ r e(int i10) {
        return new r(i10);
    }

    public static int f(int i10) {
        return i10;
    }

    public static boolean g(int i10, Object obj) {
        return (obj instanceof r) && i10 == ((r) obj).k();
    }

    public static final boolean h(int i10, int i11) {
        return i10 == i11;
    }

    public static int i(int i10) {
        return i10;
    }

    public static String j(int i10) {
        if (h(i10, f23071c)) {
            return "None";
        }
        if (h(i10, f23072d)) {
            return "Weight";
        }
        if (h(i10, f23073e)) {
            return "Style";
        }
        return h(i10, f23074f) ? "All" : "Invalid";
    }

    public boolean equals(Object obj) {
        return g(this.f23075a, obj);
    }

    public int hashCode() {
        return i(this.f23075a);
    }

    public final /* synthetic */ int k() {
        return this.f23075a;
    }

    public String toString() {
        return j(this.f23075a);
    }
}
