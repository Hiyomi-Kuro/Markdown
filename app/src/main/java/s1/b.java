package s1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f18022a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f18023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f18024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f18025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f18026e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final long a() {
            return b.f18025d;
        }

        public final long b() {
            return b.f18023b;
        }

        public final long c() {
            return b.f18024c;
        }

        private a() {
        }
    }

    static {
        long j10 = 3;
        long j11 = j10 << 32;
        f18023b = d((((long) 0) & 4294967295L) | j11);
        f18024c = d((((long) 1) & 4294967295L) | j11);
        f18025d = d(j11 | (((long) 2) & 4294967295L));
        f18026e = d((j10 & 4294967295L) | (((long) 4) << 32));
    }

    public static long d(long j10) {
        return j10;
    }

    public static final boolean e(long j10, long j11) {
        return j10 == j11;
    }

    public static final int f(long j10) {
        return (int) (j10 >> 32);
    }

    public static int g(long j10) {
        return p.r.a(j10);
    }

    public static String h(long j10) {
        if (e(j10, f18023b)) {
            return "Rgb";
        }
        if (e(j10, f18024c)) {
            return "Xyz";
        }
        if (e(j10, f18025d)) {
            return "Lab";
        }
        return e(j10, f18026e) ? "Cmyk" : "Unknown";
    }
}
