package f3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f10005b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f10006c = d(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f10007d = d(9223372034707292159L);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f10008a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final long a() {
            return p.f10007d;
        }

        public final long b() {
            return p.f10006c;
        }

        private a() {
        }
    }

    private /* synthetic */ p(long j10) {
        this.f10008a = j10;
    }

    public static final /* synthetic */ p c(long j10) {
        return new p(j10);
    }

    public static long d(long j10) {
        return j10;
    }

    public static boolean e(long j10, Object obj) {
        return (obj instanceof p) && j10 == ((p) obj).m();
    }

    public static final boolean f(long j10, long j11) {
        return j10 == j11;
    }

    public static final int g(long j10) {
        return (int) (j10 >> 32);
    }

    public static final int h(long j10) {
        return (int) (j10 & 4294967295L);
    }

    public static int i(long j10) {
        return migration.probe.alias.__NativeAliasRootPR.a(j10);
    }

    public static final long j(long j10, long j11) {
        int i10 = ((int) (j10 >> 32)) - ((int) (j11 >> 32));
        return d((((long) (((int) (j10 & 4294967295L)) - ((int) (j11 & 4294967295L)))) & 4294967295L) | (((long) i10) << 32));
    }

    public static final long k(long j10, long j11) {
        int i10 = ((int) (j10 >> 32)) + ((int) (j11 >> 32));
        return d((((long) (((int) (j10 & 4294967295L)) + ((int) (j11 & 4294967295L)))) & 4294967295L) | (((long) i10) << 32));
    }

    public static String l(long j10) {
        return '(' + g(j10) + ", " + h(j10) + ')';
    }

    public boolean equals(Object obj) {
        return e(this.f10008a, obj);
    }

    public int hashCode() {
        return i(this.f10008a);
    }

    public final /* synthetic */ long m() {
        return this.f10008a;
    }

    public String toString() {
        return l(this.f10008a);
    }
}
