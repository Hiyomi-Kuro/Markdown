package f3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f10015b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f10016c = c(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f10017a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final long a() {
            return t.f10016c;
        }

        private a() {
        }
    }

    private /* synthetic */ t(long j10) {
        this.f10017a = j10;
    }

    public static final /* synthetic */ t b(long j10) {
        return new t(j10);
    }

    public static long c(long j10) {
        return j10;
    }

    public static boolean d(long j10, Object obj) {
        return (obj instanceof t) && j10 == ((t) obj).h();
    }

    public static final boolean e(long j10, long j11) {
        return j10 == j11;
    }

    public static int f(long j10) {
        return migration.probe.alias.__NativeAliasRootPR.a(j10);
    }

    public static String g(long j10) {
        return ((int) (j10 >> 32)) + " x " + ((int) (j10 & 4294967295L));
    }

    public boolean equals(Object obj) {
        return d(this.f10017a, obj);
    }

    public final /* synthetic */ long h() {
        return this.f10017a;
    }

    public int hashCode() {
        return f(this.f10017a);
    }

    public String toString() {
        return g(this.f10017a);
    }
}
