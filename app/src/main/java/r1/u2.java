package r1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17220a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f17221b = c(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f17222c = c(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f17223d = c(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f17224e = c(3);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final int a() {
            return u2.f17222c;
        }

        public final int b() {
            return u2.f17221b;
        }

        private a() {
        }
    }

    public static int c(int i10) {
        return i10;
    }

    public static final boolean d(int i10, int i11) {
        return i10 == i11;
    }

    public static int e(int i10) {
        return i10;
    }

    public static String f(int i10) {
        if (d(i10, f17221b)) {
            return "None";
        }
        if (d(i10, f17222c)) {
            return "Low";
        }
        if (d(i10, f17223d)) {
            return "Medium";
        }
        return d(i10, f17224e) ? "High" : "Unknown";
    }
}
