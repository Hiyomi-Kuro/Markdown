package y8;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f0 implements Comparable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f23697q = new a(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f23698p;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    private /* synthetic */ f0(int i10) {
        this.f23698p = i10;
    }

    public static final /* synthetic */ f0 a(int i10) {
        return new f0(i10);
    }

    public static int f(int i10) {
        return i10;
    }

    public static boolean g(int i10, Object obj) {
        return (obj instanceof f0) && i10 == ((f0) obj).l();
    }

    public static int i(int i10) {
        return i10;
    }

    public static String j(int i10) {
        return String.valueOf(((long) i10) & 4294967295L);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return p0.a(l(), ((f0) obj).l());
    }

    public boolean equals(Object obj) {
        return g(this.f23698p, obj);
    }

    public int hashCode() {
        return i(this.f23698p);
    }

    public final /* synthetic */ int l() {
        return this.f23698p;
    }

    public String toString() {
        return j(this.f23698p);
    }
}
