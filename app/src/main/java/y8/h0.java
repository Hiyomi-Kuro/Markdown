package y8;

import p.r;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h0 implements Comparable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f23702q = new a(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f23703p;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    private /* synthetic */ h0(long j10) {
        this.f23703p = j10;
    }

    public static final /* synthetic */ h0 a(long j10) {
        return new h0(j10);
    }

    public static long f(long j10) {
        return j10;
    }

    public static boolean g(long j10, Object obj) {
        return (obj instanceof h0) && j10 == ((h0) obj).m();
    }

    public static final boolean i(long j10, long j11) {
        return j10 == j11;
    }

    public static int j(long j10) {
        return r.a(j10);
    }

    public static String l(long j10) {
        return p0.d(j10, 10);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return p0.b(m(), ((h0) obj).m());
    }

    public boolean equals(Object obj) {
        return g(this.f23703p, obj);
    }

    public int hashCode() {
        return j(this.f23703p);
    }

    public final /* synthetic */ long m() {
        return this.f23703p;
    }

    public String toString() {
        return l(this.f23703p);
    }
}
