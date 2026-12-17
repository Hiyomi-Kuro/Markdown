package e3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f9661a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f9662b = f(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f9663c = f(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f9664d = f(3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f9665e = f(4);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f9666f = f(5);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final int a() {
            return w.f9662b;
        }

        public final int b() {
            return w.f9663c;
        }

        public final int c() {
            return w.f9666f;
        }

        public final int d() {
            return w.f9665e;
        }

        public final int e() {
            return w.f9664d;
        }

        private a() {
        }
    }

    public static int f(int i10) {
        return i10;
    }

    public static final boolean g(int i10, int i11) {
        return i10 == i11;
    }

    public static int h(int i10) {
        return i10;
    }

    public static String i(int i10) {
        if (g(i10, f9662b)) {
            return "Clip";
        }
        if (g(i10, f9663c)) {
            return "Ellipsis";
        }
        if (g(i10, f9666f)) {
            return "MiddleEllipsis";
        }
        if (g(i10, f9664d)) {
            return "Visible";
        }
        return g(i10, f9665e) ? "StartEllipsis" : "Invalid";
    }
}
