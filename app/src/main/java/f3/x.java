package f3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f10023b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final z[] f10024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f10025d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f10026a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final long a() {
            return x.f10025d;
        }

        private a() {
        }
    }

    static {
        z.a aVar = z.f10027b;
        f10024c = new z[]{z.d(aVar.c()), z.d(aVar.b()), z.d(aVar.a())};
        f10025d = y.h(0L, Float.NaN);
    }

    private /* synthetic */ x(long j10) {
        this.f10026a = j10;
    }

    public static final /* synthetic */ x b(long j10) {
        return new x(j10);
    }

    public static long c(long j10) {
        return j10;
    }

    public static boolean d(long j10, Object obj) {
        return (obj instanceof x) && j10 == ((x) obj).l();
    }

    public static final boolean e(long j10, long j11) {
        return j10 == j11;
    }

    public static final long f(long j10) {
        return j10 & 1095216660480L;
    }

    public static final long g(long j10) {
        return f10024c[(int) (f(j10) >>> 32)].j();
    }

    public static final float h(long j10) {
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    public static int i(long j10) {
        return migration.probe.alias.__NativeAliasRootPR.a(j10);
    }

    public static final boolean j(long j10) {
        return f(j10) == 4294967296L;
    }

    public static String k(long j10) {
        long jG = g(j10);
        z.a aVar = z.f10027b;
        if (z.g(jG, aVar.c())) {
            return "Unspecified";
        }
        if (z.g(jG, aVar.b())) {
            return h(j10) + ".sp";
        }
        if (!z.g(jG, aVar.a())) {
            return "Invalid";
        }
        return h(j10) + ".em";
    }

    public boolean equals(Object obj) {
        return d(this.f10026a, obj);
    }

    public int hashCode() {
        return i(this.f10026a);
    }

    public final /* synthetic */ long l() {
        return this.f10026a;
    }

    public String toString() {
        return k(this.f10026a);
    }
}
