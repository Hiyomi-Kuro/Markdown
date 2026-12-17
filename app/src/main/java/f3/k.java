package f3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f9997b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f9998c = b(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f9999d = b(9205357640488583168L);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f10000a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    private /* synthetic */ k(long j10) {
        this.f10000a = j10;
    }

    public static final /* synthetic */ k a(long j10) {
        return new k(j10);
    }

    public static long b(long j10) {
        return j10;
    }

    public static boolean c(long j10, Object obj) {
        return (obj instanceof k) && j10 == ((k) obj).h();
    }

    public static final float d(long j10) {
        return i.m(Float.intBitsToFloat((int) (j10 >> 32)));
    }

    public static final float e(long j10) {
        return i.m(Float.intBitsToFloat((int) (j10 & 4294967295L)));
    }

    public static int f(long j10) {
        return migration.probe.alias.__NativeAliasRootPR.a(j10);
    }

    public static String g(long j10) {
        if (j10 == 9205357640488583168L) {
            return "DpOffset.Unspecified";
        }
        return new StringBuilder().append('(').append((Object) i.q(d(j10))).append(", ").append((Object) i.q(e(j10))).append(')').toString();
    }

    public boolean equals(Object obj) {
        return c(this.f10000a, obj);
    }

    public final /* synthetic */ long h() {
        return this.f10000a;
    }

    public int hashCode() {
        return f(this.f10000a);
    }

    public String toString() {
        return g(this.f10000a);
    }
}
