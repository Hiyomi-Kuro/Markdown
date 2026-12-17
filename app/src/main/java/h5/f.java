package h5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f11591b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f11592c = e(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f11593d = e(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f11594e = e(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11595a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final int a() {
            return f.f11592c;
        }

        public final int b() {
            return f.f11594e;
        }

        public final int c() {
            return f.f11593d;
        }

        private a() {
        }
    }

    private /* synthetic */ f(int i10) {
        this.f11595a = i10;
    }

    public static final /* synthetic */ f d(int i10) {
        return new f(i10);
    }

    public static int e(int i10) {
        return i10;
    }

    public static boolean f(int i10, Object obj) {
        return (obj instanceof f) && i10 == ((f) obj).j();
    }

    public static final boolean g(int i10, int i11) {
        return i10 == i11;
    }

    public static int h(int i10) {
        return i10;
    }

    public static String i(int i10) {
        return "ContentScale(value=" + i10 + ')';
    }

    public boolean equals(Object obj) {
        return f(this.f11595a, obj);
    }

    public int hashCode() {
        return h(this.f11595a);
    }

    public final /* synthetic */ int j() {
        return this.f11595a;
    }

    public String toString() {
        return i(this.f11595a);
    }
}
