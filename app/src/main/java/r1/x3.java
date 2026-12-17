package r1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17229a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f17230b = d(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f17231c = d(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f17232d = d(2);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final int a() {
            return x3.f17230b;
        }

        public final int b() {
            return x3.f17231c;
        }

        public final int c() {
            return x3.f17232d;
        }

        private a() {
        }
    }

    public static int d(int i10) {
        return i10;
    }

    public static final boolean e(int i10, int i11) {
        return i10 == i11;
    }

    public static int f(int i10) {
        return i10;
    }

    public static String g(int i10) {
        if (e(i10, f17230b)) {
            return "Butt";
        }
        if (e(i10, f17231c)) {
            return "Round";
        }
        return e(i10, f17232d) ? "Square" : "Unknown";
    }
}
