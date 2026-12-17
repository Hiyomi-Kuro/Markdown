package f3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f10001b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f10002c = d(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f10003d = d(9205357640488583168L);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f10004a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final long a() {
            return l.f10003d;
        }

        public final long b() {
            return l.f10002c;
        }

        private a() {
        }
    }

    private /* synthetic */ l(long j10) {
        this.f10004a = j10;
    }

    public static final /* synthetic */ l c(long j10) {
        return new l(j10);
    }

    public static long d(long j10) {
        return j10;
    }

    public static boolean e(long j10, Object obj) {
        return (obj instanceof l) && j10 == ((l) obj).k();
    }

    public static final boolean f(long j10, long j11) {
        return j10 == j11;
    }

    public static final float g(long j10) {
        return i.m(Float.intBitsToFloat((int) (j10 & 4294967295L)));
    }

    public static final float h(long j10) {
        return i.m(Float.intBitsToFloat((int) (j10 >> 32)));
    }

    public static int i(long j10) {
        return migration.probe.alias.__NativeAliasRootPR.a(j10);
    }

    public static String j(long j10) {
        if (j10 == 9205357640488583168L) {
            return "DpSize.Unspecified";
        }
        return ((Object) i.q(h(j10))) + " x " + ((Object) i.q(g(j10)));
    }

    public boolean equals(Object obj) {
        return e(this.f10004a, obj);
    }

    public int hashCode() {
        return i(this.f10004a);
    }

    public final /* synthetic */ long k() {
        return this.f10004a;
    }

    public String toString() {
        return j(this.f10004a);
    }
}
