package f3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f10027b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f10028c = e(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f10029d = e(4294967296L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f10030e = e(8589934592L);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f10031a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final long a() {
            return z.f10030e;
        }

        public final long b() {
            return z.f10029d;
        }

        public final long c() {
            return z.f10028c;
        }

        private a() {
        }
    }

    private /* synthetic */ z(long j10) {
        this.f10031a = j10;
    }

    public static final /* synthetic */ z d(long j10) {
        return new z(j10);
    }

    public static long e(long j10) {
        return j10;
    }

    public static boolean f(long j10, Object obj) {
        return (obj instanceof z) && j10 == ((z) obj).j();
    }

    public static final boolean g(long j10, long j11) {
        return j10 == j11;
    }

    public static int h(long j10) {
        return migration.probe.alias.__NativeAliasRootPR.a(j10);
    }

    public static String i(long j10) {
        if (g(j10, f10028c)) {
            return "Unspecified";
        }
        if (g(j10, f10029d)) {
            return "Sp";
        }
        return g(j10, f10030e) ? "Em" : "Invalid";
    }

    public boolean equals(Object obj) {
        return f(this.f10031a, obj);
    }

    public int hashCode() {
        return h(this.f10031a);
    }

    public final /* synthetic */ long j() {
        return this.f10031a;
    }

    public String toString() {
        return i(this.f10031a);
    }
}
