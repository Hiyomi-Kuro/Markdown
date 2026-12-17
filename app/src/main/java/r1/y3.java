package r1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17237a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f17238b = d(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f17239c = d(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f17240d = d(2);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final int a() {
            return y3.f17240d;
        }

        public final int b() {
            return y3.f17238b;
        }

        public final int c() {
            return y3.f17239c;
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
        if (e(i10, f17238b)) {
            return "Miter";
        }
        if (e(i10, f17239c)) {
            return "Round";
        }
        return e(i10, f17240d) ? "Bevel" : "Unknown";
    }
}
